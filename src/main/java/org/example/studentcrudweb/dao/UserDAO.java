package org.example.studentcrudweb.dao;

import org.example.studentcrudweb.dto.UserDTO;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class UserDAO {
    private static final Map<String, UserDTO> users = new HashMap<>();

    static {
        users.put("admin", new UserDTO("admin", "1234"));
        users.put("user", new UserDTO("user", "pass"));
    }

    public UserDTO findByUsername(String username) {
        return users.get(username);
    }

    public boolean existsByUsername(String username) {
        return users.containsKey(username);
    }

    public void save(UserDTO user) {
        users.put(user.getUsername(), user);
    }
}
