package Shop.Inventory.Store.Inventory.Repository;

import Shop.Inventory.Store.Inventory.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {

    // kupata users wote kwa role fulani
    List<Users> findByRole(String role);

    // kama unataka kupata kwa email pia

    Users findByEmail(String email);
}
