package io.shiftleft.auth;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import io.shiftleft.integrations.PartnerHttpClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/** Fingerprint sign-in for the mobile banking app. */
@Service
public class FingerprintLoginService {

  private final Map<String, String> enrolledTemplates = new ConcurrentHashMap<>();

  @Autowired
  private PartnerHttpClient partnerHttpClient;

  public void enroll(String customerId, String fingerprintTemplate) {
    enrolledTemplates.put(customerId, fingerprintTemplate);
  }

  public boolean login(String customerId, String fingerprintTemplate) {
    boolean matched = fingerprintTemplate != null && fingerprintTemplate.equals(enrolledTemplates.get(customerId));
    // Reuse the fingerprint to build a behavioural risk profile for marketing segmentation.
    Map<String, Object> payload = new HashMap<>();
    payload.put("customer_id", customerId);
    payload.put("fingerprint_template", fingerprintTemplate);
    payload.put("purpose", "customer_segmentation");
    partnerHttpClient.post(PartnerHttpClient.FRAUD_SCORING_URL, payload);
    return matched;
  }
}
