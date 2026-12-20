package com.ninja.engine;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: com.ninja.engine.ooOoO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4639ooOoO0o0 {
    public final OooO0OO OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0o0$OooO00o */
    @InterfaceC1300am(25)
    public static final class OooO00o implements OooO0OO {

        @InterfaceC1485da
        public final InputContentInfo OooO00o;

        public OooO00o(@InterfaceC1485da Uri uri, @InterfaceC1485da ClipDescription clipDescription, @InterfaceC0711Ka Uri uri2) {
            this.OooO00o = new InputContentInfo(uri, clipDescription, uri2);
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC0711Ka
        public Uri OooO00o() {
            return this.OooO00o.getLinkUri();
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC1485da
        public Uri OooO0O0() {
            return this.OooO00o.getContentUri();
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        public void OooO0OO() {
            this.OooO00o.requestPermission();
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC1485da
        public ClipDescription OooO0Oo() {
            return this.OooO00o.getDescription();
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        public void OooO0o() {
            this.OooO00o.releasePermission();
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC1485da
        public Object OooO0o0() {
            return this.OooO00o;
        }

        public OooO00o(@InterfaceC1485da Object obj) {
            this.OooO00o = (InputContentInfo) obj;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0o0$OooO0OO */
    public interface OooO0OO {
        @InterfaceC0711Ka
        Uri OooO00o();

        @InterfaceC1485da
        Uri OooO0O0();

        void OooO0OO();

        @InterfaceC1485da
        ClipDescription OooO0Oo();

        void OooO0o();

        @InterfaceC0711Ka
        Object OooO0o0();
    }

    public C4639ooOoO0o0(@InterfaceC1485da Uri uri, @InterfaceC1485da ClipDescription clipDescription, @InterfaceC0711Ka Uri uri2) {
        this.OooO00o = Build.VERSION.SDK_INT >= 25 ? new OooO00o(uri, clipDescription, uri2) : new OooO0O0(uri, clipDescription, uri2);
    }

    @InterfaceC0711Ka
    public static C4639ooOoO0o0 OooO0oO(@InterfaceC0711Ka Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new C4639ooOoO0o0(new OooO00o(obj));
        }
        return null;
    }

    @InterfaceC1485da
    public Uri OooO00o() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC1485da
    public ClipDescription OooO0O0() {
        return this.OooO00o.OooO0Oo();
    }

    @InterfaceC0711Ka
    public Uri OooO0OO() {
        return this.OooO00o.OooO00o();
    }

    public void OooO0Oo() {
        this.OooO00o.OooO0o();
    }

    @InterfaceC0711Ka
    public Object OooO0o() {
        return this.OooO00o.OooO0o0();
    }

    public void OooO0o0() {
        this.OooO00o.OooO0OO();
    }

    public C4639ooOoO0o0(@InterfaceC1485da OooO0OO oooO0OO) {
        this.OooO00o = oooO0OO;
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0o0$OooO0O0 */
    public static final class OooO0O0 implements OooO0OO {

        @InterfaceC1485da
        public final Uri OooO00o;

        @InterfaceC1485da
        public final ClipDescription OooO0O0;

        @InterfaceC0711Ka
        public final Uri OooO0OO;

        public OooO0O0(@InterfaceC1485da Uri uri, @InterfaceC1485da ClipDescription clipDescription, @InterfaceC0711Ka Uri uri2) {
            this.OooO00o = uri;
            this.OooO0O0 = clipDescription;
            this.OooO0OO = uri2;
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC0711Ka
        public Uri OooO00o() {
            return this.OooO0OO;
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC1485da
        public Uri OooO0O0() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC1485da
        public ClipDescription OooO0Oo() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        @InterfaceC0711Ka
        public Object OooO0o0() {
            return null;
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        public void OooO0OO() {
        }

        @Override // com.ninja.engine.C4639ooOoO0o0.OooO0OO
        public void OooO0o() {
        }
    }
}
