package com.ninja.engine;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import androidx.recyclerview.widget.C0301OooOo0O;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.internal.NavigationMenuView;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.e9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1528e9 implements androidx.appcompat.view.menu.OooOO0 {
    public static final int OoooOOO = 0;
    public static final String OoooOOo = "android:menu:list";
    public static final String OoooOo0 = "android:menu:adapter";
    public static final String OoooOoO = "android:menu:header";
    public NavigationMenuView OooOOoo;
    public OooO0OO OooOo;
    public androidx.appcompat.view.menu.OooOO0.OooO00o OooOo0;
    public LinearLayout OooOo00;
    public C0177OooO0o0 OooOo0O;
    public int OooOo0o;
    public LayoutInflater OooOoO0;

    @InterfaceC0711Ka
    public ColorStateList OooOoOO;
    public ColorStateList OooOooO;
    public ColorStateList OooOooo;
    public boolean Oooo;

    @InterfaceC5553yi
    public int Oooo0;
    public Drawable Oooo000;
    public RippleDrawable Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;

    @InterfaceC5553yi
    public int Oooo0o;

    @InterfaceC5553yi
    public int Oooo0o0;

    @InterfaceC5553yi
    public int Oooo0oO;

    @InterfaceC5553yi
    public int Oooo0oo;
    public int OoooO;
    public int OoooO0;
    public int OoooO0O;
    public int OooOoO = 0;
    public int OooOoo0 = 0;
    public boolean OooOoo = true;
    public boolean OoooO00 = true;
    public int OoooOO0 = -1;
    public final View.OnClickListener o000oOoO = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO */
    public static class OooO extends AbstractC1533OooOO0o {
        public OooO(@InterfaceC1485da LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(C1293ak.OooOO0O.Oooo0OO, viewGroup, false));
            this.OooO00o.setOnClickListener(onClickListener);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO00o */
    public class OooO00o implements View.OnClickListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = true;
            C1528e9.this.Ooooo00(true);
            C0179OooO0oo itemData = ((NavigationMenuItemView) view).getItemData();
            C1528e9 c1528e9 = C1528e9.this;
            boolean zOoooO00 = c1528e9.OooOo0O.OoooO00(itemData, c1528e9, 0);
            if (itemData != null && itemData.isCheckable() && zOoooO00) {
                C1528e9.this.OooOo.o000oOoO(itemData);
            } else {
                z = false;
            }
            C1528e9.this.Ooooo00(false);
            if (z) {
                C1528e9.this.OooO0Oo(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0O0 */
    public static class OooO0O0 extends AbstractC1533OooOO0o {
        public OooO0O0(View view) {
            super(view);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0OO */
    public class OooO0OO extends RecyclerView.AbstractC0314OooO0oo<AbstractC1533OooOO0o> {
        public static final String OooO = "android:menu:action_views";
        public static final String OooO0oo = "android:menu:checked";
        public static final int OooOO0 = 0;
        public static final int OooOO0O = 1;
        public static final int OooOO0o = 2;
        public static final int OooOOO0 = 3;
        public final ArrayList<InterfaceC1530OooO0o0> OooO0Oo = new ArrayList<>();
        public boolean OooO0o;
        public C0179OooO0oo OooO0o0;

        /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0OO$OooO00o */
        public class OooO00o extends C0918OoooOOo {
            public final /* synthetic */ int OooO0Oo;
            public final /* synthetic */ boolean OooO0o0;

            public OooO00o(int i, boolean z) {
                this.OooO0Oo = i;
                this.OooO0o0 = z;
            }

            @Override // com.ninja.engine.C0918OoooOOo
            public void OooO0oO(@InterfaceC1485da View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
                super.OooO0oO(view, c2247o0000OOO);
                c2247o0000OOO.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(OooO0OO.this.Oooo0OO(this.OooO0Oo), 1, 1, 1, this.OooO0o0, view.isSelected()));
            }
        }

        public OooO0OO() {
            OoooO0O();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
        public int OooO(int i) {
            InterfaceC1530OooO0o0 interfaceC1530OooO0o0 = this.OooO0Oo.get(i);
            if (interfaceC1530OooO0o0 instanceof OooO0o) {
                return 2;
            }
            if (interfaceC1530OooO0o0 instanceof C1529OooO0Oo) {
                return 3;
            }
            if (interfaceC1530OooO0o0 instanceof C1531OooO0oO) {
                return ((C1531OooO0oO) interfaceC1530OooO0o0).OooO00o().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
        public int OooO0oO() {
            return this.OooO0Oo.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
        public long OooO0oo(int i) {
            return i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
        /* JADX INFO: renamed from: Oooo, reason: merged with bridge method [inline-methods] */
        public void OooOo(@InterfaceC1485da AbstractC1533OooOO0o abstractC1533OooOO0o, int i) {
            int iOooO = OooO(i);
            if (iOooO != 0) {
                if (iOooO != 1) {
                    if (iOooO != 2) {
                        return;
                    }
                    OooO0o oooO0o = (OooO0o) this.OooO0Oo.get(i);
                    abstractC1533OooOO0o.OooO00o.setPadding(C1528e9.this.Oooo0o0, oooO0o.OooO0O0(), C1528e9.this.Oooo0o, oooO0o.OooO00o());
                    return;
                }
                TextView textView = (TextView) abstractC1533OooOO0o.OooO00o;
                textView.setText(((C1531OooO0oO) this.OooO0Oo.get(i)).OooO00o().getTitle());
                Ny.OooOooO(textView, C1528e9.this.OooOoO);
                textView.setPadding(C1528e9.this.Oooo0oO, textView.getPaddingTop(), C1528e9.this.Oooo0oo, textView.getPaddingBottom());
                ColorStateList colorStateList = C1528e9.this.OooOoOO;
                if (colorStateList != null) {
                    textView.setTextColor(colorStateList);
                }
                OoooOO0(textView, i, true);
                return;
            }
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) abstractC1533OooOO0o.OooO00o;
            navigationMenuItemView.setIconTintList(C1528e9.this.OooOooo);
            navigationMenuItemView.setTextAppearance(C1528e9.this.OooOoo0);
            ColorStateList colorStateList2 = C1528e9.this.OooOooO;
            if (colorStateList2 != null) {
                navigationMenuItemView.setTextColor(colorStateList2);
            }
            Drawable drawable = C1528e9.this.Oooo000;
            C1864jG.o000OoOo(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
            RippleDrawable rippleDrawable = C1528e9.this.Oooo00O;
            if (rippleDrawable != null) {
                navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
            }
            C1531OooO0oO c1531OooO0oO = (C1531OooO0oO) this.OooO0Oo.get(i);
            navigationMenuItemView.setNeedsEmptyIcon(c1531OooO0oO.OooO0O0);
            C1528e9 c1528e9 = C1528e9.this;
            int i2 = c1528e9.Oooo00o;
            int i3 = c1528e9.Oooo0;
            navigationMenuItemView.setPadding(i2, i3, i2, i3);
            navigationMenuItemView.setIconPadding(C1528e9.this.Oooo0O0);
            C1528e9 c1528e10 = C1528e9.this;
            if (c1528e10.Oooo) {
                navigationMenuItemView.setIconSize(c1528e10.Oooo0OO);
            }
            navigationMenuItemView.setMaxLines(C1528e9.this.OoooO0);
            navigationMenuItemView.Oooo00o(c1531OooO0oO.OooO00o(), C1528e9.this.OooOoo);
            OoooOO0(navigationMenuItemView, i, false);
        }

        public final int Oooo0OO(int i) {
            int i2 = i;
            for (int i3 = 0; i3 < i; i3++) {
                if (C1528e9.this.OooOo.OooO(i3) == 2 || C1528e9.this.OooOo.OooO(i3) == 3) {
                    i2--;
                }
            }
            return i2;
        }

        @InterfaceC1485da
        public Bundle Oooo0o() {
            Bundle bundle = new Bundle();
            C0179OooO0oo c0179OooO0oo = this.OooO0o0;
            if (c0179OooO0oo != null) {
                bundle.putInt(OooO0oo, c0179OooO0oo.getItemId());
            }
            SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
            int size = this.OooO0Oo.size();
            for (int i = 0; i < size; i++) {
                InterfaceC1530OooO0o0 interfaceC1530OooO0o0 = this.OooO0Oo.get(i);
                if (interfaceC1530OooO0o0 instanceof C1531OooO0oO) {
                    C0179OooO0oo c0179OooO0ooOooO00o = ((C1531OooO0oO) interfaceC1530OooO0o0).OooO00o();
                    View actionView = c0179OooO0ooOooO00o != null ? c0179OooO0ooOooO00o.getActionView() : null;
                    if (actionView != null) {
                        C5420wd c5420wd = new C5420wd();
                        actionView.saveHierarchyState(c5420wd);
                        sparseArray.put(c0179OooO0ooOooO00o.getItemId(), c5420wd);
                    }
                }
            }
            bundle.putSparseParcelableArray(OooO, sparseArray);
            return bundle;
        }

        public final void Oooo0o0(int i, int i2) {
            while (i < i2) {
                ((C1531OooO0oO) this.OooO0Oo.get(i)).OooO0O0 = true;
                i++;
            }
        }

        public C0179OooO0oo Oooo0oO() {
            return this.OooO0o0;
        }

        public int Oooo0oo() {
            int i = 0;
            for (int i2 = 0; i2 < C1528e9.this.OooOo.OooO0oO(); i2++) {
                int iOooO = C1528e9.this.OooOo.OooO(i2);
                if (iOooO == 0 || iOooO == 1) {
                    i++;
                }
            }
            return i;
        }

        public void OoooO(@InterfaceC1485da Bundle bundle) {
            C0179OooO0oo c0179OooO0ooOooO00o;
            View actionView;
            C5420wd c5420wd;
            C0179OooO0oo c0179OooO0ooOooO00o2;
            int i = bundle.getInt(OooO0oo, 0);
            if (i != 0) {
                this.OooO0o = true;
                int size = this.OooO0Oo.size();
                for (int i2 = 0; i2 < size; i2++) {
                    InterfaceC1530OooO0o0 interfaceC1530OooO0o0 = this.OooO0Oo.get(i2);
                    if ((interfaceC1530OooO0o0 instanceof C1531OooO0oO) && (c0179OooO0ooOooO00o2 = ((C1531OooO0oO) interfaceC1530OooO0o0).OooO00o()) != null && c0179OooO0ooOooO00o2.getItemId() == i) {
                        o000oOoO(c0179OooO0ooOooO00o2);
                        break;
                    }
                }
                this.OooO0o = false;
                OoooO0O();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(OooO);
            if (sparseParcelableArray != null) {
                int size2 = this.OooO0Oo.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    InterfaceC1530OooO0o0 interfaceC1530OooO0o1 = this.OooO0Oo.get(i3);
                    if ((interfaceC1530OooO0o1 instanceof C1531OooO0oO) && (c0179OooO0ooOooO00o = ((C1531OooO0oO) interfaceC1530OooO0o1).OooO00o()) != null && (actionView = c0179OooO0ooOooO00o.getActionView()) != null && (c5420wd = (C5420wd) sparseParcelableArray.get(c0179OooO0ooOooO00o.getItemId())) != null) {
                        actionView.restoreHierarchyState(c5420wd);
                    }
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
        /* JADX INFO: renamed from: OoooO0, reason: merged with bridge method [inline-methods] */
        public void OooOooo(AbstractC1533OooOO0o abstractC1533OooOO0o) {
            if (abstractC1533OooOO0o instanceof OooO) {
                ((NavigationMenuItemView) abstractC1533OooOO0o.OooO00o).Oooo0();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
        @InterfaceC0711Ka
        /* JADX INFO: renamed from: OoooO00, reason: merged with bridge method [inline-methods] */
        public AbstractC1533OooOO0o OooOoO(ViewGroup viewGroup, int i) {
            if (i == 0) {
                C1528e9 c1528e9 = C1528e9.this;
                return new OooO(c1528e9.OooOoO0, viewGroup, c1528e9.o000oOoO);
            }
            if (i == 1) {
                return new OooOO0O(C1528e9.this.OooOoO0, viewGroup);
            }
            if (i == 2) {
                return new OooOO0(C1528e9.this.OooOoO0, viewGroup);
            }
            if (i != 3) {
                return null;
            }
            return new OooO0O0(C1528e9.this.OooOo00);
        }

        public final void OoooO0O() {
            if (this.OooO0o) {
                return;
            }
            this.OooO0o = true;
            this.OooO0Oo.clear();
            this.OooO0Oo.add(new C1529OooO0Oo());
            int size = C1528e9.this.OooOo0O.Oooo00o().size();
            int i = -1;
            boolean z = false;
            int size2 = 0;
            for (int i2 = 0; i2 < size; i2++) {
                C0179OooO0oo c0179OooO0oo = C1528e9.this.OooOo0O.Oooo00o().get(i2);
                if (c0179OooO0oo.isChecked()) {
                    o000oOoO(c0179OooO0oo);
                }
                if (c0179OooO0oo.isCheckable()) {
                    c0179OooO0oo.OooOo0o(false);
                }
                if (c0179OooO0oo.hasSubMenu()) {
                    SubMenu subMenu = c0179OooO0oo.getSubMenu();
                    if (subMenu.hasVisibleItems()) {
                        if (i2 != 0) {
                            this.OooO0Oo.add(new OooO0o(C1528e9.this.OoooO, 0));
                        }
                        this.OooO0Oo.add(new C1531OooO0oO(c0179OooO0oo));
                        int size3 = this.OooO0Oo.size();
                        int size4 = subMenu.size();
                        boolean z2 = false;
                        for (int i3 = 0; i3 < size4; i3++) {
                            C0179OooO0oo c0179OooO0oo2 = (C0179OooO0oo) subMenu.getItem(i3);
                            if (c0179OooO0oo2.isVisible()) {
                                if (!z2 && c0179OooO0oo2.getIcon() != null) {
                                    z2 = true;
                                }
                                if (c0179OooO0oo2.isCheckable()) {
                                    c0179OooO0oo2.OooOo0o(false);
                                }
                                if (c0179OooO0oo.isChecked()) {
                                    o000oOoO(c0179OooO0oo);
                                }
                                this.OooO0Oo.add(new C1531OooO0oO(c0179OooO0oo2));
                            }
                        }
                        if (z2) {
                            Oooo0o0(size3, this.OooO0Oo.size());
                        }
                    }
                } else {
                    int groupId = c0179OooO0oo.getGroupId();
                    if (groupId != i) {
                        size2 = this.OooO0Oo.size();
                        z = c0179OooO0oo.getIcon() != null;
                        if (i2 != 0) {
                            size2++;
                            ArrayList<InterfaceC1530OooO0o0> arrayList = this.OooO0Oo;
                            int i4 = C1528e9.this.OoooO;
                            arrayList.add(new OooO0o(i4, i4));
                        }
                    } else if (!z && c0179OooO0oo.getIcon() != null) {
                        Oooo0o0(size2, this.OooO0Oo.size());
                        z = true;
                    }
                    C1531OooO0oO c1531OooO0oO = new C1531OooO0oO(c0179OooO0oo);
                    c1531OooO0oO.OooO0O0 = z;
                    this.OooO0Oo.add(c1531OooO0oO);
                    i = groupId;
                }
            }
            this.OooO0o = false;
        }

        public final void OoooOO0(View view, int i, boolean z) {
            C1864jG.o000OOO(view, new OooO00o(i, z));
        }

        public void OoooOOO(boolean z) {
            this.OooO0o = z;
        }

        public void OoooOOo() {
            OoooO0O();
            OooOOO0();
        }

        public void o000oOoO(@InterfaceC1485da C0179OooO0oo c0179OooO0oo) {
            if (this.OooO0o0 == c0179OooO0oo || !c0179OooO0oo.isCheckable()) {
                return;
            }
            C0179OooO0oo c0179OooO0oo2 = this.OooO0o0;
            if (c0179OooO0oo2 != null) {
                c0179OooO0oo2.setChecked(false);
            }
            this.OooO0o0 = c0179OooO0oo;
            c0179OooO0oo.setChecked(true);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0Oo, reason: case insensitive filesystem */
    public static class C1529OooO0Oo implements InterfaceC1530OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0o */
    public static class OooO0o implements InterfaceC1530OooO0o0 {
        public final int OooO00o;
        public final int OooO0O0;

        public OooO0o(int i, int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }

        public int OooO00o() {
            return this.OooO0O0;
        }

        public int OooO0O0() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC1530OooO0o0 {
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0oO, reason: case insensitive filesystem */
    public static class C1531OooO0oO implements InterfaceC1530OooO0o0 {
        public final C0179OooO0oo OooO00o;
        public boolean OooO0O0;

        public C1531OooO0oO(C0179OooO0oo c0179OooO0oo) {
            this.OooO00o = c0179OooO0oo;
        }

        public C0179OooO0oo OooO00o() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooO0oo, reason: case insensitive filesystem */
    public class C1532OooO0oo extends C0301OooOo0O {
        public C1532OooO0oo(RecyclerView recyclerView) {
            super(recyclerView);
        }

        @Override // androidx.recyclerview.widget.C0301OooOo0O, com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000oo0(C2247o0000OOO.OooO0o.OooO0oO(C1528e9.this.OooOo.Oooo0oo(), 1, false));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooOO0 */
    public static class OooOO0 extends AbstractC1533OooOO0o {
        public OooOO0(@InterfaceC1485da LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C1293ak.OooOO0O.Oooo0o, viewGroup, false));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooOO0O */
    public static class OooOO0O extends AbstractC1533OooOO0o {
        public OooOO0O(@InterfaceC1485da LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(C1293ak.OooOO0O.Oooo0oO, viewGroup, false));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.e9$OooOO0o, reason: case insensitive filesystem */
    public static abstract class AbstractC1533OooOO0o extends RecyclerView.AbstractC0333Oooo00o {
        public AbstractC1533OooOO0o(View view) {
            super(view);
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO(@InterfaceC1485da Context context, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        this.OooOoO0 = LayoutInflater.from(context);
        this.OooOo0O = c0177OooO0o0;
        this.OoooO = context.getResources().getDimensionPixelOffset(C1293ak.OooO0o.o000O00O);
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        androidx.appcompat.view.menu.OooOO0.OooO00o oooO00o = this.OooOo0;
        if (oooO00o != null) {
            oooO00o.OooO0O0(c0177OooO0o0, z);
        }
    }

    public void OooO0OO(@InterfaceC1485da View view) {
        this.OooOo00.addView(view);
        NavigationMenuView navigationMenuView = this.OooOOoo;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        OooO0OO oooO0OO = this.OooOo;
        if (oooO0OO != null) {
            oooO0OO.OoooOOo();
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
    public void OooO0oo(androidx.appcompat.view.menu.OooOO0.OooO00o oooO00o) {
        this.OooOo0 = oooO00o;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooOO0(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.OooOOoo.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(OoooOo0);
            if (bundle2 != null) {
                this.OooOo.OoooO(bundle2);
            }
            SparseArray<Parcelable> sparseParcelableArray2 = bundle.getSparseParcelableArray(OoooOoO);
            if (sparseParcelableArray2 != null) {
                this.OooOo00.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public void OooOO0O(@InterfaceC1485da C2109mJ c2109mJ) {
        int iOooOOo = c2109mJ.OooOOo();
        if (this.OoooO0O != iOooOOo) {
            this.OoooO0O = iOooOOo;
            Ooooo0o();
        }
        NavigationMenuView navigationMenuView = this.OooOOoo;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, c2109mJ.OooOOOO());
        C1864jG.OooOOOo(this.OooOo00, c2109mJ);
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(androidx.appcompat.view.menu.OooOOO0 oooOOO0) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    @InterfaceC1485da
    public Parcelable OooOOO() {
        Bundle bundle = new Bundle();
        if (this.OooOOoo != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.OooOOoo.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        OooO0OO oooO0OO = this.OooOo;
        if (oooO0OO != null) {
            bundle.putBundle(OoooOo0, oooO0OO.Oooo0o());
        }
        if (this.OooOo00 != null) {
            SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
            this.OooOo00.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(OoooOoO, sparseArray2);
        }
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public androidx.appcompat.view.menu.OooOO0O OooOOO0(ViewGroup viewGroup) {
        if (this.OooOOoo == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.OooOoO0.inflate(C1293ak.OooOO0O.Oooo0oo, viewGroup, false);
            this.OooOOoo = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new C1532OooO0oo(this.OooOOoo));
            if (this.OooOo == null) {
                OooO0OO oooO0OO = new OooO0OO();
                this.OooOo = oooO0OO;
                oooO0OO.Oooo00O(true);
            }
            int i = this.OoooOO0;
            if (i != -1) {
                this.OooOOoo.setOverScrollMode(i);
            }
            LinearLayout linearLayout = (LinearLayout) this.OooOoO0.inflate(C1293ak.OooOO0O.Oooo0o0, (ViewGroup) this.OooOOoo, false);
            this.OooOo00 = linearLayout;
            C1864jG.o000o0O(linearLayout, 2);
            this.OooOOoo.setAdapter(this.OooOo);
        }
        return this.OooOOoo;
    }

    @InterfaceC0711Ka
    public C0179OooO0oo OooOOOO() {
        return this.OooOo.Oooo0oO();
    }

    @InterfaceC5553yi
    public int OooOOOo() {
        return this.Oooo0o;
    }

    public int OooOOo() {
        return this.OooOo00.getChildCount();
    }

    @InterfaceC5553yi
    public int OooOOo0() {
        return this.Oooo0o0;
    }

    public View OooOOoo(int i) {
        return this.OooOo00.getChildAt(i);
    }

    @InterfaceC0711Ka
    public ColorStateList OooOo() {
        return this.OooOooO;
    }

    public int OooOo0() {
        return this.Oooo00o;
    }

    @InterfaceC0711Ka
    public Drawable OooOo00() {
        return this.Oooo000;
    }

    public int OooOo0O() {
        return this.Oooo0O0;
    }

    public int OooOo0o() {
        return this.OoooO0;
    }

    @InterfaceC5553yi
    public int OooOoO() {
        return this.Oooo0;
    }

    @InterfaceC0711Ka
    public ColorStateList OooOoO0() {
        return this.OooOooo;
    }

    @InterfaceC5553yi
    public int OooOoOO() {
        return this.Oooo0oo;
    }

    public final boolean OooOoo() {
        return OooOOo() > 0;
    }

    @InterfaceC5553yi
    public int OooOoo0() {
        return this.Oooo0oO;
    }

    public View OooOooO(@O00O00OO int i) {
        View viewInflate = this.OooOoO0.inflate(i, (ViewGroup) this.OooOo00, false);
        OooO0OO(viewInflate);
        return viewInflate;
    }

    public boolean OooOooo() {
        return this.OoooO00;
    }

    public void Oooo(@InterfaceC3525oOO0oO00 int i) {
        if (this.Oooo0OO != i) {
            this.Oooo0OO = i;
            this.Oooo = true;
            OooO0Oo(false);
        }
    }

    public void Oooo0(@InterfaceC5553yi int i) {
        this.Oooo0o = i;
        OooO0Oo(false);
    }

    public void Oooo000(@InterfaceC1485da View view) {
        this.OooOo00.removeView(view);
        if (OooOoo()) {
            return;
        }
        NavigationMenuView navigationMenuView = this.OooOOoo;
        navigationMenuView.setPadding(0, this.OoooO0O, 0, navigationMenuView.getPaddingBottom());
    }

    public void Oooo00O(boolean z) {
        if (this.OoooO00 != z) {
            this.OoooO00 = z;
            Ooooo0o();
        }
    }

    public void Oooo00o(@InterfaceC1485da C0179OooO0oo c0179OooO0oo) {
        this.OooOo.o000oOoO(c0179OooO0oo);
    }

    public void Oooo0O0(@InterfaceC5553yi int i) {
        this.Oooo0o0 = i;
        OooO0Oo(false);
    }

    public void Oooo0OO(int i) {
        this.OooOo0o = i;
    }

    public void Oooo0o(@InterfaceC0711Ka RippleDrawable rippleDrawable) {
        this.Oooo00O = rippleDrawable;
        OooO0Oo(false);
    }

    public void Oooo0o0(@InterfaceC0711Ka Drawable drawable) {
        this.Oooo000 = drawable;
        OooO0Oo(false);
    }

    public void Oooo0oO(int i) {
        this.Oooo00o = i;
        OooO0Oo(false);
    }

    public void Oooo0oo(int i) {
        this.Oooo0O0 = i;
        OooO0Oo(false);
    }

    public void OoooO(boolean z) {
        this.OooOoo = z;
        OooO0Oo(false);
    }

    public void OoooO0(int i) {
        this.OoooO0 = i;
        OooO0Oo(false);
    }

    public void OoooO00(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOooo = colorStateList;
        OooO0Oo(false);
    }

    public void OoooO0O(@InterfaceC5439ww int i) {
        this.OooOoo0 = i;
        OooO0Oo(false);
    }

    public void OoooOO0(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOooO = colorStateList;
        OooO0Oo(false);
    }

    public void OoooOOO(int i) {
        this.OoooOO0 = i;
        NavigationMenuView navigationMenuView = this.OooOOoo;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    public void OoooOOo(@InterfaceC0711Ka ColorStateList colorStateList) {
        this.OooOoOO = colorStateList;
        OooO0Oo(false);
    }

    public void OoooOo0(@InterfaceC5553yi int i) {
        this.Oooo0oo = i;
        OooO0Oo(false);
    }

    public void OoooOoO(@InterfaceC5553yi int i) {
        this.Oooo0oO = i;
        OooO0Oo(false);
    }

    public void OoooOoo(@InterfaceC5439ww int i) {
        this.OooOoO = i;
        OooO0Oo(false);
    }

    public void Ooooo00(boolean z) {
        OooO0OO oooO0OO = this.OooOo;
        if (oooO0OO != null) {
            oooO0OO.OoooOOO(z);
        }
    }

    public final void Ooooo0o() {
        int i = (OooOoo() || !this.OoooO00) ? 0 : this.OoooO0O;
        NavigationMenuView navigationMenuView = this.OooOOoo;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public int getId() {
        return this.OooOo0o;
    }

    public void o000oOoO(@InterfaceC5553yi int i) {
        this.Oooo0 = i;
        OooO0Oo(false);
    }
}
