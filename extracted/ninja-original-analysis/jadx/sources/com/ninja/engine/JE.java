package com.ninja.engine;

import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class JE<Data> implements G6<Uri, Data> {
    public static final Set<String> OooO0O0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));
    public final OooO0OO<Data> OooO00o;

    public interface OooO0OO<Data> {
        InterfaceC3414oO0oOo0<Data> OooO00o(Uri uri);
    }

    public JE(OooO0OO<Data> oooO0OO) {
        this.OooO00o = oooO0OO;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da Uri uri, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(uri), this.OooO00o.OooO00o(uri));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Uri uri) {
        return OooO0O0.contains(uri.getScheme());
    }

    public static final class OooO00o implements H6<Uri, AssetFileDescriptor>, OooO0OO<AssetFileDescriptor> {
        public final ContentResolver OooO00o;

        public OooO00o(ContentResolver contentResolver) {
            this.OooO00o = contentResolver;
        }

        @Override // com.ninja.engine.JE.OooO0OO
        public InterfaceC3414oO0oOo0<AssetFileDescriptor> OooO00o(Uri uri) {
            return new C2607o0O000oo(this.OooO00o, uri);
        }

        @Override // com.ninja.engine.H6
        public G6<Uri, AssetFileDescriptor> OooO0o0(B7 b7) {
            return new JE(this);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    public static class OooO0O0 implements H6<Uri, ParcelFileDescriptor>, OooO0OO<ParcelFileDescriptor> {
        public final ContentResolver OooO00o;

        public OooO0O0(ContentResolver contentResolver) {
            this.OooO00o = contentResolver;
        }

        @Override // com.ninja.engine.JE.OooO0OO
        public InterfaceC3414oO0oOo0<ParcelFileDescriptor> OooO00o(Uri uri) {
            return new C3945oOooO00o(this.OooO00o, uri);
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, ParcelFileDescriptor> OooO0o0(B7 b7) {
            return new JE(this);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.JE$OooO0Oo, reason: case insensitive filesystem */
    public static class C0679OooO0Oo implements H6<Uri, InputStream>, OooO0OO<InputStream> {
        public final ContentResolver OooO00o;

        public C0679OooO0Oo(ContentResolver contentResolver) {
            this.OooO00o = contentResolver;
        }

        @Override // com.ninja.engine.JE.OooO0OO
        public InterfaceC3414oO0oOo0<InputStream> OooO00o(Uri uri) {
            return new Hv(this.OooO00o, uri);
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Uri, InputStream> OooO0o0(B7 b7) {
            return new JE(this);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
