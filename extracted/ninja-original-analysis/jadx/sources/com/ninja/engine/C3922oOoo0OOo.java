package com.ninja.engine;

import java.util.Random;

/* JADX INFO: renamed from: com.ninja.engine.oOoo0OOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3922oOoo0OOo extends AbstractC0900Oooo0OO {

    @InterfaceC1993ka
    public final OooO00o OooOo0 = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.oOoo0OOo$OooO00o */
    public static final class OooO00o extends ThreadLocal<Random> {
        @Override // java.lang.ThreadLocal
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // com.ninja.engine.AbstractC0900Oooo0OO
    @InterfaceC1993ka
    public Random OooOOo() {
        Random random = this.OooOo0.get();
        C4897ooooo0.OooOOOO(random, "get(...)");
        return random;
    }
}
