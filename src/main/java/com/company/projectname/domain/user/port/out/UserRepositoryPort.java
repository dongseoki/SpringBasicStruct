package com.company.projectname.domain.user.port.out;

import com.company.projectname.domain.user.domain.User;
import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    
    User save(User user);
    
    Optional<User> findById(Long id);
    
    Optional<User> findByEmail(String email);
    
    List<User> findAll();
    
    void deleteById(Long id);
    
    boolean existsByEmail(String email);
}
