package com.ninja.engine;

import android.app.ActivityThread;
import android.app.Application;

/* JADX INFO: renamed from: com.ninja.engine.oOOoooOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3761oOOoooOo {
    public static final Application OooO00o;

    static {
        Application application;
        Throwable th;
        try {
            try {
                application = (Application) Class.forName("android.app.AppGlobals").getMethod("getInitialApplication", null).invoke(null, null);
                if (application == null) {
                    try {
                        throw new IllegalStateException("Static initialization of Applications must be on main thread.");
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        try {
                            application = (Application) ActivityThread.class.getMethod("currentApplication", null).invoke(null, null);
                        } catch (Exception unused) {
                            e.printStackTrace();
                        }
                        OooO00o = application;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                OooO00o = application;
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            application = null;
        } catch (Throwable th3) {
            application = null;
            th = th3;
            OooO00o = application;
            throw th;
        }
        OooO00o = application;
    }

    public static Application OooO00o() {
        return OooO00o;
    }
}
