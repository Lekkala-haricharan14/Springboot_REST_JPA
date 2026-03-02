package org.thehartford.flightspringboot.service;

import org.springframework.stereotype.Service;
import org.thehartford.flightspringboot.model.Flight;
import org.thehartford.flightspringboot.repository.FlightRepository;

import java.util.List;

@Service
public class FlightService {
    private final FlightRepository repo;

    FlightService(FlightRepository repo) {
        this.repo = repo;
    }

    public Flight addFlight(Flight flight) {
        return repo.save(flight);
    }

    public boolean deleteById(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public Flight findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<Flight> findAll() {
        return repo.findAll();
    }

    public Flight updateById(Long id, Flight f) {


        if(repo.existsById(id))
        {
            Flight fli=repo.findById(id).orElse(null);
            fli.setDepartureDate(f.getDepartureDate());
            fli.setDepartureTime(f.getDepartureTime());
            fli.setDestination(f.getDestination());
            fli.setSource(f.getSource());
        return repo.save(fli);
        }
        return null;
        //        f.setId(id);
//        return repo.save(f);
    }


    }
