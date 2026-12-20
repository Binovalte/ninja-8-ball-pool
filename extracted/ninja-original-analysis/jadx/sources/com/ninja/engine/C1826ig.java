package com.ninja.engine;

import java.io.Serializable;
import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.ig, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1826ig extends AbstractC0900Oooo0OO implements Serializable {

    @InterfaceC1993ka
    public static final OooO00o OooOo0O = new OooO00o(null);
    public static final long OooOo0o = 0;

    @InterfaceC1993ka
    public final Random OooOo0;

    /* JADX INFO: renamed from: com.ninja.engine.ig$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C1826ig(@InterfaceC1993ka Random random) {
        C4897ooooo0.OooOOOo(random, "impl");
        this.OooOo0 = random;
    }

    @Override // com.ninja.engine.AbstractC0900Oooo0OO
    @InterfaceC1993ka
    public Random OooOOo() {
        return this.OooOo0;
    }
}
