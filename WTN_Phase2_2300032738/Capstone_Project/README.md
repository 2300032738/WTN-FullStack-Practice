# Learning Management System
Spring Boot 3 microservices + React. Needs Java 17, Maven, Node 18+, MySQL on 3306 (user `root`, password `root`).

## Run
    cd backend
    mvn clean package
    java -jar eureka-server/target/eureka-server-1.0.jar
Then start each other service the same way, one terminal each, and finally `api-gateway`.

    cd frontend
    npm install
    npm run dev

Open http://localhost:5173. Demo admin: admin@lms.com / root

Ports: Eureka 8761, gateway 8080, services 8081-8087.

These passwords and the JWT secret are for local use only. Change them before deploying.
