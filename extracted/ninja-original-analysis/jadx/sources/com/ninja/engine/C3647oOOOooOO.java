package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.ninja.engine.oOOOooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3647oOOOooOO extends ListView {
    public static final int Oooo000 = -1;
    public static final int Oooo00O = -1;
    public final Rect OooOOoo;
    public int OooOo;
    public int OooOo0;
    public int OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public boolean OooOoO;
    public C3648OooO0Oo OooOoO0;
    public boolean OooOoOO;
    public SG OooOoo;
    public boolean OooOoo0;
    public O0OOo0 OooOooO;
    public OooO0o OooOooo;

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOO$OooO00o */
    @InterfaceC1300am(21)
    public static class OooO00o {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(View view, float f, float f2) {
            view.drawableHotspotChanged(f, f2);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOO$OooO0O0 */
    @InterfaceC1300am(30)
    public static class OooO0O0 {
        public static Method OooO00o;
        public static Method OooO0O0;
        public static Method OooO0OO;
        public static boolean OooO0Oo;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                OooO00o = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                OooO0O0 = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                OooO0OO = declaredMethod3;
                declaredMethod3.setAccessible(true);
                OooO0Oo = true;
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            }
        }

        public static boolean OooO00o() {
            return OooO0Oo;
        }

        @SuppressLint({"BanUncheckedReflection"})
        public static void OooO0O0(C3647oOOOooOO c3647oOOOooOO, int i, View view) {
            try {
                OooO00o.invoke(c3647oOOOooOO, Integer.valueOf(i), view, Boolean.FALSE, -1, -1);
                OooO0O0.invoke(c3647oOOOooOO, Integer.valueOf(i));
                OooO0OO.invoke(c3647oOOOooOO, Integer.valueOf(i));
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOO$OooO0OO */
    @InterfaceC1300am(33)
    public static class OooO0OO {
        @InterfaceC3578oOOO0o0
        public static boolean OooO00o(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(AbsListView absListView, boolean z) {
            absListView.setSelectedChildViewEnabled(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOO$OooO0Oo, reason: case insensitive filesystem */
    public static class C3648OooO0Oo extends C3631oOOOoOo {
        public boolean OooOo00;

        public C3648OooO0Oo(Drawable drawable) {
            super(drawable);
            this.OooOo00 = true;
        }

        public void OooO0OO(boolean z) {
            this.OooOo00 = z;
        }

        @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
        public void draw(@InterfaceC1485da Canvas canvas) {
            if (this.OooOo00) {
                super.draw(canvas);
            }
        }

        @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
        public void setHotspot(float f, float f2) {
            if (this.OooOo00) {
                super.setHotspot(f, f2);
            }
        }

        @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i, int i2, int i3, int i4) {
            if (this.OooOo00) {
                super.setHotspotBounds(i, i2, i3, i4);
            }
        }

        @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.OooOo00) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // com.ninja.engine.C3631oOOOoOo, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z, boolean z2) {
            if (this.OooOo00) {
                return super.setVisible(z, z2);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOO$OooO0o */
    public class OooO0o implements Runnable {
        public OooO0o() {
        }

        public void OooO00o() {
            C3647oOOOooOO c3647oOOOooOO = C3647oOOOooOO.this;
            c3647oOOOooOO.OooOooo = null;
            c3647oOOOooOO.removeCallbacks(this);
        }

        public void OooO0O0() {
            C3647oOOOooOO.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C3647oOOOooOO c3647oOOOooOO = C3647oOOOooOO.this;
            c3647oOOOooOO.OooOooo = null;
            c3647oOOOooOO.drawableStateChanged();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOOOooOO$OooO0o0, reason: case insensitive filesystem */
    public static class C3649OooO0o0 {
        public static final Field OooO00o;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                e.printStackTrace();
            }
            OooO00o = declaredField;
        }

        public static boolean OooO00o(AbsListView absListView) {
            Field field = OooO00o;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                return false;
            }
        }

        public static void OooO0O0(AbsListView absListView, boolean z) {
            Field field = OooO00o;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z));
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public C3647oOOOooOO(@InterfaceC1485da Context context, boolean z) {
        super(context, null, C5554yj.OooO0O0.o000OoO);
        this.OooOOoo = new Rect();
        this.OooOo00 = 0;
        this.OooOo0 = 0;
        this.OooOo0O = 0;
        this.OooOo0o = 0;
        this.OooOoOO = z;
        setCacheColorHint(0);
    }

    public final void OooO(int i, View view, float f, float f2) {
        OooO0oo(i, view);
        Drawable selector = getSelector();
        if (selector == null || i == -1) {
            return;
        }
        C3603oOOOOoO.OooOO0O(selector, f, f2);
    }

    public final void OooO00o() {
        this.OooOoo0 = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.OooOo - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        SG sg = this.OooOoo;
        if (sg != null) {
            sg.OooO0Oo();
            this.OooOoo = null;
        }
    }

    public final void OooO0O0(View view, int i) {
        performItemClick(view, i, getItemIdAtPosition(i));
    }

    public final void OooO0OO(Canvas canvas) {
        Drawable selector;
        if (this.OooOOoo.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.OooOOoo);
        selector.draw(canvas);
    }

    public int OooO0Oo(int i, boolean z) {
        int iMin;
        ListAdapter adapter = getAdapter();
        if (adapter != null && !isInTouchMode()) {
            int count = adapter.getCount();
            if (!getAdapter().areAllItemsEnabled()) {
                if (z) {
                    iMin = Math.max(0, i);
                    while (iMin < count && !adapter.isEnabled(iMin)) {
                        iMin++;
                    }
                } else {
                    iMin = Math.min(i, count - 1);
                    while (iMin >= 0 && !adapter.isEnabled(iMin)) {
                        iMin--;
                    }
                }
                if (iMin < 0 || iMin >= count) {
                    return -1;
                }
                return iMin;
            }
            if (i >= 0 && i < count) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0011  */
    public boolean OooO0o(MotionEvent motionEvent, int i) {
        boolean z;
        boolean z2;
        O0OOo0 o0OOo0;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            z = false;
        } else {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    z2 = false;
                    z = true;
                } else {
                    z2 = false;
                    z = false;
                }
                if (z || z2) {
                    OooO00o();
                }
                if (z) {
                    if (this.OooOooO == null) {
                        this.OooOooO = new O0OOo0(this);
                    }
                    this.OooOooO.OooOOOO(true);
                    this.OooOooO.onTouch(this, motionEvent);
                } else {
                    o0OOo0 = this.OooOooO;
                    if (o0OOo0 != null) {
                        o0OOo0.OooOOOO(false);
                    }
                }
                return z;
            }
            z = true;
        }
        int iFindPointerIndex = motionEvent.findPointerIndex(i);
        if (iFindPointerIndex < 0) {
            z2 = false;
            z = false;
        } else {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iPointToPosition = pointToPosition(x, y);
            if (iPointToPosition == -1) {
                z2 = true;
            } else {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                OooOO0(childAt, iPointToPosition, x, y);
                if (actionMasked == 1) {
                    OooO0O0(childAt, iPointToPosition);
                }
                z2 = false;
                z = true;
            }
        }
        if (z) {
            OooO00o();
        } else {
            OooO00o();
        }
        if (z) {
            if (this.OooOooO == null) {
                this.OooOooO = new O0OOo0(this);
            }
            this.OooOooO.OooOOOO(true);
            this.OooOooO.onTouch(this, motionEvent);
        } else {
            o0OOo0 = this.OooOooO;
            if (o0OOo0 != null) {
                o0OOo0.OooOOOO(false);
            }
        }
        return z;
    }

    public int OooO0o0(int i, int i2, int i3, int i4, int i5) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (adapter == null) {
            return measuredHeight;
        }
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        while (i6 < count) {
            int itemViewType = adapter.getItemViewType(i6);
            if (itemViewType != i7) {
                view = null;
                i7 = itemViewType;
            }
            view = adapter.getView(i6, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i9 = layoutParams.height;
            view.measure(i, i9 > 0 ? View.MeasureSpec.makeMeasureSpec(i9, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i6 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i4) {
                return (i5 < 0 || i6 <= i5 || i8 <= 0 || measuredHeight == i4) ? i4 : i8;
            }
            if (i5 >= 0 && i6 >= i5) {
                i8 = measuredHeight;
            }
            i6++;
        }
        return measuredHeight;
    }

    public final void OooO0oO(int i, View view) {
        Rect rect = this.OooOOoo;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.OooOo00;
        rect.top -= this.OooOo0;
        rect.right += this.OooOo0O;
        rect.bottom += this.OooOo0o;
        boolean zOooOO0o = OooOO0o();
        if (view.isEnabled() != zOooOO0o) {
            OooOOO0(!zOooOO0o);
            if (i != -1) {
                refreshDrawableState();
            }
        }
    }

    public final void OooO0oo(int i, View view) {
        Drawable selector = getSelector();
        boolean z = (selector == null || i == -1) ? false : true;
        if (z) {
            selector.setVisible(false, false);
        }
        OooO0oO(i, view);
        if (z) {
            Rect rect = this.OooOOoo;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            C3603oOOOOoO.OooOO0O(selector, fExactCenterX, fExactCenterY);
        }
    }

    public final void OooOO0(View view, int i, float f, float f2) {
        View childAt;
        this.OooOoo0 = true;
        OooO00o.OooO00o(this, f, f2);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i2 = this.OooOo;
        if (i2 != -1 && (childAt = getChildAt(i2 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.OooOo = i;
        OooO00o.OooO00o(view, f - view.getLeft(), f2 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        OooO(i, view, f, f2);
        OooOO0O(false);
        refreshDrawableState();
    }

    public final void OooOO0O(boolean z) {
        C3648OooO0Oo c3648OooO0Oo = this.OooOoO0;
        if (c3648OooO0Oo != null) {
            c3648OooO0Oo.OooO0OO(z);
        }
    }

    public final boolean OooOO0o() {
        return Build.VERSION.SDK_INT >= 33 ? OooO0OO.OooO00o(this) : C3649OooO0o0.OooO00o(this);
    }

    public final boolean OooOOO() {
        return this.OooOoo0;
    }

    public final void OooOOO0(boolean z) {
        if (Build.VERSION.SDK_INT >= 33) {
            OooO0OO.OooO0O0(this, z);
        } else {
            C3649OooO0o0.OooO0O0(this, z);
        }
    }

    public final void OooOOOO() {
        Drawable selector = getSelector();
        if (selector != null && OooOOO() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        OooO0OO(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.OooOooo != null) {
            return;
        }
        super.drawableStateChanged();
        OooOO0O(true);
        OooOOOO();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.OooOoOO || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.OooOoOO || super.hasWindowFocus();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.OooOoOO || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.OooOoOO && this.OooOoO) || super.isInTouchMode();
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.OooOooo = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(@InterfaceC1485da MotionEvent motionEvent) {
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.OooOooo == null) {
            OooO0o oooO0o = new OooO0o();
            this.OooOooo = oooO0o;
            oooO0o.OooO0O0();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked == 9 || actionMasked == 7) {
            int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
            if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
                View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
                if (childAt.isEnabled()) {
                    requestFocus();
                    if (i < 30 || !OooO0O0.OooO00o()) {
                        setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                    } else {
                        OooO0O0.OooO0O0(this, iPointToPosition, childAt);
                    }
                }
                OooOOOO();
            }
        } else {
            setSelection(-1);
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.OooOo = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        OooO0o oooO0o = this.OooOooo;
        if (oooO0o != null) {
            oooO0o.OooO00o();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z) {
        this.OooOoO = z;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        C3648OooO0Oo c3648OooO0Oo = drawable != null ? new C3648OooO0Oo(drawable) : null;
        this.OooOoO0 = c3648OooO0Oo;
        super.setSelector(c3648OooO0Oo);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.OooOo00 = rect.left;
        this.OooOo0 = rect.top;
        this.OooOo0O = rect.right;
        this.OooOo0o = rect.bottom;
    }
}
