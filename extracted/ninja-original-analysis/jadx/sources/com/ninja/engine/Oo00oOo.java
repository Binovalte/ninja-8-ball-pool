package com.ninja.engine;

import android.annotation.SuppressLint;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class Oo00oOo {

    @InterfaceC0711Ka
    public static Integer OooO = null;
    public static final String OooO00o = "mockLocation";
    public static final String OooO0O0 = "verticalAccuracy";
    public static final String OooO0OO = "speedAccuracy";
    public static final String OooO0Oo = "bearingAccuracy";
    public static final String OooO0o = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";
    public static final String OooO0o0 = "androidx.core.location.extra.MSL_ALTITUDE";

    @InterfaceC0711Ka
    public static Method OooO0oO;

    @InterfaceC0711Ka
    public static Field OooO0oo;

    @InterfaceC0711Ka
    public static Integer OooOO0;

    @InterfaceC0711Ka
    public static Integer OooOO0O;

    @InterfaceC1300am(26)
    public static class OooO00o {
        public static void OooO(Location location) {
            try {
                Oo00oOo.OooO0o0().setByte(location, (byte) (Oo00oOo.OooO0o0().getByte(location) & (~Oo00oOo.OooO0oo())));
            } catch (IllegalAccessException | NoSuchFieldException e) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e);
                throw illegalAccessError;
            }
        }

        public static float OooO00o(Location location) {
            return location.getBearingAccuracyDegrees();
        }

        public static float OooO0O0(Location location) {
            return location.getSpeedAccuracyMetersPerSecond();
        }

        public static float OooO0OO(Location location) {
            return location.getVerticalAccuracyMeters();
        }

        public static boolean OooO0Oo(Location location) {
            return location.hasBearingAccuracy();
        }

        public static boolean OooO0o(Location location) {
            return location.hasVerticalAccuracy();
        }

        public static boolean OooO0o0(Location location) {
            return location.hasSpeedAccuracy();
        }

        public static void OooO0oO(Location location) {
            try {
                Oo00oOo.OooO0o0().setByte(location, (byte) (Oo00oOo.OooO0o0().getByte(location) & (~Oo00oOo.OooO0o())));
            } catch (IllegalAccessException e) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e);
                throw illegalAccessError;
            } catch (NoSuchFieldException e2) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e2);
                throw noSuchFieldError;
            }
        }

        public static void OooO0oo(Location location) {
            try {
                Oo00oOo.OooO0o0().setByte(location, (byte) (Oo00oOo.OooO0o0().getByte(location) & (~Oo00oOo.OooO0oO())));
            } catch (IllegalAccessException e) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e);
                throw illegalAccessError;
            } catch (NoSuchFieldException e2) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e2);
                throw noSuchFieldError;
            }
        }

        public static void OooOO0(Location location, float f) {
            location.setBearingAccuracyDegrees(f);
        }

        public static void OooOO0O(Location location, float f) {
            location.setSpeedAccuracyMetersPerSecond(f);
        }

        public static void OooOO0o(Location location, float f) {
            location.setVerticalAccuracyMeters(f);
        }
    }

    @InterfaceC1300am(28)
    public static class OooO0O0 {
        public static void OooO00o(Location location) {
            if (location.hasBearingAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasSpeedAccuracy) {
                    location.setBearingAccuracyDegrees(speedAccuracyMetersPerSecond);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        public static void OooO0O0(Location location) {
            if (location.hasSpeedAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        public static void OooO0OO(Location location) {
            if (location.hasVerticalAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasSpeedAccuracy) {
                    location.setSpeedAccuracyMetersPerSecond(speedAccuracyMetersPerSecond);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }
    }

    @InterfaceC1300am(29)
    public static class OooO0OO {
        public static void OooO00o(Location location) {
            if (location.hasBearingAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                OooO0O0.OooO00o(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        public static void OooO0O0(Location location) {
            if (location.hasSpeedAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                OooO0O0.OooO0O0(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        public static void OooO0OO(Location location) {
            if (location.hasVerticalAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                OooO0O0.OooO0OO(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oo00oOo$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(31)
    public static class C0853OooO0Oo {
        public static boolean OooO00o(Location location) {
            return location.isMock();
        }
    }

    @InterfaceC1300am(34)
    public static class OooO0o {
        public static float OooO00o(Location location) {
            return location.getMslAltitudeAccuracyMeters();
        }

        public static double OooO0O0(Location location) {
            return location.getMslAltitudeMeters();
        }

        public static boolean OooO0OO(Location location) {
            return location.hasMslAltitude();
        }

        public static boolean OooO0Oo(Location location) {
            return location.hasMslAltitudeAccuracy();
        }

        public static void OooO0o(Location location) {
            location.removeMslAltitudeAccuracy();
        }

        public static void OooO0o0(Location location) {
            location.removeMslAltitude();
        }

        public static void OooO0oO(Location location, float f) {
            location.setMslAltitudeAccuracyMeters(f);
        }

        public static void OooO0oo(Location location, double d) {
            location.setMslAltitudeMeters(d);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Oo00oOo$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C0854OooO0o0 {
        public static void OooO00o(Location location) {
            location.removeBearingAccuracy();
        }

        public static void OooO0O0(Location location) {
            location.removeSpeedAccuracy();
        }

        public static void OooO0OO(Location location) {
            location.removeVerticalAccuracy();
        }
    }

    @InterfaceC4054oo000OO(from = 0.0d)
    public static float OooO(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0o.OooO00o(location) : OooOO0O(location).getFloat(OooO0o);
    }

    public static boolean OooO00o(@InterfaceC1485da Location location, String str) {
        Bundle extras = location.getExtras();
        return extras != null && extras.containsKey(str);
    }

    public static float OooO0O0(@InterfaceC1485da Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO00o.OooO00o(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat(OooO0Oo, 0.0f);
    }

    public static long OooO0OO(@InterfaceC1485da Location location) {
        return TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos());
    }

    @InterfaceC0698Jl(expression = "location.getElapsedRealtimeNanos()")
    @Deprecated
    public static long OooO0Oo(@InterfaceC1485da Location location) {
        return location.getElapsedRealtimeNanos();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int OooO0o() throws IllegalAccessException, NoSuchFieldException {
        if (OooOO0 == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
            declaredField.setAccessible(true);
            OooOO0 = Integer.valueOf(declaredField.getInt(null));
        }
        return OooOO0.intValue();
    }

    @SuppressLint({"BlockedPrivateApi"})
    public static Field OooO0o0() throws NoSuchFieldException {
        if (OooO0oo == null) {
            Field declaredField = Location.class.getDeclaredField("mFieldsMask");
            OooO0oo = declaredField;
            declaredField.setAccessible(true);
        }
        return OooO0oo;
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int OooO0oO() throws IllegalAccessException, NoSuchFieldException {
        if (OooO == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
            declaredField.setAccessible(true);
            OooO = Integer.valueOf(declaredField.getInt(null));
        }
        return OooO.intValue();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int OooO0oo() throws IllegalAccessException, NoSuchFieldException {
        if (OooOO0O == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
            declaredField.setAccessible(true);
            OooOO0O = Integer.valueOf(declaredField.getInt(null));
        }
        return OooOO0O.intValue();
    }

    public static double OooOO0(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0o.OooO0O0(location) : OooOO0O(location).getDouble(OooO0o0);
    }

    public static Bundle OooOO0O(@InterfaceC1485da Location location) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            return extras;
        }
        location.setExtras(new Bundle());
        return location.getExtras();
    }

    public static Method OooOO0o() throws NoSuchMethodException {
        if (OooO0oO == null) {
            Method declaredMethod = Location.class.getDeclaredMethod("setIsFromMockProvider", Boolean.TYPE);
            OooO0oO = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return OooO0oO;
    }

    public static float OooOOO(@InterfaceC1485da Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO00o.OooO0OO(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat(OooO0O0, 0.0f);
    }

    public static float OooOOO0(@InterfaceC1485da Location location) {
        if (Build.VERSION.SDK_INT >= 26) {
            return OooO00o.OooO0O0(location);
        }
        Bundle extras = location.getExtras();
        if (extras == null) {
            return 0.0f;
        }
        return extras.getFloat(OooO0OO, 0.0f);
    }

    public static boolean OooOOOO(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 26 ? OooO00o.OooO0Oo(location) : OooO00o(location, OooO0Oo);
    }

    public static boolean OooOOOo(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0o.OooO0OO(location) : OooO00o(location, OooO0o0);
    }

    public static boolean OooOOo(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 26 ? OooO00o.OooO0o0(location) : OooO00o(location, OooO0OO);
    }

    public static boolean OooOOo0(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 34 ? OooO0o.OooO0Oo(location) : OooO00o(location, OooO0o);
    }

    public static boolean OooOOoo(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 26 ? OooO00o.OooO0o(location) : OooO00o(location, OooO0O0);
    }

    public static void OooOo(@InterfaceC1485da Location location) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO0o.OooO0o(location);
        } else {
            OooOo0O(location, OooO0o);
        }
    }

    public static void OooOo0(@InterfaceC1485da Location location) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            C0854OooO0o0.OooO00o(location);
            return;
        }
        if (i >= 29) {
            OooO0OO.OooO00o(location);
            return;
        }
        if (i >= 28) {
            OooO0O0.OooO00o(location);
        } else if (i >= 26) {
            OooO00o.OooO0oO(location);
        } else {
            OooOo0O(location, OooO0Oo);
        }
    }

    public static boolean OooOo00(@InterfaceC1485da Location location) {
        return Build.VERSION.SDK_INT >= 31 ? C0853OooO0Oo.OooO00o(location) : location.isFromMockProvider();
    }

    public static void OooOo0O(@InterfaceC1485da Location location, String str) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            extras.remove(str);
            if (extras.isEmpty()) {
                location.setExtras(null);
            }
        }
    }

    public static void OooOo0o(@InterfaceC1485da Location location) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO0o.OooO0o0(location);
        } else {
            OooOo0O(location, OooO0o0);
        }
    }

    public static void OooOoO(@InterfaceC1485da Location location) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            C0854OooO0o0.OooO0OO(location);
            return;
        }
        if (i >= 29) {
            OooO0OO.OooO0OO(location);
            return;
        }
        if (i >= 28) {
            OooO0O0.OooO0OO(location);
        } else if (i >= 26) {
            OooO00o.OooO(location);
        } else {
            OooOo0O(location, OooO0O0);
        }
    }

    public static void OooOoO0(@InterfaceC1485da Location location) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            C0854OooO0o0.OooO0O0(location);
            return;
        }
        if (i >= 29) {
            OooO0OO.OooO0O0(location);
            return;
        }
        if (i >= 28) {
            OooO0O0.OooO0O0(location);
        } else if (i >= 26) {
            OooO00o.OooO0oo(location);
        } else {
            OooOo0O(location, OooO0OO);
        }
    }

    public static void OooOoOO(@InterfaceC1485da Location location, float f) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO00o.OooOO0(location, f);
        } else {
            OooOO0O(location).putFloat(OooO0Oo, f);
        }
    }

    public static void OooOoo(@InterfaceC1485da Location location, @InterfaceC4054oo000OO(from = 0.0d) float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO0o.OooO0oO(location, f);
        } else {
            OooOO0O(location).putFloat(OooO0o, f);
        }
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void OooOoo0(@InterfaceC1485da Location location, boolean z) {
        try {
            OooOO0o().invoke(location, Boolean.valueOf(z));
        } catch (IllegalAccessException e) {
            IllegalAccessError illegalAccessError = new IllegalAccessError();
            illegalAccessError.initCause(e);
            throw illegalAccessError;
        } catch (NoSuchMethodException e2) {
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError();
            noSuchMethodError.initCause(e2);
            throw noSuchMethodError;
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void OooOooO(@InterfaceC1485da Location location, double d) {
        if (Build.VERSION.SDK_INT >= 34) {
            OooO0o.OooO0oo(location, d);
        } else {
            OooOO0O(location).putDouble(OooO0o0, d);
        }
    }

    public static void OooOooo(@InterfaceC1485da Location location, float f) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO00o.OooOO0O(location, f);
        } else {
            OooOO0O(location).putFloat(OooO0OO, f);
        }
    }

    public static void Oooo000(@InterfaceC1485da Location location, float f) {
        if (Build.VERSION.SDK_INT >= 26) {
            OooO00o.OooOO0o(location, f);
        } else {
            OooOO0O(location).putFloat(OooO0O0, f);
        }
    }
}
