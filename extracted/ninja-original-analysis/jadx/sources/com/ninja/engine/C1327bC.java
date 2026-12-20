package com.ninja.engine;

import java.lang.annotation.Annotation;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.bC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.4")
public final class C1327bC implements InterfaceC4871ooooO0Oo {
    public static final int OooOo = 1;

    @InterfaceC1993ka
    public static final OooO00o OooOo0o = new OooO00o(null);
    public static final int OooOoO = 4;
    public static final int OooOoO0 = 2;

    @InterfaceC1993ka
    public final InterfaceC4851oooo0Ooo OooOOoo;

    @InterfaceC0687Ja
    public final InterfaceC4871ooooO0Oo OooOo0;

    @InterfaceC1993ka
    public final List<C4876ooooOO0> OooOo00;
    public final int OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.bC$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bC$OooO0O0 */
    public /* synthetic */ class OooO0O0 {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC4878ooooOO0o.values().length];
            try {
                iArr[EnumC4878ooooOO0o.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4878ooooOO0o.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4878ooooOO0o.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            OooO00o = iArr;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.bC$OooO0OO */
    public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<C4876ooooOO0, CharSequence> {
        public OooO0OO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final CharSequence OooOoO(@InterfaceC1993ka C4876ooooOO0 c4876ooooOO0) {
            C4897ooooo0.OooOOOo(c4876ooooOO0, "it");
            return C1327bC.this.OooOO0O(c4876ooooOO0);
        }
    }

    @InterfaceC5048qt(version = "1.6")
    public C1327bC(@InterfaceC1993ka InterfaceC4851oooo0Ooo interfaceC4851oooo0Ooo, @InterfaceC1993ka List<C4876ooooOO0> list, @InterfaceC0687Ja InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo, int i) {
        C4897ooooo0.OooOOOo(interfaceC4851oooo0Ooo, "classifier");
        C4897ooooo0.OooOOOo(list, "arguments");
        this.OooOOoo = interfaceC4851oooo0Ooo;
        this.OooOo00 = list;
        this.OooOo0 = interfaceC4871ooooO0Oo;
        this.OooOo0O = i;
    }

    public final String OooOO0O(C4876ooooOO0 c4876ooooOO0) {
        String strValueOf;
        StringBuilder sb;
        String str;
        if (c4876ooooOO0.OooO0oo() == null) {
            return "*";
        }
        InterfaceC4871ooooO0Oo interfaceC4871ooooO0OoOooO0oO = c4876ooooOO0.OooO0oO();
        C1327bC c1327bC = interfaceC4871ooooO0OoOooO0oO instanceof C1327bC ? (C1327bC) interfaceC4871ooooO0OoOooO0oO : null;
        if (c1327bC == null || (strValueOf = c1327bC.OooOOOO(true)) == null) {
            strValueOf = String.valueOf(c4876ooooOO0.OooO0oO());
        }
        int i = OooO0O0.OooO00o[c4876ooooOO0.OooO0oo().ordinal()];
        if (i == 1) {
            return strValueOf;
        }
        if (i == 2) {
            sb = new StringBuilder();
            str = "in ";
        } else {
            if (i != 3) {
                throw new Y9();
            }
            sb = new StringBuilder();
            str = "out ";
        }
        sb.append(str);
        sb.append(strValueOf);
        return sb.toString();
    }

    public final String OooOOOO(boolean z) {
        String name;
        InterfaceC4851oooo0Ooo interfaceC4851oooo0OooOooooO0 = OooooO0();
        InterfaceC4849oooo0Oo0 interfaceC4849oooo0Oo0 = interfaceC4851oooo0OooOooooO0 instanceof InterfaceC4849oooo0Oo0 ? (InterfaceC4849oooo0Oo0) interfaceC4851oooo0OooOooooO0 : null;
        Class<?> clsOooO0Oo = interfaceC4849oooo0Oo0 != null ? C4812oooOoOo.OooO0Oo(interfaceC4849oooo0Oo0) : null;
        if (clsOooO0Oo == null) {
            name = OooooO0().toString();
        } else if ((this.OooOo0O & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsOooO0Oo.isArray()) {
            name = OooOOoo(clsOooO0Oo);
        } else if (z && clsOooO0Oo.isPrimitive()) {
            InterfaceC4851oooo0Ooo interfaceC4851oooo0OooOooooO1 = OooooO0();
            C4897ooooo0.OooOOO(interfaceC4851oooo0OooOooooO1, "null cannot be cast to non-null type kotlin.reflect.KClass<*>");
            name = C4812oooOoOo.OooO0oO((InterfaceC4849oooo0Oo0) interfaceC4851oooo0OooOooooO1).getName();
        } else {
            name = clsOooO0Oo.getName();
        }
        String str = name + (OoooOoo().isEmpty() ? "" : C3124o0ooooo0.o00OO00o(OoooOoo(), ", ", "<", ">", 0, null, new OooO0OO(), 24, null)) + (OooOo() ? "?" : "");
        InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo = this.OooOo0;
        if (!(interfaceC4871ooooO0Oo instanceof C1327bC)) {
            return str;
        }
        String strOooOOOO = ((C1327bC) interfaceC4871ooooO0Oo).OooOOOO(true);
        if (C4897ooooo0.OooO0oO(strOooOOOO, str)) {
            return str;
        }
        if (C4897ooooo0.OooO0oO(strOooOOOO, str + '?')) {
            return str + '!';
        }
        return '(' + str + ".." + strOooOOOO + ')';
    }

    public final String OooOOoo(Class<?> cls) {
        if (C4897ooooo0.OooO0oO(cls, boolean[].class)) {
            return "kotlin.BooleanArray";
        }
        if (C4897ooooo0.OooO0oO(cls, char[].class)) {
            return "kotlin.CharArray";
        }
        if (C4897ooooo0.OooO0oO(cls, byte[].class)) {
            return "kotlin.ByteArray";
        }
        if (C4897ooooo0.OooO0oO(cls, short[].class)) {
            return "kotlin.ShortArray";
        }
        if (C4897ooooo0.OooO0oO(cls, int[].class)) {
            return "kotlin.IntArray";
        }
        if (C4897ooooo0.OooO0oO(cls, float[].class)) {
            return "kotlin.FloatArray";
        }
        if (C4897ooooo0.OooO0oO(cls, long[].class)) {
            return "kotlin.LongArray";
        }
        return C4897ooooo0.OooO0oO(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    @Override // com.ninja.engine.InterfaceC4871ooooO0Oo
    public boolean OooOo() {
        return (this.OooOo0O & 1) != 0;
    }

    public final int OooOo0o() {
        return this.OooOo0O;
    }

    @InterfaceC0687Ja
    public final InterfaceC4871ooooO0Oo OooOoO() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.InterfaceC4871ooooO0Oo
    @InterfaceC1993ka
    public List<C4876ooooOO0> OoooOoo() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC4871ooooO0Oo
    @InterfaceC1993ka
    public InterfaceC4851oooo0Ooo OooooO0() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.InterfaceC4846oooo0OOO
    @InterfaceC1993ka
    public List<Annotation> Oooooo0() {
        return C3114o0oooOoO.Oooo00o();
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C1327bC) {
            C1327bC c1327bC = (C1327bC) obj;
            if (C4897ooooo0.OooO0oO(OooooO0(), c1327bC.OooooO0()) && C4897ooooo0.OooO0oO(OoooOoo(), c1327bC.OoooOoo()) && C4897ooooo0.OooO0oO(this.OooOo0, c1327bC.OooOo0) && this.OooOo0O == c1327bC.OooOo0O) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((OooooO0().hashCode() * 31) + OoooOoo().hashCode()) * 31) + this.OooOo0O;
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOOOO(false) + C1906jl.OooO0O0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1327bC(@InterfaceC1993ka InterfaceC4851oooo0Ooo interfaceC4851oooo0Ooo, @InterfaceC1993ka List<C4876ooooOO0> list, boolean z) {
        this(interfaceC4851oooo0Ooo, list, null, z ? 1 : 0);
        C4897ooooo0.OooOOOo(interfaceC4851oooo0Ooo, "classifier");
        C4897ooooo0.OooOOOo(list, "arguments");
    }

    @InterfaceC5048qt(version = "1.6")
    public static /* synthetic */ void OooOoO0() {
    }

    @InterfaceC5048qt(version = "1.6")
    public static /* synthetic */ void OooOoo0() {
    }
}
