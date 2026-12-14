package com.newton.library.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
  @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
  @Bean UserDetailsService users(PasswordEncoder encoder) {
    return new InMemoryUserDetailsManager(
      User.withUsername("admin").password(encoder.encode("admin123")).roles("ADMIN").build(),
      User.withUsername("librarian").password(encoder.encode("lib123")).roles("LIBRARIAN").build());
  }
  @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
    return http.csrf(csrf -> csrf.disable())
      .headers(h -> h.frameOptions(f -> f.sameOrigin()))
      .authorizeHttpRequests(a -> a
        .requestMatchers("/h2-console/**", "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**").permitAll()
        .requestMatchers(HttpMethod.GET, "/api/books/**", "/api/members/**").hasAnyRole("ADMIN","LIBRARIAN")
        .anyRequest().hasAnyRole("ADMIN","LIBRARIAN"))
      .httpBasic(Customizer.withDefaults()).build();
  }
}
