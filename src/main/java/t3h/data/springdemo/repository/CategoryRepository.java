package t3h.data.springdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import t3h.data.springdemo.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
