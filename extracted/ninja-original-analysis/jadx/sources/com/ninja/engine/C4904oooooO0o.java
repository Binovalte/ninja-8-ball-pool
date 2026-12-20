package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.oooooO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C4904oooooO0o {
    public static boolean OooO00o = false;
    public static Method OooO0O0 = null;
    public static boolean OooO0OO = false;
    public static Field OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.oooooO0o$OooO00o */
    public interface OooO00o {
        boolean OooOoOO(@InterfaceC1485da KeyEvent keyEvent);
    }

    public static boolean OooO00o(ActionBar actionBar, KeyEvent keyEvent) {
        if (!OooO00o) {
            try {
                OooO0O0 = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
            } catch (NoSuchMethodException unused) {
            }
            OooO00o = true;
        }
        Method method = OooO0O0;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(actionBar, keyEvent);
                if (objInvoke == null) {
                    return false;
                }
                return ((Boolean) objInvoke).booleanValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return false;
    }

    public static boolean OooO0O0(Activity activity, KeyEvent keyEvent) {
        activity.onUserInteraction();
        Window window = activity.getWindow();
        if (window.hasFeature(8)) {
            ActionBar actionBar = activity.getActionBar();
            if (keyEvent.getKeyCode() == 82 && actionBar != null && OooO00o(actionBar, keyEvent)) {
                return true;
            }
        }
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C1864jG.OooOoO(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
    }

    public static boolean OooO0OO(Dialog dialog, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListenerOooO0o = OooO0o(dialog);
        if (onKeyListenerOooO0o != null && onKeyListenerOooO0o.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
            return true;
        }
        Window window = dialog.getWindow();
        if (window.superDispatchKeyEvent(keyEvent)) {
            return true;
        }
        View decorView = window.getDecorView();
        if (C1864jG.OooOoO(decorView, keyEvent)) {
            return true;
        }
        return keyEvent.dispatch(dialog, decorView != null ? decorView.getKeyDispatcherState() : null, dialog);
    }

    public static boolean OooO0Oo(@InterfaceC1485da View view, @InterfaceC1485da KeyEvent keyEvent) {
        return C1864jG.OooOoOO(view, keyEvent);
    }

    public static DialogInterface.OnKeyListener OooO0o(Dialog dialog) {
        if (!OooO0OO) {
            try {
                Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                OooO0Oo = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            OooO0OO = true;
        }
        Field field = OooO0Oo;
        if (field == null) {
            return null;
        }
        try {
            return (DialogInterface.OnKeyListener) field.get(dialog);
        } catch (IllegalAccessException unused2) {
            return null;
        }
    }

    @SuppressLint({"LambdaLast"})
    public static boolean OooO0o0(@InterfaceC1485da OooO00o oooO00o, @InterfaceC0711Ka View view, @InterfaceC0711Ka Window.Callback callback, @InterfaceC1485da KeyEvent keyEvent) {
        if (oooO00o == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return oooO00o.OooOoOO(keyEvent);
        }
        if (callback instanceof Activity) {
            return OooO0O0((Activity) callback, keyEvent);
        }
        if (callback instanceof Dialog) {
            return OooO0OO((Dialog) callback, keyEvent);
        }
        return (view != null && C1864jG.OooOoO(view, keyEvent)) || oooO00o.OooOoOO(keyEvent);
    }
}
