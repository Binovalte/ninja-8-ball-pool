package com.ninja.engine;

import android.annotation.SuppressLint;
import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class OO0O00O {
    public static final long OooO00o = 30000;
    public static final long OooO0O0 = 10000;
    public static final long OooO0OO = 5;
    public static Field OooO0Oo;
    public static Method OooO0o;
    public static Class<?> OooO0o0;
    public static Method OooO0oO;

    @InterfaceC4385oo0ooo("sLocationListeners")
    public static final WeakHashMap<C0837OooOO0o, WeakReference<OooOOO0>> OooO0oo = new WeakHashMap<>();

    @InterfaceC1300am(30)
    public static class OooO extends GnssStatus.Callback {
        public final AbstractC4337oo0oO.OooO00o OooO00o;

        public OooO(AbstractC4337oo0oO.OooO00o oooO00o) {
            C1827ih.OooO0O0(oooO00o != null, "invalid null callback");
            this.OooO00o = oooO00o;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i) {
            this.OooO00o.OooO00o(i);
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            this.OooO00o.OooO0O0(AbstractC4337oo0oO.OooOOO(gnssStatus));
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            this.OooO00o.OooO0OO();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            this.OooO00o.OooO0Oo();
        }
    }

    public static class OooO00o {
        public static Class<?> OooO00o;
        public static Method OooO0O0;

        @SuppressLint({"BanUncheckedReflection"})
        public static boolean OooO00o(LocationManager locationManager, String str, Oo0OoOO oo0OoOO, OO0O oo0o, Looper looper) {
            try {
                if (OooO00o == null) {
                    OooO00o = Class.forName("android.location.LocationRequest");
                }
                if (OooO0O0 == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", OooO00o, LocationListener.class, Looper.class);
                    OooO0O0 = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestOooO = oo0OoOO.OooO(str);
                if (locationRequestOooO != null) {
                    OooO0O0.invoke(locationManager, locationRequestOooO, oo0o, looper);
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }

        @SuppressLint({"BanUncheckedReflection"})
        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public static boolean OooO0O0(LocationManager locationManager, String str, Oo0OoOO oo0OoOO, OooOOO0 oooOOO0) {
            try {
                if (OooO00o == null) {
                    OooO00o = Class.forName("android.location.LocationRequest");
                }
                if (OooO0O0 == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", OooO00o, LocationListener.class, Looper.class);
                    OooO0O0 = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequestOooO = oo0OoOO.OooO(str);
                if (locationRequestOooO != null) {
                    synchronized (OO0O00O.OooO0oo) {
                        OooO0O0.invoke(locationManager, locationRequestOooO, oooOOO0, Looper.getMainLooper());
                        OO0O00O.OooOOo0(locationManager, oooOOO0);
                    }
                    return true;
                }
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
            }
            return false;
        }
    }

    @InterfaceC1300am(24)
    public static class OooO0O0 {
        @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
        public static boolean OooO00o(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(callback);
        }

        @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
        public static boolean OooO0O0(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da GnssMeasurementsEvent.Callback callback, @InterfaceC1485da Handler handler) {
            return locationManager.registerGnssMeasurementsCallback(callback, handler);
        }

        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public static boolean OooO0OO(LocationManager locationManager, Handler handler, Executor executor, AbstractC4337oo0oO.OooO00o oooO00o) {
            C1827ih.OooO00o(handler != null);
            C1714gt<Object, Object> c1714gt = C0835OooO0oO.OooO00o;
            synchronized (c1714gt) {
                try {
                    OooOOO oooOOO = (OooOOO) c1714gt.get(oooO00o);
                    if (oooOOO == null) {
                        oooOOO = new OooOOO(oooO00o);
                    } else {
                        oooOOO.OooOO0();
                    }
                    oooOOO.OooO(executor);
                    if (!locationManager.registerGnssStatusCallback(oooOOO, handler)) {
                        return false;
                    }
                    c1714gt.put(oooO00o, oooOOO);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static void OooO0Oo(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da GnssMeasurementsEvent.Callback callback) {
            locationManager.unregisterGnssMeasurementsCallback(callback);
        }

        public static void OooO0o0(LocationManager locationManager, Object obj) {
            if (obj instanceof OooOOO) {
                ((OooOOO) obj).OooOO0();
            }
            locationManager.unregisterGnssStatusCallback((GnssStatus.Callback) obj);
        }
    }

    @InterfaceC1300am(28)
    public static class OooO0OO {
        public static String OooO00o(LocationManager locationManager) {
            return locationManager.getGnssHardwareModelName();
        }

        public static int OooO0O0(LocationManager locationManager) {
            return locationManager.getGnssYearOfHardware();
        }

        public static boolean OooO0OO(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OO0O00O$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(30)
    public static class C0833OooO0Oo {
        public static Class<?> OooO00o;
        public static Method OooO0O0;

        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public static void OooO00o(LocationManager locationManager, @InterfaceC1485da String str, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da Executor executor, @InterfaceC1485da final InterfaceC3798oOo00oO0<Location> interfaceC3798oOo00oO0) {
            Objects.requireNonNull(interfaceC3798oOo00oO0);
            locationManager.getCurrentLocation(str, cancellationSignal, executor, new Consumer() { // from class: com.ninja.engine.oO0O00O0
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    interfaceC3798oOo00oO0.accept((Location) obj);
                }
            });
        }

        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public static boolean OooO0O0(LocationManager locationManager, Handler handler, Executor executor, AbstractC4337oo0oO.OooO00o oooO00o) {
            C1714gt<Object, Object> c1714gt = C0835OooO0oO.OooO00o;
            synchronized (c1714gt) {
                try {
                    OooO oooO = (OooO) c1714gt.get(oooO00o);
                    if (oooO == null) {
                        oooO = new OooO(oooO00o);
                    }
                    if (!locationManager.registerGnssStatusCallback(executor, oooO)) {
                        return false;
                    }
                    c1714gt.put(oooO00o, oooO);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public static boolean OooO0OO(LocationManager locationManager, String str, Oo0OoOO oo0OoOO, Executor executor, OO0O oo0o) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    if (OooO00o == null) {
                        OooO00o = Class.forName("android.location.LocationRequest");
                    }
                    if (OooO0O0 == null) {
                        Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", OooO00o, Executor.class, LocationListener.class);
                        OooO0O0 = declaredMethod;
                        declaredMethod.setAccessible(true);
                    }
                    LocationRequest locationRequestOooO = oo0OoOO.OooO(str);
                    if (locationRequestOooO != null) {
                        OooO0O0.invoke(locationManager, locationRequestOooO, executor, oo0o);
                        return true;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OO0O00O$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(31)
    public static class C0834OooO0o0 {
        public static boolean OooO00o(LocationManager locationManager, @InterfaceC1485da String str) {
            return locationManager.hasProvider(str);
        }

        @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
        public static boolean OooO0O0(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da Executor executor, @InterfaceC1485da GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(executor, callback);
        }

        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public static void OooO0OO(LocationManager locationManager, @InterfaceC1485da String str, @InterfaceC1485da LocationRequest locationRequest, @InterfaceC1485da Executor executor, @InterfaceC1485da LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OO0O00O$OooO0oO, reason: case insensitive filesystem */
    public static class C0835OooO0oO {

        @InterfaceC4385oo0ooo("sGnssStatusListeners")
        public static final C1714gt<Object, Object> OooO00o = new C1714gt<>();

        @InterfaceC4385oo0ooo("sGnssMeasurementListeners")
        public static final C1714gt<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> OooO0O0 = new C1714gt<>();
    }

    /* JADX INFO: renamed from: com.ninja.engine.OO0O00O$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C0836OooO0oo extends GnssMeasurementsEvent.Callback {
        public final GnssMeasurementsEvent.Callback OooO00o;

        @InterfaceC0711Ka
        public volatile Executor OooO0O0;

        public C0836OooO0oo(@InterfaceC1485da GnssMeasurementsEvent.Callback callback, @InterfaceC1485da Executor executor) {
            this.OooO00o = callback;
            this.OooO0O0 = executor;
        }

        public final /* synthetic */ void OooO0OO(Executor executor, GnssMeasurementsEvent gnssMeasurementsEvent) {
            if (this.OooO0O0 != executor) {
                return;
            }
            this.OooO00o.onGnssMeasurementsReceived(gnssMeasurementsEvent);
        }

        public final /* synthetic */ void OooO0Oo(Executor executor, int i) {
            if (this.OooO0O0 != executor) {
                return;
            }
            this.OooO00o.onStatusChanged(i);
        }

        public void OooO0o0() {
            this.OooO0O0 = null;
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(final GnssMeasurementsEvent gnssMeasurementsEvent) {
            final Executor executor = this.OooO0O0;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.ninja.engine.oo0o0O0O
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0OO(executor, gnssMeasurementsEvent);
                }
            });
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(final int i) {
            final Executor executor = this.OooO0O0;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.ninja.engine.Oo0o0OO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0Oo(executor, i);
                }
            });
        }
    }

    public static class OooOO0 implements GpsStatus.Listener {
        public final LocationManager OooO00o;
        public final AbstractC4337oo0oO.OooO00o OooO0O0;

        @InterfaceC0711Ka
        public volatile Executor OooO0OO;

        public OooOO0(LocationManager locationManager, AbstractC4337oo0oO.OooO00o oooO00o) {
            C1827ih.OooO0O0(oooO00o != null, "invalid null callback");
            this.OooO00o = locationManager;
            this.OooO0O0 = oooO00o;
        }

        public void OooO(Executor executor) {
            C1827ih.OooOOO(this.OooO0OO == null);
            this.OooO0OO = executor;
        }

        public final /* synthetic */ void OooO0o(Executor executor) {
            if (this.OooO0OO != executor) {
                return;
            }
            this.OooO0O0.OooO0Oo();
        }

        public final /* synthetic */ void OooO0o0(Executor executor) {
            if (this.OooO0OO != executor) {
                return;
            }
            this.OooO0O0.OooO0OO();
        }

        public final /* synthetic */ void OooO0oO(Executor executor, int i) {
            if (this.OooO0OO != executor) {
                return;
            }
            this.OooO0O0.OooO00o(i);
        }

        public final /* synthetic */ void OooO0oo(Executor executor, AbstractC4337oo0oO abstractC4337oo0oO) {
            if (this.OooO0OO != executor) {
                return;
            }
            this.OooO0O0.OooO0O0(abstractC4337oo0oO);
        }

        public void OooOO0() {
            this.OooO0OO = null;
        }

        @Override // android.location.GpsStatus.Listener
        @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
        public void onGpsStatusChanged(int i) {
            Runnable runnable;
            Runnable runnable2;
            GpsStatus gpsStatus;
            final Executor executor = this.OooO0OO;
            if (executor == null) {
                return;
            }
            if (i == 1) {
                runnable = new Runnable() { // from class: com.ninja.engine.oO0O0OO0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.OooO0o0(executor);
                    }
                };
            } else {
                if (i != 2) {
                    if (i == 3) {
                        GpsStatus gpsStatus2 = this.OooO00o.getGpsStatus(null);
                        if (gpsStatus2 == null) {
                            return;
                        }
                        final int timeToFirstFix = gpsStatus2.getTimeToFirstFix();
                        runnable2 = new Runnable() { // from class: com.ninja.engine.OO0Oo
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.OooOOoo.OooO0oO(executor, timeToFirstFix);
                            }
                        };
                    } else {
                        if (i != 4 || (gpsStatus = this.OooO00o.getGpsStatus(null)) == null) {
                            return;
                        }
                        final AbstractC4337oo0oO abstractC4337oo0oOOooOOOO = AbstractC4337oo0oO.OooOOOO(gpsStatus);
                        runnable2 = new Runnable() { // from class: com.ninja.engine.OO0OO0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.OooOOoo.OooO0oo(executor, abstractC4337oo0oOOooOOOO);
                            }
                        };
                    }
                    executor.execute(runnable2);
                    return;
                }
                runnable = new Runnable() { // from class: com.ninja.engine.oO0O0Ooo
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.OooOOoo.OooO0o(executor);
                    }
                };
            }
            executor.execute(runnable);
        }
    }

    public static final class OooOO0O implements Executor {
        public final Handler OooOOoo;

        public OooOO0O(@InterfaceC1485da Handler handler) {
            this.OooOOoo = (Handler) C1827ih.OooOO0o(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@InterfaceC1485da Runnable runnable) {
            if (Looper.myLooper() == this.OooOOoo.getLooper()) {
                runnable.run();
            } else {
                if (this.OooOOoo.post((Runnable) C1827ih.OooOO0o(runnable))) {
                    return;
                }
                throw new RejectedExecutionException(this.OooOOoo + " is shutting down");
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OO0O00O$OooOO0o, reason: case insensitive filesystem */
    public static class C0837OooOO0o {
        public final String OooO00o;
        public final OO0O OooO0O0;

        public C0837OooOO0o(String str, OO0O oo0o) {
            this.OooO00o = (String) C5360vb.OooO0o0(str, "invalid null provider");
            this.OooO0O0 = (OO0O) C5360vb.OooO0o0(oo0o, "invalid null listener");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C0837OooOO0o)) {
                return false;
            }
            C0837OooOO0o c0837OooOO0o = (C0837OooOO0o) obj;
            return this.OooO00o.equals(c0837OooOO0o.OooO00o) && this.OooO0O0.equals(c0837OooOO0o.OooO0O0);
        }

        public int hashCode() {
            return C5360vb.OooO0O0(this.OooO00o, this.OooO0O0);
        }
    }

    @InterfaceC1300am(24)
    public static class OooOOO extends GnssStatus.Callback {
        public final AbstractC4337oo0oO.OooO00o OooO00o;

        @InterfaceC0711Ka
        public volatile Executor OooO0O0;

        public OooOOO(AbstractC4337oo0oO.OooO00o oooO00o) {
            C1827ih.OooO0O0(oooO00o != null, "invalid null callback");
            this.OooO00o = oooO00o;
        }

        public void OooO(Executor executor) {
            C1827ih.OooO0O0(executor != null, "invalid null executor");
            C1827ih.OooOOO(this.OooO0O0 == null);
            this.OooO0O0 = executor;
        }

        public final /* synthetic */ void OooO0o(Executor executor, GnssStatus gnssStatus) {
            if (this.OooO0O0 != executor) {
                return;
            }
            this.OooO00o.OooO0O0(AbstractC4337oo0oO.OooOOO(gnssStatus));
        }

        public final /* synthetic */ void OooO0o0(Executor executor, int i) {
            if (this.OooO0O0 != executor) {
                return;
            }
            this.OooO00o.OooO00o(i);
        }

        public final /* synthetic */ void OooO0oO(Executor executor) {
            if (this.OooO0O0 != executor) {
                return;
            }
            this.OooO00o.OooO0OO();
        }

        public final /* synthetic */ void OooO0oo(Executor executor) {
            if (this.OooO0O0 != executor) {
                return;
            }
            this.OooO00o.OooO0Oo();
        }

        public void OooOO0() {
            this.OooO0O0 = null;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(final int i) {
            final Executor executor = this.OooO0O0;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.ninja.engine.Oo0OOO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0o0(executor, i);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(final GnssStatus gnssStatus) {
            final Executor executor = this.OooO0O0;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.ninja.engine.OO0OOO0
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0o(executor, gnssStatus);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            final Executor executor = this.OooO0O0;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.ninja.engine.oO0OoO0o
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0oO(executor);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            final Executor executor = this.OooO0O0;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: com.ninja.engine.oO0OOo00
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0oo(executor);
                }
            });
        }
    }

    public static class OooOOO0 implements LocationListener {

        @InterfaceC0711Ka
        public volatile C0837OooOO0o OooO00o;
        public final Executor OooO0O0;

        public OooOOO0(@InterfaceC0711Ka C0837OooOO0o c0837OooOO0o, Executor executor) {
            this.OooO00o = c0837OooOO0o;
            this.OooO0O0 = executor;
        }

        public final /* synthetic */ void OooO(Location location) {
            C0837OooOO0o c0837OooOO0o = this.OooO00o;
            if (c0837OooOO0o == null) {
                return;
            }
            c0837OooOO0o.OooO0O0.onLocationChanged(location);
        }

        public C0837OooOO0o OooO0oO() {
            return (C0837OooOO0o) C5360vb.OooO0Oo(this.OooO00o);
        }

        public final /* synthetic */ void OooO0oo(int i) {
            C0837OooOO0o c0837OooOO0o = this.OooO00o;
            if (c0837OooOO0o == null) {
                return;
            }
            c0837OooOO0o.OooO0O0.onFlushComplete(i);
        }

        public final /* synthetic */ void OooOO0(List list) {
            C0837OooOO0o c0837OooOO0o = this.OooO00o;
            if (c0837OooOO0o == null) {
                return;
            }
            c0837OooOO0o.OooO0O0.onLocationChanged((List<Location>) list);
        }

        public final /* synthetic */ void OooOO0O(String str) {
            C0837OooOO0o c0837OooOO0o = this.OooO00o;
            if (c0837OooOO0o == null) {
                return;
            }
            c0837OooOO0o.OooO0O0.onProviderDisabled(str);
        }

        public final /* synthetic */ void OooOO0o(String str) {
            C0837OooOO0o c0837OooOO0o = this.OooO00o;
            if (c0837OooOO0o == null) {
                return;
            }
            c0837OooOO0o.OooO0O0.onProviderEnabled(str);
        }

        public void OooOOO() {
            this.OooO00o = null;
        }

        public final /* synthetic */ void OooOOO0(String str, int i, Bundle bundle) {
            C0837OooOO0o c0837OooOO0o = this.OooO00o;
            if (c0837OooOO0o == null) {
                return;
            }
            c0837OooOO0o.OooO0O0.onStatusChanged(str, i, bundle);
        }

        @Override // android.location.LocationListener
        public void onFlushComplete(final int i) {
            if (this.OooO00o == null) {
                return;
            }
            this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.oO0OO0O0
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO0oo(i);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@InterfaceC1485da final Location location) {
            if (this.OooO00o == null) {
                return;
            }
            this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.OO0OO0O
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooO(location);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(@InterfaceC1485da final String str) {
            if (this.OooO00o == null) {
                return;
            }
            this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.oO0Oo000
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooOO0O(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@InterfaceC1485da final String str) {
            if (this.OooO00o == null) {
                return;
            }
            this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.OO0OO00
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooOO0o(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(final String str, final int i, final Bundle bundle) {
            if (this.OooO00o == null) {
                return;
            }
            this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.oO0Oo0oO
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooOOO0(str, i, bundle);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@InterfaceC1485da final List<Location> list) {
            if (this.OooO00o == null) {
                return;
            }
            this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.oO0Oo00o
                @Override // java.lang.Runnable
                public final void run() {
                    this.OooOOoo.OooOO0(list);
                }
            });
        }
    }

    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void OooO0OO(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da String str, @InterfaceC0711Ka CancellationSignal cancellationSignal, @InterfaceC1485da Executor executor, @InterfaceC1485da final InterfaceC3798oOo00oO0<Location> interfaceC3798oOo00oO0) {
        if (Build.VERSION.SDK_INT >= 30) {
            C0833OooO0Oo.OooO00o(locationManager, str, cancellationSignal, executor, interfaceC3798oOo00oO0);
            return;
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        final Location lastKnownLocation = locationManager.getLastKnownLocation(str);
        if (lastKnownLocation != null && SystemClock.elapsedRealtime() - Oo00oOo.OooO0OO(lastKnownLocation) < 10000) {
            executor.execute(new Runnable() { // from class: com.ninja.engine.OO0O000
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC3798oOo00oO0.accept(lastKnownLocation);
                }
            });
            return;
        }
        final OooO0o oooO0o = new OooO0o(locationManager, executor, interfaceC3798oOo00oO0);
        locationManager.requestLocationUpdates(str, 0L, 0.0f, oooO0o, Looper.getMainLooper());
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: com.ninja.engine.oO0O0000
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    oooO0o.OooO0OO();
                }
            });
        }
        oooO0o.OooO0oO(OooO00o);
    }

    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    @Deprecated
    public static void OooO0Oo(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da String str, @InterfaceC0711Ka C2905o0o00oo0 c2905o0o00oo0, @InterfaceC1485da Executor executor, @InterfaceC1485da InterfaceC3798oOo00oO0<Location> interfaceC3798oOo00oO0) {
        OooO0OO(locationManager, str, c2905o0o00oo0 != null ? (CancellationSignal) c2905o0o00oo0.OooO0O0() : null, executor, interfaceC3798oOo00oO0);
    }

    public static int OooO0o(@InterfaceC1485da LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO0OO.OooO0O0(locationManager);
        }
        return 0;
    }

    @InterfaceC0711Ka
    public static String OooO0o0(@InterfaceC1485da LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO0OO.OooO00o(locationManager);
        }
        return null;
    }

    public static boolean OooO0oO(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return C0834OooO0o0.OooO00o(locationManager, str);
        }
        if (locationManager.getAllProviders().contains(str)) {
            return true;
        }
        try {
            return locationManager.getProvider(str) != null;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static boolean OooO0oo(@InterfaceC1485da LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO0OO.OooO0OO(locationManager);
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    public static /* synthetic */ Boolean OooOO0(LocationManager locationManager, OooOO0 oooOO0) throws Exception {
        return Boolean.valueOf(locationManager.addGpsStatusListener(oooOO0));
    }

    @InterfaceC1300am(24)
    @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
    public static boolean OooOO0O(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da GnssMeasurementsEvent.Callback callback, @InterfaceC1485da Handler handler) {
        int i = Build.VERSION.SDK_INT;
        if (i > 30) {
            return OooO0O0.OooO0O0(locationManager, callback, handler);
        }
        if (i == 30) {
            return OooOOO0(locationManager, C3847oOoOOOo.OooO00o(handler), callback);
        }
        C1714gt<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> c1714gt = C0835OooO0oO.OooO0O0;
        synchronized (c1714gt) {
            try {
                OooOo0(locationManager, callback);
                if (!OooO0O0.OooO0O0(locationManager, callback, handler)) {
                    return false;
                }
                c1714gt.put(callback, callback);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1300am(24)
    @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
    public static boolean OooOO0o(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da Executor executor, @InterfaceC1485da GnssMeasurementsEvent.Callback callback) {
        int i = Build.VERSION.SDK_INT;
        if (i > 30) {
            return C0834OooO0o0.OooO0O0(locationManager, executor, callback);
        }
        if (i == 30) {
            return OooOOO0(locationManager, executor, callback);
        }
        C1714gt<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> c1714gt = C0835OooO0oO.OooO0O0;
        synchronized (c1714gt) {
            try {
                C0836OooO0oo c0836OooO0oo = new C0836OooO0oo(callback, executor);
                OooOo0(locationManager, callback);
                if (!OooO0O0.OooO00o(locationManager, c0836OooO0oo)) {
                    return false;
                }
                c1714gt.put(callback, c0836OooO0oo);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00cc A[Catch: all -> 0x00a7, TryCatch #7 {all -> 0x00a7, blocks: (B:27:0x0056, B:60:0x00ad, B:61:0x00c3, B:62:0x00c4, B:64:0x00cc, B:66:0x00d4, B:67:0x00da, B:68:0x00db, B:69:0x00e0, B:70:0x00e1, B:71:0x00e7), top: B:79:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d4 A[Catch: all -> 0x00a7, TryCatch #7 {all -> 0x00a7, blocks: (B:27:0x0056, B:60:0x00ad, B:61:0x00c3, B:62:0x00c4, B:64:0x00cc, B:66:0x00d4, B:67:0x00da, B:68:0x00db, B:69:0x00e0, B:70:0x00e1, B:71:0x00e7), top: B:79:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x00db A[Catch: all -> 0x00a7, TryCatch #7 {all -> 0x00a7, blocks: (B:27:0x0056, B:60:0x00ad, B:61:0x00c3, B:62:0x00c4, B:64:0x00cc, B:66:0x00d4, B:67:0x00da, B:68:0x00db, B:69:0x00e0, B:70:0x00e1, B:71:0x00e7), top: B:79:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x00e1 A[Catch: all -> 0x00a7, TryCatch #7 {all -> 0x00a7, blocks: (B:27:0x0056, B:60:0x00ad, B:61:0x00c3, B:62:0x00c4, B:64:0x00cc, B:66:0x00d4, B:67:0x00da, B:68:0x00db, B:69:0x00e0, B:70:0x00e1, B:71:0x00e7), top: B:79:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea A[Catch: all -> 0x002f, TRY_ENTER, TryCatch #10 {all -> 0x002f, blocks: (B:16:0x0021, B:18:0x0029, B:22:0x0035, B:24:0x004c, B:33:0x0079, B:34:0x0080, B:43:0x008d, B:44:0x0094, B:73:0x00ea, B:74:0x00f1, B:25:0x0050, B:75:0x00f2, B:76:0x0108, B:21:0x0032), top: B:80:0x0021 }] */
    @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
    public static boolean OooOOO(final LocationManager locationManager, Handler handler, Executor executor, AbstractC4337oo0oO.OooO00o oooO00o) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            return C0833OooO0Oo.OooO0O0(locationManager, handler, executor, oooO00o);
        }
        if (i >= 24) {
            return OooO0O0.OooO0OO(locationManager, handler, executor, oooO00o);
        }
        boolean z = false;
        C1827ih.OooO00o(handler != null);
        C1714gt<Object, Object> c1714gt = C0835OooO0oO.OooO00o;
        synchronized (c1714gt) {
            try {
                final OooOO0 oooOO0 = (OooOO0) c1714gt.get(oooO00o);
                if (oooOO0 == null) {
                    oooOO0 = new OooOO0(locationManager, oooO00o);
                } else {
                    oooOO0.OooOO0();
                }
                oooOO0.OooO(executor);
                FutureTask futureTask = new FutureTask(new Callable() { // from class: com.ninja.engine.oO0O000O
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return OO0O00O.OooOO0(locationManager, oooOO0);
                    }
                });
                if (Looper.myLooper() == handler.getLooper()) {
                    futureTask.run();
                } else if (!handler.post(futureTask)) {
                    throw new IllegalStateException(handler + " is shutting down");
                }
                try {
                    try {
                        long nanos = TimeUnit.SECONDS.toNanos(5L);
                        long jNanoTime = System.nanoTime() + nanos;
                        boolean z2 = false;
                        while (((Boolean) futureTask.get(nanos, TimeUnit.NANOSECONDS)).booleanValue()) {
                            try {
                                try {
                                    C0835OooO0oO.OooO00o.put(oooO00o, oooOO0);
                                    if (z2) {
                                        Thread.currentThread().interrupt();
                                    }
                                    return true;
                                } catch (ExecutionException e) {
                                    e = e;
                                    if (!(e.getCause() instanceof RuntimeException)) {
                                        throw ((RuntimeException) e.getCause());
                                    }
                                    if (e.getCause() instanceof Error) {
                                        throw ((Error) e.getCause());
                                    }
                                    throw new IllegalStateException(e);
                                } catch (TimeoutException e2) {
                                    e = e2;
                                    throw new IllegalStateException(handler + " appears to be blocked, please run registerGnssStatusCallback() directly on a Looper thread or ensure the main Looper is not blocked by this thread", e);
                                } catch (Throwable th) {
                                    th = th;
                                    z = true;
                                    if (z) {
                                        Thread.currentThread().interrupt();
                                    }
                                    throw th;
                                }
                            } catch (InterruptedException unused) {
                                nanos = jNanoTime - System.nanoTime();
                                z2 = true;
                            } catch (ExecutionException e3) {
                                e = e3;
                                if (!(e.getCause() instanceof RuntimeException)) {
                                    throw ((RuntimeException) e.getCause());
                                }
                                if (e.getCause() instanceof Error) {
                                    throw ((Error) e.getCause());
                                }
                                throw new IllegalStateException(e);
                            } catch (TimeoutException e4) {
                                e = e4;
                                throw new IllegalStateException(handler + " appears to be blocked, please run registerGnssStatusCallback() directly on a Looper thread or ensure the main Looper is not blocked by this thread", e);
                            } catch (Throwable th2) {
                                th = th2;
                                z = z2;
                                if (z) {
                                    Thread.currentThread().interrupt();
                                }
                                throw th;
                            }
                        }
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                        return false;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (ExecutionException e5) {
                    e = e5;
                } catch (TimeoutException e6) {
                    e = e6;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @InterfaceC1300am(30)
    public static boolean OooOOO0(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da Executor executor, @InterfaceC1485da GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT != 30) {
            throw new IllegalStateException();
        }
        try {
            if (OooO0o0 == null) {
                OooO0o0 = Class.forName("android.location.GnssRequest$Builder");
            }
            if (OooO0o == null) {
                Method declaredMethod = OooO0o0.getDeclaredMethod("build", null);
                OooO0o = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (OooO0oO == null) {
                Method declaredMethod2 = LocationManager.class.getDeclaredMethod("registerGnssMeasurementsCallback", Class.forName("android.location.GnssRequest"), Executor.class, OO0O00.OooO00o());
                OooO0oO = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
            Object objInvoke = OooO0oO.invoke(locationManager, OooO0o.invoke(OooO0o0.getDeclaredConstructor(null).newInstance(null), null), executor, callback);
            return objInvoke != null && ((Boolean) objInvoke).booleanValue();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
    public static boolean OooOOOO(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da AbstractC4337oo0oO.OooO00o oooO00o, @InterfaceC1485da Handler handler) {
        return Build.VERSION.SDK_INT >= 30 ? OooOOOo(locationManager, C3847oOoOOOo.OooO00o(handler), oooO00o) : OooOOOo(locationManager, new OooOO0O(handler), oooO00o);
    }

    @InterfaceC1635fm("android.permission.ACCESS_FINE_LOCATION")
    public static boolean OooOOOo(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da Executor executor, @InterfaceC1485da AbstractC4337oo0oO.OooO00o oooO00o) {
        if (Build.VERSION.SDK_INT >= 30) {
            return OooOOO(locationManager, null, executor, oooO00o);
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return OooOOO(locationManager, new Handler(looperMyLooper), executor, oooO00o);
    }

    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void OooOOo(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da OO0O oo0o) {
        WeakHashMap<C0837OooOO0o, WeakReference<OooOOO0>> weakHashMap = OooO0oo;
        synchronized (weakHashMap) {
            try {
                Iterator<WeakReference<OooOOO0>> it = weakHashMap.values().iterator();
                ArrayList arrayList = null;
                while (it.hasNext()) {
                    OooOOO0 oooOOO0 = it.next().get();
                    if (oooOOO0 != null) {
                        C0837OooOO0o c0837OooOO0oOooO0oO = oooOOO0.OooO0oO();
                        if (c0837OooOO0oOooO0oO.OooO0O0 == oo0o) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(c0837OooOO0oOooO0oO);
                            oooOOO0.OooOOO();
                            locationManager.removeUpdates(oooOOO0);
                        }
                    }
                }
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        OooO0oo.remove((C0837OooOO0o) it2.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        locationManager.removeUpdates(oo0o);
    }

    @InterfaceC4385oo0ooo("sLocationListeners")
    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void OooOOo0(LocationManager locationManager, OooOOO0 oooOOO0) {
        WeakReference<OooOOO0> weakReferencePut = OooO0oo.put(oooOOO0.OooO0oO(), new WeakReference<>(oooOOO0));
        OooOOO0 oooOOO1 = weakReferencePut != null ? weakReferencePut.get() : null;
        if (oooOOO1 != null) {
            oooOOO1.OooOOO();
            locationManager.removeUpdates(oooOOO1);
        }
    }

    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void OooOOoo(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da String str, @InterfaceC1485da Oo0OoOO oo0OoOO, @InterfaceC1485da OO0O oo0o, @InterfaceC1485da Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            C0834OooO0o0.OooO0OO(locationManager, str, oo0OoOO.OooO0oo(), C3847oOoOOOo.OooO00o(new Handler(looper)), oo0o);
        } else {
            if (OooO00o.OooO00o(locationManager, str, oo0OoOO, oo0o, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, oo0OoOO.OooO0O0(), oo0OoOO.OooO0o0(), oo0o, looper);
        }
    }

    @InterfaceC1300am(24)
    public static void OooOo0(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            OooO0O0.OooO0Oo(locationManager, callback);
            return;
        }
        C1714gt<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> c1714gt = C0835OooO0oO.OooO0O0;
        synchronized (c1714gt) {
            try {
                GnssMeasurementsEvent.Callback callbackOooO00o = OO0O0.OooO00o(c1714gt.remove(callback));
                if (callbackOooO00o != null) {
                    if (callbackOooO00o instanceof C0836OooO0oo) {
                        ((C0836OooO0oo) callbackOooO00o).OooO0o0();
                    }
                    OooO0O0.OooO0Oo(locationManager, callbackOooO00o);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
    public static void OooOo00(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da String str, @InterfaceC1485da Oo0OoOO oo0OoOO, @InterfaceC1485da Executor executor, @InterfaceC1485da OO0O oo0o) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            C0834OooO0o0.OooO0OO(locationManager, str, oo0OoOO.OooO0oo(), executor, oo0o);
            return;
        }
        if (i < 30 || !C0833OooO0Oo.OooO0OO(locationManager, str, oo0OoOO, executor, oo0o)) {
            OooOOO0 oooOOO0 = new OooOOO0(new C0837OooOO0o(str, oo0o), executor);
            if (OooO00o.OooO0O0(locationManager, str, oo0OoOO, oooOOO0)) {
                return;
            }
            synchronized (OooO0oo) {
                locationManager.requestLocationUpdates(str, oo0OoOO.OooO0O0(), oo0OoOO.OooO0o0(), oooOOO0, Looper.getMainLooper());
                OooOOo0(locationManager, oooOOO0);
            }
        }
    }

    public static void OooOo0O(@InterfaceC1485da LocationManager locationManager, @InterfaceC1485da AbstractC4337oo0oO.OooO00o oooO00o) {
        if (Build.VERSION.SDK_INT >= 24) {
            C1714gt<Object, Object> c1714gt = C0835OooO0oO.OooO00o;
            synchronized (c1714gt) {
                try {
                    Object objRemove = c1714gt.remove(oooO00o);
                    if (objRemove != null) {
                        OooO0O0.OooO0o0(locationManager, objRemove);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        C1714gt<Object, Object> c1714gt2 = C0835OooO0oO.OooO00o;
        synchronized (c1714gt2) {
            try {
                OooOO0 oooOO0 = (OooOO0) c1714gt2.remove(oooO00o);
                if (oooOO0 != null) {
                    oooOO0.OooOO0();
                    locationManager.removeGpsStatusListener(oooOO0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final class OooO0o implements LocationListener {
        public final LocationManager OooO00o;
        public final Executor OooO0O0;
        public final Handler OooO0OO = new Handler(Looper.getMainLooper());
        public InterfaceC3798oOo00oO0<Location> OooO0Oo;

        @InterfaceC0711Ka
        public Runnable OooO0o;

        @InterfaceC4385oo0ooo("this")
        public boolean OooO0o0;

        public OooO0o(LocationManager locationManager, Executor executor, InterfaceC3798oOo00oO0<Location> interfaceC3798oOo00oO0) {
            this.OooO00o = locationManager;
            this.OooO0O0 = executor;
            this.OooO0Oo = interfaceC3798oOo00oO0;
        }

        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void OooO0OO() {
            synchronized (this) {
                try {
                    if (this.OooO0o0) {
                        return;
                    }
                    this.OooO0o0 = true;
                    OooO0Oo();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public final void OooO0Oo() {
            this.OooO0Oo = null;
            this.OooO00o.removeUpdates(this);
            Runnable runnable = this.OooO0o;
            if (runnable != null) {
                this.OooO0OO.removeCallbacks(runnable);
                this.OooO0o = null;
            }
        }

        public final /* synthetic */ void OooO0o() {
            this.OooO0o = null;
            onLocationChanged((Location) null);
        }

        @SuppressLint({"MissingPermission"})
        public void OooO0oO(long j) {
            synchronized (this) {
                try {
                    if (this.OooO0o0) {
                        return;
                    }
                    Runnable runnable = new Runnable() { // from class: com.ninja.engine.oO0O00OO
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.OooO0o();
                        }
                    };
                    this.OooO0o = runnable;
                    this.OooO0OO.postDelayed(runnable, j);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void onLocationChanged(@InterfaceC0711Ka final Location location) {
            synchronized (this) {
                try {
                    if (this.OooO0o0) {
                        return;
                    }
                    this.OooO0o0 = true;
                    final InterfaceC3798oOo00oO0<Location> interfaceC3798oOo00oO0 = this.OooO0Oo;
                    this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.OO0o0O
                        @Override // java.lang.Runnable
                        public final void run() {
                            interfaceC3798oOo00oO0.accept(location);
                        }
                    });
                    OooO0Oo();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        @InterfaceC1635fm(anyOf = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})
        public void onProviderDisabled(@InterfaceC1485da String str) {
            onLocationChanged((Location) null);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@InterfaceC1485da String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }
    }
}
