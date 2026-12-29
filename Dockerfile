FROM maven:3.9-eclipse-temurin-25 as build
WORKDIR /build

COPY openapi openapi
COPY pom.xml .
COPY plantcare-weather-api/pom.xml plantcare-weather-api/
COPY plantcare-weather-services/pom.xml plantcare-weather-services/

COPY plantcare-weather-api/src plantcare-weather-api/src
COPY plantcare-weather-services/src plantcare-weather-services/src

# testi se izvajajo v CI, tu jih preskočimo
RUN mvn -B package -DskipTests

# samo JRE in zgrajena aplikacija
FROM eclipse-temurin:25-jre
WORKDIR /app

COPY --from=build /build/plantcare-weather-api/target/quarkus-app/lib/ lib/
COPY --from=build /build/plantcare-weather-api/target/quarkus-app/*.jar ./
COPY --from=build /build/plantcare-weather-api/target/quarkus-app/app/ app/
COPY --from=build /build/plantcare-weather-api/target/quarkus-app/quarkus/ quarkus/

USER 1000

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "quarkus-run.jar"]