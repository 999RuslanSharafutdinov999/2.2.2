package web.DAO;

import web.model.User;

import java.util.List;

public interface UserDAO {
    List<User> getUsers();

    User getUserById(Long id);

    void addUser(User user);

    void updateUser(User user);

    void deleteUser(Long id);

}
