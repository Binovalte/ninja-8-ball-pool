package com.ninja.engine;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.o00o0oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2512o00o0oo0 {

    @InterfaceC1485da
    public TextView OooO00o;

    @InterfaceC0711Ka
    public TextClassifier OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o00o0oo0$OooO00o */
    @InterfaceC1300am(26)
    public static final class OooO00o {
        @InterfaceC1485da
        @InterfaceC3578oOOO0o0
        public static TextClassifier OooO00o(@InterfaceC1485da TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    public C2512o00o0oo0(@InterfaceC1485da TextView textView) {
        this.OooO00o = (TextView) C1827ih.OooOO0o(textView);
    }

    @InterfaceC1300am(api = 26)
    @InterfaceC1485da
    public TextClassifier OooO00o() {
        TextClassifier textClassifier = this.OooO0O0;
        return textClassifier == null ? OooO00o.OooO00o(this.OooO00o) : textClassifier;
    }

    @InterfaceC1300am(api = 26)
    public void OooO0O0(@InterfaceC0711Ka TextClassifier textClassifier) {
        this.OooO0O0 = textClassifier;
    }
}
