package com.ninja.engine;

import java.io.Closeable;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.ninja.engine.oOoOOOoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3848oOoOOOoO extends AbstractC3343oO0Ooo implements Closeable {

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);

    /* JADX INFO: renamed from: com.ninja.engine.oOoOOOoO$OooO00o */
    @InterfaceC4564ooOOOooo
    public static final class OooO00o extends AbstractC0886OooOoO0<AbstractC3343oO0Ooo, AbstractC3848oOoOOOoO> {

        /* JADX INFO: renamed from: com.ninja.engine.oOoOOOoO$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0111OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<InterfaceC3333oO0OoO.OooO0O0, AbstractC3848oOoOOOoO> {
            public static final C0111OooO00o OooOo00 = new C0111OooO00o();

            public C0111OooO00o() {
                super(1);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC0687Ja
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final AbstractC3848oOoOOOoO OooOoO(@InterfaceC1993ka InterfaceC3333oO0OoO.OooO0O0 oooO0O0) {
                if (oooO0O0 instanceof AbstractC3848oOoOOOoO) {
                    return (AbstractC3848oOoOOOoO) oooO0O0;
                }
                return null;
            }
        }

        public OooO00o() {
            super(AbstractC3343oO0Ooo.OooOo00, C0111OooO00o.OooOo00);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public abstract void close();

    @InterfaceC1993ka
    public abstract Executor o0000o0O();
}
