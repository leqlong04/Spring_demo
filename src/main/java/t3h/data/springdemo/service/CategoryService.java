package t3h.data.springdemo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import t3h.data.springdemo.entity.Category;
import t3h.data.springdemo.repository.CategoryRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository cateRepo;

    public List<Category> findAll() {
        List<Category> cates = cateRepo.findAll();
        return cates;
    }
    public Optional<Category> findById(Long id) {
        Optional<Category> opCate = cateRepo.findById(id);
        return opCate;
    }
}
