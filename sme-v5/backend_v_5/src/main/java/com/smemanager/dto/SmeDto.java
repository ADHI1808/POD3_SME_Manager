package com.smemanager.dto;

import com.smemanager.enums.AvailabilityStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SmeDto {

    public static class Request {
        private String fullName, email, department, designation, phone, teamsId, bio;
        private List<String> specialties;
        private Integer yearsOfExperience;
        private AvailabilityStatus availabilityStatus;
        public Request() {}
        public String             getFullName()           { return fullName; }
        public String             getEmail()              { return email; }
        public String             getDepartment()         { return department; }
        public String             getDesignation()        { return designation; }
        public List<String>       getSpecialties()        { return specialties; }
        public Integer            getYearsOfExperience()  { return yearsOfExperience; }
        public String             getPhone()              { return phone; }
        public String             getTeamsId()            { return teamsId; }
        public AvailabilityStatus getAvailabilityStatus() { return availabilityStatus; }
        public String             getBio()                { return bio; }
        public void setFullName(String v)                       { fullName          = v; }
        public void setEmail(String v)                          { email             = v; }
        public void setDepartment(String v)                     { department        = v; }
        public void setDesignation(String v)                    { designation       = v; }
        public void setSpecialties(List<String> v)              { specialties       = v; }
        public void setYearsOfExperience(Integer v)             { yearsOfExperience = v; }
        public void setPhone(String v)                          { phone             = v; }
        public void setTeamsId(String v)                        { teamsId           = v; }
        public void setAvailabilityStatus(AvailabilityStatus v) { availabilityStatus= v; }
        public void setBio(String v)                            { bio               = v; }
    }

    public static class Response {
        private Long id; private String fullName, email, department, designation, phone, teamsId, bio;
        private List<String> specialties;
        private Integer yearsOfExperience;
        private AvailabilityStatus availabilityStatus;
        private LocalDate lastBooked;
        private LocalDateTime createdAt;
        public Response() {}
        public Long               getId()                 { return id; }
        public String             getFullName()           { return fullName; }
        public String             getEmail()              { return email; }
        public String             getDepartment()         { return department; }
        public String             getDesignation()        { return designation; }
        public List<String>       getSpecialties()        { return specialties; }
        public Integer            getYearsOfExperience()  { return yearsOfExperience; }
        public String             getPhone()              { return phone; }
        public String             getTeamsId()            { return teamsId; }
        public AvailabilityStatus getAvailabilityStatus() { return availabilityStatus; }
        public String             getBio()                { return bio; }
        public LocalDate          getLastBooked()         { return lastBooked; }
        public LocalDateTime      getCreatedAt()          { return createdAt; }
        public void setId(Long v)                               { id                = v; }
        public void setFullName(String v)                       { fullName          = v; }
        public void setEmail(String v)                          { email             = v; }
        public void setDepartment(String v)                     { department        = v; }
        public void setDesignation(String v)                    { designation       = v; }
        public void setSpecialties(List<String> v)              { specialties       = v; }
        public void setYearsOfExperience(Integer v)             { yearsOfExperience = v; }
        public void setPhone(String v)                          { phone             = v; }
        public void setTeamsId(String v)                        { teamsId           = v; }
        public void setAvailabilityStatus(AvailabilityStatus v) { availabilityStatus= v; }
        public void setBio(String v)                            { bio               = v; }
        public void setLastBooked(LocalDate v)                  { lastBooked        = v; }
        public void setCreatedAt(LocalDateTime v)               { createdAt         = v; }
    }

    public static class Summary {
        private Long id; private String fullName, email, department;
        private List<String> specialties;
        private Integer yearsOfExperience;
        private AvailabilityStatus availabilityStatus;
        public Summary() {}
        public Long               getId()                 { return id; }
        public String             getFullName()           { return fullName; }
        public String             getEmail()              { return email; }
        public String             getDepartment()         { return department; }
        public List<String>       getSpecialties()        { return specialties; }
        public Integer            getYearsOfExperience()  { return yearsOfExperience; }
        public AvailabilityStatus getAvailabilityStatus() { return availabilityStatus; }
        public void setId(Long v)                               { id                = v; }
        public void setFullName(String v)                       { fullName          = v; }
        public void setEmail(String v)                          { email             = v; }
        public void setDepartment(String v)                     { department        = v; }
        public void setSpecialties(List<String> v)              { specialties       = v; }
        public void setYearsOfExperience(Integer v)             { yearsOfExperience = v; }
        public void setAvailabilityStatus(AvailabilityStatus v) { availabilityStatus= v; }
    }
}
