package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.SpinnerAdapter;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.widget.C0200OooO0oO;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.nA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2167nA extends AbstractC2290o000OO0O {
    public final InterfaceC3458oOO000 OooO;
    public final Window.Callback OooOO0;
    public final LayoutInflaterFactory2C2447o00OoOO0.OooO OooOO0O;
    public boolean OooOO0o;
    public boolean OooOOO;
    public boolean OooOOO0;
    public ArrayList<AbstractC2290o000OO0O.InterfaceC2291OooO0Oo> OooOOOO = new ArrayList<>();
    public final Runnable OooOOOo = new OooO00o();
    public final Toolbar.InterfaceC0211OooO0oo OooOOo0;

    /* JADX INFO: renamed from: com.ninja.engine.nA$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2167nA.this.o000000o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nA$OooO0O0 */
    public class OooO0O0 implements Toolbar.InterfaceC0211OooO0oo {
        public OooO0O0() {
        }

        @Override // androidx.appcompat.widget.Toolbar.InterfaceC0211OooO0oo
        public boolean onMenuItemClick(MenuItem menuItem) {
            return C2167nA.this.OooOO0.onMenuItemSelected(0, menuItem);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nA$OooO0OO */
    public final class OooO0OO implements androidx.appcompat.view.menu.OooOO0.OooO00o {
        public boolean OooOOoo;

        public OooO0OO() {
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, boolean z) {
            if (this.OooOOoo) {
                return;
            }
            this.OooOOoo = true;
            C2167nA.this.OooO.OooOOOO();
            C2167nA.this.OooOO0.onPanelClosed(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
            this.OooOOoo = false;
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public boolean OooO0OO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            C2167nA.this.OooOO0.onMenuOpened(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nA$OooO0Oo, reason: case insensitive filesystem */
    public final class C2168OooO0Oo implements C0177OooO0o0.OooO00o {
        public C2168OooO0Oo() {
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            if (C2167nA.this.OooO.OooO0o0()) {
                C2167nA.this.OooOO0.onPanelClosed(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
            } else if (C2167nA.this.OooOO0.onPreparePanel(0, null, c0177OooO0o0)) {
                C2167nA.this.OooOO0.onMenuOpened(AbstractC2443o00OoO0o.Oooo0o0, c0177OooO0o0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.nA$OooO0o0, reason: case insensitive filesystem */
    public class C2169OooO0o0 implements LayoutInflaterFactory2C2447o00OoOO0.OooO {
        public C2169OooO0o0() {
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.OooO
        public boolean OooO00o(int i) {
            if (i != 0) {
                return false;
            }
            C2167nA c2167nA = C2167nA.this;
            if (c2167nA.OooOO0o) {
                return false;
            }
            c2167nA.OooO.OooO0o();
            C2167nA.this.OooOO0o = true;
            return false;
        }

        @Override // com.ninja.engine.LayoutInflaterFactory2C2447o00OoOO0.OooO
        public View onCreatePanelView(int i) {
            if (i == 0) {
                return new View(C2167nA.this.OooO.OooO());
            }
            return null;
        }
    }

    public C2167nA(@InterfaceC1485da Toolbar toolbar, @InterfaceC0711Ka CharSequence charSequence, @InterfaceC1485da Window.Callback callback) {
        OooO0O0 oooO0O0 = new OooO0O0();
        this.OooOOo0 = oooO0O0;
        C1827ih.OooOO0o(toolbar);
        C0200OooO0oO c0200OooO0oO = new C0200OooO0oO(toolbar, false);
        this.OooO = c0200OooO0oO;
        this.OooOO0 = (Window.Callback) C1827ih.OooOO0o(callback);
        c0200OooO0oO.setWindowCallback(callback);
        toolbar.setOnMenuItemClickListener(oooO0O0);
        c0200OooO0oO.setWindowTitle(charSequence);
        this.OooOO0O = new C2169OooO0o0();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooO(AbstractC2290o000OO0O.OooO0o oooO0o, int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooO0oO(AbstractC2290o000OO0O.InterfaceC2291OooO0Oo interfaceC2291OooO0Oo) {
        this.OooOOOO.add(interfaceC2291OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooO0oo(AbstractC2290o000OO0O.OooO0o oooO0o) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOO0(AbstractC2290o000OO0O.OooO0o oooO0o, int i, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOO0O(AbstractC2290o000OO0O.OooO0o oooO0o, boolean z) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OooOO0o() {
        return this.OooO.OooOO0o();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOOO(boolean z) {
        if (z == this.OooOOO) {
            return;
        }
        this.OooOOO = z;
        int size = this.OooOOOO.size();
        for (int i = 0; i < size; i++) {
            this.OooOOOO.get(i).OooO00o(z);
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OooOOO0() {
        if (!this.OooO.OooOOoo()) {
            return false;
        }
        this.OooO.collapseActionView();
        return true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public View OooOOOO() {
        return this.OooO.OooOOOo();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOOOo() {
        return this.OooO.Oooo0oO();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOOo() {
        return this.OooO.OooO00o();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public float OooOOo0() {
        return C1864jG.OoooO(this.OooO.Oooo0());
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public CharSequence OooOo() {
        return this.OooO.Oooo0o();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOo0() {
        return 0;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOo00() {
        return 0;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOo0O() {
        return -1;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2290o000OO0O.OooO0o OooOo0o() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public int OooOoO() {
        return 0;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2290o000OO0O.OooO0o OooOoO0(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public Context OooOoOO() {
        return this.OooO.OooO();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OooOoo() {
        this.OooO.setVisibility(8);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public CharSequence OooOoo0() {
        return this.OooO.getTitle();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OooOooO() {
        this.OooO.Oooo0().removeCallbacks(this.OooOOOo);
        C1864jG.o000O00O(this.OooO.Oooo0(), this.OooOOOo);
        return true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo(AbstractC2290o000OO0O.OooO0o oooO0o) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0(Configuration configuration) {
        super.Oooo0(configuration);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo000() {
        return this.OooO.OooO0OO() == 0;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo00O() {
        return super.Oooo00O();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public AbstractC2290o000OO0O.OooO0o Oooo00o() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0O0() {
        this.OooO.Oooo0().removeCallbacks(this.OooOOOo);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo0OO(int i, KeyEvent keyEvent) {
        Menu menuO000000O = o000000O();
        if (menuO000000O == null) {
            return false;
        }
        menuO000000O.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuO000000O.performShortcut(i, keyEvent, 0);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo0o() {
        return this.OooO.OooOOO0();
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean Oooo0o0(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            Oooo0o();
        }
        return true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0oO() {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Oooo0oo(AbstractC2290o000OO0O.InterfaceC2291OooO0Oo interfaceC2291OooO0Oo) {
        this.OooOOOO.remove(interfaceC2291OooO0Oo);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooO(@InterfaceC0711Ka Drawable drawable) {
        this.OooO.OooO0O0(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public boolean OoooO0() {
        ViewGroup viewGroupOooo0 = this.OooO.Oooo0();
        if (viewGroupOooo0 == null || viewGroupOooo0.hasFocus()) {
            return false;
        }
        viewGroupOooo0.requestFocus();
        return true;
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooO00(int i) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooO0O(AbstractC2290o000OO0O.OooO0o oooO0o) {
        throw new UnsupportedOperationException("Tabs are not supported in toolbar action bars");
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOO0(int i) {
        o000oOoO(LayoutInflater.from(this.OooO.OooO()).inflate(i, this.OooO.Oooo0(), false));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOOO(View view, AbstractC2290o000OO0O.OooO0O0 oooO0O0) {
        if (view != null) {
            view.setLayoutParams(oooO0O0);
        }
        this.OooO.OoooO00(view);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOo0(boolean z) {
        OoooOoo(z ? 4 : 0, 4);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    @SuppressLint({"WrongConstant"})
    public void OoooOoO(int i) {
        OoooOoo(i, -1);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOoo(int i, int i2) {
        this.OooO.OooOo0((i & i2) | ((~i2) & this.OooO.Oooo0oO()));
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
        C1864jG.o000o00O(this.OooO.Oooo0(), f);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooooO(int i) {
        this.OooO.Oooo(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void Ooooooo(CharSequence charSequence) {
        this.OooO.OooOo0O(charSequence);
    }

    public final Menu o000000O() {
        if (!this.OooOOO0) {
            this.OooO.Oooo00o(new OooO0OO(), new C2168OooO0Oo());
            this.OooOOO0 = true;
        }
        return this.OooO.OooOoOO();
    }

    public void o000000o() {
        Menu menuO000000O = o000000O();
        C0177OooO0o0 c0177OooO0o0 = menuO000000O instanceof C0177OooO0o0 ? (C0177OooO0o0) menuO000000O : null;
        if (c0177OooO0o0 != null) {
            c0177OooO0o0.o00Oo0();
        }
        try {
            menuO000000O.clear();
            if (!this.OooOO0.onCreatePanelMenu(0, menuO000000O) || !this.OooOO0.onPreparePanel(0, null, menuO000000O)) {
                menuO000000O.clear();
            }
        } finally {
            if (c0177OooO0o0 != null) {
                c0177OooO0o0.o00O0O();
            }
        }
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o000OOo() {
        this.OooO.setVisibility(0);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o000oOoO(View view) {
        OoooOOO(view, new AbstractC2290o000OO0O.OooO0O0(-2, -2));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00Oo0(int i) {
        this.OooO.setIcon(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00Ooo(Drawable drawable) {
        this.OooO.setIcon(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00o0O(SpinnerAdapter spinnerAdapter, AbstractC2290o000OO0O.InterfaceC2292OooO0o0 interfaceC2292OooO0o0) {
        this.OooO.Oooo0OO(spinnerAdapter, new V8(interfaceC2292OooO0o0));
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00oO0O(int i) {
        if (this.OooO.OooOoo() != 1) {
            throw new IllegalStateException("setSelectedNavigationIndex not valid for current navigation mode");
        }
        this.OooO.OooOoO(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00oO0o(int i) {
        if (i == 2) {
            throw new IllegalArgumentException("Tabs not supported in this configuration");
        }
        this.OooO.Oooo000(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00ooo(int i) {
        this.OooO.setLogo(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0O0O00(CharSequence charSequence) {
        this.OooO.setWindowTitle(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0OO00O(int i) {
        InterfaceC3458oOO000 interfaceC3458oOO000 = this.OooO;
        interfaceC3458oOO000.setTitle(i != 0 ? interfaceC3458oOO000.OooO().getText(i) : null);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0OOO0o(int i) {
        InterfaceC3458oOO000 interfaceC3458oOO000 = this.OooO;
        interfaceC3458oOO000.OooOo0o(i != 0 ? interfaceC3458oOO000.OooO().getText(i) : null);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0Oo0oo(CharSequence charSequence) {
        this.OooO.OooOo0o(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0OoOo0(int i) {
        this.OooO.Oooo00O(i);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void oo000o(Drawable drawable) {
        this.OooO.OooOOo(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void oo0o0Oo(CharSequence charSequence) {
        this.OooO.setTitle(charSequence);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void ooOO(Drawable drawable) {
        this.OooO.OoooOO0(drawable);
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void OoooOOo(boolean z) {
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o00O0O(boolean z) {
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0ooOO0(boolean z) {
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0ooOOo(Drawable drawable) {
    }

    @Override // com.ninja.engine.AbstractC2290o000OO0O
    public void o0ooOoO(Drawable drawable) {
    }
}
