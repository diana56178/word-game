package com.wordgame;

import com.wordgame.ui.WordGameGUI;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new WordGameGUI());
    }
}