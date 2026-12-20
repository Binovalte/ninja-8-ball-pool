package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class FitWindowsLinearLayout extends LinearLayout implements OooO0OO {
    public OooO0OO.OooO00o OooOOoo;

    public FitWindowsLinearLayout(@InterfaceC1485da Context context) {
        super(context);
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        OooO0OO.OooO00o oooO00o = this.OooOOoo;
        if (oooO00o != null) {
            oooO00o.OooO00o(rect);
        }
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.OooO0OO
    public void setOnFitSystemWindowsListener(OooO0OO.OooO00o oooO00o) {
        this.OooOOoo = oooO00o;
    }

    public FitWindowsLinearLayout(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
