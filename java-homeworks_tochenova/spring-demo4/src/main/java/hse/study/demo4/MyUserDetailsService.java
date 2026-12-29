package hse.study.demo4;

import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Service
public class MyUserDetailsService implements UserDetailsService {
    private final Map<String, UserDetails> users = new ConcurrentHashMap<>();
    private final PasswordEncoder encoder;

    public MyUserDetailsService(PasswordEncoder encoder) {
        this.encoder = encoder;
        register("anna", "anna123");
        register("bob", "bob123");
        register("kate", "kate123");
    }

    public void register(String login, String password) {
        UserDetails user = User.withUsername(login)
                .password(encoder.encode(password))
                .roles("USER").build();
        if (users.putIfAbsent(login, user) != null)
            throw new IllegalArgumentException("User already exists: " + login);
    }

    @Override public UserDetails loadUserByUsername(String username) {
        UserDetails user = users.get(username);
        if (user == null) throw new UsernameNotFoundException(username);
        return user;
    }
}
