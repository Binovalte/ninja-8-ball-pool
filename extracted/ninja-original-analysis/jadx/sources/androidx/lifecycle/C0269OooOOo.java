package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.lifecycle.C0269OooOOo;
import com.ninja.engine.C1167Xf;
import com.ninja.engine.C1385c8;
import com.ninja.engine.C1784hv;
import com.ninja.engine.C2823o0OoOO0o;
import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4081oo00O00o;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.C5495xq;
import com.ninja.engine.C8;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1585eu;
import com.ninja.engine.InterfaceC1644fv;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.M0;
import com.ninja.engine.MB;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: androidx.lifecycle.OooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nSavedStateHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandle.kt\nandroidx/lifecycle/SavedStateHandle\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,450:1\n361#2,3:451\n364#2,4:455\n1#3:454\n*S KotlinDebug\n*F\n+ 1 SavedStateHandle.kt\nandroidx/lifecycle/SavedStateHandle\n*L\n198#1:451,3\n198#1:455,4\n*E\n"})
public final class C0269OooOOo {

    @InterfaceC1993ka
    public static final String OooO0oO = "values";

    @InterfaceC1993ka
    public static final String OooO0oo = "keys";

    @InterfaceC1993ka
    public final Map<String, Object> OooO00o;

    @InterfaceC1993ka
    public final Map<String, androidx.savedstate.OooO00o.OooO0OO> OooO0O0;

    @InterfaceC1993ka
    public final Map<String, OooO0O0<?>> OooO0OO;

    @InterfaceC1993ka
    public final Map<String, C8<Object>> OooO0Oo;

    @InterfaceC1993ka
    public final androidx.savedstate.OooO00o.OooO0OO OooO0o0;

    @InterfaceC1993ka
    public static final OooO00o OooO0o = new OooO00o(null);

    @InterfaceC1993ka
    public static final Class<? extends Object>[] OooO = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOo$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        @InterfaceC4832oooo000O
        @InterfaceC1993ka
        public final C0269OooOOo OooO00o(@InterfaceC0687Ja Bundle bundle, @InterfaceC0687Ja Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new C0269OooOOo();
                }
                HashMap map = new HashMap();
                for (String str : bundle2.keySet()) {
                    C4897ooooo0.OooOOOO(str, C1167Xf.OooOO0);
                    map.put(str, bundle2.get(str));
                }
                return new C0269OooOOo(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(C0269OooOOo.OooO0oo);
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(C0269OooOOo.OooO0oO);
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state".toString());
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i = 0; i < size; i++) {
                Object obj = parcelableArrayList.get(i);
                C4897ooooo0.OooOOO(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i));
            }
            return new C0269OooOOo(linkedHashMap);
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
        public final boolean OooO0O0(@InterfaceC0687Ja Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : C0269OooOOo.OooO) {
                C4897ooooo0.OooOOO0(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooOOo$OooO0O0 */
    public static final class OooO0O0<T> extends C1385c8<T> {

        @InterfaceC0687Ja
        public C0269OooOOo OooOOO;

        @InterfaceC1993ka
        public String OooOOO0;

        public OooO0O0(@InterfaceC0687Ja C0269OooOOo c0269OooOOo, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
            this.OooOOO0 = str;
            this.OooOOO = c0269OooOOo;
        }

        @Override // com.ninja.engine.C1385c8, androidx.lifecycle.LiveData
        public void OooOOo(T t) {
            C0269OooOOo c0269OooOOo = this.OooOOO;
            if (c0269OooOOo != null) {
                c0269OooOOo.OooO00o.put(this.OooOOO0, t);
                C8 c8 = (C8) c0269OooOOo.OooO0Oo.get(this.OooOOO0);
                if (c8 != null) {
                    c8.setValue(t);
                }
            }
            super.OooOOo(t);
        }

        public final void OooOOoo() {
            this.OooOOO = null;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(@InterfaceC0687Ja C0269OooOOo c0269OooOOo, @InterfaceC1993ka String str, T t) {
            super(t);
            C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
            this.OooOOO0 = str;
            this.OooOOO = c0269OooOOo;
        }
    }

    public C0269OooOOo() {
        this.OooO00o = new LinkedHashMap();
        this.OooO0O0 = new LinkedHashMap();
        this.OooO0OO = new LinkedHashMap();
        this.OooO0Oo = new LinkedHashMap();
        this.OooO0o0 = new androidx.savedstate.OooO00o.OooO0OO() { // from class: com.ninja.engine.eo
            @Override // androidx.savedstate.OooO00o.OooO0OO
            public final Bundle OooO00o() {
                return C0269OooOOo.OooOOOo(this.OooO00o);
            }
        };
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC4832oooo000O
    @InterfaceC1993ka
    public static final C0269OooOOo OooO0oO(@InterfaceC0687Ja Bundle bundle, @InterfaceC0687Ja Bundle bundle2) {
        return OooO0o.OooO00o(bundle, bundle2);
    }

    public static final Bundle OooOOOo(C0269OooOOo c0269OooOOo) {
        C4897ooooo0.OooOOOo(c0269OooOOo, "this$0");
        for (Map.Entry entry : M0.o000000o(c0269OooOOo.OooO0O0).entrySet()) {
            c0269OooOOo.OooOOo0((String) entry.getKey(), ((androidx.savedstate.OooO00o.OooO0OO) entry.getValue()).OooO00o());
        }
        Set<String> setKeySet = c0269OooOOo.OooO00o.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(c0269OooOOo.OooO00o.get(str));
        }
        return C2823o0OoOO0o.OooO0O0(MB.OooO00o(OooO0oo, arrayList), MB.OooO00o(OooO0oO, arrayList2));
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public final <T> C1385c8<T> OooO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C1385c8<T> c1385c8OooOO0O = OooOO0O(str, false, null);
        C4897ooooo0.OooOOO(c1385c8OooOO0O, "null cannot be cast to non-null type androidx.lifecycle.MutableLiveData<T of androidx.lifecycle.SavedStateHandle.getLiveData>");
        return c1385c8OooOO0O;
    }

    @InterfaceC5202t0
    public final boolean OooO0o(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        return this.OooO00o.containsKey(str);
    }

    @InterfaceC5202t0
    public final void OooO0o0(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        this.OooO0O0.remove(str);
    }

    @InterfaceC0687Ja
    @InterfaceC5202t0
    public final <T> T OooO0oo(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        try {
            return (T) this.OooO00o.get(str);
        } catch (ClassCastException unused) {
            OooOOO(str);
            return null;
        }
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public final <T> C1385c8<T> OooOO0(@InterfaceC1993ka String str, T t) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        return OooOO0O(str, true, t);
    }

    public final <T> C1385c8<T> OooOO0O(String str, boolean z, T t) {
        OooO0O0<?> oooO0O0;
        OooO0O0<?> oooO0O1 = this.OooO0OO.get(str);
        OooO0O0<?> oooO0O2 = oooO0O1 instanceof C1385c8 ? oooO0O1 : null;
        if (oooO0O2 != null) {
            return oooO0O2;
        }
        if (this.OooO00o.containsKey(str)) {
            oooO0O0 = new OooO0O0<>(this, str, this.OooO00o.get(str));
        } else if (z) {
            this.OooO00o.put(str, t);
            oooO0O0 = new OooO0O0<>(this, str, t);
        } else {
            oooO0O0 = new OooO0O0<>(this, str);
        }
        this.OooO0OO.put(str, oooO0O0);
        return oooO0O0;
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public final <T> InterfaceC1644fv<T> OooOO0o(@InterfaceC1993ka String str, T t) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        Map<String, C8<Object>> map = this.OooO0Oo;
        C8<Object> c8OooO00o = map.get(str);
        if (c8OooO00o == null) {
            if (!this.OooO00o.containsKey(str)) {
                this.OooO00o.put(str, t);
            }
            c8OooO00o = C1784hv.OooO00o(this.OooO00o.get(str));
            this.OooO0Oo.put(str, c8OooO00o);
            map.put(str, c8OooO00o);
        }
        InterfaceC1644fv<T> interfaceC1644fvOooOOO0 = C4081oo00O00o.OooOOO0(c8OooO00o);
        C4897ooooo0.OooOOO(interfaceC1644fvOooOOO0, "null cannot be cast to non-null type kotlinx.coroutines.flow.StateFlow<T of androidx.lifecycle.SavedStateHandle.getStateFlow>");
        return interfaceC1644fvOooOOO0;
    }

    @InterfaceC0687Ja
    @InterfaceC5202t0
    public final <T> T OooOOO(@InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        T t = (T) this.OooO00o.remove(str);
        OooO0O0<?> oooO0O0Remove = this.OooO0OO.remove(str);
        if (oooO0O0Remove != null) {
            oooO0O0Remove.OooOOoo();
        }
        this.OooO0Oo.remove(str);
        return t;
    }

    @InterfaceC1993ka
    @InterfaceC5202t0
    public final Set<String> OooOOO0() {
        return C5495xq.OooOooO(C5495xq.OooOooO(this.OooO00o.keySet(), this.OooO0O0.keySet()), this.OooO0OO.keySet());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1993ka
    public final androidx.savedstate.OooO00o.OooO0OO OooOOOO() {
        return this.OooO0o0;
    }

    @InterfaceC5202t0
    public final void OooOOo(@InterfaceC1993ka String str, @InterfaceC1993ka androidx.savedstate.OooO00o.OooO0OO oooO0OO) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        C4897ooooo0.OooOOOo(oooO0OO, "provider");
        this.OooO0O0.put(str, oooO0OO);
    }

    @InterfaceC5202t0
    public final <T> void OooOOo0(@InterfaceC1993ka String str, @InterfaceC0687Ja T t) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        if (!OooO0o.OooO0O0(t)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Can't put value with type ");
            C4897ooooo0.OooOOO0(t);
            sb.append(t.getClass());
            sb.append(" into saved state");
            throw new IllegalArgumentException(sb.toString());
        }
        OooO0O0<?> oooO0O0 = this.OooO0OO.get(str);
        OooO0O0<?> oooO0O1 = oooO0O0 instanceof C1385c8 ? oooO0O0 : null;
        if (oooO0O1 != null) {
            oooO0O1.OooOOo(t);
        } else {
            this.OooO00o.put(str, t);
        }
        C8<Object> c8 = this.OooO0Oo.get(str);
        if (c8 == null) {
            return;
        }
        c8.setValue(t);
    }

    public C0269OooOOo(@InterfaceC1993ka Map<String, ? extends Object> map) {
        C4897ooooo0.OooOOOo(map, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.OooO00o = linkedHashMap;
        this.OooO0O0 = new LinkedHashMap();
        this.OooO0OO = new LinkedHashMap();
        this.OooO0Oo = new LinkedHashMap();
        this.OooO0o0 = new androidx.savedstate.OooO00o.OooO0OO() { // from class: com.ninja.engine.eo
            @Override // androidx.savedstate.OooO00o.OooO0OO
            public final Bundle OooO00o() {
                return C0269OooOOo.OooOOOo(this.OooO00o);
            }
        };
        linkedHashMap.putAll(map);
    }
}
