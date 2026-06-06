package backend.controller.AuthController;


import backend.dto.*;
import backend.entity.User;
import backend.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/register")
public class RegistrationController {

    private final RegistrationService registrationService;

    @GetMapping("/test")
    public String test(){
        return "Registraction service is working";
    }

    @PostMapping("/student")
    public ResponseEntity<?> registerStudent(@RequestBody StudentRegistrationRequest request) {
        try {
            User user = registrationService.registerStudent(request);
            return ResponseEntity.ok("Student registered successfully with id: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/staff")
    public ResponseEntity<?> registerStaff(@RequestBody StaffRegistrationRequest request) {
        try {
            User user = registrationService.registerStaff(request);
            return ResponseEntity.ok("Staff registered successfully with id: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/hod")
    public ResponseEntity<?> registerHod(@RequestBody HodRegistrationRequest request) {
        try {
            User user = registrationService.registerHod(request);
            return ResponseEntity.ok("HOD registered successfully with id: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/warden")
    public ResponseEntity<?> registerWarden(@RequestBody WardenRegistrationRequest request) {
        try {
            User user = registrationService.registerWarden(request);
            return ResponseEntity.ok("Warden registered successfully with id: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/security")
    public ResponseEntity<?> registerSecurity(@RequestBody SecurityRegistrationRequest request) {
        try {
            User user = registrationService.registerSecurity(request);
            return ResponseEntity.ok("Security registered successfully with id: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}

