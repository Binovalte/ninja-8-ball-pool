package androidx.viewpager2.widget;

import android.view.View;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0O0 implements ViewPager2.OooOOO0 {
    public final List<ViewPager2.OooOOO0> OooO00o = new ArrayList();

    @Override // androidx.viewpager2.widget.ViewPager2.OooOOO0
    public void OooO00o(@InterfaceC1485da View view, float f) {
        Iterator<ViewPager2.OooOOO0> it = this.OooO00o.iterator();
        while (it.hasNext()) {
            it.next().OooO00o(view, f);
        }
    }

    public void OooO0O0(@InterfaceC1485da ViewPager2.OooOOO0 oooOOO0) {
        this.OooO00o.add(oooOOO0);
    }

    public void OooO0OO(@InterfaceC1485da ViewPager2.OooOOO0 oooOOO0) {
        this.OooO00o.remove(oooOOO0);
    }
}
