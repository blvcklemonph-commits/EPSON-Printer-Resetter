package com.blvcklemonph.epsonresetter;

import android.app.Activity;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.HashMap;

public class MainActivity extends Activity {
    private LinearLayout root;
    private TextView status;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        buildHome();
    }

    private int dp(float value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }

    private TextView text(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value); t.setTextSize(size); t.setTextColor(color);
        t.setPadding(dp(4), dp(7), dp(4), dp(7));
        return t;
    }

    private Button button(String label, Runnable action) {
        Button b = new Button(this); b.setText(label); b.setAllCaps(false);
        b.setOnClickListener(v -> action.run());
        return b;
    }

    private void buildHome() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(20), dp(18), dp(24));
        root.setBackgroundColor(0xFFF4F6F9);
        scroll.addView(root);
        setContentView(scroll);

        TextView title = text("EPSON Printer Resetter", 24, 0xFF14233B);
        title.setGravity(Gravity.CENTER); title.setPadding(0, dp(18), 0, dp(2));
        root.addView(title);
        TextView sub = text("by Hood G.  •  Preview 0.1.0", 14, 0xFF657187);
        sub.setGravity(Gravity.CENTER); root.addView(sub);
        root.addView(section("PRINTER CONNECTION"));
        root.addView(button("Check USB OTG devices", this::checkUsb));
        root.addView(button("Wi-Fi connection (coming soon)", () -> showInfo("Wi-Fi printer communication is not implemented yet.")));
        root.addView(section("RESET & ADJUSTMENT"));
        root.addView(button("Waste Ink Reset", () -> showInfo("Not active yet. The L3110 ADJPROG reference says to check the protection counter, replace the waste ink pad, then initialize the counter. We will only enable this after the printer protocol is verified.")));
        root.addView(button("Ink Level Reset", () -> showInfo("Not implemented yet. This is separate from Waste Ink Reset and needs a verified model-specific method.")));
        root.addView(button("Bi-D Adjustment", () -> showInfo("Not active yet. The supplied L3110 EditText.dat describes A4 Plain Paper, printing a check pattern, selecting the best-aligned pattern, then inputting the value. L3200 compatibility is not confirmed.")));
        root.addView(button("Get Printer Status", () -> showInfo("Status reading is not implemented yet; no printer response has been received.")));
        root.addView(button("Cleaning", () -> showInfo("Cleaning command is not implemented yet.")));
        root.addView(section("ACTIVITY / SAFETY STATUS"));
        status = text("No printer command has been sent. This preview does not perform resets or EEPROM writes.", 14, 0xFF26364D);
        status.setBackgroundColor(0xFFE5EAF1); status.setPadding(dp(12), dp(12), dp(12), dp(12));
        root.addView(status);
        TextView note = text("Important: replace/inspect the waste ink pad before any protection-counter initialization. Do not use L3110 adjustment values on an L3200 unless compatibility is confirmed.", 13, 0xFF8A3D22);
        note.setPadding(dp(4), dp(14), dp(4), dp(4)); root.addView(note);
    }

    private TextView section(String value) {
        TextView t = text(value, 13, 0xFF9A741F);
        t.setPadding(dp(4), dp(18), dp(4), dp(5));
        return t;
    }

    private void showInfo(String message) {
        status.setText(message);
    }

    private void checkUsb() {
        UsbManager manager = (UsbManager)getSystemService(USB_SERVICE);
        HashMap<String, UsbDevice> devices = manager.getDeviceList();
        if (devices.isEmpty()) {
            showInfo("No USB device detected. Connect the printer using a data-capable OTG adapter. Detection alone does not mean the printer protocol is supported.");
            return;
        }
        StringBuilder out = new StringBuilder("USB device(s) detected:\n");
        for (UsbDevice device : devices.values()) {
            out.append("• ").append(device.getDeviceName())
               .append("  VID:").append(device.getVendorId())
               .append(" PID:").append(device.getProductId()).append("\n");
        }
        out.append("\nUSB detection only. No reset or adjustment command was sent.");
        showInfo(out.toString());
    }
}
