package com.ninja.engine;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.text.util.Linkify;
import android.webkit.WebView;
import android.widget.TextView;
import java.io.UnsupportedEncodingException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.o0OO00oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2698o0OO00oO {
    public static final String[] OooO00o = new String[0];
    public static final Comparator<OooO0O0> OooO0O0 = new Comparator() { // from class: com.ninja.engine.o0OO00O0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C2698o0OO00oO.OooOOOO((C2698o0OO00oO.OooO0O0) obj, (C2698o0OO00oO.OooO0O0) obj2);
        }
    };

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00oO$OooO00o */
    @InterfaceC1300am(24)
    public static class OooO00o {
        public static void OooO00o(TextView textView, Pattern pattern, String str, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
            Linkify.addLinks(textView, pattern, str, strArr, matchFilter, transformFilter);
        }

        public static boolean OooO0O0(Spannable spannable, Pattern pattern, String str, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
            return Linkify.addLinks(spannable, pattern, str, strArr, matchFilter, transformFilter);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00oO$OooO0O0 */
    public static class OooO0O0 {
        public URLSpan OooO00o;
        public String OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00oO$OooO0OO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    public static boolean OooO(@InterfaceC1485da Spannable spannable, @InterfaceC1485da Pattern pattern, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka Linkify.MatchFilter matchFilter, @InterfaceC0711Ka Linkify.TransformFilter transformFilter) {
        if (OooOOo()) {
            return OooO00o.OooO0O0(spannable, pattern, str, strArr, matchFilter, transformFilter);
        }
        if (str == null) {
            str = "";
        }
        if (strArr == null || strArr.length < 1) {
            strArr = OooO00o;
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = str.toLowerCase(Locale.ROOT);
        int i = 0;
        while (i < strArr.length) {
            String str2 = strArr[i];
            i++;
            strArr2[i] = str2 == null ? "" : str2.toLowerCase(Locale.ROOT);
        }
        Matcher matcher = pattern.matcher(spannable);
        boolean z = false;
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strGroup = matcher.group(0);
            if ((matchFilter != null ? matchFilter.acceptMatch(spannable, iStart, iEnd) : true) && strGroup != null) {
                OooOO0O(OooOOOo(strGroup, strArr2, matcher, transformFilter), iStart, iEnd, spannable);
                z = true;
            }
        }
        return z;
    }

    public static void OooO0O0(@InterfaceC1485da TextView textView) {
        if ((textView.getMovementMethod() instanceof LinkMovementMethod) || !textView.getLinksClickable()) {
            return;
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void OooO0OO(@InterfaceC1485da TextView textView, @InterfaceC1485da Pattern pattern, @InterfaceC0711Ka String str) {
        if (OooOOo()) {
            Linkify.addLinks(textView, pattern, str);
        } else {
            OooO0o0(textView, pattern, str, null, null, null);
        }
    }

    public static void OooO0Oo(@InterfaceC1485da TextView textView, @InterfaceC1485da Pattern pattern, @InterfaceC0711Ka String str, @InterfaceC0711Ka Linkify.MatchFilter matchFilter, @InterfaceC0711Ka Linkify.TransformFilter transformFilter) {
        if (OooOOo()) {
            Linkify.addLinks(textView, pattern, str, matchFilter, transformFilter);
        } else {
            OooO0o0(textView, pattern, str, null, matchFilter, transformFilter);
        }
    }

    public static boolean OooO0o(@InterfaceC1485da Spannable spannable, int i) {
        if (OooOOo()) {
            return Linkify.addLinks(spannable, i);
        }
        if (i == 0) {
            return false;
        }
        URLSpan[] uRLSpanArr = (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class);
        for (int length = uRLSpanArr.length - 1; length >= 0; length--) {
            spannable.removeSpan(uRLSpanArr[length]);
        }
        if ((i & 4) != 0) {
            Linkify.addLinks(spannable, 4);
        }
        ArrayList<OooO0O0> arrayList = new ArrayList();
        if ((i & 1) != 0) {
            OooOOO0(arrayList, spannable, C0621Hf.OooOo0o, new String[]{"http://", "https://", "rtsp://"}, Linkify.sUrlMatchFilter, null);
        }
        if ((i & 2) != 0) {
            OooOOO0(arrayList, spannable, C0621Hf.OooOoOO, new String[]{C1722h0.OooO0O0}, null, null);
        }
        if ((i & 8) != 0) {
            OooOOO(arrayList, spannable);
        }
        OooOOo0(arrayList, spannable);
        if (arrayList.size() == 0) {
            return false;
        }
        for (OooO0O0 oooO0O0 : arrayList) {
            if (oooO0O0.OooO00o == null) {
                OooOO0O(oooO0O0.OooO0O0, oooO0O0.OooO0OO, oooO0O0.OooO0Oo, spannable);
            }
        }
        return true;
    }

    public static void OooO0o0(@InterfaceC1485da TextView textView, @InterfaceC1485da Pattern pattern, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka Linkify.MatchFilter matchFilter, @InterfaceC0711Ka Linkify.TransformFilter transformFilter) {
        if (OooOOo()) {
            OooO00o.OooO00o(textView, pattern, str, strArr, matchFilter, transformFilter);
            return;
        }
        SpannableString spannableStringValueOf = SpannableString.valueOf(textView.getText());
        if (OooO(spannableStringValueOf, pattern, str, strArr, matchFilter, transformFilter)) {
            textView.setText(spannableStringValueOf);
            OooO0O0(textView);
        }
    }

    public static boolean OooO0oO(@InterfaceC1485da Spannable spannable, @InterfaceC1485da Pattern pattern, @InterfaceC0711Ka String str) {
        return OooOOo() ? Linkify.addLinks(spannable, pattern, str) : OooO(spannable, pattern, str, null, null, null);
    }

    public static boolean OooO0oo(@InterfaceC1485da Spannable spannable, @InterfaceC1485da Pattern pattern, @InterfaceC0711Ka String str, @InterfaceC0711Ka Linkify.MatchFilter matchFilter, @InterfaceC0711Ka Linkify.TransformFilter transformFilter) {
        return OooOOo() ? Linkify.addLinks(spannable, pattern, str, matchFilter, transformFilter) : OooO(spannable, pattern, str, null, matchFilter, transformFilter);
    }

    public static boolean OooOO0(@InterfaceC1485da TextView textView, int i) {
        if (OooOOo()) {
            return Linkify.addLinks(textView, i);
        }
        if (i == 0) {
            return false;
        }
        CharSequence text = textView.getText();
        if (!(text instanceof Spannable)) {
            SpannableString spannableStringValueOf = SpannableString.valueOf(text);
            if (OooO0o(spannableStringValueOf, i)) {
                OooO0O0(textView);
                textView.setText(spannableStringValueOf);
                return true;
            }
        } else if (OooO0o((Spannable) text, i)) {
            OooO0O0(textView);
            return true;
        }
        return false;
    }

    public static void OooOO0O(String str, int i, int i2, Spannable spannable) {
        spannable.setSpan(new URLSpan(str), i, i2, 33);
    }

    public static String OooOO0o(String str) {
        return Build.VERSION.SDK_INT >= 28 ? WebView.findAddress(str) : C3971oOooOoOo.OooO0OO(str);
    }

    public static void OooOOO(ArrayList<OooO0O0> arrayList, Spannable spannable) {
        int iIndexOf;
        String string = spannable.toString();
        int i = 0;
        while (true) {
            try {
                String strOooOO0o = OooOO0o(string);
                if (strOooOO0o != null && (iIndexOf = string.indexOf(strOooOO0o)) >= 0) {
                    OooO0O0 oooO0O0 = new OooO0O0();
                    int length = strOooOO0o.length() + iIndexOf;
                    oooO0O0.OooO0OO = iIndexOf + i;
                    i += length;
                    oooO0O0.OooO0Oo = i;
                    string = string.substring(length);
                    try {
                        oooO0O0.OooO0O0 = "geo:0,0?q=" + URLEncoder.encode(strOooOO0o, InterfaceC4889ooooOoO.OooO00o);
                        arrayList.add(oooO0O0);
                    } catch (UnsupportedEncodingException unused) {
                    }
                }
                return;
            } catch (UnsupportedOperationException unused2) {
                return;
            }
        }
    }

    public static void OooOOO0(ArrayList<OooO0O0> arrayList, Spannable spannable, Pattern pattern, String[] strArr, Linkify.MatchFilter matchFilter, Linkify.TransformFilter transformFilter) {
        Matcher matcher = pattern.matcher(spannable);
        while (matcher.find()) {
            int iStart = matcher.start();
            int iEnd = matcher.end();
            String strGroup = matcher.group(0);
            if (matchFilter == null || matchFilter.acceptMatch(spannable, iStart, iEnd)) {
                if (strGroup != null) {
                    OooO0O0 oooO0O0 = new OooO0O0();
                    oooO0O0.OooO0O0 = OooOOOo(strGroup, strArr, matcher, transformFilter);
                    oooO0O0.OooO0OO = iStart;
                    oooO0O0.OooO0Oo = iEnd;
                    arrayList.add(oooO0O0);
                }
            }
        }
    }

    public static /* synthetic */ int OooOOOO(OooO0O0 oooO0O0, OooO0O0 oooO0O1) {
        int i = oooO0O0.OooO0OO;
        int i2 = oooO0O1.OooO0OO;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return Integer.compare(oooO0O1.OooO0Oo, oooO0O0.OooO0Oo);
    }

    public static String OooOOOo(@InterfaceC1485da String str, @InterfaceC1485da String[] strArr, Matcher matcher, @InterfaceC0711Ka Linkify.TransformFilter transformFilter) {
        boolean z;
        if (transformFilter != null) {
            str = transformFilter.transformUrl(matcher, str);
        }
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = false;
                break;
            }
            String str2 = strArr[i];
            if (str.regionMatches(true, 0, str2, 0, str2.length())) {
                z = true;
                if (!str.regionMatches(false, 0, str2, 0, str2.length())) {
                    str = str2 + str.substring(str2.length());
                    break;
                }
                break;
            }
            i++;
        }
        if (z || strArr.length <= 0) {
            return str;
        }
        return strArr[0] + str;
    }

    public static boolean OooOOo() {
        return Build.VERSION.SDK_INT >= 28;
    }

    public static void OooOOo0(ArrayList<OooO0O0> arrayList, Spannable spannable) {
        int i;
        int i2 = 0;
        for (URLSpan uRLSpan : (URLSpan[]) spannable.getSpans(0, spannable.length(), URLSpan.class)) {
            OooO0O0 oooO0O0 = new OooO0O0();
            oooO0O0.OooO00o = uRLSpan;
            oooO0O0.OooO0OO = spannable.getSpanStart(uRLSpan);
            oooO0O0.OooO0Oo = spannable.getSpanEnd(uRLSpan);
            arrayList.add(oooO0O0);
        }
        Collections.sort(arrayList, OooO0O0);
        int size = arrayList.size();
        while (i2 < size - 1) {
            OooO0O0 oooO0O1 = arrayList.get(i2);
            int i3 = i2 + 1;
            OooO0O0 oooO0O2 = arrayList.get(i3);
            int i4 = oooO0O1.OooO0OO;
            int i5 = oooO0O2.OooO0OO;
            if (i4 <= i5 && (i = oooO0O1.OooO0Oo) > i5) {
                int i6 = oooO0O2.OooO0Oo;
                int i7 = (i6 > i && i - i4 <= i6 - i5) ? i - i4 < i6 - i5 ? i2 : -1 : i3;
                if (i7 != -1) {
                    Object obj = arrayList.get(i7).OooO00o;
                    if (obj != null) {
                        spannable.removeSpan(obj);
                    }
                    arrayList.remove(i7);
                    size--;
                }
            }
            i2 = i3;
        }
    }
}
