package com.ty.hospitalapp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.ty.hospitalapp.dto.*;
import com.ty.hospitalapp.service.*;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/hospitals")
public class HospitalController {
    @Autowired
    private HospitalService service;
    @GetMapping("/home")
    public String home() {
    	return "index";
    }
//    @PostMapping("/addhospital")
//    public Hospital addHospital(@RequestBody Hospital hospital) {
//        return service.saveHospital(hospital);
//    }
//    @GetMapping
//    public List<Hospital> getHospitals() {
//        return service.getAllHospitals();
//    }
//    @GetMapping("/{id}")
//    public ResponseEntity<Hospital> getHospital(@PathVariable int id) {
//        Optional<Hospital> hospital = service.getHospitalById(id);
//        return hospital.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteHospital(@PathVariable int id) {
//        service.deleteHospital(id);
//        return ResponseEntity.noContent().build();
//    }
//
//
//
//    @PostMapping
//    public Address addAddress(@RequestBody Address address) {
//        return service.saveAddress(address);
//    }
//    @GetMapping
//    public List<Address> getAddresses() {
//        return service.getAllAddresses();
//    }
//    @GetMapping("/{id}/address")
//    public ResponseEntity<Address> getAddress(@PathVariable int id) {
//        Optional<Address> address = service.getAddressById(id);
//        return address.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/address")
//    public ResponseEntity<Void> deleteAddress(@PathVariable int id) {
//        service.deleteAddress(id);
//        return ResponseEntity.noContent().build();
//    }
//
//
//
//    @PostMapping
//    public Items addItem(@RequestBody Items item) {
//        return service.saveItem(item);
//    }
//    @GetMapping
//    public List<Items> getItems() {
//        return service.getAllItems();
//    }
//    @GetMapping("/{id}/items")
//    public ResponseEntity<Items> getItem(@PathVariable int id) {
//        Optional<Items> item = service.getItemById(id);
//        return item.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/items")
//    public ResponseEntity<Void> deleteItem(@PathVariable int id) {
//        service.deleteItem(id);
//        return ResponseEntity.noContent().build();
//    }
//
//
//    @PostMapping
//    public MedOrder addMedOrder(@RequestBody MedOrder medOrder) {
//        return service.saveMedOrder(medOrder);
//    }
//    @GetMapping
//    public List<MedOrder> getMedOrders() {
//        return service.getAllMedOrders();
//    }
//    @GetMapping("/{id}/medorder")
//    public ResponseEntity<MedOrder> getMedOrder(@PathVariable int id) {
//        Optional<MedOrder> medOrder = service.getMedOrderById(id);
//        return medOrder.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/medorder")
//    public ResponseEntity<Void> deleteMedOrder(@PathVariable int id) {
//        service.deleteMedOrder(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    
//    @PostMapping
//    public Encounter addEncounter(@RequestBody Encounter encounter) {
//        return service.saveEncounter(encounter);
//    }
//    @GetMapping
//    public List<Encounter> getEncounters() {
//        return service.getAllEncounters();
//    }
//    @GetMapping("/{id}/encounter")
//    public ResponseEntity<Encounter> getEncounter(@PathVariable int id) {
//        Optional<Encounter> encounter = service.getEncounterById(id);
//        return encounter.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/encounter")
//    public ResponseEntity<Void> deleteEncounter(@PathVariable int id) {
//        service.deleteEncounter(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    
//    @PostMapping
//    public Observation addObservation(@RequestBody Observation observation) {
//        return service.saveObservation(observation);
//    }
//    @GetMapping
//    public List<Observation> getObservations() {
//        return service.getAllObservations();
//    }
//    @GetMapping("/{id}/observation")
//    public ResponseEntity<Observation> getObservation(@PathVariable int id) {
//        Optional<Observation> observation = service.getObservationById(id);
//        return observation.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/observation")
//    public ResponseEntity<Void> deleteObservation(@PathVariable int id) {
//        service.deleteObservation(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    
//    @PostMapping
//    public Person addPerson(@RequestBody Person person) {
//        return service.savePerson(person);
//    }
//    @GetMapping
//    public List<Person> getPersons() {
//        return service.getAllPersons();
//    }
//    @GetMapping("/{id}/person")
//    public ResponseEntity<Person> getPerson(@PathVariable int id) {
//        Optional<Person> person = service.getPersonById(id);
//        return person.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/person")
//    public ResponseEntity<Void> deletePerson(@PathVariable int id) {
//        service.deletePerson(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    
//    @PostMapping
//    public User addUser(@RequestBody User user) {
//        return service.saveUser(user);
//    }
//    @GetMapping
//    public List<User> getUsers() {
//        return service.getAllUsers();
//    }
//    @GetMapping("/{id}/user")
//    public ResponseEntity<User> getUser(@PathVariable int id) {
//        Optional<User> user = service.getUserById(id);
//        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
//    }
//    @DeleteMapping("/{id}/user")
//    public ResponseEntity<Void> deleteUser(@PathVariable int id) {
//        service.deleteUser(id);
//        return ResponseEntity.noContent().build();
//    }
}