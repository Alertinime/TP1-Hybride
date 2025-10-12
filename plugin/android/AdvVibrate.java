package com.example;

import org.apache.cordova.*;
import org.json.JSONArray;
import org.json.JSONException;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;

public class AdvVibrate extends CordovaPlugin {

  @Override
  public boolean execute(String action, JSONArray args, CallbackContext cb) throws JSONException {
    if (!"vibrate".equals(action)) return false;

    JSONArray in = args.getJSONArray(0);
    if (in.length() == 0) { cb.error("Empty pattern"); return true; }

    long[] pattern = new long[in.length() + 1];
    pattern[0] = 0;
    for (int i = 0; i < in.length(); i++) {
      pattern[i + 1] = Math.max(0, in.getLong(i));
    }

    Context ctx = cordova.getContext();
    Vibrator vib = (Vibrator) ctx.getSystemService(Context.VIBRATOR_SERVICE);
    if (vib == null || !vib.hasVibrator()) { cb.error("No vibrator"); return true; }

    try {
      if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        vib.vibrate(VibrationEffect.createWaveform(pattern, -1));
      } else {
        vib.vibrate(pattern, -1);
      }
      cb.success();
    } catch (Exception e) {
      cb.error(e.getMessage());
    }
    return true;
  }
}
