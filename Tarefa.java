// Alunos: João Victor Campião de Sá Queiroga (22601097)
//         Luisa Wiener Ulharuso (22612636)

package modelo;

// Classe que representa uma tarefa
public class Tarefa {

    private String titulo;
    private String categoria;
    private boolean concluida;

    public Tarefa(String titulo, String categoria, boolean concluida) {
        this.titulo = titulo;
        this.categoria = categoria;
        this.concluida = concluida;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public boolean isConcluida() {
        return concluida;
    }

    // Texto que aparece na lista da janela
    public String toString() {
        String situacao = "[ ]";
        if (concluida) {
            situacao = "[X]";
        }
        return situacao + " " + titulo + " (" + categoria + ")";
    }

    // Linha que vai ser gravada no arquivo
    public String toLinhaArquivo() {
        return titulo + ";" + categoria + ";" + concluida;
    }
}
