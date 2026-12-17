# ATAD 2026/27 · Laboratório 9 — Implementar `List` e `Deque`

| | |
|---|---|
| **Unidade curricular** | Algoritmos e Tipos Abstratos de Dados |
| **Semana** | 11 (aplica a matéria da semana 10) |
| **Duração** | 1 h 45 min |
| **Meio** | IntelliJ IDEA, Maven, JDK 21 |
| **Conteúdo de suporte** | Tópicos 31–33 (arrays, estruturas semi-estáticas) e especificação do `Deque` |
| **Trabalho** | Individual ou em grupo de 2 (à escolha dos estudantes) |

---

## 1. Usar é diferente de implementar

No Laboratório 8 foste **cliente**: escolheste uma implementação e usaste apenas o contrato. Agora és **implementador**: recebes o contrato e a representação, e escreves as operações.

Neste laboratório implementas duas coisas:

- a `List` sobre um array (a *array list* dos slides);
- o `Deque` sobre um **array circular** — um ADT que não foi lecionado nas teóricas. A especificação está em `Deque.java` e é a única coisa que precisas de ler antes de começar.

> [!IMPORTANT]
> Nos slides, a `List` está escrita sobre **primitivas** (`elementAt`, `replaceAt`, `insertAt`, `removeAt`). Aqui **não** crias essas primitivas: escreves o código de cada operação diretamente, incluindo os deslocamentos. As primitivas continuam a ser o modelo para explicar «uma representação, várias políticas», mas não são uma camada que se implemente.
>
> Cada operação documenta o seu **custo** no Javadoc. No fim, preenches a tabela de custos em `notas.md`.

> [!NOTE]
> Neste laboratório há testes unitários porque estás a implementar **contratos de ADTs**: os testes são a especificação executável. Não alteres os contratos nem os testes; se um teste falhar, o erro está na implementação.
>
> O projeto é **auto-contido**: não depende da biblioteca da UC (por isso o contrato `List.java` é uma cópia local, com a proveniência indicada no ficheiro).

### Quando um teste falha

1. Lê o nome **e a linha** da falha: o nome descreve o cenário, não a operação culpada; o `assertEquals` mostra o esperado e o obtido, e a linha do teste indica qual operação devolveu o valor errado (no IntelliJ, expande `ListArrayTest > ListContractTest.nomeDoTeste:linha`).
2. Corre só esse teste (ícone ▶ ao lado do método, ou `mvn test -Dtest=ListArrayTest#nomeDoTeste`).
3. Isola a operação suspeita com um caso mínimo — um traço no papel com 2 ou 3 elementos, ou um `main` de rascunho; não alteres os testes fornecidos.
4. Corrige a operação, nunca o teste.

### Objetivos

No final deste laboratório deves ser capaz de:

1. Implementar as operações de uma array list com os deslocamentos corretos;
2. Usar os auxiliares de redimensionamento (`ensureCapacity`, `shrink`) nos sítios certos;
3. Respeitar as validações do contrato (índices e valores `null`);
4. Interpretar uma especificação escrita e implementá-la com um array circular;
5. Explicar o invariante do array circular e o redimensionamento com *unwrap*;
6. Justificar o custo de cada operação a partir do código que escreveste.

---

## 2. O que é fornecido

| Ficheiro | Estado |
| --- | --- |
| `pom.xml` | projeto Maven com JUnit 5; não alterar |
| `List.java` | contrato; cópia da biblioteca da UC; não alterar |
| `Deque.java` | contrato; especificação do bloco; não alterar |
| `ListArray.java` | esqueleto: representação, construtor, `toString`, `ensureCapacity` e `shrink` dados |
| `DequeCircularArray.java` | esqueleto: representação, construtor, `toString`, `ensureCapacity` e `shrink` dados |
| `ProgramaDeque.java` | programa de demonstração completo; não alterar |
| `ListContractTest.java`, `ListArrayTest.java` | testes de contrato da `List`; não alterar |
| `DequeContractTest.java`, `DequeCircularArrayTest.java` | testes de contrato do `Deque`; não alterar |

```text
atad-lab9/
├── pom.xml
└── src/
    ├── main/java/pt/estsetubal/atad/lab9/
    │   ├── List.java
    │   ├── Deque.java
    │   ├── ListArray.java
    │   ├── DequeCircularArray.java
    │   └── ProgramaDeque.java
    └── test/java/pt/estsetubal/atad/lab9/
        ├── ListContractTest.java
        ├── ListArrayTest.java
        ├── DequeContractTest.java
        └── DequeCircularArrayTest.java
```

`ensureCapacity` e `shrink` já estão implementados nas duas classes: a política de redimensionamento não é o exercício, mas **és tu que os chamas**, no momento certo. Repara que a versão do `DequeCircularArray` é **diferente** da da `ListArray`: copia os elementos na ordem lógica e repõe `front = 0` (*unwrap*).

O `toString()` está implementado nas duas classes: repara que o do `DequeCircularArray` usa `(front + i) % elements.length`, ou seja, a ordem **lógica** e não a ordem física.

---

## 3. Plano da sessão

| Parte | Tarefa | Tempo |
| :---: | --- | :---: |
| 1 | Abrir o projeto, correr os testes e ler os contratos | 5 min |
| 2 | `ListArray`: operações, validações e custos | 30 min |
| 3 | `DequeCircularArray`: índices, operações, crescimento com *unwrap* | 45 min |
| 4 | `ProgramaDeque` — demonstração | 10 min |
| 5 | Fecho, revisão de `notas.md` e checklist | 15 min |

---

## 4. Parte 1 — Abrir o projeto (5 min)

1. Na página do repositório (Moodle ou GitHub), copia o URL do projeto;
2. `File` → `New` → `Project from Version Control…`;
3. Abre o `pom.xml` como projeto Maven e confirma o **JDK 21**;
4. Cria o ficheiro `notas.md` na raiz do projeto;
5. Corre os testes (`mvn test`, ou cada classe de teste pelo ícone ▶ ao lado do nome, na margem do editor).

> [!NOTE]
> **Estado inicial:** os testes falham com `UnsupportedOperationException` — é o esperado, os métodos estão por implementar. Começa pela `ListArray`; a `DequeCircularArray` fica para a Parte 3. O `ProgramaDeque` também falha (logo na primeira chamada) até a `DequeCircularArray` estar implementada: corre-o na Parte 4.

---

## 5. Parte 2 — `ListArray` (30 min)

Implementa, pela ordem que preferires, os métodos marcados com `TODO`. O código dos slides serve de referência para os ciclos de deslocamento.

### Requisitos do contrato

- `null` → `IllegalArgumentException` (`add`, `add(int, E)` e `set`);
- índices fora de `0..size` (ou `0..size-1`) → `IndexOutOfBoundsException`;
- `remove(int)` devolve o elemento removido e **anula** o slot que ficou livre;
- `clear()` anula os slots ocupados, repõe `size = 0` e chama `shrink()` (a capacidade pode diminuir).

### Chamar os auxiliares

- `ensureCapacity()` **antes** de escrever o novo elemento, em `add(E)` e `add(int, E)`;
- `shrink()` **no fim** de `remove(int)` e de `clear()`.

### Tabela de custos e perguntas (para `notas.md`)

Escreve as respostas em `notas.md` à medida que avanças. Completa e justifica:

| Operação              | Elementos deslocados | Custo |
| --------------------- | -------------------- | :---: |
| `add(e)`              |                      |       |
| `add(0, e)`           |                      |       |
| `add(i, e)`           |                      |       |
| `get(i)`, `set(i, e)` |                      |       |
| `remove(0)`           |                      |       |
| `remove(i)`           |                      |       |
| `remove(size - 1)`    |                      |       |

**a)** Em que índice é que `add(i, e)` e `remove(i)` **não** deslocam elementos?

**b)** Porque é que `add(e)` é O(1) **amortizado** e não simplesmente O(1)?

**c)** Porque é que `clear()` anula os slots, em vez de apenas fazer `size = 0`? (Pensa em referências a objetos já removidos.)

**d)** `clear()` anula os slots e chama `shrink()`. Porque é que a chamada a `shrink()` faz sentido aqui? (Pensa na ocupação depois de limpar e na capacidade que ficaria reservada.)

**e)** Se o programa fizer muitas inserções e remoções **no início**, qual é o custo total de `n` operações? E se forem no fim?

> [!NOTE]
> **Checkpoint:** no fim da parte, corre `ListArrayTest` no IntelliJ (ou `mvn test -Dtest=ListArrayTest`) — verde (22 testes).

---

## 6. Parte 3 — `DequeCircularArray` (45 min)

O `Deque` tem duas extremidades: frente (*front*) e cauda (*rear*). As operações `addFirst`/`addLast` inserem; `removeFirst`/`removeLast` removem; `peekFirst`/`peekLast` só consultam.

### 6.1. Da representação aos índices

A representação já está dada: `elements`, `front` e `size`. Escreve as respostas em `notas.md` à medida que avanças.

**a)** Escreve o invariante de representação (para `notas.md`).

**b)** Completa as fórmulas:

| Posição                        | Índice |
| ------------------------------ | ------ |
| primeiro elemento (frente)     |        |
| último elemento (cauda)        |        |
| posição livre a seguir à cauda |        |
| posição livre antes da frente  |        |

**c)** Porque é que o `addFirst` tem de somar `elements.length` antes do `%`? O que aconteceria em Java sem essa soma?

### 6.2. Operações

Implementa `addFirst`, `addLast`, `removeFirst`, `removeLast`, `peekFirst`, `peekLast`, `size`, `isEmpty` e `clear`.

- `null` → `IllegalArgumentException`;
- deque vazio → `NoSuchElementException` nas remoções e nos `peek`;
- ao remover, **anula** o slot que fica livre;
- chama `ensureCapacity()` no início de `addFirst`/`addLast` e `shrink()` no fim de `removeFirst`/`removeLast` e de `clear()`.

Os testes verificam a ordem lógica: por exemplo, `addLast(2)`, `addFirst(1)`, `addLast(3)` tem de dar `[1, 2, 3]`, mesmo que os elementos estejam «à volta» do array.

### 6.3. Crescimento com *unwrap*

`ensureCapacity()` e `shrink()` já estão implementados no esqueleto: lê o código antes de os usares.

**d)** Porque é que o `ensureCapacity()` não pode copiar `elements[i]` para `newElements[i]`? O que faz em vez disso?

**e)** Porque é que, depois do redimensionamento, `front` passa a ser `0`?

**f)** Em que ponto de `addFirst`/`addLast` e de `removeFirst`/`removeLast` tens de chamar os auxiliares? Porque é que a ordem (antes de escrever, depois de remover) importa?

### 6.4. Custos

**g)** Qual é o custo de cada operação? Porque é que todas as operações nas extremidades são O(1) amortizado, ao contrário do que aconteceria sobre uma array list?

**h)** Quanto é que o `Deque` melhora uma fila (`addLast` + `removeFirst`) face à array list?

> [!NOTE]
> **Checkpoint:** no fim da parte, corre `DequeCircularArrayTest` no IntelliJ (ou `mvn test -Dtest=DequeCircularArrayTest`) — verde (20 testes), incluindo os testes com 10 000 elementos, o que dá a volta ao array e o que força crescimento com `front > 0`.

---

## 7. Parte 4 — `ProgramaDeque` (10 min)

O `ProgramaDeque.java` já está completo e usa apenas o contrato `Deque`. Abre o ficheiro no IntelliJ e corre-o (▶).

A **saída esperada está no comentário no topo do ficheiro**; compara-a com a que apareceu. Não alteres o programa — podes sempre experimentar depois.

O bloco final usa a capacidade inicial da `DequeCircularArray` (100), que é um detalhe de implementação explicado em comentário no programa: num cliente real não se depende disso.

Para `notas.md`:

**a)** O programa imprime `[98, 99, 100, 101]` depois de o array ter «dado a volta». Porque é que a ordem lógica se mantém?

**b)** O contrato não expõe a capacidade. Porque é que um cliente não deve depender dela?

> [!NOTE]
> **Checkpoint:** a saída do programa coincide com a do comentário no topo do ficheiro.

---

## 8. Parte 5 — Fecho, revisão de `notas.md` e checklist (15 min)

1. Corre `mvn test`: as duas classes de teste têm de ficar verdes (42 testes);
2. Revê o `notas.md` — as tabelas e respostas foram preenchidas nas Partes 2, 3 e 4;
3. Confirma o checklist seguinte.

### Checklist

- [ ] `ListArrayTest` e `DequeCircularArrayTest` verdes;
- [ ] sei dizer quantos elementos cada operação da `List` desloca, em função de `i` e de `size`;
- [ ] sei explicar porque é que `add(0, e)` é O(n) e `add(e)` é O(1) amortizado;
- [ ] sei enunciar o invariante da array list e o do array circular;
- [ ] sei calcular os índices das duas extremidades do `Deque` e explicar o crescimento com *unwrap*;
- [ ] sei porque é que as validações pertencem às operações do contrato.

---

## 9. Erros comuns

| Erro | Efeito | Como detetar |
| --- | --- | --- |
| validar `null` depois de escrever | estado inválido | teste `add(null)` |
| aceitar `index == size` em `get`/`set`/`remove` | índice inválido aceite | testes de índices |
| chamar `ensureCapacity()` depois de escrever | `ArrayIndexOutOfBoundsException` ou elemento perdido | teste dos 10 000 |
| não anular o slot removido | referência pendente | inspecionar slots livres |
| `remove` a deslocar para o lado errado | perde elementos | teste de `remove(i)` |
| `front - 1` sem `+ elements.length` | índice negativo (`%` negativo em Java) | `addFirst` com `front = 0` |
| `addLast` a alterar `front` | ordem corrompida | traço com 3 elementos |
| alterar os auxiliares e copiar `elements[i]` | ordem perdida | teste com `front > 0` |
| exceções erradas (`ArrayIndexOutOfBoundsException`) | contrato violado | testes de exceções |
| `toString` na ordem física | ordem errada | teste com *wrap* |

---

## 10. Referências

- Deck 9 — *Arrays e estruturas semi-estáticas* (primitivas, políticas, fila e array circular).
- `List.java` e `Deque.java` — contratos deste projeto.
- Ficha 9 — exercícios de representação, custos e `Deque`.
- Biblioteca da UC (`com.brunomnsilva.adt`), branch `student`, para treino autónomo de `Stack`, `Queue`, `List` e `Map`.
