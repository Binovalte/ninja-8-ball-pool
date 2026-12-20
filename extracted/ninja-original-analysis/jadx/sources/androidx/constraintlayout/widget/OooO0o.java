package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.app.framework.utils.ShellUtils;
import com.ninja.engine.C2092m7;
import com.ninja.engine.C3243oO00oOO0;
import com.ninja.engine.C3441oO0ooO0o;
import com.ninja.engine.C3699oOOoO;
import com.ninja.engine.C3819oOoO0oo;
import com.ninja.engine.C3854oOoOOo0o;
import com.ninja.engine.C4447ooO0OOO0;
import com.ninja.engine.C5002q7;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class OooO0o {
    public static final String OooO = "ConstraintSet";
    public static final String OooOO0 = "XML parser error must be within a Constraint ";
    public static final int OooOO0O = -1;
    public static final int OooOO0o = -2;
    public static final int OooOOO = -4;
    public static final int OooOOO0 = -3;
    public static final int OooOOOO = 0;
    public static final int OooOOOo = 1;
    public static final int OooOOo = 3;
    public static final int OooOOo0 = 2;
    public static final int OooOOoo = 4;
    public static final int OooOo = 0;
    public static final int OooOo0 = 0;
    public static final int OooOo00 = -1;
    public static final int OooOo0O = -2;
    public static final int OooOo0o = 1;
    public static final int OooOoO = 0;
    public static final int OooOoO0 = 2;
    public static final int OooOoOO = 0;
    public static final int OooOoo = 0;
    public static final int OooOoo0 = 1;
    public static final int OooOooO = 1;
    public static final int OooOooo = 0;
    public static final int Oooo = 0;
    public static final int Oooo0 = 2;
    public static final int Oooo000 = 4;
    public static final int Oooo00O = 8;
    public static final int Oooo00o = 1;
    public static final int Oooo0O0 = 3;
    public static final int Oooo0OO = 4;
    public static final int Oooo0o = 6;
    public static final int Oooo0o0 = 5;
    public static final int Oooo0oO = 7;
    public static final int Oooo0oo = 8;
    public static final int OoooO = 2;
    public static final int OoooO0 = 0;
    public static final int OoooO00 = 1;
    public static final int OoooO0O = 1;
    public static final boolean OoooOO0 = false;
    public static final int OoooOOO = 1;
    public static final int OoooOoO = 1;
    public static final int OoooOoo = 2;
    public static final int Ooooo00 = 3;
    public static final int Ooooo0o = 4;
    public static final int OooooO0 = 5;
    public static final int OooooOO = 6;
    public static final int OooooOo = 7;
    public static final int Oooooo = 9;
    public static final int Oooooo0 = 8;
    public static final int OoooooO = 10;
    public static final int Ooooooo = 11;
    public static final int o000 = 67;
    public static final int o0000 = 43;
    public static final int o00000 = 34;
    public static final int o000000 = 31;
    public static final int o000000O = 32;
    public static final int o000000o = 33;
    public static final int o00000O = 36;
    public static final int o00000O0 = 35;
    public static final int o00000OO = 37;
    public static final int o00000Oo = 38;
    public static final int o00000o0 = 39;
    public static final int o00000oO = 41;
    public static final int o00000oo = 42;
    public static final int o0000O = 50;
    public static final int o0000O0 = 47;
    public static final int o0000O00 = 44;
    public static final int o0000O0O = 48;
    public static final int o0000OO = 52;
    public static final int o0000OO0 = 51;
    public static final int o0000OOO = 53;
    public static final int o0000OOo = 54;
    public static final int o0000Oo = 56;
    public static final int o0000Oo0 = 55;
    public static final int o0000OoO = 57;
    public static final int o0000Ooo = 40;
    public static final int o0000o = 61;
    public static final int o0000o0 = 58;
    public static final int o0000o0O = 59;
    public static final int o0000o0o = 60;
    public static final int o0000oO = 46;
    public static final int o0000oO0 = 62;
    public static final int o0000oOO = 63;
    public static final int o0000oOo = 64;
    public static final int o0000oo = 45;
    public static final int o0000oo0 = 65;
    public static final int o0000ooO = 66;
    public static final int o000O = 83;
    public static final int o000O0 = 76;
    public static final int o000O00 = 74;
    public static final int o000O000 = 68;
    public static final int o000O00O = 75;
    public static final int o000O0O = 72;
    public static final int o000O0O0 = 79;
    public static final int o000O0Oo = 77;
    public static final int o000O0o = 70;
    public static final int o000O0o0 = 80;
    public static final int o000O0oO = 81;
    public static final int o000O0oo = 82;
    public static final int o000OO = 49;
    public static final int o000OO00 = 84;
    public static final int o000OO0O = 78;
    public static final int o000OO0o = 86;
    public static final int o000OOO = 87;
    public static final int o000OOo = 30;
    public static final int o000OOo0 = 88;
    public static final int o000OOoO = 89;
    public static final int o000Oo = 93;
    public static final int o000Oo0 = 73;
    public static final int o000Oo00 = 90;
    public static final int o000Oo0O = 91;
    public static final int o000Oo0o = 92;
    public static final int o000OoO = 69;
    public static final int o000OoOO = 94;
    public static final int o000OoOo = 95;
    public static final int o000Ooo = 71;
    public static final int o000Ooo0 = 96;
    public static final int o000OooO = 97;
    public static final int o000Oooo = 98;
    public static final String o000o00 = "weight";
    public static final int o000o000 = 99;
    public static final String o000o00O = "ratio";
    public static final String o000o00o = "parent";
    public static final int o00O0O = 14;
    public static final int o00Oo0 = 15;
    public static final int o00Ooo = 16;
    public static final int o00o0O = 17;
    public static final int o00oO0O = 21;
    public static final int o00oO0o = 20;
    public static final int o00ooo = 18;
    public static final int o0O0O00 = 29;
    public static final int o0OO00O = 27;
    public static final int o0OOO0o = 25;
    public static final int o0Oo0oo = 26;
    public static final int o0OoO0o = 85;
    public static final int o0OoOo0 = 12;
    public static final int o0ooOO0 = 22;
    public static final int o0ooOOo = 23;
    public static final int o0ooOoO = 24;
    public static final int oo000o = 19;
    public static final int oo0o0Oo = 28;
    public static final int ooOO = 13;
    public boolean OooO00o;
    public String OooO0O0;
    public static final int[] o000oOoO = {0, 4, 8};
    public static SparseIntArray OoooOOo = new SparseIntArray();
    public static SparseIntArray OoooOo0 = new SparseIntArray();
    public String OooO0OO = "";
    public String[] OooO0Oo = new String[0];
    public int OooO0o0 = 0;
    public HashMap<String, androidx.constraintlayout.widget.OooO0O0> OooO0o = new HashMap<>();
    public boolean OooO0oO = true;
    public HashMap<Integer, OooO00o> OooO0oo = new HashMap<>();

    public static class OooO00o {
        public int OooO00o;
        public String OooO0O0;
        public C0008OooO00o OooO0oo;
        public final C0214OooO0Oo OooO0OO = new C0214OooO0Oo();
        public final OooO0OO OooO0Oo = new OooO0OO();
        public final OooO0O0 OooO0o0 = new OooO0O0();
        public final C0215OooO0o0 OooO0o = new C0215OooO0o0();
        public HashMap<String, androidx.constraintlayout.widget.OooO0O0> OooO0oO = new HashMap<>();

        /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0o$OooO00o$OooO00o, reason: collision with other inner class name */
        public static class C0008OooO00o {
            public static final int OooOOO = 10;
            public static final int OooOOO0 = 4;
            public static final int OooOOOO = 10;
            public static final int OooOOOo = 5;
            public int[] OooO00o = new int[10];
            public int[] OooO0O0 = new int[10];
            public int OooO0OO = 0;
            public int[] OooO0Oo = new int[10];
            public float[] OooO0o0 = new float[10];
            public int OooO0o = 0;
            public int[] OooO0oO = new int[5];
            public String[] OooO0oo = new String[5];
            public int OooO = 0;
            public int[] OooOO0 = new int[4];
            public boolean[] OooOO0O = new boolean[4];
            public int OooOO0o = 0;

            public void OooO00o(int i, float f) {
                int i2 = this.OooO0o;
                int[] iArr = this.OooO0Oo;
                if (i2 >= iArr.length) {
                    this.OooO0Oo = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.OooO0o0;
                    this.OooO0o0 = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.OooO0Oo;
                int i3 = this.OooO0o;
                iArr2[i3] = i;
                float[] fArr2 = this.OooO0o0;
                this.OooO0o = i3 + 1;
                fArr2[i3] = f;
            }

            public void OooO0O0(int i, int i2) {
                int i3 = this.OooO0OO;
                int[] iArr = this.OooO00o;
                if (i3 >= iArr.length) {
                    this.OooO00o = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.OooO0O0;
                    this.OooO0O0 = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.OooO00o;
                int i4 = this.OooO0OO;
                iArr3[i4] = i;
                int[] iArr4 = this.OooO0O0;
                this.OooO0OO = i4 + 1;
                iArr4[i4] = i2;
            }

            public void OooO0OO(int i, String str) {
                int i2 = this.OooO;
                int[] iArr = this.OooO0oO;
                if (i2 >= iArr.length) {
                    this.OooO0oO = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.OooO0oo;
                    this.OooO0oo = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.OooO0oO;
                int i3 = this.OooO;
                iArr2[i3] = i;
                String[] strArr2 = this.OooO0oo;
                this.OooO = i3 + 1;
                strArr2[i3] = str;
            }

            public void OooO0Oo(int i, boolean z) {
                int i2 = this.OooOO0o;
                int[] iArr = this.OooOO0;
                if (i2 >= iArr.length) {
                    this.OooOO0 = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.OooOO0O;
                    this.OooOO0O = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.OooOO0;
                int i3 = this.OooOO0o;
                iArr2[i3] = i;
                boolean[] zArr2 = this.OooOO0O;
                this.OooOO0o = i3 + 1;
                zArr2[i3] = z;
            }

            @SuppressLint({"LogConditional"})
            public void OooO0o(String str) {
                for (int i = 0; i < this.OooO0OO; i++) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.OooO00o[i]);
                    sb.append(" = ");
                    sb.append(this.OooO0O0[i]);
                }
                for (int i2 = 0; i2 < this.OooO0o; i2++) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(this.OooO0Oo[i2]);
                    sb2.append(" = ");
                    sb2.append(this.OooO0o0[i2]);
                }
                for (int i3 = 0; i3 < this.OooO; i3++) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(this.OooO0oO[i3]);
                    sb3.append(" = ");
                    sb3.append(this.OooO0oo[i3]);
                }
                for (int i4 = 0; i4 < this.OooOO0o; i4++) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(this.OooOO0[i4]);
                    sb4.append(" = ");
                    sb4.append(this.OooOO0O[i4]);
                }
            }

            public void OooO0o0(OooO00o oooO00o) {
                for (int i = 0; i < this.OooO0OO; i++) {
                    OooO0o.o000OO(oooO00o, this.OooO00o[i], this.OooO0O0[i]);
                }
                for (int i2 = 0; i2 < this.OooO0o; i2++) {
                    OooO0o.o0000O0O(oooO00o, this.OooO0Oo[i2], this.OooO0o0[i2]);
                }
                for (int i3 = 0; i3 < this.OooO; i3++) {
                    OooO0o.o0000O(oooO00o, this.OooO0oO[i3], this.OooO0oo[i3]);
                }
                for (int i4 = 0; i4 < this.OooOO0o; i4++) {
                    OooO0o.o0000OO0(oooO00o, this.OooOO0[i4], this.OooOO0O[i4]);
                }
            }
        }

        public void OooO(ConstraintLayout.OooO0O0 oooO0O0) {
            OooO0O0 oooO0O1 = this.OooO0o0;
            oooO0O0.OooO0o0 = oooO0O1.OooOO0;
            oooO0O0.OooO0o = oooO0O1.OooOO0O;
            oooO0O0.OooO0oO = oooO0O1.OooOO0o;
            oooO0O0.OooO0oo = oooO0O1.OooOOO0;
            oooO0O0.OooO = oooO0O1.OooOOO;
            oooO0O0.OooOO0 = oooO0O1.OooOOOO;
            oooO0O0.OooOO0O = oooO0O1.OooOOOo;
            oooO0O0.OooOO0o = oooO0O1.OooOOo0;
            oooO0O0.OooOOO0 = oooO0O1.OooOOo;
            oooO0O0.OooOOO = oooO0O1.OooOOoo;
            oooO0O0.OooOOOO = oooO0O1.OooOo00;
            oooO0O0.OooOOoo = oooO0O1.OooOo0;
            oooO0O0.OooOo00 = oooO0O1.OooOo0O;
            oooO0O0.OooOo0 = oooO0O1.OooOo0o;
            oooO0O0.OooOo0O = oooO0O1.OooOo;
            ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin = oooO0O1.Oooo00o;
            ((ViewGroup.MarginLayoutParams) oooO0O0).rightMargin = oooO0O1.Oooo0;
            ((ViewGroup.MarginLayoutParams) oooO0O0).topMargin = oooO0O1.Oooo0O0;
            ((ViewGroup.MarginLayoutParams) oooO0O0).bottomMargin = oooO0O1.Oooo0OO;
            oooO0O0.OooOoOO = oooO0O1.OoooO;
            oooO0O0.OooOoo0 = oooO0O1.OoooO0O;
            oooO0O0.OooOo = oooO0O1.Oooo;
            oooO0O0.OooOoO = oooO0O1.OoooO0;
            oooO0O0.Oooo00O = oooO0O1.OooOoO0;
            oooO0O0.Oooo00o = oooO0O1.OooOoO;
            oooO0O0.OooOOOo = oooO0O1.OooOoo0;
            oooO0O0.OooOOo0 = oooO0O1.OooOoo;
            oooO0O0.OooOOo = oooO0O1.OooOooO;
            oooO0O0.Oooo0 = oooO0O1.OooOoOO;
            oooO0O0.OoooOOo = oooO0O1.OooOooo;
            oooO0O0.OoooOo0 = oooO0O1.Oooo000;
            oooO0O0.Oooo0o = oooO0O1.o000oOoO;
            oooO0O0.Oooo0o0 = oooO0O1.OoooOOO;
            oooO0O0.Oooo0oo = oooO0O1.OoooOo0;
            oooO0O0.Oooo0oO = oooO0O1.OoooOOo;
            oooO0O0.OoooOoo = oooO0O1.o00Oo0;
            oooO0O0.Ooooo00 = oooO0O1.o00Ooo;
            oooO0O0.Oooo = oooO0O1.OoooOoO;
            oooO0O0.OoooO00 = oooO0O1.OoooOoo;
            oooO0O0.OoooO = oooO0O1.Ooooo00;
            oooO0O0.OoooOO0 = oooO0O1.Ooooo0o;
            oooO0O0.OoooO0 = oooO0O1.OooooO0;
            oooO0O0.OoooO0O = oooO0O1.OooooOO;
            oooO0O0.o000oOoO = oooO0O1.OooooOo;
            oooO0O0.OoooOOO = oooO0O1.Oooooo0;
            oooO0O0.OoooOoO = oooO0O1.Oooo00O;
            oooO0O0.OooO0OO = oooO0O1.OooO0oo;
            oooO0O0.OooO00o = oooO0O1.OooO0o;
            oooO0O0.OooO0O0 = oooO0O1.OooO0oO;
            ((ViewGroup.MarginLayoutParams) oooO0O0).width = oooO0O1.OooO0Oo;
            ((ViewGroup.MarginLayoutParams) oooO0O0).height = oooO0O1.OooO0o0;
            String str = oooO0O1.o00O0O;
            if (str != null) {
                oooO0O0.Ooooo0o = str;
            }
            oooO0O0.OooooO0 = oooO0O1.o00ooo;
            oooO0O0.setMarginStart(oooO0O1.Oooo0o);
            oooO0O0.setMarginEnd(this.OooO0o0.Oooo0o0);
            oooO0O0.OooO0o0();
        }

        public void OooO0oo(OooO00o oooO00o) {
            C0008OooO00o c0008OooO00o = this.OooO0oo;
            if (c0008OooO00o != null) {
                c0008OooO00o.OooO0o0(oooO00o);
            }
        }

        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public OooO00o clone() {
            OooO00o oooO00o = new OooO00o();
            oooO00o.OooO0o0.OooO00o(this.OooO0o0);
            oooO00o.OooO0Oo.OooO00o(this.OooO0Oo);
            oooO00o.OooO0OO.OooO00o(this.OooO0OO);
            oooO00o.OooO0o.OooO00o(this.OooO0o);
            oooO00o.OooO00o = this.OooO00o;
            oooO00o.OooO0oo = this.OooO0oo;
            return oooO00o;
        }

        public final void OooOO0O(int i, ConstraintLayout.OooO0O0 oooO0O0) {
            this.OooO00o = i;
            OooO0O0 oooO0O1 = this.OooO0o0;
            oooO0O1.OooOO0 = oooO0O0.OooO0o0;
            oooO0O1.OooOO0O = oooO0O0.OooO0o;
            oooO0O1.OooOO0o = oooO0O0.OooO0oO;
            oooO0O1.OooOOO0 = oooO0O0.OooO0oo;
            oooO0O1.OooOOO = oooO0O0.OooO;
            oooO0O1.OooOOOO = oooO0O0.OooOO0;
            oooO0O1.OooOOOo = oooO0O0.OooOO0O;
            oooO0O1.OooOOo0 = oooO0O0.OooOO0o;
            oooO0O1.OooOOo = oooO0O0.OooOOO0;
            oooO0O1.OooOOoo = oooO0O0.OooOOO;
            oooO0O1.OooOo00 = oooO0O0.OooOOOO;
            oooO0O1.OooOo0 = oooO0O0.OooOOoo;
            oooO0O1.OooOo0O = oooO0O0.OooOo00;
            oooO0O1.OooOo0o = oooO0O0.OooOo0;
            oooO0O1.OooOo = oooO0O0.OooOo0O;
            oooO0O1.OooOoO0 = oooO0O0.Oooo00O;
            oooO0O1.OooOoO = oooO0O0.Oooo00o;
            oooO0O1.OooOoOO = oooO0O0.Oooo0;
            oooO0O1.OooOoo0 = oooO0O0.OooOOOo;
            oooO0O1.OooOoo = oooO0O0.OooOOo0;
            oooO0O1.OooOooO = oooO0O0.OooOOo;
            oooO0O1.OooOooo = oooO0O0.OoooOOo;
            oooO0O1.Oooo000 = oooO0O0.OoooOo0;
            oooO0O1.Oooo00O = oooO0O0.OoooOoO;
            oooO0O1.OooO0oo = oooO0O0.OooO0OO;
            oooO0O1.OooO0o = oooO0O0.OooO00o;
            oooO0O1.OooO0oO = oooO0O0.OooO0O0;
            oooO0O1.OooO0Oo = ((ViewGroup.MarginLayoutParams) oooO0O0).width;
            oooO0O1.OooO0o0 = ((ViewGroup.MarginLayoutParams) oooO0O0).height;
            oooO0O1.Oooo00o = ((ViewGroup.MarginLayoutParams) oooO0O0).leftMargin;
            oooO0O1.Oooo0 = ((ViewGroup.MarginLayoutParams) oooO0O0).rightMargin;
            oooO0O1.Oooo0O0 = ((ViewGroup.MarginLayoutParams) oooO0O0).topMargin;
            oooO0O1.Oooo0OO = ((ViewGroup.MarginLayoutParams) oooO0O0).bottomMargin;
            oooO0O1.Oooo0oO = oooO0O0.OooOooO;
            oooO0O1.o000oOoO = oooO0O0.Oooo0o;
            oooO0O1.OoooOOO = oooO0O0.Oooo0o0;
            oooO0O1.OoooOo0 = oooO0O0.Oooo0oo;
            oooO0O1.OoooOOo = oooO0O0.Oooo0oO;
            oooO0O1.o00Oo0 = oooO0O0.OoooOoo;
            oooO0O1.o00Ooo = oooO0O0.Ooooo00;
            oooO0O1.OoooOoO = oooO0O0.Oooo;
            oooO0O1.OoooOoo = oooO0O0.OoooO00;
            oooO0O1.Ooooo00 = oooO0O0.OoooO;
            oooO0O1.Ooooo0o = oooO0O0.OoooOO0;
            oooO0O1.OooooO0 = oooO0O0.OoooO0;
            oooO0O1.OooooOO = oooO0O0.OoooO0O;
            oooO0O1.OooooOo = oooO0O0.o000oOoO;
            oooO0O1.Oooooo0 = oooO0O0.OoooOOO;
            oooO0O1.o00O0O = oooO0O0.Ooooo0o;
            oooO0O1.Oooo = oooO0O0.OooOo;
            oooO0O1.OoooO0 = oooO0O0.OooOoO;
            oooO0O1.Oooo0oo = oooO0O0.OooOo0o;
            oooO0O1.OoooO00 = oooO0O0.OooOoO0;
            oooO0O1.OoooO = oooO0O0.OooOoOO;
            oooO0O1.OoooO0O = oooO0O0.OooOoo0;
            oooO0O1.OoooOO0 = oooO0O0.OooOoo;
            oooO0O1.o00ooo = oooO0O0.OooooO0;
            oooO0O1.Oooo0o0 = oooO0O0.getMarginEnd();
            this.OooO0o0.Oooo0o = oooO0O0.getMarginStart();
        }

        public final void OooOO0o(int i, C0218OooO0oO.OooO00o oooO00o) {
            OooOO0O(i, oooO00o);
            this.OooO0OO.OooO0Oo = oooO00o.o000OO;
            C0215OooO0o0 c0215OooO0o0 = this.OooO0o;
            c0215OooO0o0.OooO0O0 = oooO00o.o0000OO;
            c0215OooO0o0.OooO0OO = oooO00o.o0000OOO;
            c0215OooO0o0.OooO0Oo = oooO00o.o0000OOo;
            c0215OooO0o0.OooO0o0 = oooO00o.o0000Oo0;
            c0215OooO0o0.OooO0o = oooO00o.o0000Oo;
            c0215OooO0o0.OooO0oO = oooO00o.o0000OoO;
            c0215OooO0o0.OooO0oo = oooO00o.o0000o0;
            c0215OooO0o0.OooOO0 = oooO00o.o0000o0O;
            c0215OooO0o0.OooOO0O = oooO00o.o0000o0o;
            c0215OooO0o0.OooOO0o = oooO00o.o0000o;
            c0215OooO0o0.OooOOO = oooO00o.o0000OO0;
            c0215OooO0o0.OooOOO0 = oooO00o.o0000O;
        }

        public final androidx.constraintlayout.widget.OooO0O0 OooOOO(String str, androidx.constraintlayout.widget.OooO0O0.OooO00o oooO00o) {
            if (!this.OooO0oO.containsKey(str)) {
                androidx.constraintlayout.widget.OooO0O0 oooO0O0 = new androidx.constraintlayout.widget.OooO0O0(str, oooO00o);
                this.OooO0oO.put(str, oooO0O0);
                return oooO0O0;
            }
            androidx.constraintlayout.widget.OooO0O0 oooO0O1 = this.OooO0oO.get(str);
            if (oooO0O1.OooOO0() == oooO00o) {
                return oooO0O1;
            }
            throw new IllegalArgumentException("ConstraintAttribute is already a " + oooO0O1.OooOO0().name());
        }

        public final void OooOOO0(androidx.constraintlayout.widget.OooO0OO oooO0OO, int i, C0218OooO0oO.OooO00o oooO00o) {
            OooOO0o(i, oooO00o);
            if (oooO0OO instanceof androidx.constraintlayout.widget.OooO00o) {
                OooO0O0 oooO0O0 = this.OooO0o0;
                oooO0O0.Ooooooo = 1;
                androidx.constraintlayout.widget.OooO00o oooO00o2 = (androidx.constraintlayout.widget.OooO00o) oooO0OO;
                oooO0O0.Oooooo = oooO00o2.getType();
                this.OooO0o0.o0OoOo0 = oooO00o2.getReferencedIds();
                this.OooO0o0.OoooooO = oooO00o2.getMargin();
            }
        }

        public void OooOOOO(String str) {
            C0008OooO00o c0008OooO00o = this.OooO0oo;
            if (c0008OooO00o != null) {
                c0008OooO00o.OooO0o(str);
            }
        }

        public final void OooOOOo(String str, int i) {
            OooOOO(str, androidx.constraintlayout.widget.OooO0O0.OooO00o.COLOR_TYPE).OooOOoo(i);
        }

        public final void OooOOo(String str, int i) {
            OooOOO(str, androidx.constraintlayout.widget.OooO0O0.OooO00o.INT_TYPE).OooOo0(i);
        }

        public final void OooOOo0(String str, float f) {
            OooOOO(str, androidx.constraintlayout.widget.OooO0O0.OooO00o.FLOAT_TYPE).OooOo00(f);
        }

        public final void OooOOoo(String str, String str2) {
            OooOOO(str, androidx.constraintlayout.widget.OooO0O0.OooO00o.STRING_TYPE).OooOo0O(str2);
        }
    }

    public static class OooO0O0 {
        public static final int o000 = 69;
        public static final int o0000 = 22;
        public static final int o00000 = 13;
        public static final int o000000 = 10;
        public static final int o000000O = 11;
        public static final int o000000o = 12;
        public static final int o00000O = 15;
        public static final int o00000O0 = 14;
        public static final int o00000OO = 16;
        public static final int o00000Oo = 17;
        public static final int o00000o0 = 18;
        public static final int o00000oO = 20;
        public static final int o00000oo = 21;
        public static final int o0000O = 29;
        public static final int o0000O0 = 26;
        public static final int o0000O00 = 23;
        public static final int o0000O0O = 27;
        public static final int o0000OO = 31;
        public static final int o0000OO0 = 30;
        public static final int o0000OOO = 32;
        public static final int o0000OOo = 33;
        public static final int o0000Oo = 35;
        public static final int o0000Oo0 = 34;
        public static final int o0000OoO = 36;
        public static final int o0000Ooo = 19;
        public static final int o0000o = 40;
        public static final int o0000o0 = 37;
        public static final int o0000o0O = 38;
        public static final int o0000o0o = 39;
        public static final int o0000oO = 25;
        public static final int o0000oO0 = 41;
        public static final int o0000oOO = 42;
        public static final int o0000oOo = 61;
        public static final int o0000oo = 24;
        public static final int o0000oo0 = 62;
        public static final int o0000ooO = 63;
        public static final int o000O = 85;
        public static final int o000O0 = 78;
        public static final int o000O00 = 76;
        public static final int o000O000 = 70;
        public static final int o000O00O = 77;
        public static final int o000O0O = 74;
        public static final int o000O0O0 = 81;
        public static final int o000O0Oo = 79;
        public static final int o000O0o = 72;
        public static final int o000O0o0 = 82;
        public static final int o000O0oO = 83;
        public static final int o000O0oo = 84;
        public static final int o000OO = 28;
        public static final int o000OO00 = 86;
        public static final int o000OO0O = 80;
        public static final int o000OO0o = 88;
        public static final int o000OOO = 89;
        public static final int o000OOo = 9;
        public static final int o000OOo0 = 90;
        public static final int o000OOoO = 91;
        public static final int o000Oo0 = 75;
        public static final int o000OoO = 71;
        public static final int o000Ooo = 73;
        public static SparseIntArray o00oO0O = null;
        public static final int o00oO0o = Integer.MIN_VALUE;
        public static final int o0O0O00 = 8;
        public static final int o0OO00O = 6;
        public static final int o0OOO0o = 4;
        public static final int o0Oo0oo = 5;
        public static final int o0OoO0o = 87;
        public static final int o0ooOO0 = 1;
        public static final int o0ooOOo = 2;
        public static final int o0ooOoO = 3;
        public static final int oo000o = -1;
        public static final int oo0o0Oo = 7;
        public int OooO0Oo;
        public int OooO0o0;
        public String o00O0O;
        public int[] o0OoOo0;
        public String ooOO;
        public boolean OooO00o = false;
        public boolean OooO0O0 = false;
        public boolean OooO0OO = false;
        public int OooO0o = -1;
        public int OooO0oO = -1;
        public float OooO0oo = -1.0f;
        public boolean OooO = true;
        public int OooOO0 = -1;
        public int OooOO0O = -1;
        public int OooOO0o = -1;
        public int OooOOO0 = -1;
        public int OooOOO = -1;
        public int OooOOOO = -1;
        public int OooOOOo = -1;
        public int OooOOo0 = -1;
        public int OooOOo = -1;
        public int OooOOoo = -1;
        public int OooOo00 = -1;
        public int OooOo0 = -1;
        public int OooOo0O = -1;
        public int OooOo0o = -1;
        public int OooOo = -1;
        public float OooOoO0 = 0.5f;
        public float OooOoO = 0.5f;
        public String OooOoOO = null;
        public int OooOoo0 = -1;
        public int OooOoo = 0;
        public float OooOooO = 0.0f;
        public int OooOooo = -1;
        public int Oooo000 = -1;
        public int Oooo00O = -1;
        public int Oooo00o = 0;
        public int Oooo0 = 0;
        public int Oooo0O0 = 0;
        public int Oooo0OO = 0;
        public int Oooo0o0 = 0;
        public int Oooo0o = 0;
        public int Oooo0oO = 0;
        public int Oooo0oo = Integer.MIN_VALUE;
        public int Oooo = Integer.MIN_VALUE;
        public int OoooO00 = Integer.MIN_VALUE;
        public int OoooO0 = Integer.MIN_VALUE;
        public int OoooO0O = Integer.MIN_VALUE;
        public int OoooO = Integer.MIN_VALUE;
        public int OoooOO0 = Integer.MIN_VALUE;
        public float o000oOoO = -1.0f;
        public float OoooOOO = -1.0f;
        public int OoooOOo = 0;
        public int OoooOo0 = 0;
        public int OoooOoO = 0;
        public int OoooOoo = 0;
        public int Ooooo00 = 0;
        public int Ooooo0o = 0;
        public int OooooO0 = 0;
        public int OooooOO = 0;
        public float OooooOo = 1.0f;
        public float Oooooo0 = 1.0f;
        public int Oooooo = -1;
        public int OoooooO = 0;
        public int Ooooooo = -1;
        public boolean o00Oo0 = false;
        public boolean o00Ooo = false;
        public boolean o00o0O = true;
        public int o00ooo = 0;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            o00oO0O = sparseIntArray;
            sparseIntArray.append(OooOO0O.OooO0OO.o0o00O0O, 24);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00O0o, 25);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00OO0, 28);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00OOO, 29);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00Ooo, 35);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00OoO, 34);
            o00oO0O.append(OooOO0O.OooO0OO.o0OoooOO, 4);
            o00oO0O.append(OooOO0O.OooO0OO.o0OoooO, 3);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo, 1);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00oo0, 6);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00oo, 7);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0000o, 17);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000, 18);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000O0, 19);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0o0, 90);
            o00oO0O.append(OooOO0O.OooO0OO.o0OoOoo, 26);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00OOo, 31);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00Oo0, 32);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0o00O, 10);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0000, 9);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0O00, 13);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0O0, 16);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0O00O, 14);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00ooo, 11);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0O00o, 15);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0O000, 12);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00o0O, 38);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00O00, 37);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00, 39);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00o0, 40);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000oo, 20);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00o00, 36);
            o00oO0O.append(OooOO0O.OooO0OO.o0OooooO, 5);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00O0, 91);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00Oo, 91);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00O, 91);
            o00oO0O.append(OooOO0O.OooO0OO.o0Oooo, 91);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0oo, 91);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo00, 23);
            o00oO0O.append(OooOO0O.OooO0OO.o0oOO0Oo, 27);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo00o, 30);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0, 8);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo00O, 33);
            o00oO0O.append(OooOO0O.OooO0OO.o0oOoOoo, 2);
            o00oO0O.append(OooOO0O.OooO0OO.o0OoOooO, 22);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo000, 21);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00o, 41);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000O, 42);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0oO, 87);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0o, 88);
            o00oO0O.append(OooOO0O.OooO0OO.o0o0O0O, 76);
            o00oO0O.append(OooOO0O.OooO0OO.o0OoooOo, 61);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooooo, 62);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooooo0, 63);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00oOo, 69);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000oO, 70);
            o00oO0O.append(OooOO0O.OooO0OO.o0OoooO0, 71);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0O, 72);
            o00oO0O.append(OooOO0O.OooO0OO.o0oOOOoo, 73);
            o00oO0O.append(OooOO0O.OooO0OO.o0oOOO0o, 74);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0O0, 75);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00oO, 84);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00oOO, 86);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00oO, 83);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000o0, 85);
            o00oO0O.append(OooOO0O.OooO0OO.o0o00o, 87);
            o00oO0O.append(OooOO0O.OooO0OO.o0o000O, 88);
            o00oO0O.append(OooOO0O.OooO0OO.oo0O, 89);
            o00oO0O.append(OooOO0O.OooO0OO.o0Ooo0o0, 90);
        }

        public void OooO00o(OooO0O0 oooO0O0) {
            this.OooO00o = oooO0O0.OooO00o;
            this.OooO0Oo = oooO0O0.OooO0Oo;
            this.OooO0O0 = oooO0O0.OooO0O0;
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
            this.OooOooo = oooO0O0.OooOooo;
            this.Oooo000 = oooO0O0.Oooo000;
            this.Oooo00O = oooO0O0.Oooo00O;
            this.Oooo00o = oooO0O0.Oooo00o;
            this.Oooo0 = oooO0O0.Oooo0;
            this.Oooo0O0 = oooO0O0.Oooo0O0;
            this.Oooo0OO = oooO0O0.Oooo0OO;
            this.Oooo0o0 = oooO0O0.Oooo0o0;
            this.Oooo0o = oooO0O0.Oooo0o;
            this.Oooo0oO = oooO0O0.Oooo0oO;
            this.Oooo0oo = oooO0O0.Oooo0oo;
            this.Oooo = oooO0O0.Oooo;
            this.OoooO00 = oooO0O0.OoooO00;
            this.OoooO0 = oooO0O0.OoooO0;
            this.OoooO0O = oooO0O0.OoooO0O;
            this.OoooO = oooO0O0.OoooO;
            this.OoooOO0 = oooO0O0.OoooOO0;
            this.o000oOoO = oooO0O0.o000oOoO;
            this.OoooOOO = oooO0O0.OoooOOO;
            this.OoooOOo = oooO0O0.OoooOOo;
            this.OoooOo0 = oooO0O0.OoooOo0;
            this.OoooOoO = oooO0O0.OoooOoO;
            this.OoooOoo = oooO0O0.OoooOoo;
            this.Ooooo00 = oooO0O0.Ooooo00;
            this.Ooooo0o = oooO0O0.Ooooo0o;
            this.OooooO0 = oooO0O0.OooooO0;
            this.OooooOO = oooO0O0.OooooOO;
            this.OooooOo = oooO0O0.OooooOo;
            this.Oooooo0 = oooO0O0.Oooooo0;
            this.Oooooo = oooO0O0.Oooooo;
            this.OoooooO = oooO0O0.OoooooO;
            this.Ooooooo = oooO0O0.Ooooooo;
            this.o00O0O = oooO0O0.o00O0O;
            int[] iArr = oooO0O0.o0OoOo0;
            if (iArr == null || oooO0O0.ooOO != null) {
                this.o0OoOo0 = null;
            } else {
                this.o0OoOo0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.ooOO = oooO0O0.ooOO;
            this.o00Oo0 = oooO0O0.o00Oo0;
            this.o00Ooo = oooO0O0.o00Ooo;
            this.o00o0O = oooO0O0.o00o0O;
            this.o00ooo = oooO0O0.o00ooo;
        }

        public void OooO0O0(C5002q7 c5002q7, StringBuilder sb) {
            Object obj;
            Field[] declaredFields = getClass().getDeclaredFields();
            sb.append(ShellUtils.COMMAND_LINE_END);
            for (Field field : declaredFields) {
                String name = field.getName();
                if (!Modifier.isStatic(field.getModifiers())) {
                    try {
                        Object obj2 = field.get(this);
                        Class<?> type = field.getType();
                        if (type == Integer.TYPE) {
                            Integer num = (Integer) obj2;
                            if (num.intValue() != -1) {
                                Object objOoooOo0 = c5002q7.OoooOo0(num.intValue());
                                sb.append("    ");
                                sb.append(name);
                                sb.append(" = \"");
                                obj = objOoooOo0 == null ? num : objOoooOo0;
                                sb.append(obj);
                                sb.append("\"\n");
                            }
                        } else if (type == Float.TYPE) {
                            Float f = (Float) obj2;
                            if (f.floatValue() != -1.0f) {
                                sb.append("    ");
                                sb.append(name);
                                sb.append(" = \"");
                                obj = f;
                                sb.append(obj);
                                sb.append("\"\n");
                            }
                        }
                    } catch (IllegalAccessException unused) {
                    }
                }
            }
        }

        public void OooO0OO(Context context, AttributeSet attributeSet) {
            StringBuilder sb;
            String str;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o0OoOoo0);
            this.OooO0O0 = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                int i2 = o00oO0O.get(index);
                switch (i2) {
                    case 1:
                        this.OooOOo = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOo);
                        break;
                    case 2:
                        this.Oooo0OO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0OO);
                        break;
                    case 3:
                        this.OooOOo0 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOo0);
                        break;
                    case 4:
                        this.OooOOOo = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOOo);
                        break;
                    case 5:
                        this.OooOoOO = typedArrayObtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.OooOooo = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooOooo);
                        break;
                    case 7:
                        this.Oooo000 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.Oooo000);
                        break;
                    case 8:
                        this.Oooo0o0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0o0);
                        break;
                    case 9:
                        this.OooOo = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOo);
                        break;
                    case 10:
                        this.OooOo0o = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOo0o);
                        break;
                    case 11:
                        this.OoooO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO0);
                        break;
                    case 12:
                        this.OoooO0O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO0O);
                        break;
                    case 13:
                        this.Oooo0oo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0oo);
                        break;
                    case 14:
                        this.OoooO00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO00);
                        break;
                    case 15:
                        this.OoooO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooO);
                        break;
                    case 16:
                        this.Oooo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo);
                        break;
                    case 17:
                        this.OooO0o = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooO0o);
                        break;
                    case 18:
                        this.OooO0oO = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.OooO0oO);
                        break;
                    case 19:
                        this.OooO0oo = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0oo);
                        break;
                    case 20:
                        this.OooOoO0 = typedArrayObtainStyledAttributes.getFloat(index, this.OooOoO0);
                        break;
                    case 21:
                        this.OooO0o0 = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.OooO0o0);
                        break;
                    case 22:
                        this.OooO0Oo = typedArrayObtainStyledAttributes.getLayoutDimension(index, this.OooO0Oo);
                        break;
                    case 23:
                        this.Oooo00o = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo00o);
                        break;
                    case 24:
                        this.OooOO0 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOO0);
                        break;
                    case 25:
                        this.OooOO0O = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOO0O);
                        break;
                    case 26:
                        this.Oooo00O = typedArrayObtainStyledAttributes.getInt(index, this.Oooo00O);
                        break;
                    case 27:
                        this.Oooo0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0);
                        break;
                    case 28:
                        this.OooOO0o = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOO0o);
                        break;
                    case 29:
                        this.OooOOO0 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOO0);
                        break;
                    case 30:
                        this.Oooo0o = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0o);
                        break;
                    case 31:
                        this.OooOo0 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOo0);
                        break;
                    case 32:
                        this.OooOo0O = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOo0O);
                        break;
                    case 33:
                        this.Oooo0O0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0O0);
                        break;
                    case 34:
                        this.OooOOOO = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOOO);
                        break;
                    case 35:
                        this.OooOOO = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOO);
                        break;
                    case 36:
                        this.OooOoO = typedArrayObtainStyledAttributes.getFloat(index, this.OooOoO);
                        break;
                    case 37:
                        this.OoooOOO = typedArrayObtainStyledAttributes.getFloat(index, this.OoooOOO);
                        break;
                    case 38:
                        this.o000oOoO = typedArrayObtainStyledAttributes.getFloat(index, this.o000oOoO);
                        break;
                    case 39:
                        this.OoooOOo = typedArrayObtainStyledAttributes.getInt(index, this.OoooOOo);
                        break;
                    case 40:
                        this.OoooOo0 = typedArrayObtainStyledAttributes.getInt(index, this.OoooOo0);
                        break;
                    case 41:
                        OooO0o.o000000(this, typedArrayObtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        OooO0o.o000000(this, typedArrayObtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i2) {
                            case 61:
                                this.OooOoo0 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOoo0);
                                break;
                            case 62:
                                this.OooOoo = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooOoo);
                                break;
                            case 63:
                                this.OooOooO = typedArrayObtainStyledAttributes.getFloat(index, this.OooOooO);
                                break;
                            default:
                                switch (i2) {
                                    case 69:
                                        this.OooooOo = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 70:
                                        this.Oooooo0 = typedArrayObtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 71:
                                        continue;
                                    case 72:
                                        this.Oooooo = typedArrayObtainStyledAttributes.getInt(index, this.Oooooo);
                                        continue;
                                    case 73:
                                        this.OoooooO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooooO);
                                        continue;
                                    case 74:
                                        this.ooOO = typedArrayObtainStyledAttributes.getString(index);
                                        continue;
                                    case 75:
                                        this.o00o0O = typedArrayObtainStyledAttributes.getBoolean(index, this.o00o0O);
                                        continue;
                                    case 76:
                                        this.o00ooo = typedArrayObtainStyledAttributes.getInt(index, this.o00ooo);
                                        continue;
                                    case 77:
                                        this.OooOOoo = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOOoo);
                                        continue;
                                    case 78:
                                        this.OooOo00 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooOo00);
                                        continue;
                                    case 79:
                                        this.OoooOO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OoooOO0);
                                        continue;
                                    case 80:
                                        this.Oooo0oO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Oooo0oO);
                                        continue;
                                    case 81:
                                        this.OoooOoO = typedArrayObtainStyledAttributes.getInt(index, this.OoooOoO);
                                        continue;
                                    case 82:
                                        this.OoooOoo = typedArrayObtainStyledAttributes.getInt(index, this.OoooOoo);
                                        continue;
                                    case 83:
                                        this.Ooooo0o = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Ooooo0o);
                                        continue;
                                    case 84:
                                        this.Ooooo00 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.Ooooo00);
                                        continue;
                                    case 85:
                                        this.OooooOO = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooooOO);
                                        continue;
                                    case 86:
                                        this.OooooO0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, this.OooooO0);
                                        continue;
                                    case 87:
                                        this.o00Oo0 = typedArrayObtainStyledAttributes.getBoolean(index, this.o00Oo0);
                                        continue;
                                    case 88:
                                        this.o00Ooo = typedArrayObtainStyledAttributes.getBoolean(index, this.o00Ooo);
                                        continue;
                                    case 89:
                                        this.o00O0O = typedArrayObtainStyledAttributes.getString(index);
                                        continue;
                                    case 90:
                                        this.OooO = typedArrayObtainStyledAttributes.getBoolean(index, this.OooO);
                                        continue;
                                    case 91:
                                        sb = new StringBuilder();
                                        str = "unused attribute 0x";
                                        break;
                                    default:
                                        sb = new StringBuilder();
                                        str = "Unknown attribute 0x";
                                        break;
                                }
                                sb.append(str);
                                sb.append(Integer.toHexString(index));
                                sb.append("   ");
                                sb.append(o00oO0O.get(index));
                                break;
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static class OooO0OO {
        public static final int OooOOOO = -2;
        public static final int OooOOOo = -1;
        public static SparseIntArray OooOOo = null;
        public static final int OooOOo0 = -3;
        public static final int OooOOoo = 1;
        public static final int OooOo = 6;
        public static final int OooOo0 = 3;
        public static final int OooOo00 = 2;
        public static final int OooOo0O = 4;
        public static final int OooOo0o = 5;
        public static final int OooOoO = 8;
        public static final int OooOoO0 = 7;
        public static final int OooOoOO = 9;
        public static final int OooOoo0 = 10;
        public boolean OooO00o = false;
        public int OooO0O0 = -1;
        public int OooO0OO = 0;
        public String OooO0Oo = null;
        public int OooO0o0 = -1;
        public int OooO0o = 0;
        public float OooO0oO = Float.NaN;
        public int OooO0oo = -1;
        public float OooO = Float.NaN;
        public float OooOO0 = Float.NaN;
        public int OooOO0O = -1;
        public String OooOO0o = null;
        public int OooOOO0 = -3;
        public int OooOOO = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOOo = sparseIntArray;
            sparseIntArray.append(OooOO0O.OooO0OO.o0o0OOO0, 1);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OOOO, 2);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OOoo, 3);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OO, 4);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OO0o, 5);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OO0O, 6);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OOO, 7);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OOoO, 8);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OOo0, 9);
            OooOOo.append(OooOO0O.OooO0OO.o0o0OOOo, 10);
        }

        public void OooO00o(OooO0OO oooO0OO) {
            this.OooO00o = oooO0OO.OooO00o;
            this.OooO0O0 = oooO0OO.OooO0O0;
            this.OooO0Oo = oooO0OO.OooO0Oo;
            this.OooO0o0 = oooO0OO.OooO0o0;
            this.OooO0o = oooO0OO.OooO0o;
            this.OooO = oooO0OO.OooO;
            this.OooO0oO = oooO0OO.OooO0oO;
            this.OooO0oo = oooO0OO.OooO0oo;
        }

        public void OooO0O0(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o0o0OO0);
            this.OooO00o = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (OooOOo.get(index)) {
                    case 1:
                        this.OooO = typedArrayObtainStyledAttributes.getFloat(index, this.OooO);
                        break;
                    case 2:
                        this.OooO0o0 = typedArrayObtainStyledAttributes.getInt(index, this.OooO0o0);
                        break;
                    case 3:
                        this.OooO0Oo = typedArrayObtainStyledAttributes.peekValue(index).type == 3 ? typedArrayObtainStyledAttributes.getString(index) : C3699oOOoO.OooOOOO[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.OooO0o = typedArrayObtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.OooO0O0 = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooO0O0);
                        break;
                    case 6:
                        this.OooO0OO = typedArrayObtainStyledAttributes.getInteger(index, this.OooO0OO);
                        break;
                    case 7:
                        this.OooO0oO = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0oO);
                        break;
                    case 8:
                        this.OooOO0O = typedArrayObtainStyledAttributes.getInteger(index, this.OooOO0O);
                        break;
                    case 9:
                        this.OooOO0 = typedArrayObtainStyledAttributes.getFloat(index, this.OooOO0);
                        break;
                    case 10:
                        int i2 = typedArrayObtainStyledAttributes.peekValue(index).type;
                        if (i2 == 1) {
                            int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                            this.OooOOO = resourceId;
                            if (resourceId != -1) {
                                this.OooOOO0 = -2;
                            }
                        } else if (i2 == 3) {
                            String string = typedArrayObtainStyledAttributes.getString(index);
                            this.OooOO0o = string;
                            if (string.indexOf("/") > 0) {
                                this.OooOOO = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                                this.OooOOO0 = -2;
                            } else {
                                this.OooOOO0 = -1;
                            }
                        } else {
                            this.OooOOO0 = typedArrayObtainStyledAttributes.getInteger(index, this.OooOOO);
                        }
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C0214OooO0Oo {
        public boolean OooO00o = false;
        public int OooO0O0 = 0;
        public int OooO0OO = 0;
        public float OooO0Oo = 1.0f;
        public float OooO0o0 = Float.NaN;

        public void OooO00o(C0214OooO0Oo c0214OooO0Oo) {
            this.OooO00o = c0214OooO0Oo.OooO00o;
            this.OooO0O0 = c0214OooO0Oo.OooO0O0;
            this.OooO0Oo = c0214OooO0Oo.OooO0Oo;
            this.OooO0o0 = c0214OooO0Oo.OooO0o0;
            this.OooO0OO = c0214OooO0Oo.OooO0OO;
        }

        public void OooO0O0(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o0ooO000);
            this.OooO00o = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o0ooO00O) {
                    this.OooO0Oo = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0Oo);
                } else if (index == OooOO0O.OooO0OO.o0ooO00) {
                    this.OooO0O0 = typedArrayObtainStyledAttributes.getInt(index, this.OooO0O0);
                    this.OooO0O0 = OooO0o.o000oOoO[this.OooO0O0];
                } else if (index == OooOO0O.OooO0OO.o0ooO0OO) {
                    this.OooO0OO = typedArrayObtainStyledAttributes.getInt(index, this.OooO0OO);
                } else if (index == OooOO0O.OooO0OO.o0ooO0O) {
                    this.OooO0o0 = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0o0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0o$OooO0o, reason: collision with other inner class name */
    public class C0009OooO0o {
        public static final String OooOOOO = "       ";
        public Writer OooO00o;
        public ConstraintLayout OooO0O0;
        public Context OooO0OO;
        public int OooO0Oo;
        public int OooO0o0 = 0;
        public final String OooO0o = "'left'";
        public final String OooO0oO = "'right'";
        public final String OooO0oo = "'baseline'";
        public final String OooO = "'bottom'";
        public final String OooOO0 = "'top'";
        public final String OooOO0O = "'start'";
        public final String OooOO0o = "'end'";
        public HashMap<Integer, String> OooOOO0 = new HashMap<>();

        public C0009OooO0o(Writer writer, ConstraintLayout constraintLayout, int i) throws IOException {
            this.OooO00o = writer;
            this.OooO0O0 = constraintLayout;
            this.OooO0OO = constraintLayout.getContext();
            this.OooO0Oo = i;
        }

        public void OooO(String str, float f, float f2) throws IOException {
            if (f == f2) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(": " + f);
            this.OooO00o.write(",\n");
        }

        public String OooO00o(int i) {
            if (this.OooOOO0.containsKey(Integer.valueOf(i))) {
                return "'" + this.OooOOO0.get(Integer.valueOf(i)) + "'";
            }
            if (i == 0) {
                return "'parent'";
            }
            String strOooO0O0 = OooO0O0(i);
            this.OooOOO0.put(Integer.valueOf(i), strOooO0O0);
            return "'" + strOooO0O0 + "'";
        }

        public String OooO0O0(int i) {
            try {
                if (i != -1) {
                    return this.OooO0OO.getResources().getResourceEntryName(i);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C3819oOoO0oo.OooO00o);
                int i2 = this.OooO0o0 + 1;
                this.OooO0o0 = i2;
                sb.append(i2);
                return sb.toString();
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C3819oOoO0oo.OooO00o);
                int i3 = this.OooO0o0 + 1;
                this.OooO0o0 = i3;
                sb2.append(i3);
                return sb2.toString();
            }
        }

        public void OooO0OO(int i, float f, int i2) throws IOException {
            if (i == -1) {
                return;
            }
            this.OooO00o.write("       circle");
            this.OooO00o.write(":[");
            this.OooO00o.write(OooO00o(i));
            this.OooO00o.write(", " + f);
            this.OooO00o.write(i2 + "]");
        }

        public void OooO0Oo(String str, int i, String str2, int i2, int i3) throws IOException {
            if (i == -1) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(":[");
            this.OooO00o.write(OooO00o(i));
            this.OooO00o.write(" , ");
            this.OooO00o.write(str2);
            if (i2 != 0) {
                this.OooO00o.write(" , " + i2);
            }
            this.OooO00o.write("],\n");
        }

        public final void OooO0o(int i, int i2, int i3, float f) throws IOException {
            OooOO0("'orientation'", i);
            OooOO0("'guideBegin'", i2);
            OooOO0("'guideEnd'", i3);
            OooO0oo("'guidePercent'", f);
        }

        public final void OooO0o0(String str, int i, int i2, float f, int i3, int i4, boolean z) throws IOException {
            Writer writer;
            StringBuilder sb;
            String str2;
            Writer writer2;
            StringBuilder sb2;
            String str3;
            String str4;
            if (i != 0) {
                if (i == -2) {
                    writer = this.OooO00o;
                    sb = new StringBuilder();
                    sb.append(OooOOOO);
                    sb.append(str);
                    str2 = ": 'wrap'\n";
                } else {
                    if (i != -1) {
                        this.OooO00o.write(OooOOOO + str + ": " + i + ",\n");
                        return;
                    }
                    writer = this.OooO00o;
                    sb = new StringBuilder();
                    sb.append(OooOOOO);
                    sb.append(str);
                    str2 = ": 'parent'\n";
                }
                sb.append(str2);
                writer.write(sb.toString());
                return;
            }
            if (i4 == -1 && i3 == -1) {
                if (i2 == 1) {
                    writer2 = this.OooO00o;
                    sb2 = new StringBuilder();
                    sb2.append(OooOOOO);
                    sb2.append(str);
                    str4 = ": '???????????',\n";
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    writer2 = this.OooO00o;
                    sb2 = new StringBuilder();
                    sb2.append(OooOOOO);
                    sb2.append(str);
                    sb2.append(": '");
                    sb2.append(f);
                    str4 = "%',\n";
                }
                sb2.append(str4);
            } else {
                if (i2 == 0) {
                    this.OooO00o.write(OooOOOO + str + ": {'spread' ," + i3 + ", " + i4 + "}\n");
                    return;
                }
                if (i2 == 1) {
                    writer2 = this.OooO00o;
                    sb2 = new StringBuilder();
                    sb2.append(OooOOOO);
                    sb2.append(str);
                    str3 = ": {'wrap' ,";
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    writer2 = this.OooO00o;
                    sb2 = new StringBuilder();
                    sb2.append(OooOOOO);
                    sb2.append(str);
                    sb2.append(": {'");
                    sb2.append(f);
                    str3 = "'% ,";
                }
                sb2.append(str3);
                sb2.append(i3);
                sb2.append(", ");
                sb2.append(i4);
                sb2.append("}\n");
            }
            writer2.write(sb2.toString());
        }

        public void OooO0oO() throws IOException {
            this.OooO00o.write("\n'ConstraintSet':{\n");
            for (Integer num : OooO0o.this.OooO0oo.keySet()) {
                OooO00o oooO00o = (OooO00o) OooO0o.this.OooO0oo.get(num);
                String strOooO00o = OooO00o(num.intValue());
                this.OooO00o.write(strOooO00o + ":{\n");
                OooO0O0 oooO0O0 = oooO00o.OooO0o0;
                OooO0o0("height", oooO0O0.OooO0o0, oooO0O0.OoooOoo, oooO0O0.Oooooo0, oooO0O0.OooooOO, oooO0O0.Ooooo0o, oooO0O0.o00Ooo);
                OooO0o0("width", oooO0O0.OooO0Oo, oooO0O0.OoooOoO, oooO0O0.OooooOo, oooO0O0.OooooO0, oooO0O0.Ooooo00, oooO0O0.o00Oo0);
                OooO0Oo("'left'", oooO0O0.OooOO0, "'left'", oooO0O0.Oooo00o, oooO0O0.Oooo0oo);
                OooO0Oo("'left'", oooO0O0.OooOO0O, "'right'", oooO0O0.Oooo00o, oooO0O0.Oooo0oo);
                OooO0Oo("'right'", oooO0O0.OooOO0o, "'left'", oooO0O0.Oooo0, oooO0O0.OoooO00);
                OooO0Oo("'right'", oooO0O0.OooOOO0, "'right'", oooO0O0.Oooo0, oooO0O0.OoooO00);
                OooO0Oo("'baseline'", oooO0O0.OooOOo, "'baseline'", -1, oooO0O0.OoooOO0);
                OooO0Oo("'baseline'", oooO0O0.OooOOoo, "'top'", -1, oooO0O0.OoooOO0);
                OooO0Oo("'baseline'", oooO0O0.OooOo00, "'bottom'", -1, oooO0O0.OoooOO0);
                OooO0Oo("'top'", oooO0O0.OooOOOO, "'bottom'", oooO0O0.Oooo0O0, oooO0O0.Oooo);
                OooO0Oo("'top'", oooO0O0.OooOOO, "'top'", oooO0O0.Oooo0O0, oooO0O0.Oooo);
                OooO0Oo("'bottom'", oooO0O0.OooOOo0, "'bottom'", oooO0O0.Oooo0OO, oooO0O0.OoooO0);
                OooO0Oo("'bottom'", oooO0O0.OooOOOo, "'top'", oooO0O0.Oooo0OO, oooO0O0.OoooO0);
                OooO0Oo("'start'", oooO0O0.OooOo0O, "'start'", oooO0O0.Oooo0o, oooO0O0.OoooO);
                OooO0Oo("'start'", oooO0O0.OooOo0, "'end'", oooO0O0.Oooo0o, oooO0O0.OoooO);
                OooO0Oo("'end'", oooO0O0.OooOo0o, "'start'", oooO0O0.Oooo0o0, oooO0O0.OoooO0O);
                OooO0Oo("'end'", oooO0O0.OooOo, "'end'", oooO0O0.Oooo0o0, oooO0O0.OoooO0O);
                OooO("'horizontalBias'", oooO0O0.OooOoO0, 0.5f);
                OooO("'verticalBias'", oooO0O0.OooOoO, 0.5f);
                OooO0OO(oooO0O0.OooOoo0, oooO0O0.OooOooO, oooO0O0.OooOoo);
                OooO0o(oooO0O0.Oooo00O, oooO0O0.OooO0o, oooO0O0.OooO0oO, oooO0O0.OooO0oo);
                OooOO0O("'dimensionRatio'", oooO0O0.OooOoOO);
                OooOO0("'barrierMargin'", oooO0O0.OoooooO);
                OooOO0("'type'", oooO0O0.Ooooooo);
                OooOO0O("'ReferenceId'", oooO0O0.ooOO);
                OooOOO0("'mBarrierAllowsGoneWidgets'", oooO0O0.o00o0O, true);
                OooOO0("'WrapBehavior'", oooO0O0.o00ooo);
                OooO0oo("'verticalWeight'", oooO0O0.o000oOoO);
                OooO0oo("'horizontalWeight'", oooO0O0.OoooOOO);
                OooOO0("'horizontalChainStyle'", oooO0O0.OoooOOo);
                OooOO0("'verticalChainStyle'", oooO0O0.OoooOo0);
                OooOO0("'barrierDirection'", oooO0O0.Oooooo);
                int[] iArr = oooO0O0.o0OoOo0;
                if (iArr != null) {
                    OooOOO("'ReferenceIds'", iArr);
                }
                this.OooO00o.write("}\n");
            }
            this.OooO00o.write("}\n");
        }

        public void OooO0oo(String str, float f) throws IOException {
            if (f == -1.0f) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(": " + f);
            this.OooO00o.write(",\n");
        }

        public void OooOO0(String str, int i) throws IOException {
            if (i == 0 || i == -1) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(":");
            this.OooO00o.write(", " + i);
            this.OooO00o.write(ShellUtils.COMMAND_LINE_END);
        }

        public void OooOO0O(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(":");
            this.OooO00o.write(", " + str2);
            this.OooO00o.write(ShellUtils.COMMAND_LINE_END);
        }

        public void OooOO0o(String str, boolean z) throws IOException {
            if (z) {
                this.OooO00o.write(OooOOOO + str);
                this.OooO00o.write(": " + z);
                this.OooO00o.write(",\n");
            }
        }

        public void OooOOO(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(": ");
            int i = 0;
            while (i < iArr.length) {
                Writer writer = this.OooO00o;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "[" : ", ");
                sb.append(OooO00o(iArr[i]));
                writer.write(sb.toString());
                i++;
            }
            this.OooO00o.write("],\n");
        }

        public void OooOOO0(String str, boolean z, boolean z2) throws IOException {
            if (z == z2) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(": " + z);
            this.OooO00o.write(",\n");
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0o$OooO0o0, reason: case insensitive filesystem */
    public static class C0215OooO0o0 {
        public static SparseIntArray OooOOOO = null;
        public static final int OooOOOo = 1;
        public static final int OooOOo = 3;
        public static final int OooOOo0 = 2;
        public static final int OooOOoo = 4;
        public static final int OooOo = 9;
        public static final int OooOo0 = 6;
        public static final int OooOo00 = 5;
        public static final int OooOo0O = 7;
        public static final int OooOo0o = 8;
        public static final int OooOoO = 11;
        public static final int OooOoO0 = 10;
        public static final int OooOoOO = 12;
        public boolean OooO00o = false;
        public float OooO0O0 = 0.0f;
        public float OooO0OO = 0.0f;
        public float OooO0Oo = 0.0f;
        public float OooO0o0 = 1.0f;
        public float OooO0o = 1.0f;
        public float OooO0oO = Float.NaN;
        public float OooO0oo = Float.NaN;
        public int OooO = -1;
        public float OooOO0 = 0.0f;
        public float OooOO0O = 0.0f;
        public float OooOO0o = 0.0f;
        public boolean OooOOO0 = false;
        public float OooOOO = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            OooOOOO = sparseIntArray;
            sparseIntArray.append(OooOO0O.OooO0OO.o0oooOoO, 1);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooo00, 2);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooo0, 3);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooOo0, 4);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooOo, 5);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooO, 6);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooOO0, 7);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooOO, 8);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooOOo, 9);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooo0O, 10);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooo0o, 11);
            OooOOOO.append(OooOO0O.OooO0OO.o0oooo, 12);
        }

        public void OooO00o(C0215OooO0o0 c0215OooO0o0) {
            this.OooO00o = c0215OooO0o0.OooO00o;
            this.OooO0O0 = c0215OooO0o0.OooO0O0;
            this.OooO0OO = c0215OooO0o0.OooO0OO;
            this.OooO0Oo = c0215OooO0o0.OooO0Oo;
            this.OooO0o0 = c0215OooO0o0.OooO0o0;
            this.OooO0o = c0215OooO0o0.OooO0o;
            this.OooO0oO = c0215OooO0o0.OooO0oO;
            this.OooO0oo = c0215OooO0o0.OooO0oo;
            this.OooO = c0215OooO0o0.OooO;
            this.OooOO0 = c0215OooO0o0.OooOO0;
            this.OooOO0O = c0215OooO0o0.OooOO0O;
            this.OooOO0o = c0215OooO0o0.OooOO0o;
            this.OooOOO0 = c0215OooO0o0.OooOOO0;
            this.OooOOO = c0215OooO0o0.OooOOO;
        }

        public void OooO0O0(Context context, AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o0oooO0O);
            this.OooO00o = true;
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                switch (OooOOOO.get(index)) {
                    case 1:
                        this.OooO0O0 = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0O0);
                        break;
                    case 2:
                        this.OooO0OO = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0OO);
                        break;
                    case 3:
                        this.OooO0Oo = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0Oo);
                        break;
                    case 4:
                        this.OooO0o0 = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0o0);
                        break;
                    case 5:
                        this.OooO0o = typedArrayObtainStyledAttributes.getFloat(index, this.OooO0o);
                        break;
                    case 6:
                        this.OooO0oO = typedArrayObtainStyledAttributes.getDimension(index, this.OooO0oO);
                        break;
                    case 7:
                        this.OooO0oo = typedArrayObtainStyledAttributes.getDimension(index, this.OooO0oo);
                        break;
                    case 8:
                        this.OooOO0 = typedArrayObtainStyledAttributes.getDimension(index, this.OooOO0);
                        break;
                    case 9:
                        this.OooOO0O = typedArrayObtainStyledAttributes.getDimension(index, this.OooOO0O);
                        break;
                    case 10:
                        this.OooOO0o = typedArrayObtainStyledAttributes.getDimension(index, this.OooOO0o);
                        break;
                    case 11:
                        this.OooOOO0 = true;
                        this.OooOOO = typedArrayObtainStyledAttributes.getDimension(index, this.OooOOO);
                        break;
                    case 12:
                        this.OooO = OooO0o.oo0o0Oo(typedArrayObtainStyledAttributes, index, this.OooO);
                        break;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.OooO0o$OooO0oO, reason: case insensitive filesystem */
    public class C0216OooO0oO {
        public static final String OooOOOO = "\n       ";
        public Writer OooO00o;
        public ConstraintLayout OooO0O0;
        public Context OooO0OO;
        public int OooO0Oo;
        public int OooO0o0 = 0;
        public final String OooO0o = "'left'";
        public final String OooO0oO = "'right'";
        public final String OooO0oo = "'baseline'";
        public final String OooO = "'bottom'";
        public final String OooOO0 = "'top'";
        public final String OooOO0O = "'start'";
        public final String OooOO0o = "'end'";
        public HashMap<Integer, String> OooOOO0 = new HashMap<>();

        public C0216OooO0oO(Writer writer, ConstraintLayout constraintLayout, int i) throws IOException {
            this.OooO00o = writer;
            this.OooO0O0 = constraintLayout;
            this.OooO0OO = constraintLayout.getContext();
            this.OooO0Oo = i;
        }

        public void OooO() throws IOException {
            this.OooO00o.write("\n<ConstraintSet>\n");
            for (Integer num : OooO0o.this.OooO0oo.keySet()) {
                OooO00o oooO00o = (OooO00o) OooO0o.this.OooO0oo.get(num);
                String strOooO00o = OooO00o(num.intValue());
                this.OooO00o.write("  <Constraint");
                this.OooO00o.write("\n       android:id=\"" + strOooO00o + "\"");
                OooO0O0 oooO0O0 = oooO00o.OooO0o0;
                OooO0OO("android:layout_width", oooO0O0.OooO0Oo, -5);
                OooO0OO("android:layout_height", oooO0O0.OooO0o0, -5);
                OooOO0("app:layout_constraintGuide_begin", (float) oooO0O0.OooO0o, -1.0f);
                OooOO0("app:layout_constraintGuide_end", oooO0O0.OooO0oO, -1.0f);
                OooOO0("app:layout_constraintGuide_percent", oooO0O0.OooO0oo, -1.0f);
                OooOO0("app:layout_constraintHorizontal_bias", oooO0O0.OooOoO0, 0.5f);
                OooOO0("app:layout_constraintVertical_bias", oooO0O0.OooOoO, 0.5f);
                OooOOO0("app:layout_constraintDimensionRatio", oooO0O0.OooOoOO, null);
                OooOOOO("app:layout_constraintCircle", oooO0O0.OooOoo0);
                OooOO0("app:layout_constraintCircleRadius", oooO0O0.OooOoo, 0.0f);
                OooOO0("app:layout_constraintCircleAngle", oooO0O0.OooOooO, 0.0f);
                OooOO0("android:orientation", oooO0O0.Oooo00O, -1.0f);
                OooOO0("app:layout_constraintVertical_weight", oooO0O0.o000oOoO, -1.0f);
                OooOO0("app:layout_constraintHorizontal_weight", oooO0O0.OoooOOO, -1.0f);
                OooOO0("app:layout_constraintHorizontal_chainStyle", oooO0O0.OoooOOo, 0.0f);
                OooOO0("app:layout_constraintVertical_chainStyle", oooO0O0.OoooOo0, 0.0f);
                OooOO0("app:barrierDirection", oooO0O0.Oooooo, -1.0f);
                OooOO0("app:barrierMargin", oooO0O0.OoooooO, 0.0f);
                OooO0oO("app:layout_marginLeft", oooO0O0.Oooo00o, 0);
                OooO0oO("app:layout_goneMarginLeft", oooO0O0.Oooo0oo, Integer.MIN_VALUE);
                OooO0oO("app:layout_marginRight", oooO0O0.Oooo0, 0);
                OooO0oO("app:layout_goneMarginRight", oooO0O0.OoooO00, Integer.MIN_VALUE);
                OooO0oO("app:layout_marginStart", oooO0O0.Oooo0o, 0);
                OooO0oO("app:layout_goneMarginStart", oooO0O0.OoooO, Integer.MIN_VALUE);
                OooO0oO("app:layout_marginEnd", oooO0O0.Oooo0o0, 0);
                OooO0oO("app:layout_goneMarginEnd", oooO0O0.OoooO0O, Integer.MIN_VALUE);
                OooO0oO("app:layout_marginTop", oooO0O0.Oooo0O0, 0);
                OooO0oO("app:layout_goneMarginTop", oooO0O0.Oooo, Integer.MIN_VALUE);
                OooO0oO("app:layout_marginBottom", oooO0O0.Oooo0OO, 0);
                OooO0oO("app:layout_goneMarginBottom", oooO0O0.OoooO0, Integer.MIN_VALUE);
                OooO0oO("app:goneBaselineMargin", oooO0O0.OoooOO0, Integer.MIN_VALUE);
                OooO0oO("app:baselineMargin", oooO0O0.Oooo0oO, 0);
                OooO0Oo("app:layout_constrainedWidth", oooO0O0.o00Oo0, false);
                OooO0Oo("app:layout_constrainedHeight", oooO0O0.o00Ooo, false);
                OooO0Oo("app:barrierAllowsGoneWidgets", oooO0O0.o00o0O, true);
                OooOO0("app:layout_wrapBehaviorInParent", oooO0O0.o00ooo, 0.0f);
                OooOOOO("app:baselineToBaseline", oooO0O0.OooOOo);
                OooOOOO("app:baselineToBottom", oooO0O0.OooOo00);
                OooOOOO("app:baselineToTop", oooO0O0.OooOOoo);
                OooOOOO("app:layout_constraintBottom_toBottomOf", oooO0O0.OooOOo0);
                OooOOOO("app:layout_constraintBottom_toTopOf", oooO0O0.OooOOOo);
                OooOOOO("app:layout_constraintEnd_toEndOf", oooO0O0.OooOo);
                OooOOOO("app:layout_constraintEnd_toStartOf", oooO0O0.OooOo0o);
                OooOOOO("app:layout_constraintLeft_toLeftOf", oooO0O0.OooOO0);
                OooOOOO("app:layout_constraintLeft_toRightOf", oooO0O0.OooOO0O);
                OooOOOO("app:layout_constraintRight_toLeftOf", oooO0O0.OooOO0o);
                OooOOOO("app:layout_constraintRight_toRightOf", oooO0O0.OooOOO0);
                OooOOOO("app:layout_constraintStart_toEndOf", oooO0O0.OooOo0);
                OooOOOO("app:layout_constraintStart_toStartOf", oooO0O0.OooOo0O);
                OooOOOO("app:layout_constraintTop_toBottomOf", oooO0O0.OooOOOO);
                OooOOOO("app:layout_constraintTop_toTopOf", oooO0O0.OooOOO);
                String[] strArr = {"spread", "wrap", "percent"};
                OooO0oo("app:layout_constraintHeight_default", oooO0O0.OoooOoo, strArr, 0);
                OooOO0("app:layout_constraintHeight_percent", oooO0O0.Oooooo0, 1.0f);
                OooO0oO("app:layout_constraintHeight_min", oooO0O0.OooooOO, 0);
                OooO0oO("app:layout_constraintHeight_max", oooO0O0.Ooooo0o, 0);
                OooO0Oo("android:layout_constrainedHeight", oooO0O0.o00Ooo, false);
                OooO0oo("app:layout_constraintWidth_default", oooO0O0.OoooOoO, strArr, 0);
                OooOO0("app:layout_constraintWidth_percent", oooO0O0.OooooOo, 1.0f);
                OooO0oO("app:layout_constraintWidth_min", oooO0O0.OooooO0, 0);
                OooO0oO("app:layout_constraintWidth_max", oooO0O0.Ooooo00, 0);
                OooO0Oo("android:layout_constrainedWidth", oooO0O0.o00Oo0, false);
                OooOO0("app:layout_constraintVertical_weight", oooO0O0.o000oOoO, -1.0f);
                OooOO0("app:layout_constraintHorizontal_weight", oooO0O0.OoooOOO, -1.0f);
                OooOO0O("app:layout_constraintHorizontal_chainStyle", oooO0O0.OoooOOo);
                OooOO0O("app:layout_constraintVertical_chainStyle", oooO0O0.OoooOo0);
                OooO0oo("app:barrierDirection", oooO0O0.Oooooo, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
                OooOOO0("app:layout_constraintTag", oooO0O0.o00O0O, null);
                int[] iArr = oooO0O0.o0OoOo0;
                if (iArr != null) {
                    OooOOO("'ReferenceIds'", iArr);
                }
                this.OooO00o.write(" />\n");
            }
            this.OooO00o.write("</ConstraintSet>\n");
        }

        public String OooO00o(int i) {
            if (this.OooOOO0.containsKey(Integer.valueOf(i))) {
                return "@+id/" + this.OooOOO0.get(Integer.valueOf(i)) + "";
            }
            if (i == 0) {
                return OooO0o.o000o00o;
            }
            String strOooO0O0 = OooO0O0(i);
            this.OooOOO0.put(Integer.valueOf(i), strOooO0O0);
            return "@+id/" + strOooO0O0 + "";
        }

        public String OooO0O0(int i) {
            try {
                if (i != -1) {
                    return this.OooO0OO.getResources().getResourceEntryName(i);
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C3819oOoO0oo.OooO00o);
                int i2 = this.OooO0o0 + 1;
                this.OooO0o0 = i2;
                sb.append(i2);
                return sb.toString();
            } catch (Exception unused) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(C3819oOoO0oo.OooO00o);
                int i3 = this.OooO0o0 + 1;
                this.OooO0o0 = i3;
                sb2.append(i3);
                return sb2.toString();
            }
        }

        public final void OooO0OO(String str, int i, int i2) throws IOException {
            Writer writer;
            StringBuilder sb;
            String str2;
            if (i != i2) {
                if (i == -2) {
                    writer = this.OooO00o;
                    sb = new StringBuilder();
                    sb.append(OooOOOO);
                    sb.append(str);
                    str2 = "=\"wrap_content\"";
                } else {
                    if (i != -1) {
                        this.OooO00o.write(OooOOOO + str + "=\"" + i + "dp\"");
                        return;
                    }
                    writer = this.OooO00o;
                    sb = new StringBuilder();
                    sb.append(OooOOOO);
                    sb.append(str);
                    str2 = "=\"match_parent\"";
                }
                sb.append(str2);
                writer.write(sb.toString());
            }
        }

        public final void OooO0Oo(String str, boolean z, boolean z2) throws IOException {
            if (z != z2) {
                this.OooO00o.write(OooOOOO + str + "=\"" + z + "dp\"");
            }
        }

        public void OooO0o(String str, int i, String str2, int i2, int i3) throws IOException {
            if (i == -1) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(":[");
            this.OooO00o.write(OooO00o(i));
            this.OooO00o.write(" , ");
            this.OooO00o.write(str2);
            if (i2 != 0) {
                this.OooO00o.write(" , " + i2);
            }
            this.OooO00o.write("],\n");
        }

        public void OooO0o0(int i, float f, int i2) throws IOException {
            if (i == -1) {
                return;
            }
            this.OooO00o.write("circle");
            this.OooO00o.write(":[");
            this.OooO00o.write(OooO00o(i));
            this.OooO00o.write(", " + f);
            this.OooO00o.write(i2 + "]");
        }

        public final void OooO0oO(String str, int i, int i2) throws IOException {
            if (i != i2) {
                this.OooO00o.write(OooOOOO + str + "=\"" + i + "dp\"");
            }
        }

        public final void OooO0oo(String str, int i, String[] strArr, int i2) throws IOException {
            if (i != i2) {
                this.OooO00o.write(OooOOOO + str + "=\"" + strArr[i] + "\"");
            }
        }

        public void OooOO0(String str, float f, float f2) throws IOException {
            if (f == f2) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write("=\"" + f + "\"");
        }

        public void OooOO0O(String str, int i) throws IOException {
            if (i == 0 || i == -1) {
                return;
            }
            this.OooO00o.write(OooOOOO + str + "=\"" + i + "\"\n");
        }

        public void OooOO0o(String str, String str2) throws IOException {
            if (str2 == null) {
                return;
            }
            this.OooO00o.write(str);
            this.OooO00o.write(":");
            this.OooO00o.write(", " + str2);
            this.OooO00o.write(ShellUtils.COMMAND_LINE_END);
        }

        public void OooOOO(String str, int[] iArr) throws IOException {
            if (iArr == null) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write(":");
            int i = 0;
            while (i < iArr.length) {
                Writer writer = this.OooO00o;
                StringBuilder sb = new StringBuilder();
                sb.append(i == 0 ? "[" : ", ");
                sb.append(OooO00o(iArr[i]));
                writer.write(sb.toString());
                i++;
            }
            this.OooO00o.write("],\n");
        }

        public void OooOOO0(String str, String str2, String str3) throws IOException {
            if (str2 == null || str2.equals(str3)) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write("=\"" + str2 + "\"");
        }

        public void OooOOOO(String str, int i) throws IOException {
            if (i == -1) {
                return;
            }
            this.OooO00o.write(OooOOOO + str);
            this.OooO00o.write("=\"" + OooO00o(i) + "\"");
        }
    }

    static {
        OoooOOo.append(OooOO0O.OooO0OO.o0000oo, 25);
        OoooOOo.append(OooOO0O.OooO0OO.o0000oO, 26);
        OoooOOo.append(OooOO0O.OooO0OO.o0000O0O, 29);
        OoooOOo.append(OooOO0O.OooO0OO.o000OO, 30);
        OoooOOo.append(OooOO0O.OooO0OO.o0000Oo0, 36);
        OoooOOo.append(OooOO0O.OooO0OO.o0000OOo, 35);
        OoooOOo.append(OooOO0O.OooO0OO.o0Oo0oo, 4);
        OoooOOo.append(OooOO0O.OooO0OO.o0OOO0o, 3);
        OoooOOo.append(OooOO0O.OooO0OO.o00oO0O, 1);
        OoooOOo.append(OooOO0O.OooO0OO.o0ooOOo, 91);
        OoooOOo.append(OooOO0O.OooO0OO.o0ooOO0, 92);
        OoooOOo.append(OooOO0O.OooO0OO.o0000oOo, 6);
        OoooOOo.append(OooOO0O.OooO0OO.o0000oo0, 7);
        OoooOOo.append(OooOO0O.OooO0OO.o000000o, 17);
        OoooOOo.append(OooOO0O.OooO0OO.o00000, 18);
        OoooOOo.append(OooOO0O.OooO0OO.o00000O0, 19);
        OoooOOo.append(OooOO0O.OooO0OO.o00o0O, 99);
        OoooOOo.append(OooOO0O.OooO0OO.OooOOO, 27);
        OoooOOo.append(OooOO0O.OooO0OO.o0000O, 32);
        OoooOOo.append(OooOO0O.OooO0OO.o0000OO0, 33);
        OoooOOo.append(OooOO0O.OooO0OO.o000000O, 10);
        OoooOOo.append(OooOO0O.OooO0OO.o000000, 9);
        OoooOOo.append(OooOO0O.OooO0OO.o000OoO, 13);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0O, 16);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0o, 14);
        OoooOOo.append(OooOO0O.OooO0OO.o000, 11);
        OoooOOo.append(OooOO0O.OooO0OO.o000Ooo, 15);
        OoooOOo.append(OooOO0O.OooO0OO.o000O000, 12);
        OoooOOo.append(OooOO0O.OooO0OO.o0000o0, 40);
        OoooOOo.append(OooOO0O.OooO0OO.o0000, 39);
        OoooOOo.append(OooOO0O.OooO0OO.o00000oo, 41);
        OoooOOo.append(OooOO0O.OooO0OO.o0000OoO, 42);
        OoooOOo.append(OooOO0O.OooO0OO.o00000oO, 20);
        OoooOOo.append(OooOO0O.OooO0OO.o0000Oo, 37);
        OoooOOo.append(OooOO0O.OooO0OO.o000OOo, 5);
        OoooOOo.append(OooOO0O.OooO0OO.o0000O00, 87);
        OoooOOo.append(OooOO0O.OooO0OO.o0000OOO, 87);
        OoooOOo.append(OooOO0O.OooO0OO.o0000O0, 87);
        OoooOOo.append(OooOO0O.OooO0OO.o0ooOoO, 87);
        OoooOOo.append(OooOO0O.OooO0OO.o00oO0o, 87);
        OoooOOo.append(OooOO0O.OooO0OO.OooOOoo, 24);
        OoooOOo.append(OooOO0O.OooO0OO.OooOo0, 28);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo0OO, 31);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo0o0, 8);
        OoooOOo.append(OooOO0O.OooO0OO.OooOo00, 34);
        OoooOOo.append(OooOO0O.OooO0OO.OooOo0O, 2);
        OoooOOo.append(OooOO0O.OooO0OO.OooOOo0, 23);
        OoooOOo.append(OooOO0O.OooO0OO.OooOOo, 21);
        OoooOOo.append(OooOO0O.OooO0OO.o0000o0O, 95);
        OoooOOo.append(OooOO0O.OooO0OO.o00000O, 96);
        OoooOOo.append(OooOO0O.OooO0OO.OooOOOo, 22);
        OoooOOo.append(OooOO0O.OooO0OO.OooOoOO, 43);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo0oO, 44);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo0, 45);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo0O0, 46);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo00o, 60);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo000, 47);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo00O, 48);
        OoooOOo.append(OooOO0O.OooO0OO.OooOoo0, 49);
        OoooOOo.append(OooOO0O.OooO0OO.OooOoo, 50);
        OoooOOo.append(OooOO0O.OooO0OO.OooOooO, 51);
        OoooOOo.append(OooOO0O.OooO0OO.OooOooo, 52);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo0o, 53);
        OoooOOo.append(OooOO0O.OooO0OO.o0000o0o, 54);
        OoooOOo.append(OooOO0O.OooO0OO.o00000OO, 55);
        OoooOOo.append(OooOO0O.OooO0OO.o0000o, 56);
        OoooOOo.append(OooOO0O.OooO0OO.o00000Oo, 57);
        OoooOOo.append(OooOO0O.OooO0OO.o0000oO0, 58);
        OoooOOo.append(OooOO0O.OooO0OO.o00000o0, 59);
        OoooOOo.append(OooOO0O.OooO0OO.o0OO00O, 61);
        OoooOOo.append(OooOO0O.OooO0OO.o0O0O00, 62);
        OoooOOo.append(OooOO0O.OooO0OO.oo0o0Oo, 63);
        OoooOOo.append(OooOO0O.OooO0OO.Oooo, 64);
        OoooOOo.append(OooOO0O.OooO0OO.o000OO00, 65);
        OoooOOo.append(OooOO0O.OooO0OO.OoooOOO, 66);
        OoooOOo.append(OooOO0O.OooO0OO.o0OoO0o, 67);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0, 79);
        OoooOOo.append(OooOO0O.OooO0OO.OooOOOO, 38);
        OoooOOo.append(OooOO0O.OooO0OO.o000O00O, 68);
        OoooOOo.append(OooOO0O.OooO0OO.o0000oOO, 69);
        OoooOOo.append(OooOO0O.OooO0OO.o0000Ooo, 70);
        OoooOOo.append(OooOO0O.OooO0OO.o000O00, 97);
        OoooOOo.append(OooOO0O.OooO0OO.OoooO, 71);
        OoooOOo.append(OooOO0O.OooO0OO.OoooO0, 72);
        OoooOOo.append(OooOO0O.OooO0OO.OoooO0O, 73);
        OoooOOo.append(OooOO0O.OooO0OO.OoooOO0, 74);
        OoooOOo.append(OooOO0O.OooO0OO.OoooO00, 75);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0Oo, 76);
        OoooOOo.append(OooOO0O.OooO0OO.o0000OO, 77);
        OoooOOo.append(OooOO0O.OooO0OO.o000OO0o, 78);
        OoooOOo.append(OooOO0O.OooO0OO.oo000o, 80);
        OoooOOo.append(OooOO0O.OooO0OO.o00ooo, 81);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0O0, 82);
        OoooOOo.append(OooOO0O.OooO0OO.o000O, 83);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0oo, 84);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0oO, 85);
        OoooOOo.append(OooOO0O.OooO0OO.o000O0o0, 86);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0Oo, 6);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0Oo, 7);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoO, 27);
        OoooOo0.append(OooOO0O.OooO0OO.o0O0o, 13);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooO0, 16);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo, 14);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0o, 11);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooO00, 15);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0oO, 12);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOoo0, 40);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOooO, 39);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOo00, 41);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOoOo, 42);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOOoO, 20);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOoOO, 37);
        OoooOo0.append(OooOO0O.OooO0OO.o00oO0, 5);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOo0O, 87);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOoO, 87);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOo0o, 87);
        OoooOo0.append(OooOO0O.OooO0OO.o00oO00O, 87);
        OoooOo0.append(OooOO0O.OooO0OO.o00oO000, 87);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOo0, 24);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOoo, 28);
        OoooOo0.append(OooOO0O.OooO0OO.oo00oO, 31);
        OoooOo0.append(OooOO0O.OooO0OO.o00o00, 8);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOo, 34);
        OoooOo0.append(OooOO0O.OooO0OO.o00Ooo00, 2);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOOO, 23);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOOo, 21);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOooo, 95);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOO, 96);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOO, 22);
        OoooOo0.append(OooOO0O.OooO0OO.o00OooO, 43);
        OoooOo0.append(OooOO0O.OooO0OO.o00o00Oo, 44);
        OoooOo0.append(OooOO0O.OooO0OO.o00o000O, 45);
        OoooOo0.append(OooOO0O.OooO0OO.o00o000o, 46);
        OoooOo0.append(OooOO0O.OooO0OO.o00o000, 60);
        OoooOo0.append(OooOO0O.OooO0OO.o00Ooooo, 47);
        OoooOo0.append(OooOO0O.OooO0OO.o00o0000, 48);
        OoooOo0.append(OooOO0O.OooO0OO.o00OooOO, 49);
        OoooOo0.append(OooOO0O.OooO0OO.o00OooOo, 50);
        OoooOo0.append(OooOO0O.OooO0OO.o0O00o0, 51);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoooO, 52);
        OoooOo0.append(OooOO0O.OooO0OO.o00o00O0, 53);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo00O, 54);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOOO0, 55);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0, 56);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOOOO, 57);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0OO, 58);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOOOo, 59);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOo, 62);
        OoooOo0.append(OooOO0O.OooO0OO.o00oO00o, 63);
        OoooOo0.append(OooOO0O.OooO0OO.o00o00o, 64);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooo0O, 65);
        OoooOo0.append(OooOO0O.OooO0OO.o00o0O0O, 66);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooo0o, 67);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooOO0, 79);
        OoooOo0.append(OooOO0O.OooO0OO.o00OoOO0, 38);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooOO, 98);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooO, 68);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo0O0, 69);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOOo0, 70);
        OoooOo0.append(OooOO0O.OooO0OO.o00o0O00, 71);
        OoooOo0.append(OooOO0O.OooO0OO.o00o00oo, 72);
        OoooOo0.append(OooOO0O.OooO0OO.o00o0, 73);
        OoooOo0.append(OooOO0O.OooO0OO.o00o0O0, 74);
        OoooOo0.append(OooOO0O.OooO0OO.o00o00oO, 75);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooOOo, 76);
        OoooOo0.append(OooOO0O.OooO0OO.o00oOoO0, 77);
        OoooOo0.append(OooOO0O.OooO0OO.o00oooO, 78);
        OoooOo0.append(OooOO0O.OooO0OO.o00oo000, 80);
        OoooOo0.append(OooOO0O.OooO0OO.o00o, 81);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooOo, 82);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooo0, 83);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooo00, 84);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooOoo, 85);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooOoO, 86);
        OoooOo0.append(OooOO0O.OooO0OO.o00ooO0o, 97);
    }

    public static OooO00o OooOo0o(Context context, XmlPullParser xmlPullParser) {
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        OooO00o oooO00o = new OooO00o();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSetAsAttributeSet, OooOO0O.OooO0OO.o00OoO0o);
        o00000Oo(oooO00o, typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
        return oooO00o;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0031  */
    /* JADX WARN: Code duplicated, block: B:23:0x0035  */
    /* JADX WARN: Code duplicated, block: B:24:0x003a  */
    /* JADX WARN: Code duplicated, block: B:25:0x003f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static void o000000(Object obj, TypedArray typedArray, int i, int i2) {
        int dimensionPixelSize;
        boolean z;
        OooO00o.C0008OooO00o c0008OooO00o;
        int i3;
        OooO0O0 oooO0O0;
        ConstraintLayout.OooO0O0 oooO0O1;
        if (obj == null) {
            return;
        }
        int i4 = typedArray.peekValue(i).type;
        if (i4 == 3) {
            o000000O(obj, typedArray.getString(i), i2);
            return;
        }
        int i5 = 0;
        if (i4 != 5) {
            dimensionPixelSize = typedArray.getInt(i, 0);
            if (dimensionPixelSize != -4) {
                if (dimensionPixelSize != -3 && (dimensionPixelSize == -2 || dimensionPixelSize == -1)) {
                }
                z = false;
            } else {
                z = true;
                i5 = -2;
            }
            if (obj instanceof ConstraintLayout.OooO0O0) {
                oooO0O1 = (ConstraintLayout.OooO0O0) obj;
                if (i2 == 0) {
                    ((ViewGroup.MarginLayoutParams) oooO0O1).width = i5;
                    oooO0O1.OoooOoo = z;
                    return;
                } else {
                    ((ViewGroup.MarginLayoutParams) oooO0O1).height = i5;
                    oooO0O1.Ooooo00 = z;
                    return;
                }
            }
            if (obj instanceof OooO0O0) {
                oooO0O0 = (OooO0O0) obj;
                if (i2 == 0) {
                    oooO0O0.OooO0Oo = i5;
                    oooO0O0.o00Oo0 = z;
                    return;
                } else {
                    oooO0O0.OooO0o0 = i5;
                    oooO0O0.o00Ooo = z;
                    return;
                }
            }
            if (obj instanceof OooO00o.C0008OooO00o) {
                c0008OooO00o = (OooO00o.C0008OooO00o) obj;
                if (i2 == 0) {
                    c0008OooO00o.OooO0O0(23, i5);
                    i3 = 80;
                } else {
                    c0008OooO00o.OooO0O0(21, i5);
                    i3 = 81;
                }
                c0008OooO00o.OooO0Oo(i3, z);
            }
        }
        dimensionPixelSize = typedArray.getDimensionPixelSize(i, 0);
        i5 = dimensionPixelSize;
        z = false;
        if (obj instanceof ConstraintLayout.OooO0O0) {
            oooO0O1 = (ConstraintLayout.OooO0O0) obj;
            if (i2 == 0) {
                ((ViewGroup.MarginLayoutParams) oooO0O1).width = i5;
                oooO0O1.OoooOoo = z;
                return;
            } else {
                ((ViewGroup.MarginLayoutParams) oooO0O1).height = i5;
                oooO0O1.Ooooo00 = z;
                return;
            }
        }
        if (obj instanceof OooO0O0) {
            oooO0O0 = (OooO0O0) obj;
            if (i2 == 0) {
                oooO0O0.OooO0Oo = i5;
                oooO0O0.o00Oo0 = z;
                return;
            } else {
                oooO0O0.OooO0o0 = i5;
                oooO0O0.o00Ooo = z;
                return;
            }
        }
        if (obj instanceof OooO00o.C0008OooO00o) {
            c0008OooO00o = (OooO00o.C0008OooO00o) obj;
            if (i2 == 0) {
                c0008OooO00o.OooO0O0(23, i5);
                i3 = 80;
            } else {
                c0008OooO00o.OooO0O0(21, i5);
                i3 = 81;
            }
            c0008OooO00o.OooO0Oo(i3, z);
        }
    }

    public static void o000000O(Object obj, String str, int i) {
        int i2;
        int i3;
        if (str == null) {
            return;
        }
        int iIndexOf = str.indexOf(61);
        int length = str.length();
        if (iIndexOf <= 0 || iIndexOf >= length - 1) {
            return;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() > 0) {
            String strTrim = strSubstring.trim();
            String strTrim2 = strSubstring2.trim();
            if (o000o00O.equalsIgnoreCase(strTrim)) {
                if (obj instanceof ConstraintLayout.OooO0O0) {
                    ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) obj;
                    if (i == 0) {
                        ((ViewGroup.MarginLayoutParams) oooO0O0).width = 0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) oooO0O0).height = 0;
                    }
                    o000000o(oooO0O0, strTrim2);
                    return;
                }
                if (obj instanceof OooO0O0) {
                    ((OooO0O0) obj).OooOoOO = strTrim2;
                    return;
                } else {
                    if (obj instanceof OooO00o.C0008OooO00o) {
                        ((OooO00o.C0008OooO00o) obj).OooO0OO(5, strTrim2);
                        return;
                    }
                    return;
                }
            }
            try {
                if ("weight".equalsIgnoreCase(strTrim)) {
                    float f = Float.parseFloat(strTrim2);
                    if (obj instanceof ConstraintLayout.OooO0O0) {
                        ConstraintLayout.OooO0O0 oooO0O1 = (ConstraintLayout.OooO0O0) obj;
                        if (i == 0) {
                            ((ViewGroup.MarginLayoutParams) oooO0O1).width = 0;
                            oooO0O1.Oooo0o0 = f;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) oooO0O1).height = 0;
                            oooO0O1.Oooo0o = f;
                            return;
                        }
                    }
                    if (obj instanceof OooO0O0) {
                        OooO0O0 oooO0O2 = (OooO0O0) obj;
                        if (i == 0) {
                            oooO0O2.OooO0Oo = 0;
                            oooO0O2.OoooOOO = f;
                            return;
                        } else {
                            oooO0O2.OooO0o0 = 0;
                            oooO0O2.o000oOoO = f;
                            return;
                        }
                    }
                    if (obj instanceof OooO00o.C0008OooO00o) {
                        OooO00o.C0008OooO00o c0008OooO00o = (OooO00o.C0008OooO00o) obj;
                        if (i == 0) {
                            c0008OooO00o.OooO0O0(23, 0);
                            i3 = 39;
                        } else {
                            c0008OooO00o.OooO0O0(21, 0);
                            i3 = 40;
                        }
                        c0008OooO00o.OooO00o(i3, f);
                        return;
                    }
                    return;
                }
                if (o000o00o.equalsIgnoreCase(strTrim)) {
                    float fMax = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(strTrim2)));
                    if (obj instanceof ConstraintLayout.OooO0O0) {
                        ConstraintLayout.OooO0O0 oooO0O3 = (ConstraintLayout.OooO0O0) obj;
                        if (i == 0) {
                            ((ViewGroup.MarginLayoutParams) oooO0O3).width = 0;
                            oooO0O3.o000oOoO = fMax;
                            oooO0O3.Oooo = 2;
                            return;
                        } else {
                            ((ViewGroup.MarginLayoutParams) oooO0O3).height = 0;
                            oooO0O3.OoooOOO = fMax;
                            oooO0O3.OoooO00 = 2;
                            return;
                        }
                    }
                    if (obj instanceof OooO0O0) {
                        OooO0O0 oooO0O4 = (OooO0O0) obj;
                        if (i == 0) {
                            oooO0O4.OooO0Oo = 0;
                            oooO0O4.OooooOo = fMax;
                            oooO0O4.OoooOoO = 2;
                            return;
                        } else {
                            oooO0O4.OooO0o0 = 0;
                            oooO0O4.Oooooo0 = fMax;
                            oooO0O4.OoooOoo = 2;
                            return;
                        }
                    }
                    if (obj instanceof OooO00o.C0008OooO00o) {
                        OooO00o.C0008OooO00o c0008OooO00o2 = (OooO00o.C0008OooO00o) obj;
                        if (i == 0) {
                            c0008OooO00o2.OooO0O0(23, 0);
                            i2 = 54;
                        } else {
                            c0008OooO00o2.OooO0O0(21, 0);
                            i2 = 55;
                        }
                        c0008OooO00o2.OooO0O0(i2, 2);
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static void o000000o(ConstraintLayout.OooO0O0 oooO0O0, String str) {
        float fAbs = Float.NaN;
        int i = -1;
        if (str != null) {
            int length = str.length();
            int iIndexOf = str.indexOf(44);
            int i2 = 0;
            if (iIndexOf > 0 && iIndexOf < length - 1) {
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.equalsIgnoreCase(C3854oOoOOo0o.o00o0o00)) {
                    i = 0;
                } else if (strSubstring.equalsIgnoreCase("H")) {
                    i = 1;
                }
                i2 = iIndexOf + 1;
            }
            int iIndexOf2 = str.indexOf(58);
            try {
                if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                    String strSubstring2 = str.substring(i2);
                    if (strSubstring2.length() > 0) {
                        fAbs = Float.parseFloat(strSubstring2);
                    }
                } else {
                    String strSubstring3 = str.substring(i2, iIndexOf2);
                    String strSubstring4 = str.substring(iIndexOf2 + 1);
                    if (strSubstring3.length() > 0 && strSubstring4.length() > 0) {
                        float f = Float.parseFloat(strSubstring3);
                        float f2 = Float.parseFloat(strSubstring4);
                        if (f > 0.0f && f2 > 0.0f) {
                            fAbs = i == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                        }
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        oooO0O0.Oooo0 = str;
        oooO0O0.Oooo0O0 = fAbs;
        oooO0O0.Oooo0OO = i;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x006f  */
    public static void o00000Oo(OooO00o oooO00o, TypedArray typedArray) {
        int dimensionPixelSize;
        int i;
        int i2;
        float dimension;
        int i3;
        boolean z;
        int i4;
        OooO0OO oooO0OO;
        StringBuilder sb;
        String str;
        int indexCount = typedArray.getIndexCount();
        OooO00o.C0008OooO00o c0008OooO00o = new OooO00o.C0008OooO00o();
        oooO00o.OooO0oo = c0008OooO00o;
        oooO00o.OooO0Oo.OooO00o = false;
        oooO00o.OooO0o0.OooO0O0 = false;
        oooO00o.OooO0OO.OooO00o = false;
        oooO00o.OooO0o.OooO00o = false;
        for (int i5 = 0; i5 < indexCount; i5++) {
            int index = typedArray.getIndex(i5);
            switch (OoooOo0.get(index)) {
                case 2:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0OO);
                    i = 2;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 3:
                case 4:
                case 9:
                case 10:
                case 25:
                case 26:
                case 29:
                case 30:
                case 32:
                case 33:
                case 35:
                case 36:
                case 61:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                default:
                    sb = new StringBuilder();
                    str = "Unknown attribute 0x";
                    sb.append(str);
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(OoooOOo.get(index));
                    break;
                case 5:
                    i2 = 5;
                    c0008OooO00o.OooO0OO(i2, typedArray.getString(index));
                    break;
                case 6:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, oooO00o.OooO0o0.OooOooo);
                    i = 6;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 7:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, oooO00o.OooO0o0.Oooo000);
                    i = 7;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 8:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0o0);
                    i = 8;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 11:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OoooO0);
                    i = 11;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 12:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OoooO0O);
                    i = 12;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 13:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0oo);
                    i = 13;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 14:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OoooO00);
                    i = 14;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 15:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OoooO);
                    i = 15;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 16:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo);
                    i = 16;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 17:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, oooO00o.OooO0o0.OooO0o);
                    i = 17;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 18:
                    dimensionPixelSize = typedArray.getDimensionPixelOffset(index, oooO00o.OooO0o0.OooO0oO);
                    i = 18;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 19:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o0.OooO0oo);
                    i3 = 19;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 20:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o0.OooOoO0);
                    i3 = 20;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 21:
                    dimensionPixelSize = typedArray.getLayoutDimension(index, oooO00o.OooO0o0.OooO0o0);
                    i = 21;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 22:
                    dimensionPixelSize = o000oOoO[typedArray.getInt(index, oooO00o.OooO0OO.OooO0O0)];
                    i = 22;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 23:
                    dimensionPixelSize = typedArray.getLayoutDimension(index, oooO00o.OooO0o0.OooO0Oo);
                    i = 23;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 24:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo00o);
                    i = 24;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 27:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.Oooo00O);
                    i = 27;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 28:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0);
                    i = 28;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 31:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0o);
                    i = 31;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 34:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0O0);
                    i = 34;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 37:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o0.OooOoO);
                    i3 = 37;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 38:
                    dimensionPixelSize = typedArray.getResourceId(index, oooO00o.OooO00o);
                    oooO00o.OooO00o = dimensionPixelSize;
                    i = 38;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 39:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o0.OoooOOO);
                    i3 = 39;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 40:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o0.o000oOoO);
                    i3 = 40;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 41:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.OoooOOo);
                    i = 41;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 42:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.OoooOo0);
                    i = 42;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 43:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0OO.OooO0Oo);
                    i3 = 43;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 44:
                    i3 = 44;
                    c0008OooO00o.OooO0Oo(44, true);
                    dimension = typedArray.getDimension(index, oooO00o.OooO0o.OooOOO);
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 45:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o.OooO0OO);
                    i3 = 45;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 46:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o.OooO0Oo);
                    i3 = 46;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 47:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o.OooO0o0);
                    i3 = 47;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 48:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o.OooO0o);
                    i3 = 48;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 49:
                    dimension = typedArray.getDimension(index, oooO00o.OooO0o.OooO0oO);
                    i3 = 49;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 50:
                    dimension = typedArray.getDimension(index, oooO00o.OooO0o.OooO0oo);
                    i3 = 50;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 51:
                    dimension = typedArray.getDimension(index, oooO00o.OooO0o.OooOO0);
                    i3 = 51;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 52:
                    dimension = typedArray.getDimension(index, oooO00o.OooO0o.OooOO0O);
                    i3 = 52;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 53:
                    dimension = typedArray.getDimension(index, oooO00o.OooO0o.OooOO0o);
                    i3 = 53;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 54:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.OoooOoO);
                    i = 54;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 55:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.OoooOoo);
                    i = 55;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 56:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Ooooo00);
                    i = 56;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case o0000OoO /* 57 */:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Ooooo0o);
                    i = 57;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case o0000o0 /* 58 */:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OooooO0);
                    i = 58;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 59:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OooooOO);
                    i = 59;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 60:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o.OooO0O0);
                    i3 = 60;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 62:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OooOoo);
                    i = 62;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 63:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0o0.OooOooO);
                    i3 = 63;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 64:
                    dimensionPixelSize = oo0o0Oo(typedArray, index, oooO00o.OooO0Oo.OooO0O0);
                    i = 64;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 65:
                    c0008OooO00o.OooO0OO(65, typedArray.peekValue(index).type == 3 ? typedArray.getString(index) : C3699oOOoO.OooOOOO[typedArray.getInteger(index, 0)]);
                    break;
                case 66:
                    i = 66;
                    dimensionPixelSize = typedArray.getInt(index, 0);
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 67:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0Oo.OooO);
                    i3 = 67;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 68:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0OO.OooO0o0);
                    i3 = 68;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 69:
                    i3 = 69;
                    dimension = typedArray.getFloat(index, 1.0f);
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 70:
                    i3 = 70;
                    dimension = typedArray.getFloat(index, 1.0f);
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 71:
                    break;
                case 72:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.Oooooo);
                    i = 72;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 73:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OoooooO);
                    i = 73;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 74:
                    i2 = 74;
                    c0008OooO00o.OooO0OO(i2, typedArray.getString(index));
                    break;
                case 75:
                    z = typedArray.getBoolean(index, oooO00o.OooO0o0.o00o0O);
                    i4 = 75;
                    c0008OooO00o.OooO0Oo(i4, z);
                    break;
                case 76:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0Oo.OooO0o0);
                    i = 76;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 77:
                    i2 = 77;
                    c0008OooO00o.OooO0OO(i2, typedArray.getString(index));
                    break;
                case 78:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0OO.OooO0OO);
                    i = 78;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 79:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0Oo.OooO0oO);
                    i3 = 79;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 80:
                    z = typedArray.getBoolean(index, oooO00o.OooO0o0.o00Oo0);
                    i4 = 80;
                    c0008OooO00o.OooO0Oo(i4, z);
                    break;
                case 81:
                    z = typedArray.getBoolean(index, oooO00o.OooO0o0.o00Ooo);
                    i4 = 81;
                    c0008OooO00o.OooO0Oo(i4, z);
                    break;
                case 82:
                    dimensionPixelSize = typedArray.getInteger(index, oooO00o.OooO0Oo.OooO0OO);
                    i = 82;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 83:
                    dimensionPixelSize = oo0o0Oo(typedArray, index, oooO00o.OooO0o.OooO);
                    i = 83;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 84:
                    dimensionPixelSize = typedArray.getInteger(index, oooO00o.OooO0Oo.OooOO0O);
                    i = 84;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 85:
                    dimension = typedArray.getFloat(index, oooO00o.OooO0Oo.OooOO0);
                    i3 = 85;
                    c0008OooO00o.OooO00o(i3, dimension);
                    break;
                case 86:
                    int i6 = typedArray.peekValue(index).type;
                    if (i6 == 1) {
                        oooO00o.OooO0Oo.OooOOO = typedArray.getResourceId(index, -1);
                        c0008OooO00o.OooO0O0(89, oooO00o.OooO0Oo.OooOOO);
                        oooO0OO = oooO00o.OooO0Oo;
                        if (oooO0OO.OooOOO != -1) {
                            oooO0OO.OooOOO0 = -2;
                            c0008OooO00o.OooO0O0(88, -2);
                        }
                    } else if (i6 == 3) {
                        oooO00o.OooO0Oo.OooOO0o = typedArray.getString(index);
                        c0008OooO00o.OooO0OO(90, oooO00o.OooO0Oo.OooOO0o);
                        if (oooO00o.OooO0Oo.OooOO0o.indexOf("/") > 0) {
                            oooO00o.OooO0Oo.OooOOO = typedArray.getResourceId(index, -1);
                            c0008OooO00o.OooO0O0(89, oooO00o.OooO0Oo.OooOOO);
                            oooO0OO = oooO00o.OooO0Oo;
                            oooO0OO.OooOOO0 = -2;
                            c0008OooO00o.OooO0O0(88, -2);
                        } else {
                            oooO00o.OooO0Oo.OooOOO0 = -1;
                            c0008OooO00o.OooO0O0(88, -1);
                        }
                    } else {
                        OooO0OO oooO0OO2 = oooO00o.OooO0Oo;
                        oooO0OO2.OooOOO0 = typedArray.getInteger(index, oooO0OO2.OooOOO);
                        c0008OooO00o.OooO0O0(88, oooO00o.OooO0Oo.OooOOO0);
                    }
                    break;
                case 87:
                    sb = new StringBuilder();
                    str = "unused attribute 0x";
                    sb.append(str);
                    sb.append(Integer.toHexString(index));
                    sb.append("   ");
                    sb.append(OoooOOo.get(index));
                    break;
                case o000Oo /* 93 */:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.Oooo0oO);
                    i = 93;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case 94:
                    dimensionPixelSize = typedArray.getDimensionPixelSize(index, oooO00o.OooO0o0.OoooOO0);
                    i = 94;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case o000OoOo /* 95 */:
                    o000000(c0008OooO00o, typedArray, index, 0);
                    break;
                case 96:
                    o000000(c0008OooO00o, typedArray, index, 1);
                    break;
                case o000OooO /* 97 */:
                    dimensionPixelSize = typedArray.getInt(index, oooO00o.OooO0o0.o00ooo);
                    i = 97;
                    c0008OooO00o.OooO0O0(i, dimensionPixelSize);
                    break;
                case o000Oooo /* 98 */:
                    if (C2092m7.o000Oo00) {
                        int resourceId = typedArray.getResourceId(index, oooO00o.OooO00o);
                        oooO00o.OooO00o = resourceId;
                        if (resourceId == -1) {
                            oooO00o.OooO0O0 = typedArray.getString(index);
                        }
                    } else if (typedArray.peekValue(index).type == 3) {
                        oooO00o.OooO0O0 = typedArray.getString(index);
                    } else {
                        oooO00o.OooO00o = typedArray.getResourceId(index, oooO00o.OooO00o);
                    }
                    break;
                case o000o000 /* 99 */:
                    z = typedArray.getBoolean(index, oooO00o.OooO0o0.OooO);
                    i4 = 99;
                    c0008OooO00o.OooO0Oo(i4, z);
                    break;
            }
        }
    }

    public static void o0000O(OooO00o oooO00o, int i, String str) {
        if (i == 5) {
            oooO00o.OooO0o0.OooOoOO = str;
            return;
        }
        if (i == 65) {
            oooO00o.OooO0Oo.OooO0Oo = str;
            return;
        }
        if (i == 74) {
            OooO0O0 oooO0O0 = oooO00o.OooO0o0;
            oooO0O0.ooOO = str;
            oooO0O0.o0OoOo0 = null;
        } else if (i == 77) {
            oooO00o.OooO0o0.o00O0O = str;
        } else {
            if (i != 90) {
                return;
            }
            oooO00o.OooO0Oo.OooOO0o = str;
        }
    }

    public static void o0000O0O(OooO00o oooO00o, int i, float f) {
        if (i == 19) {
            oooO00o.OooO0o0.OooO0oo = f;
        }
        if (i == 20) {
            oooO00o.OooO0o0.OooOoO0 = f;
            return;
        }
        if (i == 37) {
            oooO00o.OooO0o0.OooOoO = f;
            return;
        }
        if (i == 60) {
            oooO00o.OooO0o.OooO0O0 = f;
            return;
        }
        if (i == 63) {
            oooO00o.OooO0o0.OooOooO = f;
            return;
        }
        if (i == 79) {
            oooO00o.OooO0Oo.OooO0oO = f;
            return;
        }
        if (i == 85) {
            oooO00o.OooO0Oo.OooOO0 = f;
            return;
        }
        if (i == 39) {
            oooO00o.OooO0o0.OoooOOO = f;
            return;
        }
        if (i == 40) {
            oooO00o.OooO0o0.o000oOoO = f;
            return;
        }
        switch (i) {
            case 43:
                oooO00o.OooO0OO.OooO0Oo = f;
                break;
            case 44:
                C0215OooO0o0 c0215OooO0o0 = oooO00o.OooO0o;
                c0215OooO0o0.OooOOO = f;
                c0215OooO0o0.OooOOO0 = true;
                break;
            case 45:
                oooO00o.OooO0o.OooO0OO = f;
                break;
            case 46:
                oooO00o.OooO0o.OooO0Oo = f;
                break;
            case 47:
                oooO00o.OooO0o.OooO0o0 = f;
                break;
            case 48:
                oooO00o.OooO0o.OooO0o = f;
                break;
            case 49:
                oooO00o.OooO0o.OooO0oO = f;
                break;
            case 50:
                oooO00o.OooO0o.OooO0oo = f;
                break;
            case 51:
                oooO00o.OooO0o.OooOO0 = f;
                break;
            case 52:
                oooO00o.OooO0o.OooOO0O = f;
                break;
            case 53:
                oooO00o.OooO0o.OooOO0o = f;
                break;
            default:
                switch (i) {
                    case 67:
                        oooO00o.OooO0Oo.OooO = f;
                        break;
                    case 68:
                        oooO00o.OooO0OO.OooO0o0 = f;
                        break;
                    case 69:
                        oooO00o.OooO0o0.OooooOo = f;
                        break;
                    case 70:
                        oooO00o.OooO0o0.Oooooo0 = f;
                        break;
                }
                break;
        }
    }

    public static void o0000OO0(OooO00o oooO00o, int i, boolean z) {
        if (i == 44) {
            oooO00o.OooO0o.OooOOO0 = z;
            return;
        }
        if (i == 75) {
            oooO00o.OooO0o0.o00o0O = z;
        } else if (i == 80) {
            oooO00o.OooO0o0.o00Oo0 = z;
        } else {
            if (i != 81) {
                return;
            }
            oooO00o.OooO0o0.o00Ooo = z;
        }
    }

    public static void o000OO(OooO00o oooO00o, int i, int i2) {
        if (i == 6) {
            oooO00o.OooO0o0.OooOooo = i2;
        }
        if (i == 7) {
            oooO00o.OooO0o0.Oooo000 = i2;
            return;
        }
        if (i == 8) {
            oooO00o.OooO0o0.Oooo0o0 = i2;
            return;
        }
        if (i == 27) {
            oooO00o.OooO0o0.Oooo00O = i2;
            return;
        }
        if (i == 28) {
            oooO00o.OooO0o0.Oooo0 = i2;
            return;
        }
        if (i == 41) {
            oooO00o.OooO0o0.OoooOOo = i2;
            return;
        }
        if (i == 42) {
            oooO00o.OooO0o0.OoooOo0 = i2;
            return;
        }
        if (i == 61) {
            oooO00o.OooO0o0.OooOoo0 = i2;
            return;
        }
        if (i == 62) {
            oooO00o.OooO0o0.OooOoo = i2;
            return;
        }
        if (i == 72) {
            oooO00o.OooO0o0.Oooooo = i2;
            return;
        }
        if (i == 73) {
            oooO00o.OooO0o0.OoooooO = i2;
            return;
        }
        if (i == 88) {
            oooO00o.OooO0Oo.OooOOO0 = i2;
            return;
        }
        if (i == 89) {
            oooO00o.OooO0Oo.OooOOO = i2;
            return;
        }
        switch (i) {
            case 2:
                oooO00o.OooO0o0.Oooo0OO = i2;
                break;
            case 11:
                oooO00o.OooO0o0.OoooO0 = i2;
                break;
            case 12:
                oooO00o.OooO0o0.OoooO0O = i2;
                break;
            case 13:
                oooO00o.OooO0o0.Oooo0oo = i2;
                break;
            case 14:
                oooO00o.OooO0o0.OoooO00 = i2;
                break;
            case 15:
                oooO00o.OooO0o0.OoooO = i2;
                break;
            case 16:
                oooO00o.OooO0o0.Oooo = i2;
                break;
            case 17:
                oooO00o.OooO0o0.OooO0o = i2;
                break;
            case 18:
                oooO00o.OooO0o0.OooO0oO = i2;
                break;
            case 31:
                oooO00o.OooO0o0.Oooo0o = i2;
                break;
            case 34:
                oooO00o.OooO0o0.Oooo0O0 = i2;
                break;
            case 38:
                oooO00o.OooO00o = i2;
                break;
            case 64:
                oooO00o.OooO0Oo.OooO0O0 = i2;
                break;
            case 66:
                oooO00o.OooO0Oo.OooO0o = i2;
                break;
            case 76:
                oooO00o.OooO0Oo.OooO0o0 = i2;
                break;
            case 78:
                oooO00o.OooO0OO.OooO0OO = i2;
                break;
            case o000Oo /* 93 */:
                oooO00o.OooO0o0.Oooo0oO = i2;
                break;
            case 94:
                oooO00o.OooO0o0.OoooOO0 = i2;
                break;
            case o000OooO /* 97 */:
                oooO00o.OooO0o0.o00ooo = i2;
                break;
            default:
                switch (i) {
                    case 21:
                        oooO00o.OooO0o0.OooO0o0 = i2;
                        break;
                    case 22:
                        oooO00o.OooO0OO.OooO0O0 = i2;
                        break;
                    case 23:
                        oooO00o.OooO0o0.OooO0Oo = i2;
                        break;
                    case 24:
                        oooO00o.OooO0o0.Oooo00o = i2;
                        break;
                    default:
                        switch (i) {
                            case 54:
                                oooO00o.OooO0o0.OoooOoO = i2;
                                break;
                            case 55:
                                oooO00o.OooO0o0.OoooOoo = i2;
                                break;
                            case 56:
                                oooO00o.OooO0o0.Ooooo00 = i2;
                                break;
                            case o0000OoO /* 57 */:
                                oooO00o.OooO0o0.Ooooo0o = i2;
                                break;
                            case o0000o0 /* 58 */:
                                oooO00o.OooO0o0.OooooO0 = i2;
                                break;
                            case 59:
                                oooO00o.OooO0o0.OooooOO = i2;
                                break;
                            default:
                                switch (i) {
                                    case 82:
                                        oooO00o.OooO0Oo.OooO0OO = i2;
                                        break;
                                    case 83:
                                        oooO00o.OooO0o.OooO = i2;
                                        break;
                                    case 84:
                                        oooO00o.OooO0Oo.OooOO0O = i2;
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
    }

    public static String[] o000Oo0O(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        for (int i2 = 0; i2 < charArray.length; i2++) {
            char c = charArray[i2];
            if (c == ',' && !z) {
                arrayList.add(new String(charArray, i, i2 - i));
                i = i2 + 1;
            } else if (c == '\"') {
                z = !z;
            }
        }
        arrayList.add(new String(charArray, i, charArray.length - i));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static String o00O0O(int i) {
        for (Field field : OooO0o.class.getDeclaredFields()) {
            if (field.getName().contains("_") && field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                try {
                    if (field.getInt(null) == i) {
                        return field.getName();
                    }
                    continue;
                } catch (IllegalAccessException unused) {
                    continue;
                }
            }
        }
        return "UNKNOWN";
    }

    public static String o00o0O(Context context, int i, XmlPullParser xmlPullParser) {
        return ".(" + C3441oO0ooO0o.OooO(context, i) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    public static int oo0o0Oo(TypedArray typedArray, int i, int i2) {
        int resourceId = typedArray.getResourceId(i, i2);
        return resourceId == -1 ? typedArray.getInt(i, -1) : resourceId;
    }

    public void OooO(String... strArr) {
        OooO0oo(androidx.constraintlayout.widget.OooO0O0.OooO00o.COLOR_TYPE, strArr);
    }

    public final void OooO0oo(androidx.constraintlayout.widget.OooO0O0.OooO00o oooO00o, String... strArr) {
        for (int i = 0; i < strArr.length; i++) {
            if (this.OooO0o.containsKey(strArr[i])) {
                androidx.constraintlayout.widget.OooO0O0 oooO0O0 = this.OooO0o.get(strArr[i]);
                if (oooO0O0 != null && oooO0O0.OooOO0() != oooO00o) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + oooO0O0.OooOO0().name());
                }
            } else {
                this.OooO0o.put(strArr[i], new androidx.constraintlayout.widget.OooO0O0(strArr[i], oooO00o));
            }
        }
    }

    public void OooOO0(String... strArr) {
        OooO0oo(androidx.constraintlayout.widget.OooO0O0.OooO00o.FLOAT_TYPE, strArr);
    }

    public void OooOO0O(String... strArr) {
        OooO0oo(androidx.constraintlayout.widget.OooO0O0.OooO00o.INT_TYPE, strArr);
    }

    public void OooOO0o(String... strArr) {
        OooO0oo(androidx.constraintlayout.widget.OooO0O0.OooO00o.STRING_TYPE, strArr);
    }

    public void OooOOO(int i, int i2, int i3) {
        Oooo0o0(i, 6, i2, i2 == 0 ? 6 : 7, 0);
        Oooo0o0(i, 7, i3, i3 == 0 ? 7 : 6, 0);
        if (i2 != 0) {
            Oooo0o0(i2, 7, i, 6, 0);
        }
        if (i3 != 0) {
            Oooo0o0(i3, 6, i, 7, 0);
        }
    }

    public void OooOOO0(int i, int i2, int i3) {
        Oooo0o0(i, 1, i2, i2 == 0 ? 1 : 2, 0);
        Oooo0o0(i, 2, i3, i3 == 0 ? 2 : 1, 0);
        if (i2 != 0) {
            Oooo0o0(i2, 2, i, 1, 0);
        }
        if (i3 != 0) {
            Oooo0o0(i3, 1, i, 2, 0);
        }
    }

    public void OooOOOO(int i, int i2, int i3) {
        Oooo0o0(i, 3, i2, i2 == 0 ? 3 : 4, 0);
        Oooo0o0(i, 4, i3, i3 == 0 ? 4 : 3, 0);
        if (i2 != 0) {
            Oooo0o0(i2, 4, i, 3, 0);
        }
        if (i3 != 0) {
            Oooo0o0(i3, 3, i, 4, 0);
        }
    }

    public void OooOOOo(ConstraintLayout constraintLayout) {
        OooO00o oooO00o;
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.OooO0oo.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder();
                sb.append("id unknown ");
                sb.append(C3441oO0ooO0o.OooOO0O(childAt));
            } else {
                if (this.OooO0oO && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (this.OooO0oo.containsKey(Integer.valueOf(id)) && (oooO00o = this.OooO0oo.get(Integer.valueOf(id))) != null) {
                    androidx.constraintlayout.widget.OooO0O0.OooOOo(childAt, oooO00o.OooO0oO);
                }
            }
        }
    }

    public void OooOOo(ConstraintLayout constraintLayout) {
        OooOo00(constraintLayout, true);
        constraintLayout.setConstraintSet(null);
        constraintLayout.requestLayout();
    }

    public void OooOOo0(OooO0o oooO0o) {
        for (OooO00o oooO00o : oooO0o.OooO0oo.values()) {
            if (oooO00o.OooO0oo != null) {
                if (oooO00o.OooO0O0 == null) {
                    oooO00o.OooO0oo.OooO0o0(o0OoOo0(oooO00o.OooO00o));
                } else {
                    Iterator<Integer> it = this.OooO0oo.keySet().iterator();
                    while (it.hasNext()) {
                        OooO00o oooO00oO0OoOo0 = o0OoOo0(it.next().intValue());
                        String str = oooO00oO0OoOo0.OooO0o0.o00O0O;
                        if (str != null && oooO00o.OooO0O0.matches(str)) {
                            oooO00o.OooO0oo.OooO0o0(oooO00oO0OoOo0);
                            oooO00oO0OoOo0.OooO0oO.putAll((HashMap) oooO00o.OooO0oO.clone());
                        }
                    }
                }
            }
        }
    }

    public void OooOOoo(androidx.constraintlayout.widget.OooO0OO oooO0OO, C3243oO00oOO0 c3243oO00oOO0, ConstraintLayout.OooO0O0 oooO0O0, SparseArray<C3243oO00oOO0> sparseArray) {
        OooO00o oooO00o;
        int id = oooO0OO.getId();
        if (this.OooO0oo.containsKey(Integer.valueOf(id)) && (oooO00o = this.OooO0oo.get(Integer.valueOf(id))) != null && (c3243oO00oOO0 instanceof C4447ooO0OOO0)) {
            oooO0OO.OooOoo0(oooO00o, (C4447ooO0OOO0) c3243oO00oOO0, oooO0O0, sparseArray);
        }
    }

    public void OooOo(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        OooO00o oooO00o;
        if (i4 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (i7 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (f <= 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (i3 == 1 || i3 == 2) {
            Oooo0o0(i, 1, i2, i3, i4);
            Oooo0o0(i, 2, i5, i6, i7);
            oooO00o = this.OooO0oo.get(Integer.valueOf(i));
            if (oooO00o == null) {
                return;
            }
        } else {
            if (i3 != 6 && i3 != 7) {
                Oooo0o0(i, 3, i2, i3, i4);
                Oooo0o0(i, 4, i5, i6, i7);
                OooO00o oooO00o2 = this.OooO0oo.get(Integer.valueOf(i));
                if (oooO00o2 != null) {
                    oooO00o2.OooO0o0.OooOoO = f;
                    return;
                }
                return;
            }
            Oooo0o0(i, 6, i2, i3, i4);
            Oooo0o0(i, 7, i5, i6, i7);
            oooO00o = this.OooO0oo.get(Integer.valueOf(i));
            if (oooO00o == null) {
                return;
            }
        }
        oooO00o.OooO0o0.OooOoO0 = f;
    }

    public void OooOo0(int i, ConstraintLayout.OooO0O0 oooO0O0) {
        OooO00o oooO00o;
        if (!this.OooO0oo.containsKey(Integer.valueOf(i)) || (oooO00o = this.OooO0oo.get(Integer.valueOf(i))) == null) {
            return;
        }
        oooO00o.OooO(oooO0O0);
    }

    public void OooOo00(ConstraintLayout constraintLayout, boolean z) {
        int childCount = constraintLayout.getChildCount();
        HashSet<Integer> hashSet = new HashSet(this.OooO0oo.keySet());
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            int id = childAt.getId();
            if (!this.OooO0oo.containsKey(Integer.valueOf(id))) {
                StringBuilder sb = new StringBuilder();
                sb.append("id unknown ");
                sb.append(C3441oO0ooO0o.OooOO0O(childAt));
            } else {
                if (this.OooO0oO && id == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id != -1) {
                    if (this.OooO0oo.containsKey(Integer.valueOf(id))) {
                        hashSet.remove(Integer.valueOf(id));
                        OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(id));
                        if (oooO00o != null) {
                            if (childAt instanceof androidx.constraintlayout.widget.OooO00o) {
                                oooO00o.OooO0o0.Ooooooo = 1;
                                androidx.constraintlayout.widget.OooO00o oooO00o2 = (androidx.constraintlayout.widget.OooO00o) childAt;
                                oooO00o2.setId(id);
                                oooO00o2.setType(oooO00o.OooO0o0.Oooooo);
                                oooO00o2.setMargin(oooO00o.OooO0o0.OoooooO);
                                oooO00o2.setAllowsGoneWidget(oooO00o.OooO0o0.o00o0O);
                                OooO0O0 oooO0O0 = oooO00o.OooO0o0;
                                int[] iArr = oooO0O0.o0OoOo0;
                                if (iArr != null) {
                                    oooO00o2.setReferencedIds(iArr);
                                } else {
                                    String str = oooO0O0.ooOO;
                                    if (str != null) {
                                        oooO0O0.o0OoOo0 = OoooOoO(oooO00o2, str);
                                        oooO00o2.setReferencedIds(oooO00o.OooO0o0.o0OoOo0);
                                    }
                                }
                            }
                            ConstraintLayout.OooO0O0 oooO0O1 = (ConstraintLayout.OooO0O0) childAt.getLayoutParams();
                            oooO0O1.OooO0o0();
                            oooO00o.OooO(oooO0O1);
                            if (z) {
                                androidx.constraintlayout.widget.OooO0O0.OooOOo(childAt, oooO00o.OooO0oO);
                            }
                            childAt.setLayoutParams(oooO0O1);
                            C0214OooO0Oo c0214OooO0Oo = oooO00o.OooO0OO;
                            if (c0214OooO0Oo.OooO0OO == 0) {
                                childAt.setVisibility(c0214OooO0Oo.OooO0O0);
                            }
                            childAt.setAlpha(oooO00o.OooO0OO.OooO0Oo);
                            childAt.setRotation(oooO00o.OooO0o.OooO0O0);
                            childAt.setRotationX(oooO00o.OooO0o.OooO0OO);
                            childAt.setRotationY(oooO00o.OooO0o.OooO0Oo);
                            childAt.setScaleX(oooO00o.OooO0o.OooO0o0);
                            childAt.setScaleY(oooO00o.OooO0o.OooO0o);
                            C0215OooO0o0 c0215OooO0o0 = oooO00o.OooO0o;
                            if (c0215OooO0o0.OooO != -1) {
                                View viewFindViewById = ((View) childAt.getParent()).findViewById(oooO00o.OooO0o.OooO);
                                if (viewFindViewById != null) {
                                    float top = (viewFindViewById.getTop() + viewFindViewById.getBottom()) / 2.0f;
                                    float left = (viewFindViewById.getLeft() + viewFindViewById.getRight()) / 2.0f;
                                    if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                        float left2 = left - childAt.getLeft();
                                        float top2 = top - childAt.getTop();
                                        childAt.setPivotX(left2);
                                        childAt.setPivotY(top2);
                                    }
                                }
                            } else {
                                if (!Float.isNaN(c0215OooO0o0.OooO0oO)) {
                                    childAt.setPivotX(oooO00o.OooO0o.OooO0oO);
                                }
                                if (!Float.isNaN(oooO00o.OooO0o.OooO0oo)) {
                                    childAt.setPivotY(oooO00o.OooO0o.OooO0oo);
                                }
                            }
                            childAt.setTranslationX(oooO00o.OooO0o.OooOO0);
                            childAt.setTranslationY(oooO00o.OooO0o.OooOO0O);
                            childAt.setTranslationZ(oooO00o.OooO0o.OooOO0o);
                            C0215OooO0o0 c0215OooO0o1 = oooO00o.OooO0o;
                            if (c0215OooO0o1.OooOOO0) {
                                childAt.setElevation(c0215OooO0o1.OooOOO);
                            }
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("WARNING NO CONSTRAINTS for view ");
                        sb2.append(id);
                    }
                }
            }
        }
        for (Integer num : hashSet) {
            OooO00o oooO00o3 = this.OooO0oo.get(num);
            if (oooO00o3 != null) {
                if (oooO00o3.OooO0o0.Ooooooo == 1) {
                    androidx.constraintlayout.widget.OooO00o oooO00o4 = new androidx.constraintlayout.widget.OooO00o(constraintLayout.getContext());
                    oooO00o4.setId(num.intValue());
                    OooO0O0 oooO0O2 = oooO00o3.OooO0o0;
                    int[] iArr2 = oooO0O2.o0OoOo0;
                    if (iArr2 != null) {
                        oooO00o4.setReferencedIds(iArr2);
                    } else {
                        String str2 = oooO0O2.ooOO;
                        if (str2 != null) {
                            oooO0O2.o0OoOo0 = OoooOoO(oooO00o4, str2);
                            oooO00o4.setReferencedIds(oooO00o3.OooO0o0.o0OoOo0);
                        }
                    }
                    oooO00o4.setType(oooO00o3.OooO0o0.Oooooo);
                    oooO00o4.setMargin(oooO00o3.OooO0o0.OoooooO);
                    ConstraintLayout.OooO0O0 oooO0O0OooOOO = constraintLayout.generateDefaultLayoutParams();
                    oooO00o4.Oooo0OO();
                    oooO00o3.OooO(oooO0O0OooOOO);
                    constraintLayout.addView(oooO00o4, oooO0O0OooOOO);
                }
                if (oooO00o3.OooO0o0.OooO00o) {
                    View oooO = new OooO(constraintLayout.getContext());
                    oooO.setId(num.intValue());
                    ConstraintLayout.OooO0O0 oooO0O0OooOOO2 = constraintLayout.generateDefaultLayoutParams();
                    oooO00o3.OooO(oooO0O0OooOOO2);
                    constraintLayout.addView(oooO, oooO0O0OooOOO2);
                }
            }
        }
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt2 = constraintLayout.getChildAt(i2);
            if (childAt2 instanceof androidx.constraintlayout.widget.OooO0OO) {
                ((androidx.constraintlayout.widget.OooO0OO) childAt2).OooOOoo(constraintLayout);
            }
        }
    }

    public void OooOo0O(ConstraintLayout constraintLayout) {
        OooOo00(constraintLayout, false);
        constraintLayout.setConstraintSet(null);
    }

    public void OooOoO(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        Oooo0o0(i, 1, i2, i3, i4);
        Oooo0o0(i, 2, i5, i6, i7);
        OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(i));
        if (oooO00o != null) {
            oooO00o.OooO0o0.OooOoO0 = f;
        }
    }

    public void OooOoO0(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (i2 == 0) {
            i6 = 0;
            i3 = 1;
            i4 = 0;
            i7 = 0;
            i5 = 2;
        } else {
            i3 = 2;
            i4 = 0;
            i5 = 1;
            i6 = i2;
            i7 = i2;
        }
        OooOo(i, i6, i3, i4, i7, i5, 0, 0.5f);
    }

    public void OooOoOO(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (i2 == 0) {
            i6 = 0;
            i3 = 6;
            i4 = 0;
            i7 = 0;
            i5 = 7;
        } else {
            i3 = 7;
            i4 = 0;
            i5 = 6;
            i6 = i2;
            i7 = i2;
        }
        OooOo(i, i6, i3, i4, i7, i5, 0, 0.5f);
    }

    public void OooOoo(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (i2 == 0) {
            i6 = 0;
            i3 = 3;
            i4 = 0;
            i7 = 0;
            i5 = 4;
        } else {
            i3 = 4;
            i4 = 0;
            i5 = 3;
            i6 = i2;
            i7 = i2;
        }
        OooOo(i, i6, i3, i4, i7, i5, 0, 0.5f);
    }

    public void OooOoo0(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        Oooo0o0(i, 6, i2, i3, i4);
        Oooo0o0(i, 7, i5, i6, i7);
        OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(i));
        if (oooO00o != null) {
            oooO00o.OooO0o0.OooOoO0 = f;
        }
    }

    public void OooOooO(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f) {
        Oooo0o0(i, 3, i2, i3, i4);
        Oooo0o0(i, 4, i5, i6, i7);
        OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(i));
        if (oooO00o != null) {
            oooO00o.OooO0o0.OooOoO = f;
        }
    }

    public void OooOooo(int i) {
        this.OooO0oo.remove(Integer.valueOf(i));
    }

    public void Oooo(int i, int i2) {
        OoooooO(i).OooO0o0.OooO0o0 = i2;
    }

    public void Oooo0(OooO0o oooO0o) {
        this.OooO0oo.clear();
        for (Integer num : oooO0o.OooO0oo.keySet()) {
            OooO00o oooO00o = oooO0o.OooO0oo.get(num);
            if (oooO00o != null) {
                this.OooO0oo.put(num, oooO00o.clone());
            }
        }
    }

    public void Oooo000(int i, int i2) {
        OooO00o oooO00o;
        if (!this.OooO0oo.containsKey(Integer.valueOf(i)) || (oooO00o = this.OooO0oo.get(Integer.valueOf(i))) == null) {
            return;
        }
        switch (i2) {
            case 1:
                OooO0O0 oooO0O0 = oooO00o.OooO0o0;
                oooO0O0.OooOO0O = -1;
                oooO0O0.OooOO0 = -1;
                oooO0O0.Oooo00o = -1;
                oooO0O0.Oooo0oo = Integer.MIN_VALUE;
                return;
            case 2:
                OooO0O0 oooO0O1 = oooO00o.OooO0o0;
                oooO0O1.OooOOO0 = -1;
                oooO0O1.OooOO0o = -1;
                oooO0O1.Oooo0 = -1;
                oooO0O1.OoooO00 = Integer.MIN_VALUE;
                return;
            case 3:
                OooO0O0 oooO0O2 = oooO00o.OooO0o0;
                oooO0O2.OooOOOO = -1;
                oooO0O2.OooOOO = -1;
                oooO0O2.Oooo0O0 = 0;
                oooO0O2.Oooo = Integer.MIN_VALUE;
                return;
            case 4:
                OooO0O0 oooO0O3 = oooO00o.OooO0o0;
                oooO0O3.OooOOOo = -1;
                oooO0O3.OooOOo0 = -1;
                oooO0O3.Oooo0OO = 0;
                oooO0O3.OoooO0 = Integer.MIN_VALUE;
                return;
            case 5:
                OooO0O0 oooO0O4 = oooO00o.OooO0o0;
                oooO0O4.OooOOo = -1;
                oooO0O4.OooOOoo = -1;
                oooO0O4.OooOo00 = -1;
                oooO0O4.Oooo0oO = 0;
                oooO0O4.OoooOO0 = Integer.MIN_VALUE;
                return;
            case 6:
                OooO0O0 oooO0O5 = oooO00o.OooO0o0;
                oooO0O5.OooOo0 = -1;
                oooO0O5.OooOo0O = -1;
                oooO0O5.Oooo0o = 0;
                oooO0O5.OoooO = Integer.MIN_VALUE;
                return;
            case 7:
                OooO0O0 oooO0O6 = oooO00o.OooO0o0;
                oooO0O6.OooOo0o = -1;
                oooO0O6.OooOo = -1;
                oooO0O6.Oooo0o0 = 0;
                oooO0O6.OoooO0O = Integer.MIN_VALUE;
                return;
            case 8:
                OooO0O0 oooO0O7 = oooO00o.OooO0o0;
                oooO0O7.OooOooO = -1.0f;
                oooO0O7.OooOoo = -1;
                oooO0O7.OooOoo0 = -1;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void Oooo00O(Context context, int i) {
        Oooo00o((ConstraintLayout) LayoutInflater.from(context).inflate(i, (ViewGroup) null));
    }

    public void Oooo00o(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.OooO0oo.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.OooO0oO && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.OooO0oo.containsKey(Integer.valueOf(id))) {
                this.OooO0oo.put(Integer.valueOf(id), new OooO00o());
            }
            OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(id));
            if (oooO00o != null) {
                oooO00o.OooO0oO = androidx.constraintlayout.widget.OooO0O0.OooO0Oo(this.OooO0o, childAt);
                oooO00o.OooOO0O(id, oooO0O0);
                oooO00o.OooO0OO.OooO0O0 = childAt.getVisibility();
                oooO00o.OooO0OO.OooO0Oo = childAt.getAlpha();
                oooO00o.OooO0o.OooO0O0 = childAt.getRotation();
                oooO00o.OooO0o.OooO0OO = childAt.getRotationX();
                oooO00o.OooO0o.OooO0Oo = childAt.getRotationY();
                oooO00o.OooO0o.OooO0o0 = childAt.getScaleX();
                oooO00o.OooO0o.OooO0o = childAt.getScaleY();
                float pivotX = childAt.getPivotX();
                float pivotY = childAt.getPivotY();
                if (pivotX != 0.0d || pivotY != 0.0d) {
                    C0215OooO0o0 c0215OooO0o0 = oooO00o.OooO0o;
                    c0215OooO0o0.OooO0oO = pivotX;
                    c0215OooO0o0.OooO0oo = pivotY;
                }
                oooO00o.OooO0o.OooOO0 = childAt.getTranslationX();
                oooO00o.OooO0o.OooOO0O = childAt.getTranslationY();
                oooO00o.OooO0o.OooOO0o = childAt.getTranslationZ();
                C0215OooO0o0 c0215OooO0o1 = oooO00o.OooO0o;
                if (c0215OooO0o1.OooOOO0) {
                    c0215OooO0o1.OooOOO = childAt.getElevation();
                }
                if (childAt instanceof androidx.constraintlayout.widget.OooO00o) {
                    androidx.constraintlayout.widget.OooO00o oooO00o2 = (androidx.constraintlayout.widget.OooO00o) childAt;
                    oooO00o.OooO0o0.o00o0O = oooO00o2.getAllowsGoneWidget();
                    oooO00o.OooO0o0.o0OoOo0 = oooO00o2.getReferencedIds();
                    oooO00o.OooO0o0.Oooooo = oooO00o2.getType();
                    oooO00o.OooO0o0.OoooooO = oooO00o2.getMargin();
                }
            }
        }
    }

    public void Oooo0O0(C0218OooO0oO c0218OooO0oO) {
        int childCount = c0218OooO0oO.getChildCount();
        this.OooO0oo.clear();
        for (int i = 0; i < childCount; i++) {
            View childAt = c0218OooO0oO.getChildAt(i);
            C0218OooO0oO.OooO00o oooO00o = (C0218OooO0oO.OooO00o) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.OooO0oO && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.OooO0oo.containsKey(Integer.valueOf(id))) {
                this.OooO0oo.put(Integer.valueOf(id), new OooO00o());
            }
            OooO00o oooO00o2 = this.OooO0oo.get(Integer.valueOf(id));
            if (oooO00o2 != null) {
                if (childAt instanceof androidx.constraintlayout.widget.OooO0OO) {
                    oooO00o2.OooOOO0((androidx.constraintlayout.widget.OooO0OO) childAt, id, oooO00o);
                }
                oooO00o2.OooOO0o(id, oooO00o);
            }
        }
    }

    public void Oooo0OO(int i, int i2, int i3, int i4) {
        OooO0O0 oooO0O0;
        OooO0O0 oooO0O1;
        if (!this.OooO0oo.containsKey(Integer.valueOf(i))) {
            this.OooO0oo.put(Integer.valueOf(i), new OooO00o());
        }
        OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(i));
        if (oooO00o == null) {
            return;
        }
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    OooO0O0 oooO0O2 = oooO00o.OooO0o0;
                    oooO0O2.OooOO0 = i3;
                    oooO0O2.OooOO0O = -1;
                    return;
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("left to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O3 = oooO00o.OooO0o0;
                    oooO0O3.OooOO0O = i3;
                    oooO0O3.OooOO0 = -1;
                    return;
                }
            case 2:
                if (i4 == 1) {
                    OooO0O0 oooO0O4 = oooO00o.OooO0o0;
                    oooO0O4.OooOO0o = i3;
                    oooO0O4.OooOOO0 = -1;
                    return;
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O5 = oooO00o.OooO0o0;
                    oooO0O5.OooOOO0 = i3;
                    oooO0O5.OooOO0o = -1;
                    return;
                }
            case 3:
                if (i4 == 3) {
                    oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOO = i3;
                    oooO0O0.OooOOOO = -1;
                } else {
                    if (i4 != 4) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOOO = i3;
                    oooO0O0.OooOOO = -1;
                }
                break;
            case 4:
                if (i4 == 4) {
                    oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOo0 = i3;
                    oooO0O0.OooOOOo = -1;
                } else {
                    if (i4 != 3) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOOo = i3;
                    oooO0O0.OooOOo0 = -1;
                }
                break;
            case 5:
                if (i4 == 5) {
                    oooO0O1 = oooO00o.OooO0o0;
                    oooO0O1.OooOOo = i3;
                } else if (i4 == 3) {
                    oooO0O1 = oooO00o.OooO0o0;
                    oooO0O1.OooOOoo = i3;
                } else {
                    if (i4 != 4) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    oooO0O1 = oooO00o.OooO0o0;
                    oooO0O1.OooOo00 = i3;
                }
                oooO0O1.OooOOo0 = -1;
                oooO0O1.OooOOOo = -1;
                oooO0O1.OooOOO = -1;
                oooO0O1.OooOOOO = -1;
                return;
            case 6:
                if (i4 == 6) {
                    OooO0O0 oooO0O6 = oooO00o.OooO0o0;
                    oooO0O6.OooOo0O = i3;
                    oooO0O6.OooOo0 = -1;
                    return;
                } else {
                    if (i4 != 7) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O7 = oooO00o.OooO0o0;
                    oooO0O7.OooOo0 = i3;
                    oooO0O7.OooOo0O = -1;
                    return;
                }
            case 7:
                if (i4 == 7) {
                    OooO0O0 oooO0O8 = oooO00o.OooO0o0;
                    oooO0O8.OooOo = i3;
                    oooO0O8.OooOo0o = -1;
                    return;
                } else {
                    if (i4 != 6) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O9 = oooO00o.OooO0o0;
                    oooO0O9.OooOo0o = i3;
                    oooO0O9.OooOo = -1;
                    return;
                }
            default:
                throw new IllegalArgumentException(o000Oo00(i2) + " to " + o000Oo00(i4) + " unknown");
        }
        oooO0O0.OooOOo = -1;
        oooO0O0.OooOOoo = -1;
        oooO0O0.OooOo00 = -1;
    }

    public void Oooo0o(int i, int i2, int i3, float f) {
        OooO0O0 oooO0O0 = OoooooO(i).OooO0o0;
        oooO0O0.OooOoo0 = i2;
        oooO0O0.OooOoo = i3;
        oooO0O0.OooOooO = f;
    }

    public void Oooo0o0(int i, int i2, int i3, int i4, int i5) {
        OooO0O0 oooO0O0;
        OooO0O0 oooO0O1;
        OooO0O0 oooO0O2;
        if (!this.OooO0oo.containsKey(Integer.valueOf(i))) {
            this.OooO0oo.put(Integer.valueOf(i), new OooO00o());
        }
        OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(i));
        if (oooO00o == null) {
            return;
        }
        switch (i2) {
            case 1:
                if (i4 == 1) {
                    OooO0O0 oooO0O3 = oooO00o.OooO0o0;
                    oooO0O3.OooOO0 = i3;
                    oooO0O3.OooOO0O = -1;
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("Left to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O4 = oooO00o.OooO0o0;
                    oooO0O4.OooOO0O = i3;
                    oooO0O4.OooOO0 = -1;
                }
                oooO00o.OooO0o0.Oooo00o = i5;
                return;
            case 2:
                if (i4 == 1) {
                    OooO0O0 oooO0O5 = oooO00o.OooO0o0;
                    oooO0O5.OooOO0o = i3;
                    oooO0O5.OooOOO0 = -1;
                } else {
                    if (i4 != 2) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O6 = oooO00o.OooO0o0;
                    oooO0O6.OooOOO0 = i3;
                    oooO0O6.OooOO0o = -1;
                }
                oooO00o.OooO0o0.Oooo0 = i5;
                return;
            case 3:
                if (i4 == 3) {
                    oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOO = i3;
                    oooO0O0.OooOOOO = -1;
                } else {
                    if (i4 != 4) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOOO = i3;
                    oooO0O0.OooOOO = -1;
                }
                oooO0O0.OooOOo = -1;
                oooO0O0.OooOOoo = -1;
                oooO0O0.OooOo00 = -1;
                oooO00o.OooO0o0.Oooo0O0 = i5;
                return;
            case 4:
                if (i4 == 4) {
                    oooO0O1 = oooO00o.OooO0o0;
                    oooO0O1.OooOOo0 = i3;
                    oooO0O1.OooOOOo = -1;
                } else {
                    if (i4 != 3) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    oooO0O1 = oooO00o.OooO0o0;
                    oooO0O1.OooOOOo = i3;
                    oooO0O1.OooOOo0 = -1;
                }
                oooO0O1.OooOOo = -1;
                oooO0O1.OooOOoo = -1;
                oooO0O1.OooOo00 = -1;
                oooO00o.OooO0o0.Oooo0OO = i5;
                return;
            case 5:
                if (i4 == 5) {
                    oooO0O2 = oooO00o.OooO0o0;
                    oooO0O2.OooOOo = i3;
                } else if (i4 == 3) {
                    oooO0O2 = oooO00o.OooO0o0;
                    oooO0O2.OooOOoo = i3;
                } else {
                    if (i4 != 4) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    oooO0O2 = oooO00o.OooO0o0;
                    oooO0O2.OooOo00 = i3;
                }
                oooO0O2.OooOOo0 = -1;
                oooO0O2.OooOOOo = -1;
                oooO0O2.OooOOO = -1;
                oooO0O2.OooOOOO = -1;
                return;
            case 6:
                if (i4 == 6) {
                    OooO0O0 oooO0O7 = oooO00o.OooO0o0;
                    oooO0O7.OooOo0O = i3;
                    oooO0O7.OooOo0 = -1;
                } else {
                    if (i4 != 7) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O8 = oooO00o.OooO0o0;
                    oooO0O8.OooOo0 = i3;
                    oooO0O8.OooOo0O = -1;
                }
                oooO00o.OooO0o0.Oooo0o = i5;
                return;
            case 7:
                if (i4 == 7) {
                    OooO0O0 oooO0O9 = oooO00o.OooO0o0;
                    oooO0O9.OooOo = i3;
                    oooO0O9.OooOo0o = -1;
                } else {
                    if (i4 != 6) {
                        throw new IllegalArgumentException("right to " + o000Oo00(i4) + " undefined");
                    }
                    OooO0O0 oooO0O10 = oooO00o.OooO0o0;
                    oooO0O10.OooOo0o = i3;
                    oooO0O10.OooOo = -1;
                }
                oooO00o.OooO0o0.Oooo0o0 = i5;
                return;
            default:
                throw new IllegalArgumentException(o000Oo00(i2) + " to " + o000Oo00(i4) + " unknown");
        }
    }

    public void Oooo0oO(int i, int i2) {
        OoooooO(i).OooO0o0.OoooOoo = i2;
    }

    public void Oooo0oo(int i, int i2) {
        OoooooO(i).OooO0o0.OoooOoO = i2;
    }

    public void OoooO(int i, int i2) {
        OoooooO(i).OooO0o0.OooooO0 = i2;
    }

    public void OoooO0(int i, int i2) {
        OoooooO(i).OooO0o0.Ooooo00 = i2;
    }

    public void OoooO00(int i, int i2) {
        OoooooO(i).OooO0o0.Ooooo0o = i2;
    }

    public void OoooO0O(int i, int i2) {
        OoooooO(i).OooO0o0.OooooOO = i2;
    }

    public void OoooOO0(int i, float f) {
        OoooooO(i).OooO0o0.Oooooo0 = f;
    }

    public void OoooOOO(int i, int i2) {
        OoooooO(i).OooO0o0.OooO0Oo = i2;
    }

    public void OoooOOo(int i, boolean z) {
        OoooooO(i).OooO0o0.o00Ooo = z;
    }

    public void OoooOo0(int i, boolean z) {
        OoooooO(i).OooO0o0.o00Oo0 = z;
    }

    public final int[] OoooOoO(View view, String str) {
        int iIntValue;
        Object objOooOOOo;
        String[] strArrSplit = str.split(",");
        Context context = view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i = 0;
        int i2 = 0;
        while (i < strArrSplit.length) {
            String strTrim = strArrSplit[i].trim();
            try {
                iIntValue = OooOO0O.OooO0O0.class.getField(strTrim).getInt(null);
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                iIntValue = context.getResources().getIdentifier(strTrim, "id", context.getPackageName());
            }
            if (iIntValue == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (objOooOOOo = ((ConstraintLayout) view.getParent()).OooOOOo(0, strTrim)) != null && (objOooOOOo instanceof Integer)) {
                iIntValue = ((Integer) objOooOOOo).intValue();
            }
            iArr[i2] = iIntValue;
            i++;
            i2++;
        }
        return i2 != strArrSplit.length ? Arrays.copyOf(iArr, i2) : iArr;
    }

    public void OoooOoo(int i, int i2) {
        OooO0O0 oooO0O0 = OoooooO(i).OooO0o0;
        oooO0O0.OooO00o = true;
        oooO0O0.Oooo00O = i2;
    }

    public void Ooooo00(int i, int i2, int i3, int... iArr) {
        OooO0O0 oooO0O0 = OoooooO(i).OooO0o0;
        oooO0O0.Ooooooo = 1;
        oooO0O0.Oooooo = i2;
        oooO0O0.OoooooO = i3;
        oooO0O0.OooO00o = false;
        oooO0O0.o0OoOo0 = iArr;
    }

    public void Ooooo0o(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        OooooO0(i, i2, i3, i4, iArr, fArr, i5, 1, 2);
    }

    public final void OooooO0(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5, int i6, int i7) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            OoooooO(iArr[0]).OooO0o0.OoooOOO = fArr[0];
        }
        OoooooO(iArr[0]).OooO0o0.OoooOOo = i5;
        Oooo0o0(iArr[0], i6, i, i2, -1);
        for (int i8 = 1; i8 < iArr.length; i8++) {
            int i9 = i8 - 1;
            Oooo0o0(iArr[i8], i6, iArr[i9], i7, -1);
            Oooo0o0(iArr[i9], i7, iArr[i8], i6, -1);
            if (fArr != null) {
                OoooooO(iArr[i8]).OooO0o0.OoooOOO = fArr[i8];
            }
        }
        Oooo0o0(iArr[iArr.length - 1], i7, i3, i4, -1);
    }

    public void OooooOO(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        OooooO0(i, i2, i3, i4, iArr, fArr, i5, 6, 7);
    }

    public void OooooOo(int i, int i2, int i3, int i4, int[] iArr, float[] fArr, int i5) {
        if (iArr.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null && fArr.length != iArr.length) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
        if (fArr != null) {
            OoooooO(iArr[0]).OooO0o0.o000oOoO = fArr[0];
        }
        OoooooO(iArr[0]).OooO0o0.OoooOo0 = i5;
        Oooo0o0(iArr[0], 3, i, i2, 0);
        for (int i6 = 1; i6 < iArr.length; i6++) {
            int i7 = i6 - 1;
            Oooo0o0(iArr[i6], 3, iArr[i7], 4, 0);
            Oooo0o0(iArr[i7], 4, iArr[i6], 3, 0);
            if (fArr != null) {
                OoooooO(iArr[i6]).OooO0o0.o000oOoO = fArr[i6];
            }
        }
        Oooo0o0(iArr[iArr.length - 1], 4, i3, i4, 0);
    }

    public final OooO00o Oooooo(Context context, AttributeSet attributeSet, boolean z) {
        OooO00o oooO00o = new OooO00o();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z ? OooOO0O.OooO0OO.o00OoO0o : OooOO0O.OooO0OO.OooOOO0);
        o00000OO(oooO00o, typedArrayObtainStyledAttributes, z);
        typedArrayObtainStyledAttributes.recycle();
        return oooO00o;
    }

    public void Oooooo0(C5002q7 c5002q7, int... iArr) {
        HashSet hashSet;
        Set<Integer> setKeySet = this.OooO0oo.keySet();
        if (iArr.length != 0) {
            hashSet = new HashSet();
            for (int i : iArr) {
                hashSet.add(Integer.valueOf(i));
            }
        } else {
            hashSet = new HashSet(setKeySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            OooO00o oooO00o = this.OooO0oo.get(num);
            if (oooO00o != null) {
                sb.append("<Constraint id=");
                sb.append(num);
                sb.append(" \n");
                oooO00o.OooO0o0.OooO0O0(c5002q7, sb);
                sb.append("/>\n");
            }
        }
        System.out.println(sb.toString());
    }

    public final OooO00o OoooooO(int i) {
        if (!this.OooO0oo.containsKey(Integer.valueOf(i))) {
            this.OooO0oo.put(Integer.valueOf(i), new OooO00o());
        }
        return this.OooO0oo.get(Integer.valueOf(i));
    }

    public boolean Ooooooo(int i) {
        return OoooooO(i).OooO0o.OooOOO0;
    }

    public void o000(int i, int i2, int i3) {
        OooO00o oooO00oOoooooO = OoooooO(i);
        switch (i2) {
            case 1:
                oooO00oOoooooO.OooO0o0.Oooo00o = i3;
                return;
            case 2:
                oooO00oOoooooO.OooO0o0.Oooo0 = i3;
                return;
            case 3:
                oooO00oOoooooO.OooO0o0.Oooo0O0 = i3;
                return;
            case 4:
                oooO00oOoooooO.OooO0o0.Oooo0OO = i3;
                return;
            case 5:
                oooO00oOoooooO.OooO0o0.Oooo0oO = i3;
                return;
            case 6:
                oooO00oOoooooO.OooO0o0.Oooo0o = i3;
                return;
            case 7:
                oooO00oOoooooO.OooO0o0.Oooo0o0 = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void o0000(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        OooO0o oooO0o;
        int i6;
        if (this.OooO0oo.containsKey(Integer.valueOf(i))) {
            OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(i));
            if (oooO00o == null) {
                return;
            }
            OooO0O0 oooO0O0 = oooO00o.OooO0o0;
            int i7 = oooO0O0.OooOOOO;
            int i8 = oooO0O0.OooOOOo;
            if (i7 != -1 || i8 != -1) {
                if (i7 == -1 || i8 == -1) {
                    i2 = oooO0O0.OooOOo0;
                    if (i2 != -1) {
                        i3 = 4;
                        i4 = 0;
                        i5 = 4;
                        oooO0o = this;
                        i6 = i7;
                    } else {
                        i2 = oooO0O0.OooOOO;
                        if (i2 != -1) {
                            i3 = 3;
                            i4 = 0;
                            i5 = 3;
                            oooO0o = this;
                            i6 = i8;
                        }
                    }
                } else {
                    i4 = 0;
                    oooO0o = this;
                    oooO0o.Oooo0o0(i7, 4, i8, 3, 0);
                    i3 = 4;
                    i5 = 3;
                    i6 = i8;
                    i2 = i7;
                }
                oooO0o.Oooo0o0(i6, i5, i2, i3, i4);
            }
        }
        Oooo000(i, 3);
        Oooo000(i, 4);
    }

    public void o00000(OooO00o oooO00o, String str) {
        String[] strArrSplit = str.split(",");
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].split("=");
            if (strArrSplit2.length != 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(" Unable to parse ");
                sb.append(strArrSplit[i]);
            } else {
                oooO00o.OooOOo0(strArrSplit2[0], Float.parseFloat(strArrSplit2[1]));
            }
        }
    }

    public void o00000O(OooO00o oooO00o, String str) {
        String[] strArrO000Oo0O = o000Oo0O(str);
        for (int i = 0; i < strArrO000Oo0O.length; i++) {
            String[] strArrSplit = strArrO000Oo0O[i].split("=");
            StringBuilder sb = new StringBuilder();
            sb.append(" Unable to parse ");
            sb.append(strArrO000Oo0O[i]);
            oooO00o.OooOOoo(strArrSplit[0], strArrSplit[1]);
        }
    }

    public void o00000O0(OooO00o oooO00o, String str) {
        String[] strArrSplit = str.split(",");
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].split("=");
            if (strArrSplit2.length != 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(" Unable to parse ");
                sb.append(strArrSplit[i]);
            } else {
                oooO00o.OooOOo0(strArrSplit2[0], Integer.decode(strArrSplit2[1]).intValue());
            }
        }
    }

    public final void o00000OO(OooO00o oooO00o, TypedArray typedArray, boolean z) {
        OooO0OO oooO0OO;
        String string;
        OooO0OO oooO0OO2;
        StringBuilder sb;
        String str;
        if (z) {
            o00000Oo(oooO00o, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArray.getIndex(i);
            if (index != OooOO0O.OooO0OO.OooOOOO && OooOO0O.OooO0OO.Oooo0OO != index && OooOO0O.OooO0OO.Oooo0o0 != index) {
                oooO00o.OooO0Oo.OooO00o = true;
                oooO00o.OooO0o0.OooO0O0 = true;
                oooO00o.OooO0OO.OooO00o = true;
                oooO00o.OooO0o.OooO00o = true;
            }
            switch (OoooOOo.get(index)) {
                case 1:
                    OooO0O0 oooO0O0 = oooO00o.OooO0o0;
                    oooO0O0.OooOOo = oo0o0Oo(typedArray, index, oooO0O0.OooOOo);
                    continue;
                    break;
                case 2:
                    OooO0O0 oooO0O1 = oooO00o.OooO0o0;
                    oooO0O1.Oooo0OO = typedArray.getDimensionPixelSize(index, oooO0O1.Oooo0OO);
                    continue;
                    break;
                case 3:
                    OooO0O0 oooO0O2 = oooO00o.OooO0o0;
                    oooO0O2.OooOOo0 = oo0o0Oo(typedArray, index, oooO0O2.OooOOo0);
                    continue;
                    break;
                case 4:
                    OooO0O0 oooO0O3 = oooO00o.OooO0o0;
                    oooO0O3.OooOOOo = oo0o0Oo(typedArray, index, oooO0O3.OooOOOo);
                    continue;
                    break;
                case 5:
                    oooO00o.OooO0o0.OooOoOO = typedArray.getString(index);
                    continue;
                    break;
                case 6:
                    OooO0O0 oooO0O4 = oooO00o.OooO0o0;
                    oooO0O4.OooOooo = typedArray.getDimensionPixelOffset(index, oooO0O4.OooOooo);
                    continue;
                    break;
                case 7:
                    OooO0O0 oooO0O5 = oooO00o.OooO0o0;
                    oooO0O5.Oooo000 = typedArray.getDimensionPixelOffset(index, oooO0O5.Oooo000);
                    continue;
                    break;
                case 8:
                    OooO0O0 oooO0O6 = oooO00o.OooO0o0;
                    oooO0O6.Oooo0o0 = typedArray.getDimensionPixelSize(index, oooO0O6.Oooo0o0);
                    continue;
                    break;
                case 9:
                    OooO0O0 oooO0O7 = oooO00o.OooO0o0;
                    oooO0O7.OooOo = oo0o0Oo(typedArray, index, oooO0O7.OooOo);
                    continue;
                    break;
                case 10:
                    OooO0O0 oooO0O8 = oooO00o.OooO0o0;
                    oooO0O8.OooOo0o = oo0o0Oo(typedArray, index, oooO0O8.OooOo0o);
                    continue;
                    break;
                case 11:
                    OooO0O0 oooO0O9 = oooO00o.OooO0o0;
                    oooO0O9.OoooO0 = typedArray.getDimensionPixelSize(index, oooO0O9.OoooO0);
                    continue;
                    break;
                case 12:
                    OooO0O0 oooO0O10 = oooO00o.OooO0o0;
                    oooO0O10.OoooO0O = typedArray.getDimensionPixelSize(index, oooO0O10.OoooO0O);
                    continue;
                    break;
                case 13:
                    OooO0O0 oooO0O11 = oooO00o.OooO0o0;
                    oooO0O11.Oooo0oo = typedArray.getDimensionPixelSize(index, oooO0O11.Oooo0oo);
                    continue;
                    break;
                case 14:
                    OooO0O0 oooO0O12 = oooO00o.OooO0o0;
                    oooO0O12.OoooO00 = typedArray.getDimensionPixelSize(index, oooO0O12.OoooO00);
                    continue;
                    break;
                case 15:
                    OooO0O0 oooO0O13 = oooO00o.OooO0o0;
                    oooO0O13.OoooO = typedArray.getDimensionPixelSize(index, oooO0O13.OoooO);
                    continue;
                    break;
                case 16:
                    OooO0O0 oooO0O14 = oooO00o.OooO0o0;
                    oooO0O14.Oooo = typedArray.getDimensionPixelSize(index, oooO0O14.Oooo);
                    continue;
                    break;
                case 17:
                    OooO0O0 oooO0O15 = oooO00o.OooO0o0;
                    oooO0O15.OooO0o = typedArray.getDimensionPixelOffset(index, oooO0O15.OooO0o);
                    continue;
                    break;
                case 18:
                    OooO0O0 oooO0O16 = oooO00o.OooO0o0;
                    oooO0O16.OooO0oO = typedArray.getDimensionPixelOffset(index, oooO0O16.OooO0oO);
                    continue;
                    break;
                case 19:
                    OooO0O0 oooO0O17 = oooO00o.OooO0o0;
                    oooO0O17.OooO0oo = typedArray.getFloat(index, oooO0O17.OooO0oo);
                    continue;
                    break;
                case 20:
                    OooO0O0 oooO0O18 = oooO00o.OooO0o0;
                    oooO0O18.OooOoO0 = typedArray.getFloat(index, oooO0O18.OooOoO0);
                    continue;
                    break;
                case 21:
                    OooO0O0 oooO0O19 = oooO00o.OooO0o0;
                    oooO0O19.OooO0o0 = typedArray.getLayoutDimension(index, oooO0O19.OooO0o0);
                    continue;
                    break;
                case 22:
                    C0214OooO0Oo c0214OooO0Oo = oooO00o.OooO0OO;
                    c0214OooO0Oo.OooO0O0 = typedArray.getInt(index, c0214OooO0Oo.OooO0O0);
                    C0214OooO0Oo c0214OooO0Oo2 = oooO00o.OooO0OO;
                    c0214OooO0Oo2.OooO0O0 = o000oOoO[c0214OooO0Oo2.OooO0O0];
                    continue;
                    break;
                case 23:
                    OooO0O0 oooO0O20 = oooO00o.OooO0o0;
                    oooO0O20.OooO0Oo = typedArray.getLayoutDimension(index, oooO0O20.OooO0Oo);
                    continue;
                    break;
                case 24:
                    OooO0O0 oooO0O21 = oooO00o.OooO0o0;
                    oooO0O21.Oooo00o = typedArray.getDimensionPixelSize(index, oooO0O21.Oooo00o);
                    continue;
                    break;
                case 25:
                    OooO0O0 oooO0O22 = oooO00o.OooO0o0;
                    oooO0O22.OooOO0 = oo0o0Oo(typedArray, index, oooO0O22.OooOO0);
                    continue;
                    break;
                case 26:
                    OooO0O0 oooO0O23 = oooO00o.OooO0o0;
                    oooO0O23.OooOO0O = oo0o0Oo(typedArray, index, oooO0O23.OooOO0O);
                    continue;
                    break;
                case 27:
                    OooO0O0 oooO0O24 = oooO00o.OooO0o0;
                    oooO0O24.Oooo00O = typedArray.getInt(index, oooO0O24.Oooo00O);
                    continue;
                    break;
                case 28:
                    OooO0O0 oooO0O25 = oooO00o.OooO0o0;
                    oooO0O25.Oooo0 = typedArray.getDimensionPixelSize(index, oooO0O25.Oooo0);
                    continue;
                    break;
                case 29:
                    OooO0O0 oooO0O26 = oooO00o.OooO0o0;
                    oooO0O26.OooOO0o = oo0o0Oo(typedArray, index, oooO0O26.OooOO0o);
                    continue;
                    break;
                case 30:
                    OooO0O0 oooO0O27 = oooO00o.OooO0o0;
                    oooO0O27.OooOOO0 = oo0o0Oo(typedArray, index, oooO0O27.OooOOO0);
                    continue;
                    break;
                case 31:
                    OooO0O0 oooO0O28 = oooO00o.OooO0o0;
                    oooO0O28.Oooo0o = typedArray.getDimensionPixelSize(index, oooO0O28.Oooo0o);
                    continue;
                    break;
                case 32:
                    OooO0O0 oooO0O29 = oooO00o.OooO0o0;
                    oooO0O29.OooOo0 = oo0o0Oo(typedArray, index, oooO0O29.OooOo0);
                    continue;
                    break;
                case 33:
                    OooO0O0 oooO0O30 = oooO00o.OooO0o0;
                    oooO0O30.OooOo0O = oo0o0Oo(typedArray, index, oooO0O30.OooOo0O);
                    continue;
                    break;
                case 34:
                    OooO0O0 oooO0O31 = oooO00o.OooO0o0;
                    oooO0O31.Oooo0O0 = typedArray.getDimensionPixelSize(index, oooO0O31.Oooo0O0);
                    continue;
                    break;
                case 35:
                    OooO0O0 oooO0O32 = oooO00o.OooO0o0;
                    oooO0O32.OooOOOO = oo0o0Oo(typedArray, index, oooO0O32.OooOOOO);
                    continue;
                    break;
                case 36:
                    OooO0O0 oooO0O33 = oooO00o.OooO0o0;
                    oooO0O33.OooOOO = oo0o0Oo(typedArray, index, oooO0O33.OooOOO);
                    continue;
                    break;
                case 37:
                    OooO0O0 oooO0O34 = oooO00o.OooO0o0;
                    oooO0O34.OooOoO = typedArray.getFloat(index, oooO0O34.OooOoO);
                    continue;
                    break;
                case 38:
                    oooO00o.OooO00o = typedArray.getResourceId(index, oooO00o.OooO00o);
                    continue;
                    break;
                case 39:
                    OooO0O0 oooO0O35 = oooO00o.OooO0o0;
                    oooO0O35.OoooOOO = typedArray.getFloat(index, oooO0O35.OoooOOO);
                    continue;
                    break;
                case 40:
                    OooO0O0 oooO0O36 = oooO00o.OooO0o0;
                    oooO0O36.o000oOoO = typedArray.getFloat(index, oooO0O36.o000oOoO);
                    continue;
                    break;
                case 41:
                    OooO0O0 oooO0O37 = oooO00o.OooO0o0;
                    oooO0O37.OoooOOo = typedArray.getInt(index, oooO0O37.OoooOOo);
                    continue;
                    break;
                case 42:
                    OooO0O0 oooO0O38 = oooO00o.OooO0o0;
                    oooO0O38.OoooOo0 = typedArray.getInt(index, oooO0O38.OoooOo0);
                    continue;
                    break;
                case 43:
                    C0214OooO0Oo c0214OooO0Oo3 = oooO00o.OooO0OO;
                    c0214OooO0Oo3.OooO0Oo = typedArray.getFloat(index, c0214OooO0Oo3.OooO0Oo);
                    continue;
                    break;
                case 44:
                    C0215OooO0o0 c0215OooO0o0 = oooO00o.OooO0o;
                    c0215OooO0o0.OooOOO0 = true;
                    c0215OooO0o0.OooOOO = typedArray.getDimension(index, c0215OooO0o0.OooOOO);
                    continue;
                    break;
                case 45:
                    C0215OooO0o0 c0215OooO0o1 = oooO00o.OooO0o;
                    c0215OooO0o1.OooO0OO = typedArray.getFloat(index, c0215OooO0o1.OooO0OO);
                    continue;
                    break;
                case 46:
                    C0215OooO0o0 c0215OooO0o2 = oooO00o.OooO0o;
                    c0215OooO0o2.OooO0Oo = typedArray.getFloat(index, c0215OooO0o2.OooO0Oo);
                    continue;
                    break;
                case 47:
                    C0215OooO0o0 c0215OooO0o3 = oooO00o.OooO0o;
                    c0215OooO0o3.OooO0o0 = typedArray.getFloat(index, c0215OooO0o3.OooO0o0);
                    continue;
                    break;
                case 48:
                    C0215OooO0o0 c0215OooO0o4 = oooO00o.OooO0o;
                    c0215OooO0o4.OooO0o = typedArray.getFloat(index, c0215OooO0o4.OooO0o);
                    continue;
                    break;
                case 49:
                    C0215OooO0o0 c0215OooO0o5 = oooO00o.OooO0o;
                    c0215OooO0o5.OooO0oO = typedArray.getDimension(index, c0215OooO0o5.OooO0oO);
                    continue;
                    break;
                case 50:
                    C0215OooO0o0 c0215OooO0o6 = oooO00o.OooO0o;
                    c0215OooO0o6.OooO0oo = typedArray.getDimension(index, c0215OooO0o6.OooO0oo);
                    continue;
                    break;
                case 51:
                    C0215OooO0o0 c0215OooO0o7 = oooO00o.OooO0o;
                    c0215OooO0o7.OooOO0 = typedArray.getDimension(index, c0215OooO0o7.OooOO0);
                    continue;
                    break;
                case 52:
                    C0215OooO0o0 c0215OooO0o8 = oooO00o.OooO0o;
                    c0215OooO0o8.OooOO0O = typedArray.getDimension(index, c0215OooO0o8.OooOO0O);
                    continue;
                    break;
                case 53:
                    C0215OooO0o0 c0215OooO0o9 = oooO00o.OooO0o;
                    c0215OooO0o9.OooOO0o = typedArray.getDimension(index, c0215OooO0o9.OooOO0o);
                    continue;
                    break;
                case 54:
                    OooO0O0 oooO0O39 = oooO00o.OooO0o0;
                    oooO0O39.OoooOoO = typedArray.getInt(index, oooO0O39.OoooOoO);
                    continue;
                    break;
                case 55:
                    OooO0O0 oooO0O40 = oooO00o.OooO0o0;
                    oooO0O40.OoooOoo = typedArray.getInt(index, oooO0O40.OoooOoo);
                    continue;
                    break;
                case 56:
                    OooO0O0 oooO0O41 = oooO00o.OooO0o0;
                    oooO0O41.Ooooo00 = typedArray.getDimensionPixelSize(index, oooO0O41.Ooooo00);
                    continue;
                    break;
                case o0000OoO /* 57 */:
                    OooO0O0 oooO0O42 = oooO00o.OooO0o0;
                    oooO0O42.Ooooo0o = typedArray.getDimensionPixelSize(index, oooO0O42.Ooooo0o);
                    continue;
                    break;
                case o0000o0 /* 58 */:
                    OooO0O0 oooO0O43 = oooO00o.OooO0o0;
                    oooO0O43.OooooO0 = typedArray.getDimensionPixelSize(index, oooO0O43.OooooO0);
                    continue;
                    break;
                case 59:
                    OooO0O0 oooO0O44 = oooO00o.OooO0o0;
                    oooO0O44.OooooOO = typedArray.getDimensionPixelSize(index, oooO0O44.OooooOO);
                    continue;
                    break;
                case 60:
                    C0215OooO0o0 c0215OooO0o10 = oooO00o.OooO0o;
                    c0215OooO0o10.OooO0O0 = typedArray.getFloat(index, c0215OooO0o10.OooO0O0);
                    continue;
                    break;
                case 61:
                    OooO0O0 oooO0O45 = oooO00o.OooO0o0;
                    oooO0O45.OooOoo0 = oo0o0Oo(typedArray, index, oooO0O45.OooOoo0);
                    continue;
                    break;
                case 62:
                    OooO0O0 oooO0O46 = oooO00o.OooO0o0;
                    oooO0O46.OooOoo = typedArray.getDimensionPixelSize(index, oooO0O46.OooOoo);
                    continue;
                    break;
                case 63:
                    OooO0O0 oooO0O47 = oooO00o.OooO0o0;
                    oooO0O47.OooOooO = typedArray.getFloat(index, oooO0O47.OooOooO);
                    continue;
                    break;
                case 64:
                    OooO0OO oooO0OO3 = oooO00o.OooO0Oo;
                    oooO0OO3.OooO0O0 = oo0o0Oo(typedArray, index, oooO0OO3.OooO0O0);
                    continue;
                    break;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        oooO0OO = oooO00o.OooO0Oo;
                        string = typedArray.getString(index);
                    } else {
                        oooO0OO = oooO00o.OooO0Oo;
                        string = C3699oOOoO.OooOOOO[typedArray.getInteger(index, 0)];
                    }
                    oooO0OO.OooO0Oo = string;
                    continue;
                    break;
                case 66:
                    oooO00o.OooO0Oo.OooO0o = typedArray.getInt(index, 0);
                    continue;
                    break;
                case 67:
                    OooO0OO oooO0OO4 = oooO00o.OooO0Oo;
                    oooO0OO4.OooO = typedArray.getFloat(index, oooO0OO4.OooO);
                    continue;
                    break;
                case 68:
                    C0214OooO0Oo c0214OooO0Oo4 = oooO00o.OooO0OO;
                    c0214OooO0Oo4.OooO0o0 = typedArray.getFloat(index, c0214OooO0Oo4.OooO0o0);
                    continue;
                    break;
                case 69:
                    oooO00o.OooO0o0.OooooOo = typedArray.getFloat(index, 1.0f);
                    continue;
                    break;
                case 70:
                    oooO00o.OooO0o0.Oooooo0 = typedArray.getFloat(index, 1.0f);
                    continue;
                    break;
                case 71:
                    continue;
                    break;
                case 72:
                    OooO0O0 oooO0O48 = oooO00o.OooO0o0;
                    oooO0O48.Oooooo = typedArray.getInt(index, oooO0O48.Oooooo);
                    continue;
                    break;
                case 73:
                    OooO0O0 oooO0O49 = oooO00o.OooO0o0;
                    oooO0O49.OoooooO = typedArray.getDimensionPixelSize(index, oooO0O49.OoooooO);
                    continue;
                    break;
                case 74:
                    oooO00o.OooO0o0.ooOO = typedArray.getString(index);
                    continue;
                    break;
                case 75:
                    OooO0O0 oooO0O50 = oooO00o.OooO0o0;
                    oooO0O50.o00o0O = typedArray.getBoolean(index, oooO0O50.o00o0O);
                    continue;
                    break;
                case 76:
                    OooO0OO oooO0OO5 = oooO00o.OooO0Oo;
                    oooO0OO5.OooO0o0 = typedArray.getInt(index, oooO0OO5.OooO0o0);
                    continue;
                    break;
                case 77:
                    oooO00o.OooO0o0.o00O0O = typedArray.getString(index);
                    continue;
                    break;
                case 78:
                    C0214OooO0Oo c0214OooO0Oo5 = oooO00o.OooO0OO;
                    c0214OooO0Oo5.OooO0OO = typedArray.getInt(index, c0214OooO0Oo5.OooO0OO);
                    continue;
                    break;
                case 79:
                    OooO0OO oooO0OO6 = oooO00o.OooO0Oo;
                    oooO0OO6.OooO0oO = typedArray.getFloat(index, oooO0OO6.OooO0oO);
                    continue;
                    break;
                case 80:
                    OooO0O0 oooO0O51 = oooO00o.OooO0o0;
                    oooO0O51.o00Oo0 = typedArray.getBoolean(index, oooO0O51.o00Oo0);
                    continue;
                    break;
                case 81:
                    OooO0O0 oooO0O52 = oooO00o.OooO0o0;
                    oooO0O52.o00Ooo = typedArray.getBoolean(index, oooO0O52.o00Ooo);
                    continue;
                    break;
                case 82:
                    OooO0OO oooO0OO7 = oooO00o.OooO0Oo;
                    oooO0OO7.OooO0OO = typedArray.getInteger(index, oooO0OO7.OooO0OO);
                    continue;
                    break;
                case 83:
                    C0215OooO0o0 c0215OooO0o11 = oooO00o.OooO0o;
                    c0215OooO0o11.OooO = oo0o0Oo(typedArray, index, c0215OooO0o11.OooO);
                    continue;
                    break;
                case 84:
                    OooO0OO oooO0OO8 = oooO00o.OooO0Oo;
                    oooO0OO8.OooOO0O = typedArray.getInteger(index, oooO0OO8.OooOO0O);
                    continue;
                    break;
                case 85:
                    OooO0OO oooO0OO9 = oooO00o.OooO0Oo;
                    oooO0OO9.OooOO0 = typedArray.getFloat(index, oooO0OO9.OooOO0);
                    continue;
                    break;
                case 86:
                    int i2 = typedArray.peekValue(index).type;
                    if (i2 == 1) {
                        oooO00o.OooO0Oo.OooOOO = typedArray.getResourceId(index, -1);
                        oooO0OO2 = oooO00o.OooO0Oo;
                        if (oooO0OO2.OooOOO != -1) {
                            oooO0OO2.OooOOO0 = -2;
                        } else {
                            continue;
                        }
                    } else if (i2 == 3) {
                        oooO00o.OooO0Oo.OooOO0o = typedArray.getString(index);
                        if (oooO00o.OooO0Oo.OooOO0o.indexOf("/") > 0) {
                            oooO00o.OooO0Oo.OooOOO = typedArray.getResourceId(index, -1);
                            oooO0OO2 = oooO00o.OooO0Oo;
                            oooO0OO2.OooOOO0 = -2;
                        } else {
                            oooO00o.OooO0Oo.OooOOO0 = -1;
                        }
                    } else {
                        OooO0OO oooO0OO10 = oooO00o.OooO0Oo;
                        oooO0OO10.OooOOO0 = typedArray.getInteger(index, oooO0OO10.OooOOO);
                    }
                    break;
                case 87:
                    sb = new StringBuilder();
                    str = "unused attribute 0x";
                    break;
                case 88:
                case 89:
                case 90:
                default:
                    sb = new StringBuilder();
                    str = "Unknown attribute 0x";
                    break;
                case 91:
                    OooO0O0 oooO0O53 = oooO00o.OooO0o0;
                    oooO0O53.OooOOoo = oo0o0Oo(typedArray, index, oooO0O53.OooOOoo);
                    continue;
                    break;
                case 92:
                    OooO0O0 oooO0O54 = oooO00o.OooO0o0;
                    oooO0O54.OooOo00 = oo0o0Oo(typedArray, index, oooO0O54.OooOo00);
                    continue;
                    break;
                case o000Oo /* 93 */:
                    OooO0O0 oooO0O55 = oooO00o.OooO0o0;
                    oooO0O55.Oooo0oO = typedArray.getDimensionPixelSize(index, oooO0O55.Oooo0oO);
                    continue;
                    break;
                case 94:
                    OooO0O0 oooO0O56 = oooO00o.OooO0o0;
                    oooO0O56.OoooOO0 = typedArray.getDimensionPixelSize(index, oooO0O56.OoooOO0);
                    continue;
                    break;
                case o000OoOo /* 95 */:
                    o000000(oooO00o.OooO0o0, typedArray, index, 0);
                    continue;
                    break;
                case 96:
                    o000000(oooO00o.OooO0o0, typedArray, index, 1);
                    continue;
                    break;
                case o000OooO /* 97 */:
                    OooO0O0 oooO0O57 = oooO00o.OooO0o0;
                    oooO0O57.o00ooo = typedArray.getInt(index, oooO0O57.o00ooo);
                    continue;
                    break;
            }
            sb.append(str);
            sb.append(Integer.toHexString(index));
            sb.append("   ");
            sb.append(OoooOOo.get(index));
        }
        OooO0O0 oooO0O58 = oooO00o.OooO0o0;
        if (oooO0O58.ooOO != null) {
            oooO0O58.o0OoOo0 = null;
        }
    }

    public void o00000o0(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = constraintLayout.getChildAt(i);
            ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) childAt.getLayoutParams();
            int id = childAt.getId();
            if (this.OooO0oO && id == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!this.OooO0oo.containsKey(Integer.valueOf(id))) {
                this.OooO0oo.put(Integer.valueOf(id), new OooO00o());
            }
            OooO00o oooO00o = this.OooO0oo.get(Integer.valueOf(id));
            if (oooO00o != null) {
                if (!oooO00o.OooO0o0.OooO0O0) {
                    oooO00o.OooOO0O(id, oooO0O0);
                    if (childAt instanceof androidx.constraintlayout.widget.OooO0OO) {
                        oooO00o.OooO0o0.o0OoOo0 = ((androidx.constraintlayout.widget.OooO0OO) childAt).getReferencedIds();
                        if (childAt instanceof androidx.constraintlayout.widget.OooO00o) {
                            androidx.constraintlayout.widget.OooO00o oooO00o2 = (androidx.constraintlayout.widget.OooO00o) childAt;
                            oooO00o.OooO0o0.o00o0O = oooO00o2.getAllowsGoneWidget();
                            oooO00o.OooO0o0.Oooooo = oooO00o2.getType();
                            oooO00o.OooO0o0.OoooooO = oooO00o2.getMargin();
                        }
                    }
                    oooO00o.OooO0o0.OooO0O0 = true;
                }
                C0214OooO0Oo c0214OooO0Oo = oooO00o.OooO0OO;
                if (!c0214OooO0Oo.OooO00o) {
                    c0214OooO0Oo.OooO0O0 = childAt.getVisibility();
                    oooO00o.OooO0OO.OooO0Oo = childAt.getAlpha();
                    oooO00o.OooO0OO.OooO00o = true;
                }
                C0215OooO0o0 c0215OooO0o0 = oooO00o.OooO0o;
                if (!c0215OooO0o0.OooO00o) {
                    c0215OooO0o0.OooO00o = true;
                    c0215OooO0o0.OooO0O0 = childAt.getRotation();
                    oooO00o.OooO0o.OooO0OO = childAt.getRotationX();
                    oooO00o.OooO0o.OooO0Oo = childAt.getRotationY();
                    oooO00o.OooO0o.OooO0o0 = childAt.getScaleX();
                    oooO00o.OooO0o.OooO0o = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (pivotX != 0.0d || pivotY != 0.0d) {
                        C0215OooO0o0 c0215OooO0o1 = oooO00o.OooO0o;
                        c0215OooO0o1.OooO0oO = pivotX;
                        c0215OooO0o1.OooO0oo = pivotY;
                    }
                    oooO00o.OooO0o.OooOO0 = childAt.getTranslationX();
                    oooO00o.OooO0o.OooOO0O = childAt.getTranslationY();
                    oooO00o.OooO0o.OooOO0o = childAt.getTranslationZ();
                    C0215OooO0o0 c0215OooO0o2 = oooO00o.OooO0o;
                    if (c0215OooO0o2.OooOOO0) {
                        c0215OooO0o2.OooOOO = childAt.getElevation();
                    }
                }
            }
        }
    }

    public void o00000oO(String str) {
        this.OooO0o.remove(str);
    }

    public void o00000oo(int i) {
        OooO00o oooO00o;
        int i2;
        int i3;
        int i4;
        int i5;
        OooO0o oooO0o;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        OooO0o oooO0o2;
        int i12;
        if (!this.OooO0oo.containsKey(Integer.valueOf(i)) || (oooO00o = this.OooO0oo.get(Integer.valueOf(i))) == null) {
            return;
        }
        OooO0O0 oooO0O0 = oooO00o.OooO0o0;
        int i13 = oooO0O0.OooOO0O;
        int i14 = oooO0O0.OooOO0o;
        if (i13 == -1 && i14 == -1) {
            int i15 = oooO0O0.OooOo0;
            int i16 = oooO0O0.OooOo0o;
            if (i15 != -1 || i16 != -1) {
                if (i15 != -1 && i16 != -1) {
                    i10 = 0;
                    oooO0o2 = this;
                    oooO0o2.Oooo0o0(i15, 7, i16, 6, 0);
                    i9 = 7;
                    i11 = 6;
                    i12 = i16;
                    i8 = i13;
                } else if (i16 != -1) {
                    i8 = oooO0O0.OooOOO0;
                    if (i8 != -1) {
                        i9 = 7;
                        i10 = 0;
                        i11 = 7;
                        oooO0o2 = this;
                        i12 = i13;
                    } else {
                        i8 = oooO0O0.OooOO0;
                        if (i8 != -1) {
                            i9 = 6;
                            i10 = 0;
                            i11 = 6;
                            oooO0o2 = this;
                            i12 = i16;
                        }
                    }
                }
                oooO0o2.Oooo0o0(i12, i11, i8, i9, i10);
            }
            Oooo000(i, 6);
            i7 = 7;
        } else {
            if (i13 == -1 || i14 == -1) {
                i2 = oooO0O0.OooOOO0;
                if (i2 != -1) {
                    i3 = 2;
                    i4 = 0;
                    i5 = 2;
                    oooO0o = this;
                    i6 = i13;
                } else {
                    i2 = oooO0O0.OooOO0;
                    if (i2 != -1) {
                        i3 = 1;
                        i4 = 0;
                        i5 = 1;
                        oooO0o = this;
                        i6 = i14;
                    }
                    Oooo000(i, 1);
                    i7 = 2;
                }
            } else {
                i4 = 0;
                oooO0o = this;
                oooO0o.Oooo0o0(i13, 2, i14, 1, 0);
                i3 = 2;
                i5 = 1;
                i6 = i14;
                i2 = i13;
            }
            oooO0o.Oooo0o0(i6, i5, i2, i3, i4);
            Oooo000(i, 1);
            i7 = 2;
        }
        Oooo000(i, i7);
    }

    public void o0000O0(int i, String str, int i2) {
        OoooooO(i).OooOOOo(str, i2);
    }

    public void o0000O00(int i, float f) {
        OoooooO(i).OooO0OO.OooO0Oo = f;
    }

    public void o0000OO(int i, String str) {
        OoooooO(i).OooO0o0.OooOoOO = str;
    }

    public void o0000OOO(int i, int i2) {
        OoooooO(i).OooO0o0.OooOooo = i2;
    }

    public void o0000OOo(int i, int i2) {
        OoooooO(i).OooO0o0.Oooo000 = i2;
    }

    public void o0000Oo(int i, String str, float f) {
        OoooooO(i).OooOOo0(str, f);
    }

    public void o0000Oo0(int i, float f) {
        OoooooO(i).OooO0o.OooOOO = f;
        OoooooO(i).OooO0o.OooOOO0 = true;
    }

    public void o0000OoO(boolean z) {
        this.OooO0oO = z;
    }

    public void o0000Ooo(OooO0o oooO0o) {
        for (Integer num : oooO0o.OooO0oo.keySet()) {
            num.intValue();
            OooO00o oooO00o = oooO0o.OooO0oo.get(num);
            if (!this.OooO0oo.containsKey(num)) {
                this.OooO0oo.put(num, new OooO00o());
            }
            OooO00o oooO00o2 = this.OooO0oo.get(num);
            if (oooO00o2 != null) {
                OooO0O0 oooO0O0 = oooO00o2.OooO0o0;
                if (!oooO0O0.OooO0O0) {
                    oooO0O0.OooO00o(oooO00o.OooO0o0);
                }
                C0214OooO0Oo c0214OooO0Oo = oooO00o2.OooO0OO;
                if (!c0214OooO0Oo.OooO00o) {
                    c0214OooO0Oo.OooO00o(oooO00o.OooO0OO);
                }
                C0215OooO0o0 c0215OooO0o0 = oooO00o2.OooO0o;
                if (!c0215OooO0o0.OooO00o) {
                    c0215OooO0o0.OooO00o(oooO00o.OooO0o);
                }
                OooO0OO oooO0OO = oooO00o2.OooO0Oo;
                if (!oooO0OO.OooO00o) {
                    oooO0OO.OooO00o(oooO00o.OooO0Oo);
                }
                for (String str : oooO00o.OooO0oO.keySet()) {
                    if (!oooO00o2.OooO0oO.containsKey(str)) {
                        oooO00o2.OooO0oO.put(str, oooO00o.OooO0oO.get(str));
                    }
                }
            }
        }
    }

    public void o0000o(int i, float f) {
        OoooooO(i).OooO0o0.OooO0oo = f;
        OoooooO(i).OooO0o0.OooO0oO = -1;
        OoooooO(i).OooO0o0.OooO0o = -1;
    }

    public void o0000o0(int i, int i2, int i3) {
        OooO00o oooO00oOoooooO = OoooooO(i);
        switch (i2) {
            case 1:
                oooO00oOoooooO.OooO0o0.Oooo0oo = i3;
                return;
            case 2:
                oooO00oOoooooO.OooO0o0.OoooO00 = i3;
                return;
            case 3:
                oooO00oOoooooO.OooO0o0.Oooo = i3;
                return;
            case 4:
                oooO00oOoooooO.OooO0o0.OoooO0 = i3;
                return;
            case 5:
                oooO00oOoooooO.OooO0o0.OoooOO0 = i3;
                return;
            case 6:
                oooO00oOoooooO.OooO0o0.OoooO = i3;
                return;
            case 7:
                oooO00oOoooooO.OooO0o0.OoooO0O = i3;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void o0000o0O(int i, int i2) {
        OoooooO(i).OooO0o0.OooO0o = i2;
        OoooooO(i).OooO0o0.OooO0oO = -1;
        OoooooO(i).OooO0o0.OooO0oo = -1.0f;
    }

    public void o0000o0o(int i, int i2) {
        OoooooO(i).OooO0o0.OooO0oO = i2;
        OoooooO(i).OooO0o0.OooO0o = -1;
        OoooooO(i).OooO0o0.OooO0oo = -1.0f;
    }

    public void o0000oO(int i, int i2) {
        OoooooO(i).OooO0o0.Ooooooo = i2;
    }

    public void o0000oO0(int i, float f) {
        OoooooO(i).OooO0o0.OooOoO0 = f;
    }

    public void o0000oOO(int i, int i2) {
        OoooooO(i).OooO0o0.OoooOOo = i2;
    }

    public void o0000oOo(int i, float f) {
        OoooooO(i).OooO0o0.OoooOOO = f;
    }

    public void o0000oo(int i, boolean z) {
        OoooooO(i).OooO0o.OooOOO0 = z;
    }

    public void o0000oo0(int i, String str, int i2) {
        OoooooO(i).OooOOo(str, i2);
    }

    public void o0000ooO(int i, int i2) {
        if (i2 < 0 || i2 > 3) {
            return;
        }
        OoooooO(i).OooO0o0.o00ooo = i2;
    }

    public void o000O(int i, float f) {
        OoooooO(i).OooO0o.OooOO0o = f;
    }

    public void o000O0(int i, String str, String str2) {
        OoooooO(i).OooOOoo(str, str2);
    }

    public void o000O00(String str) {
        this.OooO0Oo = str.split(",");
        int i = 0;
        while (true) {
            String[] strArr = this.OooO0Oo;
            if (i >= strArr.length) {
                return;
            }
            strArr[i] = strArr[i].trim();
            i++;
        }
    }

    public void o000O000(int i, int... iArr) {
        OoooooO(i).OooO0o0.o0OoOo0 = iArr;
    }

    public void o000O00O(String... strArr) {
        this.OooO0Oo = strArr;
        int i = 0;
        while (true) {
            String[] strArr2 = this.OooO0Oo;
            if (i >= strArr2.length) {
                return;
            }
            strArr2[i] = strArr2[i].trim();
            i++;
        }
    }

    public void o000O0O(int i, float f) {
        OoooooO(i).OooO0o.OooO0o0 = f;
    }

    public void o000O0O0(int i, float f) {
        OoooooO(i).OooO0o.OooO0oo = f;
    }

    public void o000O0Oo(int i, float f, float f2) {
        C0215OooO0o0 c0215OooO0o0 = OoooooO(i).OooO0o;
        c0215OooO0o0.OooO0oo = f2;
        c0215OooO0o0.OooO0oO = f;
    }

    public void o000O0o(int i, float f) {
        OoooooO(i).OooO0o.OooO0OO = f;
    }

    public void o000O0o0(int i, float f, float f2) {
        C0215OooO0o0 c0215OooO0o0 = OoooooO(i).OooO0o;
        c0215OooO0o0.OooOO0 = f;
        c0215OooO0o0.OooOO0O = f2;
    }

    public void o000O0oO(int i, float f) {
        OoooooO(i).OooO0o.OooOO0 = f;
    }

    public void o000O0oo(int i, float f) {
        OoooooO(i).OooO0o.OooOO0O = f;
    }

    public void o000OO00(boolean z) {
        this.OooO00o = z;
    }

    public void o000OO0O(int i, float f) {
        OoooooO(i).OooO0o.OooO0oO = f;
    }

    public void o000OO0o(int i, int i2) {
        OoooooO(i).OooO0o0.OoooOo0 = i2;
    }

    public void o000OOO(int i, float f) {
        OoooooO(i).OooO0o0.o000oOoO = f;
    }

    public void o000OOo(OooO00o oooO00o, String str) {
        String[] strArrSplit = str.split(",");
        for (int i = 0; i < strArrSplit.length; i++) {
            String[] strArrSplit2 = strArrSplit[i].split("=");
            if (strArrSplit2.length != 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(" Unable to parse ");
                sb.append(strArrSplit[i]);
            } else {
                oooO00o.OooOOOo(strArrSplit2[0], Color.parseColor(strArrSplit2[1]));
            }
        }
    }

    public void o000OOo0(int i, int i2) {
        OoooooO(i).OooO0OO.OooO0O0 = i2;
    }

    public void o000OOoO(int i, int i2) {
        OoooooO(i).OooO0OO.OooO0OO = i2;
    }

    public void o000Oo0(int i, float f) {
        OoooooO(i).OooO0o.OooO0o = f;
    }

    public final String o000Oo00(int i) {
        switch (i) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public void o000Oo0o(Writer writer, ConstraintLayout constraintLayout, int i) throws IOException {
        writer.write("\n---------------------------------------------\n");
        if ((i & 1) == 1) {
            new C0216OooO0oO(writer, constraintLayout, i).OooO();
        } else {
            new C0009OooO0o(writer, constraintLayout, i).OooO0oO();
        }
        writer.write("\n---------------------------------------------\n");
    }

    public void o000OoO(int i, float f) {
        OoooooO(i).OooO0o.OooO0O0 = f;
    }

    public void o000Ooo(int i, float f) {
        OoooooO(i).OooO0o.OooO0Oo = f;
    }

    public void o000oOoO(int i, float f) {
        OoooooO(i).OooO0o0.OooooOo = f;
    }

    public int o00Oo0(int i) {
        return OoooooO(i).OooO0o0.OooO0o0;
    }

    public int[] o00Ooo() {
        Integer[] numArr = (Integer[]) this.OooO0oo.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = numArr[i].intValue();
        }
        return iArr;
    }

    public int o00oO0O(int i) {
        return OoooooO(i).OooO0OO.OooO0O0;
    }

    public String[] o00oO0o() {
        String[] strArr = this.OooO0Oo;
        return (String[]) Arrays.copyOf(strArr, strArr.length);
    }

    public OooO00o o00ooo(int i) {
        return OoooooO(i);
    }

    public boolean o0O0O00(String... strArr) {
        for (String str : strArr) {
            for (String str2 : this.OooO0Oo) {
                if (str2.equals(str)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void o0OO00O(Context context, XmlPullParser xmlPullParser) {
        try {
            int eventType = xmlPullParser.getEventType();
            OooO00o oooO00oOooooo = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlPullParser.getName();
                } else if (eventType == 2) {
                    switch (xmlPullParser.getName()) {
                        case "Constraint":
                            oooO00oOooooo = Oooooo(context, Xml.asAttributeSet(xmlPullParser), false);
                            break;
                        case "ConstraintOverride":
                            oooO00oOooooo = Oooooo(context, Xml.asAttributeSet(xmlPullParser), true);
                            break;
                        case "Guideline":
                            oooO00oOooooo = Oooooo(context, Xml.asAttributeSet(xmlPullParser), false);
                            OooO0O0 oooO0O0 = oooO00oOooooo.OooO0o0;
                            oooO0O0.OooO00o = true;
                            oooO0O0.OooO0O0 = true;
                            break;
                        case "Barrier":
                            oooO00oOooooo = Oooooo(context, Xml.asAttributeSet(xmlPullParser), false);
                            oooO00oOooooo.OooO0o0.Ooooooo = 1;
                            break;
                        case "PropertySet":
                            if (oooO00oOooooo == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            oooO00oOooooo.OooO0OO.OooO0O0(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Transform":
                            if (oooO00oOooooo == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            oooO00oOooooo.OooO0o.OooO0O0(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Layout":
                            if (oooO00oOooooo == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            oooO00oOooooo.OooO0o0.OooO0OO(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "Motion":
                            if (oooO00oOooooo == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            oooO00oOooooo.OooO0Oo.OooO0O0(context, Xml.asAttributeSet(xmlPullParser));
                            break;
                            break;
                        case "CustomAttribute":
                        case "CustomMethod":
                            if (oooO00oOooooo == null) {
                                throw new RuntimeException("XML parser error must be within a Constraint " + xmlPullParser.getLineNumber());
                            }
                            androidx.constraintlayout.widget.OooO0O0.OooOOo0(context, xmlPullParser, oooO00oOooooo.OooO0oO);
                            break;
                            break;
                    }
                } else if (eventType == 3) {
                    String lowerCase = xmlPullParser.getName().toLowerCase(Locale.ROOT);
                    switch (lowerCase.hashCode()) {
                        case -2075718416:
                            if (lowerCase.equals("guideline")) {
                            }
                            break;
                        case -190376483:
                            if (lowerCase.equals("constraint")) {
                            }
                            break;
                        case 426575017:
                            if (lowerCase.equals("constraintoverride")) {
                            }
                            break;
                        case 2146106725:
                            if (lowerCase.equals("constraintset")) {
                            }
                            break;
                    }
                    if (r4 == 0) {
                        return;
                    }
                    if (r4 == 1 || r4 == 2 || r4 == 3) {
                        this.OooO0oo.put(Integer.valueOf(oooO00oOooooo.OooO00o), oooO00oOooooo);
                        oooO00oOooooo = null;
                    }
                }
                eventType = xmlPullParser.next();
            }
        } catch (IOException | XmlPullParserException unused) {
        }
    }

    public boolean o0OOO0o() {
        return this.OooO00o;
    }

    public void o0Oo0oo(Context context, int i) {
        StringBuilder sb;
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    OooO00o oooO00oOooooo = Oooooo(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        oooO00oOooooo.OooO0o0.OooO00o = true;
                    }
                    this.OooO0oo.put(Integer.valueOf(oooO00oOooooo.OooO00o), oooO00oOooooo);
                }
            }
        } catch (IOException unused) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
        } catch (XmlPullParserException unused2) {
            sb = new StringBuilder();
            sb.append("Error parsing resource: ");
            sb.append(i);
        }
    }

    public void o0OoO0o(int i, float f) {
        OoooooO(i).OooO0o0.OooOoO = f;
    }

    public OooO00o o0OoOo0(int i) {
        if (this.OooO0oo.containsKey(Integer.valueOf(i))) {
            return this.OooO0oo.get(Integer.valueOf(i));
        }
        return null;
    }

    public int o0ooOO0(int i) {
        return OoooooO(i).OooO0OO.OooO0OO;
    }

    public int o0ooOOo(int i) {
        return OoooooO(i).OooO0o0.OooO0Oo;
    }

    public boolean o0ooOoO() {
        return this.OooO0oO;
    }

    public int[] oo000o(int i) {
        int[] iArr = OoooooO(i).OooO0o0.o0OoOo0;
        return iArr == null ? new int[0] : Arrays.copyOf(iArr, iArr.length);
    }

    public HashMap<String, androidx.constraintlayout.widget.OooO0O0> ooOO() {
        return this.OooO0o;
    }
}
