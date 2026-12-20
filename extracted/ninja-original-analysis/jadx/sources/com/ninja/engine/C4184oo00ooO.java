package com.ninja.engine;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.oo00ooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C4184oo00ooO extends Iz {
    public Iz OooO0o0;

    public C4184oo00ooO(Iz iz) {
        if (iz == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.OooO0o0 = iz;
    }

    @Override // com.ninja.engine.Iz
    public Iz OooO(long j, TimeUnit timeUnit) {
        return this.OooO0o0.OooO(j, timeUnit);
    }

    @Override // com.ninja.engine.Iz
    public Iz OooO00o() {
        return this.OooO0o0.OooO00o();
    }

    @Override // com.ninja.engine.Iz
    public Iz OooO0O0() {
        return this.OooO0o0.OooO0O0();
    }

    @Override // com.ninja.engine.Iz
    public long OooO0Oo() {
        return this.OooO0o0.OooO0Oo();
    }

    @Override // com.ninja.engine.Iz
    public boolean OooO0o() {
        return this.OooO0o0.OooO0o();
    }

    @Override // com.ninja.engine.Iz
    public Iz OooO0o0(long j) {
        return this.OooO0o0.OooO0o0(j);
    }

    @Override // com.ninja.engine.Iz
    public void OooO0oo() throws IOException {
        this.OooO0o0.OooO0oo();
    }

    @Override // com.ninja.engine.Iz
    public long OooOO0() {
        return this.OooO0o0.OooOO0();
    }

    public final Iz OooOO0o() {
        return this.OooO0o0;
    }

    public final C4184oo00ooO OooOOO0(Iz iz) {
        if (iz == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.OooO0o0 = iz;
        return this;
    }
}
