package univ.gov.campusfaso.accreditations_service.security;


import lombok.RequiredArgsConstructor;
import org.keycloak.TokenVerifier;
import org.keycloak.representations.AccessToken;
import org.slf4j.Logger;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import univ.gov.campusfaso.accreditations_service.config.EndpointConfig;
import univ.gov.campusfaso.accreditations_service.dao.repository.UserRepository;
import univ.gov.campusfaso.accreditations_service.security.services.AccreditationsUserDetailsService;
import univ.gov.campusfaso.accreditations_service.utils.LoggerUtil;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;


@Component
@RequiredArgsConstructor
public class AuthJwtFilter extends OncePerRequestFilter {

    private static Logger logger = LoggerUtil.getLogger(AuthJwtFilter.class);

    private final AccreditationsUserDetailsService userDetailsService;

    private final UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {


        String authorizationHeader = request.getHeader("Authorization");
        if (authorizationHeader == null) {
            filterChain.doFilter(request, response);
            return;
        }
        if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
            String token = authorizationHeader.substring(7); // Extract token after "Bearer "
            try {
                // Parse and verify the token
                AccessToken accessToken = TokenVerifier.create(token, AccessToken.class).getToken();

                if (accessToken.isExpired()) {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    response.getWriter().write("Token expired");
                    return;
                }

                // Extract user info from token
                String username = accessToken.getPreferredUsername();
                String email = accessToken.getEmail();
                String nomComplet = accessToken.getName();
                String nom = accessToken.getFamilyName();
                String prenom = accessToken.getGivenName();

                // Vérification de l'existence de l'utilisateur
                boolean userExists = userRepository.existsByUsername(username);

                if (userExists) {
                    UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                    SecurityContextHolder.getContext().setAuthentication(
                            new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities()));
                } else if (isCreatingDemande(request)) {
                    if (username == null || email == null) {
                        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                        response.getWriter().write("User not found");
                        return;
                    } else {
                        // set user info into request
                        // Log or use the extracted information
                        logger.info("Username: {}", username);
                        logger.info("email: {}", email);
                        setUserInfoIntoRequest(request, username, email, nom, prenom, nomComplet);
                    }

                } else {
                    response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                    response.getWriter().write("User not found");
                    return;
                }


            } catch (Exception e) {
                // Handle token verification errors
                logger.error("Token verification error: {}", e.getMessage());
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.getWriter().write("Invalid token");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

    private boolean isCreatingDemande(HttpServletRequest request) {
        return "POST".equalsIgnoreCase(request.getMethod()) && request.getRequestURI().contains(EndpointConfig.DEMANDE_ACCREDITATION + "/depot");
    }

    private void setUserInfoIntoRequest(HttpServletRequest request, String username, String email, String nom, String prenom, String nomComplet) {
        request.setAttribute("username", username);
        request.setAttribute("email", email);
        request.setAttribute("nom", nom);
        request.setAttribute("nom complet", nomComplet);
        request.setAttribute("prenom", prenom);
    }
}
