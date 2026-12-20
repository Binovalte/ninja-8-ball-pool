package com.ninja.engine;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.AbstractC0265OooO0oo;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0O0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC4206oo0O0O0 extends AbstractC1626fd {
    public static final String OooOO0 = "FragmentPagerAdapter";
    public static final boolean OooOO0O = false;

    @Deprecated
    public static final int OooOO0o = 0;
    public static final int OooOOO0 = 1;
    public boolean OooO;
    public final int OooO0o;
    public final FragmentManager OooO0o0;
    public androidx.fragment.app.OooOO0 OooO0oO;
    public Fragment OooO0oo;

    @Deprecated
    public AbstractC4206oo0O0O0(@InterfaceC1485da FragmentManager fragmentManager) {
        this(fragmentManager, 0);
    }

    public static String OooOo(int i, long j) {
        return "android:switcher:" + i + ":" + j;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooO0O0(@InterfaceC1485da ViewGroup viewGroup, int i, @InterfaceC1485da Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.OooO0oO == null) {
            this.OooO0oO = this.OooO0o0.OooOo0();
        }
        this.OooO0oO.OooOo0O(fragment);
        if (fragment.equals(this.OooO0oo)) {
            this.OooO0oo = null;
        }
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooO0Oo(@InterfaceC1485da ViewGroup viewGroup) {
        androidx.fragment.app.OooOO0 oooOO0 = this.OooO0oO;
        if (oooOO0 != null) {
            if (!this.OooO) {
                try {
                    this.OooO = true;
                    oooOO0.OooOo00();
                    this.OooO = false;
                } catch (Throwable th) {
                    this.OooO = false;
                    throw th;
                }
            }
            this.OooO0oO = null;
        }
    }

    @Override // com.ninja.engine.AbstractC1626fd
    @InterfaceC1485da
    public Object OooOO0(@InterfaceC1485da ViewGroup viewGroup, int i) {
        if (this.OooO0oO == null) {
            this.OooO0oO = this.OooO0o0.OooOo0();
        }
        long jOooOo0o = OooOo0o(i);
        Fragment fragmentO00oO0o = this.OooO0o0.o00oO0o(OooOo(viewGroup.getId(), jOooOo0o));
        if (fragmentO00oO0o != null) {
            this.OooO0oO.OooOOOo(fragmentO00oO0o);
        } else {
            fragmentO00oO0o = OooOo0O(i);
            this.OooO0oO.OooO0oO(viewGroup.getId(), fragmentO00oO0o, OooOo(viewGroup.getId(), jOooOo0o));
        }
        if (fragmentO00oO0o != this.OooO0oo) {
            fragmentO00oO0o.o000oo00(false);
            if (this.OooO0o == 1) {
                this.OooO0oO.Oooo0oo(fragmentO00oO0o, AbstractC0265OooO0oo.OooO0O0.STARTED);
            } else {
                fragmentO00oO0o.o000oooo(false);
            }
        }
        return fragmentO00oO0o;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public boolean OooOO0O(@InterfaceC1485da View view, @InterfaceC1485da Object obj) {
        return ((Fragment) obj).Oooooo() == view;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    @InterfaceC0711Ka
    public Parcelable OooOOOO() {
        return null;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooOOo0(@InterfaceC1485da ViewGroup viewGroup, int i, @InterfaceC1485da Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.OooO0oo;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.o000oo00(false);
                if (this.OooO0o == 1) {
                    if (this.OooO0oO == null) {
                        this.OooO0oO = this.OooO0o0.OooOo0();
                    }
                    this.OooO0oO.Oooo0oo(this.OooO0oo, AbstractC0265OooO0oo.OooO0O0.STARTED);
                } else {
                    this.OooO0oo.o000oooo(false);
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
            this.OooO0oo = fragment;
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

    public long OooOo0o(int i) {
        return i;
    }

    public AbstractC4206oo0O0O0(@InterfaceC1485da FragmentManager fragmentManager, int i) {
        this.OooO0oO = null;
        this.OooO0oo = null;
        this.OooO0o0 = fragmentManager;
        this.OooO0o = i;
    }

    @Override // com.ninja.engine.AbstractC1626fd
    public void OooOOO(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC0711Ka ClassLoader classLoader) {
    }
}
