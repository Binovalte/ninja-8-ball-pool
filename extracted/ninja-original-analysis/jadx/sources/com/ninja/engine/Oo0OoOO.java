package com.ninja.engine;

import android.annotation.SuppressLint;
import android.location.LocationRequest;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class Oo0OoOO {
    public static final int OooO = 100;
    public static final long OooO0oo = Long.MAX_VALUE;
    public static final int OooOO0 = 102;
    public static final int OooOO0O = 104;
    public static final long OooOO0o = -1;
    public final int OooO00o;
    public final long OooO0O0;
    public final long OooO0OO;
    public final long OooO0Oo;
    public final float OooO0o;
    public final int OooO0o0;
    public final long OooO0oO;

    public static class OooO00o {
        public static Class<?> OooO00o;
        public static Method OooO0O0;
        public static Method OooO0OO;
        public static Method OooO0Oo;
        public static Method OooO0o;
        public static Method OooO0o0;

        @SuppressLint({"BanUncheckedReflection"})
        public static Object OooO00o(Oo0OoOO oo0OoOO, String str) {
            try {
                if (OooO00o == null) {
                    OooO00o = Class.forName("android.location.LocationRequest");
                }
                if (OooO0O0 == null) {
                    Method declaredMethod = OooO00o.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                    OooO0O0 = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = OooO0O0.invoke(null, str, Long.valueOf(oo0OoOO.OooO0O0()), Float.valueOf(oo0OoOO.OooO0o0()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                if (OooO0OO == null) {
                    Method declaredMethod2 = OooO00o.getDeclaredMethod("setQuality", Integer.TYPE);
                    OooO0OO = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                OooO0OO.invoke(objInvoke, Integer.valueOf(oo0OoOO.OooO0oO()));
                if (OooO0Oo == null) {
                    Method declaredMethod3 = OooO00o.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    OooO0Oo = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                OooO0Oo.invoke(objInvoke, Long.valueOf(oo0OoOO.OooO0o()));
                if (oo0OoOO.OooO0Oo() < Integer.MAX_VALUE) {
                    if (OooO0o0 == null) {
                        Method declaredMethod4 = OooO00o.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                        OooO0o0 = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    OooO0o0.invoke(objInvoke, Integer.valueOf(oo0OoOO.OooO0Oo()));
                }
                if (oo0OoOO.OooO00o() < Long.MAX_VALUE) {
                    if (OooO0o == null) {
                        Method declaredMethod5 = OooO00o.getDeclaredMethod("setExpireIn", Long.TYPE);
                        OooO0o = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    OooO0o.invoke(objInvoke, Long.valueOf(oo0OoOO.OooO00o()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    @InterfaceC1300am(31)
    public static class OooO0O0 {
        public static LocationRequest OooO00o(Oo0OoOO oo0OoOO) {
            return new LocationRequest.Builder(oo0OoOO.OooO0O0()).setQuality(oo0OoOO.OooO0oO()).setMinUpdateIntervalMillis(oo0OoOO.OooO0o()).setDurationMillis(oo0OoOO.OooO00o()).setMaxUpdates(oo0OoOO.OooO0Oo()).setMinUpdateDistanceMeters(oo0OoOO.OooO0o0()).setMaxUpdateDelayMillis(oo0OoOO.OooO0OO()).build();
        }
    }

    public static final class OooO0OO {
        public long OooO00o;
        public int OooO0O0;
        public long OooO0OO;
        public int OooO0Oo;
        public float OooO0o;
        public long OooO0o0;
        public long OooO0oO;

        public OooO0OO(long j) {
            OooO0Oo(j);
            this.OooO0O0 = Oo0OoOO.OooOO0;
            this.OooO0OO = Long.MAX_VALUE;
            this.OooO0Oo = Integer.MAX_VALUE;
            this.OooO0o0 = -1L;
            this.OooO0o = 0.0f;
            this.OooO0oO = 0L;
        }

        @InterfaceC1485da
        public OooO0OO OooO(int i) {
            C1827ih.OooO0OO(i == 104 || i == 102 || i == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i));
            this.OooO0O0 = i;
            return this;
        }

        @InterfaceC1485da
        public Oo0OoOO OooO00o() {
            C1827ih.OooOOOO((this.OooO00o == Long.MAX_VALUE && this.OooO0o0 == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j = this.OooO00o;
            return new Oo0OoOO(j, this.OooO0O0, this.OooO0OO, this.OooO0Oo, Math.min(this.OooO0o0, j), this.OooO0o, this.OooO0oO);
        }

        @InterfaceC1485da
        public OooO0OO OooO0O0() {
            this.OooO0o0 = -1L;
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0OO(@InterfaceC4663ooOoOooO(from = 1) long j) {
            this.OooO0OO = C1827ih.OooO0oo(j, 1L, Long.MAX_VALUE, "durationMillis");
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0Oo(@InterfaceC4663ooOoOooO(from = 0) long j) {
            this.OooO00o = C1827ih.OooO0oo(j, 0L, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0o(@InterfaceC4663ooOoOooO(from = 1, to = 2147483647L) int i) {
            this.OooO0Oo = C1827ih.OooO0oO(i, 1, Integer.MAX_VALUE, "maxUpdates");
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0o0(@InterfaceC4663ooOoOooO(from = 0) long j) {
            this.OooO0oO = j;
            this.OooO0oO = C1827ih.OooO0oo(j, 0L, Long.MAX_VALUE, "maxUpdateDelayMillis");
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0oO(@InterfaceC4054oo000OO(from = 0.0d, to = 3.4028234663852886E38d) float f) {
            this.OooO0o = f;
            this.OooO0o = C1827ih.OooO0o(f, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        @InterfaceC1485da
        public OooO0OO OooO0oo(@InterfaceC4663ooOoOooO(from = 0) long j) {
            this.OooO0o0 = C1827ih.OooO0oo(j, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        public OooO0OO(@InterfaceC1485da Oo0OoOO oo0OoOO) {
            this.OooO00o = oo0OoOO.OooO0O0;
            this.OooO0O0 = oo0OoOO.OooO00o;
            this.OooO0OO = oo0OoOO.OooO0Oo;
            this.OooO0Oo = oo0OoOO.OooO0o0;
            this.OooO0o0 = oo0OoOO.OooO0OO;
            this.OooO0o = oo0OoOO.OooO0o;
            this.OooO0oO = oo0OoOO.OooO0oO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oo0OoOO$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC0855OooO0Oo {
    }

    public Oo0OoOO(long j, int i, long j2, int i2, long j3, float f, long j4) {
        this.OooO0O0 = j;
        this.OooO00o = i;
        this.OooO0OO = j3;
        this.OooO0Oo = j2;
        this.OooO0o0 = i2;
        this.OooO0o = f;
        this.OooO0oO = j4;
    }

    @InterfaceC0711Ka
    @SuppressLint({"NewApi"})
    public LocationRequest OooO(@InterfaceC1485da String str) {
        return Build.VERSION.SDK_INT >= 31 ? OooO0oo() : (LocationRequest) OooO00o.OooO00o(this, str);
    }

    @InterfaceC4663ooOoOooO(from = 1)
    public long OooO00o() {
        return this.OooO0Oo;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public long OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public long OooO0OO() {
        return this.OooO0oO;
    }

    @InterfaceC4663ooOoOooO(from = 1, to = 2147483647L)
    public int OooO0Oo() {
        return this.OooO0o0;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public long OooO0o() {
        long j = this.OooO0OO;
        return j == -1 ? this.OooO0O0 : j;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = 3.4028234663852886E38d)
    public float OooO0o0() {
        return this.OooO0o;
    }

    public int OooO0oO() {
        return this.OooO00o;
    }

    @InterfaceC1300am(31)
    @InterfaceC1485da
    public LocationRequest OooO0oo() {
        return OooO0O0.OooO00o(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Oo0OoOO)) {
            return false;
        }
        Oo0OoOO oo0OoOO = (Oo0OoOO) obj;
        return this.OooO00o == oo0OoOO.OooO00o && this.OooO0O0 == oo0OoOO.OooO0O0 && this.OooO0OO == oo0OoOO.OooO0OO && this.OooO0Oo == oo0OoOO.OooO0Oo && this.OooO0o0 == oo0OoOO.OooO0o0 && Float.compare(oo0OoOO.OooO0o, this.OooO0o) == 0 && this.OooO0oO == oo0OoOO.OooO0oO;
    }

    public int hashCode() {
        int i = this.OooO00o * 31;
        long j = this.OooO0O0;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.OooO0OO;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    @InterfaceC1485da
    public String toString() {
        String str;
        long j;
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.OooO0O0 != Long.MAX_VALUE) {
            sb.append("@");
            Gz.OooO0o0(this.OooO0O0, sb);
            int i = this.OooO00o;
            if (i == 100) {
                str = " HIGH_ACCURACY";
            } else {
                if (i != 102) {
                    if (i == 104) {
                        str = " LOW_POWER";
                    }
                    if (this.OooO0Oo != Long.MAX_VALUE) {
                        sb.append(", duration=");
                        Gz.OooO0o0(this.OooO0Oo, sb);
                    }
                    if (this.OooO0o0 != Integer.MAX_VALUE) {
                        sb.append(", maxUpdates=");
                        sb.append(this.OooO0o0);
                    }
                    j = this.OooO0OO;
                    if (j != -1 && j < this.OooO0O0) {
                        sb.append(", minUpdateInterval=");
                        Gz.OooO0o0(this.OooO0OO, sb);
                    }
                    if (this.OooO0o > 0.0d) {
                        sb.append(", minUpdateDistance=");
                        sb.append(this.OooO0o);
                    }
                    if (this.OooO0oO / 2 > this.OooO0O0) {
                        sb.append(", maxUpdateDelay=");
                        Gz.OooO0o0(this.OooO0oO, sb);
                    }
                    sb.append(']');
                    return sb.toString();
                }
                str = " BALANCED";
            }
        } else {
            str = "PASSIVE";
        }
        sb.append(str);
        if (this.OooO0Oo != Long.MAX_VALUE) {
            sb.append(", duration=");
            Gz.OooO0o0(this.OooO0Oo, sb);
        }
        if (this.OooO0o0 != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.OooO0o0);
        }
        j = this.OooO0OO;
        if (j != -1) {
            sb.append(", minUpdateInterval=");
            Gz.OooO0o0(this.OooO0OO, sb);
        }
        if (this.OooO0o > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.OooO0o);
        }
        if (this.OooO0oO / 2 > this.OooO0O0) {
            sb.append(", maxUpdateDelay=");
            Gz.OooO0o0(this.OooO0oO, sb);
        }
        sb.append(']');
        return sb.toString();
    }
}
