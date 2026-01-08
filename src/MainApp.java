/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

import java.awt.GridLayout;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import javax.swing.DefaultCellEditor;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author nabil
 */
public class MainApp extends javax.swing.JFrame {

    double Mat[][];
    int N1, N2;
    JTextField[] alternativeFields;
    double scC;
    double sdD;
    private boolean dataTabTipShown = false;

    public void saveResultsToFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Enregistrer les résultats");
        fileChooser.setSelectedFile(new java.io.File("ELECTRE_I_Results.txt"));
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers texte (*.txt)", "txt"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();

            if (!filePath.toLowerCase().endsWith(".txt")) {
                filePath += ".txt";
            }

            try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filePath))) {
                writer.println("═══════════════════════════════════════════════════════════");
                writer.println("              RAPPORT D'ANALYSE ELECTRE I");
                writer.println("═══════════════════════════════════════════════════════════");
                writer.println();

                LocalDateTime now = LocalDateTime.now();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                writer.println("Date: " + now.format(formatter));
                writer.println();

                writer.println("► CONFIGURATION:");
                writer.println("   Nombre d'alternatives: " + N1);
                writer.println("   Nombre de critères: " + N2);
                writer.println("   Seuil de concordance (c): " + scC);
                writer.println("   Seuil de discordance (d): " + sdD);
                writer.println();

                writer.println("► ALTERNATIVES:");
                for (int i = 0; i < N1; i++) {
                    writer.println("   A" + (i + 1) + ": " + alternativeFields[i].getText());
                }
                writer.println();

                writer.println("► CRITÈRES:");
                for (int j = 0; j < N2; j++) {
                    String nom = Tab2.getValueAt(j, 1).toString();
                    String poids = Tab2.getValueAt(j, 2).toString();
                    String type = Tab2.getValueAt(j, 3).toString();
                    writer.println("   C" + (j + 1) + ": " + nom + " (Poids: " + poids + ", " + type + ")");
                }
                writer.println();

                writer.println("► MATRICE DES PERFORMANCES:");
                writer.print("        ");
                for (int j = 0; j < N2; j++) {
                    writer.print(String.format("C%-10d", j + 1));
                }
                writer.println();
                for (int i = 0; i < N1; i++) {
                    writer.print(String.format("A%-5d", i + 1));
                    for (int j = 0; j < N2; j++) {
                        writer.print(String.format("%-11.2f", Mat[i][j]));
                    }
                    writer.println();
                }
                writer.println();

                writer.println("► RÉSULTATS:");
                DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                for (int i = 0; i < model.getRowCount(); i++) {
                    String alt = model.getValueAt(i, 0).toString();
                    String status = model.getValueAt(i, 1).toString();
                    writer.println("   " + alt + ": " + status);
                }
                writer.println();

                writer.println("═══════════════════════════════════════════════════════════");
                writer.println("                    DÉTAILS DE L'ANALYSE");
                writer.println("═══════════════════════════════════════════════════════════");
                writer.println();
                writer.println(resultText.getText());
                writer.println();
                writer.println("═══════════════════════════════════════════════════════════");
                writer.println("                    FIN DU RAPPORT");
                writer.println("═══════════════════════════════════════════════════════════");

                JOptionPane.showMessageDialog(this,
                        "Les résultats ont été enregistrés avec succès!\n" + filePath
                        + "\n\nPour sauvegarder les données (pour les recharger plus tard),\nutilisez le bouton 'Sauvegarder Données' dans l'onglet Données.",
                        "Succès",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Erreur lors de l'enregistrement du fichier:\n" + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void saveDataToFile() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Sauvegarder les données");
        fileChooser.setSelectedFile(new java.io.File("ELECTRE_I_Data.dat"));
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers de données (*.dat)", "dat"));

        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToSave = fileChooser.getSelectedFile();
            String filePath = fileToSave.getAbsolutePath();

            if (!filePath.toLowerCase().endsWith(".dat")) {
                filePath += ".dat";
            }

            try (java.io.PrintWriter writer = new java.io.PrintWriter(new java.io.FileWriter(filePath))) {
                writer.println("ELECTRE_I_DATA");
                writer.println(N1);
                writer.println(N2);
                writer.println(scC);
                writer.println(sdD);

                for (int i = 0; i < N1; i++) {
                    writer.println(alternativeFields[i].getText());
                }

                for (int i = 0; i < N1; i++) {
                    for (int j = 0; j < N2; j++) {
                        writer.println(Mat[i][j]);
                    }
                }

                for (int j = 0; j < N2; j++) {
                    writer.println(Tab2.getValueAt(j, 1).toString());
                    writer.println(Tab2.getValueAt(j, 2).toString());
                    writer.println(Tab2.getValueAt(j, 3).toString());
                }

                JOptionPane.showMessageDialog(this,
                        "Les données ont été sauvegardées avec succès!\n" + filePath
                        + "\n\nUtilisez le bouton 'Load Donne' pour recharger ces données.",
                        "Succès",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Erreur lors de la sauvegarde:\n" + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public boolean readDecisionMatrix() {
        N1 = Integer.parseInt(NVAL1.getText());
        N2 = Integer.parseInt(NVAL2.getText());
        Mat = new double[N1][N2];

        for (int i = 0; i < N1; i++) {
            for (int j = 0; j < N2; j++) {
                try {
                    Object val = MatPe.getValueAt(i, j);
                    if (val == null || val.toString().trim().isEmpty()) {
                        return false;
                    }
                    Mat[i][j] = Double.parseDouble(val.toString());
                } catch (NumberFormatException e) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean validateWeights() {
        for (int j = 0; j < N2; j++) {
            try {
                Object val = Tab2.getValueAt(j, 2);
                if (val == null || val.toString().trim().isEmpty()) {
                    return false;
                }
                double weight = Double.parseDouble(val.toString());
                if (weight <= 0) {
                    return false;
                }
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    public boolean validateConfiguration() {
        try {
            int n1 = Integer.parseInt(NVAL1.getText().trim());
            int n2 = Integer.parseInt(NVAL2.getText().trim());

            if (n1 < 2) {
                JOptionPane.showMessageDialog(this,
                        "<html><body style='width: 300px;'>"
                        + "<h3 style='color: #e74c3c;'>⚠️ Nombre d'alternatives insuffisant</h3>"
                        + "<p>Le nombre d'alternatives doit être <b>au minimum 2</b>.</p>"
                        + "<p><i>Valeur actuelle: " + n1 + "</i></p>"
                        + "</body></html>",
                        "Erreur de configuration",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }

            if (n2 < 1) {
                JOptionPane.showMessageDialog(this,
                        "<html><body style='width: 300px;'>"
                        + "<h3 style='color: #e74c3c;'>⚠️ Nombre de critères insuffisant</h3>"
                        + "<p>Le nombre de critères doit être <b>au minimum 1</b>.</p>"
                        + "<p><i>Valeur actuelle: " + n2 + "</i></p>"
                        + "</body></html>",
                        "Erreur de configuration",
                        JOptionPane.ERROR_MESSAGE);
                return false;
            }

            if (n1 > 20) {
                int choice = JOptionPane.showConfirmDialog(this,
                        "<html><body style='width: 320px;'>"
                        + "<h3 style='color: #f39c12;'>⚠️ Nombre d'alternatives élevé</h3>"
                        + "<p>Vous avez saisi <b>" + n1 + " alternatives</b>.</p>"
                        + "<p>Un nombre élevé peut rendre l'analyse difficile à interpréter.</p>"
                        + "<p><b>Recommandation:</b> Entre 2 et 15 alternatives</p>"
                        + "<p>Voulez-vous continuer quand même?</p>"
                        + "</body></html>",
                        "Avertissement",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                if (choice != JOptionPane.YES_OPTION) {
                    return false;
                }
            }

            if (n2 > 15) {
                int choice = JOptionPane.showConfirmDialog(this,
                        "<html><body style='width: 320px;'>"
                        + "<h3 style='color: #f39c12;'>⚠️ Nombre de critères élevé</h3>"
                        + "<p>Vous avez saisi <b>" + n2 + " critères</b>.</p>"
                        + "<p>Un nombre élevé peut rendre la saisie fastidieuse et l'analyse complexe.</p>"
                        + "<p><b>Recommandation:</b> Entre 2 et 10 critères</p>"
                        + "<p>Voulez-vous continuer quand même?</p>"
                        + "</body></html>",
                        "Avertissement",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                if (choice != JOptionPane.YES_OPTION) {
                    return false;
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "<html><body style='width: 300px;'>"
                    + "<h3 style='color: #e74c3c;'>⚠️ Format invalide</h3>"
                    + "<p>Veuillez entrer des <b>nombres entiers</b> valides.</p>"
                    + "<p><b>Exemples valides:</b> 3, 5, 10</p>"
                    + "<p><b>Exemples invalides:</b> abc, 3.5, -2</p>"
                    + "</body></html>",
                    "Erreur de saisie",
                    JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    public void generateTabConfig() {
        DefaultTableModel model2 = new DefaultTableModel();
        model2.addColumn("Critère");
        model2.addColumn("Nom");
        model2.addColumn("Poids");
        model2.addColumn("Type (Max/Min)");
        for (int j = 0; j < N2; j++) {
            model2.addRow(new Object[]{"C" + (j + 1), "Critère " + (j + 1), 1, "Maximiser"});
        }
        Tab2.setModel(model2);

        JComboBox<String> comboBox = new JComboBox<>(new String[]{"Maximiser", "Minimiser"});
        Tab2.getColumnModel().getColumn(3).setCellEditor(new DefaultCellEditor(comboBox));
    }

    public void runMethodeFun() {


        resultText.setText("");

        resultText.append("╔═════════════════════════════════╗\n");
        resultText.append("║              ELECTRE I          ║\n");
        resultText.append("╚═════════════════════════════════╝\n\n");

        for (int i = 0; i < N1; i++) {
            for (int j = 0; j < N2; j++) {
                try {
                    Mat[i][j] = Double.parseDouble(MatPe.getValueAt(i, j).toString());
                } catch (NumberFormatException e) {
                    Mat[i][j] = 0;
                }
            }
        }

       

        double[] weights = new double[N2];
        boolean[] isMax = new boolean[N2];
        double totalWeight = 0;

        for (int j = 0; j < N2; j++) {
            try {
                weights[j] = Double.parseDouble(Tab2.getValueAt(j, 2).toString());
                totalWeight += weights[j];
            } catch (NumberFormatException e) {
                weights[j] = 1;
                totalWeight += 1;
            }
            String type = Tab2.getValueAt(j, 3).toString();
            isMax[j] = type.equals("Maximiser");
        }

        for (int j = 0; j < N2; j++) {
            weights[j] = weights[j] / totalWeight;
        }

        resultText.append("► Matrice des Performances:\n");
        resultText.append("   ");
        for (int j = 0; j < N2; j++) {
            resultText.append(String.format("C%-8d", j + 1));
        }
        resultText.append("\n");
        for (int i = 0; i < N1; i++) {
            resultText.append(String.format("A%d: ", i + 1));
            for (int j = 0; j < N2; j++) {
                resultText.append(String.format("%-9.2f", Mat[i][j]));
            }
            resultText.append("\n");
        }

        resultText.append("\n► Poids normalisés: ");
        for (int j = 0; j < N2; j++) {
            resultText.append(String.format("w%d=%.3f  ", j + 1, weights[j]));
        }
        resultText.append("\n");

        resultText.append("► Seuil de concordance (c): " + scC + "\n");
        resultText.append("► Seuil de discordance (d): " + sdD + "\n\n");

        double[][] concordance = new double[N1][N1];

        for (int a = 0; a < N1; a++) {
            for (int b = 0; b < N1; b++) {
                if (a != b) {
                    double sum = 0;
                    for (int j = 0; j < N2; j++) {
                        boolean aBetterOrEqual;
                        if (isMax[j]) {
                            aBetterOrEqual = Mat[a][j] >= Mat[b][j];
                        } else {
                            aBetterOrEqual = Mat[a][j] <= Mat[b][j];
                        }
                        if (aBetterOrEqual) {
                            sum += weights[j];
                        }
                    }
                    concordance[a][b] = sum;
                }
            }
        }

        resultText.append("► Matrice de Concordance:\n");
        resultText.append("      ");
        for (int b = 0; b < N1; b++) {
            resultText.append(String.format("A%-6d", b + 1));
        }
        resultText.append("\n");
        for (int a = 0; a < N1; a++) {
            resultText.append(String.format("A%d:   ", a + 1));
            for (int b = 0; b < N1; b++) {
                if (a == b) {
                    resultText.append("  -    ");
                } else {
                    resultText.append(String.format("%.3f  ", concordance[a][b]));
                }
            }
            resultText.append("\n");
        }

        double[][] discordance = new double[N1][N1];

        double[] range = new double[N2];
        for (int j = 0; j < N2; j++) {
            double min = Mat[0][j], max = Mat[0][j];
            for (int i = 1; i < N1; i++) {
                if (Mat[i][j] < min) {
                    min = Mat[i][j];
                }
                if (Mat[i][j] > max) {
                    max = Mat[i][j];
                }
            }
            range[j] = (max - min) > 0 ? (max - min) : 1;
        }

        for (int a = 0; a < N1; a++) {
            for (int b = 0; b < N1; b++) {
                if (a != b) {
                    double maxDisc = 0;
                    for (int j = 0; j < N2; j++) {
                        double diff;
                        if (isMax[j]) {
                            diff = (Mat[b][j] - Mat[a][j]) / range[j];
                        } else {
                            diff = (Mat[a][j] - Mat[b][j]) / range[j];
                        }
                        if (diff > maxDisc) {
                            maxDisc = diff;
                        }
                    }
                    discordance[a][b] = Math.max(0, maxDisc);
                }
            }
        }

        resultText.append("\n► Matrice de Discordance:\n");
        resultText.append("      ");
        for (int b = 0; b < N1; b++) {
            resultText.append(String.format("A%-6d", b + 1));
        }
        resultText.append("\n");
        for (int a = 0; a < N1; a++) {
            resultText.append(String.format("A%d:   ", a + 1));
            for (int b = 0; b < N1; b++) {
                if (a == b) {
                    resultText.append("  -    ");
                } else {
                    resultText.append(String.format("%.3f  ", discordance[a][b]));
                }
            }
            resultText.append("\n");
        }

        int[][] dominance = new int[N1][N1];

        for (int a = 0; a < N1; a++) {
            for (int b = 0; b < N1; b++) {
                if (a != b) {
                    if (concordance[a][b] >= scC && discordance[a][b] <= sdD) {
                        dominance[a][b] = 1;
                    }
                }
            }
        }

        resultText.append("\n► Matrice de Surclassement (Dominance):\n");
        resultText.append("      ");
        for (int b = 0; b < N1; b++) {
            resultText.append(String.format("A%-4d", b + 1));
        }
        resultText.append("\n");
        for (int a = 0; a < N1; a++) {
            resultText.append(String.format("A%d:   ", a + 1));
            for (int b = 0; b < N1; b++) {
                if (a == b) {
                    resultText.append("  -  ");
                } else {
                    resultText.append(String.format("  %d  ", dominance[a][b]));
                }
            }
            resultText.append("\n");
        }

        resultText.append("\n╔═══════════════════════════════╗\n");
        resultText.append("║          RÉSULTATS FINAUX       ║\n");
        resultText.append("╚═════════════════════════════════╝\n\n");

        int[] dominates = new int[N1];
        int[] dominated = new int[N1];

        for (int a = 0; a < N1; a++) {
            for (int b = 0; b < N1; b++) {
                if (dominance[a][b] == 1) {
                    dominates[a]++;
                    dominated[b]++;
                }
            }
        }

        resultText.append("► Analyse des alternatives:\n");
        StringBuilder kernel = new StringBuilder();
        for (int i = 0; i < N1; i++) {
            String altName = alternativeFields[i].getText();
            resultText.append(String.format("   A%d (%s): surclasse %d alternative(s), surclassée par %d\n",
                    i + 1, altName, dominates[i], dominated[i]));
            if (dominated[i] == 0) {
                if (kernel.length() > 0) {
                    kernel.append(", ");
                }
                kernel.append("A").append(i + 1).append(" (").append(altName).append(")");
            }
        }

        resultText.append("\n► NOYAU (Meilleures alternatives):\n");
        if (kernel.length() > 0) {
            resultText.append("   ★ " + kernel.toString() + " ★\n");
        } else {
            resultText.append("   Aucune alternative dominante trouvée.\n");
        }

        resultText.append("\n══════════════════════════════════════════════════════════════\n");

        DefaultTableModel resultModel = new DefaultTableModel(
                new String[]{"Alternative", "Statut"}, 0
        );

        for (int i = 0; i < N1; i++) {
            String altName = alternativeFields[i].getText();
            String statut;
            if (dominated[i] == 0) {
                statut = "* RECOMMANDÉ";
            } else {
                statut = "Non retenu";
            }
            resultModel.addRow(new Object[]{altName, statut});
        }

        jTable1.setModel(resultModel);
        jTable1.setRowHeight(40);
        jTable1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        jTable1.getTableHeader().setBackground(new java.awt.Color(46, 204, 113));
        jTable1.getTableHeader().setForeground(java.awt.Color.WHITE);
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.setGridColor(new java.awt.Color(189, 195, 199));
        jTable1.setSelectionBackground(new java.awt.Color(171, 235, 198));
        jTable1.setSelectionForeground(java.awt.Color.BLACK);
        jTable1.setShowGrid(true);

        jTable1.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                String statut = (String) table.getValueAt(row, 1);

                if (!isSelected) {
                    if (statut.contains("RECOMMANDÉ")) {
                        c.setBackground(new java.awt.Color(212, 239, 223));
                        setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
                    } else {
                        c.setBackground(new java.awt.Color(250, 215, 215));
                        setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
                    }
                    c.setForeground(java.awt.Color.BLACK);
                } else {
                    c.setBackground(new java.awt.Color(171, 235, 198));
                    c.setForeground(java.awt.Color.BLACK);
                }

                if (column == 0) {
                    setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
                } else {
                    setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                }

                return c;
            }
        });

        drawResultsChart(dominates, dominated);
    }

    private void drawResultsChart(int[] dominates, int[] dominated) {
        jPanel10.removeAll();

        javax.swing.JPanel chartPanel = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(java.awt.Graphics g) {
                super.paintComponent(g);
                java.awt.Graphics2D g2d = (java.awt.Graphics2D) g;
                g2d.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                        java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

                int width = getWidth();
                int height = getHeight();
                int padding = 40;
                int barWidth = (width - 2 * padding) / N1;

                g2d.setColor(java.awt.Color.WHITE);
                g2d.fillRect(0, 0, width, height);

                g2d.setColor(new java.awt.Color(52, 152, 219));
                g2d.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
                String title = "Score des Alternatives (Dominance)";
                int titleWidth = g2d.getFontMetrics().stringWidth(title);
                g2d.drawString(title, (width - titleWidth) / 2, 20);

                int maxScore = 0;
                for (int i = 0; i < N1; i++) {
                    if (dominates[i] > maxScore) {
                        maxScore = dominates[i];
                    }
                }
                if (maxScore == 0) {
                    maxScore = 1;
                }
                int chartHeight = height - 80;

                for (int i = 0; i < N1; i++) {
                    int barHeight = dominates[i] == 0 ? 10 : (int) ((dominates[i] / (double) maxScore) * chartHeight);
                    int x = padding + i * barWidth + 10;
                    int y = height - padding - barHeight;

                    if (dominated[i] == 0) {
                        g2d.setColor(new java.awt.Color(46, 204, 113));
                    } else {
                        g2d.setColor(new java.awt.Color(231, 76, 60));
                    }

                    g2d.fillRect(x, y, barWidth - 20, barHeight);

                    g2d.setColor(new java.awt.Color(44, 62, 80));
                    g2d.drawRect(x, y, barWidth - 20, barHeight);

                    g2d.setColor(new java.awt.Color(44, 62, 80));
                    g2d.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
                    String score = String.valueOf(dominates[i]);
                    int scoreWidth = g2d.getFontMetrics().stringWidth(score);
                    g2d.drawString(score, x + (barWidth - 20 - scoreWidth) / 2, y - 5);

                    g2d.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 10));
                    String altName = "A" + (i + 1);
                    int nameWidth = g2d.getFontMetrics().stringWidth(altName);
                    g2d.drawString(altName, x + (barWidth - 20 - nameWidth) / 2, height - 15);
                }

                g2d.setColor(new java.awt.Color(149, 165, 166));
                g2d.drawLine(padding - 5, 30, padding - 5, height - padding);

                g2d.drawLine(padding - 5, height - padding, width - padding, height - padding);
            }
        };

        chartPanel.setPreferredSize(new java.awt.Dimension(350, 225));
        chartPanel.setBackground(java.awt.Color.WHITE);

        jPanel10.setLayout(new java.awt.BorderLayout());
        jPanel10.add(chartPanel, java.awt.BorderLayout.CENTER);
        jPanel10.revalidate();
        jPanel10.repaint();
    }

    public void exampleData() {

        NVAL1.setText("4");
        NVAL2.setText("3");
        jButton3ActionPerformed(null);

        MatPe.setValueAt(25000, 0, 0);
        MatPe.setValueAt(7, 0, 1);
        MatPe.setValueAt(15, 0, 2);
        MatPe.setValueAt(30000, 1, 0);
        MatPe.setValueAt(6, 1, 1);
        MatPe.setValueAt(14, 1, 2);
        MatPe.setValueAt(28000, 2, 0);
        MatPe.setValueAt(8, 2, 1);
        MatPe.setValueAt(13, 2, 2);
        MatPe.setValueAt(27000, 3, 0);
        MatPe.setValueAt(7, 3, 1);
        MatPe.setValueAt(16, 3, 2);

        alternativeFields[0].setText("Toyota Corolla");
        alternativeFields[1].setText("VW Golf");
        alternativeFields[2].setText("Renault Clio");
        alternativeFields[3].setText("Hyundai i20");

        Tab2.setValueAt(0.5, 0, 2);
        Tab2.setValueAt(0.3, 1, 2);
        Tab2.setValueAt(0.2, 2, 2);

        Tab2.setValueAt("Minimiser", 0, 3);
        Tab2.setValueAt("Maximiser", 1, 3);
        Tab2.setValueAt("Maximiser", 2, 3);

        Tab2.setValueAt("Prix", 0, 1);
        Tab2.setValueAt("Qualité", 1, 1);
        Tab2.setValueAt("Durabilité", 2, 1);
    }

    private void showWelcomeDialog() {
        String welcomeMessage = "<html><body style='width: 450px; padding: 10px; font-family: Segoe UI;'>"
                + "<h2 style='color: #2980B9; text-align: center;'>🎯 Bienvenue dans ELECTRE I</h2>"
                + "<hr style='border: 1px solid #3498DB;'>"
                + "<p style='font-size: 12px; line-height: 1.6;'>"
                + "<b style='color: #E74C3C;'>ELECTRE I</b> (ELimination Et Choix Traduisant la REalité) est une méthode "
                + "d'aide à la décision multicritère qui vous permet de :<br><br>"
                + "📊 <b>Comparer plusieurs alternatives</b> selon plusieurs critères<br>"
                + "⚖️ <b>Identifier les meilleures options</b> en tenant compte de vos préférences<br>"
                + "🎯 <b>Prendre des décisions objectives</b> basées sur des calculs mathématiques<br><br>"
                + "</p>"
                + "<h3 style='color: #27AE60;'>📝 Ce que vous allez faire :</h3>"
                + "<ol style='font-size: 11px; line-height: 1.8;'>"
                + "<li><b>Configuration</b> : Définir le nombre d'alternatives et de critères</li>"
                + "<li><b>Données</b> : Saisir les noms des alternatives, les performances et les poids des critères</li>"
                + "<li><b>Paramètres</b> : Ajuster les seuils de concordance et discordance</li>"
                + "<li><b>Résultats</b> : Visualiser les recommandations et l'analyse complète</li>"
                + "</ol>"
                + "<p style='font-size: 11px; color: #7F8C8D; margin-top: 15px;'>"
                + "💡 <i>Astuce : Utilisez le bouton \"Example\" dans l'onglet Données pour voir un exemple complet!</i>"
                + "</p>"
                + "</body></html>";

        JOptionPane.showMessageDialog(this,
                welcomeMessage,
                "Guide d'utilisation - ELECTRE I",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainApp.class.getName());

    /**
     * Creates new form MainApp
     */
    public MainApp() {
        initComponents();

        jTabbedPane5.setEnabledAt(1, false);
        jTabbedPane5.setEnabledAt(2, false);
        jTabbedPane5.setEnabledAt(3, false);

        jPanel1.setBackground(new java.awt.Color(236, 240, 241));
        jPanel2.setBackground(new java.awt.Color(236, 240, 241));
        jPanel3.setBackground(new java.awt.Color(236, 240, 241));
        jPanel7.setBackground(new java.awt.Color(236, 240, 241));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        NomsAlternativesPanel.setBackground(new java.awt.Color(255, 255, 255));

        setupParametersTab();
        setupTables();
        setupTabChangeListener();
    }

    private void setupTabChangeListener() {
        jTabbedPane5.addChangeListener(e -> {
            if (jTabbedPane5.getSelectedIndex() == 1 && !dataTabTipShown) {
                dataTabTipShown = true;
                javax.swing.SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(this,
                            "<html><body style='width: 350px; padding: 10px;'>"
                            + "<h3 style='color: #2980b9;'>💡 Astuce pour modifier les données</h3>"
                            + "<p style='font-size: 12px; line-height: 1.5;'>"
                            + "<b>Pour modifier les données dans les tableaux:</b><br><br>"
                            + "🖱️ <b>Double-cliquez</b> sur la cellule que vous souhaitez modifier<br><br>"
                            + "✏️ Après le double-clic, vous pouvez écrire directement<br><br>"
                            + "✅ Appuyez sur <b>Entrée</b> pour enregistrer la modification<br><br>"
                            + "📝 Cela s'applique à:<br>"
                            + "   • Tableau des critères (Noms, Poids, Type)<br>"
                            + "   • Matrice des performances (valeurs des alternatives)"
                            + "</p>"
                            + "</body></html>",
                            "Astuce - Conseil",
                            JOptionPane.INFORMATION_MESSAGE);
                });
            }
        });
    }

    private void setupTables() {
        MatPe.setRowHeight(30);
        MatPe.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        MatPe.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        MatPe.getTableHeader().setBackground(new java.awt.Color(52, 152, 219));
        MatPe.getTableHeader().setForeground(java.awt.Color.WHITE);
        MatPe.setGridColor(new java.awt.Color(189, 195, 199));
        MatPe.setSelectionBackground(new java.awt.Color(174, 214, 241));

        Tab2.setRowHeight(30);
        Tab2.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        Tab2.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        Tab2.getTableHeader().setBackground(new java.awt.Color(46, 204, 113));
        Tab2.getTableHeader().setForeground(java.awt.Color.WHITE);
        Tab2.setGridColor(new java.awt.Color(189, 195, 199));
        Tab2.setSelectionBackground(new java.awt.Color(171, 235, 198));

        jTable1.setRowHeight(35);
        jTable1.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));
        jTable1.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        jTable1.getTableHeader().setBackground(new java.awt.Color(46, 204, 113));
        jTable1.getTableHeader().setForeground(java.awt.Color.WHITE);
        jTable1.setGridColor(new java.awt.Color(189, 195, 199));
        jTable1.setSelectionBackground(new java.awt.Color(171, 235, 198));
    }

    private void setupParametersTab() {
        JLabel titleLabel = new JLabel("<html><b style='color:#2980B9; font-size:16px;'>Paramètres de la Méthode ELECTRE I</b></html>");

        JLabel descLabel = new JLabel("<html><div style='width:700px;'>"
                + "<b style='color:#2980B9;'>Seuil de concordance (c)</b> : Proportion minimale de critères pour lesquels une alternative "
                + "doit être au moins aussi bonne qu'une autre pour la surclasser. <b>Valeur recommandée: 0.6 à 0.8</b><br><br>"
                + "<b style='color:#2980B9;'>Seuil de discordance (d)</b> : Désaccord maximum toléré sur un critère. "
                + "<b>Valeur recommandée: 0.2 à 0.4</b>"
                + "</div></html>");

        jPanel3.add(titleLabel);
        jPanel3.add(descLabel);

        titleLabel.setBounds(50, 20, 600, 30);
        descLabel.setBounds(50, 60, 800, 80);

        jPanel3.setLayout(null);

        jLabel3.setBounds(50, 180, 200, 25);
        SC.setBounds(260, 180, 400, 50);
        scLabel.setBounds(680, 190, 60, 25);

        jLabel4.setBounds(50, 280, 200, 25);
        SD.setBounds(260, 280, 400, 50);
        sdLabel.setBounds(680, 290, 60, 25);

        runMethod.setBounds(300, 380, 300, 40);

        jPanel3.add(jLabel3);
        jPanel3.add(SC);
        jPanel3.add(scLabel);
        jPanel3.add(jLabel4);
        jPanel3.add(SD);
        jPanel3.add(sdLabel);
        jPanel3.add(runMethod);

        SC.setMinimum(50);
        SC.setMaximum(100);
        SC.setValue(70);
        SC.setMajorTickSpacing(10);
        SC.setMinorTickSpacing(5);
        SC.setPaintTicks(true);
        SC.setPaintLabels(true);

        SD.setMinimum(0);
        SD.setMaximum(100);
        SD.setValue(30);
        SD.setMajorTickSpacing(20);
        SD.setMinorTickSpacing(5);
        SD.setPaintTicks(true);
        SD.setPaintLabels(true);

        jLabel3.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        jLabel3.setForeground(new java.awt.Color(41, 128, 185));
        jLabel4.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 14));
        jLabel4.setForeground(new java.awt.Color(41, 128, 185));

        scLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        scLabel.setForeground(new java.awt.Color(41, 128, 185));
        sdLabel.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 16));
        sdLabel.setForeground(new java.awt.Color(41, 128, 185));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane5 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        NVAL1 = new javax.swing.JTextField();
        NVAL2 = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jButton4 = new javax.swing.JButton();
        NomsAlternativesPanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        MatPe = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        Tab2 = new javax.swing.JTable();
        exampleBtn = new javax.swing.JButton();
        LoadData = new javax.swing.JButton();
        SaveData = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        SC = new javax.swing.JSlider();
        SD = new javax.swing.JSlider();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        runMethod = new javax.swing.JButton();
        scLabel = new javax.swing.JLabel();
        sdLabel = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        resultText = new javax.swing.JTextArea();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        saveResult = new javax.swing.JButton();
        jPanel10 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        helpScrollPane = new javax.swing.JScrollPane();
        helpMainPanel = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel1.setText("Nombre d'alternatives :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Nombre de critères :");

        NVAL1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        NVAL1.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NVAL1.setText("3");
        NVAL1.setToolTipText("");
        NVAL1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NVAL1ActionPerformed(evt);
            }
        });

        NVAL2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        NVAL2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        NVAL2.setText("3");
        NVAL2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NVAL2ActionPerformed(evt);
            }
        });

        jButton3.setBackground(new java.awt.Color(46, 204, 113));
        jButton3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton3.setText("Créer la Matrice de Décision ->");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Configuration du Problème de Décision");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel9.setText("<html><p style='width:400px'>Définissez le nombre d'alternatives (options à comparer)                  + et le nombre de critères (caractéristiques d'évaluation) pour votre problème de décision.</p></html>");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap(25992, Short.MAX_VALUE)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(jPanel1Layout.createSequentialGroup()
                                                        .addComponent(NVAL2, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addContainerGap())
                                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                                        .addComponent(NVAL1, javax.swing.GroupLayout.PREFERRED_SIZE, 236, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(328, 328, 328)))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 437, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(331, 331, 331))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                .addGap(260, 260, 260))))
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(jLabel8)
                                .addGap(28, 28, 28)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(28, 28, 28)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(NVAL1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(42, 42, 42)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(NVAL2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel2))
                                .addGap(52, 52, 52)
                                .addComponent(jButton3)
                                .addContainerGap(360, Short.MAX_VALUE))
        );

        jTabbedPane5.addTab("Configuration", jPanel1);

        jButton4.setBackground(new java.awt.Color(46, 204, 113));
        jButton4.setText("Valider et Continuer");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        NomsAlternativesPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(52, 152, 219), 2), "Liste des Alternatives", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13), new java.awt.Color(52, 152, 219))); // NOI18N

        jLabel5.setText("A1");

        javax.swing.GroupLayout NomsAlternativesPanelLayout = new javax.swing.GroupLayout(NomsAlternativesPanel);
        NomsAlternativesPanel.setLayout(NomsAlternativesPanelLayout);
        NomsAlternativesPanelLayout.setHorizontalGroup(
                NomsAlternativesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NomsAlternativesPanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel5)
                                .addGap(32, 32, 32)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(64, Short.MAX_VALUE))
        );
        NomsAlternativesPanelLayout.setVerticalGroup(
                NomsAlternativesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(NomsAlternativesPanelLayout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addGroup(NomsAlternativesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel5)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(132, Short.MAX_VALUE))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 76, 60), 2),
                "Matrice des Performances",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Segoe UI", 1, 14),
                new java.awt.Color(231, 76, 60)));

        MatPe.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{
                    {},
                    {},
                    {},
                    {}
                },
                new String[]{}
        ));
        jScrollPane1.setViewportView(MatPe);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(25, 25, 25)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 767, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(28, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
                jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 246, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
        );

        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(52, 152, 219), 2),
                "Configuration des Critères (Noms, Poids et Type)",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Segoe UI", 1, 14),
                new java.awt.Color(52, 152, 219)));

        Tab2.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{
                    {},
                    {},
                    {},
                    {}
                },
                new String[]{}
        ));
        jScrollPane2.setViewportView(Tab2);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 919, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(51, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
                jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(47, Short.MAX_VALUE))
        );

        exampleBtn.setBackground(new java.awt.Color(241, 196, 15));
        exampleBtn.setText("Exemple");
        exampleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exampleBtnActionPerformed(evt);
            }
        });

        LoadData.setBackground(new java.awt.Color(0, 153, 0));
        LoadData.setText("Charger Données");
        LoadData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoadDataActionPerformed(evt);
            }
        });

        SaveData.setBackground(new java.awt.Color(230, 126, 34));
        SaveData.setText("Sauvegarder");
        SaveData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveDataActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(exampleBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(LoadData, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(SaveData, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton4, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(36, 36, 36))
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(37, 37, 37)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                                .addComponent(NomsAlternativesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25679, Short.MAX_VALUE)
                                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(28, 28, 28))))
        );
        jPanel2Layout.setVerticalGroup(
                jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(26, 26, 26)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(LoadData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(SaveData, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jButton4, javax.swing.GroupLayout.DEFAULT_SIZE, 29, Short.MAX_VALUE)
                                        .addComponent(exampleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(NomsAlternativesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(73, 73, 73))
        );

        jTabbedPane5.addTab("Données", jPanel2);

        SC.setValue(70);
        SC.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                SCStateChanged(evt);
            }
        });

        SD.setMaximum(100);
        SD.setValue(30);
        SD.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                SDStateChanged(evt);
            }
        });

        jLabel3.setText("Seuil de concordance (c) :");

        jLabel4.setText("Seuil de discordance (d) :");

        runMethod.setBackground(new java.awt.Color(46, 204, 113));
        runMethod.setText(">>> Exécuter ELECTRE I <<<");
        runMethod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                runMethodActionPerformed(evt);
            }
        });

        scLabel.setText("0.70");

        sdLabel.setText("0.30");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                .addContainerGap(25787, Short.MAX_VALUE)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(46, 46, 46))
                                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(58, 58, 58)))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(SC, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(SD, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 402, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(sdLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(scLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(338, 338, 338))
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(328, 328, 328)
                                .addComponent(runMethod, javax.swing.GroupLayout.PREFERRED_SIZE, 359, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
                jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(213, 213, 213)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(SC, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel3)
                                        .addComponent(scLabel))
                                .addGap(76, 76, 76)
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(SD, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel4)
                                        .addComponent(sdLabel))
                                .addGap(60, 60, 60)
                                .addComponent(runMethod)
                                .addContainerGap(314, Short.MAX_VALUE))
        );

        jTabbedPane5.addTab("Paramètres", jPanel3);

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 204, 113), 2),
                "Résultats Détaillés",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Segoe UI", 1, 14),
                new java.awt.Color(46, 204, 113)));

        resultText.setBackground(new java.awt.Color(45, 52, 54));
        resultText.setColumns(20);
        resultText.setFont(new java.awt.Font("Monospaced", 0, 14));
        resultText.setForeground(new java.awt.Color(178, 190, 195));
        resultText.setRows(5);
        jScrollPane3.setViewportView(resultText);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 751, Short.MAX_VALUE)
                                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
                jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 482, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(60, Short.MAX_VALUE))
        );

        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(155, 89, 182), 2),
                "Graphique de Comparaison",
                javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
                javax.swing.border.TitledBorder.DEFAULT_POSITION,
                new java.awt.Font("Segoe UI", 1, 14),
                new java.awt.Color(155, 89, 182)));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{
                    {},
                    {},
                    {},
                    {}
                },
                new String[]{}
        ));
        jScrollPane4.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createSequentialGroup()
                                .addContainerGap(23, Short.MAX_VALUE)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 285, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
                jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 211, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(16, Short.MAX_VALUE))
        );

        jButton1.setBackground(new java.awt.Color(155, 89, 182));
        jButton1.setText("Nouvelle Analyse");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        saveResult.setBackground(new java.awt.Color(241, 196, 15));
        saveResult.setText("Enregistrer Résultat");
        saveResult.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveResultActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
                jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel10Layout.setVerticalGroup(
                jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGap(0, 236, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
                jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel7Layout.createSequentialGroup()
                                .addContainerGap(8, Short.MAX_VALUE)
                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addGap(34, 34, 34)
                                                .addComponent(jButton1)
                                                .addGap(18, 18, 18)
                                                .addComponent(saveResult, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                        .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                        .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                                .addGap(0, 25657, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
                jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addGap(15, 15, 15)
                                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                                        .addComponent(jButton1)
                                                        .addComponent(saveResult))
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel7Layout.createSequentialGroup()
                                                .addContainerGap()
                                                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addContainerGap(149, Short.MAX_VALUE))
        );

        jTabbedPane5.addTab("Résultats", jPanel7);

        jPanel9.setBackground(new java.awt.Color(245, 245, 250));
        jPanel9.setBorder(javax.swing.BorderFactory.createTitledBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(41, 128, 185), 3),
                "Guide d'Utilisation - Méthode ELECTRE I",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new java.awt.Font("Segoe UI", 1, 18),
                new java.awt.Color(41, 128, 185)));

        helpScrollPane = new javax.swing.JScrollPane();
        helpMainPanel = new javax.swing.JPanel();
        helpMainPanel.setLayout(new javax.swing.BoxLayout(helpMainPanel, javax.swing.BoxLayout.Y_AXIS));
        helpMainPanel.setBackground(new java.awt.Color(245, 245, 250));
        helpMainPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 30, 20, 30));

        javax.swing.JLabel titleLabel = new javax.swing.JLabel("Guide Complet d'Utilisation");
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 22));
        titleLabel.setForeground(new java.awt.Color(41, 128, 185));
        titleLabel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        helpMainPanel.add(titleLabel);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(15));

        javax.swing.JPanel infoBox = createInfoPanel(
                "Objectif de la Méthode ELECTRE I",
                "ELECTRE I (ELimination Et Choix Traduisant la REalité) est une méthode d'aide \n"
                + "à la décision multicritère qui permet de comparer plusieurs alternatives selon \n"
                + "différents critères et d'identifier les meilleures solutions possibles.",
                new java.awt.Color(230, 240, 255),
                new java.awt.Color(41, 128, 185));
        helpMainPanel.add(infoBox);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(20));

        javax.swing.JLabel stepsTitle = new javax.swing.JLabel("Processus d'Analyse en 4 Étapes");
        stepsTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        stepsTitle.setForeground(new java.awt.Color(142, 68, 173));
        stepsTitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        helpMainPanel.add(stepsTitle);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(15));

        helpMainPanel.add(createStepPanel("Etape 1 - Configuration",
                new String[]{
                    "Saisir le nombre d'alternatives à comparer (minimum 2)",
                    "Saisir le nombre de critères d'évaluation (minimum 1)",
                    "Cliquer sur 'Créer la Matrice de Décision' pour continuer",
                    "Utiliser 'Exemple' pour charger des données de test"
                }));
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(12));

        helpMainPanel.add(createStepPanel("Etape 2 - Saisie des Données",
                new String[]{
                    "Donner des noms significatifs aux alternatives (ex: Fournisseur A, Produit X)",
                    "Remplir la matrice de performances avec les valeurs numériques",
                    "Chaque cellule représente la performance d'une alternative sur un critère",
                    "Boutons disponibles: Exemple, Load Donne, Sauvegarder, Valider"
                }));
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(12));

        helpMainPanel.add(createStepPanel("Etape 3 - Paramétrage",
                new String[]{
                    "Nommer chaque critère (ex: Coût, Qualité, Délai)",
                    "Attribuer un poids à chaque critère (entre 0 et 1, total = 1)",
                    "Sélectionner le type: 'max' (avantage) ou 'min' (coût)",
                    "Ajuster les seuils de concordance (0.6-0.8) et discordance (0.2-0.4)",
                    "Cliquer sur 'Exécuter' pour lancer l'analyse"
                }));
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(12));

        helpMainPanel.add(createStepPanel("Etape 4 - Résultats",
                new String[]{
                    "Tableau des résultats: alternatives en vert (recommandées) ou rouge (rejetées)",
                    "Graphique à barres: visualisation des scores de domination",
                    "Détails techniques: matrices de concordance, discordance et surclassement",
                    "Bouton 'Enregistrer': sauvegarder le rapport complet en fichier texte",
                    "Bouton 'Nouvelle Analyse': réinitialiser pour recommencer"
                }));
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(20));

        javax.swing.JLabel theoryTitle = new javax.swing.JLabel("Principes Théoriques ELECTRE I");
        theoryTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        theoryTitle.setForeground(new java.awt.Color(142, 68, 173));
        theoryTitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        helpMainPanel.add(theoryTitle);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(15));

        javax.swing.JPanel theoryPanel = createInfoPanel(
                "Comment ça marche ?",
                "1. Concordance: Mesure le degré d'accord entre deux alternatives\n"
                + "   Plus la concordance est élevée, plus une alternative domine l'autre\n\n"
                + "2. Discordance: Mesure les désaccords majeurs sur certains critères\n"
                + "   Une forte discordance peut annuler une bonne concordance\n\n"
                + "3. Surclassement: Une alternative A surclasse B si:\n"
                + "   - Concordance(A,B) >= Seuil de concordance\n"
                + "   - Discordance(A,B) <= Seuil de discordance\n\n"
                + "4. Noyau (Solution): Ensemble des alternatives non dominées\n"
                + "   Ce sont les meilleures solutions selon les critères définis",
                new java.awt.Color(230, 240, 255),
                new java.awt.Color(41, 128, 185));
        helpMainPanel.add(theoryPanel);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(20));

        javax.swing.JLabel tipsTitle = new javax.swing.JLabel("Conseils Pratiques");
        tipsTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        tipsTitle.setForeground(new java.awt.Color(230, 126, 34));
        tipsTitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        helpMainPanel.add(tipsTitle);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(15));

        javax.swing.JPanel tipsPanel = createInfoPanel(
                "Points Importants",
                "Somme des poids doit égaler 1.0 exactement\n"
                + "Utiliser la même échelle pour toutes les valeurs d'un critère\n"
                + "Choisir 'max' pour les bénéfices (qualité, performance, satisfaction)\n"
                + "Choisir 'min' pour les coûts (prix, temps, risques)\n"
                + "Ajuster les seuils si trop ou pas assez d'alternatives recommandées\n"
                + "Sauvegarder régulièrement vos données avec le bouton 'Sauvegarder'\n"
                + "Minimum requis: 2 alternatives et 1 critère",
                new java.awt.Color(255, 243, 224),
                new java.awt.Color(230, 126, 34));
        helpMainPanel.add(tipsPanel);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(20));

        javax.swing.JLabel exampleTitle = new javax.swing.JLabel("Exemple Pratique");
        exampleTitle.setFont(new java.awt.Font("Segoe UI", 1, 18));
        exampleTitle.setForeground(new java.awt.Color(39, 174, 96));
        exampleTitle.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        helpMainPanel.add(exampleTitle);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(15));

        javax.swing.JPanel examplePanel = createInfoPanel(
                "Cas: Sélection d'un Fournisseur",
                "Alternatives: 3 fournisseurs (A, B, C)\n\n"
                + "Critères:\n"
                + "  Prix (min, poids: 0.4) - À minimiser\n"
                + "  Qualité (max, poids: 0.4) - À maximiser\n"
                + "  Délai de livraison (min, poids: 0.2) - À minimiser\n\n"
                + "Paramètres: Concordance = 0.7, Discordance = 0.3\n\n"
                + "Résultat: Le système identifiera automatiquement\n"
                + "le ou les fournisseurs offrant le meilleur compromis",
                new java.awt.Color(232, 248, 238),
                new java.awt.Color(39, 174, 96));
        helpMainPanel.add(examplePanel);
        helpMainPanel.add(javax.swing.Box.createVerticalStrut(25));

        javax.swing.JPanel footerPanel = new javax.swing.JPanel();
        footerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));
        footerPanel.setBackground(new java.awt.Color(52, 73, 94));
        footerPanel.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 60));
        javax.swing.JLabel footerLabel = new javax.swing.JLabel("Système d'Aide à la Décision Multicritère - ELECTRE I | Version 1.0 | 2025");
        footerLabel.setFont(new java.awt.Font("Segoe UI", 1, 13));
        footerLabel.setForeground(java.awt.Color.WHITE);
        footerPanel.add(footerLabel);
        helpMainPanel.add(footerPanel);

        helpScrollPane.setViewportView(helpMainPanel);
        helpScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        helpScrollPane.getVerticalScrollBar().setUnitIncrement(16);
        helpScrollPane.setBorder(null);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
                jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(helpScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 750, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
                jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(helpScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 700, Short.MAX_VALUE)
        );

        jTabbedPane5.addTab("Aide", jPanel9);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jTabbedPane5)
                                .addGap(600, 600, 600))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jTabbedPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 761, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(126, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (!validateConfiguration()) {
            return; // الرسالة تُعرض داخل validateConfiguration
        }

        N1 = Integer.parseInt(NVAL1.getText());
        N2 = Integer.parseInt(NVAL2.getText());
        Mat = new double[N1][N2];

        NomsAlternativesPanel.removeAll();
        NomsAlternativesPanel.setLayout(new GridLayout(N1, 2, 5, 10));
        alternativeFields = new JTextField[N1];

        for (int i = 0; i < N1; i++) {
            JLabel label = new JLabel("A" + (i + 1) + ":");
            label.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 12));
            alternativeFields[i] = new JTextField("Alternative " + (i + 1));
            NomsAlternativesPanel.add(label);
            NomsAlternativesPanel.add(alternativeFields[i]);
        }
        NomsAlternativesPanel.revalidate();
        NomsAlternativesPanel.repaint();

        String[] columnNames = new String[N2];
        for (int i = 0; i < N2; i++) {
            columnNames[i] = "C" + (i + 1);
        }

        DefaultTableModel model = new DefaultTableModel(columnNames, N1);
        MatPe.setModel(model);

        for (int i = 0; i < N1; i++) {
            for (int j = 0; j < N2; j++) {
                model.setValueAt("", i, j);
            }

        }
        generateTabConfig();

        jTabbedPane5.setEnabledAt(1, true);
        jTabbedPane5.setSelectedIndex(1);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed

        if (!readDecisionMatrix()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez remplir toutes les cellules de la matrice avec des nombres valides.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!validateWeights()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez entrer des poids valides (nombres positifs) pour tous les critères.",
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        jTabbedPane5.setEnabledAt(2, true);
        jTabbedPane5.setSelectedIndex(2);
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void runMethodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_runMethodActionPerformed
        scC = SC.getValue() / 100.0;
        sdD = SD.getValue() / 100.0;
        runMethodeFun();
        jTabbedPane5.setEnabledAt(3, true);
        jTabbedPane5.setSelectedIndex(3);
        // TODO add your handling code here:
    }//GEN-LAST:event_runMethodActionPerformed

    private void NVAL1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NVAL1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NVAL1ActionPerformed

    private void NVAL2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NVAL2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NVAL2ActionPerformed

    private void SCStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_SCStateChanged
        scLabel.setText(String.valueOf(SC.getValue() / 100.0));
        // TODO add your handling code here:
    }//GEN-LAST:event_SCStateChanged

    private void SDStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_SDStateChanged
        sdLabel.setText(String.valueOf(SD.getValue() / 100.0));
        // TODO add your handling code here:
    }//GEN-LAST:event_SDStateChanged

    private void exampleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exampleBtnActionPerformed
        boolean proceed = JOptionPane.showConfirmDialog(this,
                "Cette action va écraser toutes les données actuelles \n"
                + " nombre d'alternatives : 4, nombre de critères : 3, \n"
                + "Voulez-vous continuer?",
                "Confirmer l'exemple",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
        if (proceed) {
            exampleData();
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_exampleBtnActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        boolean check = JOptionPane.showConfirmDialog(this,
                "Cette action va réinitialiser toutes les données \n"
                + "Voulez-vous continuer?",
                "Confirmer Nouvelle Analyse",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;

        if (check) {
            NVAL1.setText("3");
            NVAL2.setText("3");

            resultText.setText("");

            MatPe.setModel(new DefaultTableModel());
            Tab2.setModel(new DefaultTableModel());
            jTable1.setModel(new DefaultTableModel());

            jTabbedPane5.setEnabledAt(1, false);
            jTabbedPane5.setEnabledAt(2, false);
            jTabbedPane5.setEnabledAt(3, false);

            jTabbedPane5.setSelectedIndex(0);
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void saveResultActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveResultActionPerformed
        boolean check = JOptionPane.showConfirmDialog(this,
                "Voulez-vous enregistrer les résultats dans un fichier texte?",
                "Confirmer Enregistrement",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
        if (check) {
            saveResultsToFile();
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_saveResultActionPerformed

    private void LoadDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoadDataActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Charger les données");
        fileChooser.setFileFilter(new FileNameExtensionFilter("Fichiers de données (*.dat)", "dat"));

        int userSelection = fileChooser.showOpenDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            java.io.File fileToLoad = fileChooser.getSelectedFile();

            try (java.io.BufferedReader reader = new java.io.BufferedReader(new java.io.FileReader(fileToLoad))) {
                String line = reader.readLine();
                if (line == null || !line.equals("ELECTRE_I_DATA")) {
                    JOptionPane.showMessageDialog(this,
                            "Format de fichier invalide!",
                            "Erreur",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                N1 = Integer.parseInt(reader.readLine());
                N2 = Integer.parseInt(reader.readLine());
                scC = Double.parseDouble(reader.readLine());
                sdD = Double.parseDouble(reader.readLine());

                NVAL1.setText(String.valueOf(N1));
                NVAL2.setText(String.valueOf(N2));

                jButton3ActionPerformed(null);

                for (int i = 0; i < N1; i++) {
                    alternativeFields[i].setText(reader.readLine());
                }

                Mat = new double[N1][N2];
                for (int i = 0; i < N1; i++) {
                    for (int j = 0; j < N2; j++) {
                        Mat[i][j] = Double.parseDouble(reader.readLine());
                        MatPe.setValueAt(Mat[i][j], i, j);
                    }
                }

                for (int j = 0; j < N2; j++) {
                    Tab2.setValueAt(reader.readLine(), j, 1);
                    Tab2.setValueAt(Double.parseDouble(reader.readLine()), j, 2);
                    Tab2.setValueAt(reader.readLine(), j, 3);
                }

                SC.setValue((int) (scC * 100));
                SD.setValue((int) (sdD * 100));

                jTabbedPane5.setSelectedIndex(2);

                JOptionPane.showMessageDialog(this,
                        "Les données ont été chargées avec succès!\n" + fileToLoad.getName(),
                        "Succès",
                        JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this,
                        "Erreur lors du chargement du fichier:\n" + e.getMessage(),
                        "Erreur",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_LoadDataActionPerformed

    private void SaveDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveDataActionPerformed
        if (N1 == 0 || N2 == 0) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez d'abord configurer le nombre d'alternatives et de critères!",
                    "Attention",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!readDecisionMatrix()) {
            JOptionPane.showMessageDialog(this,
                    "Veuillez remplir toutes les cellules de la matrice!",
                    "Attention",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        saveDataToFile();
    }//GEN-LAST:event_SaveDataActionPerformed

    // Helper methods for Help Panel
    private javax.swing.JPanel createInfoPanel(String title, String content, java.awt.Color bgColor, java.awt.Color borderColor) {
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new java.awt.BorderLayout(5, 5));
        panel.setBackground(bgColor);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(borderColor, 2),
                javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        panel.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 200));
        panel.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        javax.swing.JLabel titleLabel = new javax.swing.JLabel(title);
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        titleLabel.setForeground(borderColor);
        panel.add(titleLabel, java.awt.BorderLayout.NORTH);

        javax.swing.JTextArea textArea = new javax.swing.JTextArea(content);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(bgColor);
        textArea.setFont(new java.awt.Font("Segoe UI", 0, 13));
        textArea.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 0, 0, 0));
        panel.add(textArea, java.awt.BorderLayout.CENTER);

        return panel;
    }

    private javax.swing.JPanel createStepPanel(String title, String[] points) {
        javax.swing.JPanel panel = new javax.swing.JPanel();
        panel.setLayout(new java.awt.BorderLayout(5, 5));
        panel.setBackground(java.awt.Color.WHITE);
        panel.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(new java.awt.Color(221, 221, 221), 1),
                javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        panel.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, 150));
        panel.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);

        javax.swing.JLabel titleLabel = new javax.swing.JLabel(title);
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 14));
        titleLabel.setForeground(new java.awt.Color(241, 143, 1));
        panel.add(titleLabel, java.awt.BorderLayout.NORTH);

        javax.swing.JPanel contentPanel = new javax.swing.JPanel();
        contentPanel.setLayout(new javax.swing.BoxLayout(contentPanel, javax.swing.BoxLayout.Y_AXIS));
        contentPanel.setBackground(java.awt.Color.WHITE);
        contentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 0, 0, 0));

        for (String point : points) {
            javax.swing.JLabel label = new javax.swing.JLabel(point);
            label.setFont(new java.awt.Font("Segoe UI", 0, 12));
            label.setAlignmentX(java.awt.Component.LEFT_ALIGNMENT);
            contentPanel.add(label);
            contentPanel.add(javax.swing.Box.createVerticalStrut(3));
        }

        panel.add(contentPanel, java.awt.BorderLayout.CENTER);
        return panel;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(() -> {
            MainApp frame = new MainApp();
            frame.setVisible(true);
            // عرض رسالة الترحيب بعد ظهور النافذة
            javax.swing.SwingUtilities.invokeLater(() -> frame.showWelcomeDialog());
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton LoadData;
    private javax.swing.JButton SaveData;
    private javax.swing.JTable MatPe;
    private javax.swing.JTextField NVAL1;
    private javax.swing.JTextField NVAL2;
    private javax.swing.JPanel NomsAlternativesPanel;
    private javax.swing.JSlider SC;
    private javax.swing.JSlider SD;
    private javax.swing.JTable Tab2;
    private javax.swing.JButton exampleBtn;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane helpScrollPane;
    private javax.swing.JPanel helpMainPanel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTabbedPane jTabbedPane5;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextArea resultText;
    private javax.swing.JButton runMethod;
    private javax.swing.JButton saveResult;
    private javax.swing.JLabel scLabel;
    private javax.swing.JLabel sdLabel;
    // End of variables declaration//GEN-END:variables
}
