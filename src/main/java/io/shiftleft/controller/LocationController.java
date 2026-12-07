package io.shiftleft.controller;

import java.util.HashMap;
import java.util.Map;

import io.shiftleft.integrations.PartnerHttpClient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Receives the mobile app's GPS position to show nearby branches. */
@RestController
public class LocationController {

  @Autowired
  private PartnerHttpClient partnerHttpClient;

  @RequestMapping(value = "/customers/{customerId}/location", method = RequestMethod.POST)
  public String updateLocation(@PathVariable("customerId") String customerId,
                               @RequestParam("lat") double latitude,
                               @RequestParam("lng") double longitude) {
    Map<String, Object> properties = new HashMap<>();
    properties.put("distinct_id", customerId);
    properties.put("latitude", latitude);
    properties.put("longitude", longitude);
    Map<String, Object> event = new HashMap<>();
    event.put("event", "location_update");
    event.put("properties", properties);
    partnerHttpClient.post(PartnerHttpClient.MIXPANEL_TRACK_URL, event);
    return "nearest-branch:" + Math.round(latitude) + "," + Math.round(longitude);
  }
}
