/**
 * Window for choosing a device, picking an error, and showing the result.
 *
 * @author Mahreen Rania
 * @author Delasi Bright-Dokosi
 * @author Martin Khlopin
 * @author Nima Khodabandelu
 * @version 2026-04-26
 */
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;

public class TroubleshooterGUI {
    private static final String ICON_PATH = "assets/device.png";

    public static void main(String[] args) {

        JFrame frame = new JFrame("Troubleshooting Assistant");
        frame.setSize(550, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

    
        ImageIcon icon = new ImageIcon(ICON_PATH);
        frame.setIconImage(icon.getImage());

        String[] devices = {"Router", "Printer", "Laptop"};
        JComboBox<String> deviceBox = new JComboBox<>(devices);

        JComboBox<String> errorBox = new JComboBox<>();

        JButton button = new JButton("Diagnose");

        JTextArea output = new JTextArea(12, 40);
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));
        output.setLineWrap(true);
        output.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(output);

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JPanel centerPanel = new JPanel();
        JPanel bottomPanel = new JPanel();

        topPanel.setBorder(BorderFactory.createTitledBorder("Select Options"));
        centerPanel.setBorder(BorderFactory.createTitledBorder("Output"));

        topPanel.setBackground(new Color(240, 240, 255));
        centerPanel.setBackground(Color.WHITE);

        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);

        topPanel.add(new JLabel("Device:"));
        topPanel.add(deviceBox);
        topPanel.add(new JLabel("Error:"));
        topPanel.add(errorBox);

        centerPanel.add(scroll);
        bottomPanel.add(button);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(centerPanel, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Updates available errors based on the selected device type.
        ActionListener updateErrors = e -> {
            String device = (String) deviceBox.getSelectedItem();
            errorBox.removeAllItems();

            switch (device) {
                case "Router" -> {
                    errorBox.addItem("no_internet");
                    errorBox.addItem("no_power");
                }
                case "Printer" -> {
                    errorBox.addItem("paper_jam");
                    errorBox.addItem("no_paper");
                    errorBox.addItem("no_ink");
                }
                case "Laptop" -> {
                    errorBox.addItem("no_internet");
                    errorBox.addItem("no_power");
                }
                default -> {
                }
            }
        };

        deviceBox.addActionListener(updateErrors);


        // Runs once on startup so the error dropdown is pre-filled.
        updateErrors.actionPerformed(null);

   
        button.addActionListener(e -> {

            String deviceType = (String) deviceBox.getSelectedItem();
            String error = (String) errorBox.getSelectedItem();

            Device device;

            device = switch (deviceType) {
                case "Router" -> new Router(error);
                case "Printer" -> new Printer(error);
                default -> new Laptop(error);
            }; // Defaults to laptop because the dropdown only has three known device types.

            // Runs diagnosis using the selected device and error.
            try {
                String detectedError = device.getError();
                List<String> steps = Backend.callLisp(detectedError);
                String cause = Backend.callProlog(detectedError);

                output.setText("");

                output.append("=== DEVICE ===\n");
                output.append(deviceType + "\n\n");

                output.append("=== ERROR ===\n");
                output.append(detectedError + "\n\n");

                output.append("=== TROUBLESHOOTING STEPS ===\n");
                for (String step : steps) {
                    output.append("-> " + step + "\n");
                }

                output.append("\n=== ROOT CAUSE ===\n");
                output.append(cause);
            } catch (Backend.DependencyMismatchException ex) {
                JOptionPane.showMessageDialog(
                        frame,
                        ex.getMessage(),
                        "Dependency Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        frame.setVisible(true);
    }
}