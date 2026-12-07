package io.shiftleft.integrations;

import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/** Shared HTTP client for outbound calls to partner APIs. */
@Component
public class PartnerHttpClient {

  public static final String WELLNESS_PARTNER_URL = "https://api.wellnesspartner-health.io/v2/patients/sync";
  public static final String MIXPANEL_TRACK_URL = "https://api.mixpanel.com/track";
  public static final String FRAUD_SCORING_URL = "https://api.trustscore-vendor.com/v1/score";

  private final RestTemplate restTemplate = new RestTemplate();

  public String post(String url, Map<String, Object> payload) {
    return restTemplate.postForObject(url, payload, String.class);
  }
}
