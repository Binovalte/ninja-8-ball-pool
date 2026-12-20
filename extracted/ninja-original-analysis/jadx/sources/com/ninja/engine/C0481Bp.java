package com.ninja.engine;

import javax.annotation.Nullable;

/* JADX INFO: renamed from: com.ninja.engine.Bp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0481Bp {
    public static final int OooO = 1024;
    public static final int OooO0oo = 8192;
    public final byte[] OooO00o;
    public int OooO0O0;
    public int OooO0OO;
    public boolean OooO0Oo;
    public C0481Bp OooO0o;
    public boolean OooO0o0;
    public C0481Bp OooO0oO;

    public C0481Bp() {
        this.OooO00o = new byte[8192];
        this.OooO0o0 = true;
        this.OooO0Oo = false;
    }

    public final void OooO00o() {
        C0481Bp c0481Bp = this.OooO0oO;
        if (c0481Bp == this) {
            throw new IllegalStateException();
        }
        if (c0481Bp.OooO0o0) {
            int i = this.OooO0OO - this.OooO0O0;
            if (i > (8192 - c0481Bp.OooO0OO) + (c0481Bp.OooO0Oo ? 0 : c0481Bp.OooO0O0)) {
                return;
            }
            OooO0oO(c0481Bp, i);
            OooO0O0();
            C0560Ep.OooO00o(this);
        }
    }

    @Nullable
    public final C0481Bp OooO0O0() {
        C0481Bp c0481Bp = this.OooO0o;
        C0481Bp c0481Bp2 = c0481Bp != this ? c0481Bp : null;
        C0481Bp c0481Bp3 = this.OooO0oO;
        c0481Bp3.OooO0o = c0481Bp;
        this.OooO0o.OooO0oO = c0481Bp3;
        this.OooO0o = null;
        this.OooO0oO = null;
        return c0481Bp2;
    }

    public final C0481Bp OooO0OO(C0481Bp c0481Bp) {
        c0481Bp.OooO0oO = this;
        c0481Bp.OooO0o = this.OooO0o;
        this.OooO0o.OooO0oO = c0481Bp;
        this.OooO0o = c0481Bp;
        return c0481Bp;
    }

    public final C0481Bp OooO0Oo() {
        this.OooO0Oo = true;
        return new C0481Bp(this.OooO00o, this.OooO0O0, this.OooO0OO, true, false);
    }

    public final C0481Bp OooO0o() {
        return new C0481Bp((byte[]) this.OooO00o.clone(), this.OooO0O0, this.OooO0OO, false, true);
    }

    public final C0481Bp OooO0o0(int i) {
        C0481Bp c0481BpOooO0O0;
        if (i <= 0 || i > this.OooO0OO - this.OooO0O0) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            c0481BpOooO0O0 = OooO0Oo();
        } else {
            c0481BpOooO0O0 = C0560Ep.OooO0O0();
            System.arraycopy(this.OooO00o, this.OooO0O0, c0481BpOooO0O0.OooO00o, 0, i);
        }
        c0481BpOooO0O0.OooO0OO = c0481BpOooO0O0.OooO0O0 + i;
        this.OooO0O0 += i;
        this.OooO0oO.OooO0OO(c0481BpOooO0O0);
        return c0481BpOooO0O0;
    }

    public final void OooO0oO(C0481Bp c0481Bp, int i) {
        if (!c0481Bp.OooO0o0) {
            throw new IllegalArgumentException();
        }
        int i2 = c0481Bp.OooO0OO;
        if (i2 + i > 8192) {
            if (c0481Bp.OooO0Oo) {
                throw new IllegalArgumentException();
            }
            int i3 = c0481Bp.OooO0O0;
            if ((i2 + i) - i3 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = c0481Bp.OooO00o;
            System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
            c0481Bp.OooO0OO -= c0481Bp.OooO0O0;
            c0481Bp.OooO0O0 = 0;
        }
        System.arraycopy(this.OooO00o, this.OooO0O0, c0481Bp.OooO00o, c0481Bp.OooO0OO, i);
        c0481Bp.OooO0OO += i;
        this.OooO0O0 += i;
    }

    public C0481Bp(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.OooO00o = bArr;
        this.OooO0O0 = i;
        this.OooO0OO = i2;
        this.OooO0Oo = z;
        this.OooO0o0 = z2;
    }
}
