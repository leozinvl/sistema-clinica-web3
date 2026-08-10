## Configuração do banco de dados

Não inclui o `application.properties` no repositório por segurança

Utilize o arquivo: `src/main/resources/application.properties.example` como modelo

Crie um arquivo chamado:
`application.properties` e configure os dados do seu banco de dados.

Exemplo:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/clinica
spring.datasource.username=root
spring.datasource.password=SUA_SENHA
