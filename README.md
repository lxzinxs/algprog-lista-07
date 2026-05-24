# 📊 Java Collections: Manipulação de Dados e Análise Estatística

Este repositório contém uma coleção de soluções desenvolvidas em **Java** voltadas para a resolução de problemas de lógica de programação, mapeamento de dados indexados, estruturas condicionais complexas e análise estatística com coleções dinâmicas (`ArrayList`).

---

## 📂 Lista de Exercícios e Funcionalidades

Os exercícios implementam estruturas dinâmicas para resolver problemas de processamento de dados e classificação lógica:

* **Exercício 01 (Análise Meteorológica)**: Recebe a temperatura média de cada um dos 12 meses do ano e armazena-as em uma lista. O sistema calcula a média aritmética anual e exibe, com o nome do mês por extenso, todas as temperaturas que ficaram acima dessa média global.
* **Exercício 02 (Classificador de Investigação)**: Cria um fluxo de 5 perguntas criminais estruturadas utilizando listas. Com base no acúmulo de respostas positivas, o programa executa uma árvore de decisão para classificar o indivíduo entre as categorias de segurança: *Inocente*, *Suspeita*, *Cúmplice* ou *Assassino*.
* **Exercício 03 (Estatística de Notas)**: Lê um volume indeterminado de notas financeiras ou acadêmicas, encerrando a entrada de dados com o gatilho `-1`. A partir dos dados consolidados, gera um relatório analítico contendo:
    * Quantidade total de registros lidos.
    * Exibição linear (um ao lado do outro) e exibição reversa (um abaixo do outro).
    * Cálculo somatório e média aritmética real.
    * Indicadores de volumetria: contagem de valores estritamente acima da média e contagem de valores abaixo da nota de corte sete (7.0).
* **Exercício 04 (Distribuição de Comissões e Faixas Salariais)**: Vetoriza e processa o faturamento bruto de uma equipe de vendedores. O programa calcula a receita final baseada em salário fixo ($200) somado a 9% de comissão. Utilizando uma lista estruturada como array de contadores por buckets indexados, agrupa e exibe a quantidade de profissionais em 9 faixas salariais distintas (de $200 a $1000 em diante).

---

## 🛠️ Tecnologias e Conceitos Aplicados

* **Linguagem**: Java
* **Estruturas de Armazenamento**: `ArrayList<Double>` para séries numéricas flexíveis e `ArrayList<Integer>` para contadores por buckets de dados.
* **Algoritmos e Lógica**:
    * Controle de loops indeterminados com sentinelas de parada (`while (valor != -1)`).
    * Cálculo de deslocamento de índice matemático para mapeamento de intervalos numéricos.
    * Manipulação de loops inversos e formatação de strings com precisão decimal (`System.out.printf`).

---

## 🚀 Como Executar

1. Certifique-se de possuir o **Java Development Kit (JDK)** configurado no ambiente.
2. Acesse o terminal e compile o arquivo desejado:
   ```bash
   javac Exercicio_01.java

  ---

  *Desenvolvido por Lucas Nery Miranda*
  *Estudante de Ciência da Computação - UNA*
