# GamerTeam Manager

## Descrição

### O que faz
Sistema de gerenciamento de jogadores de um time, executado no terminal. Permite cadastrar jogadores (nome, função e pontuação), listar todos, buscar um jogador pelo nome e atualizar a pontuação de um jogador depois de uma partida.

### Com o que foi construído
- **Java**: linguagem principal do projeto.
- **ArrayList**: armazena a lista de jogadores na memória.
- **Classe `Jogador`**: representa cada jogador, com nome, função e pontuação.
- **Scanner**: lê o que o usuário digita no terminal.
- **Estruturas de controle**: `switch`, `do-while` (menu) e `for` (percorrer a lista).
- **Funções (métodos)**: `cadastrarJogador()`, `listarJogadores()`, `buscarJogador()` e `atualizarPontuacao()`.

### Por que foi construído
Projeto de prática do curso para juntar os conhecimentos de arrays, objetos, loops e funções. A atividade final ("O Patch de Atualização") pede a criação da função `atualizarPontuacao()`, que altera um dado já existente na memória.


### Pré-requisitos
- **JDK** (Java Development Kit) instalado, de preferência a versão 21. Para conferir, digite `javac -version` no terminal.
- Um editor de código, como o **VS Code**, com a extensão **Extension Pack for Java** (opcional, mas facilita rodar o programa).

### Passos
1. Baixe ou clone o projeto.
2. Confirme que o arquivo `GamerTeamManager.java` está na pasta do projeto.

```
GamerTeam/
├── GamerTeamManager.java
└── README.md
```

### Casos específicos
- O nome do arquivo deve ser exatamente `GamerTeamManager.java`, igual ao nome da classe pública.
- Se o comando `javac` não for reconhecido, o JDK não está instalado ou não está configurado no sistema.

## Instruções de uso

1. Abra o arquivo no VS Code e clique em **Run** (acima do `main`).
   Ou, pelo terminal, dentro da pasta do projeto:
   ```
   javac GamerTeamManager.java
   java GamerTeamManager
   ```
2. Escolha uma opção do menu digitando o número e apertando **Enter**:

| Opção | Ação |
|---|---|
| 1 | Cadastrar jogador |
| 2 | Listar jogadores |
| 3 | Buscar jogador pelo nome |
| 4 | Sair |
| 5 | Atualizar pontos de um jogador |

3. Exemplo da opção 5:
   ```
   Escolha uma opção do menu: 5
   --- ATUALIZAÇÃO DE RANKING ---
   Qual jogador deseja atualizar? Fallen
   Quantos pontos ele ganhou hoje? 150
   SUCESSO! A pontuação de Fallen subiu para 2650 pontos!
   ```
4. Se o nome digitado não existir na lista, o programa mostra uma mensagem de erro.

**Observação:** os dados ficam apenas na memória. Ao fechar o programa, os jogadores cadastrados e as pontuações alteradas são perdidos.
