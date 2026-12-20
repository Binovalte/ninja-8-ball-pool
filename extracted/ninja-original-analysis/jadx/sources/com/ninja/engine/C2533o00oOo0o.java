package com.ninja.engine;

import android.content.Context;

/* JADX INFO: renamed from: com.ninja.engine.o00oOo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2533o00oOo0o {

    @InterfaceC1993ka
    public static final String OooO0O0 = "AppManager";

    @InterfaceC1993ka
    public static final C2533o00oOo0o OooO00o = new C2533o00oOo0o();

    @InterfaceC1993ka
    public static final O00O0O0 OooO0OO = O00Oo000.OooO00o(OooO00o.OooOo00);

    /* JADX INFO: renamed from: com.ninja.engine.o00oOo0o$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<C2761o0OOoO0o> {
        public static final OooO00o OooOo00 = new OooO00o();

        public OooO00o() {
            super(0);
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C2761o0OOoO0o OooOO0O() {
            try {
                return new C2761o0OOoO0o();
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder();
                sb.append("Error creating BlackBoxLoader: ");
                sb.append(message);
                return new C2761o0OOoO0o();
            }
        }
    }

    @InterfaceC1993ka
    public static final C2761o0OOoO0o OooO0OO() {
        return (C2761o0OOoO0o) OooO0OO.getValue();
    }

    public final void OooO00o(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        try {
            OooO0OO().OooO0oO(context);
            OooO0OO().OooO0o();
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error in doAttachBaseContext: ");
            sb.append(message);
        }
    }

    public final void OooO0O0(@InterfaceC1993ka Context context) {
        C4897ooooo0.OooOOOo(context, "context");
        try {
            OooO0OO().OooO0oo(context);
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder();
            sb.append("Error in doOnCreate: ");
            sb.append(message);
        }
    }

    @InterfaceC4832oooo000O
    public static /* synthetic */ void OooO0Oo() {
    }
}
