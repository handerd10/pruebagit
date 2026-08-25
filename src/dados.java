import java.util.Random;
import javax.swing.ImageIcon;
public class dados extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dados.class.getName());
  
    public dados() {
        initComponents();
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        imgdado1 = new javax.swing.JLabel();
        imgdado2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.setLayout(null);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        jLabel1.setText("juego de dados");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(274, 6, 345, 64);

        imgdado1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dado1.jpg"))); // NOI18N
        jPanel1.add(imgdado1);
        imgdado1.setBounds(20, 150, 420, 330);

        imgdado2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/dado2.png"))); // NOI18N
        jPanel1.add(imgdado2);
        imgdado2.setBounds(470, 150, 420, 330);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jButton1.setText("START");
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton1MouseClicked(evt);
            }
        });
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1);
        jButton1.setBounds(280, 510, 340, 60);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseClicked
        // TODO add your handling code here:
        
        Random rnd = new Random();
        int dado1 = 0;
        dado1 = ((int)(rnd.nextDouble()*6));
         int dado2 = 0;
        dado2 = ((int)(rnd.nextDouble()*6));
        if (dado1==0){
            imgdado1.setIcon(new ImageIcon(getClass().getResource("dado1.jpg")));
        }
        else if(dado1==1){
             imgdado1.setIcon(new ImageIcon(getClass().getResource("dado2.jpg")));
        }else if(dado1==2){
             imgdado1.setIcon(new ImageIcon(getClass().getResource("dado3.jpg")));
        }else if(dado1==3){
             imgdado1.setIcon(new ImageIcon(getClass().getResource("dado4.jpg")));
        }else if(dado1==4){
             imgdado1.setIcon(new ImageIcon(getClass().getResource("dado5.jpg")));
        }else if(dado1==5){
             imgdado1.setIcon(new ImageIcon(getClass().getResource("dado6.jpg")));
        }
        if (dado2==0){
            imgdado2.setIcon(new ImageIcon(getClass().getResource("dado1.jpg")));
        }
        else if(dado2==1){
             imgdado2.setIcon(new ImageIcon(getClass().getResource("dado2.jpg")));
        }else if(dado2==2){
             imgdado2.setIcon(new ImageIcon(getClass().getResource("dado3.jpg")));
        }else if(dado2==3){
             imgdado2.setIcon(new ImageIcon(getClass().getResource("dado4.jpg")));
        }else if(dado2==4){
             imgdado2.setIcon(new ImageIcon(getClass().getResource("dado5.jpg")));
        }else if(dado2==5){
             imgdado2.setIcon(new ImageIcon(getClass().getResource("dado6.jpg")));
        }
        
        
    }//GEN-LAST:event_jButton1MouseClicked

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new dados().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imgdado1;
    private javax.swing.JLabel imgdado2;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
