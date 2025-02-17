package ro.tuc.ds2020.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import ro.tuc.ds2020.entities.DeviceInfo;


public interface DeviceInfoRepository extends JpaRepository<DeviceInfo, Integer> {

}