package t3h.data.springdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import t3h.data.springdemo.entity.Account;
import t3h.data.springdemo.service.AccountService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("account")
public class AccountController {
    @Autowired
    private AccountService accService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        List<Account> accounts = accService.findAll();
        return new ResponseEntity<>(accounts, HttpStatus.OK);
    }

    @GetMapping("{id}")
        public ResponseEntity<?> findById(@PathVariable Long id) {
        System.out.println("ID" + id);
        Optional<Account> opAcc = accService.findById(id);
        if(opAcc.isEmpty()){
            return new ResponseEntity<>("Not found id = " +id,HttpStatus.BAD_REQUEST);
        }
        Account acc = opAcc.get();
            return new ResponseEntity<>(acc,HttpStatus.OK);
        }

}
