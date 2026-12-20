package com.ninja.engine;

import android.content.Context;
import android.graphics.Typeface;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.zC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
@InterfaceC1300am(28)
public class C5592zC extends C5522yC {
    public static final int OooOoo = -1;
    public static final String OooOoo0 = "createFromFamiliesWithDefault";
    public static final String OooOooO = "sans-serif";

    @Override // com.ninja.engine.C5522yC, com.ninja.engine.C5398wC, com.ninja.engine.BC
    @InterfaceC1485da
    public Typeface OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da Typeface typeface, int i, boolean z) {
        return Typeface.create(typeface, i, z);
    }

    @Override // com.ninja.engine.C5522yC
    public Typeface OooOOo0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance(this.OooOOO0, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.OooOOoo.invoke(null, objNewInstance, OooOooO, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // com.ninja.engine.C5522yC
    public Method OooOoo(Class<?> cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass(), String.class, cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
