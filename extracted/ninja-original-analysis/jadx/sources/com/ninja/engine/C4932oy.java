package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nTimeSources.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n+ 2 longSaturatedMath.kt\nkotlin/time/LongSaturatedMathKt\n*L\n1#1,199:1\n80#2:200\n80#2:201\n*S KotlinDebug\n*F\n+ 1 TimeSources.kt\nkotlin/time/TestTimeSource\n*L\n173#1:200\n180#1:201\n*E\n"})
@InterfaceC5048qt(version = "1.9")
@InterfaceC1610fI(markerClass = {InterfaceC3880oOoOoO0.class})
public final class C4932oy extends AbstractC0891OooOooO {
    public long OooO0Oo;

    public C4932oy() {
        super(EnumC3670oOOo0O0O.NANOSECONDS);
        OooO00o();
    }

    @Override // com.ninja.engine.AbstractC0891OooOooO
    public long OooO0o() {
        return this.OooO0Oo;
    }

    public final void OooO0oO(long j) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.OooO0Oo + C3671oOOo0OO.OooO0oo(OooO0Oo()) + " is advanced by " + ((Object) C3664oOOo00o0.o0ooOO0(j)) + '.');
    }

    public final void OooO0oo(long j) {
        long jOo000o = C3664oOOo00o0.oo000o(j, OooO0Oo());
        if (((jOo000o - 1) | 1) != Long.MAX_VALUE) {
            long j2 = this.OooO0Oo;
            long j3 = j2 + jOo000o;
            if ((jOo000o ^ j2) >= 0 && (j2 ^ j3) < 0) {
                OooO0oO(j);
            }
            this.OooO0Oo = j3;
            return;
        }
        long jOooOOOo = C3664oOOo00o0.OooOOOo(j, 2);
        if ((1 | (C3664oOOo00o0.oo000o(jOooOOOo, OooO0Oo()) - 1)) == Long.MAX_VALUE) {
            OooO0oO(j);
            return;
        }
        long j4 = this.OooO0Oo;
        try {
            OooO0oo(jOooOOOo);
            OooO0oo(C3664oOOo00o0.Oooooo0(j, jOooOOOo));
        } catch (IllegalStateException e) {
            this.OooO0Oo = j4;
            throw e;
        }
    }
}
