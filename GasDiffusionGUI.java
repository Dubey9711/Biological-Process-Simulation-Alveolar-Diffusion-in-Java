
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class GasChamber {
    double oxygen;
    double carbon;

    GasChamber(double o2, double co2) {
        this.oxygen = o2;
        this.carbon = co2;
    }
}

class Capillary {
    double oxygen;
    double carbon;

    Capillary(double o2, double co2) {
        this.oxygen = o2;
        this.carbon = co2;
    }
}

class DiffusionEngine {
    private static final double RATE = 0.1;

    void diffuse(GasChamber alveolus, Capillary blood) {
        double o2Diff = (alveolus.oxygen - blood.oxygen) * RATE;
        alveolus.oxygen -= o2Diff;
        blood.oxygen += o2Diff;

        double co2Diff = (blood.carbon - alveolus.carbon) * RATE;
        blood.carbon -= co2Diff;
        alveolus.carbon += co2Diff;
    }
}

public class GasDiffusionGUI extends JFrame {
    private GasChamber alveolus = new GasChamber(100, 40);
    private Capillary blood = new Capillary(40, 55);
    private DiffusionEngine engine = new DiffusionEngine();

    private JProgressBar alveolusO2 = new JProgressBar(0, 120);
    private JProgressBar alveolusCO2 = new JProgressBar(0, 120);
    private JProgressBar bloodO2 = new JProgressBar(0, 120);
    private JProgressBar bloodCO2 = new JProgressBar(0, 120);

    private JLabel status = new JLabel("Click Start to simulate...");

    public GasDiffusionGUI() {
        setTitle("Alveolar Gas Diffusion Simulator");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1));

        // Labels
        add(new JLabel("Alveolus (Lungs):"));
        add(createPanel("Oxygen", alveolusO2, "Carbon Dioxide", alveolusCO2));
        add(new JLabel("Blood (Capillary):"));
        add(createPanel("Oxygen", bloodO2, "Carbon Dioxide", bloodCO2));

        JButton startBtn = new JButton("Start Simulation");
        startBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                runSimulation();
            }
        });

        add(startBtn);
        add(status);

        updateBars();
    }

    private JPanel createPanel(String l1, JProgressBar p1, String l2, JProgressBar p2) {
        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel(l1));
        panel.add(p1);
        panel.add(new JLabel(l2));
        panel.add(p2);
        return panel;
    }

    private void updateBars() {
        alveolusO2.setValue((int) alveolus.oxygen);
        alveolusCO2.setValue((int) alveolus.carbon);
        bloodO2.setValue((int) blood.oxygen);
        bloodCO2.setValue((int) blood.carbon);

        status.setText(String.format(
                "Alveolus -> O2: %.2f | CO2: %.2f | Blood -> O2: %.2f | CO2: %.2f",
                alveolus.oxygen, alveolus.carbon, blood.oxygen, blood.carbon));
    }

    private void runSimulation() {
        new Timer(1000, new ActionListener() {
            int steps = 10;

            public void actionPerformed(ActionEvent evt) {
                if (steps > 0) {
                    engine.diffuse(alveolus, blood);
                    updateBars();
                    steps--;
                } else {
                    ((Timer) evt.getSource()).stop();
                    status.setText("Simulation finished!");
                }
            }
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GasDiffusionGUI().setVisible(true);
        });
    }
}
