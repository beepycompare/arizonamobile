package com.arizona.game.core;
final class UsbAdmissionPolicy {
    static boolean failureBelongsToCurrent(long j, long j2) {
        return j == j2;
    }

    private UsbAdmissionPolicy() {
    }

    static boolean responseMatches(boolean z, long j, long j2, long j3, String str, String str2) {
        return z && str != null && j3 == j && j3 == j2 && str.equals(str2);
    }
}
