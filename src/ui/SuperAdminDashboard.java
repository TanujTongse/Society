/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import javax.swing.*;
import java.awt.*;
import utility.BDUtility;
import utility.SessionManager;

   public class SuperAdminDashboard extends javax.swing.JFrame {
     public SuperAdminDashboard() {
    initComponents();
    BDUtility.setImage(this,"/images/bga.jpeg", 950, 600);
      this.getRootPane().setBorder(BorderFactory.createMatteBorder(4,4,4,4, Color.orange));
    
//    setLocationRelativeTo(null);
//
//    setButtonSize(managebtn);
//    setButtonSize(societyadminbtn);
//    setButtonSize(vendorbtn);
//    setButtonSize(assignbtn);
//    setButtonSize(logoutbtn);
}

private void setButtonSize(JButton btn) {
    btn.setPreferredSize(new Dimension(180, 40));
    btn.setMaximumSize(new Dimension(180, 40));
    btn.setMinimumSize(new Dimension(180, 40));
}

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        managebtn = new javax.swing.JButton();
        societyadminbtn = new javax.swing.JButton();
        vendorbtn = new javax.swing.JButton();
        logoutbtn = new javax.swing.JButton();
        btnExit = new javax.swing.JButton();
        btnSignUp = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Super Admin Dashboard");

        managebtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        managebtn.setText("Manage Societies");
        managebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                managebtnActionPerformed(evt);
            }
        });

        societyadminbtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        societyadminbtn.setText("Create Society Admin");
        societyadminbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                societyadminbtnActionPerformed(evt);
            }
        });

        vendorbtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        vendorbtn.setText("Manage Vendors");
        vendorbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                vendorbtnActionPerformed(evt);
            }
        });

        logoutbtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        logoutbtn.setText("Logout");
        logoutbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                logoutbtnActionPerformed(evt);
            }
        });

        btnExit.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnExit.setText("X");
        btnExit.setToolTipText("");
        btnExit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExitActionPerformed(evt);
            }
        });

        btnSignUp.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSignUp.setText("Sign-Up");
        btnSignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSignUpActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(293, 293, 293)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 308, Short.MAX_VALUE)
                .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(managebtn)
                .addGap(18, 18, 18)
                .addComponent(societyadminbtn)
                .addGap(18, 18, 18)
                .addComponent(vendorbtn)
                .addGap(30, 30, 30)
                .addComponent(btnSignUp)
                .addGap(27, 27, 27)
                .addComponent(logoutbtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnExit, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(managebtn)
                    .addComponent(societyadminbtn)
                    .addComponent(vendorbtn)
                    .addComponent(logoutbtn)
                    .addComponent(btnSignUp))
                .addContainerGap(514, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void vendorbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_vendorbtnActionPerformed
        new ManageVendorsFrame().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_vendorbtnActionPerformed

    private void societyadminbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_societyadminbtnActionPerformed
          new CreateSocietyAdminFrame().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_societyadminbtnActionPerformed

    private void logoutbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutbtnActionPerformed
       //SessionManager.logout();
    new Login().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_logoutbtnActionPerformed

    private void managebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_managebtnActionPerformed
        new ManageSocietiesFrame().setVisible(true);
    this.dispose();
    }//GEN-LAST:event_managebtnActionPerformed

    private void btnExitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExitActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnExitActionPerformed

    private void btnSignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSignUpActionPerformed
        new Users().setVisible(true);

    }//GEN-LAST:event_btnSignUpActionPerformed

     public static void main(String[] args) {
        new SuperAdminDashboard().setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnExit;
    private javax.swing.JButton btnSignUp;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton logoutbtn;
    private javax.swing.JButton managebtn;
    private javax.swing.JButton societyadminbtn;
    private javax.swing.JButton vendorbtn;
    // End of variables declaration//GEN-END:variables
}
