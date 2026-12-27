package com.google.android.play.core.install;
final class NativeInstallStateUpdateListener implements InstallStateUpdatedListener {
    NativeInstallStateUpdateListener() {
    }

    @Override
    public native void onStateUpdate(InstallState installState);
}
