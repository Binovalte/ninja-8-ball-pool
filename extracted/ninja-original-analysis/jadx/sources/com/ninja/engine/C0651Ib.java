package com.ninja.engine;

import androidx.activity.OnBackPressedDispatcher;

/* JADX INFO: renamed from: com.ninja.engine.Ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0651Ib {

    /* JADX INFO: renamed from: com.ninja.engine.Ib$OooO00o */
    public static final class OooO00o extends AbstractC0588Gb {
        public final /* synthetic */ InterfaceC4234oo0OO00<AbstractC0588Gb, C1736hE> OooO0Oo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(boolean z, InterfaceC4234oo0OO00<? super AbstractC0588Gb, C1736hE> interfaceC4234oo0OO00) {
            super(z);
            this.OooO0Oo = interfaceC4234oo0OO00;
        }

        @Override // com.ninja.engine.AbstractC0588Gb
        public void OooO0Oo() {
            this.OooO0Oo.OooOoO(this);
        }
    }

    @InterfaceC1993ka
    public static final AbstractC0588Gb OooO00o(@InterfaceC1993ka OnBackPressedDispatcher onBackPressedDispatcher, @InterfaceC0687Ja O0O000O o0o000o, boolean z, @InterfaceC1993ka InterfaceC4234oo0OO00<? super AbstractC0588Gb, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(onBackPressedDispatcher, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "onBackPressed");
        OooO00o oooO00o = new OooO00o(z, interfaceC4234oo0OO00);
        if (o0o000o != null) {
            onBackPressedDispatcher.OooO0oo(o0o000o, oooO00o);
        } else {
            onBackPressedDispatcher.OooO(oooO00o);
        }
        return oooO00o;
    }

    public static /* synthetic */ AbstractC0588Gb OooO0O0(OnBackPressedDispatcher onBackPressedDispatcher, O0O000O o0o000o, boolean z, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            o0o000o = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return OooO00o(onBackPressedDispatcher, o0o000o, z, interfaceC4234oo0OO00);
    }
}
