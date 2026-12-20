package com.ninja.engine;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.oo0000o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nFloatList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatList\n*L\n1#1,969:1\n253#1,6:970\n279#1,6:976\n253#1,6:982\n75#1:988\n253#1,6:989\n253#1,6:995\n253#1,6:1001\n266#1,6:1007\n279#1,6:1013\n293#1,6:1019\n70#1:1025\n70#1:1026\n266#1,6:1027\n266#1,6:1033\n293#1,6:1039\n70#1:1045\n279#1,6:1046\n293#1,6:1052\n266#1,6:1058\n266#1,6:1064\n253#1,6:1070\n75#1:1076\n467#1,10:1077\n266#1,4:1087\n477#1,9:1091\n271#1:1100\n486#1,2:1101\n467#1,10:1103\n266#1,4:1113\n477#1,9:1117\n271#1:1126\n486#1,2:1127\n467#1,10:1129\n266#1,4:1139\n477#1,9:1143\n271#1:1152\n486#1,2:1153\n467#1,10:1155\n266#1,4:1165\n477#1,9:1169\n271#1:1178\n486#1,2:1179\n467#1,10:1181\n266#1,4:1191\n477#1,9:1195\n271#1:1204\n486#1,2:1205\n*S KotlinDebug\n*F\n+ 1 FloatList.kt\nandroidx/collection/FloatList\n*L\n96#1:970,6\n110#1:976,6\n122#1:982,6\n135#1:988\n153#1:989,6\n175#1:995,6\n192#1:1001,6\n208#1:1007,6\n225#1:1013,6\n241#1:1019,6\n306#1:1025\n317#1:1026\n343#1:1027,6\n357#1:1033,6\n371#1:1039,6\n397#1:1045\n407#1:1046,6\n420#1:1052,6\n445#1:1058,6\n476#1:1064,6\n494#1:1070,6\n510#1:1076\n-1#1:1077,10\n-1#1:1087,4\n-1#1:1091,9\n-1#1:1100\n-1#1:1101,2\n-1#1:1103,10\n-1#1:1113,4\n-1#1:1117,9\n-1#1:1126\n-1#1:1127,2\n-1#1:1129,10\n-1#1:1139,4\n-1#1:1143,9\n-1#1:1152\n-1#1:1153,2\n-1#1:1155,10\n-1#1:1165,4\n-1#1:1169,9\n-1#1:1178\n-1#1:1179,2\n-1#1:1181,10\n-1#1:1191,4\n-1#1:1195,9\n-1#1:1204\n-1#1:1205,2\n*E\n"})
public abstract class AbstractC4047oo0000o0 {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public float[] OooO00o;

    @InterfaceC4816oooOoo0
    public int OooO0O0;

    public AbstractC4047oo0000o0(int i) {
        this.OooO00o = i == 0 ? C4058oo000Oo.OooO0oO() : new float[i];
    }

    public static /* synthetic */ String Oooo(AbstractC4047oo0000o0 abstractC4047oo0000o0, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        return abstractC4047oo0000o0.Oooo0o(charSequence, charSequence5, charSequence6, i3, charSequence4);
    }

    public static /* synthetic */ String OoooO00(AbstractC4047oo0000o0 abstractC4047oo0000o0, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = abstractC4047oo0000o0.OooO00o;
        int i3 = abstractC4047oo0000o0.OooO0O0;
        for (int i4 = 0; i4 < i3; i4++) {
            float f = fArr[i4];
            if (i4 == i) {
                sb.append(charSequence4);
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i4 != 0) {
                sb.append(charSequence);
            }
            sb.append((CharSequence) interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final float OooO() {
        if (OooOoo0()) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        return this.OooO00o[0];
    }

    public final boolean OooO00o() {
        return OooOoo();
    }

    public final boolean OooO0O0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i2])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooO0OO(float f) {
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (fArr[i2] == f) {
                return true;
            }
        }
        return false;
    }

    public final boolean OooO0Oo(@InterfaceC1993ka AbstractC4047oo0000o0 abstractC4047oo0000o0) {
        C4897ooooo0.OooOOOo(abstractC4047oo0000o0, "elements");
        C4661ooOoOoo c4661ooOoOooO000o00o = C0555Ek.o000o00o(0, abstractC4047oo0000o0.OooO0O0);
        int iOooO0oo = c4661ooOoOooO000o00o.OooO0oo();
        int iOooO = c4661ooOoOooO000o00o.OooO();
        if (iOooO0oo > iOooO) {
            return true;
        }
        while (OooO0OO(abstractC4047oo0000o0.OooOOoo(iOooO0oo))) {
            if (iOooO0oo == iOooO) {
                return true;
            }
            iOooO0oo++;
        }
        return false;
    }

    public final int OooO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i3])).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    public final int OooO0o0() {
        return this.OooO0O0;
    }

    public final float OooO0oO(@InterfaceC4663ooOoOooO(from = 0) int i) {
        if (i >= 0 && i < this.OooO0O0) {
            return this.OooO00o[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final float OooO0oo(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, Float> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i >= this.OooO0O0) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)).floatValue() : this.OooO00o[i];
    }

    public final float OooOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue()) {
                return f;
            }
        }
        throw new NoSuchElementException("FloatList contains no element matching the predicate.");
    }

    public final <R> R OooOO0O(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super Float, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, Float.valueOf(fArr[i2]));
        }
        return r;
    }

    public final <R> R OooOO0o(R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super Float, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            R r2 = r;
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r2, Float.valueOf(fArr[i2]));
        }
        return r;
    }

    public final <R> R OooOOO(R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super Float, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), Float.valueOf(fArr[i]), r);
        }
    }

    public final <R> R OooOOO0(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Float, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = interfaceC4244oo0OO0oo.Ooooo00(Float.valueOf(fArr[i]), r);
        }
    }

    public final void OooOOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i2]));
        }
    }

    public final void OooOOOo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), Float.valueOf(fArr[i2]));
        }
    }

    public final void OooOOo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super Float, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), Float.valueOf(fArr[i]));
            }
        }
    }

    public final void OooOOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i]));
            }
        }
    }

    public final float OooOOoo(@InterfaceC4663ooOoOooO(from = 0) int i) {
        if (i >= 0 && i < this.OooO0O0) {
            return this.OooO00o[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @InterfaceC1993ka
    public final C4661ooOoOoo OooOo0() {
        return C0555Ek.o000o00o(0, this.OooO0O0);
    }

    @InterfaceC4663ooOoOooO(from = -1)
    public final int OooOo0O() {
        return this.OooO0O0 - 1;
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooOo0o() {
        return this.OooO0O0;
    }

    public final int OooOoO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public final int OooOoO0(float f) {
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (f == fArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    public final int OooOoOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i])).booleanValue());
        return i;
    }

    public final boolean OooOoo() {
        return this.OooO0O0 != 0;
    }

    public final boolean OooOoo0() {
        return this.OooO0O0 == 0;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooO() {
        return Oooo(this, null, null, null, 0, null, 31, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String OooOooo(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        sb.append((CharSequence) "");
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        String str;
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                str = "";
                break;
            }
            float f = fArr[i2];
            if (i2 == -1) {
                str = "...";
                break;
            }
            if (i2 != 0) {
                sb.append(charSequence);
            }
            sb.append(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
            i2++;
        }
        sb.append((CharSequence) str);
        String string = sb.toString();
        C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo000(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        return Oooo(this, charSequence, null, null, 0, null, 30, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo00O(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sb.append(charSequence);
            }
            sb.append(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        sb.append((CharSequence) "");
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo00o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return Oooo(this, charSequence, charSequence2, null, 0, null, 28, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0O0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return Oooo(this, charSequence, charSequence2, charSequence3, 0, null, 24, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0OO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return Oooo(this, charSequence, charSequence2, charSequence3, i, null, 16, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = this.OooO00o;
        int i2 = this.OooO0O0;
        for (int i3 = 0; i3 < i2; i3++) {
            float f = fArr[i3];
            if (i3 == i) {
                sb.append(charSequence4);
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append(charSequence);
            }
            sb.append(f);
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = this.OooO00o;
        int i2 = this.OooO0O0;
        for (int i3 = 0; i3 < i2; i3++) {
            float f = fArr[i3];
            if (i3 == i) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append(charSequence);
            }
            sb.append(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0oO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = this.OooO00o;
        int i2 = this.OooO0O0;
        for (int i3 = 0; i3 < i2; i3++) {
            float f = fArr[i3];
            if (i3 == i) {
                sb.append(charSequence4);
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append(charSequence);
            }
            sb.append(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0oo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "transform");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sb.append(charSequence);
            }
            sb.append(interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)));
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final int OoooO(float f) {
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (fArr[i] != f);
        return i;
    }

    public final float OoooO0() {
        if (OooOoo0()) {
            throw new NoSuchElementException("FloatList is empty.");
        }
        return this.OooO00o[this.OooO0O0 - 1];
    }

    public final float OoooO0O(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        float f;
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        do {
            i--;
            if (-1 >= i) {
                throw new NoSuchElementException("FloatList contains no element matching the predicate.");
            }
            f = fArr[i];
        } while (!interfaceC4234oo0OO00.OooOoO(Float.valueOf(f)).booleanValue());
        return f;
    }

    public final boolean OoooOO0() {
        return OooOoo0();
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof AbstractC4047oo0000o0) {
            AbstractC4047oo0000o0 abstractC4047oo0000o0 = (AbstractC4047oo0000o0) obj;
            int i = abstractC4047oo0000o0.OooO0O0;
            int i2 = this.OooO0O0;
            if (i == i2) {
                float[] fArr = this.OooO00o;
                float[] fArr2 = abstractC4047oo0000o0.OooO00o;
                C4661ooOoOoo c4661ooOoOooO000o00o = C0555Ek.o000o00o(0, i2);
                int iOooO0oo = c4661ooOoOooO000o00o.OooO0oo();
                int iOooO = c4661ooOoOooO000o00o.OooO();
                if (iOooO0oo > iOooO) {
                    return true;
                }
                while (fArr[iOooO0oo] == fArr2[iOooO0oo]) {
                    if (iOooO0oo == iOooO) {
                        return true;
                    }
                    iOooO0oo++;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        float[] fArr = this.OooO00o;
        int i = this.OooO0O0;
        int iFloatToIntBits = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iFloatToIntBits += Float.floatToIntBits(fArr[i2]) * 31;
        }
        return iFloatToIntBits;
    }

    public final boolean o000oOoO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super Float, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        float[] fArr = this.OooO00o;
        for (int i = this.OooO0O0 - 1; -1 < i; i--) {
            if (interfaceC4234oo0OO00.OooOoO(Float.valueOf(fArr[i])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public String toString() {
        return Oooo(this, null, "[", "]", 0, null, 25, null);
    }

    public /* synthetic */ AbstractC4047oo0000o0(int i, C3469oOO000oo c3469oOO000oo) {
        this(i);
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOo00() {
    }
}
