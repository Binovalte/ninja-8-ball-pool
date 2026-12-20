package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.ninja.engine.AbstractC3297oO0OO00o;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2776o0OOoooO;
import com.ninja.engine.C3242oO00oOO;
import com.ninja.engine.C3243oO00oOO0;
import com.ninja.engine.C3801oOo00ooO;
import com.ninja.engine.C4394oo0oooOO;
import com.ninja.engine.C5235tc;
import com.ninja.engine.C5450x6;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.JH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static final boolean OoooO = true;
    public static final String OoooO0 = "ConstraintLayout-2.2.0-alpha04";
    public static final String OoooO0O = "ConstraintLayout";
    public static final boolean OoooOO0 = false;
    public static final boolean OoooOOO = false;
    public static final int OoooOOo = 0;
    public static OooOOO0 OoooOo0 = null;
    public static final boolean o000oOoO = false;
    public SparseArray<View> OooOOoo;
    public int OooOo;
    public C3242oO00oOO OooOo0;
    public ArrayList<androidx.constraintlayout.widget.OooO0OO> OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public boolean OooOoO;
    public int OooOoO0;
    public int OooOoOO;
    public C0213OooO0Oo OooOoo;
    public OooO0o OooOoo0;
    public int OooOooO;
    public HashMap<String, Integer> OooOooo;
    public int Oooo;
    public int Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public C5450x6 Oooo0o;
    public SparseArray<C3243oO00oOO0> Oooo0o0;
    public OooO0OO Oooo0oO;
    public int Oooo0oo;
    public ArrayList<InterfaceC0212OooO0Oo> OoooO00;

    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C3243oO00oOO0.OooO0O0.values().length];
            OooO00o = iArr;
            try {
                iArr[C3243oO00oOO0.OooO0O0.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C3243oO00oOO0.OooO0O0.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C3243oO00oOO0.OooO0O0.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static class OooO0O0 extends ViewGroup.MarginLayoutParams {
        public static final int o0000 = 1;
        public static final int o00000 = 4;
        public static final int o000000 = 1;
        public static final int o000000O = 2;
        public static final int o000000o = 3;
        public static final int o00000O = 6;
        public static final int o00000O0 = 5;
        public static final int o00000OO = 7;
        public static final int o00000Oo = 8;
        public static final int o00000o0 = 1;
        public static final int o00000oO = 2;
        public static final int o00000oo = 0;
        public static final int o0000O0 = 2;
        public static final int o0000O00 = 2;
        public static final int o0000O0O = 3;
        public static final int o0000Ooo = 0;
        public static final int o0000oO = 1;
        public static final int o0000oo = 0;
        public static final int o000OOo = 1;
        public static final int o0O0O00 = 0;
        public static final int o0OO00O = -1;
        public static final int o0OOO0o = 0;
        public static final int o0Oo0oo = 0;
        public static final int oo0o0Oo = Integer.MIN_VALUE;
        public int OooO;
        public int OooO00o;
        public int OooO0O0;
        public float OooO0OO;
        public boolean OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public int OooO0oo;
        public int OooOO0;
        public int OooOO0O;
        public int OooOO0o;
        public int OooOOO;
        public int OooOOO0;
        public int OooOOOO;
        public int OooOOOo;
        public float OooOOo;
        public int OooOOo0;
        public int OooOOoo;
        public int OooOo;
        public int OooOo0;
        public int OooOo00;
        public int OooOo0O;
        public int OooOo0o;
        public int OooOoO;
        public int OooOoO0;
        public int OooOoOO;
        public int OooOoo;
        public int OooOoo0;
        public int OooOooO;
        public boolean OooOooo;
        public int Oooo;
        public String Oooo0;
        public boolean Oooo000;
        public float Oooo00O;
        public float Oooo00o;
        public float Oooo0O0;
        public int Oooo0OO;
        public float Oooo0o;
        public float Oooo0o0;
        public int Oooo0oO;
        public int Oooo0oo;
        public int OoooO;
        public int OoooO0;
        public int OoooO00;
        public int OoooO0O;
        public int OoooOO0;
        public float OoooOOO;
        public int OoooOOo;
        public int OoooOo0;
        public int OoooOoO;
        public boolean OoooOoo;
        public boolean Ooooo00;
        public String Ooooo0o;
        public int OooooO0;
        public boolean OooooOO;
        public boolean OooooOo;
        public boolean Oooooo;
        public boolean Oooooo0;
        public boolean OoooooO;
        public boolean Ooooooo;
        public float o000oOoO;
        public int o00O0O;
        public int o00Oo0;
        public int o00Ooo;
        public int o00o0O;
        public int o00oO0O;
        public int o00oO0o;
        public int o00ooo;
        public boolean o0OoOo0;
        public float o0ooOO0;
        public C3243oO00oOO0 o0ooOOo;
        public boolean o0ooOoO;
        public float oo000o;
        public int ooOO;

        public static class OooO00o {
            public static final int OooO = 8;
            public static final int OooO00o = 0;
            public static final int OooO0O0 = 1;
            public static final int OooO0OO = 2;
            public static final int OooO0Oo = 3;
            public static final int OooO0o = 5;
            public static final int OooO0o0 = 4;
            public static final int OooO0oO = 6;
            public static final int OooO0oo = 7;
            public static final int OooOO0 = 9;
            public static final int OooOO0O = 10;
            public static final int OooOO0o = 11;
            public static final int OooOOO = 13;
            public static final int OooOOO0 = 12;
            public static final int OooOOOO = 14;
            public static final int OooOOOo = 15;
            public static final int OooOOo = 17;
            public static final int OooOOo0 = 16;
            public static final int OooOOoo = 18;
            public static final int OooOo = 23;
            public static final int OooOo0 = 20;
            public static final int OooOo00 = 19;
            public static final int OooOo0O = 21;
            public static final int OooOo0o = 22;
            public static final int OooOoO = 25;
            public static final int OooOoO0 = 24;
            public static final int OooOoOO = 26;
            public static final int OooOoo = 28;
            public static final int OooOoo0 = 27;
            public static final int OooOooO = 29;
            public static final int OooOooo = 30;
            public static final int Oooo = 41;
            public static final int Oooo0 = 34;
            public static final int Oooo000 = 31;
            public static final int Oooo00O = 32;
            public static final int Oooo00o = 33;
            public static final int Oooo0O0 = 35;
            public static final int Oooo0OO = 36;
            public static final int Oooo0o = 38;
            public static final int Oooo0o0 = 37;
            public static final int Oooo0oO = 39;
            public static final int Oooo0oo = 40;
            public static final int OoooO = 45;
            public static final int OoooO0 = 43;
            public static final int OoooO00 = 42;
            public static final int OoooO0O = 44;
            public static final int OoooOO0 = 46;
            public static final int OoooOOO = 48;
            public static final int OoooOOo = 49;
            public static final int OoooOo0 = 50;
            public static final int OoooOoO = 51;
            public static final int OoooOoo = 52;
            public static final int Ooooo00 = 53;
            public static final int Ooooo0o = 54;
            public static final int OooooO0 = 55;
            public static final int OooooOO = 64;
            public static final int OooooOo = 65;
            public static final int Oooooo = 67;
            public static final int Oooooo0 = 66;
            public static final SparseIntArray OoooooO;
            public static final int o000oOoO = 47;

            static {
                SparseIntArray sparseIntArray = new SparseIntArray();
                OoooooO = sparseIntArray;
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOOO0, 64);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0oOo, 65);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0O0, 8);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0O, 9);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0o0, 10);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0o, 11);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOO0, 12);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOO00, 13);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0OoO, 14);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0Oo, 15);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0OOO, 16);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0Oo0, 52);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0OOo, 53);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0Ooo, 2);
                sparseIntArray.append(OooOO0O.OooO0OO.o00oOOo, 3);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0o00, 4);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOOo, 49);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOOoO, 50);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0o, 5);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0oO, 6);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0oOO, 7);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0O0O, 67);
                sparseIntArray.append(OooOO0O.OooO0OO.o000OOo0, 1);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0oO, 17);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0oo, 18);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0o0o, 19);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0o0O, 20);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OoOoO, 21);
                sparseIntArray.append(OooOO0O.OooO0OO.o00Oo00o, 22);
                sparseIntArray.append(OooOO0O.OooO0OO.o00Oo000, 23);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOooO, 24);
                sparseIntArray.append(OooOO0O.OooO0OO.o00Oo00, 25);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOooo, 26);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOoo, 55);
                sparseIntArray.append(OooOO0O.OooO0OO.o00Oo0O0, 54);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO000, 29);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOO0O, 30);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0o0, 44);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO00o, 45);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOO, 46);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO00O, 47);
                sparseIntArray.append(OooOO0O.OooO0OO.o0o0Oo, 48);
                sparseIntArray.append(OooOO0O.OooO0OO.oo0o0O0, 27);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0OO0, 28);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOOO, 31);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0oo0, 32);
                sparseIntArray.append(OooOO0O.OooO0OO.oOooo0o, 33);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOOOo, 34);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OOOo0, 35);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0ooo, 36);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0oo, 37);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O, 38);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0, 39);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO, 40);
                sparseIntArray.append(OooOO0O.OooO0OO.o00OO0OO, 41);
                sparseIntArray.append(OooOO0O.OooO0OO.oo0oOO0, 42);
                sparseIntArray.append(OooOO0O.OooO0OO.o00O0OO, 43);
                sparseIntArray.append(OooOO0O.OooO0OO.oo0O, 51);
                sparseIntArray.append(OooOO0O.OooO0OO.o00Oo0Oo, 66);
            }
        }

        public OooO0O0(int i, int i2) {
            super(i, i2);
            this.OooO00o = -1;
            this.OooO0O0 = -1;
            this.OooO0OO = -1.0f;
            this.OooO0Oo = true;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = -1;
            this.OooO0oo = -1;
            this.OooO = -1;
            this.OooOO0 = -1;
            this.OooOO0O = -1;
            this.OooOO0o = -1;
            this.OooOOO0 = -1;
            this.OooOOO = -1;
            this.OooOOOO = -1;
            this.OooOOOo = -1;
            this.OooOOo0 = 0;
            this.OooOOo = 0.0f;
            this.OooOOoo = -1;
            this.OooOo00 = -1;
            this.OooOo0 = -1;
            this.OooOo0O = -1;
            this.OooOo0o = Integer.MIN_VALUE;
            this.OooOo = Integer.MIN_VALUE;
            this.OooOoO0 = Integer.MIN_VALUE;
            this.OooOoO = Integer.MIN_VALUE;
            this.OooOoOO = Integer.MIN_VALUE;
            this.OooOoo0 = Integer.MIN_VALUE;
            this.OooOoo = Integer.MIN_VALUE;
            this.OooOooO = 0;
            this.OooOooo = true;
            this.Oooo000 = true;
            this.Oooo00O = 0.5f;
            this.Oooo00o = 0.5f;
            this.Oooo0 = null;
            this.Oooo0O0 = 0.0f;
            this.Oooo0OO = 1;
            this.Oooo0o0 = -1.0f;
            this.Oooo0o = -1.0f;
            this.Oooo0oO = 0;
            this.Oooo0oo = 0;
            this.Oooo = 0;
            this.OoooO00 = 0;
            this.OoooO0 = 0;
            this.OoooO0O = 0;
            this.OoooO = 0;
            this.OoooOO0 = 0;
            this.o000oOoO = 1.0f;
            this.OoooOOO = 1.0f;
            this.OoooOOo = -1;
            this.OoooOo0 = -1;
            this.OoooOoO = -1;
            this.OoooOoo = false;
            this.Ooooo00 = false;
            this.Ooooo0o = null;
            this.OooooO0 = 0;
            this.OooooOO = true;
            this.OooooOo = true;
            this.Oooooo0 = false;
            this.Oooooo = false;
            this.OoooooO = false;
            this.Ooooooo = false;
            this.o0OoOo0 = false;
            this.ooOO = -1;
            this.o00O0O = -1;
            this.o00Oo0 = -1;
            this.o00Ooo = -1;
            this.o00o0O = Integer.MIN_VALUE;
            this.o00ooo = Integer.MIN_VALUE;
            this.oo000o = 0.5f;
            this.o0ooOOo = new C3243oO00oOO0();
            this.o0ooOoO = false;
        }

        public String OooO00o() {
            return this.Ooooo0o;
        }

        public C3243oO00oOO0 OooO0O0() {
            return this.o0ooOOo;
        }

        public void OooO0OO() {
            C3243oO00oOO0 c3243oO00oOO0 = this.o0ooOOo;
            if (c3243oO00oOO0 != null) {
                c3243oO00oOO0.o0000oo();
            }
        }

        public void OooO0Oo(String str) {
            this.o0ooOOo.o0000oOo(str);
        }

        public void OooO0o0() {
            this.Oooooo = false;
            this.OooooOO = true;
            this.OooooOo = true;
            int i = ((ViewGroup.MarginLayoutParams) this).width;
            if (i == -2 && this.OoooOoo) {
                this.OooooOO = false;
                if (this.Oooo == 0) {
                    this.Oooo = 1;
                }
            }
            int i2 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i2 == -2 && this.Ooooo00) {
                this.OooooOo = false;
                if (this.OoooO00 == 0) {
                    this.OoooO00 = 1;
                }
            }
            if (i == 0 || i == -1) {
                this.OooooOO = false;
                if (i == 0 && this.Oooo == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.OoooOoo = true;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.OooooOo = false;
                if (i2 == 0 && this.OoooO00 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.Ooooo00 = true;
                }
            }
            if (this.OooO0OO == -1.0f && this.OooO00o == -1 && this.OooO0O0 == -1) {
                return;
            }
            this.Oooooo = true;
            this.OooooOO = true;
            this.OooooOo = true;
            if (!(this.o0ooOOo instanceof C4394oo0oooOO)) {
                this.o0ooOOo = new C4394oo0oooOO();
            }
            ((C4394oo0oooOO) this.o0ooOOo).o00O00Oo(this.OoooOoO);
        }

        /* JADX WARN: Code duplicated, block: B:17:0x004a  */
        /* JADX WARN: Code duplicated, block: B:20:0x0051  */
        /* JADX WARN: Code duplicated, block: B:23:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0064  */
        /* JADX WARN: Code duplicated, block: B:38:0x007a  */
        /* JADX WARN: Code duplicated, block: B:39:0x0082 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:40:0x0084  */
        /* JADX WARN: Code duplicated, block: B:42:0x008b A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:43:0x008d  */
        /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public void resolveLayoutDirection(int i) {
            int i2;
            int i3;
            int i4;
            int i5;
            int i6 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i7 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i);
            boolean z = false;
            boolean z2 = 1 == getLayoutDirection();
            this.o00Oo0 = -1;
            this.o00Ooo = -1;
            this.ooOO = -1;
            this.o00O0O = -1;
            this.o00o0O = this.OooOo0o;
            this.o00ooo = this.OooOoO0;
            float f = this.Oooo00O;
            this.oo000o = f;
            int i8 = this.OooO00o;
            this.o00oO0o = i8;
            int i9 = this.OooO0O0;
            this.o00oO0O = i9;
            float f2 = this.OooO0OO;
            this.o0ooOO0 = f2;
            if (z2) {
                int i10 = this.OooOOoo;
                if (i10 != -1) {
                    this.o00Oo0 = i10;
                } else {
                    int i11 = this.OooOo00;
                    if (i11 != -1) {
                        this.o00Ooo = i11;
                    } else {
                        i2 = this.OooOo0;
                        if (i2 != -1) {
                            this.o00O0O = i2;
                            z = true;
                        }
                        i3 = this.OooOo0O;
                        if (i3 != -1) {
                            this.ooOO = i3;
                            z = true;
                        }
                        i4 = this.OooOoOO;
                        if (i4 != Integer.MIN_VALUE) {
                            this.o00ooo = i4;
                        }
                        i5 = this.OooOoo0;
                        if (i5 != Integer.MIN_VALUE) {
                            this.o00o0O = i5;
                        }
                        if (z) {
                            this.oo000o = 1.0f - f;
                        }
                        if (this.Oooooo && this.OoooOoO == 1 && this.OooO0Oo) {
                            if (f2 != -1.0f) {
                                this.o0ooOO0 = 1.0f - f2;
                                this.o00oO0o = -1;
                                this.o00oO0O = -1;
                            } else {
                                if (i8 != -1) {
                                    this.o00oO0O = i8;
                                    this.o00oO0o = -1;
                                } else if (i9 != -1) {
                                    this.o00oO0o = i9;
                                    this.o00oO0O = -1;
                                }
                                this.o0ooOO0 = -1.0f;
                            }
                        }
                    }
                }
                z = true;
                i2 = this.OooOo0;
                if (i2 != -1) {
                    this.o00O0O = i2;
                    z = true;
                }
                i3 = this.OooOo0O;
                if (i3 != -1) {
                    this.ooOO = i3;
                    z = true;
                }
                i4 = this.OooOoOO;
                if (i4 != Integer.MIN_VALUE) {
                    this.o00ooo = i4;
                }
                i5 = this.OooOoo0;
                if (i5 != Integer.MIN_VALUE) {
                    this.o00o0O = i5;
                }
                if (z) {
                    this.oo000o = 1.0f - f;
                }
                if (this.Oooooo) {
                    if (f2 != -1.0f) {
                        this.o0ooOO0 = 1.0f - f2;
                        this.o00oO0o = -1;
                        this.o00oO0O = -1;
                    } else {
                        if (i8 != -1) {
                            this.o00oO0O = i8;
                            this.o00oO0o = -1;
                        } else if (i9 != -1) {
                            this.o00oO0o = i9;
                            this.o00oO0O = -1;
                        }
                        this.o0ooOO0 = -1.0f;
                    }
                }
            } else {
                int i12 = this.OooOOoo;
                if (i12 != -1) {
                    this.o00O0O = i12;
                }
                int i13 = this.OooOo00;
                if (i13 != -1) {
                    this.ooOO = i13;
                }
                int i14 = this.OooOo0;
                if (i14 != -1) {
                    this.o00Oo0 = i14;
                }
                int i15 = this.OooOo0O;
                if (i15 != -1) {
                    this.o00Ooo = i15;
                }
                int i16 = this.OooOoOO;
                if (i16 != Integer.MIN_VALUE) {
                    this.o00o0O = i16;
                }
                int i17 = this.OooOoo0;
                if (i17 != Integer.MIN_VALUE) {
                    this.o00ooo = i17;
                }
            }
            if (this.OooOo0 == -1 && this.OooOo0O == -1 && this.OooOo00 == -1 && this.OooOOoo == -1) {
                int i18 = this.OooO0oO;
                if (i18 != -1) {
                    this.o00Oo0 = i18;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                    }
                } else {
                    int i19 = this.OooO0oo;
                    if (i19 != -1) {
                        this.o00Ooo = i19;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i7 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i7;
                        }
                    }
                }
                int i20 = this.OooO0o0;
                if (i20 != -1) {
                    this.ooOO = i20;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                } else {
                    int i21 = this.OooO0o;
                    if (i21 == -1) {
                        return;
                    }
                    this.o00O0O = i21;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i6 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i6;
            }
        }

        public OooO0O0(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO00o = -1;
            this.OooO0O0 = -1;
            this.OooO0OO = -1.0f;
            this.OooO0Oo = true;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = -1;
            this.OooO0oo = -1;
            this.OooO = -1;
            this.OooOO0 = -1;
            this.OooOO0O = -1;
            this.OooOO0o = -1;
            this.OooOOO0 = -1;
            this.OooOOO = -1;
            this.OooOOOO = -1;
            this.OooOOOo = -1;
            this.OooOOo0 = 0;
            this.OooOOo = 0.0f;
            this.OooOOoo = -1;
            this.OooOo00 = -1;
            this.OooOo0 = -1;
            this.OooOo0O = -1;
            this.OooOo0o = Integer.MIN_VALUE;
            this.OooOo = Integer.MIN_VALUE;
            this.OooOoO0 = Integer.MIN_VALUE;
            this.OooOoO = Integer.MIN_VALUE;
            this.OooOoOO = Integer.MIN_VALUE;
            this.OooOoo0 = Integer.MIN_VALUE;
            this.OooOoo = Integer.MIN_VALUE;
            this.OooOooO = 0;
            this.OooOooo = true;
            this.Oooo000 = true;
            this.Oooo00O = 0.5f;
            this.Oooo00o = 0.5f;
            this.Oooo0 = null;
            this.Oooo0O0 = 0.0f;
            this.Oooo0OO = 1;
            this.Oooo0o0 = -1.0f;
            this.Oooo0o = -1.0f;
            this.Oooo0oO = 0;
            this.Oooo0oo = 0;
            this.Oooo = 0;
            this.OoooO00 = 0;
            this.OoooO0 = 0;
            this.OoooO0O = 0;
            this.OoooO = 0;
            this.OoooOO0 = 0;
            this.o000oOoO = 1.0f;
            this.OoooOOO = 1.0f;
            this.OoooOOo = -1;
            this.OoooOo0 = -1;
            this.OoooOoO = -1;
            this.OoooOoo = false;
            this.Ooooo00 = false;
            this.Ooooo0o = null;
            this.OooooO0 = 0;
            this.OooooOO = true;
            this.OooooOo = true;
            this.Oooooo0 = false;
            this.Oooooo = false;
            this.OoooooO = false;
            this.Ooooooo = false;
            this.o0OoOo0 = false;
            this.ooOO = -1;
            this.o00O0O = -1;
            this.o00Oo0 = -1;
            this.o00Ooo = -1;
            this.o00o0O = Integer.MIN_VALUE;
            this.o00ooo = Integer.MIN_VALUE;
            this.oo000o = 0.5f;
            this.o0ooOOo = new C3243oO00oOO0();
            this.o0ooOoO = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o000OOO);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = OooO00o.OoooooO.get(index);
                switch (i2) {
                    case 1:
                        this.OoooOoO = typedArrayObtainStyledAttributes.getInt(index, this.OoooOoO);
                        break;
                    case 2:
                        int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOOo);
                        this.OooOOOo = resourceId;
                        if (resourceId == -1) {
                            this.OooOOOo = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 3:
                        this.OooOOo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOOo0);
                        break;
                    case 4:
                        float f = typedArrayObtainStyledAttributes.getFloat(index, this.OooOOo) % 360.0f;
                        this.OooOOo = f;
                        if (f < 0.0f) {
                            this.OooOOo = (360.0f - f) % 360.0f;
                        }
                        break;
                    case 5:
                        this.OooO00o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooO00o);
                        break;
                    case 6:
                        this.OooO0O0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooO0O0);
                        break;
                    case 7:
                        this.OooO0OO = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0OO);
                        break;
                    case 8:
                        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0o0);
                        this.OooO0o0 = resourceId2;
                        if (resourceId2 == -1) {
                            this.OooO0o0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 9:
                        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0o);
                        this.OooO0o = resourceId3;
                        if (resourceId3 == -1) {
                            this.OooO0o = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 10:
                        int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0oO);
                        this.OooO0oO = resourceId4;
                        if (resourceId4 == -1) {
                            this.OooO0oO = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 11:
                        int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO0oo);
                        this.OooO0oo = resourceId5;
                        if (resourceId5 == -1) {
                            this.OooO0oo = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 12:
                        int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooO);
                        this.OooO = resourceId6;
                        if (resourceId6 == -1) {
                            this.OooO = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 13:
                        int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOO0);
                        this.OooOO0 = resourceId7;
                        if (resourceId7 == -1) {
                            this.OooOO0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 14:
                        int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOO0O);
                        this.OooOO0O = resourceId8;
                        if (resourceId8 == -1) {
                            this.OooOO0O = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 15:
                        int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOO0o);
                        this.OooOO0o = resourceId9;
                        if (resourceId9 == -1) {
                            this.OooOO0o = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 16:
                        int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOO0);
                        this.OooOOO0 = resourceId10;
                        if (resourceId10 == -1) {
                            this.OooOOO0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 17:
                        int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOoo);
                        this.OooOOoo = resourceId11;
                        if (resourceId11 == -1) {
                            this.OooOOoo = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 18:
                        int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo00);
                        this.OooOo00 = resourceId12;
                        if (resourceId12 == -1) {
                            this.OooOo00 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 19:
                        int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo0);
                        this.OooOo0 = resourceId13;
                        if (resourceId13 == -1) {
                            this.OooOo0 = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 20:
                        int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOo0O);
                        this.OooOo0O = resourceId14;
                        if (resourceId14 == -1) {
                            this.OooOo0O = typedArrayObtainStyledAttributes.getInt(index, -1);
                        }
                        break;
                    case 21:
                        this.OooOo0o = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOo0o);
                        break;
                    case 22:
                        this.OooOo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOo);
                        break;
                    case 23:
                        this.OooOoO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOoO0);
                        break;
                    case 24:
                        this.OooOoO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOoO);
                        break;
                    case 25:
                        this.OooOoOO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOoOO);
                        break;
                    case 26:
                        this.OooOoo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOoo0);
                        break;
                    case 27:
                        this.OoooOoo = typedArrayObtainStyledAttributes.getBoolean(index, this.OoooOoo);
                        break;
                    case 28:
                        this.Ooooo00 = typedArrayObtainStyledAttributes.getBoolean(index, this.Ooooo00);
                        break;
                    case 29:
                        this.Oooo00O = typedArrayObtainStyledAttributes.getFloat(index, this.Oooo00O);
                        break;
                    case 30:
                        this.Oooo00o = typedArrayObtainStyledAttributes.getFloat(index, this.Oooo00o);
                        break;
                    case 31:
                        this.Oooo = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.OoooO00 = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.OoooO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO0);
                        } catch (Exception unused) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.OoooO0) == -2) {
                                this.OoooO0 = -2;
                            }
                        }
                        break;
                    case 34:
                        try {
                            this.OoooO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO);
                        } catch (Exception unused2) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.OoooO) == -2) {
                                this.OoooO = -2;
                            }
                        }
                        break;
                    case 35:
                        this.o000oOoO = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.o000oOoO));
                        this.Oooo = 2;
                        break;
                    case 36:
                        try {
                            this.OoooO0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO0O);
                        } catch (Exception unused3) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.OoooO0O) == -2) {
                                this.OoooO0O = -2;
                            }
                        }
                        break;
                    case 37:
                        try {
                            this.OoooOO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooOO0);
                        } catch (Exception unused4) {
                            if (typedArrayObtainStyledAttributes.getInt(index, this.OoooOO0) == -2) {
                                this.OoooOO0 = -2;
                            }
                        }
                        break;
                    case 38:
                        this.OoooOOO = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, this.OoooOOO));
                        this.OoooO00 = 2;
                        break;
                    default:
                        switch (i2) {
                            case 44:
                                OooO0o.o000000o(this, typedArrayObtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.Oooo0o0 = typedArrayObtainStyledAttributes.getFloat(index, this.Oooo0o0);
                                break;
                            case 46:
                                this.Oooo0o = typedArrayObtainStyledAttributes.getFloat(index, this.Oooo0o);
                                break;
                            case 47:
                                this.Oooo0oO = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.Oooo0oo = typedArrayObtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.OoooOOo = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OoooOOo);
                                break;
                            case 50:
                                this.OoooOo0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OoooOo0);
                                break;
                            case 51:
                                this.Ooooo0o = typedArrayObtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOO);
                                this.OooOOO = resourceId15;
                                if (resourceId15 == -1) {
                                    this.OooOOO = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 53:
                                int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOOO);
                                this.OooOOOO = resourceId16;
                                if (resourceId16 == -1) {
                                    this.OooOOOO = typedArrayObtainStyledAttributes.getInt(index, -1);
                                }
                                break;
                            case 54:
                                this.OooOooO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOooO);
                                break;
                            case 55:
                                this.OooOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOoo);
                                break;
                            default:
                                switch (i2) {
                                    case 64:
                                        OooO0o.o000000(this, typedArrayObtainStyledAttributes, index, 0);
                                        this.OooOooo = true;
                                        break;
                                    case 65:
                                        OooO0o.o000000(this, typedArrayObtainStyledAttributes, index, 1);
                                        this.Oooo000 = true;
                                        break;
                                    case 66:
                                        this.OooooO0 = typedArrayObtainStyledAttributes.getInt(index, this.OooooO0);
                                        break;
                                    case 67:
                                        this.OooO0Oo = typedArrayObtainStyledAttributes.getBoolean(index, this.OooO0Oo);
                                        break;
                                }
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            OooO0o0();
        }

        @SuppressLint({"ClassVerificationFailure"})
        public OooO0O0(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO00o = -1;
            this.OooO0O0 = -1;
            this.OooO0OO = -1.0f;
            this.OooO0Oo = true;
            this.OooO0o0 = -1;
            this.OooO0o = -1;
            this.OooO0oO = -1;
            this.OooO0oo = -1;
            this.OooO = -1;
            this.OooOO0 = -1;
            this.OooOO0O = -1;
            this.OooOO0o = -1;
            this.OooOOO0 = -1;
            this.OooOOO = -1;
            this.OooOOOO = -1;
            this.OooOOOo = -1;
            this.OooOOo0 = 0;
            this.OooOOo = 0.0f;
            this.OooOOoo = -1;
            this.OooOo00 = -1;
            this.OooOo0 = -1;
            this.OooOo0O = -1;
            this.OooOo0o = Integer.MIN_VALUE;
            this.OooOo = Integer.MIN_VALUE;
            this.OooOoO0 = Integer.MIN_VALUE;
            this.OooOoO = Integer.MIN_VALUE;
            this.OooOoOO = Integer.MIN_VALUE;
            this.OooOoo0 = Integer.MIN_VALUE;
            this.OooOoo = Integer.MIN_VALUE;
            this.OooOooO = 0;
            this.OooOooo = true;
            this.Oooo000 = true;
            this.Oooo00O = 0.5f;
            this.Oooo00o = 0.5f;
            this.Oooo0 = null;
            this.Oooo0O0 = 0.0f;
            this.Oooo0OO = 1;
            this.Oooo0o0 = -1.0f;
            this.Oooo0o = -1.0f;
            this.Oooo0oO = 0;
            this.Oooo0oo = 0;
            this.Oooo = 0;
            this.OoooO00 = 0;
            this.OoooO0 = 0;
            this.OoooO0O = 0;
            this.OoooO = 0;
            this.OoooOO0 = 0;
            this.o000oOoO = 1.0f;
            this.OoooOOO = 1.0f;
            this.OoooOOo = -1;
            this.OoooOo0 = -1;
            this.OoooOoO = -1;
            this.OoooOoo = false;
            this.Ooooo00 = false;
            this.Ooooo0o = null;
            this.OooooO0 = 0;
            this.OooooOO = true;
            this.OooooOo = true;
            this.Oooooo0 = false;
            this.Oooooo = false;
            this.OoooooO = false;
            this.Ooooooo = false;
            this.o0OoOo0 = false;
            this.ooOO = -1;
            this.o00O0O = -1;
            this.o00Oo0 = -1;
            this.o00Ooo = -1;
            this.o00o0O = Integer.MIN_VALUE;
            this.o00ooo = Integer.MIN_VALUE;
            this.oo000o = 0.5f;
            this.o0ooOOo = new C3243oO00oOO0();
            this.o0ooOoO = false;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof OooO0O0) {
                OooO0O0 oooO0O0 = (OooO0O0) layoutParams;
                this.OooO00o = oooO0O0.OooO00o;
                this.OooO0O0 = oooO0O0.OooO0O0;
                this.OooO0OO = oooO0O0.OooO0OO;
                this.OooO0Oo = oooO0O0.OooO0Oo;
                this.OooO0o0 = oooO0O0.OooO0o0;
                this.OooO0o = oooO0O0.OooO0o;
                this.OooO0oO = oooO0O0.OooO0oO;
                this.OooO0oo = oooO0O0.OooO0oo;
                this.OooO = oooO0O0.OooO;
                this.OooOO0 = oooO0O0.OooOO0;
                this.OooOO0O = oooO0O0.OooOO0O;
                this.OooOO0o = oooO0O0.OooOO0o;
                this.OooOOO0 = oooO0O0.OooOOO0;
                this.OooOOO = oooO0O0.OooOOO;
                this.OooOOOO = oooO0O0.OooOOOO;
                this.OooOOOo = oooO0O0.OooOOOo;
                this.OooOOo0 = oooO0O0.OooOOo0;
                this.OooOOo = oooO0O0.OooOOo;
                this.OooOOoo = oooO0O0.OooOOoo;
                this.OooOo00 = oooO0O0.OooOo00;
                this.OooOo0 = oooO0O0.OooOo0;
                this.OooOo0O = oooO0O0.OooOo0O;
                this.OooOo0o = oooO0O0.OooOo0o;
                this.OooOo = oooO0O0.OooOo;
                this.OooOoO0 = oooO0O0.OooOoO0;
                this.OooOoO = oooO0O0.OooOoO;
                this.OooOoOO = oooO0O0.OooOoOO;
                this.OooOoo0 = oooO0O0.OooOoo0;
                this.OooOoo = oooO0O0.OooOoo;
                this.OooOooO = oooO0O0.OooOooO;
                this.Oooo00O = oooO0O0.Oooo00O;
                this.Oooo00o = oooO0O0.Oooo00o;
                this.Oooo0 = oooO0O0.Oooo0;
                this.Oooo0O0 = oooO0O0.Oooo0O0;
                this.Oooo0OO = oooO0O0.Oooo0OO;
                this.Oooo0o0 = oooO0O0.Oooo0o0;
                this.Oooo0o = oooO0O0.Oooo0o;
                this.Oooo0oO = oooO0O0.Oooo0oO;
                this.Oooo0oo = oooO0O0.Oooo0oo;
                this.OoooOoo = oooO0O0.OoooOoo;
                this.Ooooo00 = oooO0O0.Ooooo00;
                this.Oooo = oooO0O0.Oooo;
                this.OoooO00 = oooO0O0.OoooO00;
                this.OoooO0 = oooO0O0.OoooO0;
                this.OoooO = oooO0O0.OoooO;
                this.OoooO0O = oooO0O0.OoooO0O;
                this.OoooOO0 = oooO0O0.OoooOO0;
                this.o000oOoO = oooO0O0.o000oOoO;
                this.OoooOOO = oooO0O0.OoooOOO;
                this.OoooOOo = oooO0O0.OoooOOo;
                this.OoooOo0 = oooO0O0.OoooOo0;
                this.OoooOoO = oooO0O0.OoooOoO;
                this.OooooOO = oooO0O0.OooooOO;
                this.OooooOo = oooO0O0.OooooOo;
                this.Oooooo0 = oooO0O0.Oooooo0;
                this.Oooooo = oooO0O0.Oooooo;
                this.ooOO = oooO0O0.ooOO;
                this.o00O0O = oooO0O0.o00O0O;
                this.o00Oo0 = oooO0O0.o00Oo0;
                this.o00Ooo = oooO0O0.o00Ooo;
                this.o00o0O = oooO0O0.o00o0O;
                this.o00ooo = oooO0O0.o00ooo;
                this.oo000o = oooO0O0.oo000o;
                this.Ooooo0o = oooO0O0.Ooooo0o;
                this.OooooO0 = oooO0O0.OooooO0;
                this.o0ooOOo = oooO0O0.o0ooOOo;
                this.OooOooo = oooO0O0.OooOooo;
                this.Oooo000 = oooO0O0.Oooo000;
            }
        }
    }

    public class OooO0OO implements C2776o0OOoooO.OooO0O0 {
        public ConstraintLayout OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;

        public OooO0OO(ConstraintLayout constraintLayout) {
            this.OooO00o = constraintLayout;
        }

        @Override // com.ninja.engine.C2776o0OOoooO.OooO0O0
        public final void OooO00o() {
            int childCount = this.OooO00o.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.OooO00o.getChildAt(i);
                if (childAt instanceof OooOO0) {
                    ((OooOO0) childAt).OooO0O0(this.OooO00o);
                }
            }
            int size = this.OooO00o.OooOo00.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ((androidx.constraintlayout.widget.OooO0OO) this.OooO00o.OooOo00.get(i2)).Oooo00O(this.OooO00o);
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:113:0x01c4  */
        /* JADX WARN: Code duplicated, block: B:114:0x01c6  */
        /* JADX WARN: Code duplicated, block: B:116:0x01c9  */
        /* JADX WARN: Code duplicated, block: B:117:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:124:0x01d7  */
        /* JADX WARN: Code duplicated, block: B:130:0x01e1  */
        /* JADX WARN: Code duplicated, block: B:136:0x01ed  */
        /* JADX WARN: Code duplicated, block: B:141:0x01f8  */
        /* JADX WARN: Code duplicated, block: B:143:0x01fb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:144:0x01fc  */
        /* JADX WARN: Code duplicated, block: B:156:0x0221  */
        /* JADX WARN: Code duplicated, block: B:158:0x0225  */
        /* JADX WARN: Code duplicated, block: B:161:0x0233  */
        /* JADX WARN: Code duplicated, block: B:164:0x0249  */
        /* JADX WARN: Code duplicated, block: B:165:0x024e  */
        /* JADX WARN: Code duplicated, block: B:168:0x0253  */
        /* JADX WARN: Code duplicated, block: B:171:0x025b  */
        /* JADX WARN: Code duplicated, block: B:172:0x0262  */
        /* JADX WARN: Code duplicated, block: B:175:0x0269  */
        /* JADX WARN: Code duplicated, block: B:178:0x027c  */
        /* JADX WARN: Code duplicated, block: B:180:0x0280 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:182:0x028a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:183:0x028c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:186:0x0296 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:189:0x029b  */
        /* JADX WARN: Code duplicated, block: B:191:0x029f  */
        /* JADX WARN: Code duplicated, block: B:192:0x02a4  */
        /* JADX WARN: Code duplicated, block: B:194:0x02a8  */
        /* JADX WARN: Code duplicated, block: B:195:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:198:0x02c4  */
        /* JADX WARN: Code duplicated, block: B:199:0x02c6  */
        /* JADX WARN: Code duplicated, block: B:206:0x02d2  */
        /* JADX WARN: Code duplicated, block: B:209:0x02d9  */
        /* JADX WARN: Code duplicated, block: B:218:0x02f8  */
        /* JADX WARN: Code duplicated, block: B:220:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:56:0x00d7  */
        /* JADX WARN: Code duplicated, block: B:58:0x00da  */
        /* JADX WARN: Code duplicated, block: B:60:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:63:0x00e2  */
        /* JADX WARN: Code duplicated, block: B:65:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:66:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:71:0x00fa  */
        /* JADX WARN: Code duplicated, block: B:73:0x0104  */
        /* JADX WARN: Code duplicated, block: B:74:0x0106  */
        /* JADX WARN: Code duplicated, block: B:77:0x010d A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:84:0x011d  */
        /* JADX WARN: Code duplicated, block: B:85:0x0128  */
        /* JADX WARN: Code duplicated, block: B:87:0x0137  */
        /* JADX WARN: Code duplicated, block: B:88:0x013d  */
        @Override // com.ninja.engine.C2776o0OOoooO.OooO0O0
        @SuppressLint({"WrongCall"})
        public final void OooO0O0(C3243oO00oOO0 c3243oO00oOO0, C2776o0OOoooO.OooO00o oooO00o) {
            long jNanoTime;
            int iMakeMeasureSpec;
            int childMeasureSpec;
            int i;
            int iMakeMeasureSpec2;
            C3242oO00oOO c3242oO00oOO;
            C3243oO00oOO0.OooO0O0 oooO0O0;
            boolean z;
            boolean z2;
            C3243oO00oOO0.OooO0O0 oooO0O1;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            OooO0O0 oooO0O2;
            int i2;
            long j;
            int measuredWidth;
            int measuredHeight;
            int baseline;
            int i3;
            int measuredWidth2;
            int i4;
            int i5;
            int measuredHeight2;
            int i6;
            int i7;
            int iMakeMeasureSpec3;
            int iMakeMeasureSpec4;
            int i8;
            boolean z7;
            boolean z8;
            int i9;
            int i10;
            boolean z9;
            int i11;
            boolean z10;
            int i12;
            int i13;
            if (c3243oO00oOO0 == null) {
                return;
            }
            if (c3243oO00oOO0.ooOO() == 8 && !c3243oO00oOO0.o000OOo()) {
                oooO00o.OooO0o0 = 0;
                oooO00o.OooO0o = 0;
                oooO00o.OooO0oO = 0;
                return;
            }
            if (c3243oO00oOO0.OoooOO0() == null) {
                return;
            }
            if (ConstraintLayout.this.Oooo0o != null) {
                ConstraintLayout.this.Oooo0o.Oooo0oO++;
                jNanoTime = System.nanoTime();
            } else {
                jNanoTime = 0;
            }
            C3243oO00oOO0.OooO0O0 oooO0O3 = oooO00o.OooO00o;
            C3243oO00oOO0.OooO0O0 oooO0O4 = oooO00o.OooO0O0;
            int i14 = oooO00o.OooO0OO;
            int i15 = oooO00o.OooO0Oo;
            int iO0OoOo0 = this.OooO0O0 + this.OooO0OO;
            int iOooo0 = this.OooO0Oo;
            View view = (View) c3243oO00oOO0.OooOo0o();
            int[] iArr = OooO00o.OooO00o;
            int i16 = iArr[oooO0O3.ordinal()];
            if (i16 != 1) {
                if (i16 != 2) {
                    if (i16 == 3) {
                        i12 = this.OooO0o;
                        iOooo0 += c3243oO00oOO0.Oooo0();
                        i13 = -1;
                    } else if (i16 != 4) {
                        childMeasureSpec = 0;
                    } else {
                        childMeasureSpec = ViewGroup.getChildMeasureSpec(this.OooO0o, iOooo0, -2);
                        boolean z11 = c3243oO00oOO0.OooOo0o == 1;
                        int i17 = oooO00o.OooOO0;
                        if (i17 == C2776o0OOoooO.OooO00o.OooOO0o || i17 == C2776o0OOoooO.OooO00o.OooOOO0) {
                            boolean z12 = view.getMeasuredHeight() == c3243oO00oOO0.OooOooO();
                            if (oooO00o.OooOO0 == C2776o0OOoooO.OooO00o.OooOOO0 || !z11 || ((z11 && z12) || (view instanceof OooOO0) || c3243oO00oOO0.o00000())) {
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(c3243oO00oOO0.o00O0O(), 1073741824);
                            }
                        }
                    }
                    i = iArr[oooO0O4.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            i9 = this.OooO0oO;
                            i10 = -2;
                        } else if (i != 3) {
                            i9 = this.OooO0oO;
                            iO0OoOo0 += c3243oO00oOO0.o0OoOo0();
                            i10 = -1;
                        } else if (i != 4) {
                            iMakeMeasureSpec2 = 0;
                        } else {
                            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.OooO0oO, iO0OoOo0, -2);
                            if (c3243oO00oOO0.OooOo == 1) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            i11 = oooO00o.OooOO0;
                            if (i11 != C2776o0OOoooO.OooO00o.OooOO0o || i11 == C2776o0OOoooO.OooO00o.OooOOO0) {
                                if (view.getMeasuredWidth() == c3243oO00oOO0.o00O0O()) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (oooO00o.OooOO0 != C2776o0OOoooO.OooO00o.OooOOO0 || !z9 || ((z9 && z10) || (view instanceof OooOO0) || c3243oO00oOO0.o00000O0())) {
                                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c3243oO00oOO0.OooOooO(), 1073741824);
                                }
                            }
                        }
                        iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i9, iO0OoOo0, i10);
                    } else {
                        iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
                    }
                    c3242oO00oOO = (C3242oO00oOO) c3243oO00oOO0.OoooOO0();
                    if (c3242oO00oOO == null && C5235tc.OooO0O0(ConstraintLayout.this.OooOoOO, 256) && view.getMeasuredWidth() == c3243oO00oOO0.o00O0O() && view.getMeasuredWidth() < c3242oO00oOO.o00O0O() && view.getMeasuredHeight() == c3243oO00oOO0.OooOooO() && view.getMeasuredHeight() < c3242oO00oOO.OooOooO() && view.getBaseline() == c3243oO00oOO0.OooOo00() && !c3243oO00oOO0.o000000o() && OooO0Oo(c3243oO00oOO0.Oooo0O0(), childMeasureSpec, c3243oO00oOO0.o00O0O()) && OooO0Oo(c3243oO00oOO0.Oooo0OO(), iMakeMeasureSpec2, c3243oO00oOO0.OooOooO())) {
                        oooO00o.OooO0o0 = c3243oO00oOO0.o00O0O();
                        oooO00o.OooO0o = c3243oO00oOO0.OooOooO();
                        oooO00o.OooO0oO = c3243oO00oOO0.OooOo00();
                        return;
                    }
                    oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
                    if (oooO0O3 == oooO0O0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (oooO0O4 == oooO0O0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
                    if (oooO0O4 != oooO0O1 || oooO0O4 == C3243oO00oOO0.OooO0O0.FIXED) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (oooO0O3 != oooO0O1 || oooO0O3 == C3243oO00oOO0.OooO0O0.FIXED) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z || c3243oO00oOO0.OooooOo <= 0.0f) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z2 || c3243oO00oOO0.OooooOo <= 0.0f) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (view == null) {
                        return;
                    }
                    oooO0O2 = (OooO0O0) view.getLayoutParams();
                    i2 = oooO00o.OooOO0;
                    j = jNanoTime;
                    if (i2 == C2776o0OOoooO.OooO00o.OooOO0o && i2 != C2776o0OOoooO.OooO00o.OooOOO0 && z && c3243oO00oOO0.OooOo0o == 0 && z2 && c3243oO00oOO0.OooOo == 0) {
                        i8 = -1;
                        baseline = 0;
                        measuredWidth2 = 0;
                        measuredHeight2 = 0;
                    } else {
                        if ((view instanceof OooOOOO) || !(c3243oO00oOO0 instanceof JH)) {
                            view.measure(childMeasureSpec, iMakeMeasureSpec2);
                        } else {
                            ((OooOOOO) view).Oooo0o0((JH) c3243oO00oOO0, childMeasureSpec, iMakeMeasureSpec2);
                        }
                        c3243oO00oOO0.o000Oo00(childMeasureSpec, iMakeMeasureSpec2);
                        measuredWidth = view.getMeasuredWidth();
                        measuredHeight = view.getMeasuredHeight();
                        baseline = view.getBaseline();
                        i3 = c3243oO00oOO0.OooOoO;
                        if (i3 > 0) {
                            measuredWidth2 = Math.max(i3, measuredWidth);
                        } else {
                            measuredWidth2 = measuredWidth;
                        }
                        i4 = c3243oO00oOO0.OooOoOO;
                        if (i4 > 0) {
                            measuredWidth2 = Math.min(i4, measuredWidth2);
                        }
                        i5 = c3243oO00oOO0.OooOoo;
                        if (i5 > 0) {
                            measuredHeight2 = Math.max(i5, measuredHeight);
                        } else {
                            measuredHeight2 = measuredHeight;
                        }
                        i6 = c3243oO00oOO0.OooOooO;
                        if (i6 > 0) {
                            measuredHeight2 = Math.min(i6, measuredHeight2);
                        }
                        i7 = childMeasureSpec;
                        if (!C5235tc.OooO0O0(ConstraintLayout.this.OooOoOO, 1)) {
                            if (!z5 && z3) {
                                measuredWidth2 = (int) ((measuredHeight2 * c3243oO00oOO0.OooooOo) + 0.5f);
                            } else if (z6 && z4) {
                                measuredHeight2 = (int) ((measuredWidth2 / c3243oO00oOO0.OooooOo) + 0.5f);
                            }
                        }
                        if (measuredWidth == measuredWidth2 || measuredHeight != measuredHeight2) {
                            if (measuredWidth != measuredWidth2) {
                                iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                            } else {
                                iMakeMeasureSpec3 = i7;
                            }
                            if (measuredHeight != measuredHeight2) {
                                iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                            } else {
                                iMakeMeasureSpec4 = iMakeMeasureSpec2;
                            }
                            view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                            c3243oO00oOO0.o000Oo00(iMakeMeasureSpec3, iMakeMeasureSpec4);
                            measuredWidth2 = view.getMeasuredWidth();
                            measuredHeight2 = view.getMeasuredHeight();
                            baseline = view.getBaseline();
                        }
                        i8 = -1;
                    }
                    if (baseline != i8) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (measuredWidth2 == oooO00o.OooO0OO || measuredHeight2 != oooO00o.OooO0Oo) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    oooO00o.OooO = z8;
                    if (oooO0O2.Oooooo0) {
                        z7 = true;
                    }
                    if (z7 && baseline != -1 && c3243oO00oOO0.OooOo00() != baseline) {
                        oooO00o.OooO = true;
                    }
                    oooO00o.OooO0o0 = measuredWidth2;
                    oooO00o.OooO0o = measuredHeight2;
                    oooO00o.OooO0oo = z7;
                    oooO00o.OooO0oO = baseline;
                    if (ConstraintLayout.this.Oooo0o != null) {
                        long jNanoTime2 = System.nanoTime();
                        ConstraintLayout.this.Oooo0o.OooO00o += jNanoTime2 - j;
                    }
                }
                i12 = this.OooO0o;
                i13 = -2;
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i12, iOooo0, i13);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
            }
            childMeasureSpec = iMakeMeasureSpec;
            i = iArr[oooO0O4.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    i9 = this.OooO0oO;
                    i10 = -2;
                } else if (i != 3) {
                    i9 = this.OooO0oO;
                    iO0OoOo0 += c3243oO00oOO0.o0OoOo0();
                    i10 = -1;
                } else if (i != 4) {
                    iMakeMeasureSpec2 = 0;
                } else {
                    iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.OooO0oO, iO0OoOo0, -2);
                    if (c3243oO00oOO0.OooOo == 1) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    i11 = oooO00o.OooOO0;
                    if (i11 != C2776o0OOoooO.OooO00o.OooOO0o) {
                        if (view.getMeasuredWidth() == c3243oO00oOO0.o00O0O()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oooO00o.OooOO0 != C2776o0OOoooO.OooO00o.OooOOO0) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c3243oO00oOO0.OooOooO(), 1073741824);
                        } else {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c3243oO00oOO0.OooOooO(), 1073741824);
                        }
                    } else {
                        if (view.getMeasuredWidth() == c3243oO00oOO0.o00O0O()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (oooO00o.OooOO0 != C2776o0OOoooO.OooO00o.OooOOO0) {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c3243oO00oOO0.OooOooO(), 1073741824);
                        } else {
                            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c3243oO00oOO0.OooOooO(), 1073741824);
                        }
                    }
                }
                iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i9, iO0OoOo0, i10);
            } else {
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            }
            c3242oO00oOO = (C3242oO00oOO) c3243oO00oOO0.OoooOO0();
            if (c3242oO00oOO == null) {
            }
            oooO0O0 = C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT;
            if (oooO0O3 == oooO0O0) {
                z = true;
            } else {
                z = false;
            }
            if (oooO0O4 == oooO0O0) {
                z2 = true;
            } else {
                z2 = false;
            }
            oooO0O1 = C3243oO00oOO0.OooO0O0.MATCH_PARENT;
            if (oooO0O4 != oooO0O1) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (oooO0O3 != oooO0O1) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (z) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (z2) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (view == null) {
                return;
            }
            oooO0O2 = (OooO0O0) view.getLayoutParams();
            i2 = oooO00o.OooOO0;
            j = jNanoTime;
            if (i2 == C2776o0OOoooO.OooO00o.OooOO0o) {
                if (view instanceof OooOOOO) {
                    view.measure(childMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(childMeasureSpec, iMakeMeasureSpec2);
                }
                c3243oO00oOO0.o000Oo00(childMeasureSpec, iMakeMeasureSpec2);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i3 = c3243oO00oOO0.OooOoO;
                if (i3 > 0) {
                    measuredWidth2 = Math.max(i3, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i4 = c3243oO00oOO0.OooOoOO;
                if (i4 > 0) {
                    measuredWidth2 = Math.min(i4, measuredWidth2);
                }
                i5 = c3243oO00oOO0.OooOoo;
                if (i5 > 0) {
                    measuredHeight2 = Math.max(i5, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i6 = c3243oO00oOO0.OooOooO;
                if (i6 > 0) {
                    measuredHeight2 = Math.min(i6, measuredHeight2);
                }
                i7 = childMeasureSpec;
                if (!C5235tc.OooO0O0(ConstraintLayout.this.OooOoOO, 1)) {
                    if (!z5) {
                        if (z6) {
                            measuredHeight2 = (int) ((measuredWidth2 / c3243oO00oOO0.OooooOo) + 0.5f);
                        }
                    } else if (z6) {
                        measuredHeight2 = (int) ((measuredWidth2 / c3243oO00oOO0.OooooOo) + 0.5f);
                    }
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = i7;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = iMakeMeasureSpec2;
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    c3243oO00oOO0.o000Oo00(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = i7;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = iMakeMeasureSpec2;
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    c3243oO00oOO0.o000Oo00(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i8 = -1;
            } else {
                if (view instanceof OooOOOO) {
                    view.measure(childMeasureSpec, iMakeMeasureSpec2);
                } else {
                    view.measure(childMeasureSpec, iMakeMeasureSpec2);
                }
                c3243oO00oOO0.o000Oo00(childMeasureSpec, iMakeMeasureSpec2);
                measuredWidth = view.getMeasuredWidth();
                measuredHeight = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i3 = c3243oO00oOO0.OooOoO;
                if (i3 > 0) {
                    measuredWidth2 = Math.max(i3, measuredWidth);
                } else {
                    measuredWidth2 = measuredWidth;
                }
                i4 = c3243oO00oOO0.OooOoOO;
                if (i4 > 0) {
                    measuredWidth2 = Math.min(i4, measuredWidth2);
                }
                i5 = c3243oO00oOO0.OooOoo;
                if (i5 > 0) {
                    measuredHeight2 = Math.max(i5, measuredHeight);
                } else {
                    measuredHeight2 = measuredHeight;
                }
                i6 = c3243oO00oOO0.OooOooO;
                if (i6 > 0) {
                    measuredHeight2 = Math.min(i6, measuredHeight2);
                }
                i7 = childMeasureSpec;
                if (!C5235tc.OooO0O0(ConstraintLayout.this.OooOoOO, 1)) {
                    if (!z5) {
                        if (z6) {
                            measuredHeight2 = (int) ((measuredWidth2 / c3243oO00oOO0.OooooOo) + 0.5f);
                        }
                    } else if (z6) {
                        measuredHeight2 = (int) ((measuredWidth2 / c3243oO00oOO0.OooooOo) + 0.5f);
                    }
                }
                if (measuredWidth == measuredWidth2) {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = i7;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = iMakeMeasureSpec2;
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    c3243oO00oOO0.o000Oo00(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                } else {
                    if (measuredWidth != measuredWidth2) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(measuredWidth2, 1073741824);
                    } else {
                        iMakeMeasureSpec3 = i7;
                    }
                    if (measuredHeight != measuredHeight2) {
                        iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824);
                    } else {
                        iMakeMeasureSpec4 = iMakeMeasureSpec2;
                    }
                    view.measure(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    c3243oO00oOO0.o000Oo00(iMakeMeasureSpec3, iMakeMeasureSpec4);
                    measuredWidth2 = view.getMeasuredWidth();
                    measuredHeight2 = view.getMeasuredHeight();
                    baseline = view.getBaseline();
                }
                i8 = -1;
            }
            if (baseline != i8) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (measuredWidth2 == oooO00o.OooO0OO) {
                z8 = true;
            } else {
                z8 = true;
            }
            oooO00o.OooO = z8;
            if (oooO0O2.Oooooo0) {
                z7 = true;
            }
            if (z7) {
                oooO00o.OooO = true;
            }
            oooO00o.OooO0o0 = measuredWidth2;
            oooO00o.OooO0o = measuredHeight2;
            oooO00o.OooO0oo = z7;
            oooO00o.OooO0oO = baseline;
            if (ConstraintLayout.this.Oooo0o != null) {
                long jNanoTime3 = System.nanoTime();
                ConstraintLayout.this.Oooo0o.OooO00o += jNanoTime3 - j;
            }
        }

        public void OooO0OO(int i, int i2, int i3, int i4, int i5, int i6) {
            this.OooO0O0 = i3;
            this.OooO0OO = i4;
            this.OooO0Oo = i5;
            this.OooO0o0 = i6;
            this.OooO0o = i;
            this.OooO0oO = i2;
        }

        public final boolean OooO0Oo(int i, int i2, int i3) {
            if (i == i2) {
                return true;
            }
            int mode = View.MeasureSpec.getMode(i);
            return View.MeasureSpec.getMode(i2) == 1073741824 && (mode == Integer.MIN_VALUE || mode == 0) && i3 == View.MeasureSpec.getSize(i2);
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintLayout$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0212OooO0Oo {
        boolean OooO00o(int i, int i2, int i3, View view, OooO0O0 oooO0O0);
    }

    public ConstraintLayout(@InterfaceC1485da Context context) {
        super(context);
        this.OooOOoo = new SparseArray<>();
        this.OooOo00 = new ArrayList<>(4);
        this.OooOo0 = new C3242oO00oOO();
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOo = Integer.MAX_VALUE;
        this.OooOoO0 = Integer.MAX_VALUE;
        this.OooOoO = true;
        this.OooOoOO = 257;
        this.OooOoo0 = null;
        this.OooOoo = null;
        this.OooOooO = -1;
        this.OooOooo = new HashMap<>();
        this.Oooo000 = -1;
        this.Oooo00O = -1;
        this.Oooo00o = -1;
        this.Oooo0 = -1;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = new SparseArray<>();
        this.Oooo0oO = new OooO0OO(this);
        this.Oooo0oo = 0;
        this.Oooo = 0;
        OooOoO0(null, 0, 0);
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingLeft()) + Math.max(0, getPaddingRight());
        int iMax2 = Math.max(0, getPaddingStart()) + Math.max(0, getPaddingEnd());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static OooOOO0 getSharedValues() {
        if (OoooOo0 == null) {
            OoooOo0 = new OooOOO0();
        }
        return OoooOo0;
    }

    public void OooOO0(InterfaceC0212OooO0Oo interfaceC0212OooO0Oo) {
        if (this.OoooO00 == null) {
            this.OoooO00 = new ArrayList<>();
        }
        this.OoooO00.add(interfaceC0212OooO0Oo);
    }

    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0166  */
    public void OooOO0O(boolean z, View view, C3243oO00oOO0 c3243oO00oOO0, OooO0O0 oooO0O0, SparseArray<C3243oO00oOO0> sparseArray) {
        C3243oO00oOO0 c3243oO00oOO1;
        C3801oOo00ooO.OooO00o oooO00o;
        C3801oOo00ooO.OooO00o oooO00o2;
        int i;
        C3243oO00oOO0 c3243oO00oOO2;
        C3801oOo00ooO.OooO00o oooO00o3;
        int i2;
        C3801oOo00ooO.OooO00o oooO00o4;
        C3243oO00oOO0 c3243oO00oOO3;
        C3801oOo00ooO.OooO00o oooO00o5;
        C3801oOo00ooO.OooO00o oooO00o6;
        int i3;
        int i4;
        C3243oO00oOO0 c3243oO00oOO4;
        C3801oOo00ooO.OooO00o oooO00o7;
        int i5;
        int i6;
        C3801oOo00ooO.OooO00o oooO00o8;
        C3801oOo00ooO.OooO00o oooO00o9;
        float f;
        int i7;
        oooO0O0.OooO0o0();
        oooO0O0.o0ooOoO = false;
        c3243oO00oOO0.o000o0o0(view.getVisibility());
        if (oooO0O0.Ooooooo) {
            c3243oO00oOO0.o000OOo0(true);
            c3243oO00oOO0.o000o0o0(8);
        }
        c3243oO00oOO0.o0000oO0(view);
        if (view instanceof androidx.constraintlayout.widget.OooO0OO) {
            ((androidx.constraintlayout.widget.OooO0OO) view).OooOooO(c3243oO00oOO0, this.OooOo0.o00O0OO());
        }
        if (oooO0O0.Oooooo) {
            C4394oo0oooOO c4394oo0oooOO = (C4394oo0oooOO) c3243oO00oOO0;
            int i8 = oooO0O0.o00oO0o;
            int i9 = oooO0O0.o00oO0O;
            float f2 = oooO0O0.o0ooOO0;
            if (f2 != -1.0f) {
                c4394oo0oooOO.o00O00O(f2);
                return;
            } else if (i8 != -1) {
                c4394oo0oooOO.o00O000o(i8);
                return;
            } else {
                if (i9 != -1) {
                    c4394oo0oooOO.o00O00(i9);
                    return;
                }
                return;
            }
        }
        int i10 = oooO0O0.ooOO;
        int i11 = oooO0O0.o00O0O;
        int i12 = oooO0O0.o00Oo0;
        int i13 = oooO0O0.o00Ooo;
        int i14 = oooO0O0.o00o0O;
        int i15 = oooO0O0.o00ooo;
        float f3 = oooO0O0.oo000o;
        int i16 = oooO0O0.OooOOOo;
        if (i16 != -1) {
            C3243oO00oOO0 c3243oO00oOO5 = sparseArray.get(i16);
            if (c3243oO00oOO5 != null) {
                c3243oO00oOO0.OooOOO0(c3243oO00oOO5, oooO0O0.OooOOo, oooO0O0.OooOOo0);
            }
        } else {
            if (i10 != -1) {
                c3243oO00oOO1 = sparseArray.get(i10);
                if (c3243oO00oOO1 != null) {
                    oooO00o2 = C3801oOo00ooO.OooO00o.LEFT;
                    i = ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin;
                    oooO00o = oooO00o2;
                    c3243oO00oOO0.o0ooOOo(oooO00o, c3243oO00oOO1, oooO00o2, i, i14);
                }
            } else if (i11 != -1 && (c3243oO00oOO1 = sparseArray.get(i11)) != null) {
                oooO00o = C3801oOo00ooO.OooO00o.LEFT;
                oooO00o2 = C3801oOo00ooO.OooO00o.RIGHT;
                i = ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin;
                c3243oO00oOO0.o0ooOOo(oooO00o, c3243oO00oOO1, oooO00o2, i, i14);
            }
            if (i12 != -1) {
                c3243oO00oOO2 = sparseArray.get(i12);
                if (c3243oO00oOO2 != null) {
                    oooO00o4 = C3801oOo00ooO.OooO00o.RIGHT;
                    oooO00o3 = C3801oOo00ooO.OooO00o.LEFT;
                    i2 = ((ViewGroup.MarginLayoutParams) oooO0O0).rightMargin;
                    c3243oO00oOO0.o0ooOOo(oooO00o4, c3243oO00oOO2, oooO00o3, i2, i15);
                }
            } else if (i13 != -1 && (c3243oO00oOO2 = sparseArray.get(i13)) != null) {
                oooO00o3 = C3801oOo00ooO.OooO00o.RIGHT;
                i2 = ((ViewGroup.MarginLayoutParams) oooO0O0).rightMargin;
                oooO00o4 = oooO00o3;
                c3243oO00oOO0.o0ooOOo(oooO00o4, c3243oO00oOO2, oooO00o3, i2, i15);
            }
            int i17 = oooO0O0.OooO;
            if (i17 != -1) {
                c3243oO00oOO3 = sparseArray.get(i17);
                if (c3243oO00oOO3 != null) {
                    oooO00o6 = C3801oOo00ooO.OooO00o.TOP;
                    i3 = ((ViewGroup.MarginLayoutParams) oooO0O0).topMargin;
                    i4 = oooO0O0.OooOo;
                    oooO00o5 = oooO00o6;
                    c3243oO00oOO0.o0ooOOo(oooO00o5, c3243oO00oOO3, oooO00o6, i3, i4);
                }
            } else {
                int i18 = oooO0O0.OooOO0;
                if (i18 != -1 && (c3243oO00oOO3 = sparseArray.get(i18)) != null) {
                    oooO00o5 = C3801oOo00ooO.OooO00o.TOP;
                    oooO00o6 = C3801oOo00ooO.OooO00o.BOTTOM;
                    i3 = ((ViewGroup.MarginLayoutParams) oooO0O0).topMargin;
                    i4 = oooO0O0.OooOo;
                    c3243oO00oOO0.o0ooOOo(oooO00o5, c3243oO00oOO3, oooO00o6, i3, i4);
                }
            }
            int i19 = oooO0O0.OooOO0O;
            if (i19 != -1) {
                c3243oO00oOO4 = sparseArray.get(i19);
                if (c3243oO00oOO4 != null) {
                    oooO00o8 = C3801oOo00ooO.OooO00o.BOTTOM;
                    oooO00o7 = C3801oOo00ooO.OooO00o.TOP;
                    i5 = ((ViewGroup.MarginLayoutParams) oooO0O0).bottomMargin;
                    i6 = oooO0O0.OooOoO;
                    c3243oO00oOO0.o0ooOOo(oooO00o8, c3243oO00oOO4, oooO00o7, i5, i6);
                }
            } else {
                int i20 = oooO0O0.OooOO0o;
                if (i20 != -1 && (c3243oO00oOO4 = sparseArray.get(i20)) != null) {
                    oooO00o7 = C3801oOo00ooO.OooO00o.BOTTOM;
                    i5 = ((ViewGroup.MarginLayoutParams) oooO0O0).bottomMargin;
                    i6 = oooO0O0.OooOoO;
                    oooO00o8 = oooO00o7;
                    c3243oO00oOO0.o0ooOOo(oooO00o8, c3243oO00oOO4, oooO00o7, i5, i6);
                }
            }
            int i21 = oooO0O0.OooOOO0;
            if (i21 != -1) {
                oooO00o9 = C3801oOo00ooO.OooO00o.BASELINE;
            } else {
                i21 = oooO0O0.OooOOO;
                if (i21 != -1) {
                    oooO00o9 = C3801oOo00ooO.OooO00o.TOP;
                } else {
                    i21 = oooO0O0.OooOOOO;
                    if (i21 != -1) {
                        oooO00o9 = C3801oOo00ooO.OooO00o.BOTTOM;
                    } else {
                        if (f3 >= 0.0f) {
                            c3243oO00oOO0.o000O0oO(f3);
                        }
                        f = oooO0O0.Oooo00o;
                        if (f >= 0.0f) {
                            c3243oO00oOO0.o000o00o(f);
                        }
                    }
                }
            }
            Oooo0OO(c3243oO00oOO0, oooO0O0, sparseArray, i21, oooO00o9);
            if (f3 >= 0.0f) {
                c3243oO00oOO0.o000O0oO(f3);
            }
            f = oooO0O0.Oooo00o;
            if (f >= 0.0f) {
                c3243oO00oOO0.o000o00o(f);
            }
        }
        if (z && ((i7 = oooO0O0.OoooOOo) != -1 || oooO0O0.OoooOo0 != -1)) {
            c3243oO00oOO0.o000Oooo(i7, oooO0O0.OoooOo0);
        }
        if (oooO0O0.OooooOO) {
            c3243oO00oOO0.o000OO00(C3243oO00oOO0.OooO0O0.FIXED);
            c3243oO00oOO0.o000o0o(((ViewGroup.MarginLayoutParams) oooO0O0).width);
            if (((ViewGroup.MarginLayoutParams) oooO0O0).width == -2) {
                c3243oO00oOO0.o000OO00(C3243oO00oOO0.OooO0O0.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) oooO0O0).width == -1) {
            c3243oO00oOO0.o000OO00(oooO0O0.OoooOoo ? C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT : C3243oO00oOO0.OooO0O0.MATCH_PARENT);
            c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.LEFT).OooO0oO = ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin;
            c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.RIGHT).OooO0oO = ((ViewGroup.MarginLayoutParams) oooO0O0).rightMargin;
        } else {
            c3243oO00oOO0.o000OO00(C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT);
            c3243oO00oOO0.o000o0o(0);
        }
        if (oooO0O0.OooooOo) {
            c3243oO00oOO0.o000o0O(C3243oO00oOO0.OooO0O0.FIXED);
            c3243oO00oOO0.o000O0O0(((ViewGroup.MarginLayoutParams) oooO0O0).height);
            if (((ViewGroup.MarginLayoutParams) oooO0O0).height == -2) {
                c3243oO00oOO0.o000o0O(C3243oO00oOO0.OooO0O0.WRAP_CONTENT);
            }
        } else if (((ViewGroup.MarginLayoutParams) oooO0O0).height == -1) {
            c3243oO00oOO0.o000o0O(oooO0O0.Ooooo00 ? C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT : C3243oO00oOO0.OooO0O0.MATCH_PARENT);
            c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.TOP).OooO0oO = ((ViewGroup.MarginLayoutParams) oooO0O0).topMargin;
            c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM).OooO0oO = ((ViewGroup.MarginLayoutParams) oooO0O0).bottomMargin;
        } else {
            c3243oO00oOO0.o000o0O(C3243oO00oOO0.OooO0O0.MATCH_CONSTRAINT);
            c3243oO00oOO0.o000O0O0(0);
        }
        c3243oO00oOO0.o000O000(oooO0O0.Oooo0);
        c3243oO00oOO0.o000OO0o(oooO0O0.Oooo0o0);
        c3243oO00oOO0.o000o0Oo(oooO0O0.Oooo0o);
        c3243oO00oOO0.o000O0oo(oooO0O0.Oooo0oO);
        c3243oO00oOO0.oooo00o(oooO0O0.Oooo0oo);
        c3243oO00oOO0.o000o0oo(oooO0O0.OooooO0);
        c3243oO00oOO0.o0OoO0o(oooO0O0.Oooo, oooO0O0.OoooO0, oooO0O0.OoooO, oooO0O0.o000oOoO);
        c3243oO00oOO0.o000o0OO(oooO0O0.OoooO00, oooO0O0.OoooO0O, oooO0O0.OoooOO0, oooO0O0.OoooOOO);
    }

    public boolean OooOO0o(int i, int i2) {
        boolean zOooO00o = false;
        if (this.OoooO00 == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (InterfaceC0212OooO0Oo interfaceC0212OooO0Oo : this.OoooO00) {
            Iterator<C3243oO00oOO0> it = this.OooOo0.o000ooO0().iterator();
            while (it.hasNext()) {
                View view = (View) it.next().OooOo0o();
                zOooO00o |= interfaceC0212OooO0Oo.OooO00o(size, size2, view.getId(), view, (OooO0O0) view.getLayoutParams());
            }
        }
        return zOooO00o;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOO, reason: merged with bridge method [inline-methods] */
    public OooO0O0 generateDefaultLayoutParams() {
        return new OooO0O0(-2, -2);
    }

    public void OooOOO0(C5450x6 c5450x6) {
        this.Oooo0o = c5450x6;
        this.OooOo0.o00O00o(c5450x6);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOO, reason: merged with bridge method [inline-methods] */
    public OooO0O0 generateLayoutParams(AttributeSet attributeSet) {
        return new OooO0O0(getContext(), attributeSet);
    }

    public Object OooOOOo(int i, Object obj) {
        if (i != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> map = this.OooOooo;
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return this.OooOooo.get(str);
    }

    public final C3243oO00oOO0 OooOOo0(int i) {
        if (i == 0) {
            return this.OooOo0;
        }
        View viewFindViewById = this.OooOOoo.get(i);
        if (viewFindViewById == null && (viewFindViewById = findViewById(i)) != null && viewFindViewById != this && viewFindViewById.getParent() == this) {
            onViewAdded(viewFindViewById);
        }
        if (viewFindViewById == this) {
            return this.OooOo0;
        }
        if (viewFindViewById == null) {
            return null;
        }
        return ((OooO0O0) viewFindViewById.getLayoutParams()).o0ooOOo;
    }

    public final C3243oO00oOO0 OooOo(View view) {
        if (view == this) {
            return this.OooOo0;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof OooO0O0)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof OooO0O0)) {
                return null;
            }
        }
        return ((OooO0O0) view.getLayoutParams()).o0ooOOo;
    }

    public View OooOo0o(int i) {
        return this.OooOOoo.get(i);
    }

    public boolean OooOoO() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public final void OooOoO0(AttributeSet attributeSet, int i, int i2) {
        this.OooOo0.o0000oO0(this);
        this.OooOo0.o00O0OoO(this.Oooo0oO);
        this.OooOOoo.put(getId(), this);
        this.OooOoo0 = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o000OOO, i, i2);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == OooOO0O.OooO0OO.o000o0O0) {
                    this.OooOo0O = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooOo0O);
                } else if (index == OooOO0O.OooO0OO.o000o0O) {
                    this.OooOo0o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooOo0o);
                } else if (index == OooOO0O.OooO0OO.o000o00o) {
                    this.OooOo = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooOo);
                } else if (index == OooOO0O.OooO0OO.oooo00o) {
                    this.OooOoO0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooOoO0);
                } else if (index == OooOO0O.OooO0OO.o00Oo0O) {
                    this.OooOoOO = typedArrayObtainStyledAttributes.getInt(index, this.OooOoOO);
                } else if (index == OooOO0O.OooO0OO.o00O0O0o) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            OooOoo(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.OooOoo = null;
                        }
                    }
                } else if (index == OooOO0O.OooO0OO.o000ooo) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        OooO0o oooO0o = new OooO0o();
                        this.OooOoo0 = oooO0o;
                        oooO0o.o0Oo0oo(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.OooOoo0 = null;
                    }
                    this.OooOooO = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.OooOo0.o00O0Ooo(this.OooOoOO);
    }

    public void OooOoOO(int i) {
        if (i != 0) {
            try {
                this.OooOoo = new C0213OooO0Oo(getContext(), this, i);
                return;
            } catch (Resources.NotFoundException unused) {
            }
        }
        this.OooOoo = null;
    }

    public void OooOoo(int i) {
        this.OooOoo = new C0213OooO0Oo(getContext(), this, i);
    }

    public final void OooOoo0() {
        this.OooOoO = true;
        this.Oooo000 = -1;
        this.Oooo00O = -1;
        this.Oooo00o = -1;
        this.Oooo0 = -1;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
    }

    public void OooOooO(InterfaceC0212OooO0Oo interfaceC0212OooO0Oo) {
        if (interfaceC0212OooO0Oo == null) {
            return;
        }
        this.OoooO00.remove(interfaceC0212OooO0Oo);
    }

    public void OooOooo(int i, int i2, int i3, int i4, boolean z, boolean z2) {
        OooO0OO oooO0OO = this.Oooo0oO;
        int i5 = oooO0OO.OooO0o0;
        int iResolveSizeAndState = View.resolveSizeAndState(i3 + oooO0OO.OooO0Oo, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(i4 + i5, i2, 0);
        int i6 = iResolveSizeAndState & C1864jG.OooOo;
        int i7 = iResolveSizeAndState2 & C1864jG.OooOo;
        int iMin = Math.min(this.OooOo, i6);
        int iMin2 = Math.min(this.OooOoO0, i7);
        if (z) {
            iMin |= 16777216;
        }
        if (z2) {
            iMin2 |= 16777216;
        }
        setMeasuredDimension(iMin, iMin2);
        this.Oooo000 = iMin;
        this.Oooo00O = iMin2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027 A[PHI: r9
      0x0027: PHI (r9v2 com.ninja.engine.oO00oOO0$OooO0O0) = (r9v1 com.ninja.engine.oO00oOO0$OooO0O0), (r9v8 com.ninja.engine.oO00oOO0$OooO0O0) binds: [B:13:0x0030, B:10:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x0047 A[PHI: r2
      0x0047: PHI (r2v2 com.ninja.engine.oO00oOO0$OooO0O0) = (r2v1 com.ninja.engine.oO00oOO0$OooO0O0), (r2v4 com.ninja.engine.oO00oOO0$OooO0O0) binds: [B:24:0x0050, B:21:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    public void Oooo0(C3242oO00oOO c3242oO00oOO, int i, int i2, int i3, int i4) {
        C3243oO00oOO0.OooO0O0 oooO0O0;
        OooO0OO oooO0OO = this.Oooo0oO;
        int i5 = oooO0OO.OooO0o0;
        int i6 = oooO0OO.OooO0Oo;
        C3243oO00oOO0.OooO0O0 oooO0O1 = C3243oO00oOO0.OooO0O0.FIXED;
        int childCount = getChildCount();
        if (i != Integer.MIN_VALUE) {
            if (i == 0) {
                oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                if (childCount == 0) {
                    i2 = Math.max(0, this.OooOo0O);
                }
            } else if (i != 1073741824) {
                oooO0O0 = oooO0O1;
            } else {
                i2 = Math.min(this.OooOo - i6, i2);
                oooO0O0 = oooO0O1;
            }
            i2 = 0;
        } else {
            oooO0O0 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
            if (childCount == 0) {
                i2 = Math.max(0, this.OooOo0O);
            }
        }
        if (i3 != Integer.MIN_VALUE) {
            if (i3 == 0) {
                oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
                if (childCount == 0) {
                    i4 = Math.max(0, this.OooOo0o);
                }
            } else if (i3 == 1073741824) {
                i4 = Math.min(this.OooOoO0 - i5, i4);
            }
            i4 = 0;
        } else {
            oooO0O1 = C3243oO00oOO0.OooO0O0.WRAP_CONTENT;
            if (childCount == 0) {
                i4 = Math.max(0, this.OooOo0o);
            }
        }
        if (i2 != c3242oO00oOO.o00O0O() || i4 != c3242oO00oOO.OooOooO()) {
            c3242oO00oOO.o00O0OO0();
        }
        c3242oO00oOO.o000oOoo(0);
        c3242oO00oOO.o000oo00(0);
        c3242oO00oOO.o000Oo(this.OooOo - i6);
        c3242oO00oOO.o000Oo0o(this.OooOoO0 - i5);
        c3242oO00oOO.o000Ooo0(0);
        c3242oO00oOO.o000OoOo(0);
        c3242oO00oOO.o000OO00(oooO0O0);
        c3242oO00oOO.o000o0o(i2);
        c3242oO00oOO.o000o0O(oooO0O1);
        c3242oO00oOO.o000O0O0(i4);
        c3242oO00oOO.o000Ooo0(this.OooOo0O - i6);
        c3242oO00oOO.o000OoOo(this.OooOo0o - i5);
    }

    public void Oooo000(C3242oO00oOO c3242oO00oOO, int i, int i2, int i3) {
        int iMax;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int iMax2 = Math.max(0, getPaddingTop());
        int iMax3 = Math.max(0, getPaddingBottom());
        int i4 = iMax2 + iMax3;
        int paddingWidth = getPaddingWidth();
        this.Oooo0oO.OooO0OO(i2, i3, iMax2, iMax3, paddingWidth, i4);
        int iMax4 = Math.max(0, getPaddingStart());
        int iMax5 = Math.max(0, getPaddingEnd());
        if (iMax4 > 0 || iMax5 > 0) {
            iMax = OooOoO() ? iMax5 : iMax4;
        } else {
            iMax = Math.max(0, getPaddingLeft());
        }
        int i5 = size - paddingWidth;
        int i6 = size2 - i4;
        Oooo0(c3242oO00oOO, mode, i5, mode2, i6);
        c3242oO00oOO.o00O0OOo(i, mode, i5, mode2, i6, this.Oooo000, this.Oooo00O, iMax, iMax2);
    }

    public final void Oooo00O() {
        boolean zIsInEditMode = isInEditMode();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            C3243oO00oOO0 c3243oO00oOO0OooOo = OooOo(getChildAt(i));
            if (c3243oO00oOO0OooOo != null) {
                c3243oO00oOO0OooOo.o0000oo();
            }
        }
        if (zIsInEditMode) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                try {
                    String resourceName = getResources().getResourceName(childAt.getId());
                    Oooo00o(0, resourceName, Integer.valueOf(childAt.getId()));
                    int iIndexOf = resourceName.indexOf(47);
                    if (iIndexOf != -1) {
                        resourceName = resourceName.substring(iIndexOf + 1);
                    }
                    OooOOo0(childAt.getId()).o0000oOo(resourceName);
                } catch (Resources.NotFoundException unused) {
                }
            }
        }
        if (this.OooOooO != -1) {
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2.getId() == this.OooOooO && (childAt2 instanceof C0218OooO0oO)) {
                    this.OooOoo0 = ((C0218OooO0oO) childAt2).getConstraintSet();
                }
            }
        }
        OooO0o oooO0o = this.OooOoo0;
        if (oooO0o != null) {
            oooO0o.OooOo00(this, true);
        }
        this.OooOo0.o000ooo();
        int size = this.OooOo00.size();
        if (size > 0) {
            for (int i4 = 0; i4 < size; i4++) {
                this.OooOo00.get(i4).Oooo0(this);
            }
        }
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt3 = getChildAt(i5);
            if (childAt3 instanceof OooOO0) {
                ((OooOO0) childAt3).OooO0OO(this);
            }
        }
        this.Oooo0o0.clear();
        this.Oooo0o0.put(0, this.OooOo0);
        this.Oooo0o0.put(getId(), this.OooOo0);
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt4 = getChildAt(i6);
            this.Oooo0o0.put(childAt4.getId(), OooOo(childAt4));
        }
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt5 = getChildAt(i7);
            C3243oO00oOO0 c3243oO00oOO0OooOo2 = OooOo(childAt5);
            if (c3243oO00oOO0OooOo2 != null) {
                OooO0O0 oooO0O0 = (OooO0O0) childAt5.getLayoutParams();
                this.OooOo0.OooO0OO(c3243oO00oOO0OooOo2);
                OooOO0O(zIsInEditMode, childAt5, c3243oO00oOO0OooOo2, oooO0O0, this.Oooo0o0);
            }
        }
    }

    public void Oooo00o(int i, Object obj, Object obj2) {
        if (i == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.OooOooo == null) {
                this.OooOooo = new HashMap<>();
            }
            String strSubstring = (String) obj;
            int iIndexOf = strSubstring.indexOf("/");
            if (iIndexOf != -1) {
                strSubstring = strSubstring.substring(iIndexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.OooOooo.put(strSubstring, num);
        }
    }

    public void Oooo0O0(int i, int i2, int i3) {
        C0213OooO0Oo c0213OooO0Oo = this.OooOoo;
        if (c0213OooO0Oo != null) {
            c0213OooO0Oo.OooO0o0(i, i2, i3);
        }
    }

    public final void Oooo0OO(C3243oO00oOO0 c3243oO00oOO0, OooO0O0 oooO0O0, SparseArray<C3243oO00oOO0> sparseArray, int i, C3801oOo00ooO.OooO00o oooO00o) {
        View view = this.OooOOoo.get(i);
        C3243oO00oOO0 c3243oO00oOO1 = sparseArray.get(i);
        if (c3243oO00oOO1 == null || view == null || !(view.getLayoutParams() instanceof OooO0O0)) {
            return;
        }
        oooO0O0.Oooooo0 = true;
        C3801oOo00ooO.OooO00o oooO00o2 = C3801oOo00ooO.OooO00o.BASELINE;
        if (oooO00o == oooO00o2) {
            OooO0O0 oooO0O1 = (OooO0O0) view.getLayoutParams();
            oooO0O1.Oooooo0 = true;
            oooO0O1.o0ooOOo.o000OO0O(true);
        }
        c3243oO00oOO0.OooOOo(oooO00o2).OooO0O0(c3243oO00oOO1.OooOOo(oooO00o), oooO0O0.OooOooO, oooO0O0.OooOoo, true);
        c3243oO00oOO0.o000OO0O(true);
        c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.TOP).OooOo();
        c3243oO00oOO0.OooOOo(C3801oOo00ooO.OooO00o.BOTTOM).OooOo();
    }

    public final boolean Oooo0o0() {
        int childCount = getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            if (getChildAt(i).isLayoutRequested()) {
                z = true;
                break;
            }
        }
        if (z) {
            Oooo00O();
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof OooO0O0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<androidx.constraintlayout.widget.OooO0OO> arrayList = this.OooOo00;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                this.OooOo00.get(i).Oooo00o(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public void forceLayout() {
        OooOoo0();
        super.forceLayout();
    }

    public int getMaxHeight() {
        return this.OooOoO0;
    }

    public int getMaxWidth() {
        return this.OooOo;
    }

    public int getMinHeight() {
        return this.OooOo0o;
    }

    public int getMinWidth() {
        return this.OooOo0O;
    }

    public int getOptimizationLevel() {
        return this.OooOo0.o00O0();
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.OooOo0.OooOOOO == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.OooOo0.OooOOOO = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.OooOo0.OooOOOO = OooO0o.o000o00o;
            }
        }
        if (this.OooOo0.OooOoO0() == null) {
            C3242oO00oOO c3242oO00oOO = this.OooOo0;
            c3242oO00oOO.o0000oOo(c3242oO00oOO.OooOOOO);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" setDebugName ");
            sb2.append(this.OooOo0.OooOoO0());
        }
        for (C3243oO00oOO0 c3243oO00oOO0 : this.OooOo0.o000ooO0()) {
            View view = (View) c3243oO00oOO0.OooOo0o();
            if (view != null) {
                if (c3243oO00oOO0.OooOOOO == null && (id = view.getId()) != -1) {
                    c3243oO00oOO0.OooOOOO = getContext().getResources().getResourceEntryName(id);
                }
                if (c3243oO00oOO0.OooOoO0() == null) {
                    c3243oO00oOO0.o0000oOo(c3243oO00oOO0.OooOOOO);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(" setDebugName ");
                    sb3.append(c3243oO00oOO0.OooOoO0());
                }
            }
        }
        this.OooOo0.Ooooo00(sb);
        return sb.toString();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View content;
        C5450x6 c5450x6 = this.Oooo0o;
        if (c5450x6 != null) {
            c5450x6.Oooo0o++;
        }
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            OooO0O0 oooO0O0 = (OooO0O0) childAt.getLayoutParams();
            C3243oO00oOO0 c3243oO00oOO0 = oooO0O0.o0ooOOo;
            if ((childAt.getVisibility() != 8 || oooO0O0.Oooooo || oooO0O0.OoooooO || oooO0O0.o0OoOo0 || zIsInEditMode) && !oooO0O0.Ooooooo) {
                int iO00Ooo = c3243oO00oOO0.o00Ooo();
                int iO00o0O = c3243oO00oOO0.o00o0O();
                int iO00O0O = c3243oO00oOO0.o00O0O() + iO00Ooo;
                int iOooOooO = c3243oO00oOO0.OooOooO() + iO00o0O;
                childAt.layout(iO00Ooo, iO00o0O, iO00O0O, iOooOooO);
                if ((childAt instanceof OooOO0) && (content = ((OooOO0) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(iO00Ooo, iO00o0O, iO00O0O, iOooOooO);
                }
            }
        }
        int size = this.OooOo00.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                this.OooOo00.get(i6).Oooo000(this);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        long jNanoTime;
        if (this.Oooo0o != null) {
            jNanoTime = System.nanoTime();
            this.Oooo0o.Oooo = getChildCount();
            this.Oooo0o.OoooO00++;
        } else {
            jNanoTime = 0;
        }
        boolean zOooOO0o = this.OooOoO | OooOO0o(i, i2);
        this.OooOoO = zOooOO0o;
        if (!zOooOO0o) {
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (getChildAt(i3).isLayoutRequested()) {
                    this.OooOoO = true;
                    break;
                }
            }
        }
        this.Oooo0oo = i;
        this.Oooo = i2;
        this.OooOo0.o00O0o0(OooOoO());
        if (this.OooOoO) {
            this.OooOoO = false;
            if (Oooo0o0()) {
                this.OooOo0.o00O0o0o();
            }
        }
        this.OooOo0.o00O00o(this.Oooo0o);
        Oooo000(this.OooOo0, this.OooOoOO, i, i2);
        OooOooo(i, i2, this.OooOo0.o00O0O(), this.OooOo0.OooOooO(), this.OooOo0.o00O0OOO(), this.OooOo0.oo0o0O0());
        C5450x6 c5450x6 = this.Oooo0o;
        if (c5450x6 != null) {
            c5450x6.Oooo0oo += System.nanoTime() - jNanoTime;
        }
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        C3243oO00oOO0 c3243oO00oOO0OooOo = OooOo(view);
        if ((view instanceof OooO) && !(c3243oO00oOO0OooOo instanceof C4394oo0oooOO)) {
            OooO0O0 oooO0O0 = (OooO0O0) view.getLayoutParams();
            C4394oo0oooOO c4394oo0oooOO = new C4394oo0oooOO();
            oooO0O0.o0ooOOo = c4394oo0oooOO;
            oooO0O0.Oooooo = true;
            c4394oo0oooOO.o00O00Oo(oooO0O0.OoooOoO);
        }
        if (view instanceof androidx.constraintlayout.widget.OooO0OO) {
            androidx.constraintlayout.widget.OooO0OO oooO0OO = (androidx.constraintlayout.widget.OooO0OO) view;
            oooO0OO.Oooo0OO();
            ((OooO0O0) view.getLayoutParams()).OoooooO = true;
            if (!this.OooOo00.contains(oooO0OO)) {
                this.OooOo00.add(oooO0OO);
            }
        }
        this.OooOOoo.put(view.getId(), view);
        this.OooOoO = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.OooOOoo.remove(view.getId());
        this.OooOo0.o000ooo0(OooOo(view));
        this.OooOo00.remove(view);
        this.OooOoO = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        OooOoo0();
        super.requestLayout();
    }

    public void setConstraintSet(OooO0o oooO0o) {
        this.OooOoo0 = oooO0o;
    }

    @Override // android.view.View
    public void setId(int i) {
        this.OooOOoo.remove(getId());
        super.setId(i);
        this.OooOOoo.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.OooOoO0) {
            return;
        }
        this.OooOoO0 = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.OooOo) {
            return;
        }
        this.OooOo = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.OooOo0o) {
            return;
        }
        this.OooOo0o = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.OooOo0O) {
            return;
        }
        this.OooOo0O = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(AbstractC3297oO0OO00o abstractC3297oO0OO00o) {
        C0213OooO0Oo c0213OooO0Oo = this.OooOoo;
        if (c0213OooO0Oo != null) {
            c0213OooO0Oo.OooO0Oo(abstractC3297oO0OO00o);
        }
    }

    public void setOptimizationLevel(int i) {
        this.OooOoOO = i;
        this.OooOo0.o00O0Ooo(i);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new SparseArray<>();
        this.OooOo00 = new ArrayList<>(4);
        this.OooOo0 = new C3242oO00oOO();
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOo = Integer.MAX_VALUE;
        this.OooOoO0 = Integer.MAX_VALUE;
        this.OooOoO = true;
        this.OooOoOO = 257;
        this.OooOoo0 = null;
        this.OooOoo = null;
        this.OooOooO = -1;
        this.OooOooo = new HashMap<>();
        this.Oooo000 = -1;
        this.Oooo00O = -1;
        this.Oooo00o = -1;
        this.Oooo0 = -1;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = new SparseArray<>();
        this.Oooo0oO = new OooO0OO(this);
        this.Oooo0oo = 0;
        this.Oooo = 0;
        OooOoO0(attributeSet, 0, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new OooO0O0(layoutParams);
    }

    public ConstraintLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = new SparseArray<>();
        this.OooOo00 = new ArrayList<>(4);
        this.OooOo0 = new C3242oO00oOO();
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOo = Integer.MAX_VALUE;
        this.OooOoO0 = Integer.MAX_VALUE;
        this.OooOoO = true;
        this.OooOoOO = 257;
        this.OooOoo0 = null;
        this.OooOoo = null;
        this.OooOooO = -1;
        this.OooOooo = new HashMap<>();
        this.Oooo000 = -1;
        this.Oooo00O = -1;
        this.Oooo00o = -1;
        this.Oooo0 = -1;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = new SparseArray<>();
        this.Oooo0oO = new OooO0OO(this);
        this.Oooo0oo = 0;
        this.Oooo = 0;
        OooOoO0(attributeSet, i, 0);
    }

    @TargetApi(21)
    public ConstraintLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.OooOOoo = new SparseArray<>();
        this.OooOo00 = new ArrayList<>(4);
        this.OooOo0 = new C3242oO00oOO();
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOo = Integer.MAX_VALUE;
        this.OooOoO0 = Integer.MAX_VALUE;
        this.OooOoO = true;
        this.OooOoOO = 257;
        this.OooOoo0 = null;
        this.OooOoo = null;
        this.OooOooO = -1;
        this.OooOooo = new HashMap<>();
        this.Oooo000 = -1;
        this.Oooo00O = -1;
        this.Oooo00o = -1;
        this.Oooo0 = -1;
        this.Oooo0O0 = 0;
        this.Oooo0OO = 0;
        this.Oooo0o0 = new SparseArray<>();
        this.Oooo0oO = new OooO0OO(this);
        this.Oooo0oo = 0;
        this.Oooo = 0;
        OooOoO0(attributeSet, i, i2);
    }
}
