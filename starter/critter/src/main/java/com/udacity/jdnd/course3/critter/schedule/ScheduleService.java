package com.udacity.jdnd.course3.critter.schedule;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.udacity.jdnd.course3.critter.pet.Pet;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import com.udacity.jdnd.course3.critter.user.CustomerRepository;
import com.udacity.jdnd.course3.critter.user.EmployeeRepository;

@Service
@Transactional
public class ScheduleService {

    @Autowired
    ScheduleRepository scheduleRepository;

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    PetRepository petRepository;

    public Schedule saveSchedule(Schedule schedule) {
        return scheduleRepository.save(schedule);
    }

    public List<Schedule> getSchedules() {
        return scheduleRepository.findAll();
    }

    public List<Schedule> getSchedulesForCustomer(long id) {
        List<Schedule> schedulesCustomer = new ArrayList<>();
        List<Pet> customerPets = customerRepository.getReferenceById(id).getPets();
        for (Pet pet : customerPets) {
            schedulesCustomer.addAll(scheduleRepository.findByPets(pet));
        }
        return schedulesCustomer;
    }

    public List<Schedule> getSchedulesForEmployee(long id) {
        return scheduleRepository.findByEmployees(employeeRepository.getReferenceById(id));
    }

    public List<Schedule> getSchedulesForPet(long id) {
        return scheduleRepository.findByPets(petRepository.getReferenceById(id));
    }
}