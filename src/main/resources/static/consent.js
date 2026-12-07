// Cookie banner state. The banner calls privacyConsent.grant(category) when the visitor accepts.
window.privacyConsent = (function () {
  var KEY = "privacy_consent";
  function read() {
    try { return JSON.parse(localStorage.getItem(KEY)) || {}; } catch (e) { return {}; }
  }
  return {
    hasConsent: function (category) { return read()[category] === true; },
    grant: function (category) {
      var state = read(); state[category] = true; localStorage.setItem(KEY, JSON.stringify(state));
      document.dispatchEvent(new CustomEvent("privacy-consent-granted", { detail: category }));
    }
  };
})();
