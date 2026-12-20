package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.OooOO0;
import androidx.lifecycle.AbstractC0265OooO0oo;
import androidx.lifecycle.OooOO0O;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.ninja.engine.ActivityC4194oo0O0000;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C2578o00ooooo;
import com.ninja.engine.C4225oo0O0oO0;
import com.ninja.engine.C4579ooOOoO00;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1502dm;
import com.ninja.engine.InterfaceC2151mv;
import com.ninja.engine.InterfaceC2877o0o000O0;
import com.ninja.engine.InterfaceC5173sc;
import com.ninja.engine.O0O000O;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class FragmentStateAdapter extends RecyclerView.AbstractC0314OooO0oo<C4225oo0O0oO0> implements InterfaceC2151mv {
    public static final String OooOOO = "s#";
    public static final String OooOOO0 = "f#";
    public static final long OooOOOO = 10000;
    public FragmentMaxLifecycleEnforcer OooO;
    public final AbstractC0265OooO0oo OooO0Oo;
    public final C4579ooOOoO00<Fragment> OooO0o;
    public final FragmentManager OooO0o0;
    public final C4579ooOOoO00<Fragment.OooOOO> OooO0oO;
    public final C4579ooOOoO00<Integer> OooO0oo;
    public C0337OooO0o0 OooOO0;
    public boolean OooOO0O;
    public boolean OooOO0o;

    public class FragmentMaxLifecycleEnforcer {
        public ViewPager2.OooOO0 OooO00o;
        public RecyclerView.OooOO0 OooO0O0;
        public OooOO0O OooO0OO;
        public ViewPager2 OooO0Oo;
        public long OooO0o0 = -1;

        public class OooO00o extends ViewPager2.OooOO0 {
            public OooO00o() {
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
            public void OooO00o(int i) {
                FragmentMaxLifecycleEnforcer.this.OooO0Oo(false);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
            public void OooO0OO(int i) {
                FragmentMaxLifecycleEnforcer.this.OooO0Oo(false);
            }
        }

        public class OooO0O0 extends OooO0OO {
            public OooO0O0() {
                super();
            }

            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.OooO0OO, androidx.recyclerview.widget.RecyclerView.OooOO0
            public void OooO00o() {
                FragmentMaxLifecycleEnforcer.this.OooO0Oo(true);
            }
        }

        public FragmentMaxLifecycleEnforcer() {
        }

        @InterfaceC1485da
        public final ViewPager2 OooO00o(@InterfaceC1485da RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }

        public void OooO0O0(@InterfaceC1485da RecyclerView recyclerView) {
            this.OooO0Oo = OooO00o(recyclerView);
            OooO00o oooO00o = new OooO00o();
            this.OooO00o = oooO00o;
            this.OooO0Oo.OooOOO(oooO00o);
            OooO0O0 oooO0O0 = new OooO0O0();
            this.OooO0O0 = oooO0O0;
            FragmentStateAdapter.this.Oooo000(oooO0O0);
            OooOO0O oooOO0O = new OooOO0O() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.FragmentMaxLifecycleEnforcer.3
                @Override // androidx.lifecycle.OooOO0O
                public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o2) {
                    FragmentMaxLifecycleEnforcer.this.OooO0Oo(false);
                }
            };
            this.OooO0OO = oooOO0O;
            FragmentStateAdapter.this.OooO0Oo.OooO00o(oooOO0O);
        }

        public void OooO0OO(@InterfaceC1485da RecyclerView recyclerView) {
            OooO00o(recyclerView).OooOo(this.OooO00o);
            FragmentStateAdapter.this.Oooo0(this.OooO0O0);
            FragmentStateAdapter.this.OooO0Oo.OooO0Oo(this.OooO0OO);
            this.OooO0Oo = null;
        }

        public void OooO0Oo(boolean z) {
            int currentItem;
            Fragment fragmentOooOO0;
            if (FragmentStateAdapter.this.OooooO0() || this.OooO0Oo.getScrollState() != 0 || FragmentStateAdapter.this.OooO0o.OooOOo0() || FragmentStateAdapter.this.OooO0oO() == 0 || (currentItem = this.OooO0Oo.getCurrentItem()) >= FragmentStateAdapter.this.OooO0oO()) {
                return;
            }
            long jOooO0oo = FragmentStateAdapter.this.OooO0oo(currentItem);
            if ((jOooO0oo != this.OooO0o0 || z) && (fragmentOooOO0 = FragmentStateAdapter.this.OooO0o.OooOO0(jOooO0oo)) != null && fragmentOooOO0.o00o0O()) {
                this.OooO0o0 = jOooO0oo;
                OooOO0 OooOo0 = FragmentStateAdapter.this.OooO0o0.OooOo0();
                ArrayList arrayList = new ArrayList();
                Fragment fragment = null;
                for (int i = 0; i < FragmentStateAdapter.this.OooO0o.OooOooO(); i++) {
                    long jOooOOoo = FragmentStateAdapter.this.OooO0o.OooOOoo(i);
                    Fragment fragmentOooOooo = FragmentStateAdapter.this.OooO0o.OooOooo(i);
                    if (fragmentOooOooo.o00o0O()) {
                        if (jOooOOoo != this.OooO0o0) {
                            AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.STARTED;
                            OooOo0.Oooo0oo(fragmentOooOooo, oooO0O0);
                            arrayList.add(FragmentStateAdapter.this.OooOO0.OooO00o(fragmentOooOooo, oooO0O0));
                        } else {
                            fragment = fragmentOooOooo;
                        }
                        fragmentOooOooo.o000oo00(jOooOOoo == this.OooO0o0);
                    }
                }
                if (fragment != null) {
                    AbstractC0265OooO0oo.OooO0O0 oooO0O1 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
                    OooOo0.Oooo0oo(fragment, oooO0O1);
                    arrayList.add(FragmentStateAdapter.this.OooOO0.OooO00o(fragment, oooO0O1));
                }
                if (OooOo0.OooOoOO()) {
                    return;
                }
                OooOo0.OooOOoo();
                Collections.reverse(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    FragmentStateAdapter.this.OooOO0.OooO0O0((List) it.next());
                }
            }
        }
    }

    public class OooO00o extends FragmentManager.OooOOO0 {
        public final /* synthetic */ Fragment OooO00o;
        public final /* synthetic */ FrameLayout OooO0O0;

        public OooO00o(Fragment fragment, FrameLayout frameLayout) {
            this.OooO00o = fragment;
            this.OooO0O0 = frameLayout;
        }

        @Override // androidx.fragment.app.FragmentManager.OooOOO0
        public void OooOOO0(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Fragment fragment, @InterfaceC1485da View view, @InterfaceC0711Ka Bundle bundle) {
            if (fragment == this.OooO00o) {
                fragmentManager.o000o0oo(this);
                FragmentStateAdapter.this.Oooo0O0(view, this.OooO0O0);
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentStateAdapter fragmentStateAdapter = FragmentStateAdapter.this;
            fragmentStateAdapter.OooOO0O = false;
            fragmentStateAdapter.Oooo0oo();
        }
    }

    public static abstract class OooO0OO extends RecyclerView.OooOO0 {
        public OooO0OO() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public abstract void OooO00o();

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0O0(int i, int i2) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0OO(int i, int i2, @InterfaceC0711Ka Object obj) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0Oo(int i, int i2) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0o(int i, int i2) {
            OooO00o();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOO0
        public final void OooO0o0(int i, int i2, int i3) {
            OooO00o();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1502dm(level = InterfaceC1502dm.OooO00o.WARNING)
    public @interface InterfaceC0336OooO0Oo {
    }

    public static abstract class OooO0o {

        @InterfaceC1485da
        public static final OooO0O0 OooO00o = new OooO00o();

        public class OooO00o implements OooO0O0 {
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter.OooO0o.OooO0O0
            public void OooO00o() {
            }
        }

        public interface OooO0O0 {
            void OooO00o();
        }

        @InterfaceC1485da
        public OooO0O0 OooO00o(@InterfaceC1485da Fragment fragment, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            return OooO00o;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0O0(@InterfaceC1485da Fragment fragment) {
            return OooO00o;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0OO(@InterfaceC1485da Fragment fragment) {
            return OooO00o;
        }

        @InterfaceC0336OooO0Oo
        @InterfaceC1485da
        public OooO0O0 OooO0Oo(@InterfaceC1485da Fragment fragment) {
            return OooO00o;
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.FragmentStateAdapter$OooO0o0, reason: case insensitive filesystem */
    public static class C0337OooO0o0 {
        public List<OooO0o> OooO00o = new CopyOnWriteArrayList();

        public List<OooO0o.OooO0O0> OooO00o(Fragment fragment, AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            ArrayList arrayList = new ArrayList();
            Iterator<OooO0o> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().OooO00o(fragment, oooO0O0));
            }
            return arrayList;
        }

        public void OooO0O0(List<OooO0o.OooO0O0> list) {
            Iterator<OooO0o.OooO0O0> it = list.iterator();
            while (it.hasNext()) {
                it.next().OooO00o();
            }
        }

        public List<OooO0o.OooO0O0> OooO0OO(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<OooO0o> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().OooO0O0(fragment));
            }
            return arrayList;
        }

        public List<OooO0o.OooO0O0> OooO0Oo(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<OooO0o> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().OooO0OO(fragment));
            }
            return arrayList;
        }

        public void OooO0o(OooO0o oooO0o) {
            this.OooO00o.add(oooO0o);
        }

        @InterfaceC5173sc(markerClass = {InterfaceC0336OooO0Oo.class})
        public List<OooO0o.OooO0O0> OooO0o0(Fragment fragment) {
            ArrayList arrayList = new ArrayList();
            Iterator<OooO0o> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().OooO0Oo(fragment));
            }
            return arrayList;
        }

        public void OooO0oO(OooO0o oooO0o) {
            this.OooO00o.remove(oooO0o);
        }
    }

    public FragmentStateAdapter(@InterfaceC1485da Fragment fragment) {
        this(fragment.OooOOo(), fragment.OooO00o());
    }

    @InterfaceC1485da
    public static String Oooo0o(@InterfaceC1485da String str, long j) {
        return str + j;
    }

    public static boolean OoooO00(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    public static long OoooOOo(@InterfaceC1485da String str, @InterfaceC1485da String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    @Override // com.ninja.engine.InterfaceC2151mv
    @InterfaceC1485da
    public final Parcelable OooO00o() {
        Bundle bundle = new Bundle(this.OooO0o.OooOooO() + this.OooO0oO.OooOooO());
        for (int i = 0; i < this.OooO0o.OooOooO(); i++) {
            long jOooOOoo = this.OooO0o.OooOOoo(i);
            Fragment fragmentOooOO0 = this.OooO0o.OooOO0(jOooOOoo);
            if (fragmentOooOO0 != null && fragmentOooOO0.o00o0O()) {
                this.OooO0o0.o000O0o0(bundle, Oooo0o(OooOOO0, jOooOOoo), fragmentOooOO0);
            }
        }
        for (int i2 = 0; i2 < this.OooO0oO.OooOooO(); i2++) {
            long jOooOOoo2 = this.OooO0oO.OooOOoo(i2);
            if (Oooo0OO(jOooOOoo2)) {
                bundle.putParcelable(Oooo0o(OooOOO, jOooOOoo2), this.OooO0oO.OooOO0(jOooOOoo2));
            }
        }
        return bundle;
    }

    @Override // com.ninja.engine.InterfaceC2151mv
    public final void OooO0O0(@InterfaceC1485da Parcelable parcelable) {
        long jOoooOOo;
        Object objO000000O;
        C4579ooOOoO00 c4579ooOOoO00;
        if (!this.OooO0oO.OooOOo0() || !this.OooO0o.OooOOo0()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (OoooO00(str, OooOOO0)) {
                jOoooOOo = OoooOOo(str, OooOOO0);
                objO000000O = this.OooO0o0.o000000O(bundle, str);
                c4579ooOOoO00 = this.OooO0o;
            } else {
                if (!OoooO00(str, OooOOO)) {
                    throw new IllegalArgumentException("Unexpected key in savedState: " + str);
                }
                jOoooOOo = OoooOOo(str, OooOOO);
                objO000000O = (Fragment.OooOOO) bundle.getParcelable(str);
                if (Oooo0OO(jOoooOOo)) {
                    c4579ooOOoO00 = this.OooO0oO;
                }
            }
            c4579ooOOoO00.OooOo00(jOoooOOo, objO000000O);
        }
        if (this.OooO0o.OooOOo0()) {
            return;
        }
        this.OooOO0o = true;
        this.OooOO0O = true;
        Oooo0oo();
        Ooooo00();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public long OooO0oo(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC2877o0o000O0
    public void OooOo0o(@InterfaceC1485da RecyclerView recyclerView) {
        C1827ih.OooO00o(this.OooO == null);
        FragmentMaxLifecycleEnforcer fragmentMaxLifecycleEnforcer = new FragmentMaxLifecycleEnforcer();
        this.OooO = fragmentMaxLifecycleEnforcer;
        fragmentMaxLifecycleEnforcer.OooO0O0(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC2877o0o000O0
    public void OooOoOO(@InterfaceC1485da RecyclerView recyclerView) {
        this.OooO.OooO0OO(recyclerView);
        this.OooO = null;
    }

    public final boolean Oooo(long j) {
        View viewOooooo;
        if (this.OooO0oo.OooO0o(j)) {
            return true;
        }
        Fragment fragmentOooOO0 = this.OooO0o.OooOO0(j);
        return (fragmentOooOO0 == null || (viewOooooo = fragmentOooOO0.Oooooo()) == null || viewOooooo.getParent() == null) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public final void Oooo00O(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    public void Oooo0O0(@InterfaceC1485da View view, @InterfaceC1485da FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public boolean Oooo0OO(long j) {
        return j >= 0 && j < ((long) OooO0oO());
    }

    @InterfaceC1485da
    public abstract Fragment Oooo0o0(int i);

    public final void Oooo0oO(int i) {
        long jOooO0oo = OooO0oo(i);
        if (this.OooO0o.OooO0o(jOooO0oo)) {
            return;
        }
        Fragment fragmentOooo0o0 = Oooo0o0(i);
        fragmentOooo0o0.o000oOoo(this.OooO0oO.OooOO0(jOooO0oo));
        this.OooO0o.OooOo00(jOooO0oo, fragmentOooo0o0);
    }

    public void Oooo0oo() {
        if (!this.OooOO0o || OooooO0()) {
            return;
        }
        C2578o00ooooo c2578o00ooooo = new C2578o00ooooo();
        for (int i = 0; i < this.OooO0o.OooOooO(); i++) {
            long jOooOOoo = this.OooO0o.OooOOoo(i);
            if (!Oooo0OO(jOooOOoo)) {
                c2578o00ooooo.add(Long.valueOf(jOooOOoo));
                this.OooO0oo.OooOo0o(jOooOOoo);
            }
        }
        if (!this.OooOO0O) {
            this.OooOO0o = false;
            for (int i2 = 0; i2 < this.OooO0o.OooOooO(); i2++) {
                long jOooOOoo2 = this.OooO0o.OooOOoo(i2);
                if (!Oooo(jOooOOoo2)) {
                    c2578o00ooooo.add(Long.valueOf(jOooOOoo2));
                }
            }
        }
        Iterator<E> it = c2578o00ooooo.iterator();
        while (it.hasNext()) {
            OoooOoo(((Long) it.next()).longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    /* JADX INFO: renamed from: OoooO, reason: merged with bridge method [inline-methods] */
    public final C4225oo0O0oO0 OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        return C4225oo0O0oO0.OoooO0(viewGroup);
    }

    public final Long OoooO0(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.OooO0oo.OooOooO(); i2++) {
            if (this.OooO0oo.OooOooo(i2).intValue() == i) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.OooO0oo.OooOOoo(i2));
            }
        }
        return lValueOf;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: OoooO0O, reason: merged with bridge method [inline-methods] */
    public final void OooOo(@InterfaceC1485da C4225oo0O0oO0 c4225oo0O0oO0, int i) {
        long jOooOOO = c4225oo0O0oO0.OooOOO();
        int id = c4225oo0O0oO0.OoooO0O().getId();
        Long lOoooO0 = OoooO0(id);
        if (lOoooO0 != null && lOoooO0.longValue() != jOooOOO) {
            OoooOoo(lOoooO0.longValue());
            this.OooO0oo.OooOo0o(lOoooO0.longValue());
        }
        this.OooO0oo.OooOo00(jOooOOO, Integer.valueOf(id));
        Oooo0oO(i);
        if (c4225oo0O0oO0.OoooO0O().isAttachedToWindow()) {
            OoooOo0(c4225oo0O0oO0);
        }
        Oooo0oo();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: OoooOO0, reason: merged with bridge method [inline-methods] */
    public final boolean OooOoo0(@InterfaceC1485da C4225oo0O0oO0 c4225oo0O0oO0) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: OoooOOO, reason: merged with bridge method [inline-methods] */
    public final void OooOooo(@InterfaceC1485da C4225oo0O0oO0 c4225oo0O0oO0) {
        Long lOoooO0 = OoooO0(c4225oo0O0oO0.OoooO0O().getId());
        if (lOoooO0 != null) {
            OoooOoo(lOoooO0.longValue());
            this.OooO0oo.OooOo0o(lOoooO0.longValue());
        }
    }

    public void OoooOo0(@InterfaceC1485da final C4225oo0O0oO0 c4225oo0O0oO0) {
        Fragment fragmentOooOO0 = this.OooO0o.OooOO0(c4225oo0O0oO0.OooOOO());
        if (fragmentOooOO0 == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutOoooO0O = c4225oo0O0oO0.OoooO0O();
        View viewOooooo = fragmentOooOO0.Oooooo();
        if (!fragmentOooOO0.o00o0O() && viewOooooo != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (fragmentOooOO0.o00o0O() && viewOooooo == null) {
            Ooooo0o(fragmentOooOO0, frameLayoutOoooO0O);
            return;
        }
        if (fragmentOooOO0.o00o0O() && viewOooooo.getParent() != null) {
            if (viewOooooo.getParent() != frameLayoutOoooO0O) {
                Oooo0O0(viewOooooo, frameLayoutOoooO0O);
                return;
            }
            return;
        }
        if (fragmentOooOO0.o00o0O()) {
            Oooo0O0(viewOooooo, frameLayoutOoooO0O);
            return;
        }
        if (OooooO0()) {
            if (this.OooO0o0.o000OO()) {
                return;
            }
            this.OooO0Oo.OooO00o(new OooOO0O() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.1
                @Override // androidx.lifecycle.OooOO0O
                public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                    if (FragmentStateAdapter.this.OooooO0()) {
                        return;
                    }
                    o0o000o.OooO00o().OooO0Oo(this);
                    if (c4225oo0O0oO0.OoooO0O().isAttachedToWindow()) {
                        FragmentStateAdapter.this.OoooOo0(c4225oo0O0oO0);
                    }
                }
            });
            return;
        }
        Ooooo0o(fragmentOooOO0, frameLayoutOoooO0O);
        List<OooO0o.OooO0O0> listOooO0OO = this.OooOO0.OooO0OO(fragmentOooOO0);
        try {
            fragmentOooOO0.o000oo00(false);
            this.OooO0o0.OooOo0().OooOO0O(fragmentOooOO0, "f" + c4225oo0O0oO0.OooOOO()).Oooo0oo(fragmentOooOO0, AbstractC0265OooO0oo.OooO0O0.STARTED).OooOOoo();
            this.OooO.OooO0Oo(false);
        } finally {
            this.OooOO0.OooO0O0(listOooO0OO);
        }
    }

    public void OoooOoO(@InterfaceC1485da OooO0o oooO0o) {
        this.OooOO0.OooO0o(oooO0o);
    }

    public final void OoooOoo(long j) {
        ViewParent parent;
        Fragment fragmentOooOO0 = this.OooO0o.OooOO0(j);
        if (fragmentOooOO0 == null) {
            return;
        }
        if (fragmentOooOO0.Oooooo() != null && (parent = fragmentOooOO0.Oooooo().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!Oooo0OO(j)) {
            this.OooO0oO.OooOo0o(j);
        }
        if (!fragmentOooOO0.o00o0O()) {
            this.OooO0o.OooOo0o(j);
            return;
        }
        if (OooooO0()) {
            this.OooOO0o = true;
            return;
        }
        if (fragmentOooOO0.o00o0O() && Oooo0OO(j)) {
            List<OooO0o.OooO0O0> listOooO0o0 = this.OooOO0.OooO0o0(fragmentOooOO0);
            Fragment.OooOOO oooOOOO000o000 = this.OooO0o0.o000o000(fragmentOooOO0);
            this.OooOO0.OooO0O0(listOooO0o0);
            this.OooO0oO.OooOo00(j, oooOOOO000o000);
        }
        List<OooO0o.OooO0O0> listOooO0Oo = this.OooOO0.OooO0Oo(fragmentOooOO0);
        try {
            this.OooO0o0.OooOo0().OooOoo0(fragmentOooOO0).OooOOoo();
            this.OooO0o.OooOo0o(j);
        } finally {
            this.OooOO0.OooO0O0(listOooO0Oo);
        }
    }

    public final void Ooooo00() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final OooO0O0 oooO0O0 = new OooO0O0();
        this.OooO0Oo.OooO00o(new OooOO0O() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter.4
            @Override // androidx.lifecycle.OooOO0O
            public void OooO0Oo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO00o oooO00o) {
                if (oooO00o == AbstractC0265OooO0oo.OooO00o.ON_DESTROY) {
                    handler.removeCallbacks(oooO0O0);
                    o0o000o.OooO00o().OooO0Oo(this);
                }
            }
        });
        handler.postDelayed(oooO0O0, 10000L);
    }

    public final void Ooooo0o(Fragment fragment, @InterfaceC1485da FrameLayout frameLayout) {
        this.OooO0o0.o000O0oO(new OooO00o(fragment, frameLayout), false);
    }

    public boolean OooooO0() {
        return this.OooO0o0.o0000OoO();
    }

    public void OooooOO(@InterfaceC1485da OooO0o oooO0o) {
        this.OooOO0.OooO0oO(oooO0o);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: o000oOoO, reason: merged with bridge method [inline-methods] */
    public final void OooOoo(@InterfaceC1485da C4225oo0O0oO0 c4225oo0O0oO0) {
        OoooOo0(c4225oo0O0oO0);
        Oooo0oo();
    }

    public FragmentStateAdapter(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da AbstractC0265OooO0oo abstractC0265OooO0oo) {
        this.OooO0o = new C4579ooOOoO00<>();
        this.OooO0oO = new C4579ooOOoO00<>();
        this.OooO0oo = new C4579ooOOoO00<>();
        this.OooOO0 = new C0337OooO0o0();
        this.OooOO0O = false;
        this.OooOO0o = false;
        this.OooO0o0 = fragmentManager;
        this.OooO0Oo = abstractC0265OooO0oo;
        super.Oooo00O(true);
    }

    public FragmentStateAdapter(@InterfaceC1485da ActivityC4194oo0O0000 activityC4194oo0O0000) {
        this(activityC4194oo0O0000.Oooooo(), activityC4194oo0O0000.OooO00o());
    }
}
