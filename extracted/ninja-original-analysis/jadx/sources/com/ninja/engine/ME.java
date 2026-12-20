package com.ninja.engine;

import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ME implements G6<URL, InputStream> {
    public final G6<C4334oo0o0oo0, InputStream> OooO00o;

    public ME(G6<C4334oo0o0oo0, InputStream> g6) {
        this.OooO00o = g6;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<InputStream> OooO0O0(@InterfaceC1485da URL url, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return this.OooO00o.OooO0O0(new C4334oo0o0oo0(url), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da URL url) {
        return true;
    }

    public static class OooO00o implements H6<URL, InputStream> {
        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<URL, InputStream> OooO0o0(B7 b7) {
            return new ME(b7.OooO0Oo(C4334oo0o0oo0.class, InputStream.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
