package com.wordgame.ui;

import com.wordgame.game.Game;

import javax.swing.*;
import java.awt.*;

public class WordGameGUI extends JFrame {
    private Game game;
    private JTextField wordsInputField;
    private JButton playButton;
    private JTextArea outputArea;
    private JLabel scoreLabel;

    public WordGameGUI() {
        this.game = new Game();
        initializeGUI();
    }

    private void initializeGUI() {
        setTitle("Игра в слова");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(null);

        createComponents();
        layoutComponents();
        addActionListeners();

        setVisible(true);
    }

    private void createComponents() {
        JMenuBar jMenuBar = new JMenuBar();
        JMenu jMenu = new JMenu("О программе");
        JMenuItem jMenuItem1 = new JMenuItem("Справка");
        JMenuItem jMenuItem2 = new JMenuItem("О разработчике");

        jMenu.add(jMenuItem1);
        jMenu.add(jMenuItem2);
        jMenuBar.add(jMenu);
        setJMenuBar(jMenuBar);

        wordsInputField = new JTextField(30);
        playButton = new JButton("Начать игру");
        outputArea = new JTextArea(10, 40);
        scoreLabel = new JLabel("Счёт: 0");

        jMenuItem1.addActionListener(e -> showHelp());
        jMenuItem2.addActionListener(e -> showAbout());
    }

    private void layoutComponents() {
        wordsInputField.setBounds(20, 50, 300, 25);
        playButton.setBounds(330, 50, 120, 25);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBounds(20, 90, 460, 200);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        scoreLabel.setBounds(20, 310, 150, 25);

        add(wordsInputField);
        add(playButton);
        add(scrollPane);
        add(scoreLabel);

    }

    private void showHelp() {
        JOptionPane.showMessageDialog(
                this,
                "Правила игры:\n\n" +
                        "1. Введите слова через пробел\n" +
                        "2. Нажмите 'Начать игру'\n" +
                        "3. Слова должны быть составлены из букв первого слова (с учетом кратности вхождения буквы в слово-образец)\n\n" +
                        "Удачи в игре!",
                "Справка",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(
                this,
                "Игра в слова\n" +
                        "Версия: 1.0\n" +
                        "Разработчик: Юсупова Д.Р.\n" +
                        "Контакты: yusupova.diana.94@mail.ru\n" +
                        "Группа: з-425П8-4\n" +
                        "Год: 2026",
                "О разработчике",
                JOptionPane.INFORMATION_MESSAGE
        );
    }



    private void addActionListeners() {
        playButton.addActionListener(e -> startGame());
    }

    private void startGame() {
        String wordsInput = wordsInputField.getText().trim();
        System.out.println("Ввод: " + wordsInput);

        if (wordsInput.isEmpty()) {
            return;
        }

        outputArea.setText("");
        game.setScore(0);
        updateScoreDisplay();

        try {
            String gameResult = game.play(wordsInput);
            outputArea.append(gameResult);
            updateScoreDisplay();
        } catch (Exception ex) {
            showMessage("Ошибка: " + ex.getMessage());
        }
    }

    private void updateScoreDisplay() {
        scoreLabel.setText("Счёт: " + game.getScore());
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Информация", JOptionPane.INFORMATION_MESSAGE);
    }
}

