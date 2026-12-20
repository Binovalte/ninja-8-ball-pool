package com.ninja.engine;

import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.aC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nTypeParameterReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeParameterReference.kt\nkotlin/jvm/internal/TypeParameterReference\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
@InterfaceC5048qt(version = "1.4")
public final class C1264aC implements InterfaceC4873ooooO0oO {

    @InterfaceC1993ka
    public static final OooO00o OooOo = new OooO00o(null);

    @InterfaceC0687Ja
    public final Object OooOOoo;

    @InterfaceC1993ka
    public final EnumC4878ooooOO0o OooOo0;

    @InterfaceC1993ka
    public final String OooOo00;
    public final boolean OooOo0O;

    @InterfaceC0687Ja
    public volatile List<? extends InterfaceC4871ooooO0Oo> OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.aC$OooO00o */
    public static final class OooO00o {

        /* JADX INFO: renamed from: com.ninja.engine.aC$OooO00o$OooO00o, reason: collision with other inner class name */
        public /* synthetic */ class C0079OooO00o {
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

        public OooO00o() {
        }

        @InterfaceC1993ka
        public final String OooO00o(@InterfaceC1993ka InterfaceC4873ooooO0oO interfaceC4873ooooO0oO) {
            String str;
            C4897ooooo0.OooOOOo(interfaceC4873ooooO0oO, "typeParameter");
            StringBuilder sb = new StringBuilder();
            int i = C0079OooO00o.OooO00o[interfaceC4873ooooO0oO.OooOO0O().ordinal()];
            if (i != 2) {
                str = i == 3 ? "out " : "in ";
                sb.append(interfaceC4873ooooO0oO.getName());
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "toString(...)");
                return string;
            }
            sb.append(str);
            sb.append(interfaceC4873ooooO0oO.getName());
            String string2 = sb.toString();
            C4897ooooo0.OooOOOO(string2, "toString(...)");
            return string2;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C1264aC(@InterfaceC0687Ja Object obj, @InterfaceC1993ka String str, @InterfaceC1993ka EnumC4878ooooOO0o enumC4878ooooOO0o, boolean z) {
        C4897ooooo0.OooOOOo(str, "name");
        C4897ooooo0.OooOOOo(enumC4878ooooOO0o, "variance");
        this.OooOOoo = obj;
        this.OooOo00 = str;
        this.OooOo0 = enumC4878ooooOO0o;
        this.OooOo0O = z;
    }

    public final void OooO0O0(@InterfaceC1993ka List<? extends InterfaceC4871ooooO0Oo> list) {
        C4897ooooo0.OooOOOo(list, "upperBounds");
        if (this.OooOo0o == null) {
            this.OooOo0o = list;
            return;
        }
        throw new IllegalStateException(("Upper bounds of type parameter '" + this + "' have already been initialized.").toString());
    }

    @Override // com.ninja.engine.InterfaceC4873ooooO0oO
    public boolean OooO0o() {
        return this.OooOo0O;
    }

    @Override // com.ninja.engine.InterfaceC4873ooooO0oO
    @InterfaceC1993ka
    public EnumC4878ooooOO0o OooOO0O() {
        return this.OooOo0;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof C1264aC) {
            C1264aC c1264aC = (C1264aC) obj;
            if (C4897ooooo0.OooO0oO(this.OooOOoo, c1264aC.OooOOoo) && C4897ooooo0.OooO0oO(getName(), c1264aC.getName())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ninja.engine.InterfaceC4873ooooO0oO
    @InterfaceC1993ka
    public String getName() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.InterfaceC4873ooooO0oO
    @InterfaceC1993ka
    public List<InterfaceC4871ooooO0Oo> getUpperBounds() {
        List list = this.OooOo0o;
        if (list != null) {
            return list;
        }
        List<InterfaceC4871ooooO0Oo> listOooOO0O = C3112o0oooOo.OooOO0O(C1906jl.OooOOOO(Object.class));
        this.OooOo0o = listOooOO0O;
        return listOooOO0O;
    }

    public int hashCode() {
        Object obj = this.OooOOoo;
        return ((obj != null ? obj.hashCode() : 0) * 31) + getName().hashCode();
    }

    @InterfaceC1993ka
    public String toString() {
        return OooOo.OooO00o(this);
    }

    public static /* synthetic */ void OooO00o() {
    }
}
