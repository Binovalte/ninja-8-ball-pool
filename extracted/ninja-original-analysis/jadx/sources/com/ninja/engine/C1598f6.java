package com.ninja.engine;

import android.view.Menu;
import android.view.MenuItem;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class C1598f6 {

    /* JADX INFO: renamed from: com.ninja.engine.f6$OooO00o */
    public static final class OooO00o implements InterfaceC1367bq<MenuItem> {
        public final /* synthetic */ Menu OooO00o;

        public OooO00o(Menu menu) {
            this.OooO00o = menu;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        public Iterator<MenuItem> iterator() {
            return C1598f6.OooO(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.f6$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt$iterator$1\n+ 2 Menu.kt\nandroidx/core/view/MenuKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n87#2:96\n1#3:97\n*S KotlinDebug\n*F\n+ 1 Menu.kt\nandroidx/core/view/MenuKt$iterator$1\n*L\n78#1:96\n78#1:97\n*E\n"})
    public static final class OooO0O0 implements Iterator<MenuItem>, InterfaceC4856oooo0oO {
        public int OooOOoo;
        public final /* synthetic */ Menu OooOo00;

        public OooO0O0(Menu menu) {
            this.OooOo00 = menu;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public MenuItem next() {
            Menu menu = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            C1736hE c1736hE;
            Menu menu = this.OooOo00;
            int i = this.OooOOoo - 1;
            this.OooOOoo = i;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                menu.removeItem(item.getItemId());
                c1736hE = C1736hE.OooO00o;
            } else {
                c1736hE = null;
            }
            if (c1736hE == null) {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    @InterfaceC1993ka
    public static final Iterator<MenuItem> OooO(@InterfaceC1993ka Menu menu) {
        return new OooO0O0(menu);
    }

    public static final boolean OooO00o(@InterfaceC1993ka Menu menu, @InterfaceC1993ka MenuItem menuItem) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            if (C4897ooooo0.OooO0oO(menu.getItem(i), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void OooO0O0(@InterfaceC1993ka Menu menu, @InterfaceC1993ka InterfaceC4234oo0OO00<? super MenuItem, C1736hE> interfaceC4234oo0OO00) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            interfaceC4234oo0OO00.OooOoO(menu.getItem(i));
        }
    }

    public static final void OooO0OO(@InterfaceC1993ka Menu menu, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super MenuItem, C1736hE> interfaceC4244oo0OO0oo) {
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), menu.getItem(i));
        }
    }

    @InterfaceC1993ka
    public static final MenuItem OooO0Oo(@InterfaceC1993ka Menu menu, int i) {
        return menu.getItem(i);
    }

    public static final int OooO0o(@InterfaceC1993ka Menu menu) {
        return menu.size();
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<MenuItem> OooO0o0(@InterfaceC1993ka Menu menu) {
        return new OooO00o(menu);
    }

    public static final boolean OooO0oO(@InterfaceC1993ka Menu menu) {
        return menu.size() == 0;
    }

    public static final boolean OooO0oo(@InterfaceC1993ka Menu menu) {
        return menu.size() != 0;
    }

    public static final void OooOO0(@InterfaceC1993ka Menu menu, @InterfaceC1993ka MenuItem menuItem) {
        menu.removeItem(menuItem.getItemId());
    }

    public static final void OooOO0O(@InterfaceC1993ka Menu menu, int i) {
        C1736hE c1736hE;
        MenuItem item = menu.getItem(i);
        if (item != null) {
            menu.removeItem(item.getItemId());
            c1736hE = C1736hE.OooO00o;
        } else {
            c1736hE = null;
        }
        if (c1736hE == null) {
            throw new IndexOutOfBoundsException();
        }
    }
}
