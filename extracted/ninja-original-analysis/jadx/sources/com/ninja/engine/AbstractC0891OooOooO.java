package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.OooOooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5048qt(version = "1.9")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public abstract class AbstractC0891OooOooO implements Dz.OooO0OO {

    @InterfaceC1993ka
    public final EnumC3670oOOo0O0O OooO0O0;

    @InterfaceC1993ka
    public final O00O0O0 OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.OooOooO$OooO00o */
    @InterfaceC1585eu({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,199:1\n80#2:200\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/AbstractLongTimeSource$LongTimeMark\n*L\n67#1:200\n*E\n"})
    public static final class OooO00o implements InterfaceC3346oO0Ooo0o {
        public final long OooOOoo;
        public final long OooOo0;

        @InterfaceC1993ka
        public final AbstractC0891OooOooO OooOo00;

        public OooO00o(long j, AbstractC0891OooOooO abstractC0891OooOooO, long j2) {
            C4897ooooo0.OooOOOo(abstractC0891OooOooO, "timeSource");
            this.OooOOoo = j;
            this.OooOo00 = abstractC0891OooOooO;
            this.OooOo0 = j2;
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
            EnumC3670oOOo0O0O enumC3670oOOo0O0OOooO0Oo = this.OooOo00.OooO0Oo();
            if (C3664oOOo00o0.OooooO0(j)) {
                return new OooO00o(C3704oOOoO0o0.OooO0Oo(this.OooOOoo, enumC3670oOOo0O0OOooO0Oo, j), this.OooOo00, C3664oOOo00o0.OooOo00.OoooOOO(), null);
            }
            long jO0OOO0o = C3664oOOo00o0.o0OOO0o(j, enumC3670oOOo0O0OOooO0Oo);
            long jOooooo = C3664oOOo00o0.Oooooo(C3664oOOo00o0.Oooooo0(j, jO0OOO0o), this.OooOo0);
            long jOooO0Oo = C3704oOOoO0o0.OooO0Oo(this.OooOOoo, enumC3670oOOo0O0OOooO0Oo, jO0OOO0o);
            long jO0OOO0o2 = C3664oOOo00o0.o0OOO0o(jOooooo, enumC3670oOOo0O0OOooO0Oo);
            long jOooO0Oo2 = C3704oOOoO0o0.OooO0Oo(jOooO0Oo, enumC3670oOOo0O0OOooO0Oo, jO0OOO0o2);
            long jOooooo0 = C3664oOOo00o0.Oooooo0(jOooooo, jO0OOO0o2);
            long jOooo0oo = C3664oOOo00o0.Oooo0oo(jOooooo0);
            if (jOooO0Oo2 != 0 && jOooo0oo != 0 && (jOooO0Oo2 ^ jOooo0oo) < 0) {
                long jO00O0O = C3668oOOo0O0.o00O0O(C5515y5.o000oOoO(jOooo0oo), enumC3670oOOo0O0OOooO0Oo);
                jOooO0Oo2 = C3704oOOoO0o0.OooO0Oo(jOooO0Oo2, enumC3670oOOo0O0OOooO0Oo, jO00O0O);
                jOooooo0 = C3664oOOo00o0.Oooooo0(jOooooo0, jO00O0O);
            }
            if ((1 | (jOooO0Oo2 - 1)) == Long.MAX_VALUE) {
                jOooooo0 = C3664oOOo00o0.OooOo00.OoooOOO();
            }
            return new OooO00o(jOooO0Oo2, this.OooOo00, jOooooo0, null);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        public boolean OooO0OO() {
            return InterfaceC3346oO0Ooo0o.OooO00o.OooO0OO(this);
        }

        @Override // com.ninja.engine.InterfaceC5578yz
        public long OooO0Oo() {
            return C3664oOOo00o0.Oooooo0(C3704oOOoO0o0.OooO0oo(this.OooOo00.OooO0OO(), this.OooOOoo, this.OooOo00.OooO0Oo()), this.OooOo0);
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
                    return C3664oOOo00o0.Oooooo(C3704oOOoO0o0.OooO0oo(this.OooOOoo, oooO00o.OooOOoo, this.OooOo00.OooO0Oo()), C3664oOOo00o0.Oooooo0(this.OooOo0, oooO00o.OooOo0));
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
            return (C3664oOOo00o0.OoooOoO(this.OooOo0) * 37) + C4038oo00000.OooO00o(this.OooOOoo);
        }

        @InterfaceC1993ka
        public String toString() {
            return "LongTimeMark(" + this.OooOOoo + C3671oOOo0OO.OooO0oo(this.OooOo00.OooO0Oo()) + " + " + ((Object) C3664oOOo00o0.o0ooOO0(this.OooOo0)) + ", " + this.OooOo00 + ')';
        }

        public /* synthetic */ OooO00o(long j, AbstractC0891OooOooO abstractC0891OooOooO, long j2, C3469oOO000oo c3469oOO000oo) {
            this(j, abstractC0891OooOooO, j2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.OooOooO$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4236oo0OO00o<Long> {
        public OooO0O0() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Long OooOO0O() {
            return Long.valueOf(AbstractC0891OooOooO.this.OooO0o());
        }
    }

    public AbstractC0891OooOooO(@InterfaceC1993ka EnumC3670oOOo0O0O enumC3670oOOo0O0O) {
        C4897ooooo0.OooOOOo(enumC3670oOOo0O0O, "unit");
        this.OooO0O0 = enumC3670oOOo0O0O;
        this.OooO0OO = O00Oo000.OooO00o(new OooO0O0());
    }

    @Override // com.ninja.engine.Dz
    @InterfaceC1993ka
    public InterfaceC3346oO0Ooo0o OooO00o() {
        return new OooO00o(OooO0OO(), this, C3664oOOo00o0.OooOo00.OoooOOO(), null);
    }

    public final long OooO0OO() {
        return OooO0o() - OooO0o0();
    }

    @InterfaceC1993ka
    public final EnumC3670oOOo0O0O OooO0Oo() {
        return this.OooO0O0;
    }

    public abstract long OooO0o();

    public final long OooO0o0() {
        return ((Number) this.OooO0OO.getValue()).longValue();
    }
}
