package Shop.Inventory.Store.Inventory.Services;

import Shop.Inventory.Store.Inventory.Model.Users;
import Shop.Inventory.Store.Inventory.Repository.UsersRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsersServices {

    private final UsersRepository usersRepository;

    public UsersServices(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    public Users getUserById(Long id) {
        return usersRepository.findById(id).orElse(null);
    }

    public Users createUser(Users user) {
        return usersRepository.save(user);
    }

    public Users updateUser(Long id, Users userDetails) {
        Optional<Users> optionalUser = usersRepository.findById(id);
        if (optionalUser.isPresent()) {
            Users user = optionalUser.get();
            user.setName(userDetails.getName());
            user.setAddress(userDetails.getAddress());
            user.setPhoneNumber(userDetails.getPhoneNumber());
            user.setEmail(userDetails.getEmail());
            user.setPassword(userDetails.getPassword());
            user.setRole(userDetails.getRole());
            return usersRepository.save(user);
        } else {
            return null;
        }
    }

    public Users findByEmail(String email) {
        return usersRepository.findByEmail(email);
    }


    public void deleteUser(Long id) {
        usersRepository.deleteById(id);
    }

    public List<Users> getUsersByRole(String role) {
        return usersRepository.findByRole(role);
    }
}
