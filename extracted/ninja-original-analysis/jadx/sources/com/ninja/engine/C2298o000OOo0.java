package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.SharedElementCallback;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Display;
import android.view.DragEvent;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o000OOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2298o000OOo0 extends C3284oO0O0oO {
    public static OooOO0 OooO0oO;

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO */
    public interface OooO {
        void onRequestPermissionsResult(int i, @InterfaceC1485da String[] strArr, @InterfaceC1485da int[] iArr);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO00o */
    public class OooO00o implements Runnable {
        public final /* synthetic */ String[] OooOOoo;
        public final /* synthetic */ int OooOo0;
        public final /* synthetic */ Activity OooOo00;

        public OooO00o(String[] strArr, Activity activity, int i) {
            this.OooOOoo = strArr;
            this.OooOo00 = activity;
            this.OooOo0 = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.OooOOoo.length];
            PackageManager packageManager = this.OooOo00.getPackageManager();
            String packageName = this.OooOo00.getPackageName();
            int length = this.OooOOoo.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.OooOOoo[i], packageName);
            }
            ((OooO) this.OooOo00).onRequestPermissionsResult(this.OooOo0, this.OooOOoo, iArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0O0 */
    @InterfaceC1300am(21)
    public static class OooO0O0 {
        public static void OooO00o(Activity activity) {
            activity.finishAfterTransition();
        }

        public static void OooO0O0(Activity activity) {
            activity.postponeEnterTransition();
        }

        public static void OooO0OO(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setEnterSharedElementCallback(sharedElementCallback);
        }

        public static void OooO0Oo(Activity activity, SharedElementCallback sharedElementCallback) {
            activity.setExitSharedElementCallback(sharedElementCallback);
        }

        public static void OooO0o0(Activity activity) {
            activity.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0OO */
    @InterfaceC1300am(22)
    public static class OooO0OO {
        public static Uri OooO00o(Activity activity) {
            return activity.getReferrer();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(23)
    public static class C2299OooO0Oo {
        public static void OooO00o(Object obj) {
            ((SharedElementCallback.OnSharedElementsReadyListener) obj).onSharedElementsReady();
        }

        public static void OooO0O0(Activity activity, String[] strArr, int i) {
            activity.requestPermissions(strArr, i);
        }

        public static boolean OooO0OO(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0o */
    @InterfaceC1300am(30)
    public static class OooO0o {
        public static Display OooO00o(ContextWrapper contextWrapper) {
            return contextWrapper.getDisplay();
        }

        public static void OooO0O0(@InterfaceC1485da Activity activity, @InterfaceC0711Ka OOO00O ooo00o, @InterfaceC0711Ka Bundle bundle) {
            activity.setLocusContext(ooo00o == null ? null : ooo00o.OooO0OO(), bundle);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(28)
    public static class C2300OooO0o0 {
        public static <T> T OooO00o(Activity activity, int i) {
            return (T) activity.requireViewById(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(31)
    public static class C2301OooO0oO {
        public static boolean OooO00o(@InterfaceC1485da Activity activity) {
            return activity.isLaunchedFromBubble();
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static boolean OooO0O0(Activity activity, String str) {
            try {
                return ((Boolean) PackageManager.class.getMethod("shouldShowRequestPermissionRationale", String.class).invoke(activity.getApplication().getPackageManager(), str)).booleanValue();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return activity.shouldShowRequestPermissionRationale(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1300am(32)
    public static class C2302OooO0oo {
        public static boolean OooO00o(Activity activity, String str) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooOO0 */
    public interface OooOO0 {
        boolean OooO00o(@InterfaceC1485da Activity activity, @InterfaceC4663ooOoOooO(from = 0) int i, int i2, @InterfaceC0711Ka Intent intent);

        boolean OooO0O0(@InterfaceC1485da Activity activity, @InterfaceC1485da String[] strArr, @InterfaceC4663ooOoOooO(from = 0) int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooOO0O */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooOO0O {
        void OooO0Oo(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000OOo0$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1300am(21)
    public static class SharedElementCallbackC2303OooOO0o extends SharedElementCallback {
        public final AbstractC1928jr OooO00o;

        public SharedElementCallbackC2303OooOO0o(AbstractC1928jr abstractC1928jr) {
            this.OooO00o = abstractC1928jr;
        }

        @Override // android.app.SharedElementCallback
        public Parcelable onCaptureSharedElementSnapshot(View view, Matrix matrix, RectF rectF) {
            return this.OooO00o.OooO0O0(view, matrix, rectF);
        }

        @Override // android.app.SharedElementCallback
        public View onCreateSnapshotView(Context context, Parcelable parcelable) {
            return this.OooO00o.OooO0OO(context, parcelable);
        }

        @Override // android.app.SharedElementCallback
        public void onMapSharedElements(List<String> list, Map<String, View> map) {
            this.OooO00o.OooO0Oo(list, map);
        }

        @Override // android.app.SharedElementCallback
        public void onRejectSharedElements(List<View> list) {
            this.OooO00o.OooO0o0(list);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementEnd(List<String> list, List<View> list2, List<View> list3) {
            this.OooO00o.OooO0o(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        public void onSharedElementStart(List<String> list, List<View> list2, List<View> list3) {
            this.OooO00o.OooO0oO(list, list2, list3);
        }

        @Override // android.app.SharedElementCallback
        @InterfaceC1300am(23)
        public void onSharedElementsArrived(List<String> list, List<View> list2, final SharedElementCallback.OnSharedElementsReadyListener onSharedElementsReadyListener) {
            this.OooO00o.OooO0oo(list, list2, new AbstractC1928jr.OooO00o() { // from class: com.ninja.engine.o000OOoO
                @Override // com.ninja.engine.AbstractC1928jr.OooO00o
                public final void OooO00o() {
                    C2298o000OOo0.C2299OooO0Oo.OooO00o(onSharedElementsReadyListener);
                }
            });
        }
    }

    public static void OooOooO(@InterfaceC1485da Activity activity) {
        activity.finishAffinity();
    }

    public static void OooOooo(@InterfaceC1485da Activity activity) {
        OooO0O0.OooO00o(activity);
    }

    public static void Oooo(@InterfaceC1485da Activity activity, @InterfaceC0711Ka AbstractC1928jr abstractC1928jr) {
        OooO0O0.OooO0OO(activity, abstractC1928jr != null ? new SharedElementCallbackC2303OooOO0o(abstractC1928jr) : null);
    }

    public static boolean Oooo0(@InterfaceC1485da Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            return C2301OooO0oO.OooO00o(activity);
        }
        if (i == 30) {
            return (OooO0o.OooO00o(activity) == null || OooO0o.OooO00o(activity).getDisplayId() == 0) ? false : true;
        }
        return (i != 29 || activity.getWindowManager().getDefaultDisplay() == null || activity.getWindowManager().getDefaultDisplay().getDisplayId() == 0) ? false : true;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static OooOO0 Oooo000() {
        return OooO0oO;
    }

    @InterfaceC0711Ka
    public static Uri Oooo00O(@InterfaceC1485da Activity activity) {
        if (Build.VERSION.SDK_INT >= 22) {
            return OooO0OO.OooO00o(activity);
        }
        Intent intent = activity.getIntent();
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.REFERRER");
        if (uri != null) {
            return uri;
        }
        String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
        if (stringExtra != null) {
            return Uri.parse(stringExtra);
        }
        return null;
    }

    @Deprecated
    public static boolean Oooo00o(Activity activity) {
        activity.invalidateOptionsMenu();
        return true;
    }

    public static /* synthetic */ void Oooo0O0(Activity activity) {
        if (activity.isFinishing() || C2305o000Oo.OooO(activity)) {
            return;
        }
        activity.recreate();
    }

    public static void Oooo0OO(@InterfaceC1485da Activity activity) {
        OooO0O0.OooO0O0(activity);
    }

    @InterfaceC0711Ka
    public static oOOOOo00 Oooo0o(@InterfaceC1485da Activity activity, @InterfaceC1485da DragEvent dragEvent) {
        return oOOOOo00.OooO0O0(activity, dragEvent);
    }

    public static void Oooo0o0(@InterfaceC1485da final Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
        } else {
            new Handler(activity.getMainLooper()).post(new Runnable() { // from class: com.ninja.engine.o000OOO
                @Override // java.lang.Runnable
                public final void run() {
                    C2298o000OOo0.Oooo0O0(activity);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Oooo0oO(@InterfaceC1485da Activity activity, @InterfaceC1485da String[] strArr, @InterfaceC4663ooOoOooO(from = 0) int i) {
        OooOO0 oooOO0 = OooO0oO;
        if (oooOO0 == null || !oooOO0.OooO0O0(activity, strArr, i)) {
            HashSet hashSet = new HashSet();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (TextUtils.isEmpty(strArr[i2])) {
                    throw new IllegalArgumentException("Permission request for permissions " + Arrays.toString(strArr) + " must not contain null or empty values");
                }
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i2));
                }
            }
            int size = hashSet.size();
            String[] strArr2 = size > 0 ? new String[strArr.length - size] : strArr;
            if (size > 0) {
                if (size == strArr.length) {
                    return;
                }
                int i3 = 0;
                for (int i4 = 0; i4 < strArr.length; i4++) {
                    if (!hashSet.contains(Integer.valueOf(i4))) {
                        strArr2[i3] = strArr[i4];
                        i3++;
                    }
                }
            }
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof OooOO0O) {
                    ((OooOO0O) activity).OooO0Oo(i);
                }
                C2299OooO0Oo.OooO0O0(activity, strArr, i);
            } else if (activity instanceof OooO) {
                new Handler(Looper.getMainLooper()).post(new OooO00o(strArr2, activity, i));
            }
        }
    }

    @InterfaceC1485da
    public static <T extends View> T Oooo0oo(@InterfaceC1485da Activity activity, @InterfaceC4558ooOOOoO int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) C2300OooO0o0.OooO00o(activity, i);
        }
        T t = (T) activity.findViewById(i);
        if (t != null) {
            return t;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    public static boolean OoooO(@InterfaceC1485da Activity activity, @InterfaceC1485da String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 33 && TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
            return false;
        }
        if (i >= 32) {
            return C2302OooO0oo.OooO00o(activity, str);
        }
        if (i == 31) {
            return C2301OooO0oO.OooO0O0(activity, str);
        }
        if (i >= 23) {
            return C2299OooO0Oo.OooO0OO(activity, str);
        }
        return false;
    }

    public static void OoooO0(@InterfaceC1485da Activity activity, @InterfaceC0711Ka OOO00O ooo00o, @InterfaceC0711Ka Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 30) {
            OooO0o.OooO0O0(activity, ooo00o, bundle);
        }
    }

    public static void OoooO00(@InterfaceC1485da Activity activity, @InterfaceC0711Ka AbstractC1928jr abstractC1928jr) {
        OooO0O0.OooO0Oo(activity, abstractC1928jr != null ? new SharedElementCallbackC2303OooOO0o(abstractC1928jr) : null);
    }

    public static void OoooO0O(@InterfaceC0711Ka OooOO0 oooOO0) {
        OooO0oO = oooOO0;
    }

    public static void OoooOO0(@InterfaceC1485da Activity activity, @InterfaceC1485da Intent intent, int i, @InterfaceC0711Ka Bundle bundle) {
        activity.startActivityForResult(intent, i, bundle);
    }

    public static void OoooOOO(@InterfaceC1485da Activity activity) {
        OooO0O0.OooO0o0(activity);
    }

    public static void o000oOoO(@InterfaceC1485da Activity activity, @InterfaceC1485da IntentSender intentSender, int i, @InterfaceC0711Ka Intent intent, int i2, int i3, int i4, @InterfaceC0711Ka Bundle bundle) throws IntentSender.SendIntentException {
        activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }
}
