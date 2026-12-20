package com.ninja.engine;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: com.ninja.engine.o000Oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2310o000Oo0o {
    public static final String OooO00o = "android.activity.usage_time";
    public static final String OooO0O0 = "android.usage_time_packages";

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO00o */
    public static class OooO00o extends C2310o000Oo0o {
        public final ActivityOptions OooO0OO;

        public OooO00o(ActivityOptions activityOptions) {
            this.OooO0OO = activityOptions;
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        public Rect OooO00o() {
            if (Build.VERSION.SDK_INT < 24) {
                return null;
            }
            return C2311OooO0Oo.OooO00o(this.OooO0OO);
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        public void OooOO0(@InterfaceC1485da PendingIntent pendingIntent) {
            if (Build.VERSION.SDK_INT >= 23) {
                OooO0OO.OooO0OO(this.OooO0OO, pendingIntent);
            }
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        @InterfaceC1485da
        public C2310o000Oo0o OooOO0O(@InterfaceC0711Ka Rect rect) {
            return Build.VERSION.SDK_INT < 24 ? this : new OooO00o(C2311OooO0Oo.OooO0O0(this.OooO0OO, rect));
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        @InterfaceC1485da
        public C2310o000Oo0o OooOO0o(int i) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 34) {
                OooO0o.OooO00o(this.OooO0OO, i);
            } else if (i2 >= 33) {
                C2312OooO0o0.OooO00o(this.OooO0OO, i != 2);
            }
            return this;
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        public Bundle OooOOO() {
            return this.OooO0OO.toBundle();
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        @InterfaceC1485da
        public C2310o000Oo0o OooOOO0(boolean z) {
            return Build.VERSION.SDK_INT < 34 ? this : new OooO00o(OooO0o.OooO0O0(this.OooO0OO, z));
        }

        @Override // com.ninja.engine.C2310o000Oo0o
        public void OooOOOO(@InterfaceC1485da C2310o000Oo0o c2310o000Oo0o) {
            if (c2310o000Oo0o instanceof OooO00o) {
                this.OooO0OO.update(((OooO00o) c2310o000Oo0o).OooO0OO);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO0O0 */
    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static ActivityOptions OooO00o(Activity activity, View view, String str) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, view, str);
        }

        @SafeVarargs
        public static ActivityOptions OooO0O0(Activity activity, Pair<View, String>... pairArr) {
            return ActivityOptions.makeSceneTransitionAnimation(activity, pairArr);
        }

        public static ActivityOptions OooO0OO() {
            return ActivityOptions.makeTaskLaunchBehind();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO0OO */
    @InterfaceC1300am(23)
    public static class OooO0OO {
        public static ActivityOptions OooO00o() {
            return ActivityOptions.makeBasic();
        }

        public static ActivityOptions OooO0O0(View view, int i, int i2, int i3, int i4) {
            return ActivityOptions.makeClipRevealAnimation(view, i, i2, i3, i4);
        }

        public static void OooO0OO(ActivityOptions activityOptions, PendingIntent pendingIntent) {
            activityOptions.requestUsageTimeReport(pendingIntent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C2311OooO0Oo {
        public static Rect OooO00o(ActivityOptions activityOptions) {
            return activityOptions.getLaunchBounds();
        }

        public static ActivityOptions OooO0O0(ActivityOptions activityOptions, Rect rect) {
            return activityOptions.setLaunchBounds(rect);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO0o */
    @InterfaceC1300am(34)
    public static class OooO0o {
        public static ActivityOptions OooO00o(ActivityOptions activityOptions, int i) {
            return activityOptions.setPendingIntentBackgroundActivityStartMode(i);
        }

        public static ActivityOptions OooO0O0(ActivityOptions activityOptions, boolean z) {
            return activityOptions.setShareIdentityEnabled(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C2312OooO0o0 {
        public static void OooO00o(ActivityOptions activityOptions, boolean z) {
            activityOptions.setPendingIntentBackgroundActivityLaunchAllowed(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oo0o$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface InterfaceC2313OooO0oO {
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO(@InterfaceC1485da View view, @InterfaceC1485da Bitmap bitmap, int i, int i2) {
        return new OooO00o(ActivityOptions.makeThumbnailScaleUpAnimation(view, bitmap, i, i2));
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0O0() {
        return Build.VERSION.SDK_INT >= 23 ? new OooO00o(OooO0OO.OooO00o()) : new C2310o000Oo0o();
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0OO(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        return Build.VERSION.SDK_INT >= 23 ? new OooO00o(OooO0OO.OooO0O0(view, i, i2, i3, i4)) : new C2310o000Oo0o();
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0Oo(@InterfaceC1485da Context context, int i, int i2) {
        return new OooO00o(ActivityOptions.makeCustomAnimation(context, i, i2));
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0o(@InterfaceC1485da Activity activity, @InterfaceC1485da View view, @InterfaceC1485da String str) {
        return new OooO00o(OooO0O0.OooO00o(activity, view, str));
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0o0(@InterfaceC1485da View view, int i, int i2, int i3, int i4) {
        return new OooO00o(ActivityOptions.makeScaleUpAnimation(view, i, i2, i3, i4));
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0oO(@InterfaceC1485da Activity activity, @InterfaceC0711Ka C2060ld<View, String>... c2060ldArr) {
        Pair[] pairArr;
        if (c2060ldArr != null) {
            pairArr = new Pair[c2060ldArr.length];
            for (int i = 0; i < c2060ldArr.length; i++) {
                C2060ld<View, String> c2060ld = c2060ldArr[i];
                pairArr[i] = Pair.create(c2060ld.OooO00o, c2060ld.OooO0O0);
            }
        } else {
            pairArr = null;
        }
        return new OooO00o(OooO0O0.OooO0O0(activity, pairArr));
    }

    @InterfaceC1485da
    public static C2310o000Oo0o OooO0oo() {
        return new OooO00o(OooO0O0.OooO0OO());
    }

    @InterfaceC0711Ka
    public Rect OooO00o() {
        return null;
    }

    @InterfaceC0711Ka
    public Bundle OooOOO() {
        return null;
    }

    public void OooOO0(@InterfaceC1485da PendingIntent pendingIntent) {
    }

    @InterfaceC1485da
    public C2310o000Oo0o OooOO0O(@InterfaceC0711Ka Rect rect) {
        return this;
    }

    @InterfaceC1485da
    public C2310o000Oo0o OooOO0o(int i) {
        return this;
    }

    @InterfaceC1485da
    public C2310o000Oo0o OooOOO0(boolean z) {
        return this;
    }

    public void OooOOOO(@InterfaceC1485da C2310o000Oo0o c2310o000Oo0o) {
    }
}
