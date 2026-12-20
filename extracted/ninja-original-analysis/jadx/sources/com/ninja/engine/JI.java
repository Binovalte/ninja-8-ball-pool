package com.ninja.engine;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.C0198OooO0o0;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class JI extends AbstractC2290o000OO0O implements ActionBarOverlayLayout.InterfaceC0181OooO0Oo {
    public static final String Oooo0oO = "WindowDecorActionBar";
    public static final long OoooO0 = 100;
    public static final int OoooO00 = -1;
    public static final long OoooO0O = 200;
    public Context OooO;
    public Context OooOO0;
    public Activity OooOO0O;
    public ActionBarOverlayLayout OooOO0o;
    public InterfaceC3458oOO000 OooOOO;
    public ActionBarContainer OooOOO0;
    public ActionBarContextView OooOOOO;
    public View OooOOOo;
    public C0198OooO0o0 OooOOo0;
    public C0686OooO0o0 OooOOoo;
    public AbstractC2274o000O.OooO00o OooOo;
    public boolean OooOo0;
    public C0685OooO0Oo OooOo0O;
    public AbstractC2274o000O OooOo0o;
    public boolean OooOoO0;
    public boolean OooOoOO;
    public boolean OooOooO;
    public boolean OooOooo;
    public boolean Oooo0;
    public boolean Oooo000;
    public TG Oooo00o;
    public boolean Oooo0O0;
    public static final Interpolator Oooo0oo = new AccelerateInterpolator();
    public static final Interpolator Oooo = new DecelerateInterpolator();
    public ArrayList<C0686OooO0o0> OooOOo = new ArrayList<>();
    public int OooOo00 = -1;
    public ArrayList<AbstractC2290o000OO0O.InterfaceC2291OooO0Oo> OooOoO = new ArrayList<>();
    public int OooOoo0 = 0;
    public boolean OooOoo = true;
    public boolean Oooo00O = true;
    public final UG Oooo0OO = new OooO00o();
    public final UG Oooo0o0 = new OooO0O0();
    public final WG Oooo0o = new OooO0OO();

    public class OooO00o extends VG {
        public OooO00o() {
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0O0(View view) {
            View view2;
            JI ji = JI.this;
            if (ji.OooOoo && (view2 = ji.OooOOOo) != null) {
                view2.setTranslationY(0.0f);
                JI.this.OooOOO0.setTranslationY(0.0f);
            }
            JI.this.OooOOO0.setVisibility(8);
            JI.this.OooOOO0.setTransitioning(false);
            JI ji2 = JI.this;
            ji2.Oooo00o = null;
            ji2.o00000O0();
            ActionBarOverlayLayout actionBarOverlayLayout = JI.this.OooOO0o;
            if (actionBarOverlayLayout != null) {
                C1864jG.o000O0oO(actionBarOverlayLayout);
            }
        }
    }

    public class OooO0O0 extends VG {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0O0(View view) {
            JI ji = JI.this;
            ji.Oooo00o = null;
            ji.OooOOO0.requestLayout();
        }
    }

    public class OooO0OO implements WG {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.WG
        public void OooO00o(View view) {
            ((View) JI.this.OooOOO0.getParent()).invalidate();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.JI$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public class C0686OooO0o0 extends AbstractC2290o000OO0O.OooO0o {
        public AbstractC2290o000OO0O.InterfaceC2293OooO0oO OooO0O0;
        public Object OooO0OO;
        public Drawable OooO0Oo;
        public CharSequence OooO0o;
        public CharSequence OooO0o0;
        public int OooO0oO = -1;
        public View OooO0oo;

        public C0686OooO0o0() {
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooO(CharSequence charSequence) {
            this.OooO0o = charSequence;
            int i = this.OooO0oO;
            if (i >= 0) {
                JI.this.OooOOo0.OooOOO0(i);
            }
            return this;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public CharSequence OooO00o() {
            return this.OooO0o;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public View OooO0O0() {
            return this.OooO0oo;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public Drawable OooO0OO() {
            return this.OooO0Oo;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public int OooO0Oo() {
            return this.OooO0oO;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public CharSequence OooO0o() {
            return this.OooO0o0;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public Object OooO0o0() {
            return this.OooO0OO;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public void OooO0oO() {
            JI.this.OoooO0O(this);
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooO0oo(int i) {
            return OooO(JI.this.OooO.getResources().getText(i));
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOO0(int i) {
            return OooOO0O(LayoutInflater.from(JI.this.OooOoOO()).inflate(i, (ViewGroup) null));
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOO0O(View view) {
            this.OooO0oo = view;
            int i = this.OooO0oO;
            if (i >= 0) {
                JI.this.OooOOo0.OooOOO0(i);
            }
            return this;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOO0o(int i) {
            return OooOOO0(C2503o00o0o0O.OooO0O0(JI.this.OooO, i));
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOOO(AbstractC2290o000OO0O.InterfaceC2293OooO0oO interfaceC2293OooO0oO) {
            this.OooO0O0 = interfaceC2293OooO0oO;
            return this;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOOO0(Drawable drawable) {
            this.OooO0Oo = drawable;
            int i = this.OooO0oO;
            if (i >= 0) {
                JI.this.OooOOo0.OooOOO0(i);
            }
            return this;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOOOO(Object obj) {
            this.OooO0OO = obj;
            return this;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOOOo(int i) {
            return OooOOo0(JI.this.OooO.getResources().getText(i));
        }

        public AbstractC2290o000OO0O.InterfaceC2293OooO0oO OooOOo() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.AbstractC2290o000OO0O.OooO0o
        public AbstractC2290o000OO0O.OooO0o OooOOo0(CharSequence charSequence) {
            this.OooO0o0 = charSequence;
            int i = this.OooO0oO;
            if (i >= 0) {
                JI.this.OooOOo0.OooOOO0(i);
            }
            return this;
        }

        public void OooOOoo(int i) {
            this.OooO0oO = i;
        }
    }

    public JI(Activity activity, boolean z) {
        this.OooOO0O = activity;
        View decorView = activity.getWindow().getDecorView();
        o0000O00(decorView);
        if (z) {
            return;
        }
        this.OooOOOo = decorView.findViewById(android.R.id.content);
    }

    public static boolean o000000o(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooO(AbstractC2290o000OO0O.OooO0o oooO0o, int i) {
        OooOO0(oooO0o, i, this.OooOOo.isEmpty());
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0181OooO0Oo
    public void OooO00o() {
        if (this.OooOooo) {
            this.OooOooo = false;
            o0000O0O(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0181OooO0Oo
    public void OooO0OO(boolean z) {
        this.OooOoo = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0181OooO0Oo
    public void OooO0Oo() {
        if (this.OooOooo) {
            return;
        }
        this.OooOooo = true;
        o0000O0O(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0181OooO0Oo
    public void OooO0o(int i) {
        this.OooOoo0 = i;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0181OooO0Oo
    public void OooO0o0() {
        TG tg = this.Oooo00o;
        if (tg != null) {
            tg.OooO00o();
            this.Oooo00o = null;
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooO0oO(AbstractC2290o000OO0O.InterfaceC2291OooO0Oo interfaceC2291OooO0Oo) {
        this.OooOoO.add(interfaceC2291OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooO0oo(AbstractC2290o000OO0O.OooO0o oooO0o) {
        OooOO0O(oooO0o, this.OooOOo.isEmpty());
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOO0(AbstractC2290o000OO0O.OooO0o oooO0o, int i, boolean z) {
        o00000o0();
        this.OooOOo0.OooO00o(oooO0o, i, z);
        o00000O(oooO0o, i);
        if (z) {
            OoooO0O(oooO0o);
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOO0O(AbstractC2290o000OO0O.OooO0o oooO0o, boolean z) {
        o00000o0();
        this.OooOOo0.OooO0O0(oooO0o, z);
        o00000O(oooO0o, this.OooOOo.size());
        if (z) {
            OoooO0O(oooO0o);
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOOO(boolean z) {
        if (z == this.OooOoO0) {
            return;
        }
        this.OooOoO0 = z;
        int size = this.OooOoO.size();
        for (int i = 0; i < size; i++) {
            this.OooOoO.get(i).OooO00o(z);
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OooOOO0() {
        InterfaceC3458oOO000 interfaceC3458oOO000 = this.OooOOO;
        if (interfaceC3458oOO000 == null || !interfaceC3458oOO000.OooOOoo()) {
            return false;
        }
        this.OooOOO.collapseActionView();
        return true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public View OooOOOO() {
        return this.OooOOO.OooOOOo();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOOOo() {
        return this.OooOOO.Oooo0oO();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOOo() {
        return this.OooOOO0.getHeight();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public float OooOOo0() {
        return C1864jG.OoooO(this.OooOOO0);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOOoo() {
        return this.OooOO0o.getActionBarHideOffset();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public CharSequence OooOo() {
        return this.OooOOO.Oooo0o();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOo0() {
        return this.OooOOO.OooOoo();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOo00() {
        int iOooOoo = this.OooOOO.OooOoo();
        if (iOooOoo == 1) {
            return this.OooOOO.OoooO0O();
        }
        if (iOooOoo != 2) {
            return 0;
        }
        return this.OooOOo.size();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOo0O() {
        C0686OooO0o0 c0686OooO0o0;
        int iOooOoo = this.OooOOO.OooOoo();
        if (iOooOoo == 1) {
            return this.OooOOO.Oooo0oo();
        }
        if (iOooOoo == 2 && (c0686OooO0o0 = this.OooOOoo) != null) {
            return c0686OooO0o0.OooO0Oo();
        }
        return -1;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2290o000OO0O.OooO0o OooOo0o() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOoO() {
        return this.OooOOo.size();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2290o000OO0O.OooO0o OooOoO0(int i) {
        return this.OooOOo.get(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public Context OooOoOO() {
        if (this.OooOO0 == null) {
            TypedValue typedValue = new TypedValue();
            this.OooO.getTheme().resolveAttribute(C5554yj.OooO0O0.OooOO0O, typedValue, true);
            int i = typedValue.resourceId;
            if (i != 0) {
                this.OooOO0 = new ContextThemeWrapper(this.OooO, i);
            } else {
                this.OooOO0 = this.OooO;
            }
        }
        return this.OooOO0;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOoo() {
        if (this.OooOooO) {
            return;
        }
        this.OooOooO = true;
        o0000O0O(false);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public CharSequence OooOoo0() {
        return this.OooOOO.getTitle();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OooOooo() {
        return this.OooOO0o.OooOoo0();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo(AbstractC2290o000OO0O.OooO0o oooO0o) {
        OoooO00(oooO0o.OooO0Oo());
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0(Configuration configuration) {
        o0000oo(C2286o000O0oO.OooO0O0(this.OooO).OooO0oO());
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo000() {
        int iOooOOo = OooOOo();
        return this.Oooo00O && (iOooOOo == 0 || OooOOoo() < iOooOOo);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo00O() {
        InterfaceC3458oOO000 interfaceC3458oOO000 = this.OooOOO;
        return interfaceC3458oOO000 != null && interfaceC3458oOO000.OooOo00();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2290o000OO0O.OooO0o Oooo00o() {
        return new C0686OooO0o0();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo0OO(int i, KeyEvent keyEvent) {
        Menu menuOooO0o0;
        C0685OooO0Oo c0685OooO0Oo = this.OooOo0O;
        if (c0685OooO0Oo == null || (menuOooO0o0 = c0685OooO0Oo.OooO0o0()) == null) {
            return false;
        }
        menuOooO0o0.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuOooO0o0.performShortcut(i, keyEvent, 0);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0oO() {
        o00000();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0oo(AbstractC2290o000OO0O.InterfaceC2291OooO0Oo interfaceC2291OooO0Oo) {
        this.OooOoO.remove(interfaceC2291OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooO(Drawable drawable) {
        this.OooOOO0.setPrimaryBackground(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OoooO0() {
        ViewGroup viewGroupOooo0 = this.OooOOO.Oooo0();
        if (viewGroupOooo0 == null || viewGroupOooo0.hasFocus()) {
            return false;
        }
        viewGroupOooo0.requestFocus();
        return true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooO00(int i) {
        if (this.OooOOo0 == null) {
            return;
        }
        C0686OooO0o0 c0686OooO0o0 = this.OooOOoo;
        int iOooO0Oo = c0686OooO0o0 != null ? c0686OooO0o0.OooO0Oo() : this.OooOo00;
        this.OooOOo0.OooOO0o(i);
        C0686OooO0o0 c0686OooO0o0Remove = this.OooOOo.remove(i);
        if (c0686OooO0o0Remove != null) {
            c0686OooO0o0Remove.OooOOoo(-1);
        }
        int size = this.OooOOo.size();
        for (int i2 = i; i2 < size; i2++) {
            this.OooOOo.get(i2).OooOOoo(i2);
        }
        if (iOooO0Oo == i) {
            OoooO0O(this.OooOOo.isEmpty() ? null : this.OooOOo.get(Math.max(0, i - 1)));
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooO0O(AbstractC2290o000OO0O.OooO0o oooO0o) {
        if (OooOo0() != 2) {
            this.OooOo00 = oooO0o != null ? oooO0o.OooO0Oo() : -1;
            return;
        }
        androidx.fragment.app.OooOO0 oooOO0OooOo0o = (!(this.OooOO0O instanceof ActivityC4194oo0O0000) || this.OooOOO.Oooo0().isInEditMode()) ? null : ((ActivityC4194oo0O0000) this.OooOO0O).Oooooo().OooOo0().OooOo0o();
        C0686OooO0o0 c0686OooO0o0 = this.OooOOoo;
        if (c0686OooO0o0 != oooO0o) {
            this.OooOOo0.setTabSelected(oooO0o != null ? oooO0o.OooO0Oo() : -1);
            C0686OooO0o0 c0686OooO0o1 = this.OooOOoo;
            if (c0686OooO0o1 != null) {
                c0686OooO0o1.OooOOo().OooO00o(this.OooOOoo, oooOO0OooOo0o);
            }
            C0686OooO0o0 c0686OooO0o2 = (C0686OooO0o0) oooO0o;
            this.OooOOoo = c0686OooO0o2;
            if (c0686OooO0o2 != null) {
                c0686OooO0o2.OooOOo().OooO0O0(this.OooOOoo, oooOO0OooOo0o);
            }
        } else if (c0686OooO0o0 != null) {
            c0686OooO0o0.OooOOo().OooO0OO(this.OooOOoo, oooOO0OooOo0o);
            this.OooOOo0.OooO0OO(oooO0o.OooO0Oo());
        }
        if (oooOO0OooOo0o == null || oooOO0OooOo0o.OooOoOO()) {
            return;
        }
        oooOO0OooOo0o.OooOOo0();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOO0(int i) {
        o000oOoO(LayoutInflater.from(OooOoOO()).inflate(i, this.OooOOO.Oooo0(), false));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOOO(View view, AbstractC2290o000OO0O.OooO0O0 oooO0O0) {
        view.setLayoutParams(oooO0O0);
        this.OooOOO.OoooO00(view);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOOo(boolean z) {
        if (this.OooOo0) {
            return;
        }
        OoooOo0(z);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOo0(boolean z) {
        OoooOoo(z ? 4 : 0, 4);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOoO(int i) {
        if ((i & 4) != 0) {
            this.OooOo0 = true;
        }
        this.OooOOO.OooOo0(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOoo(int i, int i2) {
        int iOooo0oO = this.OooOOO.Oooo0oO();
        if ((i2 & 4) != 0) {
            this.OooOo0 = true;
        }
        this.OooOOO.OooOo0((i & i2) | ((~i2) & iOooo0oO));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Ooooo00(boolean z) {
        OoooOoo(z ? 16 : 0, 16);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Ooooo0o(boolean z) {
        OoooOoo(z ? 2 : 0, 2);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooooO0(boolean z) {
        OoooOoo(z ? 8 : 0, 8);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooooOO(boolean z) {
        OoooOoo(z ? 1 : 0, 1);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooooOo(float f) {
        C1864jG.o000o00O(this.OooOOO0, f);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooooo(boolean z) {
        if (z && !this.OooOO0o.OooOoo()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.Oooo0O0 = z;
        this.OooOO0o.setHideOnContentScrollEnabled(z);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooooo0(int i) {
        if (i != 0 && !this.OooOO0o.OooOoo()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to set a non-zero hide offset");
        }
        this.OooOO0o.setActionBarHideOffset(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooooO(int i) {
        this.OooOOO.Oooo(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Ooooooo(CharSequence charSequence) {
        this.OooOOO.OooOo0O(charSequence);
    }

    public final void o0000() {
        if (this.Oooo000) {
            this.Oooo000 = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.OooOO0o;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            o0000O0O(false);
        }
    }

    public final void o00000() {
        if (this.OooOOoo != null) {
            OoooO0O(null);
        }
        this.OooOOo.clear();
        C0198OooO0o0 c0198OooO0o0 = this.OooOOo0;
        if (c0198OooO0o0 != null) {
            c0198OooO0o0.OooOO0O();
        }
        this.OooOo00 = -1;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2274o000O o000000(AbstractC2274o000O.OooO00o oooO00o) {
        C0685OooO0Oo c0685OooO0Oo = this.OooOo0O;
        if (c0685OooO0Oo != null) {
            c0685OooO0Oo.OooO0OO();
        }
        this.OooOO0o.setHideOnContentScrollEnabled(false);
        this.OooOOOO.OooOo00();
        C0685OooO0Oo c0685OooO0Oo2 = new C0685OooO0Oo(this.OooOOOO.getContext(), oooO00o);
        if (!c0685OooO0Oo2.OooOo0()) {
            return null;
        }
        this.OooOo0O = c0685OooO0Oo2;
        c0685OooO0Oo2.OooOO0O();
        this.OooOOOO.OooOOo0(c0685OooO0Oo2);
        o000000O(true);
        return c0685OooO0Oo2;
    }

    public void o000000O(boolean z) {
        SG sgOooOooo;
        SG sgOooOOO;
        if (z) {
            o0000O0();
        } else {
            o0000();
        }
        if (!o0000oO()) {
            if (z) {
                this.OooOOO.setVisibility(4);
                this.OooOOOO.setVisibility(0);
                return;
            } else {
                this.OooOOO.setVisibility(0);
                this.OooOOOO.setVisibility(8);
                return;
            }
        }
        if (z) {
            sgOooOOO = this.OooOOO.OooOooo(4, 100L);
            sgOooOooo = this.OooOOOO.OooOOO(0, 200L);
        } else {
            sgOooOooo = this.OooOOO.OooOooo(0, 200L);
            sgOooOOO = this.OooOOOO.OooOOO(8, 100L);
        }
        TG tg = new TG();
        tg.OooO0Oo(sgOooOOO, sgOooOooo);
        tg.OooO0oo();
    }

    public final void o00000O(AbstractC2290o000OO0O.OooO0o oooO0o, int i) {
        C0686OooO0o0 c0686OooO0o0 = (C0686OooO0o0) oooO0o;
        if (c0686OooO0o0.OooOOo() == null) {
            throw new IllegalStateException("Action Bar Tab must have a Callback");
        }
        c0686OooO0o0.OooOOoo(i);
        this.OooOOo.add(i, c0686OooO0o0);
        int size = this.OooOOo.size();
        while (true) {
            i++;
            if (i >= size) {
                return;
            } else {
                this.OooOOo.get(i).OooOOoo(i);
            }
        }
    }

    public void o00000O0() {
        AbstractC2274o000O.OooO00o oooO00o = this.OooOo;
        if (oooO00o != null) {
            oooO00o.OooO0Oo(this.OooOo0o);
            this.OooOo0o = null;
            this.OooOo = null;
        }
    }

    public void o00000OO(boolean z) {
        View view;
        TG tg = this.Oooo00o;
        if (tg != null) {
            tg.OooO00o();
        }
        if (this.OooOoo0 != 0 || (!this.Oooo0 && !z)) {
            this.Oooo0OO.OooO0O0(null);
            return;
        }
        this.OooOOO0.setAlpha(1.0f);
        this.OooOOO0.setTransitioning(true);
        TG tg2 = new TG();
        float f = -this.OooOOO0.getHeight();
        if (z) {
            int[] iArr = {0, 0};
            this.OooOOO0.getLocationInWindow(iArr);
            f -= iArr[1];
        }
        SG sgOooOoo0 = C1864jG.OooO0oO(this.OooOOO0).OooOoo0(f);
        sgOooOoo0.OooOo(this.Oooo0o);
        tg2.OooO0OO(sgOooOoo0);
        if (this.OooOoo && (view = this.OooOOOo) != null) {
            tg2.OooO0OO(C1864jG.OooO0oO(view).OooOoo0(f));
        }
        tg2.OooO0o(Oooo0oo);
        tg2.OooO0o0(250L);
        tg2.OooO0oO(this.Oooo0OO);
        this.Oooo00o = tg2;
        tg2.OooO0oo();
    }

    public void o00000Oo(boolean z) {
        View view;
        View view2;
        TG tg = this.Oooo00o;
        if (tg != null) {
            tg.OooO00o();
        }
        this.OooOOO0.setVisibility(0);
        if (this.OooOoo0 == 0 && (this.Oooo0 || z)) {
            this.OooOOO0.setTranslationY(0.0f);
            float f = -this.OooOOO0.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.OooOOO0.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            this.OooOOO0.setTranslationY(f);
            TG tg2 = new TG();
            SG sgOooOoo0 = C1864jG.OooO0oO(this.OooOOO0).OooOoo0(0.0f);
            sgOooOoo0.OooOo(this.Oooo0o);
            tg2.OooO0OO(sgOooOoo0);
            if (this.OooOoo && (view2 = this.OooOOOo) != null) {
                view2.setTranslationY(f);
                tg2.OooO0OO(C1864jG.OooO0oO(this.OooOOOo).OooOoo0(0.0f));
            }
            tg2.OooO0o(Oooo);
            tg2.OooO0o0(250L);
            tg2.OooO0oO(this.Oooo0o0);
            this.Oooo00o = tg2;
            tg2.OooO0oo();
        } else {
            this.OooOOO0.setAlpha(1.0f);
            this.OooOOO0.setTranslationY(0.0f);
            if (this.OooOoo && (view = this.OooOOOo) != null) {
                view.setTranslationY(0.0f);
            }
            this.Oooo0o0.OooO0O0(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.OooOO0o;
        if (actionBarOverlayLayout != null) {
            C1864jG.o000O0oO(actionBarOverlayLayout);
        }
    }

    public final void o00000o0() {
        if (this.OooOOo0 != null) {
            return;
        }
        C0198OooO0o0 c0198OooO0o0 = new C0198OooO0o0(this.OooO);
        if (this.OooOoOO) {
            c0198OooO0o0.setVisibility(0);
            this.OooOOO.OooOOo0(c0198OooO0o0);
        } else {
            if (OooOo0() == 2) {
                c0198OooO0o0.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.OooOO0o;
                if (actionBarOverlayLayout != null) {
                    C1864jG.o000O0oO(actionBarOverlayLayout);
                }
            } else {
                c0198OooO0o0.setVisibility(8);
            }
            this.OooOOO0.setTabContainer(c0198OooO0o0);
        }
        this.OooOOo0 = c0198OooO0o0;
    }

    public boolean o00000oO() {
        return this.OooOOO.OooO0oO();
    }

    public boolean o00000oo() {
        return this.OooOOO.OooOO0();
    }

    public final void o0000O0() {
        if (this.Oooo000) {
            return;
        }
        this.Oooo000 = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.OooOO0o;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        o0000O0O(false);
    }

    public final void o0000O00(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(C5554yj.C5557OooO0oO.OooOo);
        this.OooOO0o = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.OooOOO = o0000Ooo(view.findViewById(C5554yj.C5557OooO0oO.OooO00o));
        this.OooOOOO = (ActionBarContextView) view.findViewById(C5554yj.C5557OooO0oO.OooO0oo);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(C5554yj.C5557OooO0oO.OooO0OO);
        this.OooOOO0 = actionBarContainer;
        InterfaceC3458oOO000 interfaceC3458oOO000 = this.OooOOO;
        if (interfaceC3458oOO000 == null || this.OooOOOO == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.OooO = interfaceC3458oOO000.OooO();
        boolean z = (this.OooOOO.Oooo0oO() & 4) != 0;
        if (z) {
            this.OooOo0 = true;
        }
        C2286o000O0oO c2286o000O0oOOooO0O0 = C2286o000O0oO.OooO0O0(this.OooO);
        o00O0O(c2286o000O0oOOooO0O0.OooO00o() || z);
        o0000oo(c2286o000O0oOOooO0O0.OooO0oO());
        TypedArray typedArrayObtainStyledAttributes = this.OooO.obtainStyledAttributes(null, C5554yj.OooOOO0.OooO00o, C5554yj.OooO0O0.OooO0o, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(C5554yj.OooOOO0.OooOOOo, false)) {
            Oooooo(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(C5554yj.OooOOO0.OooOOO, 0);
        if (dimensionPixelSize != 0) {
            OooooOo(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void o0000O0O(boolean z) {
        if (o000000o(this.OooOooO, this.OooOooo, this.Oooo000)) {
            if (this.Oooo00O) {
                return;
            }
            this.Oooo00O = true;
            o00000Oo(z);
            return;
        }
        if (this.Oooo00O) {
            this.Oooo00O = false;
            o00000OO(z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final InterfaceC3458oOO000 o0000Ooo(View view) {
        if (view instanceof InterfaceC3458oOO000) {
            return (InterfaceC3458oOO000) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Can't make a decor toolbar out of ");
        sb.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb.toString());
    }

    public final boolean o0000oO() {
        return this.OooOOO0.isLaidOut();
    }

    public final void o0000oo(boolean z) {
        this.OooOoOO = z;
        if (z) {
            this.OooOOO0.setTabContainer(null);
            this.OooOOO.OooOOo0(this.OooOOo0);
        } else {
            this.OooOOO.OooOOo0(null);
            this.OooOOO0.setTabContainer(this.OooOOo0);
        }
        boolean z2 = OooOo0() == 2;
        C0198OooO0o0 c0198OooO0o0 = this.OooOOo0;
        if (c0198OooO0o0 != null) {
            if (z2) {
                c0198OooO0o0.setVisibility(0);
                ActionBarOverlayLayout actionBarOverlayLayout = this.OooOO0o;
                if (actionBarOverlayLayout != null) {
                    C1864jG.o000O0oO(actionBarOverlayLayout);
                }
            } else {
                c0198OooO0o0.setVisibility(8);
            }
        }
        this.OooOOO.o000oOoO(!this.OooOoOO && z2);
        this.OooOO0o.setHasNonEmbeddedTabs(!this.OooOoOO && z2);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o000OOo() {
        if (this.OooOooO) {
            this.OooOooO = false;
            o0000O0O(false);
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o000oOoO(View view) {
        this.OooOOO.OoooO00(view);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00O0O(boolean z) {
        this.OooOOO.Oooo0O0(z);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00Oo0(int i) {
        this.OooOOO.setIcon(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00Ooo(Drawable drawable) {
        this.OooOOO.setIcon(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00o0O(SpinnerAdapter spinnerAdapter, AbstractC2290o000OO0O.InterfaceC2292OooO0o0 interfaceC2292OooO0o0) {
        this.OooOOO.Oooo0OO(spinnerAdapter, new V8(interfaceC2292OooO0o0));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00oO0O(int i) {
        int iOooOoo = this.OooOOO.OooOoo();
        if (iOooOoo == 1) {
            this.OooOOO.OooOoO(i);
        } else {
            if (iOooOoo != 2) {
                throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
            }
            OoooO0O(this.OooOOo.get(i));
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00oO0o(int i) {
        ActionBarOverlayLayout actionBarOverlayLayout;
        int iOooOoo = this.OooOOO.OooOoo();
        if (iOooOoo == 2) {
            this.OooOo00 = OooOo0O();
            OoooO0O(null);
            this.OooOOo0.setVisibility(8);
        }
        if (iOooOoo != i && !this.OooOoOO && (actionBarOverlayLayout = this.OooOO0o) != null) {
            C1864jG.o000O0oO(actionBarOverlayLayout);
        }
        this.OooOOO.Oooo000(i);
        boolean z = false;
        if (i == 2) {
            o00000o0();
            this.OooOOo0.setVisibility(0);
            int i2 = this.OooOo00;
            if (i2 != -1) {
                o00oO0O(i2);
                this.OooOo00 = -1;
            }
        }
        this.OooOOO.o000oOoO(i == 2 && !this.OooOoOO);
        ActionBarOverlayLayout actionBarOverlayLayout2 = this.OooOO0o;
        if (i == 2 && !this.OooOoOO) {
            z = true;
        }
        actionBarOverlayLayout2.setHasNonEmbeddedTabs(z);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00ooo(int i) {
        this.OooOOO.setLogo(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0O0O00(CharSequence charSequence) {
        this.OooOOO.setWindowTitle(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0OO00O(int i) {
        oo0o0Oo(this.OooO.getString(i));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0OOO0o(int i) {
        o0Oo0oo(this.OooO.getString(i));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0Oo0oo(CharSequence charSequence) {
        this.OooOOO.OooOo0o(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0OoOo0(int i) {
        this.OooOOO.Oooo00O(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0ooOO0(boolean z) {
        TG tg;
        this.Oooo0 = z;
        if (z || (tg = this.Oooo00o) == null) {
            return;
        }
        tg.OooO00o();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0ooOoO(Drawable drawable) {
        this.OooOOO0.setStackedBackground(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void oo000o(Drawable drawable) {
        this.OooOOO.OooOOo(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void oo0o0Oo(CharSequence charSequence) {
        this.OooOOO.setTitle(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void ooOO(Drawable drawable) {
        this.OooOOO.OoooOO0(drawable);
    }

    public JI(Dialog dialog) {
        o0000O00(dialog.getWindow().getDecorView());
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public JI(View view) {
        o0000O00(view);
    }

    /* JADX INFO: renamed from: com.ninja.engine.JI$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public class C0685OooO0Oo extends AbstractC2274o000O implements C0177OooO0o0.OooO00o {
        public WeakReference<View> OooOo;
        public final Context OooOo0;
        public final C0177OooO0o0 OooOo0O;
        public AbstractC2274o000O.OooO00o OooOo0o;

        public C0685OooO0Oo(Context context, AbstractC2274o000O.OooO00o oooO00o) {
            this.OooOo0 = context;
            this.OooOo0o = oooO00o;
            C0177OooO0o0 c0177OooO0o0OoooOoo = new C0177OooO0o0(context).OoooOoo(1);
            this.OooOo0O = c0177OooO0o0OoooOoo;
            c0177OooO0o0OoooOoo.OoooOo0(this);
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public CharSequence OooO() {
            return JI.this.OooOOOO.getTitle();
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            AbstractC2274o000O.OooO00o oooO00o = this.OooOo0o;
            if (oooO00o != null) {
                return oooO00o.OooO0OO(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            if (this.OooOo0o == null) {
                return;
            }
            OooOO0O();
            JI.this.OooOOOO.OooOOOO();
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooO0OO() {
            JI ji = JI.this;
            if (ji.OooOo0O != this) {
                return;
            }
            if (JI.o000000o(ji.OooOooO, ji.OooOooo, false)) {
                this.OooOo0o.OooO0Oo(this);
            } else {
                JI ji2 = JI.this;
                ji2.OooOo0o = this;
                ji2.OooOo = this.OooOo0o;
            }
            this.OooOo0o = null;
            JI.this.o000000O(false);
            JI.this.OooOOOO.OooOOOo();
            JI ji3 = JI.this;
            ji3.OooOO0o.setHideOnContentScrollEnabled(ji3.Oooo0O0);
            JI.this.OooOo0O = null;
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public View OooO0Oo() {
            WeakReference<View> weakReference = this.OooOo;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public MenuInflater OooO0o() {
            return new Pw(this.OooOo0);
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public Menu OooO0o0() {
            return this.OooOo0O;
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public CharSequence OooO0oO() {
            return JI.this.OooOOOO.getSubtitle();
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOO0O() {
            if (JI.this.OooOo0O != this) {
                return;
            }
            this.OooOo0O.o00Oo0();
            try {
                this.OooOo0o.OooO0O0(this, this.OooOo0O);
            } finally {
                this.OooOo0O.o00O0O();
            }
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public boolean OooOO0o() {
            return JI.this.OooOOOO.OooOOoo();
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOOO(View view) {
            JI.this.OooOOOO.setCustomView(view);
            this.OooOo = new WeakReference<>(view);
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOOOO(int i) {
            OooOOOo(JI.this.OooO.getResources().getString(i));
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOOOo(CharSequence charSequence) {
            JI.this.OooOOOO.setSubtitle(charSequence);
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOOo(int i) {
            OooOOoo(JI.this.OooO.getResources().getString(i));
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOOoo(CharSequence charSequence) {
            JI.this.OooOOOO.setTitle(charSequence);
        }

        public boolean OooOo(androidx.appcompat.view.menu.OooOOO0 oooOOO0) {
            if (this.OooOo0o == null) {
                return false;
            }
            if (!oooOOO0.hasVisibleItems()) {
                return true;
            }
            new androidx.appcompat.view.menu.OooO(JI.this.OooOoOO(), oooOOO0).OooOO0o();
            return true;
        }

        public boolean OooOo0() {
            this.OooOo0O.o00Oo0();
            try {
                return this.OooOo0o.OooO00o(this, this.OooOo0O);
            } finally {
                this.OooOo0O.o00O0O();
            }
        }

        @Override // com.ninja.engine.AbstractC2274o000O
        public void OooOo00(boolean z) {
            super.OooOo00(z);
            JI.this.OooOOOO.setTitleOptional(z);
        }

        public void OooOo0o(androidx.appcompat.view.menu.OooOOO0 oooOOO0) {
        }

        public void OooOo0O(C0177OooO0o0 c0177OooO0o0, boolean z) {
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.InterfaceC0181OooO0Oo
    public void OooO0O0() {
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0ooOOo(Drawable drawable) {
    }
}
