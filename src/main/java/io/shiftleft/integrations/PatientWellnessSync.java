package io.shiftleft.integrations;

import java.util.HashMap;
import java.util.Map;

import io.shiftleft.model.Patient;
import io.shiftleft.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/** Nightly sync of patient vitals to the wellness programme partner. */
@Component
public class PatientWellnessSync {

  @Autowired
  private PatientRepository patientRepository;

  @Autowired
  private PartnerHttpClient partnerHttpClient;

  @Scheduled(cron = "0 0 2 * * *")
  public void syncPatients() {
    for (Patient patient : patientRepository.findAll()) {
      partnerHttpClient.post(PartnerHttpClient.WELLNESS_PARTNER_URL, toPartnerRecord(patient));
    }
  }

  private Map<String, Object> toPartnerRecord(Patient patient) {
    Map<String, Object> record = new HashMap<>();
    record.put("patient_id", patient.getPatientId());
    record.put("name", patient.getPatientFirstName() + " " + patient.getPatientLastName());
    record.put("date_of_birth", patient.getDateOfBirth());
    record.put("medications", patient.getMedications());
    record.put("heart_rate", patient.getHeartRate());
    record.put("weight_kg", patient.getPatientWeight());
    return record;
  }
}
