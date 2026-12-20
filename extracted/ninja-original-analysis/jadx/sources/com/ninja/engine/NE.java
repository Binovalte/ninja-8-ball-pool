package com.ninja.engine;

import android.net.Uri;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class NE<Data> implements G6<Uri, Data> {
    public static final Set<String> OooO0O0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));
    public final G6<C4334oo0o0oo0, Data> OooO00o;

    public NE(G6<C4334oo0o0oo0, Data> g6) {
        this.OooO00o = g6;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return this.OooO00o.OooO0O0(new C4334oo0o0oo0(uri.toString()), i, i2, c0466Bc);
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return OooO0O0.contains(uri.getScheme());
    }

    public static class OooO00o implements H6<Uri, InputStream> {
        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, InputStream> OooO0o0(B7 b7) {
            return new NE(b7.OooO0Oo(C4334oo0o0oo0.class, InputStream.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
