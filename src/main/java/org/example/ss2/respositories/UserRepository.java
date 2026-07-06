package org.example.ss2.respositories;

import org.example.ss2.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository(){
        users.add(new User(1L,"admin@gmail.com","admin","ADMIN"));
        users.add(new User(2L,"phuc@gmail.com","manh_Phuc","USER"));
        users.add(new User(3L,"vana@gmail.com","VanADev","USER"));
    }

    public List<User> findAll(){
        return users;
    }
    public User findById(Long id){
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}
