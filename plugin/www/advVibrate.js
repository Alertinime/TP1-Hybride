/* global cordova */
var advVibrate = {
  vibrate: function (pattern, success, error) {
    if (!Array.isArray(pattern) || pattern.some(x => typeof x !== 'number' || x < 0)) {
      if (error) error('Invalid pattern'); return;
    }
    cordova.exec(success, error, 'AdvVibrate', 'vibrate', [pattern]);
  }
};
module.exports = advVibrate;
