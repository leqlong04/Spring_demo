package t3h.data.springdemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import t3h.data.springdemo.entity.Category;
import t3h.data.springdemo.service.CategoryService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("category")
public class CategoryController {
    @Autowired
    private CategoryService cateService;

    @GetMapping
    public ResponseEntity<?> findAll() {
        List<Category> cateList = cateService.findAll();
        return new ResponseEntity<>(cateList, HttpStatus.OK);
    }
    @GetMapping("{id}")
    public ResponseEntity<?> findById(@PathVariable Long id) {

        Optional<Category> opCate = cateService.findById(id);
        if(opCate.isEmpty()){
            return new ResponseEntity<>("Not found id = " +id,HttpStatus.BAD_REQUEST);
        }
        Category cate = opCate.get();
        return new ResponseEntity<>(cate,HttpStatus.OK);
    }

}
