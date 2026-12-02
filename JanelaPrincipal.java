// Alunos: João Victor Campião de Sá Queiroga (22601097)
//         Luisa Wiener Ulharuso (22612636)

package gui;

import modelo.Tarefa;
import persistencia.ArquivoTarefas;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;

// Janela do sistema. Ela mesma "escuta" os cliques dos botões.
public class JanelaPrincipal extends JFrame implements ActionListener, ListSelectionListener {

    private ArrayList<Tarefa> tarefas = new ArrayList<Tarefa>();
    private ArquivoTarefas arquivo = new ArquivoTarefas();

    // Componentes do formulário
    private JTextField campoTitulo = new JTextField();
    private String[] categorias = {"Estudos", "Trabalho", "Casa", "Lazer"};
    private JComboBox<String> comboCategoria = new JComboBox<String>(categorias);
    private JCheckBox checkConcluida = new JCheckBox("Tarefa concluída");

    // Botões
    private JButton botaoAdicionar = new JButton("Adicionar");
    private JButton botaoAtualizar = new JButton("Atualizar");
    private JButton botaoRemover = new JButton("Remover");

    // Lista que mostra as tarefas
    private DefaultListModel<String> modeloLista = new DefaultListModel<String>();
    private JList<String> listaVisual = new JList<String>(modeloLista);

    public JanelaPrincipal() {
        setTitle("Gerenciador de Tarefas");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Formulário (parte de cima)
        JPanel painelFormulario = new JPanel(new GridLayout(3, 2, 5, 5));
        painelFormulario.add(new JLabel("Título:"));
        painelFormulario.add(campoTitulo);
        painelFormulario.add(new JLabel("Categoria:"));
        painelFormulario.add(comboCategoria);
        painelFormulario.add(new JLabel("Situação:"));
        painelFormulario.add(checkConcluida);

        // Botões
        JPanel painelBotoes = new JPanel(new FlowLayout());
        painelBotoes.add(botaoAdicionar);
        painelBotoes.add(botaoAtualizar);
        painelBotoes.add(botaoRemover);

        JPanel painelTopo = new JPanel(new BorderLayout());
        painelTopo.add(painelFormulario, BorderLayout.CENTER);
        painelTopo.add(painelBotoes, BorderLayout.SOUTH);

        add(painelTopo, BorderLayout.NORTH);

        // Lista (parte do meio)
        listaVisual.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(listaVisual), BorderLayout.CENTER);

        // Avisa a janela quando algo for clicado
        botaoAdicionar.addActionListener(this);
        botaoAtualizar.addActionListener(this);
        botaoRemover.addActionListener(this);
        listaVisual.addListSelectionListener(this);

        // Carrega os dados do arquivo
        try {
            tarefas = arquivo.carregar();
        } catch (IOException erro) {
            JOptionPane.showMessageDialog(this, "Erro ao ler o arquivo.");
        }
        mostrarLista();
    }

    // Chamado quando um botão é clicado
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botaoAdicionar) {
            adicionar();
        } else if (e.getSource() == botaoAtualizar) {
            atualizar();
        } else if (e.getSource() == botaoRemover) {
            remover();
        }
    }

    // Chamado quando o usuário seleciona um item da lista
    public void valueChanged(ListSelectionEvent e) {
        int posicao = listaVisual.getSelectedIndex();
        if (posicao >= 0) {
            Tarefa t = tarefas.get(posicao);
            campoTitulo.setText(t.getTitulo());
            comboCategoria.setSelectedItem(t.getCategoria());
            checkConcluida.setSelected(t.isConcluida());
        }
    }

    private void adicionar() {
        Tarefa nova = lerFormulario();
        if (nova != null) {
            tarefas.add(nova);
            salvar();
            mostrarLista();
            limparFormulario();
        }
    }

    private void atualizar() {
        int posicao = listaVisual.getSelectedIndex();
        if (posicao < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa na lista.");
            return;
        }
        Tarefa nova = lerFormulario();
        if (nova != null) {
            tarefas.set(posicao, nova);
            salvar();
            mostrarLista();
            limparFormulario();
        }
    }

    private void remover() {
        int posicao = listaVisual.getSelectedIndex();
        if (posicao < 0) {
            JOptionPane.showMessageDialog(this, "Selecione uma tarefa na lista.");
            return;
        }
        tarefas.remove(posicao);
        salvar();
        mostrarLista();
        limparFormulario();
    }

    // Lê o formulário e valida. Se o título estiver vazio, devolve null.
    private Tarefa lerFormulario() {
        String titulo = campoTitulo.getText().trim();
        titulo = titulo.replace(";", ","); // o ";" separa os campos no arquivo

        if (titulo.equals("")) {
            JOptionPane.showMessageDialog(this, "Digite o título da tarefa.");
            return null;
        }

        String categoria = (String) comboCategoria.getSelectedItem();
        boolean concluida = checkConcluida.isSelected();
        return new Tarefa(titulo, categoria, concluida);
    }

    private void limparFormulario() {
        campoTitulo.setText("");
        comboCategoria.setSelectedIndex(0);
        checkConcluida.setSelected(false);
        listaVisual.clearSelection();
    }

    // Atualiza a lista que aparece na tela
    private void mostrarLista() {
        modeloLista.clear();
        for (int i = 0; i < tarefas.size(); i++) {
            modeloLista.addElement(tarefas.get(i).toString());
        }
    }

    private void salvar() {
        try {
            arquivo.salvar(tarefas);
        } catch (IOException erro) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar o arquivo.");
        }
    }
}
