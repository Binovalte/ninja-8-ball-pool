package com.ninja.engine;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class Nw extends ActionMode {
    public final Context OooO00o;
    public final AbstractC2274o000O OooO0O0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static class OooO00o implements AbstractC2274o000O.OooO00o {
        public final ActionMode.Callback OooO00o;
        public final Context OooO0O0;
        public final ArrayList<Nw> OooO0OO = new ArrayList<>();
        public final C1714gt<Menu, Menu> OooO0Oo = new C1714gt<>();

        public OooO00o(Context context, ActionMode.Callback callback) {
            this.OooO0O0 = context;
            this.OooO00o = callback;
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public boolean OooO00o(AbstractC2274o000O abstractC2274o000O, Menu menu) {
            return this.OooO00o.onCreateActionMode(OooO0o0(abstractC2274o000O), OooO0o(menu));
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public boolean OooO0O0(AbstractC2274o000O abstractC2274o000O, Menu menu) {
            return this.OooO00o.onPrepareActionMode(OooO0o0(abstractC2274o000O), OooO0o(menu));
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public boolean OooO0OO(AbstractC2274o000O abstractC2274o000O, MenuItem menuItem) {
            return this.OooO00o.onActionItemClicked(OooO0o0(abstractC2274o000O), new MenuItemC1524e6(this.OooO0O0, (Rw) menuItem));
        }

        @Override // com.ninja.engine.AbstractC2274o000O.OooO00o
        public void OooO0Oo(AbstractC2274o000O abstractC2274o000O) {
            this.OooO00o.onDestroyActionMode(OooO0o0(abstractC2274o000O));
        }

        public final Menu OooO0o(Menu menu) {
            Menu menu2 = this.OooO0Oo.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            MenuC2028l6 menuC2028l6 = new MenuC2028l6(this.OooO0O0, (Ow) menu);
            this.OooO0Oo.put(menu, menuC2028l6);
            return menuC2028l6;
        }

        public ActionMode OooO0o0(AbstractC2274o000O abstractC2274o000O) {
            int size = this.OooO0OO.size();
            for (int i = 0; i < size; i++) {
                Nw nw = this.OooO0OO.get(i);
                if (nw != null && nw.OooO0O0 == abstractC2274o000O) {
                    return nw;
                }
            }
            Nw nw2 = new Nw(this.OooO0O0, abstractC2274o000O);
            this.OooO0OO.add(nw2);
            return nw2;
        }
    }

    public Nw(Context context, AbstractC2274o000O abstractC2274o000O) {
        this.OooO00o = context;
        this.OooO0O0 = abstractC2274o000O;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.OooO0O0.OooO0OO();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.OooO0O0.OooO0Oo();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new MenuC2028l6(this.OooO00o, (Ow) this.OooO0O0.OooO0o0());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.OooO0O0.OooO0o();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.OooO0O0.OooO0oO();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.OooO0O0.OooO0oo();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.OooO0O0.OooO();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.OooO0O0.OooOO0();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.OooO0O0.OooOO0O();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.OooO0O0.OooOO0o();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.OooO0O0.OooOOO(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i) {
        this.OooO0O0.OooOOOO(i);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.OooO0O0.OooOOo0(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i) {
        this.OooO0O0.OooOOo(i);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
        this.OooO0O0.OooOo00(z);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.OooO0O0.OooOOOo(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.OooO0O0.OooOOoo(charSequence);
    }
}
