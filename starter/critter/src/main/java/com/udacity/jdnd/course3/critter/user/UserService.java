package com.udacity.jdnd.course3.critter.user;
import com.udacity.jdnd.course3.critter.pet.PetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.h2.util.DateTimeUtils.getDayOfWeek;

@Service
@Transactional
public class UserService {
    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    EmployeeRepository employeeRepository;

    @Autowired
    PetRepository petRepository;

    public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }
    public Customer getCustomerByPet(long id){
        return customerRepository.findByPets(petRepository.getReferenceById(id));
    }
    public Customer getCustomer(long ownerId){
        return customerRepository.getReferenceById(ownerId);
    }
    public List<Customer> getCustomer(){
        return customerRepository.findAll();
    }
    public  Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }
    public Employee getEmployee(long id){
        return employeeRepository.getReferenceById(id);
    }
    public Employee setEmployeeAvailability(Set<DayOfWeek> days, long id){
        Employee employeeToUpdate = employeeRepository.getReferenceById(id);
        employeeToUpdate.setWorkDays(days);
        return employeeRepository.save(employeeToUpdate);
    }
    public List<Employee> findEmployeesForService(LocalDate date, Set<EmployeeSkill> skills){
        return employeeRepository.findAllByWorkDaysAndSkillsIn(date.getDayOfWeek(), skills)
                .stream()
                .filter(employee -> employee.getSkills().containsAll(skills))
                .collect(Collectors.toList());
    }
    public List<Employee> getEmployeesByIds(List<Long> employeeIds){
        return employeeRepository.findAllById(employeeIds);
    }
}
