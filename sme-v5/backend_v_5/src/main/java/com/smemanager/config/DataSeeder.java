package com.smemanager.config;

import com.smemanager.entity.CohortRequest;
import com.smemanager.entity.Sme;
import com.smemanager.entity.User;
import com.smemanager.enums.AvailabilityStatus;
import com.smemanager.enums.RequestStatus;
import com.smemanager.enums.UserRole;
import com.smemanager.repository.CohortRequestRepository;
import com.smemanager.repository.SmeRepository;
import com.smemanager.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    @Autowired private UserRepository          userRepo;
    @Autowired private SmeRepository           smeRepo;
    @Autowired private CohortRequestRepository cohortRepo;
    @Autowired private PasswordEncoder         encoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) {
            log.info("Data already seeded — skipping.");
            return;
        }
        log.info("Seeding demo data...");

        User admin = new User();
        admin.setFullName("Admin User"); admin.setEmail("admin@sme.com");
        admin.setPassword(encoder.encode("password"));
        admin.setRole(UserRole.ADMIN); admin.setDepartment("Operations"); admin.setActive(true);
        admin = userRepo.save(admin);

        User poc1 = new User();
        poc1.setFullName("Priya POC"); poc1.setEmail("priya@sme.com");
        poc1.setPassword(encoder.encode("password"));
        poc1.setRole(UserRole.POC); poc1.setDepartment("Technology"); poc1.setActive(true);
        poc1 = userRepo.save(poc1);

        User poc2 = new User();
        poc2.setFullName("Ravi POC"); poc2.setEmail("ravi@sme.com");
        poc2.setPassword(encoder.encode("password"));
        poc2.setRole(UserRole.POC); poc2.setDepartment("Engineering"); poc2.setActive(true);
        poc2 = userRepo.save(poc2);

        Sme sme1 = new Sme();
        sme1.setFullName("Arun Kumar"); sme1.setEmail("arun@expert.com");
        sme1.setDepartment("Engineering"); sme1.setDesignation("Senior Java Architect");
        sme1.setSpecialties(Arrays.asList("Java", "Python", "Spring Boot"));
        sme1.setYearsOfExperience(8); sme1.setTeamsId("arun@teams.com");
        sme1.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme1 = smeRepo.save(sme1);

        Sme sme2 = new Sme();
        sme2.setFullName("Dr. Priya S"); sme2.setEmail("drpriya@expert.com");
        sme2.setDepartment("Technology"); sme2.setDesignation("Tech Lead");
        sme2.setSpecialties(Arrays.asList(".NET", "QA", "C#"));
        sme2.setYearsOfExperience(12); sme2.setTeamsId("drpriya@teams.com");
        sme2.setAvailabilityStatus(AvailabilityStatus.BOOKED);
        sme2.setLastBooked(LocalDate.now());
        sme2 = smeRepo.save(sme2);

        Sme sme3 = new Sme();
        sme3.setFullName("Michael Brown"); sme3.setEmail("michael@expert.com");
        sme3.setDepartment("Infrastructure"); sme3.setDesignation("Cloud Architect");
        sme3.setSpecialties(Arrays.asList("Cloud", "DevOps", "AWS"));
        sme3.setYearsOfExperience(6); sme3.setTeamsId("michael@teams.com");
        sme3.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme3 = smeRepo.save(sme3);

        Sme sme4 = new Sme();
        sme4.setFullName("Anita Rao"); sme4.setEmail("anita@expert.com");
        sme4.setDepartment("Frontend"); sme4.setDesignation("Frontend Lead");
        sme4.setSpecialties(Arrays.asList("React", "Angular", "TypeScript"));
        sme4.setYearsOfExperience(5); sme4.setTeamsId("anita@teams.com");
        sme4.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme4 = smeRepo.save(sme4);

        Sme sme5 = new Sme();
        sme5.setFullName("Suresh Varma"); sme5.setEmail("suresh@expert.com");
        sme5.setDepartment("QA"); sme5.setDesignation("QA Manager");
        sme5.setSpecialties(Arrays.asList("Java", "Testing", "Selenium"));
        sme5.setYearsOfExperience(9); sme5.setTeamsId("suresh@teams.com");
        sme5.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme5 = smeRepo.save(sme5);

        Sme sme6 = new Sme();
        sme6.setFullName("Kavya Menon"); sme6.setEmail("kavya@expert.com");
        sme6.setDepartment("Data Science"); sme6.setDesignation("ML Engineer");
        sme6.setSpecialties(Arrays.asList("AI/ML", "Python", "TensorFlow"));
        sme6.setYearsOfExperience(7); sme6.setTeamsId("kavya@teams.com");
        sme6.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme6 = smeRepo.save(sme6);

        Sme sme7 = new Sme();
        sme7.setFullName("David Chen"); sme7.setEmail("david@expert.com");
        sme7.setDepartment("Architecture"); sme7.setDesignation("Solution Architect");
        sme7.setSpecialties(Arrays.asList(".NET", "Cloud", "Azure"));
        sme7.setYearsOfExperience(11); sme7.setTeamsId("david@teams.com");
        sme7.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme7 = smeRepo.save(sme7);

        Sme sme8 = new Sme();
        sme8.setFullName("Meena Thomas"); sme8.setEmail("meena@expert.com");
        sme8.setDepartment("Quality"); sme8.setDesignation("QA Lead");
        sme8.setSpecialties(Arrays.asList("QA", "Testing", "Automation"));
        sme8.setYearsOfExperience(6); sme8.setTeamsId("meena@teams.com");
        sme8.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        sme8 = smeRepo.save(sme8);

        CohortRequest cr1 = new CohortRequest();
        cr1.setCohortId("COH-2024"); cr1.setEvaluationType("SDET Evaluation");
        cr1.setRequiredSpecialties(Arrays.asList("Java", "Python"));
        cr1.setSmesRequired(3); cr1.setParticipantCount(12);
        cr1.setPreferredDateFrom(LocalDate.now().plusDays(5));
        cr1.setPreferredDateTo(LocalDate.now().plusDays(10));
        cr1.setSlotDuration("90 minutes"); cr1.setMode("Virtual");
        cr1.setPriority("HIGH"); cr1.setNotes("Need senior SMEs with 5+ years experience");
        cr1.setStatus(RequestStatus.CONFIRMED); cr1.setPoc(poc1);
        cr1.setProposedSmes(Arrays.asList(sme1, sme3, sme5));
        cohortRepo.save(cr1);

        CohortRequest cr2 = new CohortRequest();
        cr2.setCohortId("COH-2025"); cr2.setEvaluationType("Panel Interview");
        cr2.setRequiredSpecialties(Arrays.asList(".NET", "QA"));
        cr2.setSmesRequired(2); cr2.setParticipantCount(8);
        cr2.setPreferredDateFrom(LocalDate.now().plusDays(12));
        cr2.setPreferredDateTo(LocalDate.now().plusDays(16));
        cr2.setSlotDuration("60 minutes"); cr2.setMode("Virtual");
        cr2.setPriority("MEDIUM"); cr2.setStatus(RequestStatus.APPROVED); cr2.setPoc(poc2);
        cr2.setProposedSmes(Arrays.asList(sme2, sme8));
        cohortRepo.save(cr2);

        CohortRequest cr3 = new CohortRequest();
        cr3.setCohortId("COH-2026"); cr3.setEvaluationType("Code Review Session");
        cr3.setRequiredSpecialties(Arrays.asList("React", "Angular"));
        cr3.setSmesRequired(2); cr3.setParticipantCount(6);
        cr3.setPreferredDateFrom(LocalDate.now().plusDays(20));
        cr3.setPreferredDateTo(LocalDate.now().plusDays(25));
        cr3.setSlotDuration("45 minutes"); cr3.setMode("On-site");
        cr3.setPriority("LOW"); cr3.setStatus(RequestStatus.SUBMITTED); cr3.setPoc(poc1);
        cr3.setProposedSmes(Arrays.asList(sme4, sme6));
        cohortRepo.save(cr3);

        log.info("Demo data seeded. Login: admin@sme.com / priya@sme.com / ravi@sme.com (password)");
    }
}
