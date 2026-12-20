package com.ninja.engine;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class Qu {

    @InterfaceC1993ka
    public static final String OooO00o = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";

    @InterfaceC1993ka
    public static final String OooO0O0 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
    public static final String OooO0OO;
    public static final String OooO0Oo;

    static {
        Object objOooO0O0;
        Object objOooO0O1;
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(AbstractC2685o0O0oooo.class.getCanonicalName());
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        if (C1241Zm.OooO0o0(objOooO0O0) != null) {
            objOooO0O0 = OooO00o;
        }
        OooO0OO = (String) objOooO0O0;
        try {
            C1241Zm.OooO00o oooO00o3 = C1241Zm.OooOo00;
            objOooO0O1 = C1241Zm.OooO0O0(Qu.class.getCanonicalName());
        } catch (Throwable th2) {
            C1241Zm.OooO00o oooO00o4 = C1241Zm.OooOo00;
            objOooO0O1 = C1241Zm.OooO0O0(C1301an.OooO00o(th2));
        }
        if (C1241Zm.OooO0o0(objOooO0O1) != null) {
            objOooO0O1 = OooO0O0;
        }
        OooO0Oo = (String) objOooO0O1;
    }

    public static final int OooO(StackTraceElement[] stackTraceElementArr, String str) {
        int length = stackTraceElementArr.length;
        for (int i = 0; i < length; i++) {
            if (C4897ooooo0.OooO0oO(str, stackTraceElementArr[i].getClassName())) {
                return i;
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    @InterfaceC4717oooO0000
    public static final StackTraceElement OooO0Oo(@InterfaceC1993ka String str) {
        return new StackTraceElement("\b\b\b(" + str, "\b", "\b", -1);
    }

    public static final <E extends Throwable> E OooO0o(E e, E e2, ArrayDeque<StackTraceElement> arrayDeque) {
        arrayDeque.addFirst(OooO0Oo("Coroutine boundary"));
        StackTraceElement[] stackTrace = e.getStackTrace();
        int iOooO = OooO(stackTrace, OooO0OO);
        int i = 0;
        if (iOooO == -1) {
            Object[] array = arrayDeque.toArray(new StackTraceElement[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            e2.setStackTrace((StackTraceElement[]) array);
            return e2;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[arrayDeque.size() + iOooO];
        for (int i2 = 0; i2 < iOooO; i2++) {
            stackTraceElementArr[i2] = stackTrace[i2];
        }
        Iterator<StackTraceElement> it = arrayDeque.iterator();
        while (it.hasNext()) {
            int i3 = i + 1;
            stackTraceElementArr[i + iOooO] = it.next();
            i = i3;
        }
        e2.setStackTrace(stackTraceElementArr);
        return e2;
    }

    public static final <E extends Throwable> C1996kd<E, StackTraceElement[]> OooO0o0(E e) {
        Throwable cause = e.getCause();
        if (cause == null || !C4897ooooo0.OooO0oO(cause.getClass(), e.getClass())) {
            return MB.OooO00o(e, new StackTraceElement[0]);
        }
        StackTraceElement[] stackTrace = e.getStackTrace();
        for (StackTraceElement stackTraceElement : stackTrace) {
            if (OooOO0O(stackTraceElement)) {
                return MB.OooO00o(cause, stackTrace);
            }
        }
        return MB.OooO00o(e, new StackTraceElement[0]);
    }

    public static final ArrayDeque<StackTraceElement> OooO0oO(InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
        ArrayDeque<StackTraceElement> arrayDeque = new ArrayDeque<>();
        StackTraceElement stackTraceElementOooo0OO = interfaceC3365oO0o0O.Oooo0OO();
        if (stackTraceElementOooo0OO != null) {
            arrayDeque.add(stackTraceElementOooo0OO);
        }
        while (true) {
            interfaceC3365oO0o0O = interfaceC3365oO0o0O.OooOo00();
            if (interfaceC3365oO0o0O == null) {
                return arrayDeque;
            }
            StackTraceElement stackTraceElementOooo0OO2 = interfaceC3365oO0o0O.Oooo0OO();
            if (stackTraceElementOooo0OO2 != null) {
                arrayDeque.add(stackTraceElementOooo0OO2);
            }
        }
    }

    public static final boolean OooO0oo(StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) {
        return stackTraceElement.getLineNumber() == stackTraceElement2.getLineNumber() && C4897ooooo0.OooO0oO(stackTraceElement.getMethodName(), stackTraceElement2.getMethodName()) && C4897ooooo0.OooO0oO(stackTraceElement.getFileName(), stackTraceElement2.getFileName()) && C4897ooooo0.OooO0oO(stackTraceElement.getClassName(), stackTraceElement2.getClassName());
    }

    public static final void OooOO0(@InterfaceC1993ka Throwable th, @InterfaceC1993ka Throwable th2) {
        th.initCause(th2);
    }

    public static final boolean OooOO0O(@InterfaceC1993ka StackTraceElement stackTraceElement) {
        return C4989pw.o000oooo(stackTraceElement.getClassName(), "\b\b\b", false, 2, null);
    }

    public static final void OooOO0o(StackTraceElement[] stackTraceElementArr, ArrayDeque<StackTraceElement> arrayDeque) {
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (OooOO0O(stackTraceElementArr[i])) {
                break;
            } else {
                i++;
            }
        }
        int i2 = i + 1;
        int length2 = stackTraceElementArr.length - 1;
        if (i2 > length2) {
            return;
        }
        while (true) {
            if (OooO0oo(stackTraceElementArr[length2], arrayDeque.getLast())) {
                arrayDeque.removeLast();
            }
            arrayDeque.addFirst(stackTraceElementArr[length2]);
            if (length2 == i2) {
                return;
            } else {
                length2--;
            }
        }
    }

    public static final <E extends Throwable> E OooOOOO(E e, InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
        C1996kd c1996kdOooO0o0 = OooO0o0(e);
        Throwable th = (Throwable) c1996kdOooO0o0.OooO00o();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) c1996kdOooO0o0.OooO0O0();
        Throwable thOooOOoo = OooOOoo(th);
        if (thOooOOoo == null) {
            return e;
        }
        ArrayDeque<StackTraceElement> arrayDequeOooO0oO = OooO0oO(interfaceC3365oO0o0O);
        if (arrayDequeOooO0oO.isEmpty()) {
            return e;
        }
        if (th != e) {
            OooOO0o(stackTraceElementArr, arrayDequeOooO0oO);
        }
        return (E) OooO0o(th, thOooOOoo, arrayDequeOooO0oO);
    }

    public static final <E extends Throwable> E OooOOo(E e) {
        StackTraceElement[] stackTrace = e.getStackTrace();
        int length = stackTrace.length;
        int iOooO = OooO(stackTrace, OooO0Oo);
        int i = iOooO + 1;
        int iOooO2 = OooO(stackTrace, OooO0OO);
        int i2 = 0;
        int i3 = (length - iOooO) - (iOooO2 == -1 ? 0 : length - iOooO2);
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i3];
        while (i2 < i3) {
            stackTraceElementArr[i2] = i2 == 0 ? OooO0Oo("Coroutine boundary") : stackTrace[(i + i2) - 1];
            i2++;
        }
        e.setStackTrace(stackTraceElementArr);
        return e;
    }

    public static final <E extends Throwable> E OooOOoo(E e) {
        E e2 = (E) C3836oOoOOO0.OooO0oo(e);
        if (e2 == null) {
            return null;
        }
        if ((e instanceof InterfaceC3315oO0OOoO) || C4897ooooo0.OooO0oO(e2.getMessage(), e.getMessage())) {
            return e2;
        }
        return null;
    }

    @InterfaceC1993ka
    public static final <E extends Throwable> E OooOo0(@InterfaceC1993ka E e) {
        E e2 = (E) e.getCause();
        if (e2 != null && C4897ooooo0.OooO0oO(e2.getClass(), e.getClass())) {
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (OooOO0O(stackTraceElement)) {
                    return e2;
                }
            }
        }
        return e;
    }

    @InterfaceC1993ka
    public static final <E extends Throwable> E OooOOOo(@InterfaceC1993ka E e) {
        return e;
    }

    @InterfaceC1993ka
    public static final <E extends Throwable> E OooOo00(@InterfaceC1993ka E e) {
        return e;
    }

    public static final Object OooOOO(Throwable th, InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) throws Throwable {
        throw th;
    }

    @InterfaceC0687Ja
    public static final Object OooOOO0(@InterfaceC1993ka Throwable th, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) throws Throwable {
        throw th;
    }

    @InterfaceC1993ka
    public static final <E extends Throwable> E OooOOo0(@InterfaceC1993ka E e, @InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        return e;
    }

    public static /* synthetic */ void OooO00o() {
    }

    public static /* synthetic */ void OooO0O0() {
    }
}
