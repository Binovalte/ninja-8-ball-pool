package com.ninja.engine;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.oOo000Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3774oOo000Oo {
    public static final String OooO0OO = "TREAT_AS_VIEW_TREE_APPEARING";
    public static final String OooO0Oo = "TREAT_AS_VIEW_TREE_APPEARED";
    public final Object OooO00o;
    public final View OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOo000Oo$OooO00o */
    @InterfaceC1300am(23)
    public static class OooO00o {
        public static Bundle OooO00o(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo000Oo$OooO0O0 */
    @InterfaceC1300am(29)
    public static class OooO0O0 {
        public static AutofillId OooO00o(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newAutofillId(autofillId, j);
        }

        public static ViewStructure OooO0O0(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        public static ViewStructure OooO0OO(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j);
        }

        public static void OooO0Oo(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        public static void OooO0o(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }

        public static void OooO0o0(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOo000Oo$OooO0OO */
    @InterfaceC1300am(34)
    public static class OooO0OO {
        public static void OooO00o(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    @InterfaceC1300am(29)
    public C3774oOo000Oo(@InterfaceC1485da ContentCaptureSession contentCaptureSession, @InterfaceC1485da View view) {
        this.OooO00o = contentCaptureSession;
        this.OooO0O0 = view;
    }

    @InterfaceC1300am(29)
    @InterfaceC1485da
    public static C3774oOo000Oo OooO0oO(@InterfaceC1485da ContentCaptureSession contentCaptureSession, @InterfaceC1485da View view) {
        return new C3774oOo000Oo(contentCaptureSession, view);
    }

    @InterfaceC0711Ka
    public AutofillId OooO00o(long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionOooO00o = C3252oO00ooO.OooO00o(this.OooO00o);
        C2678o0O0oo0o c2678o0O0oo0oOooo0o = C1864jG.Oooo0o(this.OooO0O0);
        Objects.requireNonNull(c2678o0O0oo0oOooo0o);
        return OooO0O0.OooO00o(contentCaptureSessionOooO00o, c2678o0O0oo0oOooo0o.OooO00o(), j);
    }

    @InterfaceC0711Ka
    public C1396cH OooO0O0(@InterfaceC1485da AutofillId autofillId, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return C1396cH.OooO0o(OooO0O0.OooO0OO(C3252oO00ooO.OooO00o(this.OooO00o), autofillId, j));
        }
        return null;
    }

    public void OooO0OO(@InterfaceC1485da AutofillId autofillId, @InterfaceC0711Ka CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            OooO0O0.OooO0o0(C3252oO00ooO.OooO00o(this.OooO00o), autofillId, charSequence);
        }
    }

    public void OooO0Oo(@InterfaceC1485da List<ViewStructure> list) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            OooO0OO.OooO00o(C3252oO00ooO.OooO00o(this.OooO00o), list);
            return;
        }
        if (i >= 29) {
            ViewStructure viewStructureOooO0O0 = OooO0O0.OooO0O0(C3252oO00ooO.OooO00o(this.OooO00o), this.OooO0O0);
            OooO00o.OooO00o(viewStructureOooO0O0).putBoolean(OooO0OO, true);
            OooO0O0.OooO0Oo(C3252oO00ooO.OooO00o(this.OooO00o), viewStructureOooO0O0);
            for (int i2 = 0; i2 < list.size(); i2++) {
                OooO0O0.OooO0Oo(C3252oO00ooO.OooO00o(this.OooO00o), C1332bH.OooO00o(list.get(i2)));
            }
            ViewStructure viewStructureOooO0O1 = OooO0O0.OooO0O0(C3252oO00ooO.OooO00o(this.OooO00o), this.OooO0O0);
            OooO00o.OooO00o(viewStructureOooO0O1).putBoolean(OooO0Oo, true);
            OooO0O0.OooO0Oo(C3252oO00ooO.OooO00o(this.OooO00o), viewStructureOooO0O1);
        }
    }

    @InterfaceC1300am(29)
    @InterfaceC1485da
    public ContentCaptureSession OooO0o() {
        return C3252oO00ooO.OooO00o(this.OooO00o);
    }

    public void OooO0o0(@InterfaceC1485da long[] jArr) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ContentCaptureSession contentCaptureSessionOooO00o = C3252oO00ooO.OooO00o(this.OooO00o);
            C2678o0O0oo0o c2678o0O0oo0oOooo0o = C1864jG.Oooo0o(this.OooO0O0);
            Objects.requireNonNull(c2678o0O0oo0oOooo0o);
            OooO0O0.OooO0o(contentCaptureSessionOooO00o, c2678o0O0oo0oOooo0o.OooO00o(), jArr);
            return;
        }
        if (i >= 29) {
            ViewStructure viewStructureOooO0O0 = OooO0O0.OooO0O0(C3252oO00ooO.OooO00o(this.OooO00o), this.OooO0O0);
            OooO00o.OooO00o(viewStructureOooO0O0).putBoolean(OooO0OO, true);
            OooO0O0.OooO0Oo(C3252oO00ooO.OooO00o(this.OooO00o), viewStructureOooO0O0);
            ContentCaptureSession contentCaptureSessionOooO00o2 = C3252oO00ooO.OooO00o(this.OooO00o);
            C2678o0O0oo0o c2678o0O0oo0oOooo0o2 = C1864jG.Oooo0o(this.OooO0O0);
            Objects.requireNonNull(c2678o0O0oo0oOooo0o2);
            OooO0O0.OooO0o(contentCaptureSessionOooO00o2, c2678o0O0oo0oOooo0o2.OooO00o(), jArr);
            ViewStructure viewStructureOooO0O1 = OooO0O0.OooO0O0(C3252oO00ooO.OooO00o(this.OooO00o), this.OooO0O0);
            OooO00o.OooO00o(viewStructureOooO0O1).putBoolean(OooO0Oo, true);
            OooO0O0.OooO0Oo(C3252oO00ooO.OooO00o(this.OooO00o), viewStructureOooO0O1);
        }
    }
}
