package br.com.taskflow.service;

import br.com.taskflow.entity.Usuario.User;
import br.com.taskflow.entity.Usuario.UserRegisterDTO;
import br.com.taskflow.entity.Usuario.UserViewDTO;
import br.com.taskflow.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService{

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {
        return this.repository.findByEmailIgnoreCase(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found."));
    }

    @Transactional
    public UserViewDTO register(UserRegisterDTO data){
        var password = this.passwordEncoder.encode(data.password());
        var user = new User(data, password);
        var userRegister = this.repository.save(user);

        return new UserViewDTO(userRegister);
    }
}
