# Looper - Gestão de Tempo de Estudos

Este aplicativo é uma implementação baseada no TCC "Arquitetura Limpa e MVVM na Otimização da Gestão de Tempo para Estudantes em Dispositivos Móveis em Kotlin" (Rocha & Rangel, 2026).

O app utiliza os conceitos de **recordação ativa** e **repetição espaçada** para otimizar o aprendizado.

## Arquitetura

O projeto segue a **Clean Architecture** (Arquitetura Limpa) de Robert C. Martin, integrada ao padrão de apresentação **MVVM** (Model-View-ViewModel).

### Camadas

1.  **Domain (Domínio):** Contém as regras de negócio puras.
    *   `entity/`: Modelos de dados de negócio (`StudyTopic`).
    *   `repository/`: Interfaces que definem como os dados são acessados (sem implementação).
    *   `usecase/`: Casos de uso que orquestram o fluxo de dados.
    *   `strategy/`: Implementação do padrão **Strategy** para os algoritmos de repetição espaçada.
    *   *Regra Crítica:* Esta camada não possui dependências de frameworks externos (Android, Room, etc).

2.  **Data (Dados):** Implementa a persistência e o acesso a dados externos.
    *   `local/`: Implementação do banco de dados **Room**.
    *   `repository/`: Implementação das interfaces definidas no Domínio.

3.  **Presentation (Apresentação):** Camada de interface com o usuário.
    *   `viewmodel/`: Gerencia o estado da UI e reage a eventos usando `StateFlow`.
    *   `ui/`: Telas e componentes construídos com **Jetpack Compose**.

4.  **DI (Injeção de Dependência):** Configuração do **Hilt** para prover as dependências entre as camadas.

## Algoritmos de Repetição Espaçada

O sistema utiliza o padrão **Strategy** para permitir a troca fácil de algoritmos de agendamento:

-   **FixedIntervalStrategy:** Agendamento fixo (padrão: 3 dias).
-   **ProgressiveIntervalStrategy:** Aumenta o intervalo exponencialmente conforme o número de revisões aumenta (1, 2, 4, 8... dias).

### Como adicionar um novo algoritmo

1.  Crie uma nova classe em `com.joaorocha.looper.domain.strategy` que implemente a interface `AlgorithmStrategy`.
2.  Implemente a lógica no método `execute`.
3.  No arquivo `AppModule.kt` (camada DI), altere o método `provideAlgorithmStrategy()` para retornar a sua nova implementação.

## Stack Tecnológica

-   **Linguagem:** Kotlin
-   **UI:** Jetpack Compose
-   **Persistência:** Room
-   **DI:** Hilt
-   **Assíncrono:** Coroutines & Flow
-   **Data/Hora:** java.time (com API desugaring)

## Testes

Os testes unitários estão localizados em `app/src/test/java` e cobrem as estratégias de agendamento de forma isolada, garantindo a integridade da lógica de negócio.
