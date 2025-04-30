package com.elearning.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity // without this PreAuthorize will not work
public class SecurityConfig {

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.authorizeHttpRequests(authorize -> authorize
				// Publicly accessible endpoints
				.requestMatchers("/users/register", "/users/login", "/users/logout", "/error").permitAll()

				.requestMatchers("/users/list", "/users/delete", "/admin/**").hasRole("ADMIN")

				.requestMatchers("/getLesson", "/addLesson", "/deleteLesson/**", "/editLesson/**", "/materials/add",
						"/questions/new/**", "/quizzes", ",/quizzes/delete/**", "/quizzes/new", "/questions/delete/**",
						"/certificates/generate", "/announcements/new", "/announcements/delete/**",
						"/feedback/delete/**")
				.hasAnyRole("INSTRUCTOR", "ADMIN")

				.requestMatchers("/enrollments/**", "/courses/**").hasAnyRole("STUDENT", "INSTRUCTOR", "ADMIN")

				// General authenticated access for all roles
				.requestMatchers("/users/profile", "/users/profile/update", "/user", "/discussion", "/questions",
						"/lesson")
				.authenticated().anyRequest().authenticated())
				.formLogin(form -> form.loginPage("/users/login").defaultSuccessUrl("/home", true).permitAll())
				.logout(logout -> logout.logoutUrl("/users/logout").logoutSuccessUrl("/users/login?logout")
						.invalidateHttpSession(true).deleteCookies("JSESSIONID").permitAll())
//				. ex.accessDeniedPage("/error?errorMessage=You do not have permission to access it."));
//				.exceptionHandling(ex -> ex.accessDeniedPage("/error/access-denied"));
				.exceptionHandling(ex -> ex.accessDeniedHandler((request, response, accessDeniedException) -> {
					response.sendRedirect("/error/access-denied");
				}).authenticationEntryPoint((request, response, authException) -> {
					response.sendRedirect("/users/login");
				}));
		return http.build();
	}
}
