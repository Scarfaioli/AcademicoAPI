# Usando Amazon Corretto baseado em Alpine (bem mais leve)
FROM amazoncorretto:17-alpine

# Cria a pasta dentro da imagem
RUN mkdir -p /app/logs

# Copiar o jar gerado para dentro do container
COPY target/academico-0.0.1-SNAPSHOT.jar /app/academico-0.0.1-SNAPSHOT.jar

# Definir diretório de trabalho no container
WORKDIR /app

# Expõe a porta que sua aplicação usa (ex: 8080)
EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "academico-0.0.1-SNAPSHOT.jar"]


