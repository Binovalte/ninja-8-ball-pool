package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.ooooOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.1")
public final class C4876ooooOO0 {

    @InterfaceC1993ka
    public static final OooO00o OooO0OO = new OooO00o(null);

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public static final C4876ooooOO0 OooO0Oo = new C4876ooooOO0(null, null);

    @InterfaceC0687Ja
    public final EnumC4878ooooOO0o OooO00o;

    @InterfaceC0687Ja
    public final InterfaceC4871ooooO0Oo OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.ooooOO0$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C4876ooooOO0 OooO00o(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
            C4897ooooo0.OooOOOo(interfaceC4871ooooO0Oo, "type");
            return new C4876ooooOO0(EnumC4878ooooOO0o.IN, interfaceC4871ooooO0Oo);
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C4876ooooOO0 OooO0O0(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
            C4897ooooo0.OooOOOo(interfaceC4871ooooO0Oo, "type");
            return new C4876ooooOO0(EnumC4878ooooOO0o.OUT, interfaceC4871ooooO0Oo);
        }

        @InterfaceC1993ka
        public final C4876ooooOO0 OooO0OO() {
            return C4876ooooOO0.OooO0Oo;
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C4876ooooOO0 OooO0o0(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
            C4897ooooo0.OooOOOo(interfaceC4871ooooO0Oo, "type");
            return new C4876ooooOO0(EnumC4878ooooOO0o.INVARIANT, interfaceC4871ooooO0Oo);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }

        @InterfaceC5299ui
        public static /* synthetic */ void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooooOO0$OooO0O0 */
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

    public C4876ooooOO0(@InterfaceC0687Ja EnumC4878ooooOO0o enumC4878ooooOO0o, @InterfaceC0687Ja InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        String str;
        this.OooO00o = enumC4878ooooOO0o;
        this.OooO0O0 = interfaceC4871ooooO0Oo;
        if ((enumC4878ooooOO0o == null) == (interfaceC4871ooooO0Oo == null)) {
            return;
        }
        if (enumC4878ooooOO0o == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + enumC4878ooooOO0o + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C4876ooooOO0 OooO(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        return OooO0OO.OooO0o0(interfaceC4871ooooO0Oo);
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C4876ooooOO0 OooO0OO(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        return OooO0OO.OooO00o(interfaceC4871ooooO0Oo);
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C4876ooooOO0 OooO0o(@InterfaceC1993ka InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        return OooO0OO.OooO0O0(interfaceC4871ooooO0Oo);
    }

    public static /* synthetic */ C4876ooooOO0 OooO0o0(C4876ooooOO0 c4876ooooOO0, EnumC4878ooooOO0o enumC4878ooooOO0o, InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo, int i, Object obj) {
        if ((i & 1) != 0) {
            enumC4878ooooOO0o = c4876ooooOO0.OooO00o;
        }
        if ((i & 2) != 0) {
            interfaceC4871ooooO0Oo = c4876ooooOO0.OooO0O0;
        }
        return c4876ooooOO0.OooO0Oo(enumC4878ooooOO0o, interfaceC4871ooooO0Oo);
    }

    @InterfaceC0687Ja
    public final EnumC4878ooooOO0o OooO00o() {
        return this.OooO00o;
    }

    @InterfaceC0687Ja
    public final InterfaceC4871ooooO0Oo OooO0O0() {
        return this.OooO0O0;
    }

    @InterfaceC1993ka
    public final C4876ooooOO0 OooO0Oo(@InterfaceC0687Ja EnumC4878ooooOO0o enumC4878ooooOO0o, @InterfaceC0687Ja InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo) {
        return new C4876ooooOO0(enumC4878ooooOO0o, interfaceC4871ooooO0Oo);
    }

    @InterfaceC0687Ja
    public final InterfaceC4871ooooO0Oo OooO0oO() {
        return this.OooO0O0;
    }

    @InterfaceC0687Ja
    public final EnumC4878ooooOO0o OooO0oo() {
        return this.OooO00o;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4876ooooOO0)) {
            return false;
        }
        C4876ooooOO0 c4876ooooOO0 = (C4876ooooOO0) obj;
        return this.OooO00o == c4876ooooOO0.OooO00o && C4897ooooo0.OooO0oO(this.OooO0O0, c4876ooooOO0.OooO0O0);
    }

    public int hashCode() {
        EnumC4878ooooOO0o enumC4878ooooOO0o = this.OooO00o;
        int iHashCode = (enumC4878ooooOO0o == null ? 0 : enumC4878ooooOO0o.hashCode()) * 31;
        InterfaceC4871ooooO0Oo interfaceC4871ooooO0Oo = this.OooO0O0;
        return iHashCode + (interfaceC4871ooooO0Oo != null ? interfaceC4871ooooO0Oo.hashCode() : 0);
    }

    @InterfaceC1993ka
    public String toString() {
        StringBuilder sb;
        String str;
        EnumC4878ooooOO0o enumC4878ooooOO0o = this.OooO00o;
        int i = enumC4878ooooOO0o == null ? -1 : OooO0O0.OooO00o[enumC4878ooooOO0o.ordinal()];
        if (i == -1) {
            return "*";
        }
        if (i == 1) {
            return String.valueOf(this.OooO0O0);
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
        sb.append(this.OooO0O0);
        return sb.toString();
    }
}
