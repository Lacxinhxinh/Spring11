package Service;

import dto.PatientRequest;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PatientService {

    public void searchPatient(String keyword) {

        log.trace("Start searching patient with keyword: {}", keyword);

      

        log.trace("Search completed");
    }
}