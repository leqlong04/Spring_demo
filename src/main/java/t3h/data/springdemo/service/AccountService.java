package t3h.data.springdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import t3h.data.springdemo.entity.Account;
import t3h.data.springdemo.repository.AccountRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    @Autowired
    private AccountRepository accountRepo;

    public List<Account> findAll() {
        List<Account> accounts = accountRepo.findAll();
        return accounts;
    }
    public Optional<Account> findById(Long id) {
        Optional<Account> opAccount = accountRepo.findById(id);
        return opAccount;
    }

}
