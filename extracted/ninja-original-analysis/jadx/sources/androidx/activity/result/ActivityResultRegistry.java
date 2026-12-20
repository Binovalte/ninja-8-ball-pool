package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOO0O;
import com.ninja.engine.AbstractC2319o000OooO;
import com.ninja.engine.AbstractC2332o000o00O;
import com.ninja.engine.AbstractC5369vk;
import com.ninja.engine.C2310o000Oo0o;
import com.ninja.engine.C2315o000OoOO;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2316o000OoOo;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.O0O000O;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultRegistry {
    public static final String OooO = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    public static final String OooO0oo = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    public static final String OooOO0 = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    public static final String OooOO0O = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    public static final String OooOO0o = "ActivityResultRegistry";
    public static final int OooOOO0 = 65536;
    public final Map<Integer, String> OooO00o = new HashMap();
    public final Map<String, Integer> OooO0O0 = new HashMap();
    public final Map<String, C0168OooO0Oo> OooO0OO = new HashMap();
    public ArrayList<String> OooO0Oo = new ArrayList<>();
    public final transient Map<String, OooO0OO<?>> OooO0o0 = new HashMap();
    public final Map<String, Object> OooO0o = new HashMap();
    public final Bundle OooO0oO = new Bundle();

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class OooO00o<I> extends AbstractC2332o000o00O<I> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ AbstractC2319o000OooO OooO0O0;

        public OooO00o(String str, AbstractC2319o000OooO abstractC2319o000OooO) {
            this.OooO00o = str;
            this.OooO0O0 = abstractC2319o000OooO;
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        @InterfaceC1485da
        public AbstractC2319o000OooO<I, ?> OooO00o() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        public void OooO0OO(I i, @InterfaceC0711Ka C2310o000Oo0o c2310o000Oo0o) throws Exception {
            Integer num = ActivityResultRegistry.this.OooO0O0.get(this.OooO00o);
            if (num != null) {
                ActivityResultRegistry.this.OooO0Oo.add(this.OooO00o);
                try {
                    ActivityResultRegistry.this.OooO0o(num.intValue(), this.OooO0O0, i, c2310o000Oo0o);
                    return;
                } catch (Exception e) {
                    ActivityResultRegistry.this.OooO0Oo.remove(this.OooO00o);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.OooO0O0 + " and input " + i + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        public void OooO0Oo() {
            ActivityResultRegistry.this.OooOO0o(this.OooO00o);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class OooO0O0<I> extends AbstractC2332o000o00O<I> {
        public final /* synthetic */ String OooO00o;
        public final /* synthetic */ AbstractC2319o000OooO OooO0O0;

        public OooO0O0(String str, AbstractC2319o000OooO abstractC2319o000OooO) {
            this.OooO00o = str;
            this.OooO0O0 = abstractC2319o000OooO;
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        @InterfaceC1485da
        public AbstractC2319o000OooO<I, ?> OooO00o() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        public void OooO0OO(I i, @InterfaceC0711Ka C2310o000Oo0o c2310o000Oo0o) throws Exception {
            Integer num = ActivityResultRegistry.this.OooO0O0.get(this.OooO00o);
            if (num != null) {
                ActivityResultRegistry.this.OooO0Oo.add(this.OooO00o);
                try {
                    ActivityResultRegistry.this.OooO0o(num.intValue(), this.OooO0O0, i, c2310o000Oo0o);
                    return;
                } catch (Exception e) {
                    ActivityResultRegistry.this.OooO0Oo.remove(this.OooO00o);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.OooO0O0 + " and input " + i + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // com.ninja.engine.AbstractC2332o000o00O
        public void OooO0Oo() {
            ActivityResultRegistry.this.OooOO0o(this.OooO00o);
        }
    }

    public static class OooO0OO<O> {
        public final InterfaceC2316o000OoOo<O> OooO00o;
        public final AbstractC2319o000OooO<?, O> OooO0O0;

        public OooO0OO(InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo, AbstractC2319o000OooO<?, O> abstractC2319o000OooO) {
            this.OooO00o = interfaceC2316o000OoOo;
            this.OooO0O0 = abstractC2319o000OooO;
        }
    }

    /* JADX INFO: renamed from: androidx.activity.result.ActivityResultRegistry$OooO0Oo, reason: case insensitive filesystem */
    public static class C0168OooO0Oo {
        public final AbstractC0265OooO0oo OooO00o;
        public final ArrayList<OooOO0O> OooO0O0 = new ArrayList<>();

        public C0168OooO0Oo(@InterfaceC1485da AbstractC0265OooO0oo abstractC0265OooO0oo) {
            this.OooO00o = abstractC0265OooO0oo;
        }

        public void OooO00o(@InterfaceC1485da OooOO0O oooOO0O) {
            this.OooO00o.OooO00o(oooOO0O);
            this.OooO0O0.add(oooOO0O);
        }

        public void OooO0O0() {
            Iterator<OooOO0O> it = this.OooO0O0.iterator();
            while (it.hasNext()) {
                this.OooO00o.OooO0Oo(it.next());
            }
            this.OooO0O0.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public final <I, O> AbstractC2332o000o00O<I> OooO(@InterfaceC1485da String str, @InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        OooOO0O(str);
        this.OooO0o0.put(str, new OooO0OO<>(interfaceC2316o000OoOo, abstractC2319o000OooO));
        if (this.OooO0o.containsKey(str)) {
            Object obj = this.OooO0o.get(str);
            this.OooO0o.remove(str);
            interfaceC2316o000OoOo.OooO00o(obj);
        }
        C2315o000OoOO c2315o000OoOO = (C2315o000OoOO) this.OooO0oO.getParcelable(str);
        if (c2315o000OoOO != null) {
            this.OooO0oO.remove(str);
            interfaceC2316o000OoOo.OooO00o(abstractC2319o000OooO.OooO0OO(c2315o000OoOO.OooO0O0(), c2315o000OoOO.OooO00o()));
        }
        return new OooO0O0(str, abstractC2319o000OooO);
    }

    public final void OooO00o(int i, String str) {
        this.OooO00o.put(Integer.valueOf(i), str);
        this.OooO0O0.put(str, Integer.valueOf(i));
    }

    @InterfaceC5202t0
    public final boolean OooO0O0(int i, int i2, @InterfaceC0711Ka Intent intent) {
        String str = this.OooO00o.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        OooO0Oo(str, i2, intent, this.OooO0o0.get(str));
        return true;
    }

    @InterfaceC5202t0
    public final <O> boolean OooO0OO(int i, @SuppressLint({"UnknownNullness"}) O o) {
        InterfaceC2316o000OoOo<?> interfaceC2316o000OoOo;
        String str = this.OooO00o.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        OooO0OO<?> oooO0OO = this.OooO0o0.get(str);
        if (oooO0OO == null || (interfaceC2316o000OoOo = oooO0OO.OooO00o) == null) {
            this.OooO0oO.remove(str);
            this.OooO0o.put(str, o);
            return true;
        }
        if (!this.OooO0Oo.remove(str)) {
            return true;
        }
        interfaceC2316o000OoOo.OooO00o(o);
        return true;
    }

    public final <O> void OooO0Oo(String str, int i, @InterfaceC0711Ka Intent intent, @InterfaceC0711Ka OooO0OO<O> oooO0OO) {
        if (oooO0OO == null || oooO0OO.OooO00o == null || !this.OooO0Oo.contains(str)) {
            this.OooO0o.remove(str);
            this.OooO0oO.putParcelable(str, new C2315o000OoOO(i, intent));
        } else {
            oooO0OO.OooO00o.OooO00o(oooO0OO.OooO0O0.OooO0OO(i, intent));
            this.OooO0Oo.remove(str);
        }
    }

    @InterfaceC5202t0
    public abstract <I, O> void OooO0o(int i, @InterfaceC1485da AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @SuppressLint({"UnknownNullness"}) I i2, @InterfaceC0711Ka C2310o000Oo0o c2310o000Oo0o);

    public final int OooO0o0() {
        int iOooOOO0 = AbstractC5369vk.OooOOoo.OooOOO0(2147418112);
        while (true) {
            int i = iOooOOO0 + 65536;
            if (!this.OooO00o.containsKey(Integer.valueOf(i))) {
                return i;
            }
            iOooOOO0 = AbstractC5369vk.OooOOoo.OooOOO0(2147418112);
        }
    }

    public final void OooO0oO(@InterfaceC0711Ka Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(OooO0oo);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(OooO);
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.OooO0Oo = bundle.getStringArrayList(OooOO0);
        this.OooO0oO.putAll(bundle.getBundle(OooOO0O));
        for (int i = 0; i < stringArrayList.size(); i++) {
            String str = stringArrayList.get(i);
            if (this.OooO0O0.containsKey(str)) {
                Integer numRemove = this.OooO0O0.remove(str);
                if (!this.OooO0oO.containsKey(str)) {
                    this.OooO00o.remove(numRemove);
                }
            }
            OooO00o(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
    }

    public final void OooO0oo(@InterfaceC1485da Bundle bundle) {
        bundle.putIntegerArrayList(OooO0oo, new ArrayList<>(this.OooO0O0.values()));
        bundle.putStringArrayList(OooO, new ArrayList<>(this.OooO0O0.keySet()));
        bundle.putStringArrayList(OooOO0, new ArrayList<>(this.OooO0Oo));
        bundle.putBundle(OooOO0O, (Bundle) this.OooO0oO.clone());
    }

    @InterfaceC1485da
    public final <I, O> AbstractC2332o000o00O<I> OooOO0(@InterfaceC1485da final String str, @InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da final AbstractC2319o000OooO<I, O> abstractC2319o000OooO, @InterfaceC1485da final InterfaceC2316o000OoOo<O> interfaceC2316o000OoOo) {
        AbstractC0265OooO0oo abstractC0265OooO0ooOooO00o = o0o000o.OooO00o();
        if (abstractC0265OooO0ooOooO00o.OooO0O0().OooO0Oo(AbstractC0265OooO0oo.OooO0O0.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + o0o000o + " is attempting to register while current state is " + abstractC0265OooO0ooOooO00o.OooO0O0() + ". LifecycleOwners must call register before they are STARTED.");
        }
        OooOO0O(str);
        C0168OooO0Oo c0168OooO0Oo = this.OooO0OO.get(str);
        if (c0168OooO0Oo == null) {
            c0168OooO0Oo = new C0168OooO0Oo(abstractC0265OooO0ooOooO00o);
        }
        c0168OooO0Oo.OooO00o(new OooOO0O() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o2, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                if (!AbstractC0265OooO0oo.OooO00o.ON_START.equals(oooO00o)) {
                    if (AbstractC0265OooO0oo.OooO00o.ON_STOP.equals(oooO00o)) {
                        ActivityResultRegistry.this.OooO0o0.remove(str);
                        return;
                    } else {
                        if (AbstractC0265OooO0oo.OooO00o.ON_DESTROY.equals(oooO00o)) {
                            ActivityResultRegistry.this.OooOO0o(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.OooO0o0.put(str, new OooO0OO<>(interfaceC2316o000OoOo, abstractC2319o000OooO));
                if (ActivityResultRegistry.this.OooO0o.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.OooO0o.get(str);
                    ActivityResultRegistry.this.OooO0o.remove(str);
                    interfaceC2316o000OoOo.OooO00o(obj);
                }
                C2315o000OoOO c2315o000OoOO = (C2315o000OoOO) ActivityResultRegistry.this.OooO0oO.getParcelable(str);
                if (c2315o000OoOO != null) {
                    ActivityResultRegistry.this.OooO0oO.remove(str);
                    interfaceC2316o000OoOo.OooO00o(abstractC2319o000OooO.OooO0OO(c2315o000OoOO.OooO0O0(), c2315o000OoOO.OooO00o()));
                }
            }
        });
        this.OooO0OO.put(str, c0168OooO0Oo);
        return new OooO00o(str, abstractC2319o000OooO);
    }

    public final void OooOO0O(String str) {
        if (this.OooO0O0.get(str) != null) {
            return;
        }
        OooO00o(OooO0o0(), str);
    }

    @InterfaceC5202t0
    public final void OooOO0o(@InterfaceC1485da String str) {
        Integer numRemove;
        if (!this.OooO0Oo.contains(str) && (numRemove = this.OooO0O0.remove(str)) != null) {
            this.OooO00o.remove(numRemove);
        }
        this.OooO0o0.remove(str);
        if (this.OooO0o.containsKey(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Dropping pending result for request ");
            sb.append(str);
            sb.append(": ");
            sb.append(this.OooO0o.get(str));
            this.OooO0o.remove(str);
        }
        if (this.OooO0oO.containsKey(str)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Dropping pending result for request ");
            sb2.append(str);
            sb2.append(": ");
            sb2.append(this.OooO0oO.getParcelable(str));
            this.OooO0oO.remove(str);
        }
        C0168OooO0Oo c0168OooO0Oo = this.OooO0OO.get(str);
        if (c0168OooO0Oo != null) {
            c0168OooO0Oo.OooO0O0();
            this.OooO0OO.remove(str);
        }
    }
}
