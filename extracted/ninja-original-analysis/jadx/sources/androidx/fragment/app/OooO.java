package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.AbstractC1626fd;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class OooO extends AbstractC1626fd {
    public static final String OooOO0o = "FragmentStatePagerAdapt";

    @Deprecated
    public static final int OooOOO = 0;
    public static final boolean OooOOO0 = false;
    public static final int OooOOOO = 1;
    public ArrayList<Fragment> OooO;
    public final int OooO0o;
    public final FragmentManager OooO0o0;
    public OooOO0 OooO0oO;
    public ArrayList<Fragment.OooOOO> OooO0oo;
    public Fragment OooOO0;
    public boolean OooOO0O;

    @Deprecated
    public OooO(@InterfaceC1485da FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooO0O0(@InterfaceC1485da ViewGroup viewGroup, int i, @InterfaceC1485da Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.OooO0oO == null) {
            this.OooO0oO = this.OooO0o0.OooOo0();
        }
        while (this.OooO0oo.size() <= i) {
            this.OooO0oo.add(null);
        }
        this.OooO0oo.set(i, fragment.o00o0O() ? this.OooO0o0.o000o000(fragment) : null);
        this.OooO.set(i, null);
        this.OooO0oO.OooOoo0(fragment);
        if (fragment.equals(this.OooOO0)) {
            this.OooOO0 = null;
        }
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooO0Oo(@InterfaceC1485da ViewGroup viewGroup) {
        OooOO0 oooOO0 = this.OooO0oO;
        if (oooOO0 != null) {
            if (!this.OooOO0O) {
                try {
                    this.OooOO0O = true;
                    oooOO0.OooOo00();
                    this.OooOO0O = false;
                } catch (Throwable th) {
                    this.OooOO0O = false;
                    throw th;
                }
            }
            this.OooO0oO = null;
        }
    }

    @Override // com.ninja.engine.AbstractC1626fd
    @InterfaceC1485da
    public Object OooOO0(@InterfaceC1485da ViewGroup viewGroup, int i) {
        Fragment.OooOOO oooOOO;
        Fragment fragment;
        if (this.OooO.size() > i && (fragment = this.OooO.get(i)) != null) {
            return fragment;
        }
        if (this.OooO0oO == null) {
            this.OooO0oO = this.OooO0o0.OooOo0();
        }
        Fragment fragmentOooOo0O = OooOo0O(i);
        if (this.OooO0oo.size() > i && (oooOOO = this.OooO0oo.get(i)) != null) {
            fragmentOooOo0O.o000oOoo(oooOOO);
        }
        while (this.OooO.size() <= i) {
            this.OooO.add(null);
        }
        fragmentOooOo0O.o000oo00(false);
        if (this.OooO0o == 0) {
            fragmentOooOo0O.o000oooo(false);
        }
        this.OooO.set(i, fragmentOooOo0O);
        this.OooO0oO.OooO0o(viewGroup.getId(), fragmentOooOo0O);
        if (this.OooO0o == 1) {
            this.OooO0oO.Oooo0oo(fragmentOooOo0O, AbstractC0265OooO0oo.OooO0O0.STARTED);
        }
        return fragmentOooOo0O;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public boolean OooOO0O(@InterfaceC1485da View view, @InterfaceC1485da Object obj) {
        return ((Fragment) obj).Oooooo() == view;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooOOO(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC0711Ka ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.OooO0oo.clear();
            this.OooO.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.OooO0oo.add((Fragment.OooOOO) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    Fragment fragmentO000000O = this.OooO0o0.o000000O(bundle, str);
                    if (fragmentO000000O != null) {
                        while (this.OooO.size() <= i) {
                            this.OooO.add(null);
                        }
                        fragmentO000000O.o000oo00(false);
                        this.OooO.set(i, fragmentO000000O);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Bad fragment at key ");
                        sb.append(str);
                    }
                }
            }
        }
    }

    @Override // com.ninja.engine.AbstractC1626fd
    @InterfaceC0711Ka
    public Parcelable OooOOOO() {
        Bundle bundle;
        if (this.OooO0oo.size() > 0) {
            bundle = new Bundle();
            Fragment.OooOOO[] oooOOOArr = new Fragment.OooOOO[this.OooO0oo.size()];
            this.OooO0oo.toArray(oooOOOArr);
            bundle.putParcelableArray("states", oooOOOArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.OooO.size(); i++) {
            Fragment fragment = this.OooO.get(i);
            if (fragment != null && fragment.o00o0O()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.OooO0o0.o000O0o0(bundle, "f" + i, fragment);
            }
        }
        return bundle;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooOOo0(@InterfaceC1485da ViewGroup viewGroup, int i, @InterfaceC1485da Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.OooOO0;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.o000oo00(false);
                if (this.OooO0o == 1) {
                    if (this.OooO0oO == null) {
                        this.OooO0oO = this.OooO0o0.OooOo0();
                    }
                    this.OooO0oO.Oooo0oo(this.OooOO0, AbstractC0265OooO0oo.OooO0O0.STARTED);
                } else {
                    this.OooOO0.o000oooo(false);
                }
            }
            fragment.o000oo00(true);
            if (this.OooO0o == 1) {
                if (this.OooO0oO == null) {
                    this.OooO0oO = this.OooO0o0.OooOo0();
                }
                this.OooO0oO.Oooo0oo(fragment, AbstractC0265OooO0oo.OooO0O0.RESUMED);
            } else {
                fragment.o000oooo(true);
            }
            this.OooOO0 = fragment;
        }
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooOo00(@InterfaceC1485da ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @InterfaceC1485da
    public abstract Fragment OooOo0O(int i);

    public OooO(@InterfaceC1485da FragmentManager fragmentManager, int i) {
        this.OooO0oO = null;
        this.OooO0oo = new ArrayList<>();
        this.OooO = new ArrayList<>();
        this.OooOO0 = null;
        this.OooO0o0 = fragmentManager;
        this.OooO0o = i;
    }
}
