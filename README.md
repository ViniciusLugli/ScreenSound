# AppMusica

Aplicacao de linha de comando em Java/Spring Boot para cadastrar artistas e musicas em PostgreSQL e consultar um resumo do artista via Gemini.

## Tecnologias
- Java 21, Maven
- Spring Boot 4.0.0 (CommandLineRunner, Spring Data JPA)
- PostgreSQL
- dotenv-java (variaveis de ambiente)
- google-genai (modelo Gemini)

## Funcionalidades
- Cadastro de artistas (solo/dupla/banda) e persistencia em banco.
- Cadastro de musicas vinculando a um artista existente.
- Listagem de todas as musicas ordenadas pelo artista.
- Listagem de musicas filtrando por artista.
- Consulta de resumo de artista usando Gemini (requer rede e API key).

## Pre-requisitos
- Java 21 instalado e configurado.
- Maven instalado.
- PostgreSQL em execucao.

## Configuracao
1) Banco de dados
- Crie um database (padrao: `exercicio`) e ajuste credenciais em `src/main/resources/application.properties` caso necessario.
- Por padrao: `jdbc:postgresql://localhost:5433/exercicio`, usuario `postgres`, senha `root`.
- O schema e gerenciado pelo Hibernate com `spring.jpa.hibernate.ddl-auto=update`.

2) Variaveis de ambiente
- Crie um arquivo `.env` na raiz com sua chave do Gemini:
  ```
  API_KEY=sua_chave_aqui
  ```
- Nao versione esse arquivo.

## Execucao
1) Instale dependencias e gere o build:
   ```
   mvn clean package
   ```
2) Suba a aplicacao (abre o menu no terminal):
   ```
   mvn spring-boot:run
   ```

## Menu rapido
- 1: Cadastrar artista
- 2: Cadastrar musicas para um artista
- 3: Listar todas as musicas
- 4: Buscar musicas de um artista
- 5: Consultar resumo de um artista via Gemini
- 9: Sair

## Observacoes
- Certifique-se de que o banco exista antes de subir a aplicacao.
- A consulta ao Gemini depende de rede e da variavel `API_KEY` definida.
