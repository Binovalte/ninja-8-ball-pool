package androidx.viewpager2.widget;

import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC5553yi;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO00o extends ViewPager2.OooOO0 {

    @InterfaceC1485da
    public final List<ViewPager2.OooOO0> OooO00o;

    public OooO00o(int i) {
        this.OooO00o = new ArrayList(i);
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
    public void OooO00o(int i) {
        try {
            Iterator<ViewPager2.OooOO0> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(i);
            }
        } catch (ConcurrentModificationException e) {
            OooO0o(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
    public void OooO0O0(int i, float f, @InterfaceC5553yi int i2) {
        try {
            Iterator<ViewPager2.OooOO0> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                it.next().OooO0O0(i, f, i2);
            }
        } catch (ConcurrentModificationException e) {
            OooO0o(e);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOO0
    public void OooO0OO(int i) {
        try {
            Iterator<ViewPager2.OooOO0> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                it.next().OooO0OO(i);
            }
        } catch (ConcurrentModificationException e) {
            OooO0o(e);
        }
    }

    public void OooO0Oo(ViewPager2.OooOO0 oooOO0) {
        this.OooO00o.add(oooOO0);
    }

    public final void OooO0o(ConcurrentModificationException concurrentModificationException) {
        throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", concurrentModificationException);
    }

    public void OooO0o0(ViewPager2.OooOO0 oooOO0) {
        this.OooO00o.remove(oooOO0);
    }
}
