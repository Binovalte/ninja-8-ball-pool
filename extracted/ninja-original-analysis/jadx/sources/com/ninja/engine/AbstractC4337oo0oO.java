package com.ninja.engine;

import android.annotation.SuppressLint;
import android.location.GnssStatus;
import android.location.GpsStatus;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.oo0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4337oo0oO {

    @SuppressLint({"InlinedApi"})
    public static final int OooO00o = 0;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0O0 = 1;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0OO = 2;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0Oo = 3;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0o = 5;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0o0 = 4;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0oO = 6;

    @SuppressLint({"InlinedApi"})
    public static final int OooO0oo = 7;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oO$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0O0 {
    }

    @InterfaceC1300am(24)
    @InterfaceC1485da
    public static AbstractC4337oo0oO OooOOO(@InterfaceC1485da GnssStatus gnssStatus) {
        return new C4351oo0oOo(gnssStatus);
    }

    @InterfaceC1485da
    @SuppressLint({"ReferencesDeprecated"})
    public static AbstractC4337oo0oO OooOOOO(@InterfaceC1485da GpsStatus gpsStatus) {
        return new C4359oo0oOoo0(gpsStatus);
    }

    public abstract boolean OooO(@InterfaceC4663ooOoOooO(from = 0) int i);

    @InterfaceC4054oo000OO(from = 0.0d, to = 360.0d)
    public abstract float OooO00o(@InterfaceC4663ooOoOooO(from = 0) int i);

    @InterfaceC4054oo000OO(from = 0.0d, to = 63.0d)
    public abstract float OooO0O0(@InterfaceC4663ooOoOooO(from = 0) int i);

    @InterfaceC4054oo000OO(from = 0.0d)
    public abstract float OooO0OO(@InterfaceC4663ooOoOooO(from = 0) int i);

    @InterfaceC4054oo000OO(from = 0.0d, to = 63.0d)
    public abstract float OooO0Oo(@InterfaceC4663ooOoOooO(from = 0) int i);

    @InterfaceC4054oo000OO(from = -90.0d, to = 90.0d)
    public abstract float OooO0o(@InterfaceC4663ooOoOooO(from = 0) int i);

    public abstract int OooO0o0(@InterfaceC4663ooOoOooO(from = 0) int i);

    @InterfaceC4663ooOoOooO(from = 0)
    public abstract int OooO0oO();

    @InterfaceC4663ooOoOooO(from = 1, to = 200)
    public abstract int OooO0oo(@InterfaceC4663ooOoOooO(from = 0) int i);

    public abstract boolean OooOO0(@InterfaceC4663ooOoOooO(from = 0) int i);

    public abstract boolean OooOO0O(@InterfaceC4663ooOoOooO(from = 0) int i);

    public abstract boolean OooOO0o(@InterfaceC4663ooOoOooO(from = 0) int i);

    public abstract boolean OooOOO0(@InterfaceC4663ooOoOooO(from = 0) int i);

    /* JADX INFO: renamed from: com.ninja.engine.oo0oO$OooO00o */
    public static abstract class OooO00o {
        public void OooO0OO() {
        }

        public void OooO0Oo() {
        }

        public void OooO00o(@InterfaceC4663ooOoOooO(from = 0) int i) {
        }

        public void OooO0O0(@InterfaceC1485da AbstractC4337oo0oO abstractC4337oo0oO) {
        }
    }
}
