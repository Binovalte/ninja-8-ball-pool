package com.ninja.engine;

import android.view.View;

/* JADX INFO: renamed from: com.ninja.engine.kH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC4821oooOooO0(name = "ViewTreeLifecycleOwner")
public final class C1976kH {

    /* JADX INFO: renamed from: com.ninja.engine.kH$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<View, View> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final View OooOoO(@InterfaceC1993ka View view) {
            C4897ooooo0.OooOOOo(view, "currentView");
            Object parent = view.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.kH$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<View, O0O000O> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final O0O000O OooOoO(@InterfaceC1993ka View view) {
            C4897ooooo0.OooOOOo(view, "viewParent");
            Object tag = view.getTag(C5368vj.OooO00o.OooO00o);
            if (tag instanceof O0O000O) {
                return (O0O000O) tag;
            }
            return null;
        }
    }

    @InterfaceC4821oooOooO0(name = "get")
    @InterfaceC0687Ja
    public static final O0O000O OooO00o(@InterfaceC1993ka View view) {
        C4897ooooo0.OooOOOo(view, "<this>");
        return (O0O000O) C1911jq.o000000o(C1911jq.o000OoO(C1775hq.OooOOO(view, OooO00o.OooOo00), OooO0O0.OooOo00));
    }

    @InterfaceC4821oooOooO0(name = "set")
    public static final void OooO0O0(@InterfaceC1993ka View view, @InterfaceC0687Ja O0O000O o0o000o) {
        C4897ooooo0.OooOOOo(view, "<this>");
        view.setTag(C5368vj.OooO00o.OooO00o, o0o000o);
    }
}
