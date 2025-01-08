package univ.gov.campusfaso.accreditations_service.security.services;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import univ.gov.campusfaso.accreditations_service.dao.entity.User;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Elle représente la l'implementation de UserDetails.
 *
 * @author yigalpen
 */
public class MyUserDetailsImpl implements UserDetails {

    private Long id;
    private String nom;
    private String prenom;
    private String userName;
    private String password;
    private boolean active;
    private Integer idCandidat;
    private List<GrantedAuthority> authorities;

    //Constructeur par User
    public MyUserDetailsImpl(User user) {
        this.id = user.getId();
        this.nom = user.getNom();
        this.prenom = user.getPrenom();
        this.userName = user.getUsername();
        this.password = user.getPassword();
        this.active = user.isActive();
        //this.idCandidat = user.getCandidat() == null ? 0 : user.getCandidat().getIdCandidat();
        this.authorities = Arrays.asList(user.getRole().toString()).stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return active;
    }

    public Integer getIdCandidat() {
        return idCandidat;
    }
}
