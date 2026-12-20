package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOO0O;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O0O000O;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(19)
final class ImmLeaksCleaner implements OooOO0O {
    public static Field OooOo = null;
    public static final int OooOo0 = 1;
    public static final int OooOo00 = 0;
    public static final int OooOo0O = 2;
    public static int OooOo0o;
    public static Field OooOoO;
    public static Field OooOoO0;
    public Activity OooOOoo;

    public ImmLeaksCleaner(Activity activity) {
        this.OooOOoo = activity;
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    @InterfaceC5202t0
    public static void OooO0o0() {
        try {
            OooOo0o = 2;
            Field declaredField = InputMethodManager.class.getDeclaredField("mServedView");
            OooOoO0 = declaredField;
            declaredField.setAccessible(true);
            Field declaredField2 = InputMethodManager.class.getDeclaredField("mNextServedView");
            OooOoO = declaredField2;
            declaredField2.setAccessible(true);
            Field declaredField3 = InputMethodManager.class.getDeclaredField("mH");
            OooOo = declaredField3;
            declaredField3.setAccessible(true);
            OooOo0o = 1;
        } catch (NoSuchFieldException unused) {
        }
    }

    @Override // androidx.lifecycle.OooOO0O
    public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
        if (oooO00o != AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
            return;
        }
        if (OooOo0o == 0) {
            OooO0o0();
        }
        if (OooOo0o == 1) {
            InputMethodManager inputMethodManager = (InputMethodManager) this.OooOOoo.getSystemService("input_method");
            try {
                Object obj = OooOo.get(inputMethodManager);
                if (obj == null) {
                    return;
                }
                synchronized (obj) {
                    try {
                        try {
                            try {
                                View view = (View) OooOoO0.get(inputMethodManager);
                                if (view == null) {
                                    return;
                                }
                                if (view.isAttachedToWindow()) {
                                    return;
                                }
                                try {
                                    OooOoO.set(inputMethodManager, null);
                                    inputMethodManager.isActive();
                                } catch (IllegalAccessException unused) {
                                }
                            } catch (ClassCastException unused2) {
                            }
                        } catch (IllegalAccessException unused3) {
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (IllegalAccessException unused4) {
            }
        }
    }
}
