package com.ninja.engine;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.o00o0o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2502o00o0o00 {
    public static final String OooO00o = "ReceiveContent";

    /* JADX INFO: renamed from: com.ninja.engine.o00o0o00$OooO00o */
    @InterfaceC1300am(24)
    public static final class OooO00o {
        @InterfaceC3578oOOO0o0
        public static boolean OooO00o(@InterfaceC1485da DragEvent dragEvent, @InterfaceC1485da TextView textView, @InterfaceC1485da Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                C1864jG.o000O0O(textView, new C3257oO00ooo0.OooO0O0(dragEvent.getClipData(), 3).OooO00o());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        @InterfaceC3578oOOO0o0
        public static boolean OooO0O0(@InterfaceC1485da DragEvent dragEvent, @InterfaceC1485da View view, @InterfaceC1485da Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            C1864jG.o000O0O(view, new C3257oO00ooo0.OooO0O0(dragEvent.getClipData(), 3).OooO00o());
            return true;
        }
    }

    public static boolean OooO00o(@InterfaceC1485da View view, @InterfaceC1485da DragEvent dragEvent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 31 && i >= 24 && dragEvent.getLocalState() == null && C1864jG.o0OoOo0(view) != null) {
            Activity activityOooO0OO = OooO0OO(view);
            if (activityOooO0OO == null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Can't handle drop: no activity: view=");
                sb.append(view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? OooO00o.OooO00o(dragEvent, (TextView) view, activityOooO0OO) : OooO00o.OooO0O0(dragEvent, view, activityOooO0OO);
            }
        }
        return false;
    }

    public static boolean OooO0O0(@InterfaceC1485da TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 31 || C1864jG.o0OoOo0(textView) == null || !(i == 16908322 || i == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            C1864jG.o000O0O(textView, new C3257oO00ooo0.OooO0O0(primaryClip, 1).OooO0Oo(i != 16908322 ? 1 : 0).OooO00o());
        }
        return true;
    }

    @InterfaceC0711Ka
    public static Activity OooO0OO(@InterfaceC1485da View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
