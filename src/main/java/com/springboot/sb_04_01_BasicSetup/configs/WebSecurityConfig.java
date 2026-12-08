package com.springboot.sb_04_01_BasicSetup.configs;

import com.springboot.sb_04_01_BasicSetup.entities.enums.Permission;
import com.springboot.sb_04_01_BasicSetup.filters.JwtAuthFilter;
import com.springboot.sb_04_01_BasicSetup.handlers.OAuth2SuccessHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static com.springboot.sb_04_01_BasicSetup.entities.enums.Role.ADMIN;
import static com.springboot.sb_04_01_BasicSetup.entities.enums.Role.CREATOR;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;

    private static final String[] publicRoutes  = {
            // "/posts",
            "/auth/**", "/home.html"
    };

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(publicRoutes).permitAll()
                        .requestMatchers("/posts/**").authenticated()
//                        .requestMatchers(HttpMethod.GET ,"/posts/**").permitAll()
//                        .requestMatchers(HttpMethod.POST ,"/posts/**").hasAnyRole(ADMIN.name(), CREATOR.name())
//                        .requestMatchers(HttpMethod.POST ,"/posts/**").hasAnyAuthority(Permission.POST_CREATE.name())
//                        .requestMatchers(HttpMethod.GET ,"/posts/**").hasAnyAuthority(Permission.POST_VIEW.name())
//                        .requestMatchers(HttpMethod.PUT ,"/posts/**").hasAnyAuthority(Permission.POST_UPDATE.name())
//                        .requestMatchers(HttpMethod.DELETE ,"/posts/**").hasAnyAuthority(Permission.POST_DELETE.name())
//                        .requestMatchers("/posts/**").hasAnyRole("ADMIN")
                        .anyRequest().authenticated())
                // JFF - Disable CSRF Validation at backend
                .csrf(csrfConfig -> csrfConfig.disable())
                // Disbale Sessions and session ID
                .sessionManagement(sessionConfig -> sessionConfig.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
                .oauth2Login(oauth2Config -> oauth2Config
                        .failureUrl("/login?error=true")
                        .successHandler(oAuth2SuccessHandler));
//                .sessionManagement(sessionConfig -> sessionConfig.maximumSessions(1))
//                .formLogin(Customizer.withDefaults());
        // .formLogin(form -> form.disable());

        return httpSecurity.build();
    }

//    @Bean
//    UserDetailsService myInMemoryUserDetailsService() {
//        UserDetails normalUser = User
//                .withUsername("krishna")
//                .password(passwordEncoder().encode("pass"))
//                .roles("USER")
//                .build();
//
//        UserDetails adminUser = User.withUsername("admin")
//                .password(passwordEncoder().encode("pass"))
//                .roles("ADMIN")
//                .build();
//
//        return new InMemoryUserDetailsManager(normalUser, adminUser);
//    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration config)throws Exception {
        return config.getAuthenticationManager();
    }
}
