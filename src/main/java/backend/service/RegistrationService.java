package backend.service;


import backend.dto.*;
import backend.entity.*;
import backend.repository.*;
import backend.Roles;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final UserRepository userRepo;
    private final StudentRepository studentRepo;
    private final DepartmentRepository deptRepo;
    private final StaffRepository staffRepo;
    private final HODRepository hodRepo;
    private final WardenRepository wardenRepo;
    private final HostelRepository hostelRepo;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Transactional
    public User registerStudent(StudentRegistrationRequest req) {
        if(userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already in use");
        if(studentRepo.existsByRollNumber(req.getRollNumber()))
            throw new RuntimeException("Roll number already registered");

        Department dept = deptRepo.findById(req.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        User user = new User();
        user.setUsername(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Roles.STUDENT);

        Student student = new Student();
        student.setUser(user);
        student.setRollNumber(req.getRollNumber());
        student.setDepartment(dept);
        student.setSection(req.getSection());
        student.setYear(req.getYear());

        user.setStudentInfo(student);
        userRepo.save(user); // Cascade will save student

        return user;
    }

    @Transactional
    public User registerStaff(StaffRegistrationRequest req) {
        if(userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already in use");
        if(staffRepo.existsByStaffId(req.getStaffId()))
            throw new RuntimeException("Staff ID already registered");

        Department dept = deptRepo.findById(req.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        User user = new User();
        user.setUsername(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Roles.STAFF);

        Staff staff = new Staff();
        staff.setUser(user);
        staff.setStaffId(req.getStaffId());
        staff.setDepartment(dept);
        staff.setYear(req.getYear());

        user.setStaffInfo(staff);
        userRepo.save(user); // Cascade will save staff

        return user;
    }

    @Transactional
    public User registerHod(HodRegistrationRequest req) {
        if(userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already in use");
        if(hodRepo.existsByStaffId(req.getStaffId()))
            throw new RuntimeException("HOD Staff ID already registered");

        Department dept = deptRepo.findById(req.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        User user = new User();
        user.setUsername(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Roles.HOD);

        HOD hod = new HOD();
        hod.setUser(user);
        hod.setStaffId(req.getStaffId());
        hod.setDepartment(dept);

        user.setHodInfo(hod);
        userRepo.save(user); // Cascade saves HOD

        return user;
    }

    @Transactional
    public User registerWarden(WardenRegistrationRequest req) {
        if(userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already in use");
        if(wardenRepo.existsByWardenId(req.getWardenId()))
            throw new RuntimeException("Warden ID already registered");

        HostelBlock block = hostelRepo.findById(req.getBlockId())
                .orElseThrow(() -> new RuntimeException("Hostel block not found"));

        User user = new User();
        user.setUsername(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Roles.WARDEN);

        Warden warden = new Warden();
        warden.setUser(user);
        warden.setWardenId(req.getWardenId());
        warden.setBlockName(block);

        user.setWardenInfo(warden);
        userRepo.save(user); // Cascade saves Warden

        return user;
    }

    @Transactional
    public User registerSecurity(SecurityRegistrationRequest req) {
        if(userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Email already in use");

        User user = new User();
        user.setUsername(req.getName());
        user.setEmail(req.getEmail());
        user.setPassword(passwordEncoder.encode(req.getPassword()));
        user.setRole(Roles.SECURITY);

        userRepo.save(user);

        return user;
    }
}