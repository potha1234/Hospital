package service;

import java.util.Optional;
import exception.PatientNotException;
import entity.Patient;
import repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import repository.service.PatientService;

import java.util.List;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)


public class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;
    @InjectMocks
    private PatientService patientService;

    @Test
    public void testGetAllPatients() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFullName("Madhu");
        patient.setAge(23);

        when(patientRepository.findAll()).thenReturn(List.of(patient));
        List<Patient> result = patientService.getAllPatients();

        assertEquals(1, result.size());

        assertEquals("Madhu", result.get(0).getFullName());

        verify(patientRepository).findAll();


    }

    @Test
    public void testGetPatientById() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFullName("Madhu");
        patient.setAge(23);
        when(patientRepository.findById(1L))
                .thenReturn(Optional.of(patient));
        Patient result = patientService.getPatientById(1L);
        assertEquals("Madhu", result.getFullName());
        verify(patientRepository).findById(1L);

    }

    @Test
    public void testCreatePatient() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFullName("Madhu");
        patient.setAge(23);
        when(patientRepository.save(patient)).thenReturn(patient);
        Patient result = patientService.createPatient(patient);
        assertEquals("Madhu", result.getFullName());
        assertEquals(23, result.getAge());
        verify(patientRepository).save(patient);

    }
    @Test
    public void testPatientNotFound() {
        when(patientRepository.findById(999L)).thenReturn(Optional.empty());
        assertThrows(PatientNotException.class,
                () -> patientService.getPatientById(999L));
        verify(patientRepository).findById(999L);
    }
    @Test
    public void testUpdatePatient() {
        Patient existing = new Patient();
        existing.setId(1L);
        existing.setFullName("Madhu");
        existing.setAge(23);

    Patient updated = new Patient();
    updated.setId(1L);
    updated.setFullName("Raju");
    updated.setAge(29);

    when(patientRepository.findById(1L))
            .thenReturn(Optional.of(existing));
    when(patientRepository.save(existing))
            .thenReturn(existing);
    Patient result = patientService.updatePatient(1L, updated);
    assertEquals("Raju", result.getFullName());
    assertEquals(29, result.getAge());
    verify(patientRepository).findById(1L);
    verify(patientRepository).save(existing);

    }
    @Test
    public void testDeletePatient() {
        Patient patient = new Patient();
        patient.setId(1L);
        patient.setFullName("Madhu");
        patient.setAge(23);

    when(patientRepository.findById(1L))
            .thenReturn(Optional.of(patient));
    patientService.deletePatient(1L);
    verify(patientRepository).findById(1L);
    verify(patientRepository).delete(patient);


    }
}


