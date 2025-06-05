# SoccerNow: Gestão de Jogos de Futsal

Este trabalho foi realizado por:

- Frederico Dias nº59807 (Conjunto de Casos C1)
- Manuel Leitão nº59809 (Conjunto de Casos C2)
- Tiago Gamboa nº59838 (Conjunto de Casos C3)

A segunda fase do trabalho foi realizado por:

- Frederico Dias nº59807 (TymeLeaf e página Web.)
- Manuel Leitão nº59809 (JavaFx e ficheiros .fxml)
- Miguel Simões nº60451 (Backend para Web e JavaFx. Filtros para Web)

Para correr o projeto:
Ter a aplicação do DockerDesktop ligada
Na pasta SoccerNow, executar o comando num terminal: docker-compose up --build
Esperar pela mensagem: Executando sanity tests.

Para inicializar a Interface Gráfica:
No mesmo diretório que o docker, correr noutro terminal o comando: mvn spring-boot:run (certifique-se que está em ambiente linux ou, se estiver em Windows, ter o WSL instalado)
Após correr, ir a um browser e colocar o seguinte URL: "http://localhost:8080" . Abrirá uma página para autenticação, que é mock, ou seja, aceita qualquer nome e password introduzida.

Para inicializar o JavaFX:
Ir para o diretório JavaFx, noutro terminal, e executar o comando: mvn clean javafx:run
Esperar um momento até aparecer a aplicação para Login. A lógica é a mesma que a da Interface Gráfica, com o detalhe de que aceita mesmo sem conteúdo no login.

Foi introduzida uma base de dados no projeto denominada data.sql, de maneira a poder carregar dados pré-definidos quando é executado o docker.
