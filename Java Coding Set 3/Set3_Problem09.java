import java.io.FileNotFoundException;
import java.io.IOException;

// Set 3 - Problem 9: Exception Handling in an Overridden Method
public class Set3_Problem09 {

    static class FileProcessor {
        public void process(String filename) throws IOException {
            if (filename == null || filename.isEmpty())
                throw new IOException("Invalid filename");
            System.out.println("FileProcessor: processing " + filename);
        }

        // Overload: filename + processing mode
        public void process(String filename, String mode) throws IOException {
            System.out.println("Mode selected: " + mode);
            process(filename);                  // dispatches to the overriding version
        }
    }

    static class TextProcessor extends FileProcessor {
        // VALID: narrower checked exception (FileNotFoundException is a subclass of IOException)
        @Override
        public void process(String filename) throws FileNotFoundException {
            if (filename == null || !filename.endsWith(".txt"))
                throw new FileNotFoundException(filename + " is not a .txt file");
            System.out.println("TextProcessor: reading text from " + filename);
        }
    }

    static class ImageProcessor extends FileProcessor {
        // VALID: no throws clause at all - the exception is handled inside
        @Override
        public void process(String filename) {
            try {
                super.process(filename);
                if (!(filename.endsWith(".jpg") || filename.endsWith(".png")))
                    throw new IOException("Unsupported image format: " + filename);
                System.out.println("ImageProcessor: decoding image " + filename);
            } catch (IOException e) {
                System.out.println("ImageProcessor handled error -> " + e.getMessage());
            }
        }

        // INVALID (would not compile): broader checked exception than the parent method
        // @Override
        // public void process(String filename) throws Exception { }
    }

    public static void main(String[] args) {
        FileProcessor[] processors = { new TextProcessor(), new ImageProcessor(), new FileProcessor() };
        String[] files = { "notes.txt", "photo.png", "report.docx" };

        for (FileProcessor p : processors) {
            for (String f : files) {
                try {
                    p.process(f);               // reference type FileProcessor: must handle IOException
                } catch (IOException e) {
                    System.out.println(p.getClass().getSimpleName() + " failed: " + e.getMessage());
                }
            }
            System.out.println();
        }

        System.out.println("Overloaded version with mode:");
        try {
            new TextProcessor().process("data.txt", "FAST");
            new TextProcessor().process("data.csv", "SAFE");
        } catch (IOException e) {
            System.out.println("Failed: " + e.getMessage());
        }

        /*
         * Challenge: why can't an overriding method declare a broader checked exception?
         *
         * Callers use the superclass type:   FileProcessor p = new TextProcessor();
         * They only prepared for IOException because that is all FileProcessor.process()
         * promises. If the override could throw Exception, a call through p could throw
         * something the caller never handled or declared, breaking the superclass contract
         * (Liskov substitution) and the compiler's checked-exception guarantees.
         * An override may therefore throw the same exception, a subclass of it, or nothing.
         * (Unchecked exceptions like RuntimeException are not restricted.)
         */
    }
}
