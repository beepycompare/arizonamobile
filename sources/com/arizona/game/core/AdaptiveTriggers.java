package com.arizona.game.core;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.hardware.usb.UsbRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.InputDevice;
import androidx.core.view.InputDeviceCompat;
import com.arizona.game.core.AdaptiveTriggers;
import com.arizona.game.natives;
import java.util.Objects;
public final class AdaptiveTriggers {
    private static final byte[] OFF_REPORT;
    private static final BroadcastReceiver RECEIVER;
    private static final String TAG = "AdaptiveTriggers";
    private static Activity activity;
    private static long admissionGeneration;
    private static boolean approved;
    private static volatile byte[] desired;
    private static volatile Driver driver;
    private static volatile boolean foreground;
    private static UsbManager manager;
    private static String offered;
    private static volatile boolean ownsInput;
    private static long pendingAdmission;
    private static String permissionAction;
    private static boolean permissionPending;
    private static volatile long recoilExpiresAt;
    private static UsbDevice selected;
    private static volatile boolean shuttingDown;
    private static final Handler UI = new Handler(Looper.getMainLooper());
    private static final Object LIFECYCLE = new Object();

    static {
        byte[] report = AdaptiveTriggerProtocol.report(AdaptiveTriggerProtocol.OFF);
        OFF_REPORT = report;
        desired = report;
        RECEIVER = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                if (AdaptiveTriggers.permissionAction.equals(intent.getAction())) {
                    if (UsbAdmissionPolicy.responseMatches(AdaptiveTriggers.permissionPending, AdaptiveTriggers.admissionGeneration, AdaptiveTriggers.pendingAdmission, intent.getLongExtra("admission", -1L), AdaptiveTriggers.selected != null ? AdaptiveTriggers.selected.getDeviceName() : null, intent.getStringExtra("devicePath"))) {
                        UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                        if (usbDevice == null || AdaptiveTriggers.selected.getDeviceName().equals(usbDevice.getDeviceName())) {
                            AdaptiveTriggers.permissionPending = false;
                            AdaptiveTriggers.pendingAdmission = 0L;
                            AdaptiveTriggers.approved = AdaptiveTriggers.manager.hasPermission(AdaptiveTriggers.selected);
                            AdaptiveTriggers.startIfReady();
                            return;
                        }
                        return;
                    }
                    return;
                }
                UsbDevice usbDevice2 = (UsbDevice) intent.getParcelableExtra("device");
                if (usbDevice2 == null || !"android.hardware.usb.action.USB_DEVICE_DETACHED".equals(intent.getAction())) {
                    return;
                }
                Driver driver2 = AdaptiveTriggers.driver;
                boolean z = true;
                boolean z2 = driver2 != null && usbDevice2.getDeviceName().equals(driver2.device.getDeviceName());
                if (AdaptiveTriggers.selected == null || !usbDevice2.getDeviceName().equals(AdaptiveTriggers.selected.getDeviceName())) {
                    z = false;
                }
                if (z2) {
                    driver2.requestStop();
                }
                if (z) {
                    AdaptiveTriggers.selected = null;
                    AdaptiveTriggers.offered = null;
                    AdaptiveTriggers.admissionGeneration++;
                    AdaptiveTriggers.pendingAdmission = 0L;
                    AdaptiveTriggers.permissionPending = false;
                    AdaptiveTriggers.approved = false;
                    Log.i(AdaptiveTriggers.TAG, "Sony USB detached; the next pad will request its own permission");
                }
            }
        };
    }

    static void register(Activity activity2) {
        activity = activity2;
        manager = (UsbManager) activity2.getSystemService("usb");
        permissionAction = activity2.getPackageName() + ".SONY_GAMEPAD_USB_PERMISSION";
        IntentFilter intentFilter = new IntentFilter(permissionAction);
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        if (Build.VERSION.SDK_INT >= 33) {
            activity2.registerReceiver(RECEIVER, intentFilter, 4);
        } else {
            activity2.registerReceiver(RECEIVER, intentFilter);
        }
    }

    static void unregister(Activity activity2) {
        setForeground(false);
        activity2.unregisterReceiver(RECEIVER);
        activity = null;
        selected = null;
        offered = null;
        admissionGeneration++;
        pendingAdmission = 0L;
        permissionPending = false;
        approved = false;
    }

    static boolean ownsInput() {
        return ownsInput;
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void setForeground(boolean r3) {
        /*
            java.lang.Object r0 = com.arizona.game.core.AdaptiveTriggers.LIFECYCLE
            monitor-enter(r0)
            if (r3 == 0) goto Ld
            boolean r3 = com.arizona.game.core.AdaptiveTriggers.shuttingDown     // Catch: java.lang.Throwable -> Lb
            if (r3 != 0) goto Ld
            r3 = 1
            goto Le
        Lb:
            r3 = move-exception
            goto L32
        Ld:
            r3 = 0
        Le:
            com.arizona.game.core.AdaptiveTriggers.foreground = r3     // Catch: java.lang.Throwable -> Lb
            boolean r3 = com.arizona.game.core.AdaptiveTriggers.foreground     // Catch: java.lang.Throwable -> Lb
            if (r3 == 0) goto L16
            r3 = 0
            goto L18
        L16:
            com.arizona.game.core.AdaptiveTriggers$Driver r3 = com.arizona.game.core.AdaptiveTriggers.driver     // Catch: java.lang.Throwable -> Lb
        L18:
            boolean r1 = com.arizona.game.core.AdaptiveTriggers.foreground     // Catch: java.lang.Throwable -> Lb
            if (r1 != 0) goto L24
            byte[] r1 = com.arizona.game.core.AdaptiveTriggers.OFF_REPORT     // Catch: java.lang.Throwable -> Lb
            com.arizona.game.core.AdaptiveTriggers.desired = r1     // Catch: java.lang.Throwable -> Lb
            r1 = 0
            com.arizona.game.core.AdaptiveTriggers.recoilExpiresAt = r1     // Catch: java.lang.Throwable -> Lb
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            if (r3 == 0) goto L2a
            r3.stopAndWait()
        L2a:
            boolean r3 = com.arizona.game.core.AdaptiveTriggers.foreground
            if (r3 == 0) goto L31
            startIfReady()
        L31:
            return
        L32:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lb
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.arizona.game.core.AdaptiveTriggers.setForeground(boolean):void");
    }

    public static void shutdown() {
        Driver driver2;
        synchronized (LIFECYCLE) {
            shuttingDown = true;
            foreground = false;
            desired = OFF_REPORT;
            recoilExpiresAt = 0L;
            driver2 = driver;
        }
        if (driver2 != null) {
            driver2.stopAndWait();
        }
    }

    public static void notifyWeaponShot(int i) {
        Driver driver2 = driver;
        if (foreground && ownsInput && !shuttingDown && driver2 != null && driver2.adaptiveTriggers) {
            recoilExpiresAt = System.nanoTime() + (Math.max(0, Math.min(70, i)) * 1000000);
        }
    }

    static void onGamepadActivity(int i) {
        UsbManager usbManager;
        if (!foreground || shuttingDown || activity == null || (usbManager = manager) == null) {
            return;
        }
        if (offered != null) {
            boolean z = false;
            for (UsbDevice usbDevice : usbManager.getDeviceList().values()) {
                z |= offered.equals(usbDevice.getDeviceName());
            }
            if (z) {
                return;
            }
            selected = null;
            offered = null;
            admissionGeneration++;
            pendingAdmission = 0L;
            permissionPending = false;
            approved = false;
        }
        InputDevice device = InputDevice.getDevice(i);
        if (device == null || !AdaptiveTriggerProtocol.supported(device.getVendorId(), device.getProductId())) {
            return;
        }
        int i2 = 0;
        for (int i3 : InputDevice.getDeviceIds()) {
            InputDevice device2 = InputDevice.getDevice(i3);
            if (device2 != null && device2.getVendorId() == device.getVendorId() && device2.getProductId() == device.getProductId() && ((device2.getSources() & 1025) == 1025 || (device2.getSources() & InputDeviceCompat.SOURCE_JOYSTICK) == 16777232)) {
                i2++;
            }
        }
        if (i2 != 1) {
            return;
        }
        UsbDevice usbDevice2 = null;
        for (UsbDevice usbDevice3 : manager.getDeviceList().values()) {
            if (usbDevice3.getVendorId() == device.getVendorId() && usbDevice3.getProductId() == device.getProductId() && hidInterface(usbDevice3) != null) {
                if (usbDevice2 != null) {
                    return;
                }
                usbDevice2 = usbDevice3;
            }
        }
        if (usbDevice2 == null) {
            return;
        }
        selected = usbDevice2;
        final String deviceName = usbDevice2.getDeviceName();
        offered = deviceName;
        final long j = admissionGeneration + 1;
        admissionGeneration = j;
        new AlertDialog.Builder(activity).setTitle("Расширенная поддержка геймпада").setMessage("Доступ к USB-геймпаду нужен для сенсорной панели и гироскопа, а на DualSense — также для адаптивных триггеров. Пока игра открыта, она временно заменит системный драйвер своим. Без разрешения геймпад продолжит работать через обычный драйвер Android.").setPositiveButton("Продолжить", new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i4) {
                AdaptiveTriggers.requestPermission(j, deviceName);
            }
        }).setNegativeButton("Обычное управление", (DialogInterface.OnClickListener) null).show();
    }

    public static void requestPermission(long j, String str) {
        UsbDevice usbDevice;
        if (shuttingDown || activity == null || (usbDevice = selected) == null || j != admissionGeneration || !usbDevice.getDeviceName().equals(str)) {
            return;
        }
        approved = true;
        if (manager.hasPermission(selected)) {
            pendingAdmission = 0L;
            startIfReady();
            return;
        }
        permissionPending = true;
        pendingAdmission = j;
        manager.requestPermission(selected, PendingIntent.getBroadcast(activity, (int) (j ^ (j >>> 32)), new Intent(permissionAction).setPackage(activity.getPackageName()).putExtra("admission", j).putExtra("devicePath", str), 335544320));
    }

    public static void startIfReady() {
        UsbManager usbManager;
        synchronized (LIFECYCLE) {
            if (foreground && !shuttingDown && approved && !permissionPending && selected != null && driver == null && (usbManager = manager) != null && usbManager.hasPermission(selected)) {
                Driver driver2 = new Driver(manager, selected, admissionGeneration);
                desired = OFF_REPORT;
                recoilExpiresAt = 0L;
                driver = driver2;
                driver2.start();
                Handler handler = UI;
                Objects.requireNonNull(driver2);
                handler.postDelayed(new AdaptiveTriggers$$ExternalSyntheticLambda1(driver2), 2000L);
            }
        }
    }

    public static void sendTriggerEffect(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Driver driver2 = driver;
        if (foreground && ownsInput && driver2 != null && driver2.adaptiveTriggers) {
            byte[] report = AdaptiveTriggerProtocol.report(new int[]{i, i2, i3, i4, i5, i6, i7, i8});
            if (AdaptiveTriggerProtocol.safe(report)) {
                desired = report;
            }
        }
    }

    public static UsbInterface hidInterface(UsbDevice usbDevice) {
        boolean dualSense = AdaptiveTriggerProtocol.dualSense(usbDevice.getVendorId(), usbDevice.getProductId());
        for (int i = 0; i < usbDevice.getInterfaceCount(); i++) {
            UsbInterface usbInterface = usbDevice.getInterface(i);
            if (usbInterface.getInterfaceClass() == 3 && endpoint(usbInterface, 128) != null && (!dualSense || endpoint(usbInterface, 0) != null)) {
                return usbInterface;
            }
        }
        return null;
    }

    public static UsbEndpoint endpoint(UsbInterface usbInterface, int i) {
        for (int i2 = 0; i2 < usbInterface.getEndpointCount(); i2++) {
            UsbEndpoint endpoint = usbInterface.getEndpoint(i2);
            if (endpoint.getType() == 3 && endpoint.getDirection() == i && endpoint.getMaxPacketSize() >= 48) {
                return endpoint;
            }
        }
        return null;
    }

    private static final class Driver extends Thread {
        final boolean adaptiveTriggers;
        final long admission;
        boolean claimed;
        UsbDeviceConnection connection;
        final UsbDevice device;
        volatile boolean fault;
        boolean forceClaimAttempted;
        UsbInterface iface;
        UsbRequest input;
        volatile long lastInputAt;
        boolean offConfirmed;
        UsbRequest output;
        volatile boolean stopRequested;
        volatile boolean stopping;
        final DualSenseTouchpad touchpad;
        final UsbManager usbManager;

        Driver(UsbManager usbManager, UsbDevice usbDevice, long j) {
            super("Sony gamepad USB");
            this.lastInputAt = System.nanoTime();
            this.touchpad = new DualSenseTouchpad();
            this.usbManager = usbManager;
            this.device = usbDevice;
            this.admission = j;
            boolean dualSense = AdaptiveTriggerProtocol.dualSense(usbDevice.getVendorId(), usbDevice.getProductId());
            this.adaptiveTriggers = dualSense;
            this.offConfirmed = !dualSense;
        }

        void requestStop() {
            synchronized (this) {
                if (this.stopRequested) {
                    return;
                }
                this.stopRequested = true;
                if (!this.adaptiveTriggers) {
                    this.stopping = true;
                }
                AdaptiveTriggers.desired = AdaptiveTriggers.OFF_REPORT;
                AdaptiveTriggers.recoilExpiresAt = 0L;
                UsbRequest usbRequest = this.input;
                if (usbRequest != null) {
                    usbRequest.cancel();
                }
                synchronized (AdaptiveTriggers.class) {
                    natives.GamepadState(0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, true);
                    natives.SetUsbGamepadActive(false);
                }
                AdaptiveTriggers.UI.postDelayed(new Runnable() {
                    @Override
                    public final void run() {
                        AdaptiveTriggers.Driver.this.lambda$requestStop$0();
                    }
                }, 1000L);
            }
        }

        public void lambda$requestStop$0() {
            if (isAlive()) {
                forceStopAndClose();
            }
        }

        void stopAndWait() {
            requestStop();
            if (Thread.currentThread() == this) {
                return;
            }
            try {
                join(750L);
                if (isAlive()) {
                    forceStopAndClose();
                    join(250L);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                forceStopAndClose();
            }
        }

        synchronized void forceStopAndClose() {
            this.stopping = true;
            UsbRequest usbRequest = this.input;
            if (usbRequest != null) {
                usbRequest.cancel();
            }
            UsbRequest usbRequest2 = this.output;
            if (usbRequest2 != null) {
                usbRequest2.cancel();
            }
            closeConnection();
        }

        void checkHealth() {
            if (!isAlive() || this.stopRequested || this.stopping) {
                return;
            }
            if (System.nanoTime() - this.lastInputAt >= 2000000000) {
                this.fault = true;
                Log.w(AdaptiveTriggers.TAG, "No Sony gamepad input for 2 seconds; restoring Android input");
                requestStop();
                return;
            }
            AdaptiveTriggers.UI.postDelayed(new AdaptiveTriggers$$ExternalSyntheticLambda1(this), 1000L);
        }

        synchronized void closeConnection() {
            if (this.connection == null) {
                return;
            }
            UsbRequest usbRequest = this.input;
            if (usbRequest != null) {
                usbRequest.cancel();
            }
            UsbRequest usbRequest2 = this.output;
            if (usbRequest2 != null) {
                usbRequest2.cancel();
            }
            if (this.forceClaimAttempted) {
                if (this.claimed) {
                    if (this.adaptiveTriggers && !this.offConfirmed) {
                        Log.w(AdaptiveTriggers.TAG, "interrupt OFF was not confirmed; control fallback=" + this.connection.controlTransfer(33, 9, 514, this.iface.getId(), AdaptiveTriggers.OFF_REPORT, AdaptiveTriggers.OFF_REPORT.length, 200));
                    }
                    Log.i(AdaptiveTriggers.TAG, "releaseInterface(" + this.iface.getId() + ")=" + this.connection.releaseInterface(this.iface));
                }
                this.claimed = false;
                int RestoreUsbGamepadDriver = natives.RestoreUsbGamepadDriver(this.connection.getFileDescriptor(), this.iface.getId());
                Log.i(AdaptiveTriggers.TAG, "kernel HID restore(" + this.iface.getId() + ")=" + RestoreUsbGamepadDriver);
                if (RestoreUsbGamepadDriver != 0) {
                    Log.w(AdaptiveTriggers.TAG, "USB HID restoration failed, errno=" + (-RestoreUsbGamepadDriver));
                }
            }
            this.connection.close();
            this.connection = null;
        }

        @Override
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 1333
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.arizona.game.core.AdaptiveTriggers.Driver.run():void");
        }

        public void lambda$run$1(boolean z) {
            boolean z2;
            synchronized (AdaptiveTriggers.LIFECYCLE) {
                z2 = false;
                if (AdaptiveTriggers.driver == this) {
                    AdaptiveTriggers.driver = null;
                    if (z && UsbAdmissionPolicy.failureBelongsToCurrent(this.admission, AdaptiveTriggers.admissionGeneration)) {
                        AdaptiveTriggers.approved = false;
                    }
                    z2 = true;
                }
            }
            if (z2) {
                AdaptiveTriggers.startIfReady();
            }
        }
    }
}
