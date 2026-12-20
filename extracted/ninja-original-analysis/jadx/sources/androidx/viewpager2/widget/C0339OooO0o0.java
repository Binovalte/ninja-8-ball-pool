package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.C2378o00O0OO;
import com.ninja.engine.InterfaceC1485da;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.viewpager2.widget.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0339OooO0o0 extends RecyclerView.AbstractC0322OooOo0 {
    public static final int OooOOO = 0;
    public static final int OooOOOO = 1;
    public static final int OooOOOo = 2;
    public static final int OooOOo = 4;
    public static final int OooOOo0 = 3;
    public static final int OooOOoo = -1;
    public int OooO;
    public ViewPager2.OooOO0 OooO00o;

    @InterfaceC1485da
    public final ViewPager2 OooO0O0;

    @InterfaceC1485da
    public final RecyclerView OooO0OO;

    @InterfaceC1485da
    public final LinearLayoutManager OooO0Oo;
    public int OooO0o;
    public int OooO0o0;
    public OooO00o OooO0oO;
    public int OooO0oo;
    public boolean OooOO0;
    public boolean OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO0;

    /* JADX INFO: renamed from: androidx.viewpager2.widget.OooO0o0$OooO00o */
    public static final class OooO00o {
        public int OooO00o;
        public float OooO0O0;
        public int OooO0OO;

        public void OooO00o() {
            this.OooO00o = -1;
            this.OooO0O0 = 0.0f;
            this.OooO0OO = 0;
        }
    }

    public C0339OooO0o0(@InterfaceC1485da ViewPager2 viewPager2) {
        this.OooO0O0 = viewPager2;
        RecyclerView recyclerView = viewPager2.OooOoo0;
        this.OooO0OO = recyclerView;
        this.OooO0Oo = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.OooO0oO = new OooO00o();
        OooOOo0();
    }

    public boolean OooO() {
        return this.OooO0o == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
    public void OooO00o(@InterfaceC1485da RecyclerView recyclerView, int i) {
        if (!(this.OooO0o0 == 1 && this.OooO0o == 1) && i == 1) {
            OooOOoo(false);
            return;
        }
        if (OooOO0o() && i == 2) {
            if (this.OooOO0O) {
                OooO0o0(2);
                this.OooOO0 = true;
                return;
            }
            return;
        }
        if (OooOO0o() && i == 0) {
            OooOo00();
            if (this.OooOO0O) {
                OooO00o oooO00o = this.OooO0oO;
                if (oooO00o.OooO0OO == 0) {
                    int i2 = this.OooO0oo;
                    int i3 = oooO00o.OooO00o;
                    if (i2 != i3) {
                        OooO0Oo(i3);
                    }
                }
            } else {
                int i4 = this.OooO0oO.OooO00o;
                if (i4 != -1) {
                    OooO0OO(i4, 0.0f, 0);
                }
            }
            OooO0o0(0);
            OooOOo0();
        }
        if (this.OooO0o0 == 2 && i == 0 && this.OooOO0o) {
            OooOo00();
            OooO00o oooO00o2 = this.OooO0oO;
            if (oooO00o2.OooO0OO == 0) {
                int i5 = this.OooO;
                int i6 = oooO00o2.OooO00o;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    OooO0Oo(i6);
                }
                OooO0o0(0);
                OooOOo0();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
    public void OooO0O0(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        int i3;
        OooO00o oooO00o;
        this.OooOO0O = true;
        OooOo00();
        if (this.OooOO0) {
            this.OooOO0 = false;
            if (i2 > 0) {
                oooO00o = this.OooO0oO;
                if (oooO00o.OooO0OO != 0) {
                    i3 = oooO00o.OooO00o + 1;
                } else {
                    i3 = this.OooO0oO.OooO00o;
                }
            } else {
                if (i2 == 0) {
                    if ((i < 0) == this.OooO0O0.OooOO0O()) {
                        oooO00o = this.OooO0oO;
                        if (oooO00o.OooO0OO != 0) {
                            i3 = oooO00o.OooO00o + 1;
                        }
                    }
                }
                i3 = this.OooO0oO.OooO00o;
            }
            this.OooO = i3;
            if (this.OooO0oo != i3) {
                OooO0Oo(i3);
            }
        } else if (this.OooO0o0 == 0) {
            i3 = this.OooO0oO.OooO00o;
            if (i3 == -1) {
                i3 = 0;
            }
            OooO0Oo(i3);
        }
        OooO00o oooO00o2 = this.OooO0oO;
        int i4 = oooO00o2.OooO00o;
        if (i4 == -1) {
            i4 = 0;
        }
        OooO0OO(i4, oooO00o2.OooO0O0, oooO00o2.OooO0OO);
        OooO00o oooO00o3 = this.OooO0oO;
        int i5 = oooO00o3.OooO00o;
        int i6 = this.OooO;
        if ((i5 == i6 || i6 == -1) && oooO00o3.OooO0OO == 0 && this.OooO0o != 1) {
            OooO0o0(0);
            OooOOo0();
        }
    }

    public final void OooO0OO(int i, float f, int i2) {
        ViewPager2.OooOO0 oooOO0 = this.OooO00o;
        if (oooOO0 != null) {
            oooOO0.OooO0O0(i, f, i2);
        }
    }

    public final void OooO0Oo(int i) {
        ViewPager2.OooOO0 oooOO0 = this.OooO00o;
        if (oooOO0 != null) {
            oooOO0.OooO0OO(i);
        }
    }

    public final int OooO0o() {
        return this.OooO0Oo.oOO00O();
    }

    public final void OooO0o0(int i) {
        if ((this.OooO0o0 == 3 && this.OooO0o == 0) || this.OooO0o == i) {
            return;
        }
        this.OooO0o = i;
        ViewPager2.OooOO0 oooOO0 = this.OooO00o;
        if (oooOO0 != null) {
            oooOO0.OooO00o(i);
        }
    }

    public double OooO0oO() {
        OooOo00();
        OooO00o oooO00o = this.OooO0oO;
        return ((double) oooO00o.OooO00o) + ((double) oooO00o.OooO0O0);
    }

    public int OooO0oo() {
        return this.OooO0o;
    }

    public boolean OooOO0() {
        return this.OooOOO0;
    }

    public boolean OooOO0O() {
        return this.OooO0o == 0;
    }

    public final boolean OooOO0o() {
        int i = this.OooO0o0;
        return i == 1 || i == 4;
    }

    public void OooOOO() {
        this.OooOO0o = true;
    }

    public void OooOOO0() {
        this.OooO0o0 = 4;
        OooOOoo(true);
    }

    public void OooOOOO() {
        if (!OooO() || this.OooOOO0) {
            this.OooOOO0 = false;
            OooOo00();
            OooO00o oooO00o = this.OooO0oO;
            if (oooO00o.OooO0OO != 0) {
                OooO0o0(2);
                return;
            }
            int i = oooO00o.OooO00o;
            if (i != this.OooO0oo) {
                OooO0Oo(i);
            }
            OooO0o0(0);
            OooOOo0();
        }
    }

    public void OooOOOo(int i, boolean z) {
        this.OooO0o0 = z ? 2 : 3;
        this.OooOOO0 = false;
        boolean z2 = this.OooO != i;
        this.OooO = i;
        OooO0o0(2);
        if (z2) {
            OooO0Oo(i);
        }
    }

    public void OooOOo(ViewPager2.OooOO0 oooOO0) {
        this.OooO00o = oooOO0;
    }

    public final void OooOOo0() {
        this.OooO0o0 = 0;
        this.OooO0o = 0;
        this.OooO0oO.OooO00o();
        this.OooO0oo = -1;
        this.OooO = -1;
        this.OooOO0 = false;
        this.OooOO0O = false;
        this.OooOOO0 = false;
        this.OooOO0o = false;
    }

    public final void OooOOoo(boolean z) {
        this.OooOOO0 = z;
        this.OooO0o0 = z ? 4 : 1;
        int i = this.OooO;
        if (i != -1) {
            this.OooO0oo = i;
            this.OooO = -1;
        } else if (this.OooO0oo == -1) {
            this.OooO0oo = OooO0o();
        }
        OooO0o0(1);
    }

    public final void OooOo00() {
        int top;
        OooO00o oooO00o = this.OooO0oO;
        int iOOO00O = this.OooO0Oo.oOO00O();
        oooO00o.OooO00o = iOOO00O;
        if (iOOO00O == -1) {
            oooO00o.OooO00o();
            return;
        }
        View viewOooo0oo = this.OooO0Oo.Oooo0oo(iOOO00O);
        if (viewOooo0oo == null) {
            oooO00o.OooO00o();
            return;
        }
        int iO00Oo0 = this.OooO0Oo.o00Oo0(viewOooo0oo);
        int iO0Oo0oo = this.OooO0Oo.o0Oo0oo(viewOooo0oo);
        int iO0O0O00 = this.OooO0Oo.o0O0O00(viewOooo0oo);
        int iOoooO = this.OooO0Oo.OoooO(viewOooo0oo);
        ViewGroup.LayoutParams layoutParams = viewOooo0oo.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iO00Oo0 += marginLayoutParams.leftMargin;
            iO0Oo0oo += marginLayoutParams.rightMargin;
            iO0O0O00 += marginLayoutParams.topMargin;
            iOoooO += marginLayoutParams.bottomMargin;
        }
        int height = viewOooo0oo.getHeight() + iO0O0O00 + iOoooO;
        int width = viewOooo0oo.getWidth() + iO00Oo0 + iO0Oo0oo;
        if (this.OooO0Oo.o00O0OOO() == 0) {
            top = (viewOooo0oo.getLeft() - iO00Oo0) - this.OooO0OO.getPaddingLeft();
            if (this.OooO0O0.OooOO0O()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewOooo0oo.getTop() - iO0O0O00) - this.OooO0OO.getPaddingTop();
        }
        int i = -top;
        oooO00o.OooO0OO = i;
        if (i >= 0) {
            oooO00o.OooO0O0 = height == 0 ? 0.0f : i / height;
        } else {
            if (!new C2378o00O0OO(this.OooO0Oo).OooO0Oo()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(oooO00o.OooO0OO)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }
}
