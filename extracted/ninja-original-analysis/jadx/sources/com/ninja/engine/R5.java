package com.ninja.engine;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class R5 implements G6<Uri, InputStream> {
    public final Context OooO00o;

    public R5(Context context) {
        this.OooO00o = context.getApplicationContext();
    }

    @Override // com.ninja.engine.G6
    @InterfaceC0711Ka
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<InputStream> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        if (Q5.OooO0o0(i, i2) && OooO0o0(c0466Bc)) {
            return new G6.OooO00o<>(new C4015ob(uri), C2224nz.OooO0oO(this.OooO00o, uri));
        }
        return null;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return Q5.OooO0Oo(uri);
    }

    public final boolean OooO0o0(C0466Bc c0466Bc) {
        Long l = (Long) c0466Bc.OooO0OO(C1466dG.OooO0oO);
        return l != null && l.longValue() == -1;
    }

    public static class OooO00o implements H6<Uri, InputStream> {
        public final Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, InputStream> OooO0o0(B7 b7) {
            return new R5(this.OooO00o);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
