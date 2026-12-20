package com.ninja.engine;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

/* JADX INFO: renamed from: com.ninja.engine.sE, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5153sE {

    /* JADX INFO: renamed from: com.ninja.engine.sE$OooO00o */
    public static class OooO00o extends AbstractC5153sE {
        public final /* synthetic */ Method OooO00o;
        public final /* synthetic */ Object OooO0O0;

        public OooO00o(Method method, Object obj) {
            this.OooO00o = method;
            this.OooO0O0 = obj;
        }

        @Override // com.ninja.engine.AbstractC5153sE
        public <T> T OooO0OO(Class<T> cls) throws Exception {
            AbstractC5153sE.OooO00o(cls);
            return (T) this.OooO00o.invoke(this.OooO0O0, cls);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sE$OooO0O0 */
    public static class OooO0O0 extends AbstractC5153sE {
        public final /* synthetic */ Method OooO00o;
        public final /* synthetic */ int OooO0O0;

        public OooO0O0(Method method, int i) {
            this.OooO00o = method;
            this.OooO0O0 = i;
        }

        @Override // com.ninja.engine.AbstractC5153sE
        public <T> T OooO0OO(Class<T> cls) throws Exception {
            AbstractC5153sE.OooO00o(cls);
            return (T) this.OooO00o.invoke(null, cls, Integer.valueOf(this.OooO0O0));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sE$OooO0OO */
    public static class OooO0OO extends AbstractC5153sE {
        public final /* synthetic */ Method OooO00o;

        public OooO0OO(Method method) {
            this.OooO00o = method;
        }

        @Override // com.ninja.engine.AbstractC5153sE
        public <T> T OooO0OO(Class<T> cls) throws Exception {
            AbstractC5153sE.OooO00o(cls);
            return (T) this.OooO00o.invoke(null, cls, Object.class);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.sE$OooO0Oo, reason: case insensitive filesystem */
    public static class C5154OooO0Oo extends AbstractC5153sE {
        @Override // com.ninja.engine.AbstractC5153sE
        public <T> T OooO0OO(Class<T> cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls);
        }
    }

    public static void OooO00o(Class<?> cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            throw new UnsupportedOperationException("Interface can't be instantiated! Interface name: " + cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            throw new UnsupportedOperationException("Abstract class can't be instantiated! Class name: " + cls.getName());
        }
    }

    public static AbstractC5153sE OooO0O0() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("sun.misc.Unsafe");
                    Field declaredField = cls.getDeclaredField("theUnsafe");
                    declaredField.setAccessible(true);
                    return new OooO00o(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
                } catch (Exception unused) {
                    Method declaredMethod = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                    declaredMethod.setAccessible(true);
                    return new OooO0OO(declaredMethod);
                }
            } catch (Exception unused2) {
                Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                declaredMethod2.setAccessible(true);
                int iIntValue = ((Integer) declaredMethod2.invoke(null, Object.class)).intValue();
                Method declaredMethod3 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                declaredMethod3.setAccessible(true);
                return new OooO0O0(declaredMethod3, iIntValue);
            }
        } catch (Exception unused3) {
            return new C5154OooO0Oo();
        }
    }

    public abstract <T> T OooO0OO(Class<T> cls) throws Exception;
}
