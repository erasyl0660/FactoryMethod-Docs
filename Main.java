import java.util.Scanner;

// ===== 1. Document интерфейсі =====
interface Document {
    void open();
}

// ===== 2. Нақты документтер =====
class Report implements Document {
    public void open() {
        System.out.println("Report document opened.");
    }
}

class Resume implements Document {
    public void open() {
        System.out.println("Resume document opened.");
    }
}

class Letter implements Document {
    public void open() {
        System.out.println("Letter document opened.");
    }
}

// Қосымша тип – Invoice
class Invoice implements Document {
    public void open() {
        System.out.println("Invoice document opened.");
    }
}

// ===== 3. Абстрактты фабрика =====
abstract class DocumentCreator {
    public abstract Document createDocument();

    // Бұл метод шаблон сияқты жұмыс істейді
    public void openDocument() {
        Document doc = createDocument();
        doc.open();
    }
}

// ===== 4. Нақты фабрикалар =====
class ReportCreator extends DocumentCreator {
    public Document createDocument() {
        return new Report();
    }
}

class ResumeCreator extends DocumentCreator {
    public Document createDocument() {
        return new Resume();
    }
}

class LetterCreator extends DocumentCreator {
    public Document createDocument() {
        return new Letter();
    }
}

class InvoiceCreator extends DocumentCreator {
    public Document createDocument() {
        return new Invoice();
    }
}

// ===== 5. Main =====
public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose document type:");
        System.out.println("report / resume / letter / invoice");

        String choice = scanner.nextLine().toLowerCase();

        DocumentCreator creator = null;

        switch (choice) {
            case "report":
                creator = new ReportCreator();
                break;
            case "resume":
                creator = new ResumeCreator();
                break;
            case "letter":
                creator = new LetterCreator();
                break;
            case "invoice":
                creator = new InvoiceCreator();
                break;
            default:
                System.out.println("Invalid document type!");
                return;
        }

        creator.openDocument();

        scanner.close();
    }
}
