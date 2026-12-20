package com.ninja.engine;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.ninja.engine.ooOOo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C4566ooOOo0 {

    @InterfaceC0687Ja
    public static final Method OooO00o;

    static {
        Method method;
        try {
            method = ScheduledThreadPoolExecutor.class.getMethod("setRemoveOnCancelPolicy", Boolean.TYPE);
        } catch (Throwable unused) {
            method = null;
        }
        OooO00o = method;
    }

    @InterfaceC1993ka
    public static final <E> Set<E> OooO0O0(int i) {
        return Collections.newSetFromMap(new IdentityHashMap(i));
    }

    public static final boolean OooO0OO(@InterfaceC1993ka Executor executor) {
        Method method;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor == null || (method = OooO00o) == null) {
                return false;
            }
            method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @InterfaceC1993ka
    public static final <E> List<E> OooO0Oo() {
        return new CopyOnWriteArrayList();
    }

    public static final <T> T OooO0o0(@InterfaceC1993ka ReentrantLock reentrantLock, @InterfaceC1993ka InterfaceC4236oo0OO00o<? extends T> interfaceC4236oo0OO00o) {
        reentrantLock.lock();
        try {
            return interfaceC4236oo0OO00o.OooOO0O();
        } finally {
            C4631ooOoO000.OooO0Oo(1);
            reentrantLock.unlock();
            C4631ooOoO000.OooO0OO(1);
        }
    }

    public static /* synthetic */ void OooO00o() {
    }
}
