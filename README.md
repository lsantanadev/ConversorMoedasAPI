# 💱 Conversor de Moedas API

![GitHub repo size](https://img.shields.io/github/repo-size/lsantanadev/ConversorMoedasAPI?style=for-the-badge)
![GitHub language count](https://img.shields.io/github/languages/count/lsantanadev/ConversorMoedasAPI?style=for-the-badge)

> Status do Projeto: ✔️ Concluído

## 📌 Índice
* [Descrição do Projeto](#-descrição-do-projeto)
* [Funcionalidades](#-funcionalidades)
* [Acesso ao Projeto](#-acesso-ao-projeto)
* [Abrir e rodar o projeto](#%EF%B8%8F-abrir-e-rodar-o-projeto)
* [Tecnologias utilizadas](#-tecnologias-utilizadas)
* [Autor](#-autor)

## 📄 Descrição do Projeto
O **Conversor de Moedas API** é uma aplicação desenvolvida em Java que permite a conversão de valores entre diferentes moedas de forma dinâmica. O sistema consome dados atualizados em tempo real através da integração com a [ExchangeRate-API](https://www.exchangerate-api.com/).

## 🚀 Funcionalidades
A aplicação funciona via linha de comandos e oferece um menu interativo com as seguintes opções de conversão:
- `[ 1 ]` Dólar (USD) para Real brasileiro (BRL)
- `[ 2 ]` Real brasileiro (BRL) para Dólar (USD)
- `[ 3 ]` Euro (EUR) para Real brasileiro (BRL)
- `[ 4 ]` Real brasileiro (BRL) para Euro (EUR)
- `[ 5 ]` Sair da aplicação

## 📁 Acesso ao Projeto
Você pode acessar o código-fonte deste projeto clonando este repositório diretamente para a sua máquina local:
```bash
git clone [https://github.com/lsantanadev/ConversorMoedasAPI.git](https://github.com/lsantanadev/ConversorMoedasAPI.git)

```

## 🛠️ Abrir e rodar o projeto

Para executar este projeto, siga os passo a passo:

1. Abra a pasta do projeto em sua IDE de preferência, como o IntelliJ IDEA.
2. Certifique-se de adicionar a biblioteca **Gson** nas dependências do seu projeto.
3. Na classe `ConsultaMoeda`, substitui o valor da variável `API_KEY` pela tua chave pessoal de acesso da ExchangeRate-API.
4. Execute a classe principal `Main.java`.

## 💻 Tecnologias utilizadas

* **Java**
* **Biblioteca Gson:** Utilizada para a conversão do corpo da resposta JSON num *Record* Java.
* **HttpClient / HttpRequest:** Utilizados para o envio de pedidos HTTP e receção das taxas de câmbio da API.

## 👨‍💻 Autor

**Leonardo Santana**

Estudante de Análise e Desenvolvimento de Sistemas (ADS)

```