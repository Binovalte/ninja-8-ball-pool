package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.ninja.engine.InterfaceC1105Um;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C0176OooO0Oo extends BaseAdapter {
    public C0177OooO0o0 OooOOoo;
    public final int OooOo;
    public boolean OooOo0;
    public int OooOo00 = -1;
    public final boolean OooOo0O;
    public final LayoutInflater OooOo0o;

    public C0176OooO0Oo(C0177OooO0o0 c0177OooO0o0, LayoutInflater layoutInflater, boolean z, int i) {
        this.OooOo0O = z;
        this.OooOo0o = layoutInflater;
        this.OooOOoo = c0177OooO0o0;
        this.OooOo = i;
        OooO00o();
    }

    public void OooO00o() {
        C0179OooO0oo c0179OooO0ooOooOoO0 = this.OooOOoo.OooOoO0();
        if (c0179OooO0ooOooOoO0 != null) {
            ArrayList<C0179OooO0oo> arrayListOooOoo = this.OooOOoo.OooOoo();
            int size = arrayListOooOoo.size();
            for (int i = 0; i < size; i++) {
                if (arrayListOooOoo.get(i) == c0179OooO0ooOooOoO0) {
                    this.OooOo00 = i;
                    return;
                }
            }
        }
        this.OooOo00 = -1;
    }

    public C0177OooO0o0 OooO0O0() {
        return this.OooOOoo;
    }

    public boolean OooO0OO() {
        return this.OooOo0;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public C0179OooO0oo getItem(int i) {
        ArrayList<C0179OooO0oo> arrayListOooOoo = this.OooOo0O ? this.OooOOoo.OooOoo() : this.OooOOoo.Oooo00o();
        int i2 = this.OooOo00;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return arrayListOooOoo.get(i);
    }

    public void OooO0o0(boolean z) {
        this.OooOo0 = z;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<C0179OooO0oo> arrayListOooOoo = this.OooOo0O ? this.OooOOoo.OooOoo() : this.OooOOoo.Oooo00o();
        int i = this.OooOo00;
        int size = arrayListOooOoo.size();
        return i < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.OooOo0o.inflate(this.OooOo, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.OooOOoo.Oooo0O0() && groupId != (i2 >= 0 ? getItem(i2).getGroupId() : groupId));
        OooOO0O.OooO00o oooO00o = (OooOO0O.OooO00o) view;
        if (this.OooOo0) {
            listMenuItemView.setForceShowIcon(true);
        }
        oooO00o.OooO0oO(getItem(i), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        OooO00o();
        super.notifyDataSetChanged();
    }
}
