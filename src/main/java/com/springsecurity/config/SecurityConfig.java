package com.springsecurity.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.springsecurity.service.impl.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

	/*	This code is only for In memory Basic Authentication
	 * @Bean SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	 * 
	 * http.csrf(AbstractHttpConfigurer::disable) .authorizeHttpRequests( auth ->
	 * auth.requestMatchers("/api/v1/account/test").permitAll().anyRequest().
	 * authenticated()) .httpBasic(Customizer.withDefaults()); // This will Enable
	 * Basic Authentication return http.build(); }
	 * 
	 * @Bean UserDetailsService userDetailsService() { UserBuilder users =
	 * User.withDefaultPasswordEncoder(); UserDetails user =
	 * users.username("user").password("password").roles("USER").build(); return new
	 * InMemoryUserDetailsManager(user); }
	 */

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(AbstractHttpConfigurer::disable)
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/api/v1/account/test", "/api/v1/user/signup").permitAll().anyRequest().authenticated())
				.httpBasic(Customizer.withDefaults()); // This will Enable Basic Authentication
		return http.build();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public UserDetailsService userDetailsService() {
		return new CustomUserDetailsService();
	}

	@Bean
	public AuthenticationProvider authenticationProvider(CustomUserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
		provider.setPasswordEncoder(passwordEncoder);

		return provider;
	}

}
