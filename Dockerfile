# Basit çözüm: Gradle + Ktor uygulamasını container içinde çalıştır

FROM eclipse-temurin:17-jdk-alpine

# Çalışma klasörü
WORKDIR /app

# Tüm projeyi kopyala
COPY . .

# Gradle wrapper'ı çalıştırılabilir yap
RUN chmod +x ./gradlew

# Ktor default port
EXPOSE 8080

# Container başladığında uygulamayı çalıştır
CMD ["./gradlew", "run", "--no-daemon"]
