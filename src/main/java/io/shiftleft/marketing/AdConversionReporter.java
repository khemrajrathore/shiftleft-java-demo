package io.shiftleft.marketing;

import java.security.MessageDigest;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import io.shiftleft.consent.MarketingConsentService;
import io.shiftleft.model.Customer;
import io.shiftleft.repository.CustomerRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * Reports customer conversions to the Meta Conversions API so ad campaigns can be attributed.
 */
@Component
public class AdConversionReporter {

  private static final String META_CAPI_URL = "https://graph.facebook.com/v18.0/834201557720/events";

  @Autowired
  private CustomerRepository customerRepository;

  @Autowired
  private MarketingConsentService marketingConsentService;

  private final RestTemplate restTemplate = new RestTemplate();

  @Scheduled(fixedDelay = 3600000)
  public void reportConversions() throws Exception {
    for (Customer customer : customerRepository.findAll()) {
      if (!marketingConsentService.hasAdvertisingConsent(customer.getCustomerId())) {
        continue;
      }

      Map<String, Object> userData = new HashMap<>();
      userData.put("ph", sha256(customer.getPhoneNumber()));
      userData.put("fn", sha256(customer.getFirstName()));
      userData.put("ln", sha256(customer.getLastName()));
      userData.put("external_id", customer.getCustomerId());

      Map<String, Object> event = new HashMap<>();
      event.put("event_name", "Purchase");
      event.put("user_data", userData);
      restTemplate.postForObject(META_CAPI_URL, event, String.class);
    }
  }

  private static String sha256(String value) throws Exception {
    MessageDigest digest = MessageDigest.getInstance("SHA-256");
    StringBuilder hex = new StringBuilder();
    for (byte b : digest.digest(value.getBytes(StandardCharsets.UTF_8))) {
      hex.append(String.format("%02x", b));
    }
    return hex.toString();
  }
}
