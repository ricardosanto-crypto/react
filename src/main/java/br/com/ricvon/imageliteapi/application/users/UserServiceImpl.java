package br.com.ricvon.imageliteapi.application.users;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.ricvon.imageliteapi.application.jwt.JwtService;
import br.com.ricvon.imageliteapi.domain.AccessToken;
import br.com.ricvon.imageliteapi.domain.entity.User;
import br.com.ricvon.imageliteapi.domain.exception.DuplicatedTupleException;
import br.com.ricvon.imageliteapi.domain.service.UserService;
import br.com.ricvon.imageliteapi.infra.repository.UserRepository;
import lombok.RequiredArgsConstructor;

@Service 
@RequiredArgsConstructor 
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    
    @Override
    public User getByEmail(String email) {       
        return userRepository.findByEmail(email);
    }

    @Override
    @Transactional
    public User save(User user) {
        var possibleUser = userRepository.findByEmail(user.getEmail());
        if (possibleUser != null) {
            throw new DuplicatedTupleException("User already exists!");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    @Override
    public AccessToken authenticate(String email, String password) {
        User user = getByEmail(email);
        if (user == null) {
            throw new RuntimeException("Invalid email or password");
        }
        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }
        // Generate access token (for simplicity, using a random UUID here)
        // String token = java.util.UUID.randomUUID().toString();
        // return new AccessToken(token);
        return jwtService.generateToken(user);
    }
    
}
