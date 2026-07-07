package com.udacity.jdnd.course3.critter.user;
import com.udacity.jdnd.course3.critter.schedule.Schedule;
import jakarta.persistence.*;

import java.time.DayOfWeek;
import java.util.List;
import java.util.Set;

@Entity
public class Employee extends Users{
    @ElementCollection(targetClass = EmployeeSkill.class)
    private Set<EmployeeSkill> skills;

    @ElementCollection(targetClass = DayOfWeek.class)
    private Set<DayOfWeek> workDays;

    @ManyToMany(mappedBy = "employees")
    private List<Schedule> schedule;

    public Set<EmployeeSkill> getSkills() {
        return skills;
    }

    public void setSkills(Set<EmployeeSkill> skills) {
        this.skills = skills;
    }

    public Set<DayOfWeek> getWorkDays() {
        return workDays;
    }

    public void setWorkDays(Set<DayOfWeek> workDays) {
        this.workDays = workDays;
    }

    public List<Schedule> getSchedule() {
        return schedule;
    }

    public void setSchedule(List<Schedule> schedule) {
        this.schedule = schedule;
    }
}
