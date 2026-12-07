// Consent preferences are opt-in by default and can be withdrawn at any time.
window.privacyConsent = (function () {
  var KEY = "privacy_consent";
  function read() {
    try { return JSON.parse(localStorage.getItem(KEY)) || {}; } catch (e) { return {}; }
  }
  function write(state) {
    localStorage.setItem(KEY, JSON.stringify(state));
  }
  return {
    hasConsent: function (category) { return read()[category] === true; },
    grant: function (category) {
      var state = read(); state[category] = true; write(state);
      document.dispatchEvent(new CustomEvent("privacy-consent-granted", { detail: category }));
    },
    withdraw: function (category) {
      var state = read(); state[category] = false; write(state);
      document.dispatchEvent(new CustomEvent("privacy-consent-withdrawn", { detail: category }));
    }
  };
})();
