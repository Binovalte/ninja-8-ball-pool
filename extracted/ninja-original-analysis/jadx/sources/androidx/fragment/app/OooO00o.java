package androidx.fragment.app;

import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.C3545oOO0ooOO;
import com.ninja.engine.C3781oOo00O00;
import com.ninja.engine.C4316oo0o0OO0;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1485da;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o extends OooOO0 implements FragmentManager.OooOO0, FragmentManager.InterfaceC0250OooOOo0 {
    public static final String OoooO0 = "FragmentManager";
    public int Oooo;
    public final FragmentManager Oooo0oO;
    public boolean Oooo0oo;
    public boolean OoooO00;

    public OooO00o(@InterfaceC1485da OooO00o oooO00o) {
        super(oooO00o.Oooo0oO.o00000(), oooO00o.Oooo0oO.o00000OO() != null ? oooO00o.Oooo0oO.o00000OO().OooOOO0().getClassLoader() : null, oooO00o);
        this.Oooo = -1;
        this.OoooO00 = false;
        this.Oooo0oO = oooO00o.Oooo0oO;
        this.Oooo0oo = oooO00o.Oooo0oo;
        this.Oooo = oooO00o.Oooo;
        this.OoooO00 = oooO00o.OoooO00;
    }

    @Override // androidx.fragment.app.FragmentManager.OooOO0
    @InterfaceC0711Ka
    public CharSequence OooO00o() {
        return this.OooOO0o != 0 ? this.Oooo0oO.o00000OO().OooOOO0().getText(this.OooOO0o) : this.OooOOO0;
    }

    @Override // androidx.fragment.app.FragmentManager.InterfaceC0250OooOOo0
    public boolean OooO0O0(@InterfaceC1485da ArrayList<OooO00o> arrayList, @InterfaceC1485da ArrayList<Boolean> arrayList2) {
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Run: ");
            sb.append(this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.OooO) {
            return true;
        }
        this.Oooo0oO.OooOOO0(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentManager.OooOO0
    public int OooO0OO() {
        return this.OooOOO;
    }

    @Override // androidx.fragment.app.FragmentManager.OooOO0
    public int OooO0Oo() {
        return this.OooOO0o;
    }

    @Override // androidx.fragment.app.FragmentManager.OooOO0
    @InterfaceC0711Ka
    public CharSequence OooO0o0() {
        return this.OooOOO != 0 ? this.Oooo0oO.o00000OO().OooOOO0().getText(this.OooOOO) : this.OooOOOO;
    }

    @Override // androidx.fragment.app.OooOO0
    public int OooOOo() {
        return OoooOOO(true);
    }

    @Override // androidx.fragment.app.OooOO0
    public int OooOOo0() {
        return OoooOOO(false);
    }

    @Override // androidx.fragment.app.OooOO0
    public void OooOOoo() {
        OooOo0o();
        this.Oooo0oO.o0OoOo0(this, false);
    }

    @Override // androidx.fragment.app.OooOO0
    public void OooOo(int i, Fragment fragment, @InterfaceC0711Ka String str, int i2) {
        super.OooOo(i, fragment, str, i2);
        fragment.Oooo0o0 = this.Oooo0oO;
    }

    @Override // androidx.fragment.app.OooOO0
    public void OooOo00() {
        OooOo0o();
        this.Oooo0oO.o0OoOo0(this, true);
    }

    @Override // androidx.fragment.app.OooOO0
    @InterfaceC1485da
    public OooOO0 OooOo0O(@InterfaceC1485da Fragment fragment) {
        FragmentManager fragmentManager = fragment.Oooo0o0;
        if (fragmentManager == null || fragmentManager == this.Oooo0oO) {
            return super.OooOo0O(fragment);
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.OooOO0
    @InterfaceC1485da
    public OooOO0 OooOoO0(@InterfaceC1485da Fragment fragment) {
        FragmentManager fragmentManager = fragment.Oooo0o0;
        if (fragmentManager == null || fragmentManager == this.Oooo0oO) {
            return super.OooOoO0(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.OooOO0
    public boolean OooOoOO() {
        return this.OooO0OO.isEmpty();
    }

    @Override // androidx.fragment.app.OooOO0
    @InterfaceC1485da
    public OooOO0 OooOoo0(@InterfaceC1485da Fragment fragment) {
        FragmentManager fragmentManager = fragment.Oooo0o0;
        if (fragmentManager == null || fragmentManager == this.Oooo0oO) {
            return super.OooOoo0(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.OooOO0
    @InterfaceC1485da
    public OooOO0 Oooo(@InterfaceC0711Ka Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.Oooo0o0) == null || fragmentManager == this.Oooo0oO) {
            return super.Oooo(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.OooOO0
    @InterfaceC1485da
    public OooOO0 Oooo0oo(@InterfaceC1485da Fragment fragment, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        if (fragment.Oooo0o0 != this.Oooo0oO) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.Oooo0oO);
        }
        if (oooO0O0 == AbstractC0265OooO0oo.OooO0O0.INITIALIZED && fragment.OooOOoo > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + oooO0O0 + " after the Fragment has been created");
        }
        if (oooO0O0 != AbstractC0265OooO0oo.OooO0O0.DESTROYED) {
            return super.Oooo0oo(fragment, oooO0O0);
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + oooO0O0 + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    @Override // androidx.fragment.app.OooOO0
    @InterfaceC1485da
    public OooOO0 OoooO(@InterfaceC1485da Fragment fragment) {
        FragmentManager fragmentManager = fragment.Oooo0o0;
        if (fragmentManager == null || fragmentManager == this.Oooo0oO) {
            return super.OoooO(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public void OoooOO0(int i) {
        if (this.OooO) {
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Bump nesting in ");
                sb.append(this);
                sb.append(" by ");
                sb.append(i);
            }
            int size = this.OooO0OO.size();
            for (int i2 = 0; i2 < size; i2++) {
                OooOO0.OooO00o oooO00o = this.OooO0OO.get(i2);
                Fragment fragment = oooO00o.OooO0O0;
                if (fragment != null) {
                    fragment.Oooo0OO += i;
                    if (FragmentManager.o0000O(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Bump nesting of ");
                        sb2.append(oooO00o.OooO0O0);
                        sb2.append(" to ");
                        sb2.append(oooO00o.OooO0O0.Oooo0OO);
                    }
                }
            }
        }
    }

    public int OoooOOO(boolean z) {
        if (this.Oooo0oo) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.o0000O(2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Commit: ");
            sb.append(this);
            PrintWriter printWriter = new PrintWriter(new C3781oOo00O00("FragmentManager"));
            OoooOOo(C4316oo0o0OO0.OooO00o.OooOo0O, printWriter);
            printWriter.close();
        }
        this.Oooo0oo = true;
        this.Oooo = this.OooO ? this.Oooo0oO.OooOOo() : -1;
        this.Oooo0oO.Oooooo(this, z);
        return this.Oooo;
    }

    public void OoooOOo(String str, PrintWriter printWriter) {
        OoooOo0(str, printWriter, true);
    }

    public void OoooOo0(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.OooOO0O);
            printWriter.print(" mIndex=");
            printWriter.print(this.Oooo);
            printWriter.print(" mCommitted=");
            printWriter.println(this.Oooo0oo);
            if (this.OooO0oo != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.OooO0oo));
            }
            if (this.OooO0Oo != 0 || this.OooO0o0 != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.OooO0Oo));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.OooO0o0));
            }
            if (this.OooO0o != 0 || this.OooO0oO != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.OooO0o));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.OooO0oO));
            }
            if (this.OooOO0o != 0 || this.OooOOO0 != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.OooOO0o));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.OooOOO0);
            }
            if (this.OooOOO != 0 || this.OooOOOO != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.OooOOO));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.OooOOOO);
            }
        }
        if (this.OooO0OO.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.OooO0OO.size();
        for (int i = 0; i < size; i++) {
            OooOO0.OooO00o oooO00o = this.OooO0OO.get(i);
            switch (oooO00o.OooO00o) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = C3545oOO0ooOO.Oooo0oo;
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + oooO00o.OooO00o;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(oooO00o.OooO0O0);
            if (z) {
                if (oooO00o.OooO0Oo != 0 || oooO00o.OooO0o0 != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(oooO00o.OooO0Oo));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(oooO00o.OooO0o0));
                }
                if (oooO00o.OooO0o != 0 || oooO00o.OooO0oO != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(oooO00o.OooO0o));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(oooO00o.OooO0oO));
                }
            }
        }
    }

    public void OoooOoO() {
        FragmentManager fragmentManager;
        int size = this.OooO0OO.size();
        for (int i = 0; i < size; i++) {
            OooOO0.OooO00o oooO00o = this.OooO0OO.get(i);
            Fragment fragment = oooO00o.OooO0O0;
            if (fragment != null) {
                fragment.Oooo000 = this.OoooO00;
                fragment.o000oo0O(false);
                fragment.o000oo0(this.OooO0oo);
                fragment.o000ooo0(this.OooOOOo, this.OooOOo0);
            }
            switch (oooO00o.OooO00o) {
                case 1:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o00O(fragment, false);
                    this.Oooo0oO.OooOOO(fragment);
                    continue;
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + oooO00o.OooO00o);
                case 3:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000O0oo(fragment);
                    continue;
                    break;
                case 4:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o0000O0(fragment);
                    continue;
                    break;
                case 5:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o00O(fragment, false);
                    this.Oooo0oO.o000o0o0(fragment);
                    continue;
                    break;
                case 6:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.OooOooo(fragment);
                    continue;
                    break;
                case 7:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o00O(fragment, false);
                    this.Oooo0oO.OooOo00(fragment);
                    continue;
                    break;
                case 8:
                    fragmentManager = this.Oooo0oO;
                    break;
                case 9:
                    fragmentManager = this.Oooo0oO;
                    fragment = null;
                    break;
                case 10:
                    this.Oooo0oO.oooo00o(fragment, oooO00o.OooO);
                    continue;
                    break;
            }
            fragmentManager.o000o0O0(fragment);
        }
    }

    public void OoooOoo() {
        FragmentManager fragmentManager;
        for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
            OooOO0.OooO00o oooO00o = this.OooO0OO.get(size);
            Fragment fragment = oooO00o.OooO0O0;
            if (fragment != null) {
                fragment.Oooo000 = this.OoooO00;
                fragment.o000oo0O(true);
                fragment.o000oo0(FragmentManager.o000OoOO(this.OooO0oo));
                fragment.o000ooo0(this.OooOOo0, this.OooOOOo);
            }
            switch (oooO00o.OooO00o) {
                case 1:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o00O(fragment, true);
                    this.Oooo0oO.o000O0oo(fragment);
                    continue;
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + oooO00o.OooO00o);
                case 3:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.OooOOO(fragment);
                    continue;
                    break;
                case 4:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o0o0(fragment);
                    continue;
                    break;
                case 5:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o00O(fragment, true);
                    this.Oooo0oO.o0000O0(fragment);
                    continue;
                    break;
                case 6:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.OooOo00(fragment);
                    continue;
                    break;
                case 7:
                    fragment.o000o0O0(oooO00o.OooO0Oo, oooO00o.OooO0o0, oooO00o.OooO0o, oooO00o.OooO0oO);
                    this.Oooo0oO.o000o00O(fragment, true);
                    this.Oooo0oO.OooOooo(fragment);
                    continue;
                    break;
                case 8:
                    fragmentManager = this.Oooo0oO;
                    fragment = null;
                    break;
                case 9:
                    fragmentManager = this.Oooo0oO;
                    break;
                case 10:
                    this.Oooo0oO.oooo00o(fragment, oooO00o.OooO0oo);
                    continue;
                    break;
            }
            fragmentManager.o000o0O0(fragment);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b6  */
    public Fragment Ooooo00(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.OooO0OO.size()) {
            OooOO0.OooO00o oooO00o = this.OooO0OO.get(i);
            int i2 = oooO00o.OooO00o;
            if (i2 == 1) {
                arrayList.add(oooO00o.OooO0O0);
            } else if (i2 == 2) {
                Fragment fragment3 = oooO00o.OooO0O0;
                int i3 = fragment3.OoooO00;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.OoooO00 == i3) {
                        if (fragment4 == fragment3) {
                            z = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.OooO0OO.add(i, new OooOO0.OooO00o(9, fragment4, true));
                                i++;
                                fragment2 = null;
                            }
                            OooOO0.OooO00o oooO00o2 = new OooOO0.OooO00o(3, fragment4, true);
                            oooO00o2.OooO0Oo = oooO00o.OooO0Oo;
                            oooO00o2.OooO0o = oooO00o.OooO0o;
                            oooO00o2.OooO0o0 = oooO00o.OooO0o0;
                            oooO00o2.OooO0oO = oooO00o.OooO0oO;
                            this.OooO0OO.add(i, oooO00o2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z) {
                    this.OooO0OO.remove(i);
                    i--;
                } else {
                    oooO00o.OooO00o = 1;
                    oooO00o.OooO0OO = true;
                    arrayList.add(fragment3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(oooO00o.OooO0O0);
                Fragment fragment5 = oooO00o.OooO0O0;
                if (fragment5 == fragment2) {
                    this.OooO0OO.add(i, new OooOO0.OooO00o(9, fragment5));
                    i++;
                    fragment2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(oooO00o.OooO0O0);
            } else if (i2 == 8) {
                this.OooO0OO.add(i, new OooOO0.OooO00o(9, fragment2, true));
                oooO00o.OooO0OO = true;
                i++;
                fragment2 = oooO00o.OooO0O0;
            }
            i++;
        }
        return fragment2;
    }

    public void Ooooo0o() {
        if (this.OooOOoo != null) {
            for (int i = 0; i < this.OooOOoo.size(); i++) {
                this.OooOOoo.get(i).run();
            }
            this.OooOOoo = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public Fragment OooooO0(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
            OooOO0.OooO00o oooO00o = this.OooO0OO.get(size);
            int i = oooO00o.OooO00o;
            if (i == 1) {
                arrayList.remove(oooO00o.OooO0O0);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(oooO00o.OooO0O0);
                        break;
                    case 7:
                        arrayList.remove(oooO00o.OooO0O0);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = oooO00o.OooO0O0;
                        break;
                    case 10:
                        oooO00o.OooO = oooO00o.OooO0oo;
                        break;
                }
            } else {
                arrayList.add(oooO00o.OooO0O0);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.FragmentManager.OooOO0
    public int getId() {
        return this.Oooo;
    }

    @Override // androidx.fragment.app.FragmentManager.OooOO0
    @InterfaceC0711Ka
    public String getName() {
        return this.OooOO0O;
    }

    public void o000oOoO() {
        int size = this.OooO0OO.size() - 1;
        while (size >= 0) {
            OooOO0.OooO00o oooO00o = this.OooO0OO.get(size);
            if (oooO00o.OooO0OO) {
                if (oooO00o.OooO00o == 8) {
                    oooO00o.OooO0OO = false;
                    this.OooO0OO.remove(size - 1);
                    size--;
                } else {
                    int i = oooO00o.OooO0O0.OoooO00;
                    oooO00o.OooO00o = 2;
                    oooO00o.OooO0OO = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        OooOO0.OooO00o oooO00o2 = this.OooO0OO.get(i2);
                        if (oooO00o2.OooO0OO && oooO00o2.OooO0O0.OoooO00 == i) {
                            this.OooO0OO.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.Oooo >= 0) {
            sb.append(" #");
            sb.append(this.Oooo);
        }
        if (this.OooOO0O != null) {
            sb.append(" ");
            sb.append(this.OooOO0O);
        }
        sb.append("}");
        return sb.toString();
    }

    public OooO00o(@InterfaceC1485da FragmentManager fragmentManager) {
        super(fragmentManager.o00000(), fragmentManager.o00000OO() != null ? fragmentManager.o00000OO().OooOOO0().getClassLoader() : null);
        this.Oooo = -1;
        this.OoooO00 = false;
        this.Oooo0oO = fragmentManager;
    }
}
