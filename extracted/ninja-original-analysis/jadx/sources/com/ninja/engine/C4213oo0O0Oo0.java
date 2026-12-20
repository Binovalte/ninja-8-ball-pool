package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0Oo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4213oo0O0Oo0 {

    @InterfaceC1993ka
    public static final String OooO0O0 = "FragmentStrictMode";

    @InterfaceC1993ka
    public static final C4213oo0O0Oo0 OooO00o = new C4213oo0O0Oo0();

    @InterfaceC1993ka
    public static OooO0OO OooO0OO = OooO0OO.OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0Oo0$OooO00o */
    public enum OooO00o {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0Oo0$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o(@InterfaceC1993ka IH ih);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0Oo0$OooO0OO */
    public static final class OooO0OO {

        @InterfaceC1993ka
        public static final OooO0O0 OooO0Oo = new OooO0O0(null);

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public static final OooO0OO OooO0o0 = new OooO0OO(C5433wq.OooOO0O(), null, M0.OooOoO());

        @InterfaceC1993ka
        public final Set<OooO00o> OooO00o;

        @InterfaceC0687Ja
        public final OooO0O0 OooO0O0;

        @InterfaceC1993ka
        public final Map<String, Set<Class<? extends IH>>> OooO0OO;

        /* JADX INFO: renamed from: com.ninja.engine.oo0O0Oo0$OooO0OO$OooO00o */
        public static final class OooO00o {

            @InterfaceC0687Ja
            public OooO0O0 OooO0O0;

            @InterfaceC1993ka
            public final Set<OooO00o> OooO00o = new LinkedHashSet();

            @InterfaceC1993ka
            public final Map<String, Set<Class<? extends IH>>> OooO0OO = new LinkedHashMap();

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO() {
                this.OooO00o.add(OooO00o.DETECT_WRONG_FRAGMENT_CONTAINER);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO00o(@InterfaceC1993ka Class<? extends Fragment> cls, @InterfaceC1993ka Class<? extends IH> cls2) {
                C4897ooooo0.OooOOOo(cls, "fragmentClass");
                C4897ooooo0.OooOOOo(cls2, "violationClass");
                String name = cls.getName();
                C4897ooooo0.OooOOOO(name, "fragmentClassString");
                return OooO0O0(name, cls2);
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO0O0(@InterfaceC1993ka String str, @InterfaceC1993ka Class<? extends IH> cls) {
                C4897ooooo0.OooOOOo(str, "fragmentClass");
                C4897ooooo0.OooOOOo(cls, "violationClass");
                Set<Class<? extends IH>> linkedHashSet = this.OooO0OO.get(str);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                }
                linkedHashSet.add(cls);
                this.OooO0OO.put(str, linkedHashSet);
                return this;
            }

            @InterfaceC1993ka
            public final OooO0OO OooO0OO() {
                if (this.OooO0O0 == null && !this.OooO00o.contains(OooO00o.PENALTY_DEATH)) {
                    OooOO0o();
                }
                return new OooO0OO(this.OooO00o, this.OooO0O0, this.OooO0OO);
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO0Oo() {
                this.OooO00o.add(OooO00o.DETECT_FRAGMENT_REUSE);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO0o() {
                this.OooO00o.add(OooO00o.DETECT_RETAIN_INSTANCE_USAGE);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO0o0() {
                this.OooO00o.add(OooO00o.DETECT_FRAGMENT_TAG_USAGE);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO0oO() {
                this.OooO00o.add(OooO00o.DETECT_SET_USER_VISIBLE_HINT);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooO0oo() {
                this.OooO00o.add(OooO00o.DETECT_TARGET_FRAGMENT_USAGE);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooOO0() {
                this.OooO00o.add(OooO00o.PENALTY_DEATH);
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooOO0O(@InterfaceC1993ka OooO0O0 oooO0O0) {
                C4897ooooo0.OooOOOo(oooO0O0, "listener");
                this.OooO0O0 = oooO0O0;
                return this;
            }

            @InterfaceC1993ka
            @SuppressLint({"BuilderSetStyle"})
            public final OooO00o OooOO0o() {
                this.OooO00o.add(OooO00o.PENALTY_LOG);
                return this;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oo0O0Oo0$OooO0OO$OooO0O0 */
        public static final class OooO0O0 {
            public OooO0O0() {
            }

            public /* synthetic */ OooO0O0(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(@InterfaceC1993ka Set<? extends OooO00o> set, @InterfaceC0687Ja OooO0O0 oooO0O0, @InterfaceC1993ka Map<String, ? extends Set<Class<? extends IH>>> map) {
            C4897ooooo0.OooOOOo(set, "flags");
            C4897ooooo0.OooOOOo(map, "allowedViolations");
            this.OooO00o = set;
            this.OooO0O0 = oooO0O0;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Set<Class<? extends IH>>> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
            this.OooO0OO = linkedHashMap;
        }

        @InterfaceC1993ka
        public final Set<OooO00o> OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC0687Ja
        public final OooO0O0 OooO0O0() {
            return this.OooO0O0;
        }

        @InterfaceC1993ka
        public final Map<String, Set<Class<? extends IH>>> OooO0OO() {
            return this.OooO0OO;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooO(@InterfaceC1993ka Fragment fragment, @InterfaceC1993ka String str) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4897ooooo0.OooOOOo(str, "previousFragmentId");
        C4205oo0O0O c4205oo0O0O = new C4205oo0O0O(fragment, str);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c4205oo0O0O);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_FRAGMENT_REUSE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c4205oo0O0O.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c4205oo0O0O);
        }
    }

    public static final void OooO0o(OooO0OO oooO0OO, IH ih) {
        C4897ooooo0.OooOOOo(oooO0OO, "$policy");
        C4897ooooo0.OooOOOo(ih, "$violation");
        oooO0OO.OooO0O0().OooO00o(ih);
    }

    public static final void OooO0oO(String str, IH ih) {
        C4897ooooo0.OooOOOo(ih, "$violation");
        StringBuilder sb = new StringBuilder();
        sb.append("Policy violation with PENALTY_DEATH in ");
        sb.append(str);
        throw ih;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOO0(@InterfaceC1993ka Fragment fragment, @InterfaceC0687Ja ViewGroup viewGroup) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4215oo0O0Ooo c4215oo0O0Ooo = new C4215oo0O0Ooo(fragment, viewGroup);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c4215oo0O0Ooo);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_FRAGMENT_TAG_USAGE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c4215oo0O0Ooo.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c4215oo0O0Ooo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOO0O(@InterfaceC1993ka Fragment fragment) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4290oo0OooO c4290oo0OooO = new C4290oo0OooO(fragment);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c4290oo0OooO);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_RETAIN_INSTANCE_USAGE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c4290oo0OooO.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c4290oo0OooO);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOO0o(@InterfaceC1993ka Fragment fragment) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4291oo0OooOO c4291oo0OooOO = new C4291oo0OooOO(fragment);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c4291oo0OooOO);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_TARGET_FRAGMENT_USAGE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c4291oo0OooOO.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c4291oo0OooOO);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOOO0(@InterfaceC1993ka Fragment fragment) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4292oo0OooOo c4292oo0OooOo = new C4292oo0OooOo(fragment);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c4292oo0OooOo);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_TARGET_FRAGMENT_USAGE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c4292oo0OooOo.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c4292oo0OooOo);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOOOO(@InterfaceC1993ka Fragment fragment) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C5128rq c5128rq = new C5128rq(fragment);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c5128rq);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_RETAIN_INSTANCE_USAGE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c5128rq.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c5128rq);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOOOo(@InterfaceC1993ka Fragment fragment, @InterfaceC1993ka Fragment fragment2, int i) {
        C4897ooooo0.OooOOOo(fragment, "violatingFragment");
        C4897ooooo0.OooOOOo(fragment2, "targetFragment");
        C5187sq c5187sq = new C5187sq(fragment, fragment2, i);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c5187sq);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_TARGET_FRAGMENT_USAGE) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c5187sq.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c5187sq);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOOo(@InterfaceC1993ka Fragment fragment, @InterfaceC1993ka ViewGroup viewGroup) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C4897ooooo0.OooOOOo(viewGroup, "container");
        C2115mK c2115mK = new C2115mK(fragment, viewGroup);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c2115mK);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_WRONG_FRAGMENT_CONTAINER) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c2115mK.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c2115mK);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC4832oooo000O
    public static final void OooOOo0(@InterfaceC1993ka Fragment fragment, boolean z) {
        C4897ooooo0.OooOOOo(fragment, "fragment");
        C5249tq c5249tq = new C5249tq(fragment, z);
        C4213oo0O0Oo0 c4213oo0O0Oo0 = OooO00o;
        c4213oo0O0Oo0.OooO0oo(c5249tq);
        OooO0OO OooO0Oo = c4213oo0O0Oo0.OooO0Oo(fragment);
        if (OooO0Oo.OooO00o().contains(OooO00o.DETECT_SET_USER_VISIBLE_HINT) && c4213oo0O0Oo0.OooOo0(OooO0Oo, fragment.getClass(), c5249tq.getClass())) {
            c4213oo0O0Oo0.OooO0o0(OooO0Oo, c5249tq);
        }
    }

    @InterfaceC1993ka
    public final OooO0OO OooO0OO() {
        return OooO0OO;
    }

    public final OooO0OO OooO0Oo(Fragment fragment) {
        while (fragment != null) {
            if (fragment.o00o0O()) {
                FragmentManager fragmentManagerOooo0o = fragment.Oooo0o();
                C4897ooooo0.OooOOOO(fragmentManagerOooo0o, "declaringFragment.parentFragmentManager");
                if (fragmentManagerOooo0o.o0000() != null) {
                    OooO0OO oooO0OOO0000 = fragmentManagerOooo0o.o0000();
                    C4897ooooo0.OooOOO0(oooO0OOO0000);
                    return oooO0OOO0000;
                }
            }
            fragment = fragment.Oooo0o0();
        }
        return OooO0OO;
    }

    public final void OooO0o0(final OooO0OO oooO0OO, final IH ih) {
        Fragment fragmentOooO00o = ih.OooO00o();
        final String name = fragmentOooO00o.getClass().getName();
        if (oooO0OO.OooO00o().contains(OooO00o.PENALTY_LOG)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Policy violation in ");
            sb.append(name);
        }
        if (oooO0OO.OooO0O0() != null) {
            OooOOoo(fragmentOooO00o, new Runnable() { // from class: com.ninja.engine.oo0O0OOO
                @Override // java.lang.Runnable
                public final void run() {
                    C4213oo0O0Oo0.OooO0o(oooO0OO, ih);
                }
            });
        }
        if (oooO0OO.OooO00o().contains(OooO00o.PENALTY_DEATH)) {
            OooOOoo(fragmentOooO00o, new Runnable() { // from class: com.ninja.engine.oo0O0OOo
                @Override // java.lang.Runnable
                public final void run() {
                    C4213oo0O0Oo0.OooO0oO(name, ih);
                }
            });
        }
    }

    public final void OooO0oo(IH ih) {
        if (FragmentManager.o0000O(3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("StrictMode violation in ");
            sb.append(ih.OooO00o().getClass().getName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @PH
    public final void OooOOO(@InterfaceC1993ka IH ih) {
        C4897ooooo0.OooOOOo(ih, "violation");
        OooO0oo(ih);
        Fragment fragmentOooO00o = ih.OooO00o();
        OooO0OO OooO0Oo = OooO0Oo(fragmentOooO00o);
        if (OooOo0(OooO0Oo, fragmentOooO00o.getClass(), ih.getClass())) {
            OooO0o0(OooO0Oo, ih);
        }
    }

    public final void OooOOoo(Fragment fragment, Runnable runnable) {
        if (fragment.o00o0O()) {
            Handler handlerOooOOO = fragment.Oooo0o().o00000OO().OooOOO();
            C4897ooooo0.OooOOOO(handlerOooOOO, "fragment.parentFragmentManager.host.handler");
            if (!C4897ooooo0.OooO0oO(handlerOooOOO.getLooper(), Looper.myLooper())) {
                handlerOooOOO.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    public final boolean OooOo0(OooO0OO oooO0OO, Class<? extends Fragment> cls, Class<? extends IH> cls2) {
        Set<Class<? extends IH>> set = oooO0OO.OooO0OO().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (C4897ooooo0.OooO0oO(cls2.getSuperclass(), IH.class) || !C3124o0ooooo0.o000o00o(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }

    public final void OooOo00(@InterfaceC1993ka OooO0OO oooO0OO) {
        C4897ooooo0.OooOOOo(oooO0OO, "<set-?>");
        OooO0OO = oooO0OO;
    }
}
