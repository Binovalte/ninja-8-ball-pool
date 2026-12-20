package com.ninja.engine;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.Gm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0600Gm<Data> implements G6<Integer, Data> {
    public static final String OooO0OO = "ResourceLoader";
    public final G6<Uri, Data> OooO00o;
    public final Resources OooO0O0;

    public C0600Gm(Resources resources, G6<Uri, Data> g6) {
        this.OooO0O0 = resources;
        this.OooO00o = g6;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da Integer num, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        Uri uriOooO0Oo = OooO0Oo(num);
        if (uriOooO0Oo == null) {
            return null;
        }
        return this.OooO00o.OooO0O0(uriOooO0Oo, i, i2, c0466Bc);
    }

    @InterfaceC0711Ka
    public final Uri OooO0Oo(Integer num) {
        try {
            return Uri.parse("android.resource://" + this.OooO0O0.getResourcePackageName(num.intValue()) + '/' + this.OooO0O0.getResourceTypeName(num.intValue()) + '/' + this.OooO0O0.getResourceEntryName(num.intValue()));
        } catch (Resources.NotFoundException unused) {
            if (!Log.isLoggable(OooO0OO, 5)) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Received invalid resource id: ");
            sb.append(num);
            return null;
        }
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Integer num) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gm$OooO00o */
    public static final class OooO00o implements H6<Integer, AssetFileDescriptor> {
        public final Resources OooO00o;

        public OooO00o(Resources resources) {
            this.OooO00o = resources;
        }

        @Override // com.ninja.engine.H6
        public G6<Integer, AssetFileDescriptor> OooO0o0(B7 b7) {
            return new C0600Gm(this.OooO00o, b7.OooO0Oo(Uri.class, AssetFileDescriptor.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gm$OooO0O0 */
    @Deprecated
    public static class OooO0O0 implements H6<Integer, ParcelFileDescriptor> {
        public final Resources OooO00o;

        public OooO0O0(Resources resources) {
            this.OooO00o = resources;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Integer, ParcelFileDescriptor> OooO0o0(B7 b7) {
            return new C0600Gm(this.OooO00o, b7.OooO0Oo(Uri.class, ParcelFileDescriptor.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gm$OooO0OO */
    public static class OooO0OO implements H6<Integer, InputStream> {
        public final Resources OooO00o;

        public OooO0OO(Resources resources) {
            this.OooO00o = resources;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Integer, InputStream> OooO0o0(B7 b7) {
            return new C0600Gm(this.OooO00o, b7.OooO0Oo(Uri.class, InputStream.class));
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Gm$OooO0Oo, reason: case insensitive filesystem */
    public static class C0601OooO0Oo implements H6<Integer, Uri> {
        public final Resources OooO00o;

        public C0601OooO0Oo(Resources resources) {
            this.OooO00o = resources;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Integer, Uri> OooO0o0(B7 b7) {
            return new C0600Gm(this.OooO00o, C1973kE.OooO0OO());
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
