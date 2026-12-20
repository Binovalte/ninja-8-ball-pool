package com.ninja.engine;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nXorWowRandom.kt\nKotlin\n*S Kotlin\n*F\n+ 1 XorWowRandom.kt\nkotlin/random/XorWowRandom\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,60:1\n1#2:61\n*E\n"})
public final class FK extends AbstractC5369vk implements Serializable {

    @InterfaceC1993ka
    public static final OooO00o OooOoOO = new OooO00o(null);
    public static final long OooOoo0 = 0;
    public int OooOo;
    public int OooOo0;
    public int OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;

    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public FK(int i, int i2) {
        this(i, i2, 0, 0, ~i, (i << 10) ^ (i2 >>> 4));
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public int OooO0O0(int i) {
        return C5427wk.OooOO0(OooOO0o(), i);
    }

    @Override // com.ninja.engine.AbstractC5369vk
    public int OooOO0o() {
        int i = this.OooOo0;
        int i2 = i ^ (i >>> 2);
        this.OooOo0 = this.OooOo0O;
        this.OooOo0O = this.OooOo0o;
        this.OooOo0o = this.OooOo;
        int i3 = this.OooOoO0;
        this.OooOo = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.OooOoO0 = i4;
        int i5 = this.OooOoO + 362437;
        this.OooOoO = i5;
        return i4 + i5;
    }

    public FK(int i, int i2, int i3, int i4, int i5, int i6) {
        this.OooOo0 = i;
        this.OooOo0O = i2;
        this.OooOo0o = i3;
        this.OooOo = i4;
        this.OooOoO0 = i5;
        this.OooOoO = i6;
        if ((i | i2 | i3 | i4 | i5) == 0) {
            throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
        }
        for (int i7 = 0; i7 < 64; i7++) {
            OooOO0o();
        }
    }
}
