package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import com.ninja.engine.AbstractC2289o000OO00;
import com.ninja.engine.C2179nG;
import com.ninja.engine.C3284oO0O0oO;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.Ow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C0177OooO0o0 implements Ow {
    public static final int[] Oooo = {1, 4, 5, 3, 2, 0};
    public static final String Oooo0o = "android:menu:presenters";
    public static final String Oooo0o0 = "MenuBuilder";
    public static final String Oooo0oO = "android:menu:actionviewstates";
    public static final String Oooo0oo = "android:menu:expandedactionview";
    public final Context OooOO0o;
    public boolean OooOOO;
    public final Resources OooOOO0;
    public boolean OooOOOO;
    public OooO00o OooOOOo;
    public ContextMenu.ContextMenuInfo OooOo;
    public Drawable OooOoO;
    public CharSequence OooOoO0;
    public View OooOoOO;
    public C0179OooO0oo Oooo0;
    public boolean Oooo0OO;
    public int OooOo0o = 0;
    public boolean OooOoo0 = false;
    public boolean OooOoo = false;
    public boolean OooOooO = false;
    public boolean OooOooo = false;
    public boolean Oooo000 = false;
    public ArrayList<C0179OooO0oo> Oooo00O = new ArrayList<>();
    public CopyOnWriteArrayList<WeakReference<OooOO0>> Oooo00o = new CopyOnWriteArrayList<>();
    public boolean Oooo0O0 = false;
    public ArrayList<C0179OooO0oo> OooOOo0 = new ArrayList<>();
    public ArrayList<C0179OooO0oo> OooOOo = new ArrayList<>();
    public boolean OooOOoo = true;
    public ArrayList<C0179OooO0oo> OooOo00 = new ArrayList<>();
    public ArrayList<C0179OooO0oo> OooOo0 = new ArrayList<>();
    public boolean OooOo0O = true;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0o0$OooO00o */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooO00o {
        boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem);

        void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0);
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.OooO0o0$OooO0O0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public interface OooO0O0 {
        boolean OooO00o(C0179OooO0oo c0179OooO0oo);
    }

    public C0177OooO0o0(Context context) {
        this.OooOO0o = context;
        this.OooOOO0 = context.getResources();
        ooOO(true);
    }

    public static int OooOOo0(ArrayList<C0179OooO0oo> arrayList, int i) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).OooO() <= i) {
                return size + 1;
            }
        }
        return 0;
    }

    public static int OooOooo(int i) {
        int i2 = ((-65536) & i) >> 16;
        if (i2 >= 0) {
            int[] iArr = Oooo;
            if (i2 < iArr.length) {
                return (i & 65535) | (iArr[i2] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    public boolean OooO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
        OooO00o oooO00o = this.OooOOOo;
        return oooO00o != null && oooO00o.OooO00o(c0177OooO0o0, menuItem);
    }

    public MenuItem OooO00o(int i, int i2, int i3, CharSequence charSequence) {
        int iOooOooo = OooOooo(i3);
        C0179OooO0oo c0179OooO0ooOooO0oo = OooO0oo(i, i2, i3, iOooOooo, charSequence, this.OooOo0o);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.OooOo;
        if (contextMenuInfo != null) {
            c0179OooO0ooOooO0oo.OooOoO0(contextMenuInfo);
        }
        ArrayList<C0179OooO0oo> arrayList = this.OooOOo0;
        arrayList.add(OooOOo0(arrayList, iOooOooo), c0179OooO0ooOooO0oo);
        Oooo0oo(true);
        return c0179OooO0ooOooO0oo;
    }

    public void OooO0O0(OooOO0 oooOO0) {
        OooO0OO(oooOO0, this.OooOO0o);
    }

    public void OooO0OO(OooOO0 oooOO0, Context context) {
        this.Oooo00o.add(new WeakReference<>(oooOO0));
        oooOO0.OooO(context, this);
        this.OooOo0O = true;
    }

    public void OooO0Oo() {
        OooO00o oooO00o = this.OooOOOo;
        if (oooO00o != null) {
            oooO00o.OooO0O0(this);
        }
    }

    public final void OooO0o(boolean z) {
        if (this.Oooo000) {
            return;
        }
        this.Oooo000 = true;
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO0 = weakReference.get();
            if (oooOO0 == null) {
                this.Oooo00o.remove(weakReference);
            } else {
                oooOO0.OooO0O0(this, z);
            }
        }
        this.Oooo000 = false;
    }

    public void OooO0o0() {
        this.OooOoo0 = true;
        clear();
        clearHeader();
        this.Oooo00o.clear();
        this.OooOoo0 = false;
        this.OooOoo = false;
        this.OooOooO = false;
        Oooo0oo(true);
    }

    public boolean OooO0oO(C0179OooO0oo c0179OooO0oo) {
        boolean zOooO0o = false;
        if (!this.Oooo00o.isEmpty() && this.Oooo0 == c0179OooO0oo) {
            o00Oo0();
            for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
                OooOO0 oooOO0 = weakReference.get();
                if (oooOO0 != null) {
                    zOooO0o = oooOO0.OooO0o(this, c0179OooO0oo);
                    if (zOooO0o) {
                        break;
                    }
                } else {
                    this.Oooo00o.remove(weakReference);
                }
            }
            o00O0O();
            if (zOooO0o) {
                this.Oooo0 = null;
            }
        }
        return zOooO0o;
    }

    public final C0179OooO0oo OooO0oo(int i, int i2, int i3, int i4, CharSequence charSequence, int i5) {
        return new C0179OooO0oo(this, i, i2, i3, i4, charSequence, i5);
    }

    public final void OooOO0(boolean z) {
        if (this.Oooo00o.isEmpty()) {
            return;
        }
        o00Oo0();
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO0 = weakReference.get();
            if (oooOO0 == null) {
                this.Oooo00o.remove(weakReference);
            } else {
                oooOO0.OooO0Oo(z);
            }
        }
        o00O0O();
    }

    public final void OooOO0O(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(Oooo0o);
        if (sparseParcelableArray == null || this.Oooo00o.isEmpty()) {
            return;
        }
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO0 = weakReference.get();
            if (oooOO0 == null) {
                this.Oooo00o.remove(weakReference);
            } else {
                int id = oooOO0.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    oooOO0.OooOO0(parcelable);
                }
            }
        }
    }

    public final void OooOO0o(Bundle bundle) {
        Parcelable parcelableOooOOO;
        if (this.Oooo00o.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO0 = weakReference.get();
            if (oooOO0 == null) {
                this.Oooo00o.remove(weakReference);
            } else {
                int id = oooOO0.getId();
                if (id > 0 && (parcelableOooOOO = oooOO0.OooOOO()) != null) {
                    sparseArray.put(id, parcelableOooOOO);
                }
            }
        }
        bundle.putSparseParcelableArray(Oooo0o, sparseArray);
    }

    public boolean OooOOO(C0179OooO0oo c0179OooO0oo) {
        boolean zOooO0oO = false;
        if (this.Oooo00o.isEmpty()) {
            return false;
        }
        o00Oo0();
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO0 = weakReference.get();
            if (oooOO0 != null) {
                zOooO0oO = oooOO0.OooO0oO(this, c0179OooO0oo);
                if (zOooO0oO) {
                    break;
                }
            } else {
                this.Oooo00o.remove(weakReference);
            }
        }
        o00O0O();
        if (zOooO0oO) {
            this.Oooo0 = c0179OooO0oo;
        }
        return zOooO0oO;
    }

    public final boolean OooOOO0(OooOOO0 oooOOO0, OooOO0 oooOO0) {
        if (this.Oooo00o.isEmpty()) {
            return false;
        }
        boolean zOooOO0o = oooOO0 != null ? oooOO0.OooOO0o(oooOOO0) : false;
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO1 = weakReference.get();
            if (oooOO1 == null) {
                this.Oooo00o.remove(weakReference);
            } else if (!zOooOO0o) {
                zOooOO0o = oooOO1.OooOO0o(oooOOO0);
            }
        }
        return zOooOO0o;
    }

    public int OooOOOO(int i) {
        return OooOOOo(i, 0);
    }

    public int OooOOOo(int i, int i2) {
        int size = size();
        if (i2 < 0) {
            i2 = 0;
        }
        while (i2 < size) {
            if (this.OooOOo0.get(i2).getGroupId() == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public int OooOOo(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.OooOOo0.get(i2).getItemId() == i) {
                return i2;
            }
        }
        return -1;
    }

    public C0179OooO0oo OooOOoo(int i, KeyEvent keyEvent) {
        ArrayList<C0179OooO0oo> arrayList = this.Oooo00O;
        arrayList.clear();
        OooOo00(arrayList, i, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zOooo0OO = Oooo0OO();
        for (int i2 = 0; i2 < size; i2++) {
            C0179OooO0oo c0179OooO0oo = arrayList.get(i2);
            char alphabeticShortcut = zOooo0OO ? c0179OooO0oo.getAlphabeticShortcut() : c0179OooO0oo.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (zOooo0OO && alphabeticShortcut == '\b' && i == 67))) {
                return c0179OooO0oo;
            }
        }
        return null;
    }

    public Context OooOo() {
        return this.OooOO0o;
    }

    public void OooOo0() {
        ArrayList<C0179OooO0oo> arrayListOooo00o = Oooo00o();
        if (this.OooOo0O) {
            boolean zOooO0o0 = false;
            for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
                OooOO0 oooOO0 = weakReference.get();
                if (oooOO0 == null) {
                    this.Oooo00o.remove(weakReference);
                } else {
                    zOooO0o0 |= oooOO0.OooO0o0();
                }
            }
            if (zOooO0o0) {
                this.OooOo00.clear();
                this.OooOo0.clear();
                int size = arrayListOooo00o.size();
                for (int i = 0; i < size; i++) {
                    C0179OooO0oo c0179OooO0oo = arrayListOooo00o.get(i);
                    (c0179OooO0oo.OooOOOO() ? this.OooOo00 : this.OooOo0).add(c0179OooO0oo);
                }
            } else {
                this.OooOo00.clear();
                this.OooOo0.clear();
                this.OooOo0.addAll(Oooo00o());
            }
            this.OooOo0O = false;
        }
    }

    public void OooOo00(List<C0179OooO0oo> list, int i, KeyEvent keyEvent) {
        boolean zOooo0OO = Oooo0OO();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i == 67) {
            int size = this.OooOOo0.size();
            for (int i2 = 0; i2 < size; i2++) {
                C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i2);
                if (c0179OooO0oo.hasSubMenu()) {
                    ((C0177OooO0o0) c0179OooO0oo.getSubMenu()).OooOo00(list, i, keyEvent);
                }
                char alphabeticShortcut = zOooo0OO ? c0179OooO0oo.getAlphabeticShortcut() : c0179OooO0oo.getNumericShortcut();
                if ((modifiers & Ow.OooO0o0) == ((zOooo0OO ? c0179OooO0oo.getAlphabeticModifiers() : c0179OooO0oo.getNumericModifiers()) & Ow.OooO0o0) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (zOooo0OO && alphabeticShortcut == '\b' && i == 67)) && c0179OooO0oo.isEnabled()) {
                        list.add(c0179OooO0oo);
                    }
                }
            }
        }
    }

    public ArrayList<C0179OooO0oo> OooOo0O() {
        OooOo0();
        return this.OooOo00;
    }

    public String OooOo0o() {
        return Oooo0oO;
    }

    public Drawable OooOoO() {
        return this.OooOoO;
    }

    public C0179OooO0oo OooOoO0() {
        return this.Oooo0;
    }

    public CharSequence OooOoOO() {
        return this.OooOoO0;
    }

    public ArrayList<C0179OooO0oo> OooOoo() {
        OooOo0();
        return this.OooOo0;
    }

    public View OooOoo0() {
        return this.OooOoOO;
    }

    public boolean OooOooO() {
        return this.OooOooo;
    }

    public boolean Oooo(MenuItem menuItem, int i) {
        return OoooO00(menuItem, null, i);
    }

    public boolean Oooo0() {
        return !this.OooOoo0;
    }

    public Resources Oooo000() {
        return this.OooOOO0;
    }

    public C0177OooO0o0 Oooo00O() {
        return this;
    }

    @InterfaceC1485da
    public ArrayList<C0179OooO0oo> Oooo00o() {
        if (!this.OooOOoo) {
            return this.OooOOo;
        }
        this.OooOOo.clear();
        int size = this.OooOOo0.size();
        for (int i = 0; i < size; i++) {
            C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i);
            if (c0179OooO0oo.isVisible()) {
                this.OooOOo.add(c0179OooO0oo);
            }
        }
        this.OooOOoo = false;
        this.OooOo0O = true;
        return this.OooOOo;
    }

    public boolean Oooo0O0() {
        return this.Oooo0O0;
    }

    public boolean Oooo0OO() {
        return this.OooOOO;
    }

    public void Oooo0o(C0179OooO0oo c0179OooO0oo) {
        this.OooOo0O = true;
        Oooo0oo(true);
    }

    public boolean Oooo0o0() {
        return this.OooOOOO;
    }

    public void Oooo0oO(C0179OooO0oo c0179OooO0oo) {
        this.OooOOoo = true;
        Oooo0oo(true);
    }

    public void Oooo0oo(boolean z) {
        if (this.OooOoo0) {
            this.OooOoo = true;
            if (z) {
                this.OooOooO = true;
                return;
            }
            return;
        }
        if (z) {
            this.OooOOoo = true;
            this.OooOo0O = true;
        }
        OooOO0(z);
    }

    public void OoooO(OooOO0 oooOO0) {
        for (WeakReference<OooOO0> weakReference : this.Oooo00o) {
            OooOO0 oooOO1 = weakReference.get();
            if (oooOO1 == null || oooOO1 == oooOO0) {
                this.Oooo00o.remove(weakReference);
            }
        }
    }

    public void OoooO0(int i) {
        OoooO0O(i, true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[PHI: r1
      0x002d: PHI (r1v4 boolean) = (r1v2 boolean), (r1v1 boolean), (r1v5 boolean) binds: [B:35:0x0068, B:23:0x003c, B:16:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    public boolean OoooO00(MenuItem menuItem, OooOO0 oooOO0, int i) {
        C0179OooO0oo c0179OooO0oo = (C0179OooO0oo) menuItem;
        if (c0179OooO0oo == null || !c0179OooO0oo.isEnabled()) {
            return false;
        }
        boolean zOooOOO = c0179OooO0oo.OooOOO();
        AbstractC2289o000OO00 abstractC2289o000OO00OooO00o = c0179OooO0oo.OooO00o();
        boolean z = abstractC2289o000OO00OooO00o != null && abstractC2289o000OO00OooO00o.OooO0O0();
        if (c0179OooO0oo.OooOOO0()) {
            zOooOOO |= c0179OooO0oo.expandActionView();
            if (zOooOOO) {
                OooO0o(true);
            }
        } else if (c0179OooO0oo.hasSubMenu() || z) {
            if ((i & 4) == 0) {
                OooO0o(false);
            }
            if (!c0179OooO0oo.hasSubMenu()) {
                c0179OooO0oo.OooOoOO(new OooOOO0(OooOo(), this, c0179OooO0oo));
            }
            OooOOO0 oooOOO0 = (OooOOO0) c0179OooO0oo.getSubMenu();
            if (z) {
                abstractC2289o000OO00OooO00o.OooO0oO(oooOOO0);
            }
            zOooOOO |= OooOOO0(oooOOO0, oooOO0);
            if (!zOooOOO) {
                OooO0o(true);
            }
        } else if ((i & 1) == 0) {
            OooO0o(true);
        }
        return zOooOOO;
    }

    public final void OoooO0O(int i, boolean z) {
        if (i < 0 || i >= this.OooOOo0.size()) {
            return;
        }
        this.OooOOo0.remove(i);
        if (z) {
            Oooo0oo(true);
        }
    }

    public void OoooOO0(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(OooOo0o());
        int size = size();
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((OooOOO0) item.getSubMenu()).OoooOO0(bundle);
            }
        }
        int i2 = bundle.getInt(Oooo0oo);
        if (i2 <= 0 || (menuItemFindItem = findItem(i2)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public void OoooOOO(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i = 0; i < size; i++) {
            MenuItem item = getItem(i);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(Oooo0oo, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((OooOOO0) item.getSubMenu()).OoooOOO(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(OooOo0o(), sparseArray);
        }
    }

    public void OoooOOo(Bundle bundle) {
        OooOO0o(bundle);
    }

    public void OoooOo0(OooO00o oooO00o) {
        this.OooOOOo = oooO00o;
    }

    public void OoooOoO(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.OooOo = contextMenuInfo;
    }

    public C0177OooO0o0 OoooOoo(int i) {
        this.OooOo0o = i;
        return this;
    }

    public void Ooooo00(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.OooOOo0.size();
        o00Oo0();
        for (int i = 0; i < size; i++) {
            C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i);
            if (c0179OooO0oo.getGroupId() == groupId && c0179OooO0oo.OooOOOo() && c0179OooO0oo.isCheckable()) {
                c0179OooO0oo.OooOo0O(c0179OooO0oo == menuItem);
            }
        }
        o00O0O();
    }

    public C0177OooO0o0 Ooooo0o(int i) {
        OooooOO(0, null, i, null, null);
        return this;
    }

    public C0177OooO0o0 OooooO0(Drawable drawable) {
        OooooOO(0, null, 0, drawable, null);
        return this;
    }

    public final void OooooOO(int i, CharSequence charSequence, int i2, Drawable drawable, View view) {
        Resources resourcesOooo000 = Oooo000();
        if (view != null) {
            this.OooOoOO = view;
            this.OooOoO0 = null;
            this.OooOoO = null;
        } else {
            if (i > 0) {
                this.OooOoO0 = resourcesOooo000.getText(i);
            } else if (charSequence != null) {
                this.OooOoO0 = charSequence;
            }
            if (i2 > 0) {
                this.OooOoO = C3284oO0O0oO.OooOO0o(OooOo(), i2);
            } else if (drawable != null) {
                this.OooOoO = drawable;
            }
            this.OooOoOO = null;
        }
        Oooo0oo(false);
    }

    public C0177OooO0o0 OooooOo(int i) {
        OooooOO(i, null, 0, null, null);
        return this;
    }

    public C0177OooO0o0 Oooooo(View view) {
        OooooOO(0, null, 0, null, view);
        return this;
    }

    public C0177OooO0o0 Oooooo0(CharSequence charSequence) {
        OooooOO(0, charSequence, 0, null, null);
        return this;
    }

    public void OoooooO(boolean z) {
        this.OooOooo = z;
    }

    public void Ooooooo(boolean z) {
        this.Oooo0OO = z;
    }

    @Override // android.view.Menu
    public MenuItem add(int i) {
        return OooO00o(0, 0, 0, this.OooOOO0.getString(i));
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i, int i2, int i3, ComponentName componentName, Intent[] intentArr, Intent intent, int i4, MenuItem[] menuItemArr) {
        int i5;
        PackageManager packageManager = this.OooOO0o.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i4 & 1) == 0) {
            removeGroup(i);
        }
        for (int i6 = 0; i6 < size; i6++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i6);
            int i7 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i7 < 0 ? intent : intentArr[i7]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i, i2, i3, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i5 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i5] = intent3;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i) {
        return addSubMenu(0, 0, 0, this.OooOOO0.getString(i));
    }

    @Override // android.view.Menu
    public void clear() {
        C0179OooO0oo c0179OooO0oo = this.Oooo0;
        if (c0179OooO0oo != null) {
            OooO0oO(c0179OooO0oo);
        }
        this.OooOOo0.clear();
        Oooo0oo(true);
    }

    public void clearHeader() {
        this.OooOoO = null;
        this.OooOoO0 = null;
        this.OooOoOO = null;
        Oooo0oo(false);
    }

    @Override // android.view.Menu
    public void close() {
        OooO0o(true);
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i2);
            if (c0179OooO0oo.getItemId() == i) {
                return c0179OooO0oo;
            }
            if (c0179OooO0oo.hasSubMenu() && (menuItemFindItem = c0179OooO0oo.getSubMenu().findItem(i)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i) {
        return this.OooOOo0.get(i);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.Oooo0OO) {
            return true;
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.OooOOo0.get(i).isVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i, KeyEvent keyEvent) {
        return OooOOoo(i, keyEvent) != null;
    }

    public void o000oOoO(Bundle bundle) {
        OooOO0O(bundle);
    }

    public void o00O0O() {
        this.OooOoo0 = false;
        if (this.OooOoo) {
            this.OooOoo = false;
            Oooo0oo(this.OooOooO);
        }
    }

    public void o00Oo0() {
        if (this.OooOoo0) {
            return;
        }
        this.OooOoo0 = true;
        this.OooOoo = false;
        this.OooOooO = false;
    }

    public void o0OoOo0(boolean z) {
        if (this.OooOOOO == z) {
            return;
        }
        ooOO(z);
        Oooo0oo(false);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final void ooOO(boolean z) {
        boolean z2;
        if (z) {
            z2 = this.OooOOO0.getConfiguration().keyboard != 1 && C2179nG.OooOOO(ViewConfiguration.get(this.OooOO0o), this.OooOO0o);
        }
        this.OooOOOO = z2;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i, int i2) {
        return Oooo(findItem(i), i2);
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i, KeyEvent keyEvent, int i2) {
        C0179OooO0oo c0179OooO0ooOooOOoo = OooOOoo(i, keyEvent);
        boolean zOooo = c0179OooO0ooOooOOoo != null ? Oooo(c0179OooO0ooOooOOoo, i2) : false;
        if ((i2 & 2) != 0) {
            OooO0o(true);
        }
        return zOooo;
    }

    @Override // android.view.Menu
    public void removeGroup(int i) {
        int iOooOOOO = OooOOOO(i);
        if (iOooOOOO >= 0) {
            int size = this.OooOOo0.size() - iOooOOOO;
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                if (i2 >= size || this.OooOOo0.get(iOooOOOO).getGroupId() != i) {
                    break;
                }
                OoooO0O(iOooOOOO, false);
                i2 = i3;
            }
            Oooo0oo(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i) {
        OoooO0O(OooOOo(i), true);
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i, boolean z, boolean z2) {
        int size = this.OooOOo0.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i2);
            if (c0179OooO0oo.getGroupId() == i) {
                c0179OooO0oo.OooOo0o(z2);
                c0179OooO0oo.setCheckable(z);
            }
        }
    }

    @Override // com.ninja.engine.Ow, android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.Oooo0O0 = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i, boolean z) {
        int size = this.OooOOo0.size();
        for (int i2 = 0; i2 < size; i2++) {
            C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i2);
            if (c0179OooO0oo.getGroupId() == i) {
                c0179OooO0oo.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i, boolean z) {
        int size = this.OooOOo0.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            C0179OooO0oo c0179OooO0oo = this.OooOOo0.get(i2);
            if (c0179OooO0oo.getGroupId() == i && c0179OooO0oo.OooOoo0(z)) {
                z2 = true;
            }
        }
        if (z2) {
            Oooo0oo(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.OooOOO = z;
        Oooo0oo(false);
    }

    @Override // android.view.Menu
    public int size() {
        return this.OooOOo0.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, int i4) {
        return OooO00o(i, i2, i3, this.OooOOO0.getString(i4));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, int i4) {
        return addSubMenu(i, i2, i3, this.OooOOO0.getString(i4));
    }

    @Override // android.view.Menu
    public MenuItem add(int i, int i2, int i3, CharSequence charSequence) {
        return OooO00o(i, i2, i3, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i, int i2, int i3, CharSequence charSequence) {
        C0179OooO0oo c0179OooO0oo = (C0179OooO0oo) OooO00o(i, i2, i3, charSequence);
        OooOOO0 oooOOO0 = new OooOOO0(this.OooOO0o, this, c0179OooO0oo);
        c0179OooO0oo.OooOoOO(oooOOO0);
        return oooOOO0;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return OooO00o(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }
}
