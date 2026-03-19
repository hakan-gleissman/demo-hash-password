package se.sprinto.hakan.demohash.service;

import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private Map<String, String> users = new ConcurrentHashMap<>();
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @PostConstruct
    public void init() {
        String username = "hakan";
        String password = "password";

        String hash = passwordEncoder.encode(password);
        users.put(username, hash);
        System.out.println(hash);
    }

    public boolean loginUser(String username, String password) {
        String hashPassword = users.get(username);
        if (hashPassword == null) {
            return false;//inloggning misslyckats
        }
        return passwordEncoder.matches(password, hashPassword);

    }

    public Map<String, String> getUsers() {
        return users;
    }
}
