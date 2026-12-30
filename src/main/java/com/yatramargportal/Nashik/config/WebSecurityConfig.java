package com.yatramargportal.Nashik.config;

import com.yatramargportal.Nashik.filters.JwtAuthFilter;
import com.yatramargportal.Nashik.handlers.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

import static com.yatramargportal.Nashik.entity.enums.Role.ADMIN;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
@EnableMethodSecurity(securedEnabled = true)
public class WebSecurityConfig {




        private final JwtAuthFilter jwtAuthFilter;
        private final OAuth2SuccessHandler oAuth2SuccessHandler;

        private static final String[] publicRoutes = {
                "/error",
                "/auth/**",
                "/frontend.html",
                "/front.html",
                "/demo.html"
        };

        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

            httpSecurity
                    // Enable CORS
                    .cors(cors -> {})

                    .authorizeHttpRequests(
                            auth -> auth

                                    .requestMatchers(
                                            HttpMethod.POST,
                                            "/auth/admin/suppliers"
                                    )
                                    .hasRole(ADMIN.name())

                                    // Allow CORS preflight requests

                                    .requestMatchers(publicRoutes).permitAll()
                                    .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()

                                    .requestMatchers(HttpMethod.GET, "/posts/**").permitAll()

                                    .requestMatchers(HttpMethod.POST, "/posts/**")
                                    .hasAnyRole(ADMIN.name())

                                    .anyRequest().authenticated()
                    )

                    .csrf(csrfConfig -> csrfConfig.disable())

                    .sessionManagement(sessionConfig -> sessionConfig
                            .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                    )

                    .addFilterBefore(
                            jwtAuthFilter,
                            UsernamePasswordAuthenticationFilter.class
                    )

                    .oauth2Login(oauth2Config -> oauth2Config
                            .failureUrl("/login?error=true")
                            .successHandler(oAuth2SuccessHandler)
                    );

            return httpSecurity.build();
        }

        @Bean
        CorsConfigurationSource corsConfigurationSource() {

            CorsConfiguration configuration = new CorsConfiguration();

            // Your Live Server frontend
            configuration.setAllowedOrigins(List.of(
                    "http://127.0.0.1:5500",
                    "http://localhost:5500"

            ));

            configuration.setAllowedMethods(List.of(
                    "GET",
                    "POST",
                    "PUT",
                    "DELETE",
                    "OPTIONS",
                    "PATCH"
            ));

            configuration.setAllowedHeaders(List.of("*"));

            // Required because refresh token is stored in HttpOnly cookie
            configuration.setAllowCredentials(true);

            UrlBasedCorsConfigurationSource source =
                    new UrlBasedCorsConfigurationSource();

            source.registerCorsConfiguration("/**", configuration);

            return source;
        }

        @Bean
        AuthenticationManager authenticationManager(
                AuthenticationConfiguration config
        ) throws Exception {
            return config.getAuthenticationManager();
        }

}
