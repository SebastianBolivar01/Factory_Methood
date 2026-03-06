package paqueteFactory_Methood;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class GlobalDocsGUI extends JFrame {

    private JComboBox<String> countryBox;
    private JComboBox<String> typeBox;
    private JComboBox<String> formatBox;
    private JTextArea outputArea;

    private java.util.List<Document> batch = new ArrayList<>();
    private DocumentProcessor processor;

    public GlobalDocsGUI() {

        setTitle("GlobalDocs Solutions");
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // PANEL SUPERIOR
        JPanel panelTop = new JPanel(new GridLayout(3,2,10,10));

        panelTop.add(new JLabel("País:"));
        countryBox = new JComboBox<>(new String[]{"colombia","mexico","argentina","chile"});
        panelTop.add(countryBox);

        panelTop.add(new JLabel("Tipo Documento:"));
        typeBox = new JComboBox<>(new String[]{"factura","contrato","reporte","certificado","declaracion"});
        panelTop.add(typeBox);

        panelTop.add(new JLabel("Formato:"));
        formatBox = new JComboBox<>(new String[]{".pdf",".doc",".docx",".md",".csv",".txt",".xlsx"});
        panelTop.add(formatBox);

        add(panelTop,BorderLayout.NORTH);

        // AREA DE TEXTO
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea),BorderLayout.CENTER);

        // PANEL BOTONES
        JPanel panelButtons = new JPanel();

        JButton addButton = new JButton("Agregar al lote");
        JButton processButton = new JButton("Procesar lote");

        panelButtons.add(addButton);
        panelButtons.add(processButton);

        add(panelButtons,BorderLayout.SOUTH);

        // EVENTO AGREGAR
        addButton.addActionListener(e -> addDocument());

        // EVENTO PROCESAR
        processButton.addActionListener(e -> processBatch());
    }

    private void addDocument(){

        String country = (String) countryBox.getSelectedItem();
        String type = (String) typeBox.getSelectedItem();
        String format = (String) formatBox.getSelectedItem();

        processor = createProcessor(country);

        try{
            Document doc = processor.factoryMethod(type,format);
            batch.add(doc);

            outputArea.append("Documento agregado: "+type+" "+format+"\n");

        }catch(Exception ex){
            outputArea.append("Error: "+ex.getMessage()+"\n");
        }
    }

    private void processBatch(){

        if(batch.isEmpty()){
            outputArea.append("No hay documentos en el lote\n");
            return;
        }

        outputArea.append("\nProcesando documentos...\n");

        for(Document doc : batch){
            doc.process();
            outputArea.append("Procesado: "+doc.getClass().getSimpleName()+" - "+doc.getFormat()+"\n");
        }

        batch.clear();
        outputArea.append("Lote finalizado\n\n");
    }

    private DocumentProcessor createProcessor(String country){

        switch(country){
            case "colombia": return new ColombiaProcessor();
            case "mexico": return new MexicoProcessor();
            case "argentina": return new ArgentinaProcessor();
            case "chile": return new ChileProcessor();
            default: throw new IllegalArgumentException("País no válido");
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GlobalDocsGUI().setVisible(true);
        });

    }
}