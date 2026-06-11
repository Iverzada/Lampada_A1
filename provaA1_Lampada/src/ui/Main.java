package ui;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            FormularioLampada tela = new FormularioLampada();
            tela.setVisible(true);
            tela.setLocationRelativeTo(null); 
        });
    }
}

/*
 * =======================================================
 * AVALIAÇÃO A1 - PROJETO: provaA1_Lampada
 * * ALUNO: Iverson Cintra de Andrade Ferreira
 * =======================================================
 */