package com.app.bridge;

import com.ninja.engine.C3854oOoOOo0o;
import com.ninja.engine.C5333v7;
import com.ninja.engine.InterfaceC4890ooooOoO0;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC4890ooooOoO0
public class MethodUtils {
    public static String getDeclaringClass(Method method) {
        return method.getDeclaringClass().getName().replace(".", "/");
    }

    private static String getDesc(Class<?> cls) {
        StringBuilder sb;
        String desc;
        if (cls.isPrimitive()) {
            return getPrimitiveLetter(cls);
        }
        if (cls.isArray()) {
            sb = new StringBuilder("[");
            desc = getDesc(cls.getComponentType());
        } else {
            sb = new StringBuilder("L");
            sb.append(getType(cls));
            desc = ";";
        }
        sb.append(desc);
        return sb.toString();
    }

    public static String getMethodName(Method method) {
        return method.getName();
    }

    private static String getPrimitiveLetter(Class<?> cls) {
        if (Integer.TYPE.equals(cls)) {
            return "I";
        }
        if (Void.TYPE.equals(cls)) {
            return C3854oOoOOo0o.o00o0oO0;
        }
        if (Boolean.TYPE.equals(cls)) {
            return "Z";
        }
        if (Character.TYPE.equals(cls)) {
            return "C";
        }
        if (Byte.TYPE.equals(cls)) {
            return "B";
        }
        if (Short.TYPE.equals(cls)) {
            return C3854oOoOOo0o.o00o0OoO;
        }
        if (Float.TYPE.equals(cls)) {
            return "F";
        }
        if (Long.TYPE.equals(cls)) {
            return "J";
        }
        if (Double.TYPE.equals(cls)) {
            return "D";
        }
        throw new IllegalStateException("Type: " + cls.getCanonicalName() + " is not a primitive type");
    }

    private static String getType(Class<?> cls) {
        if (!cls.isArray()) {
            return !cls.isPrimitive() ? cls.getName().replaceAll("\\.", "/") : getPrimitiveLetter(cls);
        }
        return "[" + getDesc(cls.getComponentType());
    }

    public static String getDesc(Method method) {
        StringBuffer stringBuffer = new StringBuffer(C5333v7.OooO0OO);
        for (Class<?> cls : method.getParameterTypes()) {
            stringBuffer.append(getDesc(cls));
        }
        stringBuffer.append(C5333v7.OooO0Oo);
        stringBuffer.append(getDesc(method.getReturnType()));
        return stringBuffer.toString();
    }
}
