package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class OooO0OO implements OooOO0, AdapterView.OnItemClickListener {
    public static final String OooOoo = "ListMenuPresenter";
    public static final String OooOooO = "android:menu:list";
    public Context OooOOoo;
    public int OooOo;
    public C0177OooO0o0 OooOo0;
    public LayoutInflater OooOo00;
    public ExpandedMenuView OooOo0O;
    public int OooOo0o;
    public OooOO0.OooO00o OooOoO;
    public int OooOoO0;
    public OooO00o OooOoOO;
    public int OooOoo0;

    public class OooO00o extends BaseAdapter {
        public int OooOOoo = -1;

        public OooO00o() {
            OooO00o();
        }

        public void OooO00o() {
            C0179OooO0oo c0179OooO0ooOooOoO0 = OooO0OO.this.OooOo0.OooOoO0();
            if (c0179OooO0ooOooOoO0 != null) {
                ArrayList<C0179OooO0oo> arrayListOooOoo = OooO0OO.this.OooOo0.OooOoo();
                int size = arrayListOooOoo.size();
                for (int i = 0; i < size; i++) {
                    if (arrayListOooOoo.get(i) == c0179OooO0ooOooOoO0) {
                        this.OooOOoo = i;
                        return;
                    }
                }
            }
            this.OooOOoo = -1;
        }

        @Override // android.widget.Adapter
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C0179OooO0oo getItem(int i) {
            ArrayList<C0179OooO0oo> arrayListOooOoo = OooO0OO.this.OooOo0.OooOoo();
            int i2 = i + OooO0OO.this.OooOo0o;
            int i3 = this.OooOOoo;
            if (i3 >= 0 && i2 >= i3) {
                i2++;
            }
            return arrayListOooOoo.get(i2);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = OooO0OO.this.OooOo0.OooOoo().size() - OooO0OO.this.OooOo0o;
            return this.OooOOoo < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                OooO0OO oooO0OO = OooO0OO.this;
                view = oooO0OO.OooOo00.inflate(oooO0OO.OooOoO0, viewGroup, false);
            }
            ((OooOO0O.OooO00o) view).OooO0oO(getItem(i), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            OooO00o();
            super.notifyDataSetChanged();
        }
    }

    public OooO0OO(int i, int i2) {
        this.OooOoO0 = i;
        this.OooOo = i2;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO(Context context, C0177OooO0o0 c0177OooO0o0) {
        LayoutInflater layoutInflaterFrom;
        OooO00o oooO00o;
        if (this.OooOo == 0) {
            if (this.OooOOoo != null) {
                this.OooOOoo = context;
                if (this.OooOo00 == null) {
                    layoutInflaterFrom = LayoutInflater.from(context);
                }
            }
            this.OooOo0 = c0177OooO0o0;
            oooO00o = this.OooOoOO;
            if (oooO00o != null) {
                oooO00o.notifyDataSetChanged();
            }
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.OooOo);
        this.OooOOoo = contextThemeWrapper;
        layoutInflaterFrom = LayoutInflater.from(contextThemeWrapper);
        this.OooOo00 = layoutInflaterFrom;
        this.OooOo0 = c0177OooO0o0;
        oooO00o = this.OooOoOO;
        if (oooO00o != null) {
            oooO00o.notifyDataSetChanged();
        }
    }

    public ListAdapter OooO00o() {
        if (this.OooOoOO == null) {
            this.OooOoOO = new OooO00o();
        }
        return this.OooOoOO;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        OooOO0.OooO00o oooO00o = this.OooOoO;
        if (oooO00o != null) {
            oooO00o.OooO0O0(c0177OooO0o0, z);
        }
    }

    public int OooO0OO() {
        return this.OooOo0o;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        OooO00o oooO00o = this.OooOoOO;
        if (oooO00o != null) {
            oooO00o.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o0() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0oO(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0oo(OooOO0.OooO00o oooO00o) {
        this.OooOoO = oooO00o;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooOO0(Parcelable parcelable) {
        OooOO0O((Bundle) parcelable);
    }

    public void OooOO0O(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.OooOo0O.restoreHierarchyState(sparseParcelableArray);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(OooOOO0 oooOOO0) {
        if (!oooOOO0.hasVisibleItems()) {
            return false;
        }
        new OooO0o(oooOOO0).OooO0o0(null);
        OooOO0.OooO00o oooO00o = this.OooOoO;
        if (oooO00o == null) {
            return true;
        }
        oooO00o.OooO0OO(oooOOO0);
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public Parcelable OooOOO() {
        if (this.OooOo0O == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        OooOOOO(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public OooOO0O OooOOO0(ViewGroup viewGroup) {
        if (this.OooOo0O == null) {
            this.OooOo0O = (ExpandedMenuView) this.OooOo00.inflate(C5554yj.OooOO0.OooOOO, viewGroup, false);
            if (this.OooOoOO == null) {
                this.OooOoOO = new OooO00o();
            }
            this.OooOo0O.setAdapter((ListAdapter) this.OooOoOO);
            this.OooOo0O.setOnItemClickListener(this);
        }
        return this.OooOo0O;
    }

    public void OooOOOO(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.OooOo0O;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    public void OooOOOo(int i) {
        this.OooOoo0 = i;
    }

    public void OooOOo0(int i) {
        this.OooOo0o = i;
        if (this.OooOo0O != null) {
            OooO0Oo(false);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public int getId() {
        return this.OooOoo0;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        this.OooOo0.OoooO00(this.OooOoOO.getItem(i), this, 0);
    }

    public OooO0OO(Context context, int i) {
        this(i, 0);
        this.OooOOoo = context;
        this.OooOo00 = LayoutInflater.from(context);
    }
}
