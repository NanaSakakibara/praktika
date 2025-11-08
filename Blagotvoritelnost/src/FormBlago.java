/**
 *
 * @author Lebedeva Anna
 */
import java.awt.Graphics;
import java.awt.Image;
import java.io.IOException;
import javax.imageio.ImageIO;

public class FormBlago extends javax.swing.JFrame {
 
    private static FormBlago form;
    private static long last_frame_time;
    private static Image background;
    private static Image logo;
    private static Image venok;
    private static Image yolka;
    private static Image girlyanda;
    private static Image stay;
    private static float drop_left = 100;
    private static boolean show_stay = false;
    private static long stay_start_time = 0;
    private static float drop_v = 200; 
    private static int score;
    private static int goj;

    public FormBlago() {
        initComponents();
        initCustomComponents();
    }
    
    private void initCustomComponents() {
        form = this;
        
        try {
            background = ImageIO.read(FormBlago.class.getResourceAsStream("Задний фон.jpg"));
            logo = ImageIO.read(FormBlago.class.getResourceAsStream("Логотип.png"));
            venok = ImageIO.read(FormBlago.class.getResourceAsStream("Венок.png"));
            yolka = ImageIO.read(FormBlago.class.getResourceAsStream("Ёлка.png"));
            girlyanda = ImageIO.read(FormBlago.class.getResourceAsStream("Гирлянда.png"));
            stay = ImageIO.read(FormBlago.class.getResourceAsStream("Стоять.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        last_frame_time = System.nanoTime();
        

        buttonDonate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                if (!textFieldSumma.getText().isEmpty() && !textFieldSumma.getText().equals("Введите сумму")) {
                    show_stay = true;
                    stay_start_time = System.currentTimeMillis();
                    drop_left = form.getHeight();
                    drop_v = drop_v + 10;
                    score++;
                }
            }
        });
        

        javax.swing.JPanel customPanel = new javax.swing.JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                onRepaint(g);
                repaint();
            }
        };
        customPanel.setLayout(null);

        java.awt.Component[] components = getContentPane().getComponents();
        for (java.awt.Component component : components) {
            getContentPane().remove(component);
            customPanel.add(component);
            component.setBounds(component.getBounds());
        }
        
        setContentPane(customPanel);
        revalidate();
    }
    
    private static void onRepaint(Graphics g) {
        long current_time = System.nanoTime();
        float delta_time = (current_time - last_frame_time) * 0.000000001f;
        last_frame_time = current_time;
        
        g.drawImage(background, 0, 0, form.getWidth(), form.getHeight(), null);
        int logoX = (form.getWidth() - logo.getWidth(null)) / 2;
        g.drawImage(logo, logoX, 10, null);
        g.drawImage(venok, 10, 10, null);
        int yolkaX = 10 + venok.getWidth(null) + 5;
        g.drawImage(yolka, yolkaX, 10, null);
        int girlyandaX = form.getWidth() - girlyanda.getWidth(null) - 10;
        int girlyandaY = form.getHeight() - girlyanda.getHeight(null) - 10;
        g.drawImage(girlyanda, girlyandaX, girlyandaY, null);

        if (show_stay) {
            long current_millis = System.currentTimeMillis();
            long elapsed_time = current_millis - stay_start_time;
            
            if (elapsed_time < 10000) {
                if (drop_left > form.getHeight() - stay.getHeight(null) - 50) {
                    drop_left -= drop_v * delta_time;
                }
            } else {
                if (drop_left < form.getHeight()) {
                    drop_left += drop_v * delta_time;
                } else {
                    show_stay = false;
                }
            }
            
            int stayX = (form.getWidth() - stay.getWidth(null)) / 2;
            g.drawImage(stay, stayX, (int) drop_left, null);
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea2 = new javax.swing.JTextArea();
        textFieldComment1 = new javax.swing.JTextField();
        buttonDonate = new javax.swing.JButton();
        textFieldSumma = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        textFieldComment = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        textFieldFIO = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        jLabel1.setText("jLabel1");

        jTextArea2.setColumns(20);
        jTextArea2.setRows(5);
        jScrollPane2.setViewportView(jTextArea2);

        textFieldComment1.setText("Комментарий");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        buttonDonate.setText("Пожертвовать");

        textFieldSumma.setText("Введите сумму");
        textFieldSumma.setActionCommand("<Not Set>");

        jLabel2.setText("Сумма пожертвования:");

        textFieldComment.setText("Комментарий");

        jLabel3.setText("Комментарий (не обязтаельно)");

        textFieldFIO.setText("ФИО");

        jLabel4.setText("ФИО (не обязательно)");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(112, 112, 112)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addComponent(textFieldComment)
                        .addComponent(buttonDonate, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(textFieldSumma, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(textFieldFIO, javax.swing.GroupLayout.Alignment.TRAILING)))
                .addContainerGap(115, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(54, Short.MAX_VALUE)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textFieldSumma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addGap(2, 2, 2)
                .addComponent(textFieldFIO, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(3, 3, 3)
                .addComponent(jLabel3)
                .addGap(2, 2, 2)
                .addComponent(textFieldComment, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(buttonDonate, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                FormBlago form = new FormBlago();
                form.setSize(1200, 800);
                form.setLocationRelativeTo(null);
                form.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonDonate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextArea2;
    private javax.swing.JTextField textFieldComment;
    private javax.swing.JTextField textFieldComment1;
    private javax.swing.JTextField textFieldFIO;
    private javax.swing.JTextField textFieldSumma;
    // End of variables declaration//GEN-END:variables
}
