package com.ninja.engine;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.ninja.engine.jl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1906jl {
    public static final C2004kl OooO00o;
    public static final String OooO0O0 = " (Kotlin reflection is not available)";
    public static final InterfaceC4849oooo0Oo0[] OooO0OO;

    static {
        C2004kl c2004kl = null;
        try {
            c2004kl = (C2004kl) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (c2004kl == null) {
            c2004kl = new C2004kl();
        }
        OooO00o = c2004kl;
        OooO0OO = new InterfaceC4849oooo0Oo0[0];
    }

    @InterfaceC5048qt(version = "1.6")
    public static InterfaceC4871ooooO0Oo OooO(InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        return OooO00o.OooO0oO(interfaceC4871ooooO0Oo);
    }

    public static InterfaceC4849oooo0Oo0 OooO00o(Class cls) {
        return OooO00o.OooO00o(cls);
    }

    public static InterfaceC4849oooo0Oo0 OooO0O0(Class cls, String str) {
        return OooO00o.OooO0O0(cls, str);
    }

    public static InterfaceC4853oooo0o0 OooO0OO(C4259oo0OOoo0 c4259oo0OOoo0) {
        return OooO00o.OooO0OO(c4259oo0OOoo0);
    }

    public static InterfaceC4849oooo0Oo0 OooO0Oo(Class cls) {
        return OooO00o.OooO0Oo(cls);
    }

    public static InterfaceC4849oooo0Oo0[] OooO0o(Class[] clsArr) {
        int length = clsArr.length;
        if (length == 0) {
            return OooO0OO;
        }
        InterfaceC4849oooo0Oo0[] interfaceC4849oooo0Oo0Arr = new InterfaceC4849oooo0Oo0[length];
        for (int i = 0; i < length; i++) {
            interfaceC4849oooo0Oo0Arr[i] = OooO0Oo(clsArr[i]);
        }
        return interfaceC4849oooo0Oo0Arr;
    }

    public static InterfaceC4849oooo0Oo0 OooO0o0(Class cls, String str) {
        return OooO00o.OooO0o0(cls, str);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4854oooo0o00 OooO0oO(Class cls) {
        return OooO00o.OooO0o(cls, "");
    }

    public static InterfaceC4854oooo0o00 OooO0oo(Class cls, String str) {
        return OooO00o.OooO0o(cls, str);
    }

    public static InterfaceC4862oooo0ooO OooOO0(AbstractC5147s8 abstractC5147s8) {
        return OooO00o.OooO0oo(abstractC5147s8);
    }

    public static InterfaceC4827oooo OooOO0O(AbstractC5268u8 abstractC5268u8) {
        return OooO00o.OooO(abstractC5268u8);
    }

    public static InterfaceC4864ooooO00 OooOO0o(AbstractC5394w8 abstractC5394w8) {
        return OooO00o.OooOO0(abstractC5394w8);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOOO(InterfaceC4851oooo0Ooo interfaceC4851oooo0Ooo) {
        return OooO00o.OooOOoo(interfaceC4851oooo0Ooo, Collections.emptyList(), true);
    }

    @InterfaceC5048qt(version = "1.6")
    public static InterfaceC4871ooooO0Oo OooOOO0(InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        return OooO00o.OooOO0O(interfaceC4871ooooO0Oo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOOOO(Class cls) {
        return OooO00o.OooOOoo(OooO0Oo(cls), Collections.emptyList(), true);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOOOo(Class cls, C4876ooooOO0 c4876ooooOO0) {
        return OooO00o.OooOOoo(OooO0Oo(cls), Collections.singletonList(c4876ooooOO0), true);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOOo(Class cls, C4876ooooOO0... c4876ooooOO0Arr) {
        return OooO00o.OooOOoo(OooO0Oo(cls), C2585o0O000o.oo0o0oO(c4876ooooOO0Arr), true);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOOo0(Class cls, C4876ooooOO0 c4876ooooOO0, C4876ooooOO0 c4876ooooOO1) {
        return OooO00o.OooOOoo(OooO0Oo(cls), Arrays.asList(c4876ooooOO0, c4876ooooOO1), true);
    }

    @InterfaceC5048qt(version = "1.6")
    public static InterfaceC4871ooooO0Oo OooOOoo(InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo, InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo2) {
        return OooO00o.OooOO0o(interfaceC4871ooooO0Oo, interfaceC4871ooooO0Oo2);
    }

    @InterfaceC5048qt(version = "1.1")
    public static String OooOo(O000OO0O o000oo0o) {
        return OooO00o.OooOOo0(o000oo0o);
    }

    public static InterfaceC4868ooooO0O OooOo0(AbstractC2001ki abstractC2001ki) {
        return OooO00o.OooOOO(abstractC2001ki);
    }

    public static InterfaceC4863ooooO0 OooOo00(AbstractC1828ii abstractC1828ii) {
        return OooO00o.OooOOO0(abstractC1828ii);
    }

    public static InterfaceC4870ooooO0OO OooOo0O(AbstractC2134mi abstractC2134mi) {
        return OooO00o.OooOOOO(abstractC2134mi);
    }

    @InterfaceC5048qt(version = "1.3")
    public static String OooOo0o(InterfaceC4250oo0OOo interfaceC4250oo0OOo) {
        return OooO00o.OooOOOo(interfaceC4250oo0OOo);
    }

    @InterfaceC5048qt(version = "1.4")
    public static void OooOoO(InterfaceC4873ooooO0oO interfaceC4873ooooO0oO, InterfaceC4871ooooO0Oo... interfaceC4871ooooO0OoArr) {
        OooO00o.OooOOo(interfaceC4873ooooO0oO, C2585o0O000o.oo0o0oO(interfaceC4871ooooO0OoArr));
    }

    @InterfaceC5048qt(version = "1.4")
    public static void OooOoO0(InterfaceC4873ooooO0oO interfaceC4873ooooO0oO, InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        OooO00o.OooOOo(interfaceC4873ooooO0oO, Collections.singletonList(interfaceC4871ooooO0Oo));
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOoOO(InterfaceC4851oooo0Ooo interfaceC4851oooo0Ooo) {
        return OooO00o.OooOOoo(interfaceC4851oooo0Ooo, Collections.emptyList(), false);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOoo(Class cls, C4876ooooOO0 c4876ooooOO0) {
        return OooO00o.OooOOoo(OooO0Oo(cls), Collections.singletonList(c4876ooooOO0), false);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOoo0(Class cls) {
        return OooO00o.OooOOoo(OooO0Oo(cls), Collections.emptyList(), false);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOooO(Class cls, C4876ooooOO0 c4876ooooOO0, C4876ooooOO0 c4876ooooOO1) {
        return OooO00o.OooOOoo(OooO0Oo(cls), Arrays.asList(c4876ooooOO0, c4876ooooOO1), false);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4871ooooO0Oo OooOooo(Class cls, C4876ooooOO0... c4876ooooOO0Arr) {
        return OooO00o.OooOOoo(OooO0Oo(cls), C2585o0O000o.oo0o0oO(c4876ooooOO0Arr), false);
    }

    @InterfaceC5048qt(version = "1.4")
    public static InterfaceC4873ooooO0oO Oooo000(Object obj, String str, EnumC4878ooooOO0o enumC4878ooooOO0o, boolean z) {
        return OooO00o.OooOo00(obj, str, enumC4878ooooOO0o, z);
    }
}
