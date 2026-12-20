package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.OooOO0;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2287o000O0oo;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC3458oOO000;
import com.ninja.engine.SG;
import com.ninja.engine.Sz;
import com.ninja.engine.VG;

/* JADX INFO: renamed from: androidx.appcompat.widget.OooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C0200OooO0oO implements InterfaceC3458oOO000 {
    public static final String OooOOoo = "ToolbarWidgetWrapper";
    public static final long OooOo0 = 200;
    public static final int OooOo00 = 3;
    public boolean OooO;
    public Toolbar OooO00o;
    public int OooO0O0;
    public View OooO0OO;
    public Spinner OooO0Oo;
    public Drawable OooO0o;
    public View OooO0o0;
    public Drawable OooO0oO;
    public Drawable OooO0oo;
    public CharSequence OooOO0;
    public CharSequence OooOO0O;
    public CharSequence OooOO0o;
    public boolean OooOOO;
    public Window.Callback OooOOO0;
    public androidx.appcompat.widget.OooO00o OooOOOO;
    public int OooOOOo;
    public Drawable OooOOo;
    public int OooOOo0;

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0oO$OooO00o */
    public class OooO00o implements View.OnClickListener {
        public final C2287o000O0oo OooOOoo;

        public OooO00o() {
            this.OooOOoo = new C2287o000O0oo(C0200OooO0oO.this.OooO00o.getContext(), 0, R.id.home, 0, 0, C0200OooO0oO.this.OooOO0);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C0200OooO0oO c0200OooO0oO = C0200OooO0oO.this;
            Window.Callback callback = c0200OooO0oO.OooOOO0;
            if (callback == null || !c0200OooO0oO.OooOOO) {
                return;
            }
            callback.onMenuItemSelected(0, this.OooOOoo);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO0oO$OooO0O0 */
    public class OooO0O0 extends VG {
        public boolean OooO00o = false;
        public final /* synthetic */ int OooO0O0;

        public OooO0O0(int i) {
            this.OooO0O0 = i;
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO00o(View view) {
            this.OooO00o = true;
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0O0(View view) {
            if (this.OooO00o) {
                return;
            }
            C0200OooO0oO.this.OooO00o.setVisibility(this.OooO0O0);
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0OO(View view) {
            C0200OooO0oO.this.OooO00o.setVisibility(0);
        }
    }

    public C0200OooO0oO(Toolbar toolbar, boolean z) {
        this(toolbar, z, C5554yj.OooOO0O.OooO0O0, C5554yj.OooO0o.OooOo0O);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public Context OooO() {
        return this.OooO00o.getContext();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public int OooO00o() {
        return this.OooO00o.getHeight();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooO0O0(Drawable drawable) {
        this.OooO00o.setBackground(drawable);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public int OooO0OO() {
        return this.OooO00o.getVisibility();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooO0Oo(Menu menu, OooOO0.OooO00o oooO00o) {
        if (this.OooOOOO == null) {
            androidx.appcompat.widget.OooO00o oooO00o2 = new androidx.appcompat.widget.OooO00o(this.OooO00o.getContext());
            this.OooOOOO = oooO00o2;
            oooO00o2.OooOOoo(C5554yj.C5557OooO0oO.OooOO0);
        }
        this.OooOOOO.OooO0oo(oooO00o);
        this.OooO00o.OoooO0((C0177OooO0o0) menu, this.OooOOOO);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooO0o() {
        this.OooOOO = true;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooO0o0() {
        return this.OooO00o.Oooo00O();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooO0oO() {
        return this.OooO0o != null;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooO0oo() {
        return this.OooO00o.OooO0o0();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOO0() {
        return this.OooO0oO != null;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOO0O() {
        return this.OooO00o.OooOooO();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOO0o() {
        return this.OooO00o.OooOoO0();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOOO(int i) {
        if (i == this.OooOOo0) {
            return;
        }
        this.OooOOo0 = i;
        if (TextUtils.isEmpty(this.OooO00o.getNavigationContentDescription())) {
            Oooo(this.OooOOo0);
        }
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOOO0() {
        return this.OooO00o.OoooOo0();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOOOO() {
        this.OooO00o.OooO0oO();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public View OooOOOo() {
        return this.OooO0o0;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOOo(Drawable drawable) {
        this.OooO0oO = drawable;
        Ooooo00();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOOo0(C0198OooO0o0 c0198OooO0o0) {
        View view = this.OooO0OO;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.OooO00o;
            if (parent == toolbar) {
                toolbar.removeView(this.OooO0OO);
            }
        }
        this.OooO0OO = c0198OooO0o0;
        if (c0198OooO0o0 == null || this.OooOOOo != 2) {
            return;
        }
        this.OooO00o.addView(c0198OooO0o0, 0);
        Toolbar.C0210OooO0oO c0210OooO0oO = (Toolbar.C0210OooO0oO) this.OooO0OO.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) c0210OooO0oO).width = -2;
        ((ViewGroup.MarginLayoutParams) c0210OooO0oO).height = -2;
        c0210OooO0oO.OooO00o = 8388691;
        c0198OooO0o0.setAllowCollapse(true);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOOoo() {
        return this.OooO00o.OooOo();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOo(Drawable drawable) {
        if (this.OooOOo != drawable) {
            this.OooOOo = drawable;
            OoooOoo();
        }
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOo0(int i) {
        View view;
        CharSequence charSequence;
        Toolbar toolbar;
        int i2 = this.OooO0O0 ^ i;
        this.OooO0O0 = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    OoooOoO();
                }
                OoooOoo();
            }
            if ((i2 & 3) != 0) {
                Ooooo00();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.OooO00o.setTitle(this.OooOO0);
                    toolbar = this.OooO00o;
                    charSequence = this.OooOO0O;
                } else {
                    charSequence = null;
                    this.OooO00o.setTitle((CharSequence) null);
                    toolbar = this.OooO00o;
                }
                toolbar.setSubtitle(charSequence);
            }
            if ((i2 & 16) == 0 || (view = this.OooO0o0) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.OooO00o.addView(view);
            } else {
                this.OooO00o.removeView(view);
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOo00() {
        return this.OooO00o.Oooo00o();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOo0O(CharSequence charSequence) {
        this.OooOO0o = charSequence;
        OoooOoO();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOo0o(CharSequence charSequence) {
        this.OooOO0O = charSequence;
        if ((this.OooO0O0 & 8) != 0) {
            this.OooO00o.setSubtitle(charSequence);
        }
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOoO(int i) {
        Spinner spinner = this.OooO0Oo;
        if (spinner == null) {
            throw new IllegalStateException("Can't set dropdown selected position without an adapter");
        }
        spinner.setSelection(i);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOoO0(SparseArray<Parcelable> sparseArray) {
        this.OooO00o.saveHierarchyState(sparseArray);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public Menu OooOoOO() {
        return this.OooO00o.getMenu();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public int OooOoo() {
        return this.OooOOOo;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public boolean OooOoo0() {
        return this.OooO0OO != null;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OooOooO(int i) {
        SG sgOooOooo = OooOooo(i, 200L);
        if (sgOooOooo != null) {
            sgOooOooo.OooOoO0();
        }
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public SG OooOooo(int i, long j) {
        return C1864jG.OooO0oO(this.OooO00o).OooO0O0(i == 0 ? 1.0f : 0.0f).OooOOoo(j).OooOo0(new OooO0O0(i));
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo(int i) {
        OooOo0O(i == 0 ? null : OooO().getString(i));
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public ViewGroup Oooo0() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo000(int i) {
        Toolbar toolbar;
        View view;
        View view2;
        int i2 = this.OooOOOo;
        if (i != i2) {
            if (i2 == 1) {
                Spinner spinner = this.OooO0Oo;
                if (spinner != null) {
                    ViewParent parent = spinner.getParent();
                    toolbar = this.OooO00o;
                    if (parent == toolbar) {
                        view = this.OooO0Oo;
                        toolbar.removeView(view);
                    }
                }
            } else if (i2 == 2 && (view2 = this.OooO0OO) != null) {
                ViewParent parent2 = view2.getParent();
                toolbar = this.OooO00o;
                if (parent2 == toolbar) {
                    view = this.OooO0OO;
                    toolbar.removeView(view);
                }
            }
            this.OooOOOo = i;
            if (i != 0) {
                if (i == 1) {
                    OoooOOo();
                    this.OooO00o.addView(this.OooO0Oo, 0);
                    return;
                }
                if (i != 2) {
                    throw new IllegalArgumentException("Invalid navigation mode " + i);
                }
                View view3 = this.OooO0OO;
                if (view3 != null) {
                    this.OooO00o.addView(view3, 0);
                    Toolbar.C0210OooO0oO c0210OooO0oO = (Toolbar.C0210OooO0oO) this.OooO0OO.getLayoutParams();
                    ((ViewGroup.MarginLayoutParams) c0210OooO0oO).width = -2;
                    ((ViewGroup.MarginLayoutParams) c0210OooO0oO).height = -2;
                    c0210OooO0oO.OooO00o = 8388691;
                }
            }
        }
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo00O(int i) {
        OoooOO0(i != 0 ? C2503o00o0o0O.OooO0O0(OooO(), i) : null);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo00o(OooOO0.OooO00o oooO00o, C0177OooO0o0.OooO00o oooO00o2) {
        this.OooO00o.OoooO0O(oooO00o, oooO00o2);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo0O0(boolean z) {
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo0OO(SpinnerAdapter spinnerAdapter, AdapterView.OnItemSelectedListener onItemSelectedListener) {
        OoooOOo();
        this.OooO0Oo.setAdapter(spinnerAdapter);
        this.OooO0Oo.setOnItemSelectedListener(onItemSelectedListener);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public CharSequence Oooo0o() {
        return this.OooO00o.getSubtitle();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void Oooo0o0(SparseArray<Parcelable> sparseArray) {
        this.OooO00o.restoreHierarchyState(sparseArray);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public int Oooo0oO() {
        return this.OooO0O0;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public int Oooo0oo() {
        Spinner spinner = this.OooO0Oo;
        if (spinner != null) {
            return spinner.getSelectedItemPosition();
        }
        return 0;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OoooO() {
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OoooO0() {
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OoooO00(View view) {
        View view2 = this.OooO0o0;
        if (view2 != null && (this.OooO0O0 & 16) != 0) {
            this.OooO00o.removeView(view2);
        }
        this.OooO0o0 = view;
        if (view == null || (this.OooO0O0 & 16) == 0) {
            return;
        }
        this.OooO00o.addView(view);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public int OoooO0O() {
        Spinner spinner = this.OooO0Oo;
        if (spinner != null) {
            return spinner.getCount();
        }
        return 0;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void OoooOO0(Drawable drawable) {
        this.OooO0oo = drawable;
        OoooOoo();
    }

    public final int OoooOOO() {
        if (this.OooO00o.getNavigationIcon() == null) {
            return 11;
        }
        this.OooOOo = this.OooO00o.getNavigationIcon();
        return 15;
    }

    public final void OoooOOo() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new AppCompatSpinner(OooO(), null, C5554yj.OooO0O0.OooOOO0);
            this.OooO0Oo.setLayoutParams(new Toolbar.C0210OooO0oO(-2, -2, 8388627));
        }
    }

    public final void OoooOo0(CharSequence charSequence) {
        this.OooOO0 = charSequence;
        if ((this.OooO0O0 & 8) != 0) {
            this.OooO00o.setTitle(charSequence);
            if (this.OooO) {
                C1864jG.o000Oo00(this.OooO00o.getRootView(), charSequence);
            }
        }
    }

    public final void OoooOoO() {
        if ((this.OooO0O0 & 4) != 0) {
            if (TextUtils.isEmpty(this.OooOO0o)) {
                this.OooO00o.setNavigationContentDescription(this.OooOOo0);
            } else {
                this.OooO00o.setNavigationContentDescription(this.OooOO0o);
            }
        }
    }

    public final void OoooOoo() {
        Toolbar toolbar;
        Drawable drawable;
        if ((this.OooO0O0 & 4) != 0) {
            toolbar = this.OooO00o;
            drawable = this.OooO0oo;
            if (drawable == null) {
                drawable = this.OooOOo;
            }
        } else {
            toolbar = this.OooO00o;
            drawable = null;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void Ooooo00() {
        Drawable drawable;
        int i = this.OooO0O0;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.OooO0oO) == null) {
            drawable = this.OooO0o;
        }
        this.OooO00o.setLogo(drawable);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void collapseActionView() {
        this.OooO00o.OooO0o();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public CharSequence getTitle() {
        return this.OooO00o.getTitle();
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void o000oOoO(boolean z) {
        this.OooO00o.setCollapsible(z);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setIcon(int i) {
        setIcon(i != 0 ? C2503o00o0o0O.OooO0O0(OooO(), i) : null);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setLogo(int i) {
        OooOOo(i != 0 ? C2503o00o0o0O.OooO0O0(OooO(), i) : null);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setTitle(CharSequence charSequence) {
        this.OooO = true;
        OoooOo0(charSequence);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setVisibility(int i) {
        this.OooO00o.setVisibility(i);
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setWindowCallback(Window.Callback callback) {
        this.OooOOO0 = callback;
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setWindowTitle(CharSequence charSequence) {
        if (this.OooO) {
            return;
        }
        OoooOo0(charSequence);
    }

    public C0200OooO0oO(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.OooOOOo = 0;
        this.OooOOo0 = 0;
        this.OooO00o = toolbar;
        this.OooOO0 = toolbar.getTitle();
        this.OooOO0O = toolbar.getSubtitle();
        this.OooO = this.OooOO0 != null;
        this.OooO0oo = toolbar.getNavigationIcon();
        Sz szOooo00O = Sz.Oooo00O(toolbar.getContext(), null, C5554yj.OooOOO0.OooO00o, C5554yj.OooO0O0.OooO0o, 0);
        this.OooOOo = szOooo00O.OooO0oo(C5554yj.OooOOO0.OooOOo0);
        if (z) {
            CharSequence charSequenceOooOo = szOooo00O.OooOo(C5554yj.OooOOO0.OooOoo);
            if (!TextUtils.isEmpty(charSequenceOooOo)) {
                setTitle(charSequenceOooOo);
            }
            CharSequence charSequenceOooOo2 = szOooo00O.OooOo(C5554yj.OooOOO0.OooOoOO);
            if (!TextUtils.isEmpty(charSequenceOooOo2)) {
                OooOo0o(charSequenceOooOo2);
            }
            Drawable drawableOooO0oo = szOooo00O.OooO0oo(C5554yj.OooOOO0.OooOo0O);
            if (drawableOooO0oo != null) {
                OooOOo(drawableOooO0oo);
            }
            Drawable drawableOooO0oo2 = szOooo00O.OooO0oo(C5554yj.OooOOO0.OooOOoo);
            if (drawableOooO0oo2 != null) {
                setIcon(drawableOooO0oo2);
            }
            if (this.OooO0oo == null && (drawable = this.OooOOo) != null) {
                OoooOO0(drawable);
            }
            OooOo0(szOooo00O.OooOOOO(C5554yj.OooOOO0.OooOO0o, 0));
            int iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.OooOO0O, 0);
            if (iOooOo0 != 0) {
                OoooO00(LayoutInflater.from(this.OooO00o.getContext()).inflate(iOooOo0, (ViewGroup) this.OooO00o, false));
                OooOo0(this.OooO0O0 | 16);
            }
            int iOooOOo0 = szOooo00O.OooOOo0(C5554yj.OooOOO0.OooOOOO, 0);
            if (iOooOOo0 > 0) {
                ViewGroup.LayoutParams layoutParams = this.OooO00o.getLayoutParams();
                layoutParams.height = iOooOOo0;
                this.OooO00o.setLayoutParams(layoutParams);
            }
            int iOooO0o = szOooo00O.OooO0o(C5554yj.OooOOO0.OooO, -1);
            int iOooO0o2 = szOooo00O.OooO0o(C5554yj.OooOOO0.OooO0o0, -1);
            if (iOooO0o >= 0 || iOooO0o2 >= 0) {
                this.OooO00o.OoooO00(Math.max(iOooO0o, 0), Math.max(iOooO0o2, 0));
            }
            int iOooOo1 = szOooo00O.OooOo0(C5554yj.OooOOO0.OooOooO, 0);
            if (iOooOo1 != 0) {
                Toolbar toolbar2 = this.OooO00o;
                toolbar2.o000oOoO(toolbar2.getContext(), iOooOo1);
            }
            int iOooOo2 = szOooo00O.OooOo0(C5554yj.OooOOO0.OooOoo0, 0);
            if (iOooOo2 != 0) {
                Toolbar toolbar3 = this.OooO00o;
                toolbar3.OoooO(toolbar3.getContext(), iOooOo2);
            }
            int iOooOo3 = szOooo00O.OooOo0(C5554yj.OooOOO0.OooOo, 0);
            if (iOooOo3 != 0) {
                this.OooO00o.setPopupTheme(iOooOo3);
            }
        } else {
            this.OooO0O0 = OoooOOO();
        }
        szOooo00O.Oooo0();
        OooOOO(i);
        this.OooOO0o = this.OooO00o.getNavigationContentDescription();
        this.OooO00o.setNavigationOnClickListener(new OooO00o());
    }

    @Override // com.ninja.engine.InterfaceC3458oOO000
    public void setIcon(Drawable drawable) {
        this.OooO0o = drawable;
        Ooooo00();
    }
}
