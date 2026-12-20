package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.inputmethod.EditorInfo;

/* JADX INFO: renamed from: com.ninja.engine.oOOoOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public final class C3726oOOoOoo {

    @PH
    public static final String OooO = "androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED";
    public static final int OooO00o = 16777216;
    public static final int OooO0O0 = Integer.MIN_VALUE;
    public static final String[] OooO0OO = new String[0];
    public static final String OooO0Oo = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    public static final String OooO0o = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT";
    public static final String OooO0o0 = "android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES";
    public static final String OooO0oO = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD";
    public static final String OooO0oo = "androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END";

    @PH
    public static final int OooOO0 = 2048;

    @PH
    public static final int OooOO0O = 1024;

    /* JADX INFO: renamed from: com.ninja.engine.oOOoOoo$OooO00o */
    @InterfaceC1300am(30)
    public static class OooO00o {
        public static CharSequence OooO00o(@InterfaceC1485da EditorInfo editorInfo, int i) {
            return editorInfo.getInitialSelectedText(i);
        }

        public static CharSequence OooO0O0(@InterfaceC1485da EditorInfo editorInfo, int i, int i2) {
            return editorInfo.getInitialTextAfterCursor(i, i2);
        }

        public static CharSequence OooO0OO(@InterfaceC1485da EditorInfo editorInfo, int i, int i2) {
            return editorInfo.getInitialTextBeforeCursor(i, i2);
        }

        public static void OooO0Oo(@InterfaceC1485da EditorInfo editorInfo, CharSequence charSequence, int i) {
            editorInfo.setInitialSurroundingSubText(charSequence, i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOoOoo$OooO0O0 */
    @InterfaceC1300am(35)
    public static class OooO0O0 {
        public static boolean OooO00o(@InterfaceC1485da EditorInfo editorInfo) {
            return editorInfo.isStylusHandwritingEnabled();
        }

        public static void OooO0O0(@InterfaceC1485da EditorInfo editorInfo, boolean z) {
            editorInfo.setStylusHandwritingEnabled(z);
        }
    }

    @Deprecated
    public C3726oOOoOoo() {
    }

    public static void OooO(@InterfaceC1485da EditorInfo editorInfo, @InterfaceC0711Ka String[] strArr) {
        if (Build.VERSION.SDK_INT >= 25) {
            editorInfo.contentMimeTypes = strArr;
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putStringArray(OooO0Oo, strArr);
        editorInfo.extras.putStringArray(OooO0o0, strArr);
    }

    @InterfaceC1485da
    public static String[] OooO00o(@InterfaceC1485da EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            String[] strArr = editorInfo.contentMimeTypes;
            return strArr != null ? strArr : OooO0OO;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return OooO0OO;
        }
        String[] stringArray = bundle.getStringArray(OooO0Oo);
        if (stringArray == null) {
            stringArray = editorInfo.extras.getStringArray(OooO0o0);
        }
        return stringArray != null ? stringArray : OooO0OO;
    }

    @InterfaceC0711Ka
    public static CharSequence OooO0O0(@InterfaceC1485da EditorInfo editorInfo, int i) {
        CharSequence charSequence;
        if (Build.VERSION.SDK_INT >= 30) {
            return OooO00o.OooO00o(editorInfo, i);
        }
        if (editorInfo.extras == null) {
            return null;
        }
        int iMin = Math.min(editorInfo.initialSelStart, editorInfo.initialSelEnd);
        int iMax = Math.max(editorInfo.initialSelStart, editorInfo.initialSelEnd);
        int i2 = editorInfo.extras.getInt(OooO0oO);
        int i3 = editorInfo.extras.getInt(OooO0oo);
        int i4 = iMax - iMin;
        if (editorInfo.initialSelStart < 0 || editorInfo.initialSelEnd < 0 || i3 - i2 != i4 || (charSequence = editorInfo.extras.getCharSequence(OooO0o)) == null) {
            return null;
        }
        return (i & 1) != 0 ? charSequence.subSequence(i2, i3) : TextUtils.substring(charSequence, i2, i3);
    }

    @InterfaceC0711Ka
    public static CharSequence OooO0OO(@InterfaceC1485da EditorInfo editorInfo, int i, int i2) {
        CharSequence charSequence;
        if (Build.VERSION.SDK_INT >= 30) {
            return OooO00o.OooO0O0(editorInfo, i, i2);
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence(OooO0o)) == null) {
            return null;
        }
        int i3 = editorInfo.extras.getInt(OooO0oo);
        int i4 = i2 & 1;
        int iMin = Math.min(i, charSequence.length() - i3) + i3;
        return i4 != 0 ? charSequence.subSequence(i3, iMin) : TextUtils.substring(charSequence, i3, iMin);
    }

    @InterfaceC0711Ka
    public static CharSequence OooO0Oo(@InterfaceC1485da EditorInfo editorInfo, int i, int i2) {
        CharSequence charSequence;
        if (Build.VERSION.SDK_INT >= 30) {
            return OooO00o.OooO0OO(editorInfo, i, i2);
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null || (charSequence = bundle.getCharSequence(OooO0o)) == null) {
            return null;
        }
        int i3 = editorInfo.extras.getInt(OooO0oO);
        int i4 = i2 & 1;
        int iMin = i3 - Math.min(i, i3);
        return i4 != 0 ? charSequence.subSequence(iMin, i3) : TextUtils.substring(charSequence, iMin, i3);
    }

    public static boolean OooO0o(CharSequence charSequence, int i, int i2) {
        if (i2 == 0) {
            return Character.isLowSurrogate(charSequence.charAt(i));
        }
        if (i2 != 1) {
            return false;
        }
        return Character.isHighSurrogate(charSequence.charAt(i));
    }

    public static int OooO0o0(EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 25) {
            return 1;
        }
        Bundle bundle = editorInfo.extras;
        if (bundle == null) {
            return 0;
        }
        boolean zContainsKey = bundle.containsKey(OooO0Oo);
        boolean zContainsKey2 = editorInfo.extras.containsKey(OooO0o0);
        if (zContainsKey && zContainsKey2) {
            return 4;
        }
        if (zContainsKey) {
            return 3;
        }
        return zContainsKey2 ? 2 : 0;
    }

    public static boolean OooO0oO(int i) {
        int i2 = i & 4095;
        return i2 == 129 || i2 == 225 || i2 == 18;
    }

    public static boolean OooO0oo(@InterfaceC1485da EditorInfo editorInfo) {
        Bundle bundle = editorInfo.extras;
        if (bundle != null && bundle.containsKey(OooO)) {
            return editorInfo.extras.getBoolean(OooO);
        }
        if (C2802o0Oo0oO0.OooOOO0()) {
            return OooO0O0.OooO00o(editorInfo);
        }
        return false;
    }

    public static void OooOO0(@InterfaceC1485da EditorInfo editorInfo, @InterfaceC1485da CharSequence charSequence, int i) {
        C1827ih.OooOO0o(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            OooO00o.OooO0Oo(editorInfo, charSequence, i);
            return;
        }
        int i2 = editorInfo.initialSelStart;
        int i3 = editorInfo.initialSelEnd;
        int i4 = i2 > i3 ? i3 - i : i2 - i;
        int i5 = i2 > i3 ? i2 - i : i3 - i;
        int length = charSequence.length();
        if (i < 0 || i4 < 0 || i5 > length) {
            OooOOO0(editorInfo, null, 0, 0);
            return;
        }
        if (OooO0oO(editorInfo.inputType)) {
            OooOOO0(editorInfo, null, 0, 0);
        } else if (length <= 2048) {
            OooOOO0(editorInfo, charSequence, i4, i5);
        } else {
            OooOOO(editorInfo, charSequence, i4, i5);
        }
    }

    public static void OooOO0O(@InterfaceC1485da EditorInfo editorInfo, @InterfaceC1485da CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            OooO00o.OooO0Oo(editorInfo, charSequence, 0);
        } else {
            OooOO0(editorInfo, charSequence, 0);
        }
    }

    public static void OooOO0o(@InterfaceC1485da EditorInfo editorInfo, boolean z) {
        if (C2802o0Oo0oO0.OooOOO0()) {
            OooO0O0.OooO0O0(editorInfo, z);
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putBoolean(OooO, z);
    }

    public static void OooOOO(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        int i3 = i2 - i;
        int i4 = i3 > 1024 ? 0 : i3;
        int i5 = 2048 - i4;
        int iMin = Math.min(charSequence.length() - i2, i5 - Math.min(i, (int) (((double) i5) * 0.8d)));
        int iMin2 = Math.min(i, i5 - iMin);
        int i6 = i - iMin2;
        if (OooO0o(charSequence, i6, 0)) {
            i6++;
            iMin2--;
        }
        if (OooO0o(charSequence, (i2 + iMin) - 1, 1)) {
            iMin--;
        }
        OooOOO0(editorInfo, i4 != i3 ? TextUtils.concat(charSequence.subSequence(i6, i6 + iMin2), charSequence.subSequence(i2, iMin + i2)) : charSequence.subSequence(i6, iMin2 + i4 + iMin + i6), iMin2, i4 + iMin2);
    }

    public static void OooOOO0(EditorInfo editorInfo, CharSequence charSequence, int i, int i2) {
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        editorInfo.extras.putCharSequence(OooO0o, charSequence != null ? new SpannableStringBuilder(charSequence) : null);
        editorInfo.extras.putInt(OooO0oO, i);
        editorInfo.extras.putInt(OooO0oo, i2);
    }
}
