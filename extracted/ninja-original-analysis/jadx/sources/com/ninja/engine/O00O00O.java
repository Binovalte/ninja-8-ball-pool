package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class O00O00O {
    public static final String OooO00o = "LayoutInflaterCompatHC";
    public static Field OooO0O0;
    public static boolean OooO0OO;

    public static class OooO00o implements LayoutInflater.Factory2 {
        public final O00O00O0 OooOOoo;

        public OooO00o(O00O00O0 o00o00o0) {
            this.OooOOoo = o00o00o0;
        }

        @Override // android.view.LayoutInflater.Factory2
        public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
            return this.OooOOoo.onCreateView(view, str, context, attributeSet);
        }

        @InterfaceC1485da
        public String toString() {
            return getClass().getName() + "{" + this.OooOOoo + "}";
        }

        @Override // android.view.LayoutInflater.Factory
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return this.OooOOoo.onCreateView(null, str, context, attributeSet);
        }
    }

    public static void OooO00o(LayoutInflater layoutInflater, LayoutInflater.Factory2 factory2) {
        if (!OooO0OO) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                OooO0O0 = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                StringBuilder sb = new StringBuilder();
                sb.append("forceSetFactory2 Could not find field 'mFactory2' on class ");
                sb.append(LayoutInflater.class.getName());
                sb.append("; inflation may have unexpected results.");
            }
            OooO0OO = true;
        }
        Field field = OooO0O0;
        if (field != null) {
            try {
                field.set(layoutInflater, factory2);
            } catch (IllegalAccessException unused2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("forceSetFactory2 could not set the Factory2 on LayoutInflater ");
                sb2.append(layoutInflater);
                sb2.append("; inflation may have unexpected results.");
            }
        }
    }

    @Deprecated
    public static O00O00O0 OooO0O0(LayoutInflater layoutInflater) {
        LayoutInflater.Factory factory = layoutInflater.getFactory();
        if (factory instanceof OooO00o) {
            return ((OooO00o) factory).OooOOoo;
        }
        return null;
    }

    @Deprecated
    public static void OooO0OO(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC1485da O00O00O0 o00o00o0) {
        layoutInflater.setFactory2(new OooO00o(o00o00o0));
    }

    public static void OooO0Oo(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC1485da LayoutInflater.Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
    }
}
