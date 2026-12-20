package com.ninja.engine;

import android.os.Build;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: com.ninja.engine.o000ooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2351o000ooOO extends OooOo implements InterfaceC3347oO0OooO {

    @InterfaceC0687Ja
    private volatile Object _preHandler;

    public C2351o000ooOO() {
        super(InterfaceC3347oO0OooO.OooOO0);
        this._preHandler = this;
    }

    @Override // com.ninja.engine.InterfaceC3347oO0OooO
    public void OoooOOO(@InterfaceC1993ka InterfaceC3333oO0OoO interfaceC3333oO0OoO, @InterfaceC1993ka Throwable th) {
        int i = Build.VERSION.SDK_INT;
        if (26 > i || i >= 28) {
            return;
        }
        Method methodO0000OOo = o0000OOo();
        Object objInvoke = methodO0000OOo != null ? methodO0000OOo.invoke(null, null) : null;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = objInvoke instanceof Thread.UncaughtExceptionHandler ? (Thread.UncaughtExceptionHandler) objInvoke : null;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
        }
    }

    public final Method o0000OOo() {
        Object obj = this._preHandler;
        if (obj != this) {
            return (Method) obj;
        }
        Method method = null;
        try {
            Method declaredMethod = Thread.class.getDeclaredMethod("getUncaughtExceptionPreHandler", null);
            if (Modifier.isPublic(declaredMethod.getModifiers()) && Modifier.isStatic(declaredMethod.getModifiers())) {
                method = declaredMethod;
            }
        } catch (Throwable unused) {
        }
        this._preHandler = method;
        return method;
    }
}
