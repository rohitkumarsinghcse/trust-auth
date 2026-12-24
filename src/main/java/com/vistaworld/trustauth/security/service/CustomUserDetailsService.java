
package com.vistaworld.trustauth.security.service;

import com.vistaworld.trustauth.entity.Account;
import com.vistaworld.trustauth.repository.AuthRepository;
import com.vistaworld.trustauth.security.model.UserPrincipal;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.vistaworld.trustauth.constant.Constants.ErrorResponseConstants.ACCOUNT_NOT_FOUND;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AuthRepository authRepository;

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Account account = authRepository
                .findByUsernameIgnoreCase(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException(ACCOUNT_NOT_FOUND)
                );

        String encodedCredential =
                account.getPasswordSalt() + ":" + account.getPasswordHash();

        String role = account.getType();

        List<SimpleGrantedAuthority> authorities =
                (role == null || role.isBlank())
                        ? List.of()
                        : List.of(new SimpleGrantedAuthority(
                        "ROLE_" + role.trim().toUpperCase()
                ));

        return new UserPrincipal(
                account.getId(),
                account.getUsername(),
                encodedCredential,
                account.getType(),
                Boolean.TRUE.equals(account.getIsActive()),
                authorities
        );
    }
}
