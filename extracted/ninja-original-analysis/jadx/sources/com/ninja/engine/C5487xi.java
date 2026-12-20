package com.ninja.engine;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C5487xi extends Iz {
    public boolean OooO0o;
    public Iz OooO0o0;
    public long OooO0oO;
    public long OooO0oo;

    public void OooOO0o() {
        this.OooO0o0.OooO(this.OooO0oo, TimeUnit.NANOSECONDS);
        if (this.OooO0o) {
            this.OooO0o0.OooO0o0(this.OooO0oO);
        } else {
            this.OooO0o0.OooO00o();
        }
    }

    public void OooOOO0(Iz iz) {
        long jOooO0Oo;
        this.OooO0o0 = iz;
        boolean zOooO0o = iz.OooO0o();
        this.OooO0o = zOooO0o;
        this.OooO0oO = zOooO0o ? iz.OooO0Oo() : -1L;
        long jOooOO0 = iz.OooOO0();
        this.OooO0oo = jOooOO0;
        iz.OooO(Iz.OooO0oO(jOooOO0, OooOO0()), TimeUnit.NANOSECONDS);
        if (this.OooO0o && OooO0o()) {
            jOooO0Oo = Math.min(OooO0Oo(), this.OooO0oO);
        } else if (!OooO0o()) {
            return;
        } else {
            jOooO0Oo = OooO0Oo();
        }
        iz.OooO0o0(jOooO0Oo);
    }
}
