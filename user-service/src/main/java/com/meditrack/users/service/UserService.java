package com.meditrack.users.service;
import com.meditrack.users.model.User;
import com.meditrack.users.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo){this.repo=repo;}
    public List<User> findAll(){return repo.findAll();}
    public User findById(Long id){return repo.findById(id).orElseThrow(() -> new RuntimeException("User not found"));}
    public User create(User user){return repo.save(user);}
    public User update(Long id, User data){User u=findById(id); u.setFullName(data.getFullName()); u.setEmail(data.getEmail()); u.setPhone(data.getPhone()); u.setRole(data.getRole()); return repo.save(u);}
    public void delete(Long id){repo.deleteById(id);}
}
