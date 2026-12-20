package com.ninja.engine;

import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.lH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC4821oooOooO0(name = "ViewTreeOnBackPressedDispatcherOwner")
public final class C2043lH {

    /* JADX INFO: renamed from: com.ninja.engine.lH$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<View, View> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final View OooOoO(@InterfaceC1993ka View view) {
            C4897ooooo0.OooOOOo(view, "it");
            Object parent = view.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.lH$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<View, InterfaceC0688Jb> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final InterfaceC0688Jb OooOoO(@InterfaceC1993ka View view) {
            C4897ooooo0.OooOOOo(view, "it");
            Object tag = view.getTag(C1292aj.OooO00o.OooO0O0);
            if (tag instanceof InterfaceC0688Jb) {
                return (InterfaceC0688Jb) tag;
            }
            return null;
        }
    }

    @InterfaceC4821oooOooO0(name = "get")
    @InterfaceC0687Ja
    public static final InterfaceC0688Jb OooO00o(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "<this>");
        return (InterfaceC0688Jb) C1911jq.o000000o(C1911jq.o000OoO(C1775hq.OooOOO(view, OooO00o.OooOo00), OooO0O0.OooOo00));
    }

    @InterfaceC4821oooOooO0(name = "set")
    public static final void OooO0O0(@InterfaceC1993ka View view, @InterfaceC1993ka InterfaceC0688Jb interfaceC0688Jb) {
        C4897ooooo0.OooOOOo(view, "<this>");
        C4897ooooo0.OooOOOo(interfaceC0688Jb, "onBackPressedDispatcherOwner");
        view.setTag(C1292aj.OooO00o.OooO0O0, interfaceC0688Jb);
    }
}
