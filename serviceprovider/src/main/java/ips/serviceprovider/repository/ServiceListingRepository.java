package ips.serviceprovider.repository;

import ips.serviceprovider.entity.ServiceListing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServiceListingRepository extends JpaRepository<ServiceListing, Long> {
}