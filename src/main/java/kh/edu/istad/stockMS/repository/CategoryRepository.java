package kh.edu.istad.stockMS.repository;

import jakarta.transaction.Transactional;
import kh.edu.istad.stockMS.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = :icon WHERE c.id = :id")
    int updateCategoryIcon(Integer id, String icon);

    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE %?#{[0].toLowerCase()}%")
    List<Category> filterCategoriesByName(String name, Sort sort);

}
