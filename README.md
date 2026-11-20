# SAPE — Sistema de Pesquisas Eleitorais

Aplicação desktop desenvolvida em **Java** com interface gráfica em **JavaFX** e persistência local baseada em serialização binária (`.dat`). O sistema gerencia todo o ciclo de vida de pesquisas eleitorais — desde a configuração administrativa e planejamento amostral até a aplicação de entrevistas em campo.

---

## Arquitetura do Projeto

O código-fonte está organizado sob o pacote raiz `sape`, dividido por módulos funcionais e camadas de responsabilidade (GUI, Serviço/Negócio, Persistência, Modelo e Exceções):

```text
src/sape/
├── Main.java                 # Ponto de entrada da aplicação JavaFX
├── administracao/            # Autenticação, menu principal, usuários, parâmetros globais e relatórios
├── pesquisas/                # Cadastro de pesquisas, perguntas, opções de resposta e plano amostral
├── coleta/                   # Registro de entrevistas, validação demográfica e aplicação de questionários
├── estatistica/              # Consolidação de resultados, comparações e recortes demográficos
├── model/                    # Entidades de domínio compartilhadas entre os módulos
└── util/                     # Controle de sessão (SessaoAtual), cargos e perfis de acesso
```

A modelagem conceitual e estrutural do sistema encontra-se documentada na raiz do repositório em `modelagemTP1.drawio.png`.

---

## Principais Funcionalidades por Módulo

### 1. Administração (`sape.administracao`)
* **Autenticação e Controle de Acesso:** Login com validação de credenciais (`AutenticacaoService`) e controle de visibilidade e permissão por perfil (`SessaoAtual` e `Perfil`).
* **Gestão de Usuários:** Cadastro e manutenção de usuários do sistema.
* **Parâmetros Globais:** Configuração centralizada das categorias demográficas utilizadas na coleta e na estatística (`Regiao`, `Genero`, `FaixaEtaria`, `Escolaridade` e `FaixaRenda`).
* **Relatórios Administrativos:** Emissão de relatórios gerenciais do sistema (incompleto).

### 2. Pesquisas (`sape.pesquisas`)
* **Ciclo de Vida da Pesquisa:** Gerenciamento de estado com transições controladas (`PLANEJADA`, `EM_COLETA`, `ENCERRADA` e `PROCESSADA`), impedindo alterações em pesquisas já processadas.
* **Configuração Eleitoral:** Suporte a diferentes cargos (`PRESIDENTE`, `GOVERNADOR`, `SENADOR`, `DEPUTADO_FEDERAL`, `DEPUTADO_ESTADUAL`) e modalidades (`INTENCAO_VOTO`, `REJEICAO`, `CONHECIMENTO`, `SEGUNDO_TURNO_SIMULADO`).
* **Questionários e Plano Amostral:** Criação de perguntas de escolha única e múltipla escolha (com marcação de obrigatoriedade e alternativas válidas ou neutras/nulas) e definição de metas mínimas por estrato (`PlanoAmostral`).

### 3. Coleta e Amostra (`sape.coleta`)
* **Abertura de Entrevistas:** Vinculação obrigatória entre pesquisa ativa, entrevistador e participante com perfil demográfico completo.
* **Controle Amostral:** Verificação automática de unicidade de entrevista por pesquisa, limite máximo de entrevistados e teto de cotas por estrato demográfico (`ColetaServico`).
* **Aplicação de Questionário:** Interface modal (`Questionario.fxml`) para registro de respostas por pergunta, bloqueio de respostas duplicadas e validação de perguntas obrigatórias antes da conclusão da entrevista.

### 4. Estatística (`sape.estatistica`) (a terminar)
* **Processamento de Resultados:** Varredura das entrevistas coletadas (`Analise` e `ResultadoPesquisa`) para contabilização total e cruzamento dos votos/respostas por região, gênero, faixa etária, escolaridade e faixa de renda.
* **Comparação e Relatórios:** Estrutura para comparação entre pesquisas (`ComparaPesquisa`) e geração de relatórios estatísticos (`Relatorio`).

---

## Pré-requisitos e Configuração (IntelliJ IDEA)

Como bibliotecas locais e arquivos de configuração da IDE são ignorados no versionamento (`.gitignore`), configure o ambiente uma única vez ao clonar o repositório:

1. **Java Development Kit (JDK):** Instale o **JDK 17** ou superior e selecione-o em **File → Project Structure → Project → SDK**.
2. **JavaFX SDK 17.0.2:**
   * **Via Maven:** Em **File → Project Structure → Libraries → `+` → From Maven...**, busque por `org.openjfx:javafx-fxml:17.0.2` e associe ao módulo `tp1`.
   * **Via SDK Local:** Baixe o JavaFX 17 SDK compatível com o seu sistema operacional, extraia os arquivos `.jar` em uma pasta `lib/` na raiz do projeto e adicione-a em **Project Structure → Modules → Dependencies → `+` → JARs or Directories**.

---

## Como Executar

1. Compile o projeto no IntelliJ IDEA (`Ctrl + F9`).
2. Localize e execute a classe `src/sape/Main.java`.
3. Acesse o sistema através da tela de login para liberar os módulos correspondentes ao perfil do usuário autenticado.
