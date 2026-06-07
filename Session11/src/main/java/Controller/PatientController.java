package Controller;

import Service.PatientService;
import dto.PatientRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patients")
public class PatientController {

    @GetMapping("/test-error")
    public String testError() {

        int result = 10 / 0;

        return "Success";
    }
}