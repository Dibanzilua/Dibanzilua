import java.util.Scanner;
import java.awt.*;
import javax.swing.*;

//Dibanzilua Júnior


public class Main {
    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }


        UIManager.put("OptionPane.background", new Color(159, 213, 228));
        UIManager.put("Panel.background", new Color(255, 255, 255, 255));
        UIManager.put("OptionPane.messageFont", new Font("Segoe UI", Font.PLAIN, 14));
        UIManager.put("OptionPane.buttonFont", new Font("Segoe UI", Font.BOLD, 12));


        ImageIcon logoIcon = null;
        try {
            logoIcon = new ImageIcon("../logo.png");

            if (logoIcon.getIconWidth() > 64 || logoIcon.getIconHeight() > 64) {
                Image img = logoIcon.getImage();
                Image newImg = img.getScaledInstance(64, 64, Image.SCALE_SMOOTH);
                logoIcon = new ImageIcon(newImg);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "O ícone do logo não pôde ser carregado. O sistema continuará sem ele.",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
        }

        Scanner leia = new Scanner(System.in);
        int op;

        String nome = JOptionPane.showInputDialog(null,
                "<html><div style='text-align: center;'><b>Bem-vindo(a) ao Sistema de Triagem de Saúde</b><br><br>" +
                        "Por favor, digite seu nome completo:</div></html>",
                "Sistema de Triagem", JOptionPane.PLAIN_MESSAGE, logoIcon, null, "").toString();

        if (nome == null || nome.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "<html><div style='text-align: center;'>Operação cancelada.<br>O sistema será encerrado.</div></html>",
                    "Aviso", JOptionPane.WARNING_MESSAGE, logoIcon);
            System.exit(0);
        }


        String[] doencas = {
                "Malária",
                "Gravidez",
                "Febre Amarela",
                "Amnésia",
                "Infecção Urinária",
                "Gonorreia"
        };

        String[] exames = {
                "teste rápido para malária e hemograma completo",
                "teste de gravidez (Beta HCG) e ultrassom pélvico",
                "sorologia para febre amarela e hemograma completo",
                "avaliação neurológica e ressonância magnética cerebral",
                "urocultura e exame de urina (EAS)",
                "urocultura e pesquisa de Neisseria gonorrhoeae"
        };

        String[] sintomas = {
                "<html><b>Opção 1:</b> Febre, dores de cabeça, vômito e cansaço excessivo</html>",
                "<html><b>Opção 2:</b> Náuseas, tontura, sensibilidade a cheiros</html>",
                "<html><b>Opção 3:</b> Pele pálida, cansaço excessivo, olhos amarelados, lábios secos</html>",
                "<html><b>Opção 4:</b> Dificuldade em aprender novas informações, desorientação,<br>alteração de comportamento, confusão mental</html>",
                "<html><b>Opção 5:</b> Dor ou ardência ao urinar, aumento da frequência urinária,<br>urgência para urinar, urina turva, dor abdominal</html>",
                "<html><b>Opção 6:</b> Dor ao urinar, corrimento uretral espesso,<br>inchaço e vermelhidão no orifício peniano</html>"
        };

        JOptionPane.showMessageDialog(null,
                "<html><div style='text-align: center;'><b>Olá, " + nome + "!</b><br><br>" +
                        "Vamos iniciar o processo de triagem.<br>" +
                        "Selecione os sintomas que você está apresentando.</div></html>",
                "Início da Triagem", JOptionPane.INFORMATION_MESSAGE, logoIcon);


        StringBuilder opcoes = new StringBuilder("<html><div style='text-align: left;" +
                " width: 400px;'><b>Selecione o número correspondente aos seus sintomas:</b><br><br>");
        for (int i = 0; i < sintomas.length; i++) {
            opcoes.append(sintomas[i]).append("\n\n");
        }
        opcoes.append("");

        String input = (String) JOptionPane.showInputDialog(null, opcoes.toString(),
                "Seleção de Sintomas", JOptionPane.QUESTION_MESSAGE, logoIcon, null, "");

        if (input == null) {
            JOptionPane.showMessageDialog(null,
                    "<html><div style='text-align: center;'>Triagem cancelada.<br>O sistema será encerrado.</div></html>",
                    "Aviso", JOptionPane.WARNING_MESSAGE, logoIcon);
            System.exit(0);
        }

        try {
            op = Integer.parseInt(input);

            if (op < 1 || op > 6) {
                JOptionPane.showMessageDialog(null,
                        "<html><div style='text-align: center;'>Opção inválida!<br>Por favor, execute o programa novamente e selecione uma opção entre 1 e 6.</div></html>",
                        "Erro", JOptionPane.ERROR_MESSAGE, logoIcon);
                System.exit(1);
            }

            int index = op - 1;


            JOptionPane.showMessageDialog(null,
                    "<html><div style='text-align: center; width: 350px;'><b>Resultado Preliminar</b><br><br>" +
                            "Olá, " + nome + "!<br><br>" +
                            "Com base nos sintomas relatados, há indicação de possível <b>" + doencas[index] + "</b>.</div></html>",
                    "Resultado da Triagem", JOptionPane.INFORMATION_MESSAGE, logoIcon);


            JOptionPane.showMessageDialog(null,
                    "<html><div style='text-align: center; width: 400px;'><b>Recomendações Médicas</b><br><br>" +
                            "Prezado(a) " + nome + ",<br><br>" +
                            "Recomendamos que você procure um profissional de saúde para realizar os seguintes exames:<br><br>" +
                            "<b>" + exames[index] + "</b><br><br>" +
                            "Este resultado é apenas preliminar e não substitui uma avaliação médica profissional.</div></html>",
                    "Recomendações", JOptionPane.WARNING_MESSAGE, logoIcon);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "<html><div style='text-align: center;'>Entrada inválida!<br>Por favor, digite apenas números de 1 a 6.</div></html>",
                    "Erro", JOptionPane.ERROR_MESSAGE, logoIcon);
            System.exit(1);
        }
    }
}