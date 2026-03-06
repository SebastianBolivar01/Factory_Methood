package paqueteFactory_Methood;

import java.util.*;


abstract class Document {
    protected String format;

    public Document(String format) {
        this.format = format;
    }

    public abstract void process();

    public String getFormat() {
        return format;
    }
}


// =========================
class ElectronicInvoice extends Document {
    public ElectronicInvoice(String format) {
        super(format);
    }
    @Override
    public void process() {
        System.out.println("Procesando Factura Electrónica en formato " + format);
    }
}

class LegalContract extends Document {
    public LegalContract(String format) {
        super(format);
    }
    @Override
    public void process() {
        System.out.println("Procesando Contrato Legal en formato " + format);
    }
}

class FinancialReport extends Document {
    public FinancialReport(String format) {
        super(format);
    }
    @Override
    public void process() {
        System.out.println("Procesando Reporte Financiero en formato " + format);
    }
}

class DigitalCertificate extends Document {
    public DigitalCertificate(String format) {
        super(format);
    }
    @Override
    public void process() {
        System.out.println("Procesando Certificado Digital en formato " + format);
    }
}

class TaxDeclaration extends Document {
    public TaxDeclaration(String format) {
        super(format);
    }
    @Override
    public void process() {
        System.out.println("Procesando Declaración Tributaria en formato " + format);
    }
}


abstract class DocumentProcessor {
    // Factory Method
    public abstract Document factoryMethod(String type, String format);

    // Batch processing
    public void processBatch(List<Document> documents) {
        for (Document doc : documents) {
            try {
                doc.process();
            } catch (Exception e) {
                System.out.println("Error procesando documento: " + e.getMessage());
            }
        }
    }
}


class ColombiaProcessor extends DocumentProcessor {
    @Override
    public Document factoryMethod(String type, String format) {
        switch (type.toLowerCase()) {
            case "factura": return new ElectronicInvoice(format);
            case "contrato": return new LegalContract(format);
            case "reporte": return new FinancialReport(format);
            case "certificado": return new DigitalCertificate(format);
            case "declaracion": return new TaxDeclaration(format);
            default: throw new IllegalArgumentException("Tipo de documento no válido en Colombia");
        }
    }
}

class MexicoProcessor extends DocumentProcessor {
    @Override
    public Document factoryMethod(String type, String format) {
        switch (type.toLowerCase()) {
            case "factura": return new ElectronicInvoice(format);
            case "contrato": return new LegalContract(format);
            case "reporte": return new FinancialReport(format);
            case "certificado": return new DigitalCertificate(format);
            case "declaracion": return new TaxDeclaration(format);
            default: throw new IllegalArgumentException("Tipo de documento no válido en México");
        }
    }
}

class ArgentinaProcessor extends DocumentProcessor {
    @Override
    public Document factoryMethod(String type, String format) {
        switch (type.toLowerCase()) {
            case "factura": return new ElectronicInvoice(format);
            case "contrato": return new LegalContract(format);
            case "reporte": return new FinancialReport(format);
            case "certificado": return new DigitalCertificate(format);
            case "declaracion": return new TaxDeclaration(format);
            default: throw new IllegalArgumentException("Tipo de documento no válido en Argentina");
        }
    }
}

class ChileProcessor extends DocumentProcessor {
    @Override
    public Document factoryMethod(String type, String format) {
        switch (type.toLowerCase()) {
            case "factura": return new ElectronicInvoice(format);
            case "contrato": return new LegalContract(format);
            case "reporte": return new FinancialReport(format);
            case "certificado": return new DigitalCertificate(format);
            case "declaracion": return new TaxDeclaration(format);
            default: throw new IllegalArgumentException("Tipo de documento no válido en Chile");
        }
    }
}


public class GlobalDocs {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Sistema GlobalDocs Solutions ===");
        System.out.print("Ingrese el país (colombia/mexico/argentina/chile): ");
        String country = sc.nextLine().toLowerCase();

        DocumentProcessor processor;

        switch (country) {
            case "colombia": processor = new ColombiaProcessor(); break;
            case "mexico": processor = new MexicoProcessor(); break;
            case "argentina": processor = new ArgentinaProcessor(); break;
            case "chile": processor = new ChileProcessor(); break;
            default:
                System.out.println("País no soportado.");
                sc.close();
                return;
        }

        List<Document> batch = new ArrayList<>();

        String continueOption;
        do {
            System.out.print("Ingrese tipo de documento (factura/contrato/reporte/certificado/declaracion): ");
            String type = sc.nextLine();

            System.out.print("Ingrese formato (.pdf, .doc, .docx, .md, .csv, .txt, .xlsx): ");
            String format = sc.nextLine();

            try {
                Document doc = processor.factoryMethod(type, format);
                batch.add(doc);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("¿Desea agregar otro documento al lote? (s/n): ");
            continueOption = sc.nextLine();
        } while (continueOption.equalsIgnoreCase("s"));

        System.out.println("\n=== Procesando lote de documentos ===");
        processor.processBatch(batch);

        sc.close();
    }
}