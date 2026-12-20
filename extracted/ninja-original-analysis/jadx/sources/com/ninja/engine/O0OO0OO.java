package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class O0OO0OO implements InterfaceC1111Us {
    public static final String OoooOo0 = "ListPopupWindow";
    public static final boolean OoooOoO = false;
    public static final int OoooOoo = 250;
    public static Method Ooooo00 = null;
    public static Method Ooooo0o = null;
    public static Method OooooO0 = null;
    public static final int OooooOO = 0;
    public static final int OooooOo = 1;
    public static final int Oooooo = -2;
    public static final int Oooooo0 = -1;
    public static final int OoooooO = 0;
    public static final int Ooooooo = 1;
    public static final int o0OoOo0 = 2;
    public Context OooOOoo;
    public int OooOo;
    public C3647oOOOooOO OooOo0;
    public ListAdapter OooOo00;
    public int OooOo0O;
    public int OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public boolean OooOoOO;
    public boolean OooOoo;
    public boolean OooOoo0;
    public int OooOooO;
    public boolean OooOooo;
    public final OooO Oooo;
    public int Oooo0;
    public boolean Oooo000;
    public int Oooo00O;
    public View Oooo00o;
    public DataSetObserver Oooo0O0;
    public View Oooo0OO;
    public AdapterView.OnItemClickListener Oooo0o;
    public Drawable Oooo0o0;
    public AdapterView.OnItemSelectedListener Oooo0oO;
    public final OooOO0 Oooo0oo;
    public final Handler OoooO;
    public final OooO0o OoooO0;
    public final C0832OooO0oo OoooO00;
    public Runnable OoooO0O;
    public final Rect OoooOO0;
    public boolean OoooOOO;
    public PopupWindow OoooOOo;
    public Rect o000oOoO;

    public class OooO implements View.OnTouchListener {
        public OooO() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow;
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && (popupWindow = O0OO0OO.this.OoooOOo) != null && popupWindow.isShowing() && x >= 0 && x < O0OO0OO.this.OoooOOo.getWidth() && y >= 0 && y < O0OO0OO.this.OoooOOo.getHeight()) {
                O0OO0OO o0oo0oo = O0OO0OO.this;
                o0oo0oo.OoooO.postDelayed(o0oo0oo.Oooo0oo, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            O0OO0OO o0oo0oo2 = O0OO0OO.this;
            o0oo0oo2.OoooO.removeCallbacks(o0oo0oo2.Oooo0oo);
            return false;
        }
    }

    public class OooO00o extends AbstractViewOnTouchListenerC4183oo00oo0o {
        public OooO00o(View view) {
            super(view);
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public O0OO0OO OooO0O0() {
            return O0OO0OO.this;
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            View viewOooOo0O = O0OO0OO.this.OooOo0O();
            if (viewOooOo0O == null || viewOooOo0O.getWindowToken() == null) {
                return;
            }
            O0OO0OO.this.OooO00o();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO0OO$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(24)
    public static class C0829OooO0Oo {
        @InterfaceC3578oOOO0o0
        public static int OooO00o(PopupWindow popupWindow, View view, int i, boolean z) {
            return popupWindow.getMaxAvailableHeight(view, i, z);
        }
    }

    public class OooO0o implements Runnable {
        public OooO0o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            O0OO0OO.this.OooOOoo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO0OO$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(29)
    public static class C0830OooO0o0 {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(PopupWindow popupWindow, Rect rect) {
            popupWindow.setEpicenterBounds(rect);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0O0(PopupWindow popupWindow, boolean z) {
            popupWindow.setIsClippedToScreen(z);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO0OO$OooO0oO, reason: case insensitive filesystem */
    public class C0831OooO0oO extends DataSetObserver {
        public C0831OooO0oO() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (O0OO0OO.this.OooO0OO()) {
                O0OO0OO.this.OooO00o();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            O0OO0OO.this.dismiss();
        }
    }

    public class OooOO0 implements Runnable {
        public OooOO0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3647oOOOooOO c3647oOOOooOO = O0OO0OO.this.OooOo0;
            if (c3647oOOOooOO == null || !c3647oOOOooOO.isAttachedToWindow() || O0OO0OO.this.OooOo0.getCount() <= O0OO0OO.this.OooOo0.getChildCount()) {
                return;
            }
            int childCount = O0OO0OO.this.OooOo0.getChildCount();
            O0OO0OO o0oo0oo = O0OO0OO.this;
            if (childCount <= o0oo0oo.Oooo00O) {
                o0oo0oo.OoooOOo.setInputMethodMode(2);
                O0OO0OO.this.OooO00o();
            }
        }
    }

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                Ooooo00 = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
            }
            try {
                OooooO0 = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                Ooooo0o = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
            }
        }
    }

    public O0OO0OO(@InterfaceC1485da Context context) {
        this(context, null, C5554yj.OooO0O0.o000o0O);
    }

    public static boolean Oooo0(int i) {
        return i == 66 || i == 23;
    }

    @InterfaceC0711Ka
    public Drawable OooO() {
        return this.OoooOOo.getBackground();
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public void OooO00o() {
        int iOooOOo = OooOOo();
        boolean zOooo0OO = Oooo0OO();
        C0518Dg.OooO0Oo(this.OoooOOo, this.OooOoO);
        if (this.OoooOOo.isShowing()) {
            if (OooOo0O().isAttachedToWindow()) {
                int width = this.OooOo0o;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = OooOo0O().getWidth();
                }
                int i = this.OooOo0O;
                if (i == -1) {
                    if (!zOooo0OO) {
                        iOooOOo = -1;
                    }
                    if (zOooo0OO) {
                        this.OoooOOo.setWidth(this.OooOo0o == -1 ? -1 : 0);
                        this.OoooOOo.setHeight(0);
                    } else {
                        this.OoooOOo.setWidth(this.OooOo0o == -1 ? -1 : 0);
                        this.OoooOOo.setHeight(-1);
                    }
                } else if (i != -2) {
                    iOooOOo = i;
                }
                this.OoooOOo.setOutsideTouchable((this.Oooo000 || this.OooOooo) ? false : true);
                this.OoooOOo.update(OooOo0O(), this.OooOo, this.OooOoO0, width < 0 ? -1 : width, iOooOOo < 0 ? -1 : iOooOOo);
                return;
            }
            return;
        }
        int width2 = this.OooOo0o;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = OooOo0O().getWidth();
        }
        int i2 = this.OooOo0O;
        if (i2 == -1) {
            iOooOOo = -1;
        } else if (i2 != -2) {
            iOooOOo = i2;
        }
        this.OoooOOo.setWidth(width2);
        this.OoooOOo.setHeight(iOooOOo);
        OoooooO(true);
        this.OoooOOo.setOutsideTouchable((this.Oooo000 || this.OooOooo) ? false : true);
        this.OoooOOo.setTouchInterceptor(this.Oooo);
        if (this.OooOoo) {
            C0518Dg.OooO0OO(this.OoooOOo, this.OooOoo0);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = OooooO0;
            if (method != null) {
                try {
                    method.invoke(this.OoooOOo, this.o000oOoO);
                } catch (Exception unused) {
                }
            }
        } else {
            C0830OooO0o0.OooO00o(this.OoooOOo, this.o000oOoO);
        }
        C0518Dg.OooO0o0(this.OoooOOo, OooOo0O(), this.OooOo, this.OooOoO0, this.OooOooO);
        this.OooOo0.setSelection(-1);
        if (!this.OoooOOO || this.OooOo0.isInTouchMode()) {
            OooOOoo();
        }
        if (this.OoooOOO) {
            return;
        }
        this.OoooO.post(this.OoooO0);
    }

    public void OooO0O0(@InterfaceC0711Ka Drawable drawable) {
        this.OoooOOo.setBackgroundDrawable(drawable);
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public boolean OooO0OO() {
        return this.OoooOOo.isShowing();
    }

    public int OooO0Oo() {
        return this.OooOo;
    }

    public void OooO0o(int i) {
        this.OooOo = i;
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    @InterfaceC0711Ka
    public ListView OooOO0O() {
        return this.OooOo0;
    }

    public void OooOO0o(int i) {
        this.OooOoO0 = i;
        this.OooOoOO = true;
    }

    public int OooOOOO() {
        if (this.OooOoOO) {
            return this.OooOoO0;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0123 A[PHI: r1
      0x0123: PHI (r1v1 int) = (r1v0 int), (r1v6 int) binds: [B:45:0x0117, B:47:0x011b] A[DONT_GENERATE, DONT_INLINE]] */
    public final int OooOOo() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        int i3 = Integer.MIN_VALUE;
        if (this.OooOo0 == null) {
            Context context = this.OooOOoo;
            this.OoooO0O = new OooO0O0();
            C3647oOOOooOO c3647oOOOooOOOooOo0 = OooOo0(context, !this.OoooOOO);
            this.OooOo0 = c3647oOOOooOOOooOo0;
            Drawable drawable = this.Oooo0o0;
            if (drawable != null) {
                c3647oOOOooOOOooOo0.setSelector(drawable);
            }
            this.OooOo0.setAdapter(this.OooOo00);
            this.OooOo0.setOnItemClickListener(this.Oooo0o);
            this.OooOo0.setFocusable(true);
            this.OooOo0.setFocusableInTouchMode(true);
            this.OooOo0.setOnItemSelectedListener(new OooO0OO());
            this.OooOo0.setOnScrollListener(this.OoooO00);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.Oooo0oO;
            if (onItemSelectedListener != null) {
                this.OooOo0.setOnItemSelectedListener(onItemSelectedListener);
            }
            C3647oOOOooOO c3647oOOOooOO = this.OooOo0;
            View view2 = this.Oooo00o;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i4 = this.Oooo0;
                if (i4 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(c3647oOOOooOO, layoutParams);
                } else if (i4 != 1) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Invalid hint position ");
                    sb.append(this.Oooo0);
                } else {
                    linearLayout.addView(c3647oOOOooOO, layoutParams);
                    linearLayout.addView(view2);
                }
                int i5 = this.OooOo0o;
                if (i5 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i5 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i5, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = c3647oOOOooOO;
            }
            this.OoooOOo.setContentView(view);
        } else {
            View view3 = this.Oooo00o;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.OoooOOo.getBackground();
        if (background != null) {
            background.getPadding(this.OoooOO0);
            Rect rect = this.OoooOO0;
            int i6 = rect.top;
            i = rect.bottom + i6;
            if (!this.OooOoOO) {
                this.OooOoO0 = -i6;
            }
        } else {
            this.OoooOO0.setEmpty();
            i = 0;
        }
        int iOooOoOO = OooOoOO(OooOo0O(), this.OooOoO0, this.OoooOOo.getInputMethodMode() == 2);
        if (this.OooOooo || this.OooOo0O == -1) {
            return iOooOoOO + i;
        }
        int i7 = this.OooOo0o;
        if (i7 != -2) {
            i3 = 1073741824;
            if (i7 != -1) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i7, 1073741824);
            } else {
                int i8 = this.OooOOoo.getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = this.OoooOO0;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8 - (rect2.left + rect2.right), i3);
            }
        } else {
            int i9 = this.OooOOoo.getResources().getDisplayMetrics().widthPixels;
            Rect rect3 = this.OoooOO0;
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9 - (rect3.left + rect3.right), i3);
        }
        int iOooO0o0 = this.OooOo0.OooO0o0(iMakeMeasureSpec, 0, -1, iOooOoOO - measuredHeight, -1);
        if (iOooO0o0 > 0) {
            measuredHeight += i + this.OooOo0.getPaddingTop() + this.OooOo0.getPaddingBottom();
        }
        return iOooO0o0 + measuredHeight;
    }

    public void OooOOo0(@InterfaceC0711Ka ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.Oooo0O0;
        if (dataSetObserver == null) {
            this.Oooo0O0 = new C0831OooO0oO();
        } else {
            ListAdapter listAdapter2 = this.OooOo00;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.OooOo00 = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.Oooo0O0);
        }
        C3647oOOOooOO c3647oOOOooOO = this.OooOo0;
        if (c3647oOOOooOO != null) {
            c3647oOOOooOO.setAdapter(this.OooOo00);
        }
    }

    public void OooOOoo() {
        C3647oOOOooOO c3647oOOOooOO = this.OooOo0;
        if (c3647oOOOooOO != null) {
            c3647oOOOooOO.setListSelectionHidden(true);
            c3647oOOOooOO.requestLayout();
        }
    }

    @InterfaceC0711Ka
    public Rect OooOo() {
        if (this.o000oOoO != null) {
            return new Rect(this.o000oOoO);
        }
        return null;
    }

    @InterfaceC1485da
    public C3647oOOOooOO OooOo0(Context context, boolean z) {
        return new C3647oOOOooOO(context, z);
    }

    public View.OnTouchListener OooOo00(View view) {
        return new OooO00o(view);
    }

    @InterfaceC0711Ka
    public View OooOo0O() {
        return this.Oooo0OO;
    }

    @InterfaceC5439ww
    public int OooOo0o() {
        return this.OoooOOo.getAnimationStyle();
    }

    public int OooOoO() {
        return this.OoooOOo.getInputMethodMode();
    }

    public int OooOoO0() {
        return this.OooOo0O;
    }

    public final int OooOoOO(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT > 23) {
            return C0829OooO0Oo.OooO00o(this.OoooOOo, view, i, z);
        }
        Method method = Ooooo0o;
        if (method != null) {
            try {
                return ((Integer) method.invoke(this.OoooOOo, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
            } catch (Exception unused) {
            }
        }
        return this.OoooOOo.getMaxAvailableHeight(view, i);
    }

    @InterfaceC0711Ka
    public Object OooOoo() {
        if (OooO0OO()) {
            return this.OooOo0.getSelectedItem();
        }
        return null;
    }

    public int OooOoo0() {
        return this.Oooo0;
    }

    public long OooOooO() {
        if (OooO0OO()) {
            return this.OooOo0.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public int OooOooo() {
        if (OooO0OO()) {
            return this.OooOo0.getSelectedItemPosition();
        }
        return -1;
    }

    public boolean Oooo(int i) {
        if (!OooO0OO()) {
            return false;
        }
        if (this.Oooo0o == null) {
            return true;
        }
        C3647oOOOooOO c3647oOOOooOO = this.OooOo0;
        this.Oooo0o.onItemClick(c3647oOOOooOO, c3647oOOOooOO.getChildAt(i - c3647oOOOooOO.getFirstVisiblePosition()), i, c3647oOOOooOO.getAdapter().getItemId(i));
        return true;
    }

    @InterfaceC0711Ka
    public View Oooo000() {
        if (OooO0OO()) {
            return this.OooOo0.getSelectedView();
        }
        return null;
    }

    public int Oooo00O() {
        return this.OoooOOo.getSoftInputMode();
    }

    public int Oooo00o() {
        return this.OooOo0o;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo0O0() {
        return this.OooOooo;
    }

    public boolean Oooo0OO() {
        return this.OoooOOo.getInputMethodMode() == 2;
    }

    public boolean Oooo0o(int i, @InterfaceC1485da KeyEvent keyEvent) {
        int iOooO0Oo;
        int count;
        if (OooO0OO() && i != 62 && (this.OooOo0.getSelectedItemPosition() >= 0 || !Oooo0(i))) {
            int selectedItemPosition = this.OooOo0.getSelectedItemPosition();
            boolean z = !this.OoooOOo.isAboveAnchor();
            ListAdapter listAdapter = this.OooOo00;
            if (listAdapter != null) {
                boolean zAreAllItemsEnabled = listAdapter.areAllItemsEnabled();
                iOooO0Oo = zAreAllItemsEnabled ? 0 : this.OooOo0.OooO0Oo(0, true);
                count = zAreAllItemsEnabled ? listAdapter.getCount() - 1 : this.OooOo0.OooO0Oo(listAdapter.getCount() - 1, false);
            } else {
                iOooO0Oo = Integer.MAX_VALUE;
                count = Integer.MIN_VALUE;
            }
            if ((z && i == 19 && selectedItemPosition <= iOooO0Oo) || (!z && i == 20 && selectedItemPosition >= count)) {
                OooOOoo();
                this.OoooOOo.setInputMethodMode(1);
                OooO00o();
                return true;
            }
            this.OooOo0.setListSelectionHidden(false);
            if (this.OooOo0.onKeyDown(i, keyEvent)) {
                this.OoooOOo.setInputMethodMode(2);
                this.OooOo0.requestFocusFromTouch();
                OooO00o();
                if (i == 19 || i == 20 || i == 23 || i == 66) {
                    return true;
                }
            } else if (z && i == 20) {
                if (selectedItemPosition == count) {
                    return true;
                }
            } else if (!z && i == 19 && selectedItemPosition == iOooO0Oo) {
                return true;
            }
        }
        return false;
    }

    public boolean Oooo0o0() {
        return this.OoooOOO;
    }

    public boolean Oooo0oO(int i, @InterfaceC1485da KeyEvent keyEvent) {
        if (i != 4 || !OooO0OO()) {
            return false;
        }
        View view = this.Oooo0OO;
        if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
            KeyEvent.DispatcherState keyDispatcherState = view.getKeyDispatcherState();
            if (keyDispatcherState != null) {
                keyDispatcherState.startTracking(keyEvent, this);
            }
            return true;
        }
        if (keyEvent.getAction() != 1) {
            return false;
        }
        KeyEvent.DispatcherState keyDispatcherState2 = view.getKeyDispatcherState();
        if (keyDispatcherState2 != null) {
            keyDispatcherState2.handleUpEvent(keyEvent);
        }
        if (!keyEvent.isTracking() || keyEvent.isCanceled()) {
            return false;
        }
        dismiss();
        return true;
    }

    public boolean Oooo0oo(int i, @InterfaceC1485da KeyEvent keyEvent) {
        if (!OooO0OO() || this.OooOo0.getSelectedItemPosition() < 0) {
            return false;
        }
        boolean zOnKeyUp = this.OooOo0.onKeyUp(i, keyEvent);
        if (zOnKeyUp && Oooo0(i)) {
            dismiss();
        }
        return zOnKeyUp;
    }

    public void OoooO(@InterfaceC5439ww int i) {
        this.OoooOOo.setAnimationStyle(i);
    }

    public final void OoooO0() {
        View view = this.Oooo00o;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.Oooo00o);
            }
        }
    }

    public void OoooO00() {
        this.OoooO.post(this.OoooO0O);
    }

    public void OoooO0O(@InterfaceC0711Ka View view) {
        this.Oooo0OO = view;
    }

    public void OoooOO0(int i) {
        Drawable background = this.OoooOOo.getBackground();
        if (background == null) {
            o00Oo0(i);
            return;
        }
        background.getPadding(this.OoooOO0);
        Rect rect = this.OoooOO0;
        this.OooOo0o = rect.left + rect.right + i;
    }

    public void OoooOOO(int i) {
        this.OooOooO = i;
    }

    public void OoooOOo(@InterfaceC0711Ka Rect rect) {
        this.o000oOoO = rect != null ? new Rect(rect) : null;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooOo0(boolean z) {
        this.Oooo000 = z;
    }

    public void OoooOoO(int i) {
        if (i < 0 && -2 != i && -1 != i) {
            throw new IllegalArgumentException("Invalid height. Must be a positive value, MATCH_PARENT, or WRAP_CONTENT.");
        }
        this.OooOo0O = i;
    }

    public void OoooOoo(int i) {
        this.OoooOOo.setInputMethodMode(i);
    }

    public void Ooooo00(int i) {
        this.Oooo00O = i;
    }

    public void Ooooo0o(Drawable drawable) {
        this.Oooo0o0 = drawable;
    }

    public void OooooO0(boolean z) {
        this.OoooOOO = z;
        this.OoooOOo.setFocusable(z);
    }

    public void OooooOO(@InterfaceC0711Ka PopupWindow.OnDismissListener onDismissListener) {
        this.OoooOOo.setOnDismissListener(onDismissListener);
    }

    public void OooooOo(@InterfaceC0711Ka AdapterView.OnItemClickListener onItemClickListener) {
        this.Oooo0o = onItemClickListener;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void Oooooo(boolean z) {
        this.OooOoo = true;
        this.OooOoo0 = z;
    }

    public void Oooooo0(@InterfaceC0711Ka AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.Oooo0oO = onItemSelectedListener;
    }

    public final void OoooooO(boolean z) {
        if (Build.VERSION.SDK_INT > 28) {
            C0830OooO0o0.OooO0O0(this.OoooOOo, z);
            return;
        }
        Method method = Ooooo00;
        if (method != null) {
            try {
                method.invoke(this.OoooOOo, Boolean.valueOf(z));
            } catch (Exception unused) {
            }
        }
    }

    public void Ooooooo(int i) {
        this.Oooo0 = i;
    }

    @Override // com.ninja.engine.InterfaceC1111Us
    public void dismiss() {
        this.OoooOOo.dismiss();
        OoooO0();
        this.OoooOOo.setContentView(null);
        this.OooOo0 = null;
        this.OoooO.removeCallbacks(this.Oooo0oo);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o000oOoO(boolean z) {
        this.OooOooo = z;
    }

    public void o00O0O(int i) {
        this.OoooOOo.setSoftInputMode(i);
    }

    public void o00Oo0(int i) {
        this.OooOo0o = i;
    }

    public void o00Ooo(int i) {
        this.OooOoO = i;
    }

    public void o0OoOo0(@InterfaceC0711Ka View view) {
        boolean zOooO0OO = OooO0OO();
        if (zOooO0OO) {
            OoooO0();
        }
        this.Oooo00o = view;
        if (zOooO0OO) {
            OooO00o();
        }
    }

    public void ooOO(int i) {
        C3647oOOOooOO c3647oOOOooOO = this.OooOo0;
        if (!OooO0OO() || c3647oOOOooOO == null) {
            return;
        }
        c3647oOOOooOO.setListSelectionHidden(false);
        c3647oOOOooOO.setSelection(i);
        if (c3647oOOOooOO.getChoiceMode() != 0) {
            c3647oOOOooOO.setItemChecked(i, true);
        }
    }

    public O0OO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o000o0O);
    }

    public O0OO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i) {
        this(context, attributeSet, i, 0);
    }

    public O0OO0OO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, @InterfaceC2615o0O00Ooo int i, @InterfaceC5439ww int i2) {
        this.OooOo0O = -2;
        this.OooOo0o = -2;
        this.OooOoO = C5118rg.OooO0o0;
        this.OooOooO = 0;
        this.OooOooo = false;
        this.Oooo000 = false;
        this.Oooo00O = Integer.MAX_VALUE;
        this.Oooo0 = 0;
        this.Oooo0oo = new OooOO0();
        this.Oooo = new OooO();
        this.OoooO00 = new C0832OooO0oo();
        this.OoooO0 = new OooO0o();
        this.OoooOO0 = new Rect();
        this.OooOOoo = context;
        this.OoooO = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.o00OoO0, i, i2);
        this.OooOo = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C5554yj.OooOOO0.o00OoO0o, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(C5554yj.OooOOO0.o00OoO, 0);
        this.OooOoO0 = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.OooOoOO = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        C2493o00o0OO c2493o00o0OO = new C2493o00o0OO(context, attributeSet, i, i2);
        this.OoooOOo = c2493o00o0OO;
        c2493o00o0OO.setInputMethodMode(1);
    }

    public class OooO0OO implements AdapterView.OnItemSelectedListener {
        public OooO0OO() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
            C3647oOOOooOO c3647oOOOooOO;
            if (i == -1 || (c3647oOOOooOO = O0OO0OO.this.OooOo0) == null) {
                return;
            }
            c3647oOOOooOO.setListSelectionHidden(false);
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView<?> adapterView) {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.O0OO0OO$OooO0oo, reason: case insensitive filesystem */
    public class C0832OooO0oo implements AbsListView.OnScrollListener {
        public C0832OooO0oo() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || O0OO0OO.this.Oooo0OO() || O0OO0OO.this.OoooOOo.getContentView() == null) {
                return;
            }
            O0OO0OO o0oo0oo = O0OO0OO.this;
            o0oo0oo.OoooO.removeCallbacks(o0oo0oo.Oooo0oo);
            O0OO0OO.this.Oooo0oo.run();
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }
    }
}
