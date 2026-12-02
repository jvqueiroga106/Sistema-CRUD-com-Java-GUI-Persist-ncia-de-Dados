# Gerenciador de Tarefas

Alunos: João Victor Campião de Sá Queiroga (22601097) e Luisa Wiener Ulharuso (22612636)

Projeto final de Programação Orientada a Objetos (Java).
Sistema CRUD com janela (Swing) que guarda os dados em um arquivo CSV.

## Funcionalidades

- **Adicionar** tarefa: título (caixa de texto), categoria (dropdown) e situação (checkbox "concluída")
- **Listar** as tarefas na janela ([X] = concluída, [ ] = pendente)
- **Atualizar**: clique na tarefa da lista, mude os campos e clique em "Atualizar"
- **Remover**: clique na tarefa da lista e clique em "Remover"
- **Validação:** o título não pode ficar vazio
- **Persistência:** as tarefas são salvas no arquivo `tarefas.csv` e carregadas quando o programa abre

## Pacotes

- `principal`: Main.java (inicia o programa)
- `gui`: JanelaPrincipal.java (janela)
- `modelo`: Tarefa.java (classe da tarefa)
- `persistencia`: ArquivoTarefas.java (salvar e carregar o arquivo)

## Como executar

Precisa do JDK instalado. No terminal, dentro da pasta `GerenciadorTarefas`:

1. Criar a pasta de saída: `mkdir out`
2. Compilar:
   - Linux/Mac: `javac -encoding UTF-8 -d out src/*/*.java`
   - Windows: `javac -encoding UTF-8 -d out src\modelo\*.java src\persistencia\*.java src\gui\*.java src\principal\*.java`
3. Executar: `java -cp out principal.Main`

Também dá para abrir a pasta `src` em uma IDE (Eclipse, IntelliJ, NetBeans) e rodar a classe `principal.Main`.
