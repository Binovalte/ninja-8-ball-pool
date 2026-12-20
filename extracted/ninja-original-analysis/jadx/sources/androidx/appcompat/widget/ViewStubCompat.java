package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public final class ViewStubCompat extends View {
    public int OooOOoo;
    public WeakReference<View> OooOo0;
    public int OooOo00;
    public LayoutInflater OooOo0O;
    public OooO00o OooOo0o;

    public interface OooO00o {
        void OooO00o(ViewStubCompat viewStubCompat, View view);
    }

    public ViewStubCompat(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public View OooO00o() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.OooOOoo == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.OooOo0O;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.OooOOoo, viewGroup, false);
        int i = this.OooOo00;
        if (i != -1) {
            viewInflate.setId(i);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.OooOo0 = new WeakReference<>(viewInflate);
        OooO00o oooO00o = this.OooOo0o;
        if (oooO00o != null) {
            oooO00o.OooO00o(this, viewInflate);
        }
        return viewInflate;
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@InterfaceC1485da Canvas canvas) {
    }

    public int getInflatedId() {
        return this.OooOo00;
    }

    public LayoutInflater getLayoutInflater() {
        return this.OooOo0O;
    }

    public int getLayoutResource() {
        return this.OooOOoo;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i) {
        this.OooOo00 = i;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.OooOo0O = layoutInflater;
    }

    public void setLayoutResource(int i) {
        this.OooOOoo = i;
    }

    public void setOnInflateListener(OooO00o oooO00o) {
        this.OooOo0o = oooO00o;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.OooOo0;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i);
            return;
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            OooO00o();
        }
    }

    public ViewStubCompat(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o0O0OOoo, i, 0);
        this.OooOo00 = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0O0Oo0O, -1);
        this.OooOOoo = typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0O0Oo0, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(C5554yj.OooOOO0.o0OooO0, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }
}
