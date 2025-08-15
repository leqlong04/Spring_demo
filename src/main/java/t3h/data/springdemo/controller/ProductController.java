package t3h.data.springdemo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("product")
public class ProductController {

    @GetMapping("getData")
    public String getData() {
        return "Phone";
    }

    @GetMapping("price")
    public int getData2() {
        return 15000000;
    }

    @GetMapping("richBoy")
    public boolean getData3() {
        boolean isRichBoy = false;
        return isRichBoy;
    }

    // ResponseEntity: tất cả kiểu dữ liệu
    @GetMapping("quantity")
    public ResponseEntity<?> getData4() {
        int quantity = 55;

        return new ResponseEntity<>(quantity, HttpStatus.OK);
    }
    @GetMapping("description")
    public ResponseEntity<?> getData5() {
        String color = "red";

        return new ResponseEntity<>(color, HttpStatus.OK);
    }
}
