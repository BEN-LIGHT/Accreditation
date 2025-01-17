package univ.gov.campusfaso.accreditations_service.security;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.config.PasswordBeanConfig;
import univ.gov.campusfaso.accreditations_service.security.services.AccreditationsUserDetailsService;

@Configuration
@EnableWebSecurity

/*@ComponentScan(basePackageClasses = KeycloakSecurityComponents.class)
@Profile("prod")*/
@RequiredArgsConstructor
public class SecurityConfig
        extends WebSecurityConfigurerAdapter {

    private final AccreditationsUserDetailsService userDetailsService;

    private final PasswordBeanConfig passwordBeanConfig;


    private final AuthJwtFilter jwtTokenFilter;


    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http.cors().and().csrf().disable()
                .authorizeRequests()
                .antMatchers("/test/**", "/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                .antMatchers(EndpointConfig.DEMANDE_ACCREDITATION + "/depot").permitAll()
                //.anyRequest().authenticated()
                .and()
                .addFilterBefore(jwtTokenFilter, UsernamePasswordAuthenticationFilter.class);
    }

    @Override
    protected void configure(AuthenticationManagerBuilder auth) throws Exception {
        auth.userDetailsService(userDetailsService).passwordEncoder(passwordBeanConfig.passwordEncoder());
    }

}
