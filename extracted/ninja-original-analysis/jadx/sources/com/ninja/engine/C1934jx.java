package com.ninja.engine;

import android.content.res.Resources;

/* JADX INFO: renamed from: com.ninja.engine.jx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1934jx {

    @InterfaceC1993ka
    public static final OooO00o OooO0o0 = new OooO00o(null);
    public final int OooO00o;
    public final int OooO0O0;
    public final int OooO0OO;

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<Resources, Boolean> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.jx$OooO00o */
    public static final class OooO00o {

        /* JADX INFO: renamed from: com.ninja.engine.jx$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0083OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Resources, Boolean> {
            public static final C0083OooO00o OooOo00 = new C0083OooO00o();

            public C0083OooO00o() {
                super(1);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(@InterfaceC1993ka Resources resources) {
                C4897ooooo0.OooOOOo(resources, "resources");
                return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.jx$OooO00o$OooO0O0 */
        public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<Resources, Boolean> {
            public static final OooO0O0 OooOo00 = new OooO0O0();

            public OooO0O0() {
                super(1);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(@InterfaceC1993ka Resources resources) {
                C4897ooooo0.OooOOOo(resources, "<anonymous parameter 0>");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.jx$OooO00o$OooO0OO */
        public static final class OooO0OO extends O000OO0O implements InterfaceC4234oo0OO00<Resources, Boolean> {
            public static final OooO0OO OooOo00 = new OooO0OO();

            public OooO0OO() {
                super(1);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            @InterfaceC1993ka
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public final Boolean OooOoO(@InterfaceC1993ka Resources resources) {
                C4897ooooo0.OooOOOo(resources, "<anonymous parameter 0>");
                return Boolean.FALSE;
            }
        }

        public OooO00o() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ C1934jx OooO0OO(OooO00o oooO00o, int i, int i2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i3, Object obj) {
            if ((i3 & 4) != 0) {
                interfaceC4234oo0OO00 = C0083OooO00o.OooOo00;
            }
            return oooO00o.OooO0O0(i, i2, interfaceC4234oo0OO00);
        }

        @InterfaceC4832oooo000O
        @InterfaceC4823oooOooOo
        @InterfaceC1993ka
        public final C1934jx OooO00o(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
            return OooO0OO(this, i, i2, null, 4, null);
        }

        @InterfaceC4832oooo000O
        @InterfaceC4823oooOooOo
        @InterfaceC1993ka
        public final C1934jx OooO0O0(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Resources, Boolean> interfaceC4234oo0OO00) {
            C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "detectDarkMode");
            return new C1934jx(i, i2, 0, interfaceC4234oo0OO00, null);
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C1934jx OooO0Oo(@InterfaceC3158oO0000O int i) {
            return new C1934jx(i, i, 2, OooO0O0.OooOo00, null);
        }

        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C1934jx OooO0o0(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
            return new C1934jx(i, i2, 1, OooO0OO.OooOo00, null);
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1934jx(int i, int i2, int i3, InterfaceC4234oo0OO00<? super Resources, Boolean> interfaceC4234oo0OO00) {
        this.OooO00o = i;
        this.OooO0O0 = i2;
        this.OooO0OO = i3;
        this.OooO0Oo = interfaceC4234oo0OO00;
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C1934jx OooO(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        return OooO0o0.OooO0o0(i, i2);
    }

    @InterfaceC4832oooo000O
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final C1934jx OooO00o(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2) {
        return OooO0o0.OooO00o(i, i2);
    }

    @InterfaceC4832oooo000O
    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public static final C1934jx OooO0O0(@InterfaceC3158oO0000O int i, @InterfaceC3158oO0000O int i2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Resources, Boolean> interfaceC4234oo0OO00) {
        return OooO0o0.OooO0O0(i, i2, interfaceC4234oo0OO00);
    }

    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C1934jx OooO0OO(@InterfaceC3158oO0000O int i) {
        return OooO0o0.OooO0Oo(i);
    }

    public final int OooO0Oo() {
        return this.OooO0O0;
    }

    public final int OooO0o() {
        return this.OooO0OO;
    }

    @InterfaceC1993ka
    public final InterfaceC4234oo0OO00<Resources, Boolean> OooO0o0() {
        return this.OooO0Oo;
    }

    public final int OooO0oO(boolean z) {
        return z ? this.OooO0O0 : this.OooO00o;
    }

    public final int OooO0oo(boolean z) {
        if (this.OooO0OO == 0) {
            return 0;
        }
        return z ? this.OooO0O0 : this.OooO00o;
    }

    public /* synthetic */ C1934jx(int i, int i2, int i3, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, C3469oOO000oo c3469oOO000oo) {
        this(i, i2, i3, interfaceC4234oo0OO00);
    }
}
