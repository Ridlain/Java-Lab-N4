package WhoWantsToBeAMillionaire;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.table.TableModel;

public class GameFrame extends javax.swing.JFrame {
    Random random = new Random();
    int level = 0;
    Question currentQuestion;
    private int numberOfUsedHints = 0;
    private boolean rightToMistake = false;
    String name;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GameFrame.class.getName());

    /**
     * Creates new form GameFrame
     */
    public GameFrame() {
        initComponents();
        StartGame();
    }
    
    //метод сохранения результатов в базу данных
    private void WriteScore(int score)
    {        
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection("jdbc:sqlite:WhoWantsToBeAMillionaire.db");

            Statement statmt = conn.createStatement();
            String query = "INSERT INTO ScoreTable (Name, Score) VALUES ('" + name + "', " + score + ");";
            ResultSet resSet = statmt.executeQuery(query);
            
            resSet.close();
            conn.close();
        } catch (Exception ex) {
            System.out.println(ex.toString());
        }
    }
    
    //метод чтения топ 10 игроков из БД
    private void ReadTopScores()
    {   
        try {
            scoreTable.removeAll();
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection("jdbc:sqlite:WhoWantsToBeAMillionaire.db");

            Statement statmt = conn.createStatement();
            String query = "SELECT Name, Score FROM ScoreTable ORDER BY Score DESC LIMIT 10";
            ResultSet resSet = statmt.executeQuery(query);
            int i = 0;
            while (resSet.next()) {
                String topName = resSet.getString("Name");
                int score = resSet.getInt("Score");
                TableModel model = scoreTable.getModel();
                model.setValueAt(topName, i, 0);
                model.setValueAt(score, i++, 1);
            }

            resSet.close();
            conn.close();
        } catch (Exception ex) {
            System.out.println(ex.toString());
        }
    }
    
    //метод чтения вопроса с заданным уровнем сложности из БД
    private Question ReadQuestion(int level)
    {        
        try {
            Class.forName("org.sqlite.JDBC");
            Connection conn = DriverManager.getConnection("jdbc:sqlite:WhoWantsToBeAMillionaire.db");

            Statement statmt = conn.createStatement();
            String query = "SELECT * FROM Questions WHERE Level = " + level  + " ORDER BY RANDOM() LIMIT 1";
            ResultSet resSet = statmt.executeQuery(query);
            Question question = new Question(
                            resSet.getString("Question"),
                            resSet.getString("Answer1"),
                            resSet.getString("Answer2"),
                            resSet.getString("Answer3"),
                            resSet.getString("Answer4"),
                            resSet.getString("RightAnswer"),
                            resSet.getInt("Level"));
            resSet.close();
            conn.close();
            
            return question;
        } catch (Exception ex) {
            System.out.println(ex.toString());
            return null;
        }
    }
    

    //метод отображения вопроса и ответов
    private void ShowQuestion(Question q)
    {
        labelQuestionText.setText(q.getText());
        buttonAnswer1.setText(q.getAnswer(1));
        buttonAnswer2.setText(q.getAnswer(2));
        buttonAnswer3.setText(q.getAnswer(3));
        buttonAnswer4.setText(q.getAnswer(4));
    }
    
    //метод NextStep
    private void NextStep()
    {
        JButton[] btns = new JButton[]{
            buttonAnswer1,
            buttonAnswer2, 
            buttonAnswer3,
            buttonAnswer4
        };
        
        for(JButton btn: btns)
            btn.setEnabled(true);
        
        level++;
        currentQuestion = ReadQuestion(level);
        ShowQuestion(currentQuestion);
        listLevel.setSelectedIndex(listLevel.getModel().getSize() - level);
    }

    //метод startGame
    private void StartGame()
    {
        level = 0;
        numberOfUsedHints = 0;
        rightToMistake = false;
        buttonFiftyFifty.setEnabled(true);
        buttonAudienceHelp.setEnabled(true);
        buttonCallFriend.setEnabled(true);
        buttonRightToMistake.setEnabled(true);
        buttonChangeQuestion.setEnabled(true);
        NextStep();
        do{
            name = JOptionPane.showInputDialog("Введите ваше имя: ");
        } while(name == null || name.length() == 0);
        ReadTopScores();
    }

    private void buttonAnswerPerformed(java.awt.event.ActionEvent evt) {
        if (currentQuestion.getRightAnswer().equals(evt.getActionCommand())) {
            if(level == 15) {
                JOptionPane.showMessageDialog(this, "Поздравляем, вы выиграли 3 000 000 рублей!");
                WriteScore(3000000);
                StartGame();
            }
            else
                NextStep();
        }
        else
        {
            if(!rightToMistake) {
                JOptionPane.showMessageDialog(this, "Неверный ответ! Вы проиграли!");
                WriteScore(0);
                StartGame();
            }
            else {
                JOptionPane.showMessageDialog(this, "Неверный ответ! У вас есть право на ошибку.");
            }
        }
        rightToMistake = false;
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labelQuestionText = new javax.swing.JLabel();
        buttonFiftyFifty = new javax.swing.JButton();
        buttonAudienceHelp = new javax.swing.JButton();
        buttonCallFriend = new javax.swing.JButton();
        buttonTakeMoney = new javax.swing.JButton();
        buttonAnswer1 = new javax.swing.JButton();
        buttonAnswer2 = new javax.swing.JButton();
        buttonAnswer3 = new javax.swing.JButton();
        buttonAnswer4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        listLevel = new javax.swing.JList<>();
        jLabel1 = new javax.swing.JLabel();
        buttonRightToMistake = new javax.swing.JButton();
        buttonChangeQuestion = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        scoreTable = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocationByPlatform(true);

        labelQuestionText.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelQuestionText.setText("labelQuestionText");

        buttonFiftyFifty.setText("50/50");
        buttonFiftyFifty.addActionListener(this::buttonFiftyFiftyActionPerformed);

        buttonAudienceHelp.setText("Помощь зала");
        buttonAudienceHelp.addActionListener(this::buttonAudienceHelpActionPerformed);

        buttonCallFriend.setText("Звонок другу");
        buttonCallFriend.addActionListener(this::buttonCallFriendActionPerformed);

        buttonTakeMoney.setText("Забрать деньги");
        buttonTakeMoney.addActionListener(this::buttonTakeMoneyActionPerformed);

        buttonAnswer1.setText("buttonAnswer1");
        buttonAnswer1.setActionCommand("1");
        buttonAnswer1.addActionListener(this::buttonAnswer1ActionPerformed);

        buttonAnswer2.setText("buttonAnswer2");
        buttonAnswer2.setActionCommand("2");
        buttonAnswer2.addActionListener(this::buttonAnswer2ActionPerformed);

        buttonAnswer3.setText("buttonAnswer3");
        buttonAnswer3.setActionCommand("3");
        buttonAnswer3.addActionListener(this::buttonAnswer3ActionPerformed);

        buttonAnswer4.setText("buttonAnswer4");
        buttonAnswer4.setActionCommand("4");
        buttonAnswer4.addActionListener(this::buttonAnswer4ActionPerformed);

        listLevel.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "3 000 000", "1 500 000", "   800 000", "   400 000", "   200 000", "   100 000", "     50 000", "     25 000", "     15 000", "     10 000", "       5 000", "       3 000", "       2 000", "       1 000", "          500", "              0" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        listLevel.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        listLevel.setFocusable(false);
        listLevel.setSelectedIndex(15);
        jScrollPane1.setViewportView(listLevel);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/picture.jpg"))); // NOI18N

        buttonRightToMistake.setText("Право на ошибку");
        buttonRightToMistake.addActionListener(this::buttonRightToMistakeActionPerformed);

        buttonChangeQuestion.setText("Замена вопроса");
        buttonChangeQuestion.addActionListener(this::buttonChangeQuestionActionPerformed);

        scoreTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Имя", "Очки"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Integer.class
            };
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scoreTable.setColumnSelectionAllowed(true);
        jScrollPane2.setViewportView(scoreTable);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(buttonFiftyFifty, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(buttonAudienceHelp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(buttonCallFriend, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(buttonTakeMoney, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(buttonRightToMistake, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(buttonChangeQuestion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 485, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(labelQuestionText, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(buttonAnswer2, javax.swing.GroupLayout.DEFAULT_SIZE, 454, Short.MAX_VALUE)
                            .addComponent(buttonAnswer1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(buttonAnswer3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(buttonAnswer4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(1, 1, 1)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(buttonFiftyFifty)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(buttonAudienceHelp)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(buttonCallFriend)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(buttonRightToMistake)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(buttonChangeQuestion)
                        .addGap(30, 30, 30)
                        .addComponent(buttonTakeMoney)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 327, Short.MAX_VALUE)
                    .addComponent(jScrollPane1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelQuestionText, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonAnswer1)
                    .addComponent(buttonAnswer3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(buttonAnswer2)
                    .addComponent(buttonAnswer4, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        buttonAudienceHelp.getAccessibleContext().setAccessibleName("buttonAudienceHelp");
        buttonCallFriend.getAccessibleContext().setAccessibleName("buttonCallFriend");
        buttonRightToMistake.getAccessibleContext().setAccessibleName("buttonRightToMistake");
        buttonChangeQuestion.getAccessibleContext().setAccessibleName("buttonChangeQuestion");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void buttonAnswer1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAnswer1ActionPerformed
        buttonAnswer1.setEnabled(false);
        buttonAnswerPerformed(evt);
    }//GEN-LAST:event_buttonAnswer1ActionPerformed

    private void buttonAnswer2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAnswer2ActionPerformed
        buttonAnswer2.setEnabled(false);
        buttonAnswerPerformed(evt);
    }//GEN-LAST:event_buttonAnswer2ActionPerformed

    private void buttonAudienceHelpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAudienceHelpActionPerformed
        JOptionPane.showMessageDialog(this, 
                "Зал считает что правильный ответ " + 
                        currentQuestion.getAnswer(Integer.parseInt(currentQuestion.getRightAnswer())) + ".");
        buttonAudienceHelp.setEnabled(false);
        numberOfUsedHints++;
        checkRemainingHints();
    }//GEN-LAST:event_buttonAudienceHelpActionPerformed

    private void buttonCallFriendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonCallFriendActionPerformed
        JOptionPane.showMessageDialog(this, 
                "Друг считает что правильный ответ " + 
                        currentQuestion.getAnswer(Integer.parseInt(currentQuestion.getRightAnswer())) + ".");
        buttonCallFriend.setEnabled(false);
        numberOfUsedHints++;
        checkRemainingHints();
    }//GEN-LAST:event_buttonCallFriendActionPerformed

    private void buttonFiftyFiftyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonFiftyFiftyActionPerformed
                JButton[] btns = new JButton[]{buttonAnswer1, buttonAnswer2, 
            buttonAnswer3, buttonAnswer4};
        int count = 0;
        while (count<2)
        {
            int n = random.nextInt(4);
            String ac = btns[n].getActionCommand();
            
            if (!ac.equals(currentQuestion.getRightAnswer())
                    && btns[n].isEnabled())
            {
                btns[n].setEnabled(false);
                count++;
            }
        }
        buttonFiftyFifty.setEnabled(false);
        numberOfUsedHints++;
        checkRemainingHints();
    }//GEN-LAST:event_buttonFiftyFiftyActionPerformed

    private void buttonAnswer3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAnswer3ActionPerformed
        buttonAnswer3.setEnabled(false);
        buttonAnswerPerformed(evt);
    }//GEN-LAST:event_buttonAnswer3ActionPerformed

    private void buttonAnswer4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonAnswer4ActionPerformed
        buttonAnswer4.setEnabled(false);
        buttonAnswerPerformed(evt);
    }//GEN-LAST:event_buttonAnswer4ActionPerformed

    private void buttonTakeMoneyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonTakeMoneyActionPerformed
        String currentPrize = listLevel.getSelectedValue().replace(" ","");
        int score = Integer.parseInt(currentPrize);
        JOptionPane.showMessageDialog(this, "Поздравляем, вы выиграли " + currentPrize + " рублей!");
        
        WriteScore(score);
        StartGame();
    }//GEN-LAST:event_buttonTakeMoneyActionPerformed

    private void buttonChangeQuestionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonChangeQuestionActionPerformed
        level--;
        NextStep();
        buttonChangeQuestion.setEnabled(false);
        numberOfUsedHints++;
        checkRemainingHints();
    }//GEN-LAST:event_buttonChangeQuestionActionPerformed

    private void buttonRightToMistakeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonRightToMistakeActionPerformed
        rightToMistake = true;
        buttonRightToMistake.setEnabled(false);
        numberOfUsedHints++;
        checkRemainingHints();
    }//GEN-LAST:event_buttonRightToMistakeActionPerformed
    
    private void checkRemainingHints()
    {
        if(numberOfUsedHints >= 4)
        {
            buttonCallFriend.setEnabled(false);
            buttonFiftyFifty.setEnabled(false);
            buttonChangeQuestion.setEnabled(false);
            buttonRightToMistake.setEnabled(false);
            buttonAudienceHelp.setEnabled(false);
        }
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GameFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton buttonAnswer1;
    private javax.swing.JButton buttonAnswer2;
    private javax.swing.JButton buttonAnswer3;
    private javax.swing.JButton buttonAnswer4;
    private javax.swing.JButton buttonAudienceHelp;
    private javax.swing.JButton buttonCallFriend;
    private javax.swing.JButton buttonChangeQuestion;
    private javax.swing.JButton buttonFiftyFifty;
    private javax.swing.JButton buttonRightToMistake;
    private javax.swing.JButton buttonTakeMoney;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel labelQuestionText;
    private javax.swing.JList<String> listLevel;
    private javax.swing.JTable scoreTable;
    // End of variables declaration//GEN-END:variables
}
