package org.thehartford.flightspringboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.thehartford.flightspringboot.model.Flight;

@Repository
public interface FlightRepository extends JpaRepository<Flight,Long> {

}
