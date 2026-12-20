package com.ninja.engine;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.o0O00O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2609o0O00O0<Data> implements G6<Uri, Data> {
    public static final String OooO0OO = "android_asset";
    public static final String OooO0Oo = "file:///android_asset/";
    public static final int OooO0o0 = 22;
    public final AssetManager OooO00o;
    public final OooO00o<Data> OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O0$OooO00o */
    public interface OooO00o<Data> {
        InterfaceC3414oO0oOo0<Data> OooO00o(AssetManager assetManager, String str);
    }

    public C2609o0O00O0(AssetManager assetManager, OooO00o<Data> oooO00o) {
        this.OooO00o = assetManager;
        this.OooO0O0 = oooO00o;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(uri), this.OooO0O0.OooO00o(this.OooO00o, uri.toString().substring(OooO0o0)));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && OooO0OO.equals(uri.getPathSegments().get(0));
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O0$OooO0O0 */
    public static class OooO0O0 implements H6<Uri, AssetFileDescriptor>, OooO00o<AssetFileDescriptor> {
        public final AssetManager OooO00o;

        public OooO0O0(AssetManager assetManager) {
            this.OooO00o = assetManager;
        }

        @Override // com.ninja.engine.C2609o0O00O0.OooO00o
        public InterfaceC3414oO0oOo0<AssetFileDescriptor> OooO00o(AssetManager assetManager, String str) {
            return new C3944oOooO00O(assetManager, str);
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, AssetFileDescriptor> OooO0o0(B7 b7) {
            return new C2609o0O00O0(this.OooO00o, this);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0O00O0$OooO0OO */
    public static class OooO0OO implements H6<Uri, InputStream>, OooO00o<InputStream> {
        public final AssetManager OooO00o;

        public OooO0OO(AssetManager assetManager) {
            this.OooO00o = assetManager;
        }

        @Override // com.ninja.engine.C2609o0O00O0.OooO00o
        public InterfaceC3414oO0oOo0<InputStream> OooO00o(AssetManager assetManager, String str) {
            return new Av(assetManager, str);
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, InputStream> OooO0o0(B7 b7) {
            return new C2609o0O00O0(this.OooO00o, this);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
