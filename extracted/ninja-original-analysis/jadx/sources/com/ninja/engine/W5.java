package com.ninja.engine;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class W5 {

    @PH
    public static final int OooO0o = 4;
    public static final String OooO0o0 = "MemorySizeCalculator";
    public static final int OooO0oO = 2;
    public final int OooO00o;
    public final int OooO0O0;
    public final Context OooO0OO;
    public final int OooO0Oo;

    public static final class OooO00o {

        @PH
        public static final int OooO = 2;
        public static final int OooOO0;
        public static final float OooOO0O = 0.4f;
        public static final float OooOO0o = 0.33f;
        public static final int OooOOO0 = 4194304;
        public final Context OooO00o;
        public ActivityManager OooO0O0;
        public OooO0OO OooO0OO;
        public float OooO0o0;
        public float OooO0Oo = 2.0f;
        public float OooO0o = 0.4f;
        public float OooO0oO = 0.33f;
        public int OooO0oo = 4194304;

        static {
            OooOO0 = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        public OooO00o(Context context) {
            this.OooO0o0 = OooOO0;
            this.OooO00o = context;
            this.OooO0O0 = (ActivityManager) context.getSystemService(androidx.appcompat.widget.OooO0O0.OooOOo);
            this.OooO0OO = new OooO0O0(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT < 26 || !W5.OooO0o0(this.OooO0O0)) {
                return;
            }
            this.OooO0o0 = 0.0f;
        }

        public W5 OooO00o() {
            return new W5(this);
        }

        @PH
        public OooO00o OooO0O0(ActivityManager activityManager) {
            this.OooO0O0 = activityManager;
            return this;
        }

        public OooO00o OooO0OO(int i) {
            this.OooO0oo = i;
            return this;
        }

        public OooO00o OooO0Oo(float f) {
            C1760hh.OooO0O0(f >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.OooO0o0 = f;
            return this;
        }

        public OooO00o OooO0o(float f) {
            C1760hh.OooO0O0(f >= 0.0f && f <= 1.0f, "Size multiplier must be between 0 and 1");
            this.OooO0o = f;
            return this;
        }

        public OooO00o OooO0o0(float f) {
            C1760hh.OooO0O0(f >= 0.0f && f <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.OooO0oO = f;
            return this;
        }

        public OooO00o OooO0oO(float f) {
            C1760hh.OooO0O0(f >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.OooO0Oo = f;
            return this;
        }

        @PH
        public OooO00o OooO0oo(OooO0OO oooO0OO) {
            this.OooO0OO = oooO0OO;
            return this;
        }
    }

    public static final class OooO0O0 implements OooO0OO {
        public final DisplayMetrics OooO00o;

        public OooO0O0(DisplayMetrics displayMetrics) {
            this.OooO00o = displayMetrics;
        }

        @Override // com.ninja.engine.W5.OooO0OO
        public int OooO00o() {
            return this.OooO00o.heightPixels;
        }

        @Override // com.ninja.engine.W5.OooO0OO
        public int OooO0O0() {
            return this.OooO00o.widthPixels;
        }
    }

    public interface OooO0OO {
        int OooO00o();

        int OooO0O0();
    }

    public W5(OooO00o oooO00o) {
        this.OooO0OO = oooO00o.OooO00o;
        int i = OooO0o0(oooO00o.OooO0O0) ? oooO00o.OooO0oo / 2 : oooO00o.OooO0oo;
        this.OooO0Oo = i;
        int iOooO0OO = OooO0OO(oooO00o.OooO0O0, oooO00o.OooO0o, oooO00o.OooO0oO);
        float fOooO0O0 = oooO00o.OooO0OO.OooO0O0() * oooO00o.OooO0OO.OooO00o() * 4;
        int iRound = Math.round(oooO00o.OooO0o0 * fOooO0O0);
        int iRound2 = Math.round(fOooO0O0 * oooO00o.OooO0Oo);
        int i2 = iOooO0OO - i;
        int i3 = iRound2 + iRound;
        if (i3 <= i2) {
            this.OooO0O0 = iRound2;
            this.OooO00o = iRound;
        } else {
            float f = i2;
            float f2 = oooO00o.OooO0o0;
            float f3 = oooO00o.OooO0Oo;
            float f4 = f / (f2 + f3);
            this.OooO0O0 = Math.round(f3 * f4);
            this.OooO00o = Math.round(f4 * oooO00o.OooO0o0);
        }
        if (Log.isLoggable(OooO0o0, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(OooO0o(this.OooO0O0));
            sb.append(", pool size: ");
            sb.append(OooO0o(this.OooO00o));
            sb.append(", byte array size: ");
            sb.append(OooO0o(i));
            sb.append(", memory class limited? ");
            sb.append(i3 > iOooO0OO);
            sb.append(", max size: ");
            sb.append(OooO0o(iOooO0OO));
            sb.append(", memoryClass: ");
            sb.append(oooO00o.OooO0O0.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(OooO0o0(oooO00o.OooO0O0));
        }
    }

    public static int OooO0OO(ActivityManager activityManager, float f, float f2) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (OooO0o0(activityManager)) {
            f = f2;
        }
        return Math.round(memoryClass * f);
    }

    @TargetApi(19)
    public static boolean OooO0o0(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }

    public int OooO00o() {
        return this.OooO0Oo;
    }

    public int OooO0O0() {
        return this.OooO00o;
    }

    public int OooO0Oo() {
        return this.OooO0O0;
    }

    public final String OooO0o(int i) {
        return Formatter.formatFileSize(this.OooO0OO, i);
    }
}
