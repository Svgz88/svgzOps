package com.example.demo.user.infrastructure.in.security; // Tips: Rätta stavningen till .security

import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class CustomUserDetails implements UserDetails {
    private Long id;
    private String username;
    private String encryptedPassword;
    private String email;
    private Set<String> roles;

    public Long getId() { return id; }
    public String getEmail() { return email; }
    public Set<String> getRoles() { return roles; }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Omvandlar dina roll-strängar (t.ex. "ROLE_USER") till objekt som Spring Security förstår
        return roles.stream()
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
    }

    @Override
    public String getPassword() {
        return this.encryptedPassword; // Måste returnera det krypterade lösenordet
    }

    @Override
    public String getUsername() {
        return this.username; // Måste returnera användarnamnet
    }
}
