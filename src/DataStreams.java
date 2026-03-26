import javax.swing.*;
import java.awt.*;
import java.io.File;

public class DataStreams extends JFrame
{
    //Allows the user to load a text file using the JFileChooser
    //Asks the user to enter a search string into a textField
    //Uses java data stream processing to return the lines of the file
    // that contain the search String.
    // Specifically use the Stream, and filter with a lambda expression to do this.


    JPanel titlePnl, searchPnl, fileTxtPnl, filteredPnl, buttonPnl;
    JLabel titleLbl, searchLbl;
    JTextArea fileTA, filteredTA;
    JTextField searchTF;
    JScrollPane fileScroll, filteredScroll;
    JButton loadBtn, searchBtn, quitBtn;
    private File selectedFile;

    public DataStreams()
    {
        super("Data Streams");
        setSize(1050, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        titlePnl = new JPanel();
        titlePnl.setLayout(new BorderLayout());
        titleLbl = new JLabel("Data Streams");
        titleLbl.setHorizontalAlignment(SwingConstants.CENTER);
        searchPnl = new JPanel();
        searchPnl.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
        searchTF = new JTextField(15);
        searchLbl = new JLabel("Enter Search Term: ");
        searchPnl.add(searchLbl);
        searchPnl.add(searchTF);
        titlePnl.add(titleLbl, BorderLayout.NORTH);
        titlePnl.add(searchPnl, BorderLayout.SOUTH);
        add(titlePnl, BorderLayout.NORTH);

        fileTxtPnl = new JPanel();
        fileTA = new JTextArea(40,35);
        fileScroll = new JScrollPane(fileTA);
        fileTxtPnl.add(fileScroll);
        add(fileTxtPnl, BorderLayout.WEST);

        filteredPnl = new JPanel();
        filteredTA = new JTextArea(40,35);
        filteredScroll = new JScrollPane(filteredTA);
        filteredPnl.add(filteredScroll);
        add(filteredPnl, BorderLayout.EAST);

        buttonPnl = new JPanel();
        buttonPnl.setLayout(new GridLayout(1, 3, 10, 10));
        loadBtn = new JButton("Load File");
        searchBtn = new JButton("Search the File");
        quitBtn = new JButton("Quit");
        buttonPnl.add(loadBtn);
        buttonPnl.add(searchBtn);
        buttonPnl.add(quitBtn);
        add(buttonPnl, BorderLayout.SOUTH);

        quitBtn.addActionListener(ae -> System.exit(0));
        loadBtn.addActionListener(ae ->
        {
            //The user selects a file and outputs it on the left TA
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
            fileChooser.showOpenDialog(null);
            File file = fileChooser.getSelectedFile();
            if (file != null)
            {
                selectedFile = file;

                try
                {
                    fileTA.setText("");
                    java.util.List<String> lines = java.nio.file.Files.readAllLines(file.toPath());
                    for (String line : lines)
                    {
                        fileTA.append(line + "\n");
                    }
                }
                catch (java.io.IOException e)
                {
                    JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage());
                }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "No file selected.");
            }

        });
        searchBtn.addActionListener(ae ->
        {
           //Searches the loaded file and takes the information from
           //searchTF to filter the file to only show the lines that contain the search term
           //and place it on the right TA using java data stream processing
            // also needs to use the modern java file system classes Path and Files: try (Stream lines = Files.lines(Paths.get(FILEPATH)))

            if (selectedFile == null)
            {
                JOptionPane.showMessageDialog(null, "Please load a file first.");
            }
            else
            {

                String searchTerm = searchTF.getText();

                if (searchTerm.isEmpty())
                {
                    JOptionPane.showMessageDialog(null, "Please enter a search term.");
                }
                else
                {
                    try (java.util.stream.Stream<String> lines = java.nio.file.Files.lines(selectedFile.toPath()))
                    {
                        filteredTA.setText("");

                        lines
                                .filter(line -> line.contains(searchTerm))
                                .forEach(line -> filteredTA.append(line + "\n\n"));
                    } catch (java.io.IOException e) {
                        JOptionPane.showMessageDialog(null, "Error reading file: " + e.getMessage());
                    }
                }
            }
        });

        setVisible(true);

    }

    public static void main(String[] args)
    {
        DataStreams ds = new DataStreams();
    }

}
