package carrentalpackage.Carrental.Respository;

import carrentalpackage.Carrental.Entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
// query method
public interface AdminRepository extends JpaRepository<AdminEntity,Integer> {
    Optional<AdminEntity> findByAdminid(String adminid);

    Optional<AdminEntity> findByAdminidAndPassword(String adminid,String password);
}