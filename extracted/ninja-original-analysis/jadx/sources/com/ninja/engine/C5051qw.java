package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.qw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1486:1\n79#1,22:1487\n113#1,5:1509\n130#1,5:1514\n79#1,22:1519\n107#1:1541\n79#1,22:1542\n113#1,5:1564\n124#1:1569\n113#1,5:1570\n130#1,5:1575\n141#1:1580\n130#1,5:1581\n79#1,22:1586\n113#1,5:1608\n130#1,5:1613\n12554#2,2:1618\n12554#2,2:1620\n288#3,2:1622\n288#3,2:1624\n1549#3:1627\n1620#3,3:1628\n1549#3:1631\n1620#3,3:1632\n1#4:1626\n*S KotlinDebug\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n107#1:1487,22\n124#1:1509,5\n141#1:1514,5\n146#1:1519,22\n151#1:1541\n151#1:1542,22\n156#1:1564,5\n161#1:1569\n161#1:1570,5\n166#1:1575,5\n171#1:1580\n171#1:1581,5\n176#1:1586,22\n187#1:1608,5\n198#1:1613,5\n940#1:1618,2\n964#1:1620,2\n1003#1:1622,2\n1009#1:1624,2\n1309#1:1627\n1309#1:1628,3\n1334#1:1631\n1334#1:1632,3\n*E\n"})
public class C5051qw extends C4989pw {

    /* JADX INFO: renamed from: com.ninja.engine.qw$OooO00o */
    public static final class OooO00o extends AbstractC3008o0oOoOO0 {
        public int OooOOoo;
        public final /* synthetic */ CharSequence OooOo00;

        public OooO00o(CharSequence charSequence) {
            this.OooOo00 = charSequence;
        }

        @Override // com.ninja.engine.AbstractC3008o0oOoOO0
        public char OooO0O0() {
            CharSequence charSequence = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            return charSequence.charAt(i);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.length();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qw$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt$rangesDelimitedBy$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1486:1\n1#2:1487\n*E\n"})
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4244oo0OO0oo<CharSequence, Integer, C1996kd<? extends Integer, ? extends Integer>> {
        public final /* synthetic */ boolean OooOo0;
        public final /* synthetic */ char[] OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(char[] cArr, boolean z) {
            super(2);
            this.OooOo00 = cArr;
            this.OooOo0 = z;
        }

        @InterfaceC0687Ja
        public final C1996kd<Integer, Integer> OooO0OO(@InterfaceC1993ka CharSequence charSequence, int i) {
            C4897ooooo0.OooOOOo(charSequence, "$this$$receiver");
            int iO00OO0o0 = C5051qw.o00OO0o0(charSequence, this.OooOo00, i, this.OooOo0);
            if (iO00OO0o0 < 0) {
                return null;
            }
            return MB.OooO00o(Integer.valueOf(iO00OO0o0), 1);
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ C1996kd<? extends Integer, ? extends Integer> Ooooo00(CharSequence charSequence, Integer num) {
            return OooO0OO(charSequence, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qw$OooO0OO */
    @InterfaceC1585eu({"SMAP\nStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt$rangesDelimitedBy$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1486:1\n1#2:1487\n*E\n"})
    public static final class OooO0OO extends O000OO0O implements InterfaceC4244oo0OO0oo<CharSequence, Integer, C1996kd<? extends Integer, ? extends Integer>> {
        public final /* synthetic */ boolean OooOo0;
        public final /* synthetic */ List<String> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0OO(List<String> list, boolean z) {
            super(2);
            this.OooOo00 = list;
            this.OooOo0 = z;
        }

        @InterfaceC0687Ja
        public final C1996kd<Integer, Integer> OooO0OO(@InterfaceC1993ka CharSequence charSequence, int i) {
            C4897ooooo0.OooOOOo(charSequence, "$this$$receiver");
            C1996kd c1996kdO00O0o0o = C5051qw.o00O0o0o(charSequence, this.OooOo00, i, this.OooOo0, false);
            if (c1996kdO00O0o0o != null) {
                return MB.OooO00o(c1996kdO00O0o0o.OooO0o0(), Integer.valueOf(((String) c1996kdO00O0o0o.OooO0o()).length()));
            }
            return null;
        }

        @Override // com.ninja.engine.InterfaceC4244oo0OO0oo
        public /* bridge */ /* synthetic */ C1996kd<? extends Integer, ? extends Integer> Ooooo00(CharSequence charSequence, Integer num) {
            return OooO0OO(charSequence, num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qw$OooO0Oo, reason: case insensitive filesystem */
    public static final class C5052OooO0Oo extends O000OO0O implements InterfaceC4234oo0OO00<C4661ooOoOoo, String> {
        public final /* synthetic */ CharSequence OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5052OooO0Oo(CharSequence charSequence) {
            super(1);
            this.OooOo00 = charSequence;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
            C4897ooooo0.OooOOOo(c4661ooOoOoo, "it");
            return C5051qw.o00oO00O(this.OooOo00, c4661ooOoOoo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qw$OooO0o0, reason: case insensitive filesystem */
    public static final class C5053OooO0o0 extends O000OO0O implements InterfaceC4234oo0OO00<C4661ooOoOoo, String> {
        public final /* synthetic */ CharSequence OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5053OooO0o0(CharSequence charSequence) {
            super(1);
            this.OooOo00 = charSequence;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final String OooOoO(@InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
            C4897ooooo0.OooOOOo(c4661ooOoOoo, "it");
            return C5051qw.o00oO00O(this.OooOo00, c4661ooOoOoo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <C extends CharSequence & R, R> R o00O(C c, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return c.length() == 0 ? interfaceC4236oo0OO00o.OooOO0O() : c;
    }

    @InterfaceC1993ka
    public static final String o00O0O0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        int i = 0;
        while (i < iMin && C3015o0oOoo.Oooo0O0(charSequence.charAt(i), charSequence2.charAt(i), z)) {
            i++;
        }
        int i2 = i - 1;
        if (o00O0oo(charSequence, i2) || o00O0oo(charSequence2, i2)) {
            i--;
        }
        return charSequence.subSequence(0, i).toString();
    }

    public static /* synthetic */ String o00O0O0o(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00O0O0O(charSequence, charSequence2, z);
    }

    public static final boolean o00O0OO(@InterfaceC1993ka CharSequence charSequence, char c, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o00OO0O0(charSequence, c, 0, z, 2, null) >= 0;
    }

    @InterfaceC1993ka
    public static final String o00O0OO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int iMin = Math.min(length, length2);
        int i = 0;
        while (i < iMin && C3015o0oOoo.Oooo0O0(charSequence.charAt((length - i) - 1), charSequence2.charAt((length2 - i) - 1), z)) {
            i++;
        }
        if (o00O0oo(charSequence, (length - i) - 1) || o00O0oo(charSequence2, (length2 - i) - 1)) {
            i--;
        }
        return charSequence.subSequence(length - i, length).toString();
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00O0OOO(CharSequence charSequence, C4029ol c4029ol) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        return c4029ol.OooO0O0(charSequence);
    }

    public static final boolean o00O0OOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (o00OO0O(charSequence, (String) charSequence2, 0, z, 2, null) < 0) {
                return false;
            }
        } else if (o00OO0(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static final boolean o00O0Oo(@InterfaceC0687Ja CharSequence charSequence, @InterfaceC0687Ja CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return C4989pw.o000Oo00((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!C3015o0oOoo.Oooo0O0(charSequence.charAt(i), charSequence2.charAt(i), true)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean o00O0Oo0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00O0OO(charSequence, c, z);
    }

    public static final boolean o00O0OoO(@InterfaceC0687Ja CharSequence charSequence, @InterfaceC0687Ja CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return C4897ooooo0.OooO0oO(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean o00O0Ooo(@InterfaceC1993ka CharSequence charSequence, char c, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length() > 0 && C3015o0oOoo.Oooo0O0(charSequence.charAt(o00O0oo0(charSequence)), c, z);
    }

    public static /* synthetic */ C1996kd o00O0o(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00O0o0O(charSequence, collection, i, z);
    }

    public static /* synthetic */ boolean o00O0o0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00O0o00(charSequence, charSequence2, z);
    }

    public static final boolean o00O0o00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "suffix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? C4989pw.o000OOoO((String) charSequence, (String) charSequence2, false, 2, null) : o00Oo(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    @InterfaceC0687Ja
    public static final C1996kd<Integer, String> o00O0o0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Collection<String> collection, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(collection, "strings");
        return o00O0o0o(charSequence, collection, i, z, false);
    }

    public static final C1996kd<Integer, String> o00O0o0o(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        int iOooO0oo;
        Object next;
        String str;
        String str2;
        Object next2;
        String str3;
        if (!z && collection.size() == 1) {
            String str4 = (String) C3124o0ooooo0.o00oo000(collection);
            int iO00OO0O = !z2 ? o00OO0O(charSequence, str4, i, false, 4, null) : o00OOOO(charSequence, str4, i, false, 4, null);
            if (iO00OO0O < 0) {
                return null;
            }
            return MB.OooO00o(Integer.valueOf(iO00OO0O), str4);
        }
        C4660ooOoOoOo c4661ooOoOoo = !z2 ? new C4661ooOoOoo(C0555Ek.OooOo0(i, 0), charSequence.length()) : C0555Ek.o0OoOo0(C0555Ek.OooOoo0(i, o00O0oo0(charSequence)), 0);
        if (charSequence instanceof String) {
            iOooO0oo = c4661ooOoOoo.OooO0oo();
            int iOooO = c4661ooOoOoo.OooO();
            int iOooOO0 = c4661ooOoOoo.OooOO0();
            if ((iOooOO0 > 0 && iOooO0oo <= iOooO) || (iOooOO0 < 0 && iOooO <= iOooO0oo)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str3 = (String) next2;
                    } while (!C4989pw.o000o0Oo(str3, 0, (String) charSequence, iOooO0oo, str3.length(), z));
                    str = (String) next2;
                    if (str != null) {
                        break;
                    }
                    if (iOooO0oo != iOooO) {
                        iOooO0oo += iOooOO0;
                    }
                }
                return MB.OooO00o(Integer.valueOf(iOooO0oo), str);
            }
            return null;
        }
        iOooO0oo = c4661ooOoOoo.OooO0oo();
        int iOooO2 = c4661ooOoOoo.OooO();
        int iOooOO1 = c4661ooOoOoo.OooOO0();
        if ((iOooOO1 > 0 && iOooO0oo <= iOooO2) || (iOooOO1 < 0 && iOooO2 <= iOooO0oo)) {
            while (true) {
                Iterator<T> it2 = collection.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    str2 = (String) next;
                } while (!o00Oo(str2, 0, charSequence, iOooO0oo, str2.length(), z));
                str = (String) next;
                if (str != null) {
                    break;
                }
                if (iOooO0oo != iOooO2) {
                    iOooO0oo += iOooOO1;
                }
            }
            return MB.OooO00o(Integer.valueOf(iOooO0oo), str);
        }
        return null;
    }

    @InterfaceC0687Ja
    public static final C1996kd<Integer, String> o00O0oO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Collection<String> collection, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(collection, "strings");
        return o00O0o0o(charSequence, collection, i, z, true);
    }

    public static /* synthetic */ C1996kd o00O0oOO(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = o00O0oo0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00O0oO(charSequence, collection, i, z);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo o00O0oOo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return new C4661ooOoOoo(0, charSequence.length() - 1);
    }

    public static final boolean o00O0oo(@InterfaceC1993ka CharSequence charSequence, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return new C4661ooOoOoo(0, charSequence.length() + (-2)).OooOOO0(i) && Character.isHighSurrogate(charSequence.charAt(i)) && Character.isLowSurrogate(charSequence.charAt(i + 1));
    }

    public static int o00O0oo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC5048qt(version = "1.3")
    @InterfaceC4629ooOoO0
    public static final <C extends CharSequence & R, R> R o00O0ooo(C c, InterfaceC4236oo0OO00o<? extends R> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "defaultValue");
        return C4989pw.o000Oooo(c) ? interfaceC4236oo0OO00o.OooOO0O() : c;
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00OO(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length() > 0;
    }

    public static /* synthetic */ int o00OO0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        return o00OO00o(charSequence, charSequence2, i, i2, z, (i3 & 16) != 0 ? false : z2);
    }

    public static final int o00OO000(@InterfaceC1993ka CharSequence charSequence, char c, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? o00OO0o0(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    public static final int o00OO00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka String str, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(str, InterfaceC1967kC.OooO0O0.OooO0o0);
        return (z || !(charSequence instanceof String)) ? o00OO0(charSequence, str, i, charSequence.length(), z, false, 16, null) : ((String) charSequence).indexOf(str, i);
    }

    public static final int o00OO00o(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        C4660ooOoOoOo c4661ooOoOoo = !z2 ? new C4661ooOoOoo(C0555Ek.OooOo0(i, 0), C0555Ek.OooOoo0(i2, charSequence.length())) : C0555Ek.o0OoOo0(C0555Ek.OooOoo0(i, o00O0oo0(charSequence)), C0555Ek.OooOo0(i2, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iOooO0oo = c4661ooOoOoo.OooO0oo();
            int iOooO = c4661ooOoOoo.OooO();
            int iOooOO0 = c4661ooOoOoo.OooOO0();
            if ((iOooOO0 <= 0 || iOooO0oo > iOooO) && (iOooOO0 >= 0 || iOooO > iOooO0oo)) {
                return -1;
            }
            while (!C4989pw.o000o0Oo((String) charSequence2, 0, (String) charSequence, iOooO0oo, charSequence2.length(), z)) {
                if (iOooO0oo == iOooO) {
                    return -1;
                }
                iOooO0oo += iOooOO0;
            }
            return iOooO0oo;
        }
        int iOooO0oo2 = c4661ooOoOoo.OooO0oo();
        int iOooO2 = c4661ooOoOoo.OooO();
        int iOooOO1 = c4661ooOoOoo.OooOO0();
        if ((iOooOO1 <= 0 || iOooO0oo2 > iOooO2) && (iOooOO1 >= 0 || iOooO2 > iOooO0oo2)) {
            return -1;
        }
        while (!o00Oo(charSequence2, 0, charSequence, iOooO0oo2, charSequence2.length(), z)) {
            if (iOooO0oo2 == iOooO2) {
                return -1;
            }
            iOooO0oo2 += iOooOO1;
        }
        return iOooO0oo2;
    }

    public static /* synthetic */ int o00OO0O(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00OO00O(charSequence, str, i, z);
    }

    public static /* synthetic */ int o00OO0O0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00OO000(charSequence, c, i, z);
    }

    public static final int o00OO0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Collection<String> collection, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(collection, "strings");
        C1996kd<Integer, String> c1996kdO00O0o0o = o00O0o0o(charSequence, collection, i, z, false);
        if (c1996kdO00O0o0o != null) {
            return c1996kdO00O0o0o.OooO0o0().intValue();
        }
        return -1;
    }

    public static /* synthetic */ int o00OO0o(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00OO0OO(charSequence, collection, i, z);
    }

    public static final int o00OO0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char[] cArr, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(C2585o0O000o.oOoo0O0(cArr), i);
        }
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(C0555Ek.OooOo0(i, 0), o00O0oo0(charSequence)).iterator();
        while (it.hasNext()) {
            int iOooO0O0 = it.OooO0O0();
            char cCharAt = charSequence.charAt(iOooO0O0);
            for (char c : cArr) {
                if (C3015o0oOoo.Oooo0O0(c, cCharAt, z)) {
                    return iOooO0O0;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int o00OO0oO(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00OO0o0(charSequence, cArr, i, z);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00OO0oo(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    public static final int o00OOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka String str, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(str, InterfaceC1967kC.OooO0O0.OooO0o0);
        return (z || !(charSequence instanceof String)) ? o00OO00o(charSequence, str, i, 0, z, true) : ((String) charSequence).lastIndexOf(str, i);
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00OOO0(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00OOO00(CharSequence charSequence) {
        return charSequence == null || C4989pw.o000Oooo(charSequence);
    }

    @InterfaceC1993ka
    public static final AbstractC3008o0oOoOO0 o00OOO0O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return new OooO00o(charSequence);
    }

    public static /* synthetic */ int o00OOOO(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = o00O0oo0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00OOO(charSequence, str, i, z);
    }

    public static /* synthetic */ int o00OOOO0(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = o00O0oo0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o0o0Oo(charSequence, c, i, z);
    }

    public static final int o00OOOOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Collection<String> collection, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(collection, "strings");
        C1996kd<Integer, String> c1996kdO00O0o0o = o00O0o0o(charSequence, collection, i, z, true);
        if (c1996kdO00O0o0o != null) {
            return c1996kdO00O0o0o.OooO0o0().intValue();
        }
        return -1;
    }

    public static /* synthetic */ int o00OOOo(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = o00O0oo0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return oOooo0o(charSequence, cArr, i, z);
    }

    public static /* synthetic */ int o00OOOo0(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = o00O0oo0(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00OOOOo(charSequence, collection, i, z);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<String> o00OOOoO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return o00o0oO0(charSequence, new String[]{"\r\n", ShellUtils.COMMAND_LINE_END, "\r"}, false, 0, 6, null);
    }

    @InterfaceC1993ka
    public static final List<String> o00OOoo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return C1911jq.o00O0o(o00OOOoO(charSequence));
    }

    @InterfaceC4629ooOoO0
    public static final boolean o00OOooO(CharSequence charSequence, C4029ol c4029ol) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        return c4029ol.OooOO0O(charSequence);
    }

    @InterfaceC4629ooOoO0
    public static final String o00OOooo(String str) {
        return str == null ? "" : str;
    }

    public static final boolean o00Oo(@InterfaceC1993ka CharSequence charSequence, int i, @InterfaceC1993ka CharSequence charSequence2, int i2, int i3, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!C3015o0oOoo.Oooo0O0(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ CharSequence o00Oo00(CharSequence charSequence, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return o00OoOoO(charSequence, i, c);
    }

    @InterfaceC1993ka
    public static final String o00Oo000(@InterfaceC1993ka String str, int i, char c) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o00OoOoO(str, i, c).toString();
    }

    public static /* synthetic */ String o00Oo00o(String str, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return o00Oo000(str, i, c);
    }

    @InterfaceC1993ka
    public static String o00Oo0O(@InterfaceC1993ka String str, int i, char c) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o00Oo0O0(str, i, c).toString();
    }

    @InterfaceC1993ka
    public static final CharSequence o00Oo0O0(@InterfaceC1993ka CharSequence charSequence, int i, char c) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, i - charSequence.length()).iterator();
        while (it.hasNext()) {
            it.OooO0O0();
            sb.append(c);
        }
        sb.append(charSequence);
        return sb;
    }

    public static /* synthetic */ CharSequence o00Oo0Oo(CharSequence charSequence, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return o00Oo0O0(charSequence, i, c);
    }

    public static final InterfaceC1367bq<C4661ooOoOoo> o00Oo0o(CharSequence charSequence, char[] cArr, int i, boolean z, int i2) {
        o00o0O0O(i2);
        return new C3493oOO0O0O(charSequence, i, i2, new OooO0O0(cArr, z));
    }

    public static /* synthetic */ String o00Oo0o0(String str, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return o00Oo0O(str, i, c);
    }

    public static final InterfaceC1367bq<C4661ooOoOoo> o00Oo0oO(CharSequence charSequence, String[] strArr, int i, boolean z, int i2) {
        o00o0O0O(i2);
        return new C3493oOO0O0O(charSequence, i, i2, new OooO0OO(C2602o0O000o0.OooOo00(strArr), z));
    }

    public static /* synthetic */ InterfaceC1367bq o00Oo0oo(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return o00Oo0o(charSequence, cArr, i, z, i2);
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        return o00OoO0o(charSequence, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static final String o00OoO0(@InterfaceC1993ka String str, @InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "prefix");
        if (!o00o0ooo(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoO00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return o00o0ooo(charSequence, charSequence2, false, 2, null) ? charSequence.subSequence(charSequence2.length(), charSequence.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoO0o(@InterfaceC1993ka CharSequence charSequence, int i, int i2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i2 < i) {
            throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
        }
        if (i2 == i) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i2 - i));
        sb.append(charSequence, 0, i);
        C4897ooooo0.OooOOOO(sb, "append(...)");
        sb.append(charSequence, i2, charSequence.length());
        C4897ooooo0.OooOOOO(sb, "append(...)");
        return sb;
    }

    @InterfaceC4629ooOoO0
    public static final String o00OoOO(String str, C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        return o00OoO(str, c4661ooOoOoo).toString();
    }

    @InterfaceC4629ooOoO0
    public static final String o00OoOO0(String str, int i, int i2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o00OoO0o(str, i, i2).toString();
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoOOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "suffix");
        return o00O0o0(charSequence, charSequence2, false, 2, null) ? charSequence.subSequence(0, charSequence.length() - charSequence2.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @InterfaceC1993ka
    public static final String o00OoOOo(@InterfaceC1993ka String str, @InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "suffix");
        if (!o00O0o0(str, charSequence, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "suffix");
        return (charSequence.length() >= charSequence2.length() + charSequence3.length() && o00o0ooo(charSequence, charSequence2, false, 2, null) && o00O0o0(charSequence, charSequence3, false, 2, null)) ? charSequence.subSequence(charSequence2.length(), charSequence.length() - charSequence3.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoOo0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "delimiter");
        return o00OoOo(charSequence, charSequence2, charSequence2);
    }

    @InterfaceC1993ka
    public static final CharSequence o00OoOoO(@InterfaceC1993ka CharSequence charSequence, int i, char c) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(charSequence);
        AbstractC4652ooOoOOoO it = new C4661ooOoOoo(1, i - charSequence.length()).iterator();
        while (it.hasNext()) {
            it.OooO0O0();
            sb.append(c);
        }
        return sb;
    }

    @InterfaceC1993ka
    public static final String o00OoOoo(@InterfaceC1993ka String str, @InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "delimiter");
        return o00Ooo00(str, charSequence, charSequence);
    }

    @InterfaceC4629ooOoO0
    public static final String o00Ooo0(CharSequence charSequence, C4029ol c4029ol, InterfaceC4234oo0OO00<? super InterfaceC1723h1, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        return c4029ol.OooOOO0(charSequence, interfaceC4234oo0OO00);
    }

    @InterfaceC1993ka
    public static final String o00Ooo00(@InterfaceC1993ka String str, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "prefix");
        C4897ooooo0.OooOOOo(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !o00o0ooo(str, charSequence, false, 2, null) || !o00O0o0(str, charSequence2, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC4629ooOoO0
    public static final String o00Ooo0O(CharSequence charSequence, C4029ol c4029ol, String str) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        C4897ooooo0.OooOOOo(str, "replacement");
        return c4029ol.OooOOO(charSequence, str);
    }

    @InterfaceC1993ka
    public static final String o00Ooo0o(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "replacement");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OO0O0 = o00OO0O0(str, c, 0, false, 6, null);
        return iO00OO0O0 == -1 ? str3 : o00o00oo(str, iO00OO0O0 + 1, str.length(), str2).toString();
    }

    public static /* synthetic */ String o00OooO(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return o00Ooo0o(str, c, str2, str3);
    }

    @InterfaceC1993ka
    public static final String o00OooO0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3, @InterfaceC1993ka String str4) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "replacement");
        C4897ooooo0.OooOOOo(str4, "missingDelimiterValue");
        int iO00OO0O = o00OO0O(str, str2, 0, false, 6, null);
        return iO00OO0O == -1 ? str4 : o00o00oo(str, iO00OO0O + str2.length(), str.length(), str3).toString();
    }

    public static /* synthetic */ String o00OooOO(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return o00OooO0(str, str2, str3, str4);
    }

    @InterfaceC1993ka
    public static final String o00OooOo(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "replacement");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OOOO0 = o00OOOO0(str, c, 0, false, 6, null);
        return iO00OOOO0 == -1 ? str3 : o00o00oo(str, iO00OOOO0 + 1, str.length(), str2).toString();
    }

    public static /* synthetic */ String o00OoooO(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return o00OooOo(str, c, str2, str3);
    }

    public static /* synthetic */ String o00Ooooo(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return o0O00o0(str, str2, str3, str4);
    }

    @InterfaceC1993ka
    public static final CharSequence o00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        return charSequence.subSequence(c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
    }

    @InterfaceC1993ka
    public static final CharSequence o00o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        C4897ooooo0.OooOOOo(charSequence2, "replacement");
        return o00o00oo(charSequence, c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1, charSequence2);
    }

    @InterfaceC1993ka
    public static final String o00o00(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3, @InterfaceC1993ka String str4) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "replacement");
        C4897ooooo0.OooOOOo(str4, "missingDelimiterValue");
        int iO00OOOO = o00OOOO(str, str2, 0, false, 6, null);
        return iO00OOOO == -1 ? str4 : o00o00oo(str, 0, iO00OOOO, str3).toString();
    }

    @InterfaceC1993ka
    public static final String o00o000(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3, @InterfaceC1993ka String str4) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "replacement");
        C4897ooooo0.OooOOOo(str4, "missingDelimiterValue");
        int iO00OO0O = o00OO0O(str, str2, 0, false, 6, null);
        return iO00OO0O == -1 ? str4 : o00o00oo(str, 0, iO00OO0O, str3).toString();
    }

    @InterfaceC1993ka
    public static final String o00o0000(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "replacement");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OO0O0 = o00OO0O0(str, c, 0, false, 6, null);
        return iO00OO0O0 == -1 ? str3 : o00o00oo(str, 0, iO00OO0O0, str2).toString();
    }

    public static /* synthetic */ String o00o000O(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return o00o0000(str, c, str2, str3);
    }

    public static /* synthetic */ String o00o000o(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return o00o000(str, str2, str3, str4);
    }

    public static /* synthetic */ String o00o00O0(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return oo00oO(str, c, str2, str3);
    }

    public static /* synthetic */ String o00o00Oo(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return o00o00(str, str2, str3, str4);
    }

    @InterfaceC4821oooOooO0(name = "replaceFirstCharWithChar")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String o00o00o(String str, InterfaceC4234oo0OO00<? super Character, Character> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        if (str.length() <= 0) {
            return str;
        }
        char cCharValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(0))).charValue();
        String strSubstring = str.substring(1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return cCharValue + strSubstring;
    }

    @InterfaceC4629ooOoO0
    public static final String o00o00o0(CharSequence charSequence, C4029ol c4029ol, String str) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        C4897ooooo0.OooOOOo(str, "replacement");
        return c4029ol.OooOOOO(charSequence, str);
    }

    @InterfaceC4821oooOooO0(name = "replaceFirstCharWithCharSequence")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0568Fc
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final String o00o00oO(String str, InterfaceC4234oo0OO00<? super Character, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(0))));
        String strSubstring = str.substring(1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @InterfaceC1993ka
    public static final CharSequence o00o00oo(@InterfaceC1993ka CharSequence charSequence, int i, int i2, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "replacement");
        if (i2 >= i) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i);
            C4897ooooo0.OooOOOO(sb, "append(...)");
            sb.append(charSequence2);
            sb.append(charSequence, i2, charSequence.length());
            C4897ooooo0.OooOOOO(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
    }

    @InterfaceC4629ooOoO0
    public static final String o00o0O0(String str, C4661ooOoOoo c4661ooOoOoo, CharSequence charSequence) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        C4897ooooo0.OooOOOo(charSequence, "replacement");
        return o00o0(str, c4661ooOoOoo, charSequence).toString();
    }

    @InterfaceC4629ooOoO0
    public static final String o00o0O00(String str, int i, int i2, CharSequence charSequence) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "replacement");
        return o00o00oo(str, i, i2, charSequence).toString();
    }

    public static final void o00o0O0O(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    @InterfaceC1993ka
    public static final List<String> o00o0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char[] cArr, boolean z, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "delimiters");
        if (cArr.length == 1) {
            return o00o0OOo(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableOooo0oO = C1911jq.Oooo0oO(o00Oo0oo(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterableOooo0oO, 10));
        Iterator it = iterableOooo0oO.iterator();
        while (it.hasNext()) {
            arrayList.add(o00oO00O(charSequence, (C4661ooOoOoo) it.next()));
        }
        return arrayList;
    }

    @InterfaceC4629ooOoO0
    public static final List<String> o00o0OO0(CharSequence charSequence, C4029ol c4029ol, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        return c4029ol.OooOOOo(charSequence, i);
    }

    @InterfaceC1993ka
    public static final List<String> o00o0OOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka String[] strArr, boolean z, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return o00o0OOo(charSequence, str, z, i);
            }
        }
        Iterable iterableOooo0oO = C1911jq.Oooo0oO(o0oOO(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(C3117o0oooo00.Ooooo00(iterableOooo0oO, 10));
        Iterator it = iterableOooo0oO.iterator();
        while (it.hasNext()) {
            arrayList.add(o00oO00O(charSequence, (C4661ooOoOoo) it.next()));
        }
        return arrayList;
    }

    public static final List<String> o00o0OOo(CharSequence charSequence, String str, boolean z, int i) {
        o00o0O0O(i);
        int length = 0;
        int iO00OO00O = o00OO00O(charSequence, str, 0, z);
        if (iO00OO00O == -1 || i == 1) {
            return C3112o0oooOo.OooOO0O(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? C0555Ek.OooOoo0(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iO00OO00O).toString());
            length = str.length() + iO00OO00O;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iO00OO00O = o00OO00O(charSequence, str, length, z);
        } while (iO00OO00O != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List o00o0Oo(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return o00o0OO(charSequence, cArr, z, i);
    }

    public static /* synthetic */ List o00o0Oo0(CharSequence charSequence, C4029ol c4029ol, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        return c4029ol.OooOOOo(charSequence, i);
    }

    public static /* synthetic */ List o00o0OoO(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return o00o0OOO(charSequence, strArr, z, i);
    }

    @InterfaceC5048qt(version = "1.6")
    @InterfaceC1610fI(markerClass = {InterfaceC4564ooOOOooo.class})
    @InterfaceC4629ooOoO0
    public static final InterfaceC1367bq<String> o00o0Ooo(CharSequence charSequence, C4029ol c4029ol, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        return c4029ol.OooOOo(charSequence, i);
    }

    public static /* synthetic */ InterfaceC1367bq o00o0o(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return o00o0o00(charSequence, cArr, z, i);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<String> o00o0o00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char[] cArr, boolean z, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "delimiters");
        return C1911jq.o0000oOo(o00Oo0oo(charSequence, cArr, 0, z, i, 2, null), new C5053OooO0o0(charSequence));
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<String> o00o0o0O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka String[] strArr, boolean z, int i) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(strArr, "delimiters");
        return C1911jq.o0000oOo(o0oOO(charSequence, strArr, 0, z, i, 2, null), new C5052OooO0Oo(charSequence));
    }

    public static /* synthetic */ InterfaceC1367bq o00o0o0o(CharSequence charSequence, C4029ol c4029ol, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4029ol, "regex");
        return c4029ol.OooOOo(charSequence, i);
    }

    public static final boolean o00o0oO(@InterfaceC1993ka CharSequence charSequence, char c, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.length() > 0 && C3015o0oOoo.Oooo0O0(charSequence.charAt(0), c, z);
    }

    public static /* synthetic */ InterfaceC1367bq o00o0oO0(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return o00o0o0O(charSequence, strArr, z, i);
    }

    public static final boolean o00o0oOO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? C4989pw.o000oooO((String) charSequence, (String) charSequence2, i, false, 4, null) : o00Oo(charSequence, i, charSequence2, 0, charSequence2.length(), z);
    }

    public static final boolean o00o0oOo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? C4989pw.o000oooo((String) charSequence, (String) charSequence2, false, 2, null) : o00Oo(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean o00o0oo(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return o00o0oOO(charSequence, charSequence2, i, z);
    }

    public static /* synthetic */ boolean o00o0oo0(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00o0oO(charSequence, c, z);
    }

    public static /* synthetic */ boolean o00o0ooo(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00o0oOo(charSequence, charSequence2, z);
    }

    @InterfaceC1993ka
    public static final String o00oO0(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "missingDelimiterValue");
        int iO00OO0O0 = o00OO0O0(str, c, 0, false, 6, null);
        if (iO00OO0O0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iO00OO0O0 + 1, str.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC4629ooOoO0
    public static final String o00oO000(CharSequence charSequence, int i, int i2) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.subSequence(i, i2).toString();
    }

    @InterfaceC1993ka
    public static final String o00oO00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        return charSequence.subSequence(c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1).toString();
    }

    @InterfaceC1993ka
    public static final String o00oO00o(@InterfaceC1993ka String str, @InterfaceC1993ka C4661ooOoOoo c4661ooOoOoo) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(c4661ooOoOoo, "range");
        String strSubstring = str.substring(c4661ooOoOoo.OooO0O0().intValue(), c4661ooOoOoo.OooO0oO().intValue() + 1);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static final String o00oO0O0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OO0O = o00OO0O(str, str2, 0, false, 6, null);
        if (iO00OO0O == -1) {
            return str3;
        }
        String strSubstring = str.substring(iO00OO0O + str2.length(), str.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static String o00oOO(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "missingDelimiterValue");
        int iO00OOOO0 = o00OOOO0(str, c, 0, false, 6, null);
        if (iO00OOOO0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(iO00OOOO0 + 1, str.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static final String o00oOOO0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OOOO = o00OOOO(str, str2, 0, false, 6, null);
        if (iO00OOOO == -1) {
            return str3;
        }
        String strSubstring = str.substring(iO00OOOO + str2.length(), str.length());
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String o00oOOOO(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return o00oOO(str, c, str2);
    }

    public static /* synthetic */ String o00oOOOo(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return o00oOOO0(str, str2, str3);
    }

    public static /* synthetic */ boolean o00oOOo(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00O0Ooo(charSequence, c, z);
    }

    @InterfaceC1993ka
    public static final String o00oOOo0(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "missingDelimiterValue");
        int iO00OO0O0 = o00OO0O0(str, c, 0, false, 6, null);
        if (iO00OO0O0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iO00OO0O0);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static final String o00oOOoO(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OO0O = o00OO0O(str, str2, 0, false, 6, null);
        if (iO00OO0O == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iO00OO0O);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String o00oOo(CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return charSequence.subSequence(i, i2).toString();
    }

    public static /* synthetic */ String o00oOo00(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return o00oOOo0(str, c, str2);
    }

    @InterfaceC1993ka
    public static final String o00oOo0O(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "missingDelimiterValue");
        int iO00OOOO0 = o00OOOO0(str, c, 0, false, 6, null);
        if (iO00OOOO0 == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iO00OOOO0);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    @InterfaceC1993ka
    public static final String o00oOo0o(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OOOO = o00OOOO(str, str2, 0, false, 6, null);
        if (iO00OOOO == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iO00OOOO);
        C4897ooooo0.OooOOOO(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String o00oOoO(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return o00oOo0o(str, str2, str3);
    }

    public static /* synthetic */ String o00oOoO0(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return o00oOo0O(str, c, str2);
    }

    @InterfaceC5048qt(version = "1.5")
    public static final boolean o00oOoOO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (C4897ooooo0.OooO0oO(str, "true")) {
            return true;
        }
        if (C4897ooooo0.OooO0oO(str, "false")) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: " + str);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC0687Ja
    public static final Boolean o00oOoOo(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        if (C4897ooooo0.OooO0oO(str, "true")) {
            return Boolean.TRUE;
        }
        if (C4897ooooo0.OooO0oO(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    @InterfaceC1993ka
    public static CharSequence o00oOoo0(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zOooOOo = C3018o0oOoo0O.OooOOo(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zOooOOo) {
                    break;
                }
                length--;
            } else if (zOooOOo) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static /* synthetic */ String o00oOooO(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return o00oOOoO(str, str2, str3);
    }

    @InterfaceC1993ka
    public static final CharSequence o00oOooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(!z ? i : length))).booleanValue();
            if (z) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @InterfaceC1993ka
    public static final CharSequence o00oo(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!C3018o0oOoo0O.OooOOo(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    @InterfaceC4629ooOoO0
    public static final String o00oo0(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o00oOoo0(str).toString();
    }

    @InterfaceC3495oOO0O0o(message = "Use parameters named startIndex and endIndex.", replaceWith = @InterfaceC0661Il(expression = "subSequence(startIndex = start, endIndex = end)", imports = {}))
    @InterfaceC4629ooOoO0
    public static final CharSequence o00oo000(String str, int i, int i2) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return str.subSequence(i, i2);
    }

    @InterfaceC1993ka
    public static final CharSequence o00oo00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char... cArr) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zO0OoOoO = C2585o0O000o.o0OoOoO(cArr, charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zO0OoOoO) {
                    break;
                }
                length--;
            } else if (zO0OoOoO) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @InterfaceC1993ka
    public static final CharSequence o00oo0O(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!C3018o0oOoo0O.OooOOo(charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return "";
    }

    @InterfaceC1993ka
    public static final String o00oo0O0(@InterfaceC1993ka String str, @InterfaceC1993ka char... cArr) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zO0OoOoO = C2585o0O000o.o0OoOoO(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zO0OoOoO) {
                    break;
                }
                length--;
            } else if (zO0OoOoO) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    @InterfaceC1993ka
    public static final String o00oo0OO(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zBooleanValue = interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(!z ? i : length))).booleanValue();
            if (z) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    @InterfaceC1993ka
    public static final CharSequence o00oo0Oo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    @InterfaceC4629ooOoO0
    public static final String o00oo0o(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o00oo0O(str).toString();
    }

    @InterfaceC1993ka
    public static final CharSequence o00oo0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char... cArr) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!C2585o0O000o.o0OoOoO(cArr, charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return "";
    }

    @InterfaceC1993ka
    public static final String o00oo0oO(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        CharSequence charSequenceSubSequence;
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(length))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    @InterfaceC1993ka
    public static final String o00ooO(@InterfaceC1993ka String str, @InterfaceC1993ka char... cArr) {
        CharSequence charSequenceSubSequence;
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!C2585o0O000o.o0OoOoO(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    @InterfaceC1993ka
    public static final CharSequence o00ooO0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char... cArr) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!C2585o0O000o.o0OoOoO(cArr, charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    @InterfaceC1993ka
    public static final CharSequence o00ooO00(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    @InterfaceC4629ooOoO0
    public static final String o00ooO0O(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return o00oo(str).toString();
    }

    @InterfaceC1993ka
    public static final String o00ooO0o(@InterfaceC1993ka String str, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Character, Boolean> interfaceC4234oo0OO00) {
        CharSequence charSequenceSubSequence;
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!interfaceC4234oo0OO00.OooOoO(Character.valueOf(str.charAt(i))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    @InterfaceC1993ka
    public static final String o0O00o0(@InterfaceC1993ka String str, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3, @InterfaceC1993ka String str4) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "delimiter");
        C4897ooooo0.OooOOOo(str3, "replacement");
        C4897ooooo0.OooOOOo(str4, "missingDelimiterValue");
        int iO00OOOO = o00OOOO(str, str2, 0, false, 6, null);
        return iO00OOOO == -1 ? str4 : o00o00oo(str, iO00OOOO + str2.length(), str.length(), str3).toString();
    }

    @InterfaceC1993ka
    public static final String o0O0o(@InterfaceC1993ka String str, @InterfaceC1993ka char... cArr) {
        CharSequence charSequenceSubSequence;
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!C2585o0O000o.o0OoOoO(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    public static final int o0o0Oo(@InterfaceC1993ka CharSequence charSequence, char c, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? oOooo0o(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static /* synthetic */ InterfaceC1367bq o0oOO(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return o00Oo0oO(charSequence, strArr, i, z, i2);
    }

    public static /* synthetic */ String o0oOOo(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return o00oO0(str, c, str2);
    }

    public static /* synthetic */ String o0ooOO(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return o00oO0O0(str, str2, str3);
    }

    public static final int oOooo0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka char[] cArr, int i, boolean z) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        C4897ooooo0.OooOOOo(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(C2585o0O000o.oOoo0O0(cArr), i);
        }
        for (int iOooOoo0 = C0555Ek.OooOoo0(i, o00O0oo0(charSequence)); -1 < iOooOoo0; iOooOoo0--) {
            char cCharAt = charSequence.charAt(iOooOoo0);
            for (char c : cArr) {
                if (C3015o0oOoo.Oooo0O0(c, cCharAt, z)) {
                    return iOooOoo0;
                }
            }
        }
        return -1;
    }

    @InterfaceC1993ka
    public static final String oo00oO(@InterfaceC1993ka String str, char c, @InterfaceC1993ka String str2, @InterfaceC1993ka String str3) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(str2, "replacement");
        C4897ooooo0.OooOOOo(str3, "missingDelimiterValue");
        int iO00OOOO0 = o00OOOO0(str, c, 0, false, 6, null);
        return iO00OOOO0 == -1 ? str3 : o00o00oo(str, 0, iO00OOOO0, str2).toString();
    }

    @InterfaceC4629ooOoO0
    public static final boolean oo0O(CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "<this>");
        return !C4989pw.o000Oooo(charSequence);
    }

    public static /* synthetic */ String oo0o0O0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00O0OO0(charSequence, charSequence2, z);
    }

    public static /* synthetic */ boolean oo0oOO0(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return o00O0OOo(charSequence, charSequence2, z);
    }
}
