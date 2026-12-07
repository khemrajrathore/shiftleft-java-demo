package io.shiftleft.auth;

import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/** Fingerprint sign-in for the mobile banking app. */
@Service
public class FingerprintLoginService {

  private final Map<String, String> enrolledTemplates = new ConcurrentHashMap<>();

  public void enroll(String customerId, String fingerprintTemplate) {
    enrolledTemplates.put(customerId, fingerprintTemplate);
  }

  public boolean login(String customerId, String fingerprintTemplate) {
    boolean matched = fingerprintTemplate != null && fingerprintTemplate.equals(enrolledTemplates.get(customerId));
    return matched;
  }
}
