package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.ninja.engine.AbstractC3745oOOooO0O;
import com.ninja.engine.C1715gu;
import com.ninja.engine.C5073rE;
import com.ninja.engine.DC;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2410o00OO0OO;
import com.ninja.engine.InterfaceC4663ooOoOooO;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
@InterfaceC2410o00OO0OO
public final class C0234OooO0Oo {
    public static final int OooO = 16;
    public static final int OooO0o = 1;
    public static final int OooO0oO = 2;
    public static final int OooO0oo = 3;

    @InterfaceC1485da
    public final androidx.emoji2.text.OooO0OO.OooOOO0 OooO00o;

    @InterfaceC1485da
    public final androidx.emoji2.text.OooO0o OooO0O0;

    @InterfaceC1485da
    public androidx.emoji2.text.OooO0OO.OooO0o OooO0OO;
    public final boolean OooO0Oo;

    @InterfaceC0711Ka
    public final int[] OooO0o0;

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo$OooO00o */
    @InterfaceC1300am(19)
    public static final class OooO00o {
        public static final int OooO00o = -1;

        public static int OooO00o(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    i--;
                    if (i < 0) {
                        return z ? -1 : 0;
                    }
                    char cCharAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2--;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i2--;
                    } else {
                        if (Character.isHighSurrogate(cCharAt)) {
                            return -1;
                        }
                        z = true;
                    }
                }
                return i;
            }
        }

        public static int OooO0O0(CharSequence charSequence, int i, int i2) {
            int length = charSequence.length();
            if (i < 0 || length < i || i2 < 0) {
                return -1;
            }
            while (true) {
                boolean z = false;
                while (i2 != 0) {
                    if (i >= length) {
                        if (z) {
                            return -1;
                        }
                        return length;
                    }
                    char cCharAt = charSequence.charAt(i);
                    if (z) {
                        if (!Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i2--;
                        i++;
                    } else if (!Character.isSurrogate(cCharAt)) {
                        i2--;
                        i++;
                    } else {
                        if (Character.isLowSurrogate(cCharAt)) {
                            return -1;
                        }
                        i++;
                        z = true;
                    }
                }
                return i;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo$OooO0O0 */
    public static class OooO0O0 implements OooO0OO<C5073rE> {

        @InterfaceC0711Ka
        public C5073rE OooO00o;
        public final androidx.emoji2.text.OooO0OO.OooOOO0 OooO0O0;

        public OooO0O0(@InterfaceC0711Ka C5073rE c5073rE, androidx.emoji2.text.OooO0OO.OooOOO0 oooOOO0) {
            this.OooO00o = c5073rE;
            this.OooO0O0 = oooOOO0;
        }

        @Override // androidx.emoji2.text.C0234OooO0Oo.OooO0OO
        public boolean OooO0O0(@InterfaceC1485da CharSequence charSequence, int i, int i2, DC dc) {
            if (dc.OooOOO0()) {
                return true;
            }
            if (this.OooO00o == null) {
                this.OooO00o = new C5073rE(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
            }
            this.OooO00o.setSpan(this.OooO0O0.OooO00o(dc), i, i2, 33);
            return true;
        }

        @Override // androidx.emoji2.text.C0234OooO0Oo.OooO0OO
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C5073rE OooO00o() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo$OooO0OO */
    public interface OooO0OO<T> {
        T OooO00o();

        boolean OooO0O0(@InterfaceC1485da CharSequence charSequence, int i, int i2, DC dc);
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo$OooO0Oo, reason: collision with other inner class name */
    public static class C0012OooO0Oo implements OooO0OO<C0012OooO0Oo> {
        public final int OooO00o;
        public int OooO0O0 = -1;
        public int OooO0OO = -1;

        public C0012OooO0Oo(int i) {
            this.OooO00o = i;
        }

        @Override // androidx.emoji2.text.C0234OooO0Oo.OooO0OO
        public boolean OooO0O0(@InterfaceC1485da CharSequence charSequence, int i, int i2, DC dc) {
            int i3 = this.OooO00o;
            if (i > i3 || i3 >= i2) {
                return i2 <= i3;
            }
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            return false;
        }

        @Override // androidx.emoji2.text.C0234OooO0Oo.OooO0OO
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C0012OooO0Oo OooO00o() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo$OooO0o */
    public static final class OooO0o {
        public static final int OooO = 1;
        public static final int OooOO0 = 2;
        public int OooO00o = 1;
        public final androidx.emoji2.text.OooO0o.OooO00o OooO0O0;
        public androidx.emoji2.text.OooO0o.OooO00o OooO0OO;
        public androidx.emoji2.text.OooO0o.OooO00o OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public final boolean OooO0oO;
        public final int[] OooO0oo;

        public OooO0o(androidx.emoji2.text.OooO0o.OooO00o oooO00o, boolean z, int[] iArr) {
            this.OooO0O0 = oooO00o;
            this.OooO0OO = oooO00o;
            this.OooO0oO = z;
            this.OooO0oo = iArr;
        }

        public static boolean OooO0Oo(int i) {
            return i == 65039;
        }

        public static boolean OooO0o(int i) {
            return i == 65038;
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000e  */
        public int OooO00o(int i) {
            androidx.emoji2.text.OooO0o.OooO00o OooO00o = this.OooO0OO.OooO00o(i);
            int iOooO0oO = 2;
            if (this.OooO00o != 2) {
                if (OooO00o == null) {
                    iOooO0oO = OooO0oO();
                } else {
                    this.OooO00o = 2;
                    this.OooO0OO = OooO00o;
                    this.OooO0o = 1;
                }
            } else if (OooO00o != null) {
                this.OooO0OO = OooO00o;
                this.OooO0o++;
            } else if (OooO0o(i)) {
                iOooO0oO = OooO0oO();
            } else if (!OooO0Oo(i)) {
                if (this.OooO0OO.OooO0O0() != null) {
                    iOooO0oO = 3;
                    if (this.OooO0o != 1 || OooO0oo()) {
                        this.OooO0Oo = this.OooO0OO;
                        OooO0oO();
                    } else {
                        iOooO0oO = OooO0oO();
                    }
                } else {
                    iOooO0oO = OooO0oO();
                }
            }
            this.OooO0o0 = i;
            return iOooO0oO;
        }

        public DC OooO0O0() {
            return this.OooO0OO.OooO0O0();
        }

        public DC OooO0OO() {
            return this.OooO0Oo.OooO0O0();
        }

        public boolean OooO0o0() {
            return this.OooO00o == 2 && this.OooO0OO.OooO0O0() != null && (this.OooO0o > 1 || OooO0oo());
        }

        public final int OooO0oO() {
            this.OooO00o = 1;
            this.OooO0OO = this.OooO0O0;
            this.OooO0o = 0;
            return 1;
        }

        public final boolean OooO0oo() {
            if (this.OooO0OO.OooO0O0().OooOO0o() || OooO0Oo(this.OooO0o0)) {
                return true;
            }
            if (this.OooO0oO) {
                if (this.OooO0oo == null) {
                    return true;
                }
                if (Arrays.binarySearch(this.OooO0oo, this.OooO0OO.OooO0O0().OooO0O0(0)) < 0) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.emoji2.text.OooO0Oo$OooO0o0, reason: case insensitive filesystem */
    public static class C0235OooO0o0 implements OooO0OO<C0235OooO0o0> {
        public final String OooO00o;

        public C0235OooO0o0(String str) {
            this.OooO00o = str;
        }

        @Override // androidx.emoji2.text.C0234OooO0Oo.OooO0OO
        public boolean OooO0O0(@InterfaceC1485da CharSequence charSequence, int i, int i2, DC dc) {
            if (!TextUtils.equals(charSequence.subSequence(i, i2), this.OooO00o)) {
                return true;
            }
            dc.OooOOOO(true);
            return false;
        }

        @Override // androidx.emoji2.text.C0234OooO0Oo.OooO0OO
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public C0235OooO0o0 OooO00o() {
            return this;
        }
    }

    public C0234OooO0Oo(@InterfaceC1485da androidx.emoji2.text.OooO0o oooO0o, @InterfaceC1485da androidx.emoji2.text.OooO0OO.OooOOO0 oooOOO0, @InterfaceC1485da androidx.emoji2.text.OooO0OO.OooO0o oooO0o2, boolean z, @InterfaceC0711Ka int[] iArr, @InterfaceC1485da Set<int[]> set) {
        this.OooO00o = oooOOO0;
        this.OooO0O0 = oooO0o;
        this.OooO0OO = oooO0o2;
        this.OooO0Oo = z;
        this.OooO0o0 = iArr;
        OooOO0O(set);
    }

    public static boolean OooO(int i, int i2) {
        return i == -1 || i2 == -1 || i != i2;
    }

    public static boolean OooO00o(@InterfaceC1485da Editable editable, @InterfaceC1485da KeyEvent keyEvent, boolean z) {
        AbstractC3745oOOooO0O[] abstractC3745oOOooO0OArr;
        if (OooOO0(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!OooO(selectionStart, selectionEnd) && (abstractC3745oOOooO0OArr = (AbstractC3745oOOooO0O[]) editable.getSpans(selectionStart, selectionEnd, AbstractC3745oOOooO0O.class)) != null && abstractC3745oOOooO0OArr.length > 0) {
            for (AbstractC3745oOOooO0O abstractC3745oOOooO0O : abstractC3745oOOooO0OArr) {
                int spanStart = editable.getSpanStart(abstractC3745oOOooO0O);
                int spanEnd = editable.getSpanEnd(abstractC3745oOOooO0O);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean OooO0o(@InterfaceC1485da InputConnection inputConnection, @InterfaceC1485da Editable editable, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, boolean z) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (OooO(selectionStart, selectionEnd)) {
                return false;
            }
            if (z) {
                iMax = OooO00o.OooO00o(editable, selectionStart, Math.max(i, 0));
                iMin = OooO00o.OooO0O0(editable, selectionEnd, Math.max(i2, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i, 0);
                iMin = Math.min(selectionEnd + i2, editable.length());
            }
            AbstractC3745oOOooO0O[] abstractC3745oOOooO0OArr = (AbstractC3745oOOooO0O[]) editable.getSpans(iMax, iMin, AbstractC3745oOOooO0O.class);
            if (abstractC3745oOOooO0OArr != null && abstractC3745oOOooO0OArr.length > 0) {
                for (AbstractC3745oOOooO0O abstractC3745oOOooO0O : abstractC3745oOOooO0OArr) {
                    int spanStart = editable.getSpanStart(abstractC3745oOOooO0O);
                    int spanEnd = editable.getSpanEnd(abstractC3745oOOooO0O);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    public static boolean OooO0oO(@InterfaceC1485da Editable editable, int i, @InterfaceC1485da KeyEvent keyEvent) {
        boolean zOooO00o;
        if (i != 67) {
            zOooO00o = i != 112 ? false : OooO00o(editable, keyEvent, true);
        } else {
            zOooO00o = OooO00o(editable, keyEvent, false);
        }
        if (!zOooO00o) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    public static boolean OooOO0(@InterfaceC1485da KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    public int OooO0O0(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            AbstractC3745oOOooO0O[] abstractC3745oOOooO0OArr = (AbstractC3745oOOooO0O[]) spanned.getSpans(i, i + 1, AbstractC3745oOOooO0O.class);
            if (abstractC3745oOOooO0OArr.length > 0) {
                return spanned.getSpanEnd(abstractC3745oOOooO0OArr[0]);
            }
        }
        return ((C0012OooO0Oo) OooOOO0(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new C0012OooO0Oo(i))).OooO0OO;
    }

    public int OooO0OO(@InterfaceC1485da CharSequence charSequence) {
        return OooO0Oo(charSequence, this.OooO0O0.OooO0oo());
    }

    public int OooO0Oo(@InterfaceC1485da CharSequence charSequence, int i) {
        OooO0o oooO0o = new OooO0o(this.OooO0O0.OooO(), this.OooO0Oo, this.OooO0o0);
        int length = charSequence.length();
        int iCharCount = 0;
        int i2 = 0;
        int i3 = 0;
        while (iCharCount < length) {
            int iCodePointAt = Character.codePointAt(charSequence, iCharCount);
            int iOooO00o = oooO0o.OooO00o(iCodePointAt);
            DC dcOooO0O0 = oooO0o.OooO0O0();
            if (iOooO00o == 1) {
                iCharCount += Character.charCount(iCodePointAt);
                i3 = 0;
            } else if (iOooO00o == 2) {
                iCharCount += Character.charCount(iCodePointAt);
            } else if (iOooO00o == 3) {
                dcOooO0O0 = oooO0o.OooO0OO();
                if (dcOooO0O0.OooO0Oo() <= i) {
                    i2++;
                }
            }
            if (dcOooO0O0 != null && dcOooO0O0.OooO0Oo() <= i) {
                i3++;
            }
        }
        if (i2 != 0) {
            return 2;
        }
        if (!oooO0o.OooO0o0() || oooO0o.OooO0O0().OooO0Oo() > i) {
            return i3 == 0 ? 0 : 2;
        }
        return 1;
    }

    public int OooO0o0(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i) {
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            AbstractC3745oOOooO0O[] abstractC3745oOOooO0OArr = (AbstractC3745oOOooO0O[]) spanned.getSpans(i, i + 1, AbstractC3745oOOooO0O.class);
            if (abstractC3745oOOooO0OArr.length > 0) {
                return spanned.getSpanStart(abstractC3745oOOooO0OArr[0]);
            }
        }
        return ((C0012OooO0Oo) OooOOO0(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new C0012OooO0Oo(i))).OooO0O0;
    }

    public final boolean OooO0oo(CharSequence charSequence, int i, int i2, DC dc) {
        if (dc.OooO0o0() == 0) {
            dc.OooOOOo(this.OooO0OO.OooO00o(charSequence, i, i2, dc.OooO()));
        }
        return dc.OooO0o0() == 2;
    }

    public final void OooOO0O(@InterfaceC1485da Set<int[]> set) {
        if (set.isEmpty()) {
            return;
        }
        for (int[] iArr : set) {
            String str = new String(iArr, 0, iArr.length);
            OooOOO0(str, 0, str.length(), 1, true, new C0235OooO0o0(str));
        }
    }

    public CharSequence OooOO0o(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3, boolean z) {
        C5073rE c5073rE;
        AbstractC3745oOOooO0O[] abstractC3745oOOooO0OArr;
        boolean z2 = charSequence instanceof C1715gu;
        if (z2) {
            ((C1715gu) charSequence).OooO00o();
        }
        if (!z2) {
            try {
                c5073rE = charSequence instanceof Spannable ? new C5073rE((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i + (-1), i2 + 1, AbstractC3745oOOooO0O.class) > i2) ? null : new C5073rE(charSequence);
            } finally {
                if (z2) {
                    ((C1715gu) charSequence).OooO0Oo();
                }
            }
        }
        if (c5073rE != null && (abstractC3745oOOooO0OArr = (AbstractC3745oOOooO0O[]) c5073rE.getSpans(i, i2, AbstractC3745oOOooO0O.class)) != null && abstractC3745oOOooO0OArr.length > 0) {
            for (AbstractC3745oOOooO0O abstractC3745oOOooO0O : abstractC3745oOOooO0OArr) {
                int spanStart = c5073rE.getSpanStart(abstractC3745oOOooO0O);
                int spanEnd = c5073rE.getSpanEnd(abstractC3745oOOooO0O);
                if (spanStart != i2) {
                    c5073rE.removeSpan(abstractC3745oOOooO0O);
                }
                i = Math.min(spanStart, i);
                i2 = Math.max(spanEnd, i2);
            }
        }
        int i4 = i2;
        if (i != i4 && i < charSequence.length()) {
            if (i3 != Integer.MAX_VALUE && c5073rE != null) {
                i3 -= ((AbstractC3745oOOooO0O[]) c5073rE.getSpans(0, c5073rE.length(), AbstractC3745oOOooO0O.class)).length;
            }
            C5073rE c5073rE2 = (C5073rE) OooOOO0(charSequence, i, i4, i3, z, new OooO0O0(c5073rE, this.OooO00o));
            return c5073rE2 != null ? c5073rE2.OooO0O0() : charSequence;
        }
        return charSequence;
    }

    public final <T> T OooOOO0(@InterfaceC1485da CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, @InterfaceC4663ooOoOooO(from = 0) int i3, boolean z, OooO0OO<T> oooO0OO) {
        int iCharCount;
        OooO0o oooO0o = new OooO0o(this.OooO0O0.OooO(), this.OooO0Oo, this.OooO0o0);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i4 = 0;
        boolean zOooO0O0 = true;
        loop0: while (true) {
            iCharCount = i;
            while (true) {
                if (i >= i2 || i4 >= i3 || !zOooO0O0) {
                    break loop0;
                }
                int iOooO00o = oooO0o.OooO00o(iCodePointAt);
                if (iOooO00o == 1) {
                    iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                    if (iCharCount < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                    i = iCharCount;
                } else if (iOooO00o == 2) {
                    i += Character.charCount(iCodePointAt);
                    if (i < i2) {
                        iCodePointAt = Character.codePointAt(charSequence, i);
                    }
                } else if (iOooO00o != 3) {
                }
            }
            if (z || !OooO0oo(charSequence, iCharCount, i, oooO0o.OooO0OO())) {
                zOooO0O0 = oooO0OO.OooO0O0(charSequence, iCharCount, i, oooO0o.OooO0OO());
                i4++;
            }
        }
        if (oooO0o.OooO0o0() && i4 < i3 && zOooO0O0 && (z || !OooO0oo(charSequence, iCharCount, i, oooO0o.OooO0O0()))) {
            oooO0OO.OooO0O0(charSequence, iCharCount, i, oooO0o.OooO0O0());
        }
        return oooO0OO.OooO00o();
    }
}
