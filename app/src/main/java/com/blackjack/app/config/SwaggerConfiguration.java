package com.blackjack.app.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class SwaggerConfiguration {

    @Value("${app.api.title:${spring.application.name:BlackJack App}}")
    private String appTitle;

    @Value("${app.api.version:0.0.1-SNAPSHOT}")
    private String apiVersion;

    @Value("${app.api.contact.name:Pol Serrano Franquesa}")
    private String contactName;

    @Value("${app.api.contact.email:polserranof@gmail.com}")
    private String contactEmail;

    @Value("${app.api.contact.url:https://github.com/polserrano8}")
    private String contactUrl;

    @Value("${app.api.license.name:MIT License}")
    private String licenseName;

    @Value("${app.api.license.url:https://opensource.org/licenses/MIT}")
    private String licenseUrl;

    @Value("${app.api.server.url:}")
    private String publicServerUrl;

    @Value("${app.api.server.description:}")
    private String publicServerDescription;

    @Value("${server.port:8080}")
    private String serverPort;

    @Value("${server.servlet.context-path:}")
    private String contextPath;

    @Bean
    public OpenAPI myOpenAPI(){
        String basePath = normalizeContextPath(contextPath);
        String localServerUrl = "http://localhost:" + serverPort + basePath;
        List<Server> servers = new ArrayList<>();
        servers.add(new Server()
                .url(localServerUrl)
                .description("Servidor de desarrollo"));
        if (publicServerUrl != null && !publicServerUrl.isBlank()) {
            String description = publicServerDescription == null || publicServerDescription.isBlank()
                    ? "Servidor publico"
                    : publicServerDescription;
            servers.add(new Server()
                    .url(publicServerUrl)
                    .description(description));
        }

        return new OpenAPI()
                .info(new Info()
                        .title(appTitle)
                        .version(apiVersion)
                        .description("""
                                ## API REST para juego de Blackjack
                                
                                Esta API permite gestionar partidas de Blackjack con las siguientes funcionalidades:
                                
                                ### Funcionalidades principales:
                                - **Gestión de partidas**: Crear, consultar y eliminar partidas
                                - **Mecánicas de juego**: Pedir carta (Hit) y Plantarse (Stand)
                                - **Gestión de jugadores**: Crear, actualizar y eliminar perfiles de jugadores
                                - **Sistema de ranking**: Consultar clasificación de jugadores por victorias
                                
                                ### Reglas del Blackjack:
                                - El objetivo es conseguir 21 puntos o acercarse lo máximo posible sin pasarse
                                - Las cartas numéricas valen su número
                                - J, Q, K valen 10 puntos
                                - El As vale 11 o 1 (se ajusta automáticamente)
                                - Si superas 21, pierdes automáticamente (Bust)
                                - La banca pide cartas hasta alcanzar 17 o más
                                
                                ### Estados de la partida:
                                | Estado | Descripción |
                                |--------|-------------|
                                | `IN_PROGRESS` | Partida en curso |
                                | `PLAYER_BLACKJACK` | Blackjack del jugador (21 con 2 cartas) |
                                | `PLAYER_WINS` | Victoria del jugador |
                                | `DEALER_WINS` | Victoria de la banca |
                                | `PLAYER_BUST` | Jugador se pasa de 21 |
                                | `DEALER_BUST` | Banca se pasa de 21 |
                                | `TIE` | Empate |
                                """)
                        .contact(new Contact()
                                .name(contactName)
                                .email(contactEmail)
                                .url(contactUrl))
                        .license(new License()
                                .name(licenseName)
                                .url(licenseUrl)))
                        .servers(servers)
                        .tags(List.of(
                                new Tag()
                                        .name("Game Controller")
                                        .description("Endpoints para gestionar partidas de Blackjack"),
                                new Tag()
                                        .name("Player Controller")
                                        .description("Endpoints para gestionar jugadores y ranking")));
    }

    private static String normalizeContextPath(String contextPath) {
        if (contextPath == null || contextPath.isBlank() || "/".equals(contextPath)) {
            return "";
        }
        return contextPath.startsWith("/") ? contextPath : "/" + contextPath;
    }
}
