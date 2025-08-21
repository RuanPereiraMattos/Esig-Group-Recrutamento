# Esig Group Recrutamento

1. Dentro de resources foi criado o 'esig_group_recrutamento.sql' para a criação do banco de dados e de todas as tabelas
2. Neste link https://github.com/RuanPereiraMattos/XlsxReader.git existe o repositório no GitHub que foi usado para ler
   o arquivo que a empresa Esig Group me mandou para realizar a 'leitura' das informações de uma planilha para realizar
   a inserção no banco de dados
3. Controllers, Models e Repositories: Cargo, Vencimentos, CargoVencimentos, Pessoa e PessoaSalarioConsoliado. Foram
   criados para a manipulação dos dados do mysql para o front-end html para o cliente poder ver as informações de
   maneira organizada.
4. Obs.: Como foram 'oferecidos' desafios, venho por meio deste comentar o único desafio que consegui completar e que
   fico muito orgulhoso pois foi apenas depois de ter feito o mesmo, que fui ler na lista de desafios que ele estava la.
   Que no caso é o desafio de quando o usuário solicita o cálculo dos salários, realizar de forma assincrina, pois como
   são 3000 registros, demora um tempo até o código passar por todos. Venho aqui felizmente escrever que acabei fazendo
   sozinho sem saber que era desafio pois vi que demorava muito a resposta para o cliente.

## Instruções para utilização desse projeto

1. Tendo em mãos a planilha nescessária para preenchimento do banco de dados com as informações corretas, dentro de
   resources aqui mesmo nesse projeto, existe o arquivo .sql para a criação do banco de dados assim como as tabelas.
   Sugiro que você vá por dentro do mysql dentro do terminal mesmo e execute por lá.
2. Após criar o banco de dados e as tabelas, faça download do XlsxReader através deste
   link: https://github.com/RuanPereiraMattos/XlsxReader.git e execute o código passando o arquivo xlsx correto para a
   aplicação. Mas lembrando, execute através de alguma IDE ou se for usar direto através do .JAR que também está nesse
   link, execute atraves do terminal com o seguinte comando "java -jar XlsxReader.jar".
3. Após a inserção dos dados dentro das tabelas é hora de colocar esse projecto para rodar. Para realizar essa opecação, faça download ou close esse repositório na sua máquina onde achar melhor, após isso abra a sua IDE de preferência, eu usei o Eclipse por questão de integração do Tomcat e por ser gratuito. Se você estiver usando o Eclipse siga normalmente para o passo 9, senão eu admito que não sei como é a importação desse projeto em outras IDEs de maneira certera que irá funcionar.
5. Dentro do Eclipse e com o projeto já colocado corretamente dentro da pasta que desejar, vá em 'File', 'Import', dentro de 'Maven', escolha 'Existing Maven Project', 'Browse' e vá até a pasta onde você clonou do GitHub ou onde você descompactou o arquivo. Se for preciso marque a caixa de seleção que é relacionada ao 'pom.xml' em 'Project' e clique em 'Finish'.
6. Com a aba 'Project Explorer' aberta, clique com o botão esquerdo em cima do projeto e vá em 'Properties'. Na aba 'Project Facets', se estiver aparecendo um texto como um link para converter o projeto em 'Facets', clique.
7. Marque os seguintes itens: 'Dynamic Web Module', 'Java', 'JavaScript', 'JavaServer Faces'. No canto direito, em 'Runtimes', selecione o 'Apache Tomcat', a versão que eu rodei foi a 11.0, então dependendo você ainda terá que baixar a mesma. Após selecionado o 'Apache Tomcat' clique em 'Apply and Close'.
8. Volte para a aba 'Properties' do projeto, vá em 'Deployment Assembly' e se certifique de que no lado esquerdo, logo abaixo do 'Source', existe um item chamado: 'Maven Dependencies'. Se não tiver, clique em 'Add', 'Java Build Path Entries' e finalmente marque 'Maven Dependencies' e clique em finish. Por ultimo nessa tela, 'Apply and Close' novamente.
9. Botão direito em cima do projeto, 'Maven', 'Update Project', certifique-se de que o projeto está selecionado na aba 'Available Maven Codebases', na parte inferior da tela, marque 'Force Update of Snapshots/Releases' e clique em 'Ok'. Espere um pouco olhando para o canto inferior direito do Eclipse para ver se já sumiu a mensagem de que está baixando as dependências que você não tinha ou as que estavam atualizando.
7. Após a inserção dos dados dentro das tabelas é hora de colocar esse projecto para rodar. Não sei exatamente como será
   o nome final dele, pois estou neste exato momento escrevendo esse arquivo antes desmo de criar o diretório no GitHub
   pois já quero que tudo vá junto para o Gitub.
    