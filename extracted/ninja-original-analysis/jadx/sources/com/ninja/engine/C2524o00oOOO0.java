package com.ninja.engine;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.View;
import androidx.appcompat.widget.AppCompatSpinner;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.o00oOOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2524o00oOOO0 {
    public static final String OooO0oo = "AppCompatViewInflater";
    public final Object[] OooO00o = new Object[2];
    public static final Class<?>[] OooO0O0 = {Context.class, AttributeSet.class};
    public static final int[] OooO0OO = {android.R.attr.onClick};
    public static final int[] OooO0Oo = {android.R.attr.accessibilityHeading};
    public static final int[] OooO0o0 = {android.R.attr.accessibilityPaneTitle};
    public static final int[] OooO0o = {android.R.attr.screenReaderFocusable};
    public static final String[] OooO0oO = {"android.widget.", "android.view.", "android.webkit."};
    public static final C1714gt<String, Constructor<? extends View>> OooO = new C1714gt<>();

    /* JADX INFO: renamed from: com.ninja.engine.o00oOOO0$OooO00o */
    public static class OooO00o implements View.OnClickListener {
        public final View OooOOoo;
        public Method OooOo0;
        public final String OooOo00;
        public Context OooOo0O;

        public OooO00o(@InterfaceC1485da View view, @InterfaceC1485da String str) {
            this.OooOOoo = view;
            this.OooOo00 = str;
        }

        public final void OooO00o(@InterfaceC0711Ka Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.OooOo00, View.class)) != null) {
                        this.OooOo0 = method;
                        this.OooOo0O = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.OooOOoo.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.OooOOoo.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.OooOo00 + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.OooOOoo.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@InterfaceC1485da View view) {
            if (this.OooOo0 == null) {
                OooO00o(this.OooOOoo.getContext());
            }
            try {
                this.OooOo0.invoke(this.OooOo0O, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }
    }

    public static Context OooOo0(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o0O0O0oo, 0, 0);
        int resourceId = z ? typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0ooO, 0) : 0;
        if (z2 && resourceId == 0) {
            resourceId = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0O0OOO0, 0);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            return ((context instanceof C3788oOo00OOo) && ((C3788oOo00OOo) context).OooO0OO() == resourceId) ? context : new C3788oOo00OOo(context, resourceId);
        }
        return context;
    }

    @InterfaceC1485da
    public C2477o00o0 OooO(Context context, AttributeSet attributeSet) {
        return new C2477o00o0(context, attributeSet);
    }

    public final void OooO00o(@InterfaceC1485da Context context, @InterfaceC1485da View view, @InterfaceC1485da AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooO0Oo);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            C1864jG.o000OOo0(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, OooO0o0);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            C1864jG.o000Oo00(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, OooO0o);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            C1864jG.o00O000(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    public final void OooO0O0(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && view.hasOnClickListeners()) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooO0OO);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new OooO00o(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @InterfaceC1485da
    public C2421o00OOOOo OooO0OO(Context context, AttributeSet attributeSet) {
        return new C2421o00OOOOo(context, attributeSet);
    }

    @InterfaceC1485da
    public C2431o00Oo000 OooO0Oo(Context context, AttributeSet attributeSet) {
        return new C2431o00Oo000(context, attributeSet);
    }

    @InterfaceC1485da
    public C2439o00Oo0oo OooO0o(Context context, AttributeSet attributeSet) {
        return new C2439o00Oo0oo(context, attributeSet);
    }

    @InterfaceC1485da
    public C2435o00Oo0Oo OooO0o0(Context context, AttributeSet attributeSet) {
        return new C2435o00Oo0Oo(context, attributeSet);
    }

    @InterfaceC1485da
    public C4165oo00oO OooO0oO(Context context, AttributeSet attributeSet) {
        return new C4165oo00oO(context, attributeSet);
    }

    @InterfaceC1485da
    public C2485o00o00o OooO0oo(Context context, AttributeSet attributeSet) {
        return new C2485o00o00o(context, attributeSet);
    }

    @InterfaceC1485da
    public C2494o00o0OO0 OooOO0(Context context, AttributeSet attributeSet) {
        return new C2494o00o0OO0(context, attributeSet);
    }

    @InterfaceC1485da
    public C2499o00o0OoO OooOO0O(Context context, AttributeSet attributeSet) {
        return new C2499o00o0OoO(context, attributeSet);
    }

    @InterfaceC1485da
    public C2500o00o0Ooo OooOO0o(Context context, AttributeSet attributeSet) {
        return new C2500o00o0Ooo(context, attributeSet);
    }

    @InterfaceC1485da
    public AppCompatSpinner OooOOO(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    @InterfaceC1485da
    public C2504o00o0o0o OooOOO0(Context context, AttributeSet attributeSet) {
        return new C2504o00o0o0o(context, attributeSet);
    }

    @InterfaceC1485da
    public C2515o00oO000 OooOOOO(Context context, AttributeSet attributeSet) {
        return new C2515o00oO000(context, attributeSet);
    }

    @InterfaceC1485da
    public C2523o00oOO OooOOOo(Context context, AttributeSet attributeSet) {
        return new C2523o00oOO(context, attributeSet);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC0711Ka
    public final View OooOOo(@InterfaceC0711Ka View view, @InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        View viewOooOO0o;
        Context context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = OooOo0(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = Pz.OooO0O0(context2);
        }
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b = 0;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b = 1;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b = 2;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b = 3;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b = 4;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b = 5;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b = 6;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b = 7;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b = 8;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b = 9;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b = 10;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b = 11;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b = 12;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b = Xv.OooOo;
                }
                break;
        }
        switch (b) {
            case 0:
                viewOooOO0o = OooOO0o(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 1:
                viewOooOO0o = OooO0o(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 2:
                viewOooOO0o = OooOO0(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 3:
                viewOooOO0o = OooOOOO(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 4:
                viewOooOO0o = OooO0oo(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 5:
                viewOooOO0o = OooOOO0(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 6:
                viewOooOO0o = OooOOO(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 7:
                viewOooOO0o = OooOO0O(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 8:
                viewOooOO0o = OooOOOo(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 9:
                viewOooOO0o = OooO(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 10:
                viewOooOO0o = OooO0OO(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 11:
                viewOooOO0o = OooO0o0(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 12:
                viewOooOO0o = OooO0oO(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            case 13:
                viewOooOO0o = OooO0Oo(context2, attributeSet);
                OooOo0O(viewOooOO0o, str);
                break;
            default:
                viewOooOO0o = OooOOo0(context2, str, attributeSet);
                break;
        }
        if (viewOooOO0o == null && context != context2) {
            viewOooOO0o = OooOo00(context2, str, attributeSet);
        }
        if (viewOooOO0o != null) {
            OooO0O0(viewOooOO0o, attributeSet);
            OooO00o(context2, viewOooOO0o, attributeSet);
        }
        return viewOooOO0o;
    }

    @InterfaceC0711Ka
    public View OooOOo0(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    public final View OooOOoo(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        C1714gt<String, Constructor<? extends View>> c1714gt = OooO;
        Constructor<? extends View> constructor = c1714gt.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(OooO0O0);
            c1714gt.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.OooO00o);
    }

    public final View OooOo00(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.OooO00o;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return OooOOoo(context, str, null);
            }
            int i = 0;
            while (true) {
                String[] strArr = OooO0oO;
                if (i >= strArr.length) {
                    return null;
                }
                View viewOooOOoo = OooOOoo(context, str, strArr[i]);
                if (viewOooOOoo != null) {
                    return viewOooOOoo;
                }
                i++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.OooO00o;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    public final void OooOo0O(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }
}
