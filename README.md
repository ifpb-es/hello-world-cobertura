### JaCoCo - http://www.eclemma.org/jacoco/

1) Relatório

1.1) Executar os seguintes alvos maven para geração do relatório:
./mvnw clean jacoco:prepare-agent package jacoco:report

1.2) Visualizar o relatório gerado em "target/site/jacoco/index.html"

2) Check:

2.1) Executar os seguintes alvos maven para verificação se atende às restrições: 

./mvnw clean jacoco:prepare-agent package jacoco:check


### Clover - https://bitbucket.org/atlassian/clover

1) Relatório

1.1) Executar os seguintes alvos maven "clean clover:setup test clover:aggregate clover:clover" para geração do relatório

1.2) Visualizar o relatório gerado em "target\site\clover\index.html"

2) Check

2.1) Executar os seguintes alvos maven para verificação se atende às restrições:

./mvnw clean clover:setup test clover:aggregate clover:check