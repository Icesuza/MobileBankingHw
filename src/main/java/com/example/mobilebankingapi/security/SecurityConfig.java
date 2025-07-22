package com.example.mobilebankingapi.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ReflectiveScan;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final UserDetailsService userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final String ROLE_ADMIN = "ADMIN";
    private final String ROLE_STAFF = "STAFF";
    private final String ROLE_CUSTOMER = "CUSTOMER";

//    @Bean
//    public InMemoryUserDetailsManager inMemoryUserDetailsManager() {
//        InMemoryUserDetailsManager manager = new InMemoryUserDetailsManager();
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password(passwordEncoder.encode("qwer@1234"))
//                .roles("ADMIN")
//                .build();
//        manager.createUser(admin);
//
//        UserDetails staff = User.builder()
//                .username("staff")
//                .password(passwordEncoder.encode("qwer@1234"))
//                .roles("STAFF")
//                .build();
//        manager.createUser(staff);
//
//        UserDetails customer = User.builder()
//                .username("customer")
//                .password(passwordEncoder.encode("qwer@1234"))
//                .roles("CUSTOMER")
//                .build();
//        manager.createUser(customer);
//        return manager;
//    }
    public DaoAuthenticationProvider daoAuthenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        return daoAuthenticationProvider;
    }

    @Bean
    public SecurityFilterChain configure(HttpSecurity http) throws Exception {

        //1.Make all endpoint secure
        http.authorizeHttpRequests(endpoint ->
                endpoint
                        .requestMatchers(HttpMethod.POST,"api/v1/customers/**").hasAnyRole(ROLE_ADMIN,ROLE_STAFF)
                        .requestMatchers(HttpMethod.DELETE,"api/v1/customers/**").hasAnyRole(ROLE_ADMIN)
                        .requestMatchers(HttpMethod.PUT,"api/v1/customers/**").hasAnyRole(ROLE_ADMIN,ROLE_STAFF,ROLE_CUSTOMER)
                        .requestMatchers(HttpMethod.GET,"api/v1/customers/**").hasAnyRole(ROLE_ADMIN,ROLE_STAFF,ROLE_CUSTOMER)
                        .requestMatchers("api/v1/accounts/**").hasAnyRole(ROLE_ADMIN,ROLE_CUSTOMER)
                        .anyRequest()
                .authenticated());

        // Set Security mechanism
        http.httpBasic(Customizer.withDefaults());

        //Disable form login of web
        http.formLogin(formLogin -> formLogin.disable());

        //CSRF common protection
        http.csrf(csrf -> csrf.disable());

        //2.Make Stateless API
        http.sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();
    }
}
