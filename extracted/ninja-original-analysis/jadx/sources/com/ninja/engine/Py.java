package com.ninja.engine;

import android.content.ClipData;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.Spanned;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.app.framework.utils.ShellUtils;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class Py implements InterfaceC1163Xb {
    public static final String OooO00o = "ReceiveContent";

    public static CharSequence OooO0O0(@InterfaceC1485da Context context, @InterfaceC1485da ClipData.Item item, int i) {
        if ((i & 1) == 0) {
            return item.coerceToStyledText(context);
        }
        CharSequence charSequenceCoerceToText = item.coerceToText(context);
        return charSequenceCoerceToText instanceof Spanned ? charSequenceCoerceToText.toString() : charSequenceCoerceToText;
    }

    public static void OooO0OO(@InterfaceC1485da Editable editable, @InterfaceC1485da CharSequence charSequence) {
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        int iMax = Math.max(0, Math.min(selectionStart, selectionEnd));
        int iMax2 = Math.max(0, Math.max(selectionStart, selectionEnd));
        Selection.setSelection(editable, iMax2);
        editable.replace(iMax, iMax2, charSequence);
    }

    @Override // com.ninja.engine.InterfaceC1163Xb
    @InterfaceC0711Ka
    public C3257oO00ooo0 OooO00o(@InterfaceC1485da View view, @InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
        if (Log.isLoggable("ReceiveContent", 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("onReceive: ");
            sb.append(c3257oO00ooo0);
        }
        if (c3257oO00ooo0.OooO0oO() == 2) {
            return c3257oO00ooo0;
        }
        ClipData clipDataOooO0OO = c3257oO00ooo0.OooO0OO();
        int iOooO0o0 = c3257oO00ooo0.OooO0o0();
        TextView textView = (TextView) view;
        Editable editable = (Editable) textView.getText();
        Context context = textView.getContext();
        boolean z = false;
        for (int i = 0; i < clipDataOooO0OO.getItemCount(); i++) {
            CharSequence charSequenceOooO0O0 = OooO0O0(context, clipDataOooO0OO.getItemAt(i), iOooO0o0);
            if (charSequenceOooO0O0 != null) {
                if (z) {
                    editable.insert(Selection.getSelectionEnd(editable), ShellUtils.COMMAND_LINE_END);
                    editable.insert(Selection.getSelectionEnd(editable), charSequenceOooO0O0);
                } else {
                    OooO0OO(editable, charSequenceOooO0O0);
                    z = true;
                }
            }
        }
        return null;
    }
}
