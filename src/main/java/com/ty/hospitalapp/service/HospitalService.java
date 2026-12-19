package com.ty.hospitalapp.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ty.hospitalapp.dao.*;
import com.ty.hospitalapp.dto.*;
import java.util.List;
import java.util.Optional;

@Service
public class HospitalService {
    @Autowired
    private HospitalDao hospitalDao;
    public Hospital saveHospital(Hospital hospital) {
        return hospitalDao.save(hospital);
    }
    public List<Hospital> getAllHospitals() {
        return hospitalDao.findAll();
    }
    public Optional<Hospital> getHospitalById(int id) {
        return hospitalDao.findById(id);
    }
    public void deleteHospital(int id) {
        hospitalDao.deleteById(id);
    }



    @Autowired
    private BranchDao branchDao;
    public Branch saveBranch(Branch branch) {
        return branchDao.save(branch);
    }
    public List<Branch> getAllBranches() {
        return branchDao.findAll();
    }
    public Optional<Branch> getBranchById(int id) {
        return branchDao.findById(id);
    }
    public void deleteBranch(int id) {
        branchDao.deleteById(id);
    }



    @Autowired
    private AddressDao addressDao;
    public Address saveAddress(Address address) {
        return addressDao.save(address);
    }
    public List<Address> getAllAddresses() {
        return addressDao.findAll();
    }
    public Optional<Address> getAddressById(int id) {
        return addressDao.findById(id);
    }
    public void deleteAddress(int id) {
        addressDao.deleteById(id);
    }



    @Autowired
    private ItemsDao itemsDao;
    public Items saveItem(Items item) {
        return itemsDao.save(item);
    }
    public List<Items> getAllItems() {
        return itemsDao.findAll();
    }
    public Optional<Items> getItemById(int id) {
        return itemsDao.findById(id);
    }
    public void deleteItem(int id) {
        itemsDao.deleteById(id);
    }



    @Autowired
    private MedOrderDao medOrderDao;
    public MedOrder saveMedOrder(MedOrder medOrder) {
        return medOrderDao.save(medOrder);
    }
    public List<MedOrder> getAllMedOrders() {
        return medOrderDao.findAll();
    }
    public Optional<MedOrder> getMedOrderById(int id) {
        return medOrderDao.findById(id);
    }
    public void deleteMedOrder(int id) {
        medOrderDao.deleteById(id);
    }


    @Autowired
    private EncounterDao encounterDao;
    public Encounter saveEncounter(Encounter encounter) {
        return encounterDao.save(encounter);
    }
    public List<Encounter> getAllEncounters() {
        return encounterDao.findAll();
    }
    public Optional<Encounter> getEncounterById(int id) {
        return encounterDao.findById(id);
    }
    public void deleteEncounter(int id) {
        encounterDao.deleteById(id);
    }


    @Autowired
    private ObservationDao observationDao;
    public Observation saveObservation(Observation observation) {
        return observationDao.save(observation);
    }
    public List<Observation> getAllObservations() {
        return observationDao.findAll();
    }
    public Optional<Observation> getObservationById(int id) {
        return observationDao.findById(id);
    }
    public void deleteObservation(int id) {
        observationDao.deleteById(id);
    }


    @Autowired
    private PersonDao personDao;
    public Person savePerson(Person person) {
        return personDao.save(person);
    }
    public List<Person> getAllPersons() {
        return personDao.findAll();
    }
    public Optional<Person> getPersonById(int id) {
        return personDao.findById(id);
    }
    public void deletePerson(int id) {
        personDao.deleteById(id);
    }


    @Autowired
    private UserDao userDao;
    public User saveUser(User user) {
        return userDao.save(user);
    }
    public List<User> getAllUsers() {
        return userDao.findAll();
    }
    public Optional<User> getUserById(int id) {
        return userDao.findById(id);
    }
    public void deleteUser(int id) {
        userDao.deleteById(id);
    }
}
