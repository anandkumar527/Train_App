package com.Anand.Train.repository;
import com.Anand.Train.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StationRepo extends JpaRepository <Station,Long> {
}
