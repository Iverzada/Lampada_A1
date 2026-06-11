package ui;

import bll.LampadaBLL;
import dto.LampadaDTO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;

public class FormularioLampada extends JFrame {
    private JTextField txtId, txtFabricante, txtModelo;
    private JButton btnSalvar, btnListar, btnAtualizar, btnExcluir;
    private JTextArea txtAreaResultados;
    private LampadaBLL bll;

    public FormularioLampada() {
        bll = new LampadaBLL();

        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Tema nativo não suportado, usando padrão.");
        }

        try {
            ImageIcon icone = new ImageIcon("iconelampada.png");
            setIconImage(icone.getImage());
        } catch (Exception e) {
            System.out.println("Imagem iconelampada.png não encontrada.");
        }

        setTitle("Gerenciamento de Lâmpadas - Prova A1");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(15, 15));
        getContentPane().setBackground(new Color(245, 245, 250));

        Font fonteLabel = new Font("Segoe UI", Font.BOLD, 14);
        Font fonteInput = new Font("Segoe UI", Font.PLAIN, 14);
        Font fonteBotao = new Font("Segoe UI", Font.BOLD, 13);

        JPanel panelTopo = new JPanel(new BorderLayout());
        panelTopo.setOpaque(false);

        try {
            ImageIcon imagemFundoOriginal = new ImageIcon("fundolampada.png");
            Image imgRedimensionada = imagemFundoOriginal.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
            JLabel labelImagem = new JLabel(new ImageIcon(imgRedimensionada));
            labelImagem.setBorder(new EmptyBorder(15, 0, 0, 0)); // Margem em cima
            panelTopo.add(labelImagem, BorderLayout.NORTH);
        } catch (Exception e) {
            System.out.println("Imagem fundolampada.png não encontrada.");
        }

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 15));
        panelCampos.setBorder(new EmptyBorder(15, 30, 10, 30));
        panelCampos.setOpaque(false);

        panelCampos.add(criarLabel("ID (para Alterar/Excluir):", fonteLabel));
        txtId = criarTextField(fonteInput);
        panelCampos.add(txtId);

        panelCampos.add(criarLabel("Fabricante:", fonteLabel));
        txtFabricante = criarTextField(fonteInput);
        panelCampos.add(txtFabricante);

        panelCampos.add(criarLabel("Modelo:", fonteLabel));
        txtModelo = criarTextField(fonteInput);
        panelCampos.add(txtModelo);
        
        panelTopo.add(panelCampos, BorderLayout.CENTER);

        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotoes.setOpaque(false);

        btnSalvar = criarBotao("Salvar", fonteBotao, new Color(39, 174, 96)); // Verde Escuro
        btnListar = criarBotao("Listar", fonteBotao, new Color(41, 128, 185)); // Azul Escuro
        btnAtualizar = criarBotao("Atualizar", fonteBotao, new Color(211, 84, 0)); // Laranja/Mostarda
        btnExcluir = criarBotao("Excluir", fonteBotao, new Color(192, 57, 43)); // Vermelho Escuro

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnListar);
        panelBotoes.add(btnAtualizar);
        panelBotoes.add(btnExcluir);

        txtAreaResultados = new JTextArea();
        txtAreaResultados.setEditable(false);
        txtAreaResultados.setFont(new Font("Consolas", Font.PLAIN, 14));
        txtAreaResultados.setMargin(new Insets(15, 15, 15, 15));

        JScrollPane scrollPane = new JScrollPane(txtAreaResultados);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(0, 30, 25, 30),
                BorderFactory.createLineBorder(new Color(200, 200, 200))
        ));

        add(panelTopo, BorderLayout.NORTH);
        add(panelBotoes, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        configurarCliquesDosBotoes();
    }


    private JLabel criarLabel(String texto, Font fonte) {
        JLabel label = new JLabel(texto);
        label.setFont(fonte);
        label.setForeground(new Color(50, 50, 50));
        return label;
    }

    private JTextField criarTextField(Font fonte) {
        JTextField textField = new JTextField();
        textField.setFont(fonte);
        textField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 180, 180)),
                new EmptyBorder(5, 8, 5, 8)
        ));
        return textField;
    }

    private JButton criarBotao(String texto, Font fonte, Color corTexto) {
        JButton botao = new JButton(texto);
        botao.setFont(fonte);
        botao.setForeground(corTexto); 
        botao.setFocusPainted(false); 
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        botao.setPreferredSize(new Dimension(100, 35)); 
        return botao;
    }


    private void configurarCliquesDosBotoes() {
        btnSalvar.addActionListener(e -> {
            try {
                LampadaDTO dto = new LampadaDTO();
                dto.setLamFabricante(txtFabricante.getText());
                dto.setLamModelo(txtModelo.getText());
                bll.cadastrarLampada(dto);
                JOptionPane.showMessageDialog(this, "Lâmpada salva com sucesso!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro: " + ex.getMessage());
            }
        });

        btnListar.addActionListener(e -> {
            try {
                List<LampadaDTO> lista = bll.listarLampadas();
                StringBuilder sb = new StringBuilder();
                sb.append("--- LÂMPADAS NO BANCO DE DADOS ---\n\n");
                for (LampadaDTO l : lista) {
                    sb.append("ID: ").append(l.getLamID())
                      .append(" | Fab: ").append(l.getLamFabricante())
                      .append(" | Mod: ").append(l.getLamModelo()).append("\n");
                }
                txtAreaResultados.setText(sb.toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao listar: " + ex.getMessage());
            }
        });

        btnAtualizar.addActionListener(e -> {
            try {
                LampadaDTO dto = new LampadaDTO();
                dto.setLamID(Integer.parseInt(txtId.getText()));
                dto.setLamFabricante(txtFabricante.getText());
                dto.setLamModelo(txtModelo.getText());
                bll.atualizarLampada(dto);
                JOptionPane.showMessageDialog(this, "Lâmpada atualizada com sucesso!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao atualizar. Verifique os campos e o ID.");
            }
        });

        btnExcluir.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                bll.excluirLampada(id);
                JOptionPane.showMessageDialog(this, "Lâmpada excluída com sucesso!");
                limparCampos();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erro ao excluir. Digite um ID válido.");
            }
        });
    }

    private void limparCampos() {
        txtId.setText("");
        txtFabricante.setText("");
        txtModelo.setText("");
    }
}