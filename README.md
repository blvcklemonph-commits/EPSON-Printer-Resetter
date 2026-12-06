# EPSON Printer Resetter by Hood G.

Android Studio starter project. Package: `com.blvcklemonph.epsonresetter`  
Minimum Android: 9 (API 28). Initial target models: Epson L3200 and L3110.

## Current preview status (0.1.0)

This first build is an interface and USB-device-detection preview only. It does **not** send Epson reset, ink-level, cleaning, Bi-D, or EEPROM-write commands. It does not report simulated success.

Included screens/actions:
- Waste Ink Reset (information/safety placeholder; not active)
- Ink Level Reset (not implemented)
- Bi-D Adjustment (procedure reference placeholder; not active)
- USB OTG device listing (USB enumeration only)
- Wi-Fi, Get Status and Cleaning placeholders

## Source reference examined

The supplied `Epson-L3110-Resetter.zip` contains a Windows PE32 `Adjprog.exe`, DLLs, and data files, not Android source code. `EditText.dat` contains these procedure notes:

- `[INK_PAD_COUNTER]`: check current protection counter; replace waste ink pad; initialize the protection counter.
- `[MANUAL_BID]`: use A4 plain paper; print check pattern; select the best-aligned pattern; input the selected value; repeat if necessary.

These are L3110 adjustment-program instructions. They do not establish L3200 command compatibility. The Windows EXE/DLL files are intentionally not bundled into this Android project and cannot run as native Android code.

## Build with GitHub Actions

1. Upload the contents of this project to the root of your GitHub repository (not the ZIP file itself).
2. Open **Actions**.
3. Select **Build EPSON Printer Resetter APK** and run the workflow, or push to `main`.
4. Download the artifact named `EPSON-Printer-Resetter-preview`.

## Next engineering steps

1. Verify the official EWR SDK/API and its license/redistribution requirements before integration.
2. Implement USB printer communication and read-only status queries.
3. Verify each command against the exact printer model/firmware before enabling write operations.
4. Implement waste-ink reset with pad-replacement warning and read-back verification.
5. Research model-specific ink-level reset and Bi-D procedures; L3110 reference data must not be assumed to work on L3200.
