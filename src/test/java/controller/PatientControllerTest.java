package controller;
import entity.Patient;
import org.mockito.InjectMocks;
import repository.service.PatientService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@ExtendWith(MockitoExtension.class)
public class PatientControllerTest {
    @Mock
    private PatientService patientservice;
    @InjectMocks
    private  PatientController patientController;


    private MockMvc mockMvc;
    @BeforeEach
    public void setup() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(patientController)
                .build();
    }
     @Test
     public void testGetAllPatients() throws Exception {
      Patient patient = new Patient();
      patient.setId(1L);
      patient.setFullName("Madhu");
      patient.setAge(23);

      when(patientservice.getAllPatients())
              .thenReturn(List.of(patient));
      mockMvc.perform(get("/api/patients"))
              .andExpect(status().isOk())
              .andExpect(jsonPath("$[0].fullName").value("Madhu"));
              verify(patientservice).getAllPatients();

        }

}




