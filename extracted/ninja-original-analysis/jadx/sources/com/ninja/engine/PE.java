package com.ninja.engine;

import android.os.Build;
import android.os.UserHandle;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class PE {

    @InterfaceC0711Ka
    public static Method OooO00o;

    @InterfaceC0711Ka
    public static Constructor<UserHandle> OooO0O0;

    @InterfaceC1300am(24)
    public static class OooO00o {
        private OooO00o() {
        }

        @InterfaceC1485da
        public static UserHandle OooO00o(int i) {
            return UserHandle.getUserHandleForUid(i);
        }
    }

    public static Method OooO00o() throws NoSuchMethodException {
        if (OooO00o == null) {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("getUserId", Integer.TYPE);
            OooO00o = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return OooO00o;
    }

    public static Constructor<UserHandle> OooO0O0() throws NoSuchMethodException {
        if (OooO0O0 == null) {
            Constructor<UserHandle> declaredConstructor = UserHandle.class.getDeclaredConstructor(Integer.TYPE);
            OooO0O0 = declaredConstructor;
            declaredConstructor.setAccessible(true);
        }
        return OooO0O0;
    }

    @InterfaceC1485da
    public static UserHandle OooO0OO(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO00o.OooO00o(i);
        }
        try {
            return OooO0O0().newInstance((Integer) OooO00o().invoke(null, Integer.valueOf(i)));
        } catch (IllegalAccessException e) {
            IllegalAccessError illegalAccessError = new IllegalAccessError();
            illegalAccessError.initCause(e);
            throw illegalAccessError;
        } catch (InstantiationException e2) {
            InstantiationError instantiationError = new InstantiationError();
            instantiationError.initCause(e2);
            throw instantiationError;
        } catch (NoSuchMethodException e3) {
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError();
            noSuchMethodError.initCause(e3);
            throw noSuchMethodError;
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }
}
