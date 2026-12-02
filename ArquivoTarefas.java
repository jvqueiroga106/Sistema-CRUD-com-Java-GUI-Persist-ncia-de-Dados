// Alunos: João Victor Campião de Sá Queiroga (22601097)
//         Luisa Wiener Ulharuso (22612636)

package persistencia;

import modelo.Tarefa;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

// Salva e carrega as tarefas em um arquivo de texto (CSV)
public class ArquivoTarefas {

    private String nomeArquivo = "tarefas.csv";

    // Grava todas as tarefas no arquivo
    public void salvar(ArrayList<Tarefa> lista) throws IOException {
        PrintWriter escritor = new PrintWriter(new FileWriter(nomeArquivo));
        for (int i = 0; i < lista.size(); i++) {
            escritor.println(lista.get(i).toLinhaArquivo());
        }
        escritor.close();
    }

    // Lê o arquivo e devolve a lista de tarefas
    public ArrayList<Tarefa> carregar() throws IOException {
        ArrayList<Tarefa> lista = new ArrayList<Tarefa>();

        File arquivo = new File(nomeArquivo);
        if (!arquivo.exists()) {
            return lista; // ainda não existe, lista vazia
        }

        BufferedReader leitor = new BufferedReader(new FileReader(arquivo));
        String linha = leitor.readLine();
        while (linha != null) {
            String[] partes = linha.split(";");
            if (partes.length == 3) {
                boolean concluida = Boolean.parseBoolean(partes[2]);
                lista.add(new Tarefa(partes[0], partes[1], concluida));
            }
            linha = leitor.readLine();
        }
        leitor.close();
        return lista;
    }
}
