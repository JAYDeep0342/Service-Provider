package ips.serviceprovider.repository;

import ips.serviceprovider.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}