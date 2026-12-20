package com.ninja.engine;

import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class O00000O0 extends Random {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);
    public static final long OooOo0O = 0;

    @InterfaceC1993ka
    public final AbstractC5369vk OooOOoo;
    public boolean OooOo00;

    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public O00000O0(@InterfaceC1993ka AbstractC5369vk abstractC5369vk) {
        C4897ooooo0.OooOOOo(abstractC5369vk, "impl");
        this.OooOOoo = abstractC5369vk;
    }

    @InterfaceC1993ka
    public final AbstractC5369vk OooO00o() {
        return this.OooOOoo;
    }

    @Override // java.util.Random
    public int next(int i) {
        return this.OooOOoo.OooO0O0(i);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return this.OooOOoo.OooO0OO();
    }

    @Override // java.util.Random
    public void nextBytes(@InterfaceC1993ka byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "bytes");
        this.OooOOoo.OooO0o0(bArr);
    }

    @Override // java.util.Random
    public double nextDouble() {
        return this.OooOOoo.OooO0oo();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return this.OooOOoo.OooOO0O();
    }

    @Override // java.util.Random
    public int nextInt() {
        return this.OooOOoo.OooOO0o();
    }

    @Override // java.util.Random
    public long nextLong() {
        return this.OooOOoo.OooOOOO();
    }

    @Override // java.util.Random
    public void setSeed(long j) {
        if (this.OooOo00) {
            throw new UnsupportedOperationException("Setting seed is not supported.");
        }
        this.OooOo00 = true;
    }

    @Override // java.util.Random
    public int nextInt(int i) {
        return this.OooOOoo.OooOOO0(i);
    }
}
