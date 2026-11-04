interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("Multi-function printer is printing");
    }

    @Override
    public void scan() {
        System.out.println("Multi-function printer is scanning");
    }
}

class BasicPrinter implements Printable {
    @Override
    public void print() {
        System.out.println("Basic printer is printing");
    }
}

public class MultipleInheritanceUsingInterfaces {
    public static void main(String[] args) {
        MultiFunctionPrinter multifunction = new MultiFunctionPrinter();
        multifunction.print();
        multifunction.scan();

        BasicPrinter basic = new BasicPrinter();
        basic.print();
    }
}
