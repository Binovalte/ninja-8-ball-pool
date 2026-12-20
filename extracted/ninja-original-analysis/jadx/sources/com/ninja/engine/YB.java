package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class YB {
    public static ListIterator OooO(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4859oooo0oOo)) {
            Oooo0o(obj, "kotlin.collections.MutableListIterator");
        }
        return OooOo0o(obj);
    }

    public static Collection OooO00o(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4852oooo0o)) {
            Oooo0o(obj, "kotlin.collections.MutableCollection");
        }
        return OooOOoo(obj);
    }

    public static Collection OooO0O0(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4852oooo0o)) {
            Oooo0oO(str);
        }
        return OooOOoo(obj);
    }

    public static Iterable OooO0OO(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4857oooo0oO0)) {
            Oooo0o(obj, "kotlin.collections.MutableIterable");
        }
        return OooOo00(obj);
    }

    public static Iterable OooO0Oo(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4857oooo0oO0)) {
            Oooo0oO(str);
        }
        return OooOo00(obj);
    }

    public static Iterator OooO0o(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4856oooo0oO)) {
            Oooo0oO(str);
        }
        return OooOo0(obj);
    }

    public static Iterator OooO0o0(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4856oooo0oO)) {
            Oooo0o(obj, "kotlin.collections.MutableIterator");
        }
        return OooOo0(obj);
    }

    public static List OooO0oO(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4858oooo0oOO)) {
            Oooo0o(obj, "kotlin.collections.MutableList");
        }
        return OooOo0O(obj);
    }

    public static List OooO0oo(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4858oooo0oOO)) {
            Oooo0oO(str);
        }
        return OooOo0O(obj);
    }

    public static ListIterator OooOO0(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4859oooo0oOo)) {
            Oooo0oO(str);
        }
        return OooOo0o(obj);
    }

    public static Map OooOO0O(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4861oooo0oo0)) {
            Oooo0o(obj, "kotlin.collections.MutableMap");
        }
        return OooOo(obj);
    }

    public static Map OooOO0o(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4861oooo0oo0)) {
            Oooo0oO(str);
        }
        return OooOo(obj);
    }

    public static Map.Entry OooOOO(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4861oooo0oo0.OooO00o)) {
            Oooo0oO(str);
        }
        return OooOoO0(obj);
    }

    public static Map.Entry OooOOO0(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4861oooo0oo0.OooO00o)) {
            Oooo0o(obj, "kotlin.collections.MutableMap.MutableEntry");
        }
        return OooOoO0(obj);
    }

    public static Set OooOOOO(Object obj) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4885ooooOOoO)) {
            Oooo0o(obj, "kotlin.collections.MutableSet");
        }
        return OooOoO(obj);
    }

    public static Set OooOOOo(Object obj, String str) {
        if ((obj instanceof InterfaceC4855oooo0o0o) && !(obj instanceof InterfaceC4885ooooOOoO)) {
            Oooo0oO(str);
        }
        return OooOoO(obj);
    }

    public static Object OooOOo(Object obj, int i, String str) {
        if (obj != null && !OooOoo0(obj, i)) {
            Oooo0oO(str);
        }
        return obj;
    }

    public static Object OooOOo0(Object obj, int i) {
        if (obj != null && !OooOoo0(obj, i)) {
            Oooo0o(obj, "kotlin.jvm.functions.Function" + i);
        }
        return obj;
    }

    public static Collection OooOOoo(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static Map OooOo(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static Iterator OooOo0(Object obj) {
        try {
            return (Iterator) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static Iterable OooOo00(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static List OooOo0O(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static ListIterator OooOo0o(Object obj) {
        try {
            return (ListIterator) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static Set OooOoO(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static Map.Entry OooOoO0(Object obj) {
        try {
            return (Map.Entry) obj;
        } catch (ClassCastException e) {
            throw Oooo0o0(e);
        }
    }

    public static int OooOoOO(Object obj) {
        if (obj instanceof InterfaceC4250oo0OOo) {
            return ((InterfaceC4250oo0OOo) obj).OooO0o();
        }
        if (obj instanceof InterfaceC4236oo0OO00o) {
            return 0;
        }
        if (obj instanceof InterfaceC4234oo0OO00) {
            return 1;
        }
        if (obj instanceof InterfaceC4244oo0OO0oo) {
            return 2;
        }
        if (obj instanceof InterfaceC4245oo0OOO00) {
            return 3;
        }
        if (obj instanceof InterfaceC4247oo0OOOo) {
            return 4;
        }
        if (obj instanceof InterfaceC4248oo0OOOoO) {
            return 5;
        }
        if (obj instanceof InterfaceC4698ooo0000O) {
            return 6;
        }
        if (obj instanceof InterfaceC4697ooo00000) {
            return 7;
        }
        if (obj instanceof InterfaceC4249oo0OOOoo) {
            return 8;
        }
        if (obj instanceof InterfaceC4252oo0OOo00) {
            return 9;
        }
        if (obj instanceof InterfaceC4235oo0OO000) {
            return 10;
        }
        if (obj instanceof InterfaceC4262oo0Oo0) {
            return 11;
        }
        if (obj instanceof InterfaceC4286oo0Ooo) {
            return 12;
        }
        if (obj instanceof InterfaceC4274oo0OoO) {
            return 13;
        }
        if (obj instanceof InterfaceC4233oo0OO0) {
            return 14;
        }
        if (obj instanceof InterfaceC4256oo0OOoOO) {
            return 15;
        }
        if (obj instanceof InterfaceC4240oo0OO0Oo) {
            return 16;
        }
        if (obj instanceof InterfaceC4253oo0OOo0O) {
            return 17;
        }
        if (obj instanceof InterfaceC4238oo0OO0O0) {
            return 18;
        }
        if (obj instanceof InterfaceC4237oo0OO0O) {
            return 19;
        }
        if (obj instanceof InterfaceC4242oo0OO0o0) {
            return 20;
        }
        if (obj instanceof InterfaceC4241oo0OO0o) {
            return 21;
        }
        return obj instanceof InterfaceC4243oo0OO0oO ? 22 : -1;
    }

    public static boolean OooOoo(Object obj) {
        return (obj instanceof Collection) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4852oooo0o));
    }

    public static boolean OooOoo0(Object obj, int i) {
        return (obj instanceof InterfaceC4232oo0OO) && OooOoOO(obj) == i;
    }

    public static boolean OooOooO(Object obj) {
        return (obj instanceof Iterable) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4857oooo0oO0));
    }

    public static boolean OooOooo(Object obj) {
        return (obj instanceof Iterator) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4856oooo0oO));
    }

    public static boolean Oooo0(Object obj) {
        return (obj instanceof Map.Entry) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4861oooo0oo0.OooO00o));
    }

    public static boolean Oooo000(Object obj) {
        return (obj instanceof List) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4858oooo0oOO));
    }

    public static boolean Oooo00O(Object obj) {
        return (obj instanceof ListIterator) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4859oooo0oOo));
    }

    public static boolean Oooo00o(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4861oooo0oo0));
    }

    public static boolean Oooo0O0(Object obj) {
        return (obj instanceof Set) && (!(obj instanceof InterfaceC4855oooo0o0o) || (obj instanceof InterfaceC4885ooooOOoO));
    }

    public static <T extends Throwable> T Oooo0OO(T t) {
        return (T) C4897ooooo0.OooOoo0(t, YB.class.getName());
    }

    public static void Oooo0o(Object obj, String str) {
        Oooo0oO((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static ClassCastException Oooo0o0(ClassCastException classCastException) {
        throw ((ClassCastException) Oooo0OO(classCastException));
    }

    public static void Oooo0oO(String str) {
        throw Oooo0o0(new ClassCastException(str));
    }
}
