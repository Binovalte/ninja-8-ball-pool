package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.OooOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.3")
@InterfaceC3495oOO0O0o(message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead.")
@InterfaceC3880oOoOoO0
public abstract class AbstractC0885OooOoO implements Dz.OooO0OO {

    @InterfaceC1993ka
    public final EnumC3670oOOo0O0O OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.OooOoO$OooO00o */
    public static final class OooO00o implements InterfaceC3346oO0Ooo0o {
        public final double OooOOoo;
        public final long OooOo0;

        @InterfaceC1993ka
        public final AbstractC0885OooOoO OooOo00;

        public OooO00o(double d, AbstractC0885OooOoO abstractC0885OooOoO, long j) {
            C4897ooooo0.OooOOOo(abstractC0885OooOoO, "timeSource");
            this.OooOOoo = d;
            this.OooOo00 = abstractC0885OooOoO;
            this.OooOo0 = j;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: OooO */
        public int compareTo(@InterfaceC1993ka InterfaceC3346oO0Ooo0o interfaceC3346oO0Ooo0o) {
            return InterfaceC3346oO0Ooo0o.OooO00o.OooO00o(this, interfaceC3346oO0Ooo0o);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        @InterfaceC1993ka
        public InterfaceC3346oO0Ooo0o OooO00o(long j) {
            return InterfaceC3346oO0Ooo0o.OooO00o.OooO0Oo(this, j);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        @InterfaceC1993ka
        public InterfaceC3346oO0Ooo0o OooO0O0(long j) {
            return new OooO00o(this.OooOOoo, this.OooOo00, C3664oOOo00o0.Oooooo(this.OooOo0, j), null);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        public boolean OooO0OO() {
            return InterfaceC3346oO0Ooo0o.OooO00o.OooO0OO(this);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        public long OooO0Oo() {
            return C3664oOOo00o0.Oooooo0(C3668oOOo0O0.ooOO(this.OooOo00.OooO0OO() - this.OooOOoo, this.OooOo00.OooO0O0()), this.OooOo0);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        public boolean OooO0o0() {
            return InterfaceC3346oO0Ooo0o.OooO00o.OooO0O0(this);
        }

        @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o
        public long OooO0oO(@InterfaceC1993ka InterfaceC3346oO0Ooo0o interfaceC3346oO0Ooo0o) {
            C4897ooooo0.OooOOOo(interfaceC3346oO0Ooo0o, "other");
            if (interfaceC3346oO0Ooo0o instanceof OooO00o) {
                OooO00o oooO00o = (OooO00o) interfaceC3346oO0Ooo0o;
                if (C4897ooooo0.OooO0oO(this.OooOo00, oooO00o.OooOo00)) {
                    if (C3664oOOo00o0.OooOOo(this.OooOo0, oooO00o.OooOo0) && C3664oOOo00o0.OooooO0(this.OooOo0)) {
                        return C3664oOOo00o0.OooOo00.OoooOOO();
                    }
                    long jOooooo0 = C3664oOOo00o0.Oooooo0(this.OooOo0, oooO00o.OooOo0);
                    long jOoOO = C3668oOOo0O0.ooOO(this.OooOOoo - oooO00o.OooOOoo, this.OooOo00.OooO0O0());
                    return C3664oOOo00o0.OooOOo(jOoOO, C3664oOOo00o0.o0Oo0oo(jOooooo0)) ? C3664oOOo00o0.OooOo00.OoooOOO() : C3664oOOo00o0.Oooooo(jOoOO, jOooooo0);
                }
            }
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + this + " and " + interfaceC3346oO0Ooo0o);
        }

        @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o
        public boolean equals(@InterfaceC0687Ja Object obj) {
            return (obj instanceof OooO00o) && C4897ooooo0.OooO0oO(this.OooOo00, ((OooO00o) obj).OooOo00) && C3664oOOo00o0.OooOOo(OooO0oO((InterfaceC3346oO0Ooo0o) obj), C3664oOOo00o0.OooOo00.OoooOOO());
        }

        @Override // com.ninja.engine.InterfaceC3346oO0Ooo0o
        public int hashCode() {
            return C3664oOOo00o0.OoooOoO(C3664oOOo00o0.Oooooo(C3668oOOo0O0.ooOO(this.OooOOoo, this.OooOo00.OooO0O0()), this.OooOo0));
        }

        @InterfaceC1993ka
        public String toString() {
            return "DoubleTimeMark(" + this.OooOOoo + C3671oOOo0OO.OooO0oo(this.OooOo00.OooO0O0()) + " + " + ((Object) C3664oOOo00o0.o0ooOO0(this.OooOo0)) + ", " + this.OooOo00 + ')';
        }

        public /* synthetic */ OooO00o(double d, AbstractC0885OooOoO abstractC0885OooOoO, long j, C3469oOO000oo c3469oOO000oo) {
            this(d, abstractC0885OooOoO, j);
        }
    }

    public AbstractC0885OooOoO(@InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        this.OooO0O0 = enumC3670oOOo0O0O;
    }

    @Override // com.ninja.engine.Dz
    @InterfaceC1993ka
    public InterfaceC3346oO0Ooo0o OooO00o() {
        return new OooO00o(OooO0OO(), this, C3664oOOo00o0.OooOo00.OoooOOO(), null);
    }

    @InterfaceC1993ka
    public final EnumC3670oOOo0O0O OooO0O0() {
        return this.OooO0O0;
    }

    public abstract double OooO0OO();
}
