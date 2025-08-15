package t3h.data.springdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import t3h.data.springdemo.entity.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

}
