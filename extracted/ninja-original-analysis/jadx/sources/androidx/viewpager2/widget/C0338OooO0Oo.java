package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.ninja.engine.InterfaceC0711Ka;
import java.util.Locale;

/* JADX INFO: renamed from: androidx.viewpager2.widget.OooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0338OooO0Oo extends ViewPager2.OooOO0 {
    public final LinearLayoutManager OooO00o;
    public ViewPager2.OooOOO0 OooO0O0;

    public C0338OooO0Oo(LinearLayoutManager linearLayoutManager) {
        this.OooO00o = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
    public void OooO00o(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
    public void OooO0O0(int i, float f, int i2) {
        if (this.OooO0O0 == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.OooO00o.o000oOoO(); i3++) {
            View viewOoooOO0 = this.OooO00o.OoooOO0(i3);
            if (viewOoooOO0 == null) {
                throw new IllegalStateException(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.OooO00o.o000oOoO())));
            }
            this.OooO0O0.OooO00o(viewOoooOO0, (this.OooO00o.o0ooOoO(viewOoooOO0) - i) + f2);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
    public void OooO0OO(int i) {
    }

    public ViewPager2.OooOOO0 OooO0Oo() {
        return this.OooO0O0;
    }

    public void OooO0o0(@InterfaceC0711Ka ViewPager2.OooOOO0 oooOOO0) {
        this.OooO0O0 = oooOOO0;
    }
}
