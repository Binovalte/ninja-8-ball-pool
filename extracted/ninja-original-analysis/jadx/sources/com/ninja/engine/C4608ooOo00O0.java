package com.ninja.engine;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.ninja.engine.ooOo00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4608ooOo00O0 {
    public static final String OooO00o = "HandlerCompat";

    /* JADX INFO: renamed from: com.ninja.engine.ooOo00O0$OooO00o */
    @InterfaceC1300am(28)
    public static class OooO00o {
        public static Handler OooO00o(Looper looper) {
            return Handler.createAsync(looper);
        }

        public static Handler OooO0O0(Looper looper, Handler.Callback callback) {
            return Handler.createAsync(looper, callback);
        }

        public static boolean OooO0OO(Handler handler, Runnable runnable, Object obj, long j) {
            return handler.postDelayed(runnable, obj, j);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOo00O0$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static boolean OooO00o(Handler handler, Runnable runnable) {
            return handler.hasCallbacks(runnable);
        }
    }

    @InterfaceC1485da
    public static Handler OooO00o(@InterfaceC1485da Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO00o(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    @InterfaceC1485da
    public static Handler OooO0O0(@InterfaceC1485da Looper looper, @InterfaceC1485da Handler.Callback callback) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO0O0(looper, callback);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, callback, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper, callback);
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean OooO0OO(@InterfaceC1485da Handler handler, @InterfaceC1485da Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 29) {
            return OooO0O0.OooO00o(handler, runnable);
        }
        try {
            return ((Boolean) Handler.class.getMethod("hasCallbacks", Runnable.class).invoke(handler, runnable)).booleanValue();
        } catch (IllegalAccessException e) {
            e = e;
            throw new UnsupportedOperationException("Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception.", e);
        } catch (NoSuchMethodException e2) {
            e = e2;
            throw new UnsupportedOperationException("Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception.", e);
        } catch (NullPointerException e3) {
            e = e3;
            throw new UnsupportedOperationException("Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception.", e);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static boolean OooO0Oo(@InterfaceC1485da Handler handler, @InterfaceC1485da Runnable runnable, @InterfaceC0711Ka Object obj, long j) {
        if (Build.VERSION.SDK_INT >= 28) {
            return OooO00o.OooO0OO(handler, runnable, obj, j);
        }
        Message messageObtain = Message.obtain(handler, runnable);
        messageObtain.obj = obj;
        return handler.sendMessageDelayed(messageObtain, j);
    }
}
