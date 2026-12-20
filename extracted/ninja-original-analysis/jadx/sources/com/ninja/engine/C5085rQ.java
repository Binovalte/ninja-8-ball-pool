package com.ninja.engine;

import android.content.Context;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: renamed from: com.ninja.engine.rQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C5085rQ {

    @InterfaceC0711Ka
    public Context OooO00o;
    public URL OooO0O0;

    @InterfaceC0711Ka
    public XP OooO0OO;

    @InterfaceC1485da
    public OooO00o OooO0Oo = OooO00o.POST;

    /* JADX INFO: renamed from: com.ninja.engine.rQ$OooO00o */
    public enum OooO00o {
        POST,
        GET
    }

    public C5085rQ(@InterfaceC0711Ka Context context, @InterfaceC1485da String str, @InterfaceC1485da XP xp, @InterfaceC1485da OooO00o oooO00o) {
        OooO0OO(context, OooO00o(str), xp, oooO00o);
    }

    @InterfaceC0711Ka
    public final URL OooO00o(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public void OooO0O0(@InterfaceC0711Ka Context context, @InterfaceC1485da String str, @InterfaceC0711Ka XP xp, @InterfaceC1485da OooO00o oooO00o) {
        OooO0OO(context, OooO00o(str), xp, oooO00o);
    }

    public final void OooO0OO(Context context, URL url, XP xp, OooO00o oooO00o) {
        this.OooO00o = context;
        this.OooO0O0 = url;
        this.OooO0OO = xp;
        this.OooO0Oo = oooO00o;
    }

    public void OooO0Oo(@InterfaceC1485da String str, @InterfaceC0711Ka XP xp, @InterfaceC1485da OooO00o oooO00o) {
        OooO0OO(null, OooO00o(str), xp, oooO00o);
    }

    public C5085rQ(@InterfaceC1485da String str, @InterfaceC0711Ka XP xp, @InterfaceC1485da OooO00o oooO00o) {
        OooO0OO(null, OooO00o(str), xp, oooO00o);
    }
}
