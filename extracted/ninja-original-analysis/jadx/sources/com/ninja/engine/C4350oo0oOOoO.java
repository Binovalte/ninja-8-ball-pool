package com.ninja.engine;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oo0oOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4350oo0oOOoO {
    public static final int OooO = 7;
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 3;
    public static final int OooO0oO = 5;
    public static final int OooO0oo = 6;
    public static final int OooOO0 = 8;
    public static final int OooOO0O = 8;
    public static final int OooOO0o = 1;
    public static final int OooOOO = 4;
    public static final int OooOOO0 = 2;
    public static final int OooOOOO = 8;
    public static final int OooOOOo = 16;
    public static final int OooOOo = 64;
    public static final int OooOOo0 = 32;
    public static final int OooOOoo = 128;
    public static final int OooOo0 = 511;
    public static final int OooOo00 = 256;
    public final OooO0O0 OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oo0oOOoO$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o extends OooO0O0 {
        public static final int OooO0o = 500000;
        public static final int OooO0o0 = 1000000;
        public static HandlerThread OooO0oO;
        public static Handler OooO0oo;
        public int OooO00o;
        public SparseIntArray[] OooO0O0 = new SparseIntArray[9];
        public final ArrayList<WeakReference<Activity>> OooO0OO = new ArrayList<>();
        public Window.OnFrameMetricsAvailableListener OooO0Oo = new WindowOnFrameMetricsAvailableListenerC0136OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.oo0oOOoO$OooO00o$OooO00o, reason: collision with other inner class name */
        public class WindowOnFrameMetricsAvailableListenerC0136OooO00o implements Window.OnFrameMetricsAvailableListener {
            public WindowOnFrameMetricsAvailableListenerC0136OooO00o() {
            }

            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                OooO00o oooO00o = OooO00o.this;
                if ((oooO00o.OooO00o & 1) != 0) {
                    oooO00o.OooO0o(oooO00o.OooO0O0[0], frameMetrics.getMetric(8));
                }
                OooO00o oooO00o2 = OooO00o.this;
                if ((oooO00o2.OooO00o & 2) != 0) {
                    oooO00o2.OooO0o(oooO00o2.OooO0O0[1], frameMetrics.getMetric(1));
                }
                OooO00o oooO00o3 = OooO00o.this;
                if ((oooO00o3.OooO00o & 4) != 0) {
                    oooO00o3.OooO0o(oooO00o3.OooO0O0[2], frameMetrics.getMetric(3));
                }
                OooO00o oooO00o4 = OooO00o.this;
                if ((oooO00o4.OooO00o & 8) != 0) {
                    oooO00o4.OooO0o(oooO00o4.OooO0O0[3], frameMetrics.getMetric(4));
                }
                OooO00o oooO00o5 = OooO00o.this;
                if ((oooO00o5.OooO00o & 16) != 0) {
                    oooO00o5.OooO0o(oooO00o5.OooO0O0[4], frameMetrics.getMetric(5));
                }
                OooO00o oooO00o6 = OooO00o.this;
                if ((oooO00o6.OooO00o & 64) != 0) {
                    oooO00o6.OooO0o(oooO00o6.OooO0O0[6], frameMetrics.getMetric(7));
                }
                OooO00o oooO00o7 = OooO00o.this;
                if ((oooO00o7.OooO00o & 32) != 0) {
                    oooO00o7.OooO0o(oooO00o7.OooO0O0[5], frameMetrics.getMetric(6));
                }
                OooO00o oooO00o8 = OooO00o.this;
                if ((oooO00o8.OooO00o & 128) != 0) {
                    oooO00o8.OooO0o(oooO00o8.OooO0O0[7], frameMetrics.getMetric(0));
                }
                OooO00o oooO00o9 = OooO00o.this;
                if ((oooO00o9.OooO00o & 256) != 0) {
                    oooO00o9.OooO0o(oooO00o9.OooO0O0[8], frameMetrics.getMetric(2));
                }
            }
        }

        public OooO00o(int i) {
            this.OooO00o = i;
        }

        @Override // com.ninja.engine.C4350oo0oOOoO.OooO0O0
        public void OooO00o(Activity activity) {
            if (OooO0oO == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                OooO0oO = handlerThread;
                handlerThread.start();
                OooO0oo = new Handler(OooO0oO.getLooper());
            }
            for (int i = 0; i <= 8; i++) {
                SparseIntArray[] sparseIntArrayArr = this.OooO0O0;
                if (sparseIntArrayArr[i] == null && (this.OooO00o & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.OooO0Oo, OooO0oo);
            this.OooO0OO.add(new WeakReference<>(activity));
        }

        @Override // com.ninja.engine.C4350oo0oOOoO.OooO0O0
        public SparseIntArray[] OooO0O0() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.C4350oo0oOOoO.OooO0O0
        public SparseIntArray[] OooO0OO(Activity activity) {
            for (WeakReference<Activity> weakReference : this.OooO0OO) {
                if (weakReference.get() == activity) {
                    this.OooO0OO.remove(weakReference);
                    break;
                }
            }
            activity.getWindow().removeOnFrameMetricsAvailableListener(this.OooO0Oo);
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.C4350oo0oOOoO.OooO0O0
        public SparseIntArray[] OooO0Oo() {
            SparseIntArray[] sparseIntArrayArr = this.OooO0O0;
            this.OooO0O0 = new SparseIntArray[9];
            return sparseIntArrayArr;
        }

        public void OooO0o(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / C3827oOoOO00o.OooO0o0);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }

        @Override // com.ninja.engine.C4350oo0oOOoO.OooO0O0
        public SparseIntArray[] OooO0o0() {
            for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
                WeakReference<Activity> weakReference = this.OooO0OO.get(size);
                Activity activity = weakReference.get();
                if (weakReference.get() != null) {
                    activity.getWindow().removeOnFrameMetricsAvailableListener(this.OooO0Oo);
                    this.OooO0OO.remove(size);
                }
            }
            return this.OooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0oOOoO$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    public C4350oo0oOOoO() {
        this(1);
    }

    public void OooO00o(@InterfaceC1485da Activity activity) {
        this.OooO00o.OooO00o(activity);
    }

    @InterfaceC0711Ka
    public SparseIntArray[] OooO0O0() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC0711Ka
    public SparseIntArray[] OooO0OO(@InterfaceC1485da Activity activity) {
        return this.OooO00o.OooO0OO(activity);
    }

    @InterfaceC0711Ka
    public SparseIntArray[] OooO0Oo() {
        return this.OooO00o.OooO0Oo();
    }

    @InterfaceC0711Ka
    public SparseIntArray[] OooO0o0() {
        return this.OooO00o.OooO0o0();
    }

    public C4350oo0oOOoO(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.OooO00o = new OooO00o(i);
        } else {
            this.OooO00o = new OooO0O0();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0oOOoO$OooO0O0 */
    public static class OooO0O0 {
        public SparseIntArray[] OooO0O0() {
            return null;
        }

        public SparseIntArray[] OooO0OO(Activity activity) {
            return null;
        }

        public SparseIntArray[] OooO0Oo() {
            return null;
        }

        public SparseIntArray[] OooO0o0() {
            return null;
        }

        public void OooO00o(Activity activity) {
        }
    }
}
