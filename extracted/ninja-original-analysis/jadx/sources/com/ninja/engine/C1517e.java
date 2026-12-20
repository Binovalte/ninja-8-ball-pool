package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ninja.engine.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1517e {
    public List<O00O00> OooO;
    public Map<String, List<O00O00>> OooO0OO;
    public Map<String, C2156n> OooO0Oo;
    public List<T0> OooO0o;
    public Map<String, C4143oo00OOoo> OooO0o0;
    public C2015ku<C4149oo00Oo0o> OooO0oO;
    public C4579ooOOoO00<O00O00> OooO0oo;
    public Rect OooOO0;
    public float OooOO0O;
    public float OooOO0o;
    public boolean OooOOO;
    public float OooOOO0;
    public final C0997Rf OooO00o = new C0997Rf();
    public final HashSet<String> OooO0O0 = new HashSet<>();
    public int OooOOOO = 0;

    /* JADX INFO: renamed from: com.ninja.engine.e$OooO0O0 */
    @Deprecated
    public static class OooO0O0 {

        /* JADX INFO: renamed from: com.ninja.engine.e$OooO0O0$OooO00o */
        public static final class OooO00o implements InterfaceC5201t<C1517e>, InterfaceC2894o0o00OoO {
            public final InterfaceC0741Lb OooO00o;
            public boolean OooO0O0;

            public OooO00o(InterfaceC0741Lb interfaceC0741Lb) {
                this.OooO0O0 = false;
                this.OooO00o = interfaceC0741Lb;
            }

            @Override // com.ninja.engine.InterfaceC5201t
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public void onResult(C1517e c1517e) {
                if (this.OooO0O0) {
                    return;
                }
                this.OooO00o.OooO00o(c1517e);
            }

            @Override // com.ninja.engine.InterfaceC2894o0o00OoO
            public void cancel() {
                this.OooO0O0 = true;
            }
        }

        @InterfaceC1612fK
        @InterfaceC0711Ka
        @Deprecated
        public static C1517e OooO(AbstractC4798oooOOoo0 abstractC4798oooOOoo0) {
            return C1649g.OooOOO(abstractC4798oooOOoo0, null).OooO0O0();
        }

        @Deprecated
        public static InterfaceC2894o0o00OoO OooO00o(Context context, String str, InterfaceC0741Lb interfaceC0741Lb) {
            OooO00o oooO00o = new OooO00o(interfaceC0741Lb);
            C1649g.OooO0o0(context, str).OooO0o(oooO00o);
            return oooO00o;
        }

        @InterfaceC1612fK
        @InterfaceC0711Ka
        @Deprecated
        public static C1517e OooO0O0(Context context, String str) {
            return C1649g.OooO0oO(context, str).OooO0O0();
        }

        @Deprecated
        public static InterfaceC2894o0o00OoO OooO0OO(InputStream inputStream, InterfaceC0741Lb interfaceC0741Lb) {
            OooO00o oooO00o = new OooO00o(interfaceC0741Lb);
            C1649g.OooOO0(inputStream, null).OooO0o(oooO00o);
            return oooO00o;
        }

        @InterfaceC1612fK
        @InterfaceC0711Ka
        @Deprecated
        public static C1517e OooO0Oo(InputStream inputStream) {
            return C1649g.OooOO0O(inputStream, null).OooO0O0();
        }

        @Deprecated
        public static InterfaceC2894o0o00OoO OooO0o(AbstractC4798oooOOoo0 abstractC4798oooOOoo0, InterfaceC0741Lb interfaceC0741Lb) {
            OooO00o oooO00o = new OooO00o(interfaceC0741Lb);
            C1649g.OooOOO0(abstractC4798oooOOoo0, null).OooO0o(oooO00o);
            return oooO00o;
        }

        @InterfaceC1612fK
        @InterfaceC0711Ka
        @Deprecated
        public static C1517e OooO0o0(InputStream inputStream, boolean z) {
            if (z) {
                C3487oOO00oo0.OooO0o0("Lottie now auto-closes input stream!");
            }
            return C1649g.OooOO0O(inputStream, null).OooO0O0();
        }

        @Deprecated
        public static InterfaceC2894o0o00OoO OooO0oO(String str, InterfaceC0741Lb interfaceC0741Lb) {
            OooO00o oooO00o = new OooO00o(interfaceC0741Lb);
            C1649g.OooOOOo(str, null).OooO0o(oooO00o);
            return oooO00o;
        }

        @InterfaceC1612fK
        @InterfaceC0711Ka
        @Deprecated
        public static C1517e OooO0oo(Resources resources, JSONObject jSONObject) {
            return C1649g.OooOOo(jSONObject, null).OooO0O0();
        }

        @InterfaceC1612fK
        @InterfaceC0711Ka
        @Deprecated
        public static C1517e OooOO0(String str) {
            return C1649g.OooOOo0(str, null).OooO0O0();
        }

        @Deprecated
        public static InterfaceC2894o0o00OoO OooOO0O(Context context, @InterfaceC0598Gk int i, InterfaceC0741Lb interfaceC0741Lb) {
            OooO00o oooO00o = new OooO00o(interfaceC0741Lb);
            C1649g.OooOOoo(context, i).OooO0o(oooO00o);
            return oooO00o;
        }
    }

    public Map<String, C2156n> OooO() {
        return this.OooO0Oo;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooO00o(String str) {
        C3487oOO00oo0.OooO0o0(str);
        this.OooO0O0.add(str);
    }

    public Rect OooO0O0() {
        return this.OooOO0;
    }

    public C2015ku<C4149oo00Oo0o> OooO0OO() {
        return this.OooO0oO;
    }

    public float OooO0Oo() {
        return (long) ((OooO0o0() / this.OooOOO0) * 1000.0f);
    }

    public float OooO0o() {
        return this.OooOO0o;
    }

    public float OooO0o0() {
        return this.OooOO0o - this.OooOO0O;
    }

    public Map<String, C4143oo00OOoo> OooO0oO() {
        return this.OooO0o0;
    }

    public float OooO0oo() {
        return this.OooOOO0;
    }

    public List<O00O00> OooOO0() {
        return this.OooO;
    }

    @InterfaceC0711Ka
    public T0 OooOO0O(String str) {
        int size = this.OooO0o.size();
        for (int i = 0; i < size; i++) {
            T0 t0 = this.OooO0o.get(i);
            if (t0.OooO00o(str)) {
                return t0;
            }
        }
        return null;
    }

    public List<T0> OooOO0o() {
        return this.OooO0o;
    }

    public C0997Rf OooOOO() {
        return this.OooO00o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public int OooOOO0() {
        return this.OooOOOO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC0711Ka
    public List<O00O00> OooOOOO(String str) {
        return this.OooO0OO.get(str);
    }

    public float OooOOOo() {
        return this.OooOO0O;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooOOo() {
        return this.OooOOO;
    }

    public ArrayList<String> OooOOo0() {
        HashSet<String> hashSet = this.OooO0O0;
        return new ArrayList<>(Arrays.asList(hashSet.toArray(new String[hashSet.size()])));
    }

    public boolean OooOOoo() {
        return !this.OooO0Oo.isEmpty();
    }

    public void OooOo(boolean z) {
        this.OooO00o.OooO0oO(z);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooOo0(Rect rect, float f, float f2, float f3, List<O00O00> list, C4579ooOOoO00<O00O00> c4579ooOOoO00, Map<String, List<O00O00>> map, Map<String, C2156n> map2, C2015ku<C4149oo00Oo0o> c2015ku, Map<String, C4143oo00OOoo> map3, List<T0> list2) {
        this.OooOO0 = rect;
        this.OooOO0O = f;
        this.OooOO0o = f2;
        this.OooOOO0 = f3;
        this.OooO = list;
        this.OooO0oo = c4579ooOOoO00;
        this.OooO0OO = map;
        this.OooO0Oo = map2;
        this.OooO0oO = c2015ku;
        this.OooO0o0 = map3;
        this.OooO0o = list2;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooOo00(int i) {
        this.OooOOOO += i;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public O00O00 OooOo0O(long j) {
        return this.OooO0oo.OooOO0(j);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OooOo0o(boolean z) {
        this.OooOOO = z;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        Iterator<O00O00> it = this.OooO.iterator();
        while (it.hasNext()) {
            sb.append(it.next().OooOo0o("\t"));
        }
        return sb.toString();
    }
}
