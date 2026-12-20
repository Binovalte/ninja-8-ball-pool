package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class KG implements MG {
    public OooO00o OooO00o;

    public KG(Context context, ViewGroup viewGroup, View view) {
        this.OooO00o = new OooO00o(context, viewGroup, view, this);
    }

    public static KG OooO0o0(View view) {
        ViewGroup viewGroupOooOO0o = C5013qH.OooOO0o(view);
        if (viewGroupOooOO0o == null) {
            return null;
        }
        int childCount = viewGroupOooOO0o.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroupOooOO0o.getChildAt(i);
            if (childAt instanceof OooO00o) {
                return ((OooO00o) childAt).OooOo0O;
            }
        }
        return new C5075rG(viewGroupOooOO0o.getContext(), viewGroupOooOO0o, view);
    }

    @Override // com.ninja.engine.MG
    public void OooO00o(@InterfaceC1485da Drawable drawable) {
        this.OooO00o.OooO00o(drawable);
    }

    @Override // com.ninja.engine.MG
    public void OooO0O0(@InterfaceC1485da Drawable drawable) {
        this.OooO00o.OooO0oO(drawable);
    }

    @SuppressLint({"ViewConstructor", "PrivateApi"})
    public static class OooO00o extends ViewGroup {
        public static Method OooOo;
        public ViewGroup OooOOoo;
        public ArrayList<Drawable> OooOo0;
        public View OooOo00;
        public KG OooOo0O;
        public boolean OooOo0o;

        static {
            try {
                Class cls = Integer.TYPE;
                OooOo = ViewGroup.class.getDeclaredMethod("invalidateChildInParentFast", cls, cls, Rect.class);
            } catch (NoSuchMethodException unused) {
            }
        }

        public OooO00o(Context context, ViewGroup viewGroup, View view, KG kg) {
            super(context);
            this.OooOo0 = null;
            this.OooOOoo = viewGroup;
            this.OooOo00 = view;
            setRight(viewGroup.getWidth());
            setBottom(viewGroup.getHeight());
            viewGroup.addView(this);
            this.OooOo0O = kg;
        }

        public void OooO00o(Drawable drawable) {
            OooO0OO();
            if (this.OooOo0 == null) {
                this.OooOo0 = new ArrayList<>();
            }
            if (this.OooOo0.contains(drawable)) {
                return;
            }
            this.OooOo0.add(drawable);
            invalidate(drawable.getBounds());
            drawable.setCallback(this);
        }

        public void OooO0O0(View view) {
            OooO0OO();
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != this.OooOOoo && viewGroup.getParent() != null && C1864jG.o0000oo(viewGroup)) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    this.OooOOoo.getLocationOnScreen(iArr2);
                    C1864jG.o0000oO0(view, iArr[0] - iArr2[0]);
                    C1864jG.o0000oOO(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }

        public final void OooO0OO() {
            if (this.OooOo0o) {
                throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
            }
        }

        public final void OooO0Oo() {
            if (getChildCount() == 0) {
                ArrayList<Drawable> arrayList = this.OooOo0;
                if (arrayList == null || arrayList.size() == 0) {
                    this.OooOo0o = true;
                    this.OooOOoo.removeView(this);
                }
            }
        }

        @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
        public ViewParent OooO0o(int i, int i2, Rect rect) {
            if (this.OooOOoo == null || OooOo == null) {
                return null;
            }
            try {
                OooO0o0(new int[2]);
                OooOo.invoke(this.OooOOoo, Integer.valueOf(i), Integer.valueOf(i2), rect);
                return null;
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.printStackTrace();
                return null;
            }
        }

        public final void OooO0o0(int[] iArr) {
            int[] iArr2 = new int[2];
            int[] iArr3 = new int[2];
            this.OooOOoo.getLocationOnScreen(iArr2);
            this.OooOo00.getLocationOnScreen(iArr3);
            iArr[0] = iArr3[0] - iArr2[0];
            iArr[1] = iArr3[1] - iArr2[1];
        }

        public void OooO0oO(Drawable drawable) {
            ArrayList<Drawable> arrayList = this.OooOo0;
            if (arrayList != null) {
                arrayList.remove(drawable);
                invalidate(drawable.getBounds());
                drawable.setCallback(null);
                OooO0Oo();
            }
        }

        public void OooO0oo(View view) {
            super.removeView(view);
            OooO0Oo();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            this.OooOOoo.getLocationOnScreen(iArr);
            this.OooOo00.getLocationOnScreen(iArr2);
            canvas.translate(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
            canvas.clipRect(new Rect(0, 0, this.OooOo00.getWidth(), this.OooOo00.getHeight()));
            super.dispatchDraw(canvas);
            ArrayList<Drawable> arrayList = this.OooOo0;
            int size = arrayList == null ? 0 : arrayList.size();
            for (int i = 0; i < size; i++) {
                this.OooOo0.get(i).draw(canvas);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return false;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
            if (this.OooOOoo == null) {
                return null;
            }
            rect.offset(iArr[0], iArr[1]);
            if (this.OooOOoo == null) {
                invalidate(rect);
                return null;
            }
            iArr[0] = 0;
            iArr[1] = 0;
            int[] iArr2 = new int[2];
            OooO0o0(iArr2);
            rect.offset(iArr2[0], iArr2[1]);
            return super.invalidateChildInParent(iArr, rect);
        }

        @Override // android.view.View, android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@InterfaceC1485da Drawable drawable) {
            invalidate(drawable.getBounds());
        }

        @Override // android.view.View
        public boolean verifyDrawable(@InterfaceC1485da Drawable drawable) {
            ArrayList<Drawable> arrayList;
            return super.verifyDrawable(drawable) || ((arrayList = this.OooOo0) != null && arrayList.contains(drawable));
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        }
    }
}
