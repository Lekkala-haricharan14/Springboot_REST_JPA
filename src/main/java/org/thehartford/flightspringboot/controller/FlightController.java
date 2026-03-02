package org.thehartford.flightspringboot.controller;

import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.thehartford.flightspringboot.model.Flight;
import org.thehartford.flightspringboot.service.FlightService;

import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService service;

    FlightController(FlightService service)
    {
        this.service=service;
    }

    //ResponseEntity=ResponseBody(json)+StatusCode
    @PostMapping("/add")
    public ResponseEntity<Flight> addFlight(@RequestBody  Flight f)
    {
        return ResponseEntity.status(201).body(service.addFlight(f));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Long id)
    {
        if(service.deleteById(id))
        {
            return ResponseEntity.status(204).build();
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @GetMapping("/findAll")
    public ResponseEntity<List<Flight>> findAll()
    {
        return ResponseEntity.status(200).body(service.findAll());
    }
  @GetMapping("/{id}")
    public ResponseEntity<Flight> findById(@PathVariable Long id)
  {
      return ResponseEntity.status(HttpStatus.OK).body(service.findById(id));
  }

  @PutMapping("/{id}")
    public ResponseEntity<Flight> updateById(@RequestBody Flight f,@PathVariable Long id)
  {
      return ResponseEntity.status(HttpStatus.OK).body(service.updateById(id,f));
  }
}
