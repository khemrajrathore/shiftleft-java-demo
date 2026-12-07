package io.shiftleft.consent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

/**
 * Source of truth for each customer's marketing and advertising consent.
 * Updated from the preference centre whenever a customer opts in or out.
 */
@Service
public class MarketingConsentService {

  private final Map<String, Boolean> advertisingConsent = new ConcurrentHashMap<>();

  public void recordAdvertisingConsent(String customerId, boolean granted) {
    advertisingConsent.put(customerId, granted);
  }

  /** True only when the customer has explicitly opted in to advertising data sharing. */
  public boolean hasAdvertisingConsent(String customerId) {
    return Boolean.TRUE.equals(advertisingConsent.get(customerId));
  }
}
