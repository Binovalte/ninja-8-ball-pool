package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: renamed from: com.ninja.engine.ooOoO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class C4636ooOoO0Oo {
    public static final String OooO = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    public static final String OooO00o = "InputConnectionCompat";
    public static final String OooO0O0 = "androidx.core.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
    public static final String OooO0OO = "android.support.v13.view.inputmethod.InputConnectionCompat.COMMIT_CONTENT";
    public static final String OooO0Oo = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    public static final String OooO0o = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    public static final String OooO0o0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_URI";
    public static final String OooO0oO = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_DESCRIPTION";
    public static final String OooO0oo = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_LINK_URI";
    public static final String OooOO0 = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    public static final String OooOO0O = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_OPTS";
    public static final String OooOO0o = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    public static final String OooOOO = "androidx.core.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final String OooOOO0 = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_FLAGS";
    public static final String OooOOOO = "android.support.v13.view.inputmethod.InputConnectionCompat.CONTENT_RESULT_RECEIVER";
    public static final int OooOOOo = 1;
    public static final String OooOOo0 = "androidx.core.view.extra.INPUT_CONTENT_INFO";

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0Oo$OooO00o */
    public class OooO00o extends InputConnectionWrapper {
        public final /* synthetic */ InterfaceC4637OooO0Oo OooO00o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(InputConnection inputConnection, boolean z, InterfaceC4637OooO0Oo interfaceC4637OooO0Oo) {
            super(inputConnection, z);
            this.OooO00o = interfaceC4637OooO0Oo;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
            if (this.OooO00o.OooO00o(C4639ooOoO0o0.OooO0oO(inputContentInfo), i, bundle)) {
                return true;
            }
            return super.commitContent(inputContentInfo, i, bundle);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0Oo$OooO0O0 */
    public class OooO0O0 extends InputConnectionWrapper {
        public final /* synthetic */ InterfaceC4637OooO0Oo OooO00o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(InputConnection inputConnection, boolean z, InterfaceC4637OooO0Oo interfaceC4637OooO0Oo) {
            super(inputConnection, z);
            this.OooO00o = interfaceC4637OooO0Oo;
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean performPrivateCommand(String str, Bundle bundle) {
            if (C4636ooOoO0Oo.OooO0o(str, bundle, this.OooO00o)) {
                return true;
            }
            return super.performPrivateCommand(str, bundle);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0Oo$OooO0OO */
    @InterfaceC1300am(25)
    public static class OooO0OO {
        public static boolean OooO00o(InputConnection inputConnection, InputContentInfo inputContentInfo, int i, Bundle bundle) {
            return inputConnection.commitContent(inputContentInfo, i, bundle);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ooOoO0Oo$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC4637OooO0Oo {
        boolean OooO00o(@InterfaceC1485da C4639ooOoO0o0 c4639ooOoO0o0, int i, @InterfaceC0711Ka Bundle bundle);
    }

    @Deprecated
    public C4636ooOoO0Oo() {
    }

    public static boolean OooO0O0(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo, @InterfaceC1485da C4639ooOoO0o0 c4639ooOoO0o0, int i, @InterfaceC0711Ka Bundle bundle) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 25) {
            return OooO0OO.OooO00o(inputConnection, C4633ooOoO0O.OooO00o(c4639ooOoO0o0.OooO0o()), i, bundle);
        }
        int iOooO0o0 = C3726oOOoOoo.OooO0o0(editorInfo);
        if (iOooO0o0 != 2) {
            z = false;
            if (iOooO0o0 != 3 && iOooO0o0 != 4) {
                return false;
            }
        } else {
            z = true;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(z ? OooO0o0 : OooO0Oo, c4639ooOoO0o0.OooO00o());
        bundle2.putParcelable(z ? OooO0oO : OooO0o, c4639ooOoO0o0.OooO0O0());
        bundle2.putParcelable(z ? OooO : OooO0oo, c4639ooOoO0o0.OooO0OO());
        bundle2.putInt(z ? OooOOO0 : OooOO0o, i);
        bundle2.putParcelable(z ? OooOO0O : OooOO0, bundle);
        return inputConnection.performPrivateCommand(z ? OooO0OO : OooO0O0, bundle2);
    }

    @InterfaceC1485da
    public static InterfaceC4637OooO0Oo OooO0OO(@InterfaceC1485da final View view) {
        C1827ih.OooOO0o(view);
        return new InterfaceC4637OooO0Oo() { // from class: com.ninja.engine.ooOoO0OO
            @Override // com.ninja.engine.C4636ooOoO0Oo.InterfaceC4637OooO0Oo
            public final boolean OooO00o(C4639ooOoO0o0 c4639ooOoO0o0, int i, Bundle bundle) {
                return C4636ooOoO0Oo.OooO0oO(view, c4639ooOoO0o0, i, bundle);
            }
        };
    }

    @InterfaceC1485da
    public static InputConnection OooO0Oo(@InterfaceC1485da View view, @InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo) {
        return OooO0o0(inputConnection, editorInfo, OooO0OO(view));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public static boolean OooO0o(@InterfaceC0711Ka String str, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da InterfaceC4637OooO0Oo interfaceC4637OooO0Oo) throws Throwable {
        boolean z;
        ResultReceiver resultReceiver;
        ?? OooO00o2 = 0;
        OooO00o2 = 0;
        if (bundle == null) {
            return false;
        }
        if (TextUtils.equals(OooO0O0, str)) {
            z = false;
        } else {
            if (!TextUtils.equals(OooO0OO, str)) {
                return false;
            }
            z = true;
        }
        try {
            ResultReceiver resultReceiver2 = (ResultReceiver) bundle.getParcelable(z ? OooOOOO : OooOOO);
            try {
                Uri uri = (Uri) bundle.getParcelable(z ? OooO0o0 : OooO0Oo);
                ClipDescription clipDescription = (ClipDescription) bundle.getParcelable(z ? OooO0oO : OooO0o);
                Uri uri2 = (Uri) bundle.getParcelable(z ? OooO : OooO0oo);
                int i = bundle.getInt(z ? OooOOO0 : OooOO0o);
                Bundle bundle2 = (Bundle) bundle.getParcelable(z ? OooOO0O : OooOO0);
                if (uri != null && clipDescription != null) {
                    OooO00o2 = interfaceC4637OooO0Oo.OooO00o(new C4639ooOoO0o0(uri, clipDescription, uri2), i, bundle2);
                }
                if (resultReceiver2 != 0) {
                    resultReceiver2.send(OooO00o2, null);
                }
                return OooO00o2;
            } catch (Throwable th) {
                th = th;
                resultReceiver = resultReceiver2;
                if (resultReceiver != null) {
                    resultReceiver.send(0, null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            resultReceiver = null;
        }
    }

    @InterfaceC1485da
    @Deprecated
    public static InputConnection OooO0o0(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da EditorInfo editorInfo, @InterfaceC1485da InterfaceC4637OooO0Oo interfaceC4637OooO0Oo) {
        C5360vb.OooO0o0(inputConnection, "inputConnection must be non-null");
        C5360vb.OooO0o0(editorInfo, "editorInfo must be non-null");
        C5360vb.OooO0o0(interfaceC4637OooO0Oo, "onCommitContentListener must be non-null");
        if (Build.VERSION.SDK_INT >= 25) {
            return new OooO00o(inputConnection, false, interfaceC4637OooO0Oo);
        }
        return C3726oOOoOoo.OooO00o(editorInfo).length == 0 ? inputConnection : new OooO0O0(inputConnection, false, interfaceC4637OooO0Oo);
    }

    public static /* synthetic */ boolean OooO0oO(View view, C4639ooOoO0o0 c4639ooOoO0o0, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 25 && (i & 1) != 0) {
            try {
                c4639ooOoO0o0.OooO0o0();
                Parcelable parcelable = (Parcelable) c4639ooOoO0o0.OooO0o();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable(OooOOo0, parcelable);
            } catch (Exception unused) {
                return false;
            }
        }
        return C1864jG.o000O0O(view, new C3257oO00ooo0.OooO0O0(new ClipData(c4639ooOoO0o0.OooO0O0(), new ClipData.Item(c4639ooOoO0o0.OooO00o())), 2).OooO0o0(c4639ooOoO0o0.OooO0OO()).OooO0OO(bundle).OooO00o()) == null;
    }
}
