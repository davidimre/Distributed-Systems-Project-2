package ro.tuc.ds2020.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ro.tuc.ds2020.entities.UserIDMap;

@Repository
public interface UserIDMapRepository extends JpaRepository<UserIDMap, Integer> {
    // You can add custom queries here if needed, for now, JpaRepository provides basic CRUD operations
}
