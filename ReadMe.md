# Box is Magic - Projeto de POO (2026/2027)

## Identificacao
- **Autores:** Guilherme Pires ([138833]), Sandu Caramalac ([138796])

## Arquitetura e Opcoes de Desenho (POO)
- **Hierarquia de Classes:** Todas as entidades do jogo herdam da classe abstrata `GameObject` (que implementa `ImageTile` e gere posicao, layer e referencia para a `Room`). Os objetos empurraveis (`Box`, `Rock`, `Bomb`, `etc..`) estendem a classe abstrata `MovableObject`, evitando duplicacao de logica de deslocamento e empurrao em cadeia.
- **Interfaces:** Definicao das interfaces `Movable`, `Solid` e `Win` para tratar colisoes, movimento e condicoes de vitoria de forma polimorfica na `Room`, sem acoplamento a classes concretas.
- **Padrao Singleton e Baixo Acoplamento:** O `GameEngine` segue o padrao Singleton e atua como `Observer` da `ImageGUI`. Para evitar dependencias circulares entre `Room` e `GameEngine`, a `Room` expoe estados atraves de flags (`isWon`, `playerDied`) que o motor consulta a cada jogada e tick.
- **Encapsulamento da Bomba:** O estado do rastilho (`bombIsActive`) e a contagem decrescente de 10 ticks (`bombCount`) estao encapsulados na propria classe `Bomb`. A `Room` propaga os ticks (`processTickForBomb`) usando uma copia da lista de objetos para evitar `ConcurrentModificationException` durante a explosao 3x3.
- **Avaliacao Dinamica de Regras:** O metodo `checkRules()` da `Room` verifica alinhamentos horizontais e verticais (`BOX IS WIN`, `BOX IS MOVE`, `BOX IS STOP`), permitindo cruzamentos no mesmo objeto `IS` e reiniciando o nivel caso coexistam regras contraditorias (`STOP` e `MOVE`, ou `MOVE` e `WIN`).