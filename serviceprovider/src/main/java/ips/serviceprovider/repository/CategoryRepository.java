package ips.serviceprovider.repository;

import ips.serviceprovider.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}