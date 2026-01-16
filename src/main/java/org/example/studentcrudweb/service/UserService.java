package org.example.studentcrudweb.service;

import org.example.studentcrudweb.dao.UserDAO;
import org.example.studentcrudweb.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserDAO userDAO;

    public UserDTO login(String username, String password) {
        UserDTO user = userDAO.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public boolean existsByUsername(String username) {
        return userDAO.existsByUsername(username);
    }

    public void register(UserDTO userDTO) {
        userDAO.save(userDTO);
    }
}
