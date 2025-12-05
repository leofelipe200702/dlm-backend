package com.dlm.digitallibrarymanagerapi.security.services;

import com.dlm.digitallibrarymanagerapi.model.User;
import com.dlm.digitallibrarymanagerapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    
    @Autowired
    UserRepository userRepository;

    @Override
    @Transactional
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca o usuário no banco de dados
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário Não Encontrado com username: " + username));

        // Converte a entidade User para o formato UserDetailsImpl que o Spring Security usa
        return UserDetailsImpl.build(user);
    }
}