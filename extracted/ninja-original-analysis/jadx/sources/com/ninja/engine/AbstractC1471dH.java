package com.ninja.engine;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.dH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractC1471dH<T extends View, Z> extends AbstractC2708o0OO0o0O<Z> {
    public static boolean OooOoO = false;
    public static final String OooOoO0 = "ViewTarget";
    public static int OooOoOO = C1072Tj.C1076OooO0oo.o0ooOO0;
    public boolean OooOo;
    public final OooO0O0 OooOo0;
    public final T OooOo00;

    @InterfaceC0711Ka
    public View.OnAttachStateChangeListener OooOo0O;
    public boolean OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.dH$OooO00o */
    public class OooO00o implements View.OnAttachStateChangeListener {
        public OooO00o() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC1471dH.this.OooOOOo();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC1471dH.this.OooOOO();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.dH$OooO0O0 */
    @PH
    public static final class OooO0O0 {

        @PH
        @InterfaceC0711Ka
        public static Integer OooO0o;
        public static final int OooO0o0 = 0;
        public final View OooO00o;
        public final List<InterfaceC0531Dt> OooO0O0 = new ArrayList();
        public boolean OooO0OO;

        @InterfaceC0711Ka
        public OooO00o OooO0Oo;

        /* JADX INFO: renamed from: com.ninja.engine.dH$OooO0O0$OooO00o */
        public static final class OooO00o implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference<OooO0O0> OooOOoo;

            public OooO00o(@InterfaceC1485da OooO0O0 oooO0O0) {
                this.OooOOoo = new WeakReference<>(oooO0O0);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable(AbstractC1471dH.OooOoO0, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("OnGlobalLayoutListener called attachStateListener=");
                    sb.append(this);
                }
                OooO0O0 oooO0O0 = this.OooOOoo.get();
                if (oooO0O0 == null) {
                    return true;
                }
                oooO0O0.OooO00o();
                return true;
            }
        }

        public OooO0O0(@InterfaceC1485da View view) {
            this.OooO00o = view;
        }

        public static int OooO0OO(@InterfaceC1485da Context context) {
            if (OooO0o == null) {
                Display defaultDisplay = ((WindowManager) C1760hh.OooO0o0((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                OooO0o = Integer.valueOf(Math.max(point.x, point.y));
            }
            return OooO0o.intValue();
        }

        public final boolean OooO(int i, int i2) {
            return OooO0oo(i) && OooO0oo(i2);
        }

        public void OooO00o() {
            if (this.OooO0O0.isEmpty()) {
                return;
            }
            int iOooO0oO = OooO0oO();
            int iOooO0o = OooO0o();
            if (OooO(iOooO0oO, iOooO0o)) {
                OooOO0(iOooO0oO, iOooO0o);
                OooO0O0();
            }
        }

        public void OooO0O0() {
            ViewTreeObserver viewTreeObserver = this.OooO00o.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.OooO0Oo);
            }
            this.OooO0Oo = null;
            this.OooO0O0.clear();
        }

        public void OooO0Oo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
            int iOooO0oO = OooO0oO();
            int iOooO0o = OooO0o();
            if (OooO(iOooO0oO, iOooO0o)) {
                interfaceC0531Dt.OooO0o0(iOooO0oO, iOooO0o);
                return;
            }
            if (!this.OooO0O0.contains(interfaceC0531Dt)) {
                this.OooO0O0.add(interfaceC0531Dt);
            }
            if (this.OooO0Oo == null) {
                ViewTreeObserver viewTreeObserver = this.OooO00o.getViewTreeObserver();
                OooO00o oooO00o = new OooO00o(this);
                this.OooO0Oo = oooO00o;
                viewTreeObserver.addOnPreDrawListener(oooO00o);
            }
        }

        public final int OooO0o() {
            int paddingTop = this.OooO00o.getPaddingTop() + this.OooO00o.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.OooO00o.getLayoutParams();
            return OooO0o0(this.OooO00o.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        public final int OooO0o0(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.OooO0OO && this.OooO00o.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.OooO00o.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            Log.isLoggable(AbstractC1471dH.OooOoO0, 4);
            return OooO0OO(this.OooO00o.getContext());
        }

        public final int OooO0oO() {
            int paddingLeft = this.OooO00o.getPaddingLeft() + this.OooO00o.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.OooO00o.getLayoutParams();
            return OooO0o0(this.OooO00o.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        public final boolean OooO0oo(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        public final void OooOO0(int i, int i2) {
            Iterator it = new ArrayList(this.OooO0O0).iterator();
            while (it.hasNext()) {
                ((InterfaceC0531Dt) it.next()).OooO0o0(i, i2);
            }
        }

        public void OooOO0O(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
            this.OooO0O0.remove(interfaceC0531Dt);
        }
    }

    public AbstractC1471dH(@InterfaceC1485da T t) {
        this.OooOo00 = (T) C1760hh.OooO0o0(t);
        this.OooOo0 = new OooO0O0(t);
    }

    @Deprecated
    public static void OooOo0O(int i) {
        if (OooOoO) {
            throw new IllegalArgumentException("You cannot set the tag id more than once or change the tag id after the first request has been made");
        }
        OooOoOO = i;
    }

    public final void OooO() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.OooOo0O;
        if (onAttachStateChangeListener == null || !this.OooOo) {
            return;
        }
        this.OooOo00.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.OooOo = false;
    }

    @InterfaceC1485da
    public T OooO00o() {
        return this.OooOo00;
    }

    @InterfaceC0711Ka
    public final Object OooO0o() {
        return this.OooOo00.getTag(OooOoOO);
    }

    @InterfaceC1485da
    public final AbstractC1471dH<T, Z> OooO0o0() {
        if (this.OooOo0O != null) {
            return this;
        }
        this.OooOo0O = new OooO00o();
        OooO0oO();
        return this;
    }

    public final void OooO0oO() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.OooOo0O;
        if (onAttachStateChangeListener == null || this.OooOo) {
            return;
        }
        this.OooOo00.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.OooOo = true;
    }

    @Override // com.ninja.engine.Nx
    @InterfaceC2877o0o000O0
    public void OooO0oo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
        this.OooOo0.OooOO0O(interfaceC0531Dt);
    }

    public void OooOOO() {
        InterfaceC0751Ll interfaceC0751LlOooOOoo = OooOOoo();
        if (interfaceC0751LlOooOOoo != null) {
            this.OooOo0o = true;
            interfaceC0751LlOooOOoo.clear();
            this.OooOo0o = false;
        }
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    public void OooOOOO(@InterfaceC0711Ka InterfaceC0751Ll interfaceC0751Ll) {
        OooOo0(interfaceC0751Ll);
    }

    public void OooOOOo() {
        InterfaceC0751Ll interfaceC0751LlOooOOoo = OooOOoo();
        if (interfaceC0751LlOooOOoo == null || !interfaceC0751LlOooOOoo.OooOO0()) {
            return;
        }
        interfaceC0751LlOooOOoo.OooOO0O();
    }

    @Override // com.ninja.engine.Nx
    @InterfaceC2877o0o000O0
    public void OooOOo(@InterfaceC1485da InterfaceC0531Dt interfaceC0531Dt) {
        this.OooOo0.OooO0Oo(interfaceC0531Dt);
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    @InterfaceC2877o0o000O0
    public void OooOOo0(@InterfaceC0711Ka Drawable drawable) {
        super.OooOOo0(drawable);
        OooO0oO();
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    @InterfaceC0711Ka
    public InterfaceC0751Ll OooOOoo() {
        Object objOooO0o = OooO0o();
        if (objOooO0o == null) {
            return null;
        }
        if (objOooO0o instanceof InterfaceC0751Ll) {
            return (InterfaceC0751Ll) objOooO0o;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public final void OooOo0(@InterfaceC0711Ka Object obj) {
        OooOoO = true;
        this.OooOo00.setTag(OooOoOO, obj);
    }

    @Override // com.ninja.engine.AbstractC2708o0OO0o0O, com.ninja.engine.Nx
    @InterfaceC2877o0o000O0
    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
        super.OooOo00(drawable);
        this.OooOo0.OooO0O0();
        if (this.OooOo0o) {
            return;
        }
        OooO();
    }

    @InterfaceC1485da
    public final AbstractC1471dH<T, Z> OooOo0o() {
        this.OooOo0.OooO0OO = true;
        return this;
    }

    public String toString() {
        return "Target for: " + this.OooOo00;
    }

    @Deprecated
    public AbstractC1471dH(@InterfaceC1485da T t, boolean z) {
        this(t);
        if (z) {
            OooOo0o();
        }
    }
}
