/*
 * ============================================================
 * ZERNYX Password Generator
 * ============================================================
 *
 * Creado por Matias Frutos · ZERNYX
 *
 * Herramienta de escritorio desarrollada en Java Swing para
 * generar contraseñas seguras de forma local.
 *
 * Versión visual corregida:
 * - Blanco y negro moderno
 * - Sin iconos rotos
 * - Sin paneles pisados
 * - Layout compacto
 * - Tarjetas limpias
 * - Botones modernos
 * - Slider funcional
 * - Copiado al portapapeles
 *
 * ============================================================
 */

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JSlider;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicProgressBarUI;
import javax.swing.plaf.basic.BasicSliderUI;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.security.SecureRandom;

public class ZernyxPasswordGenerator extends JFrame {

    private JTextField passwordField;
    private JSlider lengthSlider;
    private JLabel lengthValueLabel;

    private JCheckBox upperCheck;
    private JCheckBox lowerCheck;
    private JCheckBox numbersCheck;
    private JCheckBox symbolsCheck;

    private JLabel strengthLabel;
    private JLabel strengthDetailLabel;
    private JProgressBar strengthBar;

    private static final SecureRandom RANDOM = new SecureRandom();

    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final String SYMBOLS = "!@#$%^&*()-_=+[]{};:,.<>?/";

    private static final Color BLACK = new Color(10, 10, 12);
    private static final Color WHITE = new Color(255, 255, 255);
    private static final Color PAGE = new Color(245, 245, 246);
    private static final Color CARD = new Color(255, 255, 255);
    private static final Color SOFT = new Color(248, 248, 249);
    private static final Color LINE = new Color(214, 214, 218);
    private static final Color MUTED = new Color(85, 85, 92);

    public ZernyxPasswordGenerator() {
        configureWindow();
        buildLayout();
        generatePassword();
    }

    private void configureWindow() {
        setTitle("ZERNYX Password Generator");
        setSize(760, 560);
        setMinimumSize(new Dimension(720, 540));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        getContentPane().setBackground(PAGE);
    }

    private void buildLayout() {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setOpaque(false);
        root.setBorder(BorderFactory.createEmptyBorder(24, 28, 18, 28));

        root.add(createHeader(), BorderLayout.NORTH);
        root.add(createMainCard(), BorderLayout.CENTER);
        root.add(createFooter(), BorderLayout.SOUTH);

        add(root, BorderLayout.CENTER);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout(18, 0));
        header.setOpaque(false);
        header.setPreferredSize(new Dimension(100, 70));

        JPanel left = new JPanel(new BorderLayout(14, 0));
        left.setOpaque(false);

        ZLogo logo = new ZLogo();
        logo.setPreferredSize(new Dimension(58, 58));

        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 2));
        titles.setOpaque(false);

        JLabel title = new JLabel("ZERNYX Password Generator");
        title.setFont(new Font("SansSerif", Font.BOLD, 27));
        title.setForeground(BLACK);

        JLabel subtitle = new JLabel("Generador local de contraseñas seguras");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(MUTED);

        titles.add(title);
        titles.add(subtitle);

        left.add(logo, BorderLayout.WEST);
        left.add(titles, BorderLayout.CENTER);

        JLabel chip = new JLabel("LOCAL / OFFLINE", SwingConstants.CENTER);
        chip.setFont(new Font("SansSerif", Font.BOLD, 12));
        chip.setForeground(BLACK);
        chip.setPreferredSize(new Dimension(150, 38));
        chip.setBorder(new RoundLineBorder(BLACK, 20, 1));

        header.add(left, BorderLayout.WEST);
        header.add(chip, BorderLayout.EAST);

        return header;
    }

    private JPanel createMainCard() {
        RoundPanel card = new RoundPanel(CARD, BLACK, 24, 2);
        card.setLayout(new BorderLayout(0, 16));
        card.setBorder(BorderFactory.createEmptyBorder(22, 22, 22, 22));

        card.add(createPasswordBlock(), BorderLayout.NORTH);
        card.add(createMiddleBlock(), BorderLayout.CENTER);
        card.add(createStrengthBlock(), BorderLayout.SOUTH);

        return card;
    }

    private JPanel createPasswordBlock() {
        JPanel block = new JPanel(new BorderLayout(0, 12));
        block.setOpaque(false);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel label = new JLabel("Contraseña generada");
        label.setFont(new Font("SansSerif", Font.BOLD, 14));
        label.setForeground(BLACK);

        JLabel note = new JLabel("Sin historial local");
        note.setFont(new Font("SansSerif", Font.BOLD, 11));
        note.setForeground(MUTED);

        top.add(label, BorderLayout.WEST);
        top.add(note, BorderLayout.EAST);

        RoundPanel passwordBox = new RoundPanel(SOFT, LINE, 18, 1);
        passwordBox.setLayout(new BorderLayout(12, 0));
        passwordBox.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        passwordBox.setPreferredSize(new Dimension(100, 64));

        JLabel keyLabel = new JLabel("KEY", SwingConstants.CENTER);
        keyLabel.setFont(new Font("SansSerif", Font.BOLD, 12));
        keyLabel.setForeground(WHITE);
        keyLabel.setOpaque(true);
        keyLabel.setBackground(BLACK);
        keyLabel.setPreferredSize(new Dimension(52, 38));
        keyLabel.setBorder(new RoundLineBorder(BLACK, 14, 1));

        passwordField = new JTextField();
        passwordField.setEditable(false);
        passwordField.setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));
        passwordField.setBackground(SOFT);
        passwordField.setForeground(BLACK);
        passwordField.setFont(new Font("Consolas", Font.BOLD, 22));
        passwordField.setCaretColor(BLACK);

        passwordBox.add(keyLabel, BorderLayout.WEST);
        passwordBox.add(passwordField, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 3, 12, 0));
        buttons.setOpaque(false);

        ModernButton generateButton = new ModernButton("Generar", true);
        ModernButton copyButton = new ModernButton("Copiar", false);
        ModernButton clearButton = new ModernButton("Limpiar", false);

        generateButton.addActionListener(e -> generatePassword());
        copyButton.addActionListener(e -> copyPassword());
        clearButton.addActionListener(e -> clearPassword());

        buttons.add(generateButton);
        buttons.add(copyButton);
        buttons.add(clearButton);

        block.add(top, BorderLayout.NORTH);
        block.add(passwordBox, BorderLayout.CENTER);
        block.add(buttons, BorderLayout.SOUTH);

        return block;
    }

    private JPanel createMiddleBlock() {
        JPanel grid = new JPanel(new GridLayout(1, 2, 16, 0));
        grid.setOpaque(false);

        grid.add(createLengthCard());
        grid.add(createOptionsCard());

        return grid;
    }

    private JPanel createLengthCard() {
        RoundPanel card = new RoundPanel(SOFT, LINE, 20, 1);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);

        JLabel title = new JLabel("Longitud");
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(BLACK);

        lengthValueLabel = new JLabel("16", SwingConstants.CENTER);
        lengthValueLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        lengthValueLabel.setForeground(WHITE);
        lengthValueLabel.setOpaque(true);
        lengthValueLabel.setBackground(BLACK);
        lengthValueLabel.setPreferredSize(new Dimension(54, 36));
        lengthValueLabel.setBorder(new RoundLineBorder(BLACK, 14, 1));

        top.add(title, BorderLayout.WEST);
        top.add(lengthValueLabel, BorderLayout.EAST);

        JLabel desc = new JLabel("<html>Recomendado: usar 16 caracteres o más para credenciales técnicas.</html>");
        desc.setFont(new Font("SansSerif", Font.PLAIN, 12));
        desc.setForeground(MUTED);

        lengthSlider = new JSlider(4, 64, 16);
        lengthSlider.setOpaque(false);
        lengthSlider.setCursor(new Cursor(Cursor.HAND_CURSOR));
        lengthSlider.setUI(new ModernSliderUI(lengthSlider));
        lengthSlider.addChangeListener(e -> {
            lengthValueLabel.setText(String.valueOf(lengthSlider.getValue()));
            updateStrength();
        });

        JPanel quick = new JPanel(new GridLayout(1, 4, 8, 0));
        quick.setOpaque(false);

        ModernButton b12 = new ModernButton("12", false);
        ModernButton b16 = new ModernButton("16", false);
        ModernButton b24 = new ModernButton("24", false);
        ModernButton b32 = new ModernButton("32", false);

        b12.addActionListener(e -> setLength(12));
        b16.addActionListener(e -> setLength(16));
        b24.addActionListener(e -> setLength(24));
        b32.addActionListener(e -> setLength(32));

        quick.add(b12);
        quick.add(b16);
        quick.add(b24);
        quick.add(b32);

        JPanel center = new JPanel(new BorderLayout(0, 10));
        center.setOpaque(false);
        center.add(desc, BorderLayout.NORTH);
        center.add(lengthSlider, BorderLayout.CENTER);
        center.add(quick, BorderLayout.SOUTH);

        card.add(top, BorderLayout.NORTH);
        card.add(center, BorderLayout.CENTER);

        return card;
    }

    private JPanel createOptionsCard() {
        RoundPanel card = new RoundPanel(SOFT, LINE, 20, 1);
        card.setLayout(new BorderLayout(0, 12));
        card.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JLabel title = new JLabel("Composición");
        title.setFont(new Font("SansSerif", Font.BOLD, 17));
        title.setForeground(BLACK);

        JPanel checks = new JPanel(new GridBagLayout());
        checks.setOpaque(false);

        upperCheck = createCheck("Mayúsculas", "A-Z", true);
        lowerCheck = createCheck("Minúsculas", "a-z", true);
        numbersCheck = createCheck("Números", "0-9", true);
        symbolsCheck = createCheck("Símbolos", "# @ !", true);

        addOptionRow(checks, upperCheck, 0);
        addOptionRow(checks, lowerCheck, 1);
        addOptionRow(checks, numbersCheck, 2);
        addOptionRow(checks, symbolsCheck, 3);

        JLabel tip = new JLabel("Tip: combinar grupos mejora la seguridad.");
        tip.setFont(new Font("SansSerif", Font.BOLD, 11));
        tip.setForeground(MUTED);

        card.add(title, BorderLayout.NORTH);
        card.add(checks, BorderLayout.CENTER);
        card.add(tip, BorderLayout.SOUTH);

        return card;
    }

    private JCheckBox createCheck(String label, String suffix, boolean selected) {
        JCheckBox check = new JCheckBox(label + "    " + suffix);
        check.setSelected(selected);
        check.setOpaque(false);
        check.setForeground(BLACK);
        check.setFont(new Font("SansSerif", Font.BOLD, 13));
        check.setFocusPainted(false);
        check.setCursor(new Cursor(Cursor.HAND_CURSOR));
        check.addActionListener(e -> updateStrength());
        return check;
    }

    private void addOptionRow(JPanel panel, JCheckBox check, int row) {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 0, 7, 0);

        panel.add(check, gbc);
    }

    private JPanel createStrengthBlock() {
        JPanel block = new JPanel(new BorderLayout(0, 10));
        block.setOpaque(false);

        JPanel row = new JPanel(new BorderLayout());
        row.setOpaque(false);

        strengthLabel = new JLabel("Seguridad: sin evaluar");
        strengthLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        strengthLabel.setForeground(BLACK);

        strengthDetailLabel = new JLabel("Esperando configuración");
        strengthDetailLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        strengthDetailLabel.setForeground(MUTED);

        row.add(strengthLabel, BorderLayout.WEST);
        row.add(strengthDetailLabel, BorderLayout.EAST);

        strengthBar = new JProgressBar(0, 100);
        strengthBar.setValue(0);
        strengthBar.setPreferredSize(new Dimension(100, 12));
        strengthBar.setBorder(BorderFactory.createEmptyBorder());
        strengthBar.setBackground(new Color(232, 232, 235));
        strengthBar.setForeground(BLACK);
        strengthBar.setUI(new BasicProgressBarUI() {
            @Override
            protected Color getSelectionBackground() {
                return BLACK;
            }

            @Override
            protected Color getSelectionForeground() {
                return WHITE;
            }
        });

        block.add(row, BorderLayout.NORTH);
        block.add(strengthBar, BorderLayout.SOUTH);

        return block;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        footer.setPreferredSize(new Dimension(100, 24));

        JLabel left = new JLabel("Desarrollo realizado por Matias Frutos · ZERNYX");
        left.setFont(new Font("Consolas", Font.PLAIN, 11));
        left.setForeground(MUTED);

        JLabel right = new JLabel("v2.1 · Swing Edition");
        right.setFont(new Font("SansSerif", Font.BOLD, 11));
        right.setForeground(BLACK);

        footer.add(left, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);

        return footer;
    }

    private void setLength(int value) {
        lengthSlider.setValue(value);
        lengthValueLabel.setText(String.valueOf(value));
        updateStrength();
    }

    private void generatePassword() {
        if (
                passwordField == null ||
                lengthSlider == null ||
                upperCheck == null ||
                lowerCheck == null ||
                numbersCheck == null ||
                symbolsCheck == null
        ) {
            return;
        }

        int length = lengthSlider.getValue();

        StringBuilder source = new StringBuilder();
        StringBuilder password = new StringBuilder();

        if (upperCheck.isSelected()) {
            source.append(UPPERCASE);
            password.append(randomCharacter(UPPERCASE));
        }

        if (lowerCheck.isSelected()) {
            source.append(LOWERCASE);
            password.append(randomCharacter(LOWERCASE));
        }

        if (numbersCheck.isSelected()) {
            source.append(NUMBERS);
            password.append(randomCharacter(NUMBERS));
        }

        if (symbolsCheck.isSelected()) {
            source.append(SYMBOLS);
            password.append(randomCharacter(SYMBOLS));
        }

        if (source.length() == 0) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccioná al menos una opción.",
                    "Opciones incompletas",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        while (password.length() < length) {
            password.append(randomCharacter(source.toString()));
        }

        String finalPassword = shuffle(password.toString());

        if (finalPassword.length() > length) {
            finalPassword = finalPassword.substring(0, length);
        }

        passwordField.setText(finalPassword);
        updateStrength();
    }

    private char randomCharacter(String source) {
        return source.charAt(RANDOM.nextInt(source.length()));
    }

    private String shuffle(String text) {
        char[] chars = text.toCharArray();

        for (int i = chars.length - 1; i > 0; i--) {
            int j = RANDOM.nextInt(i + 1);

            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }

        return new String(chars);
    }

    private void updateStrength() {
        if (
                strengthLabel == null ||
                strengthDetailLabel == null ||
                strengthBar == null ||
                lengthSlider == null ||
                upperCheck == null ||
                lowerCheck == null ||
                numbersCheck == null ||
                symbolsCheck == null
        ) {
            return;
        }

        int length = lengthSlider.getValue();
        int groups = 0;

        if (upperCheck.isSelected()) groups++;
        if (lowerCheck.isSelected()) groups++;
        if (numbersCheck.isSelected()) groups++;
        if (symbolsCheck.isSelected()) groups++;

        int score = 0;

        if (length >= 8) score += 15;
        if (length >= 12) score += 20;
        if (length >= 16) score += 25;
        if (length >= 24) score += 15;

        score += groups * 10;

        if (groups == 0) score = 0;
        if (score > 100) score = 100;

        strengthBar.setValue(score);

        if (score < 40) {
            strengthLabel.setText("Seguridad: baja");
            strengthDetailLabel.setText("No recomendado");
        } else if (score < 75) {
            strengthLabel.setText("Seguridad: media");
            strengthDetailLabel.setText("Aceptable");
        } else {
            strengthLabel.setText("Seguridad: alta");
            strengthDetailLabel.setText("Nivel recomendado");
        }
    }

    private void copyPassword() {
        String password = passwordField.getText();

        if (password == null || password.trim().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Primero generá una contraseña.",
                    "Sin contraseña",
                    JOptionPane.INFORMATION_MESSAGE
            );
            return;
        }

        StringSelection selection = new StringSelection(password);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection, null);

        JOptionPane.showMessageDialog(
                this,
                "Contraseña copiada al portapapeles.",
                "Copiado correcto",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void clearPassword() {
        passwordField.setText("");
        strengthBar.setValue(0);
        strengthLabel.setText("Seguridad: sin evaluar");
        strengthDetailLabel.setText("Generá una nueva contraseña");
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception error) {
            System.out.println("No se pudo aplicar el look and feel.");
        }

        SwingUtilities.invokeLater(() -> {
            ZernyxPasswordGenerator app = new ZernyxPasswordGenerator();
            app.setVisible(true);
        });
    }

    static class RoundPanel extends JPanel {

        private final Color backgroundColor;
        private final Color borderColor;
        private final int radius;
        private final int borderSize;

        RoundPanel(Color backgroundColor, Color borderColor, int radius, int borderSize) {
            this.backgroundColor = backgroundColor;
            this.borderColor = borderColor;
            this.radius = radius;
            this.borderSize = borderSize;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            g2.setColor(backgroundColor);
            g2.fillRoundRect(0, 0, width - 1, height - 1, radius, radius);

            if (borderSize > 0) {
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(borderSize));
                g2.drawRoundRect(
                        borderSize / 2,
                        borderSize / 2,
                        width - borderSize - 1,
                        height - borderSize - 1,
                        radius,
                        radius
                );
            }

            g2.dispose();

            super.paintComponent(graphics);
        }
    }

    static class RoundLineBorder extends javax.swing.border.AbstractBorder {

        private final Color color;
        private final int radius;
        private final int thickness;

        RoundLineBorder(Color color, int radius, int thickness) {
            this.color = color;
            this.radius = radius;
            this.thickness = thickness;
        }

        @Override
        public Insets getBorderInsets(java.awt.Component component) {
            return new Insets(6, 12, 6, 12);
        }

        @Override
        public Insets getBorderInsets(java.awt.Component component, Insets insets) {
            insets.top = 6;
            insets.left = 12;
            insets.bottom = 6;
            insets.right = 12;
            return insets;
        }

        @Override
        public void paintBorder(java.awt.Component component, Graphics graphics, int x, int y, int width, int height) {
            Graphics2D g2 = (Graphics2D) graphics.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(thickness));
            g2.drawRoundRect(
                    x + thickness / 2,
                    y + thickness / 2,
                    width - thickness - 1,
                    height - thickness - 1,
                    radius,
                    radius
            );

            g2.dispose();
        }
    }

    static class ModernButton extends JButton {

        private final boolean primary;
        private boolean hover = false;

        ModernButton(String text, boolean primary) {
            super(text);
            this.primary = primary;

            setUI(new BasicButtonUI());
            setFont(new Font("SansSerif", Font.BOLD, 13));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(100, 42));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent event) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent event) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            Color bg;
            Color fg;

            if (primary) {
                bg = hover ? new Color(35, 35, 38) : BLACK;
                fg = WHITE;
            } else {
                bg = hover ? BLACK : WHITE;
                fg = hover ? WHITE : BLACK;
            }

            g2.setColor(bg);
            g2.fillRoundRect(0, 0, width - 1, height - 1, 16, 16);

            g2.setColor(BLACK);
            g2.setStroke(new BasicStroke(1));
            g2.drawRoundRect(0, 0, width - 1, height - 1, 16, 16);

            g2.dispose();

            setForeground(fg);
            super.paintComponent(graphics);
        }
    }

    static class ZLogo extends JComponent {

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int width = getWidth();
            int height = getHeight();

            g2.setColor(BLACK);
            g2.fillRoundRect(0, 0, width - 1, height - 1, 16, 16);

            g2.setColor(WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 28));

            FontMetrics fm = g2.getFontMetrics();
            String text = "Z";

            int x = (width - fm.stringWidth(text)) / 2;
            int y = ((height - fm.getHeight()) / 2) + fm.getAscent();

            g2.drawString(text, x, y);

            g2.dispose();
        }
    }

    static class ModernSliderUI extends BasicSliderUI {

        ModernSliderUI(JSlider slider) {
            super(slider);
        }

        @Override
        public void paintTrack(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int y = trackRect.y + trackRect.height / 2 - 3;
            int height = 6;

            g2.setColor(new Color(220, 220, 224));
            g2.fillRoundRect(trackRect.x, y, trackRect.width, height, 8, 8);

            int fillWidth = thumbRect.x + thumbRect.width / 2 - trackRect.x;

            g2.setColor(BLACK);
            g2.fillRoundRect(trackRect.x, y, fillWidth, height, 8, 8);

            g2.dispose();
        }

        @Override
        public void paintThumb(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();

            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int size = 18;
            int x = thumbRect.x + thumbRect.width / 2 - size / 2;
            int y = thumbRect.y + thumbRect.height / 2 - size / 2;

            g2.setColor(WHITE);
            g2.fillOval(x, y, size, size);

            g2.setColor(BLACK);
            g2.setStroke(new BasicStroke(3));
            g2.drawOval(x + 1, y + 1, size - 2, size - 2);

            g2.dispose();
        }
    }
}