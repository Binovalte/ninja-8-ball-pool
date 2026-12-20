package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.C1827ih;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC5553yi;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0OO implements ViewPager2.OooOOO0 {
    public final int OooO00o;

    public OooO0OO(@InterfaceC5553yi int i) {
        C1827ih.OooOO0(i, "Margin must be non-negative");
        this.OooO00o = i;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OooOOO0
    public void OooO00o(@InterfaceC1485da View view, float f) {
        ViewPager2 viewPager2OooO0O0 = OooO0O0(view);
        float f2 = this.OooO00o * f;
        if (viewPager2OooO0O0.getOrientation() != 0) {
            view.setTranslationY(f2);
            return;
        }
        if (viewPager2OooO0O0.OooOO0O()) {
            f2 = -f2;
        }
        view.setTranslationX(f2);
    }

    public final ViewPager2 OooO0O0(@InterfaceC1485da View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
    }
}
