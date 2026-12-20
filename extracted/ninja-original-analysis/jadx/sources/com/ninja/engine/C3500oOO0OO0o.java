package com.ninja.engine;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: renamed from: com.ninja.engine.oOO0OO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3500oOO0OO0o {
    public static final boolean OooO = false;
    public static final HashMap<Pair<Integer, Integer>, String> OooO0oO;
    public static final HashMap<String, String> OooO0oo;
    public static final boolean OooOO0 = false;
    public static final String OooOO0O = "DesignTool";
    public final C2092m7 OooO00o;
    public C5002q7 OooO0O0;
    public String OooO0OO = null;
    public String OooO0Oo = null;
    public int OooO0o0 = -1;
    public int OooO0o = -1;

    static {
        HashMap<Pair<Integer, Integer>, String> map = new HashMap<>();
        OooO0oO = map;
        HashMap<String, String> map2 = new HashMap<>();
        OooO0oo = map2;
        map.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        map.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        map.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        map.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        map.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        map.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        map.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        map.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        map.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        map.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        map.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        map.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        map.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        map2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        map2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        map2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        map2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        map2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        map2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        map2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        map2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        map2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        map2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        map2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        map2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public C3500oOO0OO0o(C2092m7 c2092m7) {
        this.OooO00o = c2092m7;
    }

    public static void OooO00o(int i, androidx.constraintlayout.widget.OooO0o oooO0o, View view, HashMap<String, String> map, int i2, int i3) {
        String str = OooO0oO.get(Pair.create(Integer.valueOf(i2), Integer.valueOf(i3)));
        String str2 = map.get(str);
        if (str2 != null) {
            String str3 = OooO0oo.get(str);
            oooO0o.Oooo0o0(view.getId(), i2, Integer.parseInt(str2), i3, str3 != null ? OooOOo0(i, map.get(str3)) : 0);
        }
    }

    public static int OooOOo0(int i, String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(str.substring(0, iIndexOf)).intValue() * i) / 160.0f);
    }

    public static void OooOo(androidx.constraintlayout.widget.OooO0o oooO0o, View view, HashMap<String, String> map, int i) {
        String str = map.get(i == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str != null) {
            if (i == 0) {
                oooO0o.o0000oO0(view.getId(), Float.parseFloat(str));
            } else if (i == 1) {
                oooO0o.o0OoO0o(view.getId(), Float.parseFloat(str));
            }
        }
    }

    public static void OooOo0O(int i, androidx.constraintlayout.widget.OooO0o oooO0o, View view, HashMap<String, String> map) {
        String str = map.get("layout_editor_absoluteX");
        if (str != null) {
            oooO0o.o0000OOO(view.getId(), OooOOo0(i, str));
        }
        String str2 = map.get("layout_editor_absoluteY");
        if (str2 != null) {
            oooO0o.o0000OOo(view.getId(), OooOOo0(i, str2));
        }
    }

    public static void OooOoO0(int i, androidx.constraintlayout.widget.OooO0o oooO0o, View view, HashMap<String, String> map, int i2) {
        String str = map.get(i2 == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int iOooOOo0 = !str.equalsIgnoreCase("wrap_content") ? OooOOo0(i, str) : -2;
            int id = view.getId();
            if (i2 == 0) {
                oooO0o.OoooOOO(id, iOooOOo0);
            } else {
                oooO0o.Oooo(id, iOooOOo0);
            }
        }
    }

    public int OooO(Object obj, int i, int[] iArr) {
        Z6 z6 = this.OooO00o.Ooooooo.get((View) obj);
        if (z6 == null) {
            return 0;
        }
        return z6.OooOo(i, iArr);
    }

    public int OooO0O0(int i, String str, Object obj, float[] fArr, int i2, float[] fArr2, int i3) {
        Z6 z6;
        View view = (View) obj;
        if (i != 0) {
            C2092m7 c2092m7 = this.OooO00o;
            if (c2092m7.OoooOoO == null || view == null || (z6 = c2092m7.Ooooooo.get(view)) == null) {
                return -1;
            }
        } else {
            z6 = null;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            int iOooOo00 = this.OooO00o.OoooOoO.OooOo00() / 16;
            z6.OooO0o(fArr2, iOooOo00);
            return iOooOo00;
        }
        if (i == 2) {
            int iOooOo01 = this.OooO00o.OoooOoO.OooOo00() / 16;
            z6.OooO0o0(fArr2, null);
            return iOooOo01;
        }
        if (i != 3) {
            return -1;
        }
        this.OooO00o.OoooOoO.OooOo00();
        return z6.OooOO0o(str, fArr2, i3);
    }

    public void OooO0OO(boolean z) {
        this.OooO00o.o0ooOO0(z);
    }

    public void OooO0Oo(String str) {
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO == null) {
            c2092m7.OoooOoO = this.OooO0O0;
        }
        int iO0000oO = c2092m7.o0000oO(str);
        System.out.println(" dumping  " + str + " (" + iO0000oO + C5333v7.OooO0Oo);
        try {
            this.OooO00o.OoooOoO.OooOOOO(iO0000oO).Oooooo0(this.OooO00o.OoooOoO, new int[0]);
        } catch (Exception unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Error while dumping: ");
            sb.append(str);
            sb.append(" (");
            sb.append(iO0000oO);
            sb.append(C5333v7.OooO0Oo);
        }
    }

    public int OooO0o(Object obj, float[] fArr, int i) {
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO == null) {
            return -1;
        }
        Z6 z6 = c2092m7.Ooooooo.get(obj);
        if (z6 == null) {
            return 0;
        }
        z6.OooO0o(fArr, i);
        return i;
    }

    public int OooO0o0(Object obj, float[] fArr) {
        C5002q7 c5002q7 = this.OooO00o.OoooOoO;
        if (c5002q7 == null) {
            return -1;
        }
        int iOooOo00 = c5002q7.OooOo00() / 16;
        Z6 z6 = this.OooO00o.Ooooooo.get(obj);
        if (z6 == null) {
            return 0;
        }
        z6.OooO0o0(fArr, null);
        return iOooOo00;
    }

    public void OooO0oO(Object obj, float[] fArr) {
        C5002q7 c5002q7 = this.OooO00o.OoooOoO;
        if (c5002q7 == null) {
            return;
        }
        int iOooOo00 = c5002q7.OooOo00() / 16;
        Z6 z6 = this.OooO00o.Ooooooo.get(obj);
        if (z6 == null) {
            return;
        }
        z6.OooO0oo(fArr, iOooOo00);
    }

    public String OooO0oo() {
        int endState = this.OooO00o.getEndState();
        if (this.OooO0o == endState) {
            return this.OooO0Oo;
        }
        String strO00000 = this.OooO00o.o00000(endState);
        if (strO00000 != null) {
            this.OooO0Oo = strO00000;
            this.OooO0o = endState;
        }
        return strO00000;
    }

    public float OooOO0(Object obj, int i, float f, float f2) {
        Z6 z6;
        if ((obj instanceof View) && (z6 = this.OooO00o.Ooooooo.get((View) obj)) != null) {
            return z6.OooOoO0(i, f, f2);
        }
        return 0.0f;
    }

    public int OooOO0O(Object obj, int[] iArr, float[] fArr) {
        Z6 z6 = this.OooO00o.Ooooooo.get((View) obj);
        if (z6 == null) {
            return 0;
        }
        return z6.OooOoO(iArr, fArr);
    }

    public Object OooOO0o(int i, int i2, int i3) {
        C2092m7 c2092m7 = this.OooO00o;
        C5002q7 c5002q7 = c2092m7.OoooOoO;
        if (c5002q7 == null) {
            return null;
        }
        return c5002q7.OooOoO0(c2092m7.getContext(), i, i2, i3);
    }

    public Object OooOOO(Object obj, float f, float f2) {
        Z6 z6;
        View view = (View) obj;
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO == null) {
            return -1;
        }
        if (view == null || (z6 = c2092m7.Ooooooo.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return z6.OooOoo0(viewGroup.getWidth(), viewGroup.getHeight(), f, f2);
    }

    public Object OooOOO0(Object obj, int i, int i2) {
        if (this.OooO00o.OoooOoO == null) {
            return null;
        }
        int id = ((View) obj).getId();
        C2092m7 c2092m7 = this.OooO00o;
        return c2092m7.OoooOoO.OooOoO0(c2092m7.getContext(), i, id, i2);
    }

    public Boolean OooOOOO(Object obj, Object obj2, float f, float f2, String[] strArr, float[] fArr) {
        if (!(obj instanceof AbstractC4920ooooooOo)) {
            return Boolean.FALSE;
        }
        View view = (View) obj2;
        this.OooO00o.Ooooooo.get(view).Oooo0oO(view, (AbstractC4920ooooooOo) obj, f, f2, strArr, fArr);
        this.OooO00o.o0000OO0();
        this.OooO00o.oo000o = true;
        return Boolean.TRUE;
    }

    public float OooOOOo() {
        return this.OooO00o.getProgress();
    }

    public String OooOOo() {
        int startState = this.OooO00o.getStartState();
        if (this.OooO0o0 == startState) {
            return this.OooO0OO;
        }
        String strO00000 = this.OooO00o.o00000(startState);
        if (strO00000 != null) {
            this.OooO0OO = strO00000;
            this.OooO0o0 = startState;
        }
        return this.OooO00o.o00000(startState);
    }

    public String OooOOoo() {
        if (this.OooO0OO != null && this.OooO0Oo != null) {
            float fOooOOOo = OooOOOo();
            if (fOooOOOo <= 0.01f) {
                return this.OooO0OO;
            }
            if (fOooOOOo >= 0.99f) {
                return this.OooO0Oo;
            }
        }
        return this.OooO0OO;
    }

    public boolean OooOo0() {
        return (this.OooO0OO == null || this.OooO0Oo == null) ? false : true;
    }

    public long OooOo00() {
        return this.OooO00o.getTransitionTimeMs();
    }

    public void OooOo0o(int i, String str, Object obj, Object obj2) {
        View view = (View) obj;
        HashMap map = obj2 instanceof HashMap ? (HashMap) obj2 : new HashMap();
        int iO0000oO = this.OooO00o.o0000oO(str);
        androidx.constraintlayout.widget.OooO0o oooO0oOooOOOO = this.OooO00o.OoooOoO.OooOOOO(iO0000oO);
        if (oooO0oOooOOOO == null) {
            return;
        }
        oooO0oOooOOOO.OooOooo(view.getId());
        OooOoO0(i, oooO0oOooOOOO, view, map, 0);
        OooOoO0(i, oooO0oOooOOOO, view, map, 1);
        HashMap map2 = map;
        OooO00o(i, oooO0oOooOOOO, view, map2, 6, 6);
        OooO00o(i, oooO0oOooOOOO, view, map2, 6, 7);
        OooO00o(i, oooO0oOooOOOO, view, map2, 7, 7);
        OooO00o(i, oooO0oOooOOOO, view, map2, 7, 6);
        OooO00o(i, oooO0oOooOOOO, view, map2, 1, 1);
        OooO00o(i, oooO0oOooOOOO, view, map2, 1, 2);
        OooO00o(i, oooO0oOooOOOO, view, map2, 2, 2);
        OooO00o(i, oooO0oOooOOOO, view, map2, 2, 1);
        OooO00o(i, oooO0oOooOOOO, view, map2, 3, 3);
        OooO00o(i, oooO0oOooOOOO, view, map2, 3, 4);
        OooO00o(i, oooO0oOooOOOO, view, map2, 4, 3);
        OooO00o(i, oooO0oOooOOOO, view, map2, 4, 4);
        OooO00o(i, oooO0oOooOOOO, view, map2, 5, 5);
        OooOo(oooO0oOooOOOO, view, map, 0);
        OooOo(oooO0oOooOOOO, view, map, 1);
        OooOo0O(i, oooO0oOooOOOO, view, map);
        this.OooO00o.o000O0o(iO0000oO, oooO0oOooOOOO);
        this.OooO00o.requestLayout();
    }

    public void OooOoO(Object obj, int i, String str, Object obj2) {
        C5002q7 c5002q7 = this.OooO00o.OoooOoO;
        if (c5002q7 != null) {
            c5002q7.o00O0O((View) obj, i, str, obj2);
            C2092m7 c2092m7 = this.OooO00o;
            c2092m7.o00o0O = i / 100.0f;
            c2092m7.o00Oo0 = 0.0f;
            c2092m7.o0000OO0();
            this.OooO00o.o0Oo0oo(true);
        }
    }

    public boolean OooOoOO(Object obj, int i, int i2, float f, float f2) {
        if (!(obj instanceof View)) {
            return false;
        }
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO != null) {
            Z6 z6 = c2092m7.Ooooooo.get(obj);
            C2092m7 c2092m8 = this.OooO00o;
            int i3 = (int) (c2092m8.o00O0O * 100.0f);
            if (z6 != null) {
                View view = (View) obj;
                if (c2092m8.OoooOoO.OoooO(view, i3)) {
                    float fOooOoO0 = z6.OooOoO0(2, f, f2);
                    float fOooOoO1 = z6.OooOoO0(5, f, f2);
                    this.OooO00o.OoooOoO.o00O0O(view, i3, "motion:percentX", Float.valueOf(fOooOoO0));
                    this.OooO00o.OoooOoO.o00O0O(view, i3, "motion:percentY", Float.valueOf(fOooOoO1));
                    this.OooO00o.o0000OO0();
                    this.OooO00o.o0Oo0oo(true);
                    this.OooO00o.invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public void OooOoo(String str) {
        if (str == null) {
            str = "motion_base";
        }
        if (Objects.equals(this.OooO0OO, str)) {
            return;
        }
        this.OooO0OO = str;
        this.OooO0Oo = null;
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO == null) {
            c2092m7.OoooOoO = this.OooO0O0;
        }
        int iO0000oO = c2092m7.o0000oO(str);
        this.OooO0o0 = iO0000oO;
        if (iO0000oO != 0) {
            if (iO0000oO == this.OooO00o.getStartState()) {
                this.OooO00o.setProgress(0.0f);
            } else {
                if (iO0000oO != this.OooO00o.getEndState()) {
                    this.OooO00o.o0000oo0(iO0000oO);
                }
                this.OooO00o.setProgress(1.0f);
            }
        }
        this.OooO00o.requestLayout();
    }

    public void OooOoo0(Object obj, String str, Object obj2) {
        if (obj instanceof AbstractC4893ooooOoo) {
            ((AbstractC4893ooooOoo) obj).OooOO0(str, obj2);
            this.OooO00o.o0000OO0();
            this.OooO00o.oo000o = true;
        }
    }

    public void OooOooO(float f) {
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO == null) {
            c2092m7.OoooOoO = this.OooO0O0;
        }
        c2092m7.setProgress(f);
        this.OooO00o.o0Oo0oo(true);
        this.OooO00o.requestLayout();
        this.OooO00o.invalidate();
    }

    public void OooOooo(String str, String str2) {
        C2092m7 c2092m7 = this.OooO00o;
        if (c2092m7.OoooOoO == null) {
            c2092m7.OoooOoO = this.OooO0O0;
        }
        int iO0000oO = c2092m7.o0000oO(str);
        int iO0000oO2 = this.OooO00o.o0000oO(str2);
        this.OooO00o.o0000Oo(iO0000oO, iO0000oO2);
        this.OooO0o0 = iO0000oO;
        this.OooO0o = iO0000oO2;
        this.OooO0OO = str;
        this.OooO0Oo = str2;
    }

    public void Oooo000(Object obj, int i) {
        Z6 z6;
        if ((obj instanceof View) && (z6 = this.OooO00o.Ooooooo.get(obj)) != null) {
            z6.OoooO0O(i);
            this.OooO00o.invalidate();
        }
    }
}
