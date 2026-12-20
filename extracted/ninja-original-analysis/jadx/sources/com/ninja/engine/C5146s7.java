package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.Property;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.s7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5146s7 {
    public static final String OooO0OO = "MotionSpec";
    public final C1714gt<String, C5267u7> OooO00o = new C1714gt<>();
    public final C1714gt<String, PropertyValuesHolder[]> OooO0O0 = new C1714gt<>();

    public static void OooO00o(@InterfaceC1485da C5146s7 c5146s7, Animator animator) {
        if (animator instanceof ObjectAnimator) {
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c5146s7.OooOO0o(objectAnimator.getPropertyName(), objectAnimator.getValues());
            c5146s7.OooOOO0(objectAnimator.getPropertyName(), C5267u7.OooO0O0(objectAnimator));
        } else {
            throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
        }
    }

    @InterfaceC0711Ka
    public static C5146s7 OooO0OO(@InterfaceC1485da Context context, @InterfaceC1485da TypedArray typedArray, @InterfaceC5575yw int i) {
        int resourceId;
        if (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) {
            return null;
        }
        return OooO0Oo(context, resourceId);
    }

    @InterfaceC0711Ka
    public static C5146s7 OooO0Oo(@InterfaceC1485da Context context, @InterfaceC2405o00OO000 int i) {
        try {
            Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
            if (animatorLoadAnimator instanceof AnimatorSet) {
                return OooO0o0(((AnimatorSet) animatorLoadAnimator).getChildAnimations());
            }
            if (animatorLoadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(animatorLoadAnimator);
            return OooO0o0(arrayList);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't load animation resource ID #0x");
            sb.append(Integer.toHexString(i));
            return null;
        }
    }

    @InterfaceC1485da
    public static C5146s7 OooO0o0(@InterfaceC1485da List<Animator> list) {
        C5146s7 c5146s7 = new C5146s7();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            OooO00o(c5146s7, list.get(i));
        }
        return c5146s7;
    }

    public long OooO() {
        int size = this.OooO00o.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            C5267u7 c5267u7OooOOO0 = this.OooO00o.OooOOO0(i);
            jMax = Math.max(jMax, c5267u7OooOOO0.OooO0OO() + c5267u7OooOOO0.OooO0Oo());
        }
        return jMax;
    }

    @InterfaceC1485da
    public final PropertyValuesHolder[] OooO0O0(@InterfaceC1485da PropertyValuesHolder[] propertyValuesHolderArr) {
        PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[propertyValuesHolderArr.length];
        for (int i = 0; i < propertyValuesHolderArr.length; i++) {
            propertyValuesHolderArr2[i] = propertyValuesHolderArr[i].clone();
        }
        return propertyValuesHolderArr2;
    }

    @InterfaceC1485da
    public <T> ObjectAnimator OooO0o(@InterfaceC1485da String str, @InterfaceC1485da T t, @InterfaceC1485da Property<T, ?> property) {
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(t, OooO0oO(str));
        objectAnimatorOfPropertyValuesHolder.setProperty(property);
        OooO0oo(str).OooO00o(objectAnimatorOfPropertyValuesHolder);
        return objectAnimatorOfPropertyValuesHolder;
    }

    @InterfaceC1485da
    public PropertyValuesHolder[] OooO0oO(String str) {
        if (OooOO0(str)) {
            return OooO0O0(this.OooO0O0.get(str));
        }
        throw new IllegalArgumentException();
    }

    public C5267u7 OooO0oo(String str) {
        if (OooOO0O(str)) {
            return this.OooO00o.get(str);
        }
        throw new IllegalArgumentException();
    }

    public boolean OooOO0(String str) {
        return this.OooO0O0.get(str) != null;
    }

    public boolean OooOO0O(String str) {
        return this.OooO00o.get(str) != null;
    }

    public void OooOO0o(String str, PropertyValuesHolder[] propertyValuesHolderArr) {
        this.OooO0O0.put(str, propertyValuesHolderArr);
    }

    public void OooOOO0(String str, @InterfaceC0711Ka C5267u7 c5267u7) {
        this.OooO00o.put(str, c5267u7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5146s7) {
            return this.OooO00o.equals(((C5146s7) obj).OooO00o);
        }
        return false;
    }

    public int hashCode() {
        return this.OooO00o.hashCode();
    }

    @InterfaceC1485da
    public String toString() {
        return '\n' + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.OooO00o + "}\n";
    }
}
