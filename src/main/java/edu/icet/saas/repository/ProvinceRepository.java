package edu.icet.saas.repository;

import edu.icet.saas.entity.ProvinceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProvinceRepository extends JpaRepository<ProvinceEntity, UUID> {
}
