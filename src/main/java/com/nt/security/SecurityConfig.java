package com.nt.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
//	@Bean
//	public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
//		http
//		.csrf(csrf -> csrf.disable())
//		.authorizeHttpRequests(auth -> auth.requestMatchers("/","/home","/oauth2/**").permitAll()
//		.anyRequest().authenticated())
//		.formLogin(form -> form
//                .loginPage("/login")           // optional: your custom login page
//                .defaultSuccessUrl("/home", true)  // redirect after login
//                .permitAll()
//            )
//        .oauth2Login(oauth2 -> oauth2
//                .loginPage("/login")            // reuse same login page for OAuth2
//            );
//		
//		return http.build();
//	}
	
	@Bean
    public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/", "/home", "/oauth2/**").permitAll()
                    .anyRequest().authenticated()
            )
            .formLogin(form -> form
                  .defaultSuccessUrl("/home", true)  // redirect after login
                  .permitAll()
              )
            .oauth2Login(oauth2 -> oauth2
                  .defaultSuccessUrl("/home", true)            
                  );
        return http.build();
    }

}
