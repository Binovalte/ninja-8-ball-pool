package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C4213oo0O0Oo0;
import com.ninja.engine.C4222oo0O0o00;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC2365o00O0000;
import com.ninja.engine.InterfaceC2405o00OO000;
import com.ninja.engine.InterfaceC4558ooOOOoO;
import com.ninja.engine.InterfaceC5439ww;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooOO0 {
    public static final int OooOo = 4;
    public static final int OooOo0 = 1;
    public static final int OooOo00 = 0;
    public static final int OooOo0O = 2;
    public static final int OooOo0o = 3;
    public static final int OooOoO = 6;
    public static final int OooOoO0 = 5;
    public static final int OooOoOO = 7;
    public static final int OooOoo = 9;
    public static final int OooOoo0 = 8;
    public static final int OooOooO = 10;
    public static final int OooOooo = 4096;
    public static final int Oooo0 = 4097;
    public static final int Oooo000 = 8192;
    public static final int Oooo00O = -1;
    public static final int Oooo00o = 0;
    public static final int Oooo0O0 = 8194;
    public static final int Oooo0OO = 4099;
    public static final int Oooo0o = 8197;
    public static final int Oooo0o0 = 4100;
    public boolean OooO;
    public final C0257OooO0o0 OooO00o;
    public final ClassLoader OooO0O0;
    public ArrayList<OooO00o> OooO0OO;
    public int OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public int OooO0oO;
    public int OooO0oo;
    public boolean OooOO0;

    @InterfaceC0711Ka
    public String OooOO0O;
    public int OooOO0o;
    public int OooOOO;
    public CharSequence OooOOO0;
    public CharSequence OooOOOO;
    public ArrayList<String> OooOOOo;
    public boolean OooOOo;
    public ArrayList<String> OooOOo0;
    public ArrayList<Runnable> OooOOoo;

    public static final class OooO00o {
        public AbstractC0265OooO0oo.OooO0O0 OooO;
        public int OooO00o;
        public Fragment OooO0O0;
        public boolean OooO0OO;
        public int OooO0Oo;
        public int OooO0o;
        public int OooO0o0;
        public int OooO0oO;
        public AbstractC0265OooO0oo.OooO0O0 OooO0oo;

        public OooO00o() {
        }

        public OooO00o(int i, Fragment fragment) {
            this.OooO00o = i;
            this.OooO0O0 = fragment;
            this.OooO0OO = false;
            AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
            this.OooO0oo = oooO0O0;
            this.OooO = oooO0O0;
        }

        public OooO00o(int i, @InterfaceC1485da Fragment fragment, AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
            this.OooO00o = i;
            this.OooO0O0 = fragment;
            this.OooO0OO = false;
            this.OooO0oo = fragment.Ooooooo;
            this.OooO = oooO0O0;
        }

        public OooO00o(int i, Fragment fragment, boolean z) {
            this.OooO00o = i;
            this.OooO0O0 = fragment;
            this.OooO0OO = z;
            AbstractC0265OooO0oo.OooO0O0 oooO0O0 = AbstractC0265OooO0oo.OooO0O0.RESUMED;
            this.OooO0oo = oooO0O0;
            this.OooO = oooO0O0;
        }

        public OooO00o(OooO00o oooO00o) {
            this.OooO00o = oooO00o.OooO00o;
            this.OooO0O0 = oooO00o.OooO0O0;
            this.OooO0OO = oooO00o.OooO0OO;
            this.OooO0Oo = oooO00o.OooO0Oo;
            this.OooO0o0 = oooO00o.OooO0o0;
            this.OooO0o = oooO00o.OooO0o;
            this.OooO0oO = oooO00o.OooO0oO;
            this.OooO0oo = oooO00o.OooO0oo;
            this.OooO = oooO00o.OooO;
        }
    }

    @Deprecated
    public OooOO0() {
        this.OooO0OO = new ArrayList<>();
        this.OooOO0 = true;
        this.OooOOo = false;
        this.OooO00o = null;
        this.OooO0O0 = null;
    }

    @InterfaceC1485da
    public final OooOO0 OooO(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Class<? extends Fragment> cls, @InterfaceC0711Ka Bundle bundle, @InterfaceC0711Ka String str) {
        return OooO0oO(i, OooOo0(cls, bundle), str);
    }

    @InterfaceC1485da
    public OooOO0 OooO0o(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Fragment fragment) {
        OooOo(i, fragment, null, 1);
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OooO0oO(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Fragment fragment, @InterfaceC0711Ka String str) {
        OooOo(i, fragment, str, 1);
        return this;
    }

    @InterfaceC1485da
    public final OooOO0 OooO0oo(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Class<? extends Fragment> cls, @InterfaceC0711Ka Bundle bundle) {
        return OooO0o(i, OooOo0(cls, bundle));
    }

    public OooOO0 OooOO0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da Fragment fragment, @InterfaceC0711Ka String str) {
        fragment.OoooOoO = viewGroup;
        return OooO0oO(viewGroup.getId(), fragment, str);
    }

    @InterfaceC1485da
    public OooOO0 OooOO0O(@InterfaceC1485da Fragment fragment, @InterfaceC0711Ka String str) {
        OooOo(0, fragment, str, 1);
        return this;
    }

    @InterfaceC1485da
    public final OooOO0 OooOO0o(@InterfaceC1485da Class<? extends Fragment> cls, @InterfaceC0711Ka Bundle bundle, @InterfaceC0711Ka String str) {
        return OooOO0O(OooOo0(cls, bundle), str);
    }

    @InterfaceC1485da
    public OooOO0 OooOOO(@InterfaceC1485da View view, @InterfaceC1485da String str) {
        if (C4222oo0O0o00.OooO0o()) {
            String strOo0o0Oo = C1864jG.oo0o0Oo(view);
            if (strOo0o0Oo == null) {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
            if (this.OooOOOo == null) {
                this.OooOOOo = new ArrayList<>();
                this.OooOOo0 = new ArrayList<>();
            } else {
                if (this.OooOOo0.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                }
                if (this.OooOOOo.contains(strOo0o0Oo)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + strOo0o0Oo + "' has already been added to the transaction.");
                }
            }
            this.OooOOOo.add(strOo0o0Oo);
            this.OooOOo0.add(str);
        }
        return this;
    }

    public void OooOOO0(OooO00o oooO00o) {
        this.OooO0OO.add(oooO00o);
        oooO00o.OooO0Oo = this.OooO0Oo;
        oooO00o.OooO0o0 = this.OooO0o0;
        oooO00o.OooO0o = this.OooO0o;
        oooO00o.OooO0oO = this.OooO0oO;
    }

    @InterfaceC1485da
    public OooOO0 OooOOOO(@InterfaceC0711Ka String str) {
        if (!this.OooOO0) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.OooO = true;
        this.OooOO0O = str;
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OooOOOo(@InterfaceC1485da Fragment fragment) {
        OooOOO0(new OooO00o(7, fragment));
        return this;
    }

    public abstract int OooOOo();

    public abstract int OooOOo0();

    public abstract void OooOOoo();

    public void OooOo(int i, Fragment fragment, @InterfaceC0711Ka String str, int i2) {
        String str2 = fragment.OoooooO;
        if (str2 != null) {
            C4213oo0O0Oo0.OooO(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.OoooO0;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.OoooO0 + " now " + str);
            }
            fragment.OoooO0 = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.Oooo;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.Oooo + " now " + i);
            }
            fragment.Oooo = i;
            fragment.OoooO00 = i;
        }
        OooOOO0(new OooO00o(i2, fragment));
    }

    @InterfaceC1485da
    public final Fragment OooOo0(@InterfaceC1485da Class<? extends Fragment> cls, @InterfaceC0711Ka Bundle bundle) {
        C0257OooO0o0 c0257OooO0o0 = this.OooO00o;
        if (c0257OooO0o0 == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        ClassLoader classLoader = this.OooO0O0;
        if (classLoader == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        Fragment fragmentOooO00o = c0257OooO0o0.OooO00o(classLoader, cls.getName());
        if (bundle != null) {
            fragmentOooO00o.o000o0O(bundle);
        }
        return fragmentOooO00o;
    }

    public abstract void OooOo00();

    @InterfaceC1485da
    public OooOO0 OooOo0O(@InterfaceC1485da Fragment fragment) {
        OooOOO0(new OooO00o(6, fragment));
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OooOo0o() {
        if (this.OooO) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.OooOO0 = false;
        return this;
    }

    public boolean OooOoO() {
        return this.OooOO0;
    }

    @InterfaceC1485da
    public OooOO0 OooOoO0(@InterfaceC1485da Fragment fragment) {
        OooOOO0(new OooO00o(4, fragment));
        return this;
    }

    public boolean OooOoOO() {
        return this.OooO0OO.isEmpty();
    }

    @InterfaceC1485da
    public OooOO0 OooOoo(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Fragment fragment) {
        return OooOooO(i, fragment, null);
    }

    @InterfaceC1485da
    public OooOO0 OooOoo0(@InterfaceC1485da Fragment fragment) {
        OooOOO0(new OooO00o(3, fragment));
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OooOooO(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Fragment fragment, @InterfaceC0711Ka String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        OooOo(i, fragment, str, 2);
        return this;
    }

    @InterfaceC1485da
    public final OooOO0 OooOooo(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Class<? extends Fragment> cls, @InterfaceC0711Ka Bundle bundle) {
        return Oooo000(i, cls, bundle, null);
    }

    @InterfaceC1485da
    public OooOO0 Oooo(@InterfaceC0711Ka Fragment fragment) {
        OooOOO0(new OooO00o(8, fragment));
        return this;
    }

    @InterfaceC1485da
    @Deprecated
    public OooOO0 Oooo0(@InterfaceC1513dw int i) {
        this.OooOOO = i;
        this.OooOOOO = null;
        return this;
    }

    @InterfaceC1485da
    public final OooOO0 Oooo000(@InterfaceC4558ooOOOoO int i, @InterfaceC1485da Class<? extends Fragment> cls, @InterfaceC0711Ka Bundle bundle, @InterfaceC0711Ka String str) {
        return OooOooO(i, OooOo0(cls, bundle), str);
    }

    @InterfaceC1485da
    public OooOO0 Oooo00O(@InterfaceC1485da Runnable runnable) {
        OooOo0o();
        if (this.OooOOoo == null) {
            this.OooOOoo = new ArrayList<>();
        }
        this.OooOOoo.add(runnable);
        return this;
    }

    @InterfaceC1485da
    @Deprecated
    public OooOO0 Oooo00o(boolean z) {
        return OoooO00(z);
    }

    @InterfaceC1485da
    @Deprecated
    public OooOO0 Oooo0O0(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOOO = 0;
        this.OooOOOO = charSequence;
        return this;
    }

    @InterfaceC1485da
    @Deprecated
    public OooOO0 Oooo0OO(@InterfaceC1513dw int i) {
        this.OooOO0o = i;
        this.OooOOO0 = null;
        return this;
    }

    @InterfaceC1485da
    public OooOO0 Oooo0o(@InterfaceC2365o00O0000 @InterfaceC2405o00OO000 int i, @InterfaceC2365o00O0000 @InterfaceC2405o00OO000 int i2) {
        return Oooo0oO(i, i2, 0, 0);
    }

    @InterfaceC1485da
    @Deprecated
    public OooOO0 Oooo0o0(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOO0o = 0;
        this.OooOOO0 = charSequence;
        return this;
    }

    @InterfaceC1485da
    public OooOO0 Oooo0oO(@InterfaceC2365o00O0000 @InterfaceC2405o00OO000 int i, @InterfaceC2365o00O0000 @InterfaceC2405o00OO000 int i2, @InterfaceC2365o00O0000 @InterfaceC2405o00OO000 int i3, @InterfaceC2365o00O0000 @InterfaceC2405o00OO000 int i4) {
        this.OooO0Oo = i;
        this.OooO0o0 = i2;
        this.OooO0o = i3;
        this.OooO0oO = i4;
        return this;
    }

    @InterfaceC1485da
    public OooOO0 Oooo0oo(@InterfaceC1485da Fragment fragment, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        OooOOO0(new OooO00o(10, fragment, oooO0O0));
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OoooO(@InterfaceC1485da Fragment fragment) {
        OooOOO0(new OooO00o(5, fragment));
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OoooO0(int i) {
        this.OooO0oo = i;
        return this;
    }

    @InterfaceC1485da
    public OooOO0 OoooO00(boolean z) {
        this.OooOOo = z;
        return this;
    }

    @InterfaceC1485da
    @Deprecated
    public OooOO0 OoooO0O(@InterfaceC5439ww int i) {
        return this;
    }

    public OooOO0(@InterfaceC1485da C0257OooO0o0 c0257OooO0o0, @InterfaceC0711Ka ClassLoader classLoader) {
        this.OooO0OO = new ArrayList<>();
        this.OooOO0 = true;
        this.OooOOo = false;
        this.OooO00o = c0257OooO0o0;
        this.OooO0O0 = classLoader;
    }

    public OooOO0(@InterfaceC1485da C0257OooO0o0 c0257OooO0o0, @InterfaceC0711Ka ClassLoader classLoader, @InterfaceC1485da OooOO0 oooOO0) {
        this(c0257OooO0o0, classLoader);
        Iterator<OooO00o> it = oooOO0.OooO0OO.iterator();
        while (it.hasNext()) {
            this.OooO0OO.add(new OooO00o(it.next()));
        }
        this.OooO0Oo = oooOO0.OooO0Oo;
        this.OooO0o0 = oooOO0.OooO0o0;
        this.OooO0o = oooOO0.OooO0o;
        this.OooO0oO = oooOO0.OooO0oO;
        this.OooO0oo = oooOO0.OooO0oo;
        this.OooO = oooOO0.OooO;
        this.OooOO0 = oooOO0.OooOO0;
        this.OooOO0O = oooOO0.OooOO0O;
        this.OooOOO = oooOO0.OooOOO;
        this.OooOOOO = oooOO0.OooOOOO;
        this.OooOO0o = oooOO0.OooOO0o;
        this.OooOOO0 = oooOO0.OooOOO0;
        if (oooOO0.OooOOOo != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            this.OooOOOo = arrayList;
            arrayList.addAll(oooOO0.OooOOOo);
        }
        if (oooOO0.OooOOo0 != null) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            this.OooOOo0 = arrayList2;
            arrayList2.addAll(oooOO0.OooOOo0);
        }
        this.OooOOo = oooOO0.OooOOo;
    }
}
