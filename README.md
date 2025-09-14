# Projeto Usando Classes em Java

![Uniube](https://img.shields.io/badge/-Uniube-073742?style=flat&logo=Uniube&logoColor=white)
![Java](https://img.shields.io/badge/-Java-800622?style=flat&logo=Java&logoColor=white)
![NetBeans](https://img.shields.io/badge/-NetBeans-007396?style=flat&logo=NetBeans&logoColor=white)
![GitHub](https://img.shields.io/badge/-GitHub-000000?style=flat&logo=GitHub&logoColor=white)

Este projeto tem objetivo **educacional** e foi desenvolvido para a disciplina de **Programação Orientada a Objetos** do curso de Ciência de Dados na Uniube, utilizando a linguagem **Java**.

## Descrição

O projeto simula uma fábrica de automóveis, permitindo o cadastro de diferentes tipos de veículos (Carro e Moto) com suas características específicas. O usuário pode interagir via terminal para cadastrar veículos e visualizar suas informações.

## Estrutura de Classes

- [`fabricaauto.Automovel`](src/fabricaauto/Automovel.java): Classe base para veículos, contendo atributos comuns como cor, modelo, placa, estado de ligado e movimento.
- [`fabricaauto.Carro`](src/fabricaauto/Carro.java): Herda de Automovel, adicionando atributos como teto solar e métodos para abrir/fechar o carro.
- [`fabricaauto.Moto`](src/fabricaauto/Moto.java): Herda de Automovel, adicionando atributos como freio ABS e baú, além de método para alarme.
- [`fabricaauto.FabricaAuto`](src/fabricaauto/FabricaAuto.java): Classe principal com o método `main`, responsável pela interação com o usuário e instanciamento dos veículos.

## Como executar

1. Instalação do JDK (Java Development Kit):

    - 1.1 Instale o JDK 21 ou superior de acordo com o seu sistema operacional: [Instalar JDK](https://www.oracle.com/br/java/technologies/downloads/)
    - 1.2 Para facilitar o desenvolvimento foi utilizado uma IDE, que no meu caso foi o Apache NetBeans: [Instalar NetBeans](https://netbeans.apache.org/download/index.html)

    > [!IMPORTANT]
    > Para o projeto foi utilizado o JDK 24 e a IDE NetBeans 27.

2. Clonar o repositório:

    ```bash
    git clone https://github.com/Danieltandrade/Projeto-Usando-Classes-Em-Java.git
    ```

3. Navegue para o diretório do projeto:

    ```bash
    cd fabricaAuto
    ```

4. Execute o projeto:

    Abra o projeto no NetBeans e execute o projeto seguindo as instruções pedidas no terminal.
    Segue abaixo um exemplo de execução:

    ![imgagem 1](images/imagem1.png)


    > [!IMPORTANT]
    > O projeto pode ser melhorado melhorando a interface do usuário com cadastro interativo dos veículos

## Licensa

Este repositório está licenciado sob a licenca [Apache 2.0](https://github.com/Danieltandrade/Projeto-Usando-Classes-Em-Java/blob/main/LICENSE).

## Conclusão

Este projeto foi de grande aprendizado e serviu para reforçar meus conhecimento em Programação Orietada a Objetos. Consegui aplicar conceitos sobre classes e herança, abordando também conceitos sobre atributos públicos e privados, métodos e construtores, além de entender os conceitos sobre encapsulamento e polimorfismo.
Mais uma vez agradeço a Uniube por oferecer essa oportunidade de aprendizado.
