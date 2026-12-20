package com.ninja.engine;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.oo000o0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4065oo000o0o implements InterfaceC4527ooOO0oo {
    public static volatile C4065oo000o0o OooO0o;
    public C4064oo000o0O OooO00o;
    public WeakReference<FrameLayout> OooO0O0;

    @O00O00OO
    public int OooO0OO = C1358bk.OooO0OO.OooO00o;

    @InterfaceC3612oOOOo00
    public int OooO0Oo = C1358bk.OooO00o.OooO00o;
    public ViewGroup.LayoutParams OooO0o0 = OooOo00();

    /* JADX INFO: renamed from: com.ninja.engine.oo000o0o$OooO00o */
    public class OooO00o implements Runnable {
        public OooO00o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C4065oo000o0o.this.OooO00o == null) {
                return;
            }
            if (C1864jG.o0000oo(C4065oo000o0o.this.OooO00o) && C4065oo000o0o.this.OooOOoo() != null) {
                C4065oo000o0o.this.OooOOoo().removeView(C4065oo000o0o.this.OooO00o);
            }
            C4065oo000o0o.this.OooO00o = null;
        }
    }

    public static C4065oo000o0o OooOOo0() {
        if (OooO0o == null) {
            synchronized (C4065oo000o0o.class) {
                try {
                    if (OooO0o == null) {
                        OooO0o = new C4065oo000o0o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return OooO0o;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO(@O00O00OO int i) {
        this.OooO0OO = i;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4064oo000o0O OooO00o() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0O0(Activity activity) {
        OooOO0(OooOOo(activity));
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0OO(@InterfaceC3612oOOOo00 int i) {
        this.OooO0Oo = i;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0Oo(InterfaceC1654g0 interfaceC1654g0) {
        C4064oo000o0O c4064oo000o0O = this.OooO00o;
        if (c4064oo000o0O != null) {
            c4064oo000o0O.setMagnetViewListener(interfaceC1654g0);
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0o(C4064oo000o0O c4064oo000o0O) {
        this.OooO00o = c4064oo000o0O;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0o0(FrameLayout frameLayout) {
        C4064oo000o0O c4064oo000o0O = this.OooO00o;
        if (c4064oo000o0O != null && frameLayout != null && C1864jG.o0000oo(c4064oo000o0O)) {
            frameLayout.removeView(this.OooO00o);
        }
        if (OooOOoo() == frameLayout) {
            this.OooO0O0 = null;
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0oO() {
        OooOOOo();
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooO0oo(Activity activity) {
        OooO0o0(OooOOo(activity));
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooOO0(FrameLayout frameLayout) {
        C4064oo000o0O c4064oo000o0O;
        if (frameLayout == null || (c4064oo000o0O = this.OooO00o) == null) {
            this.OooO0O0 = new WeakReference<>(frameLayout);
            return this;
        }
        if (c4064oo000o0O.getParent() == frameLayout) {
            return this;
        }
        if (this.OooO00o.getParent() != null) {
            ((ViewGroup) this.OooO00o.getParent()).removeView(this.OooO00o);
        }
        this.OooO0O0 = new WeakReference<>(frameLayout);
        frameLayout.addView(this.OooO00o);
        return this;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o OooOO0O(ViewGroup.LayoutParams layoutParams) {
        this.OooO0o0 = layoutParams;
        C4064oo000o0O c4064oo000o0O = this.OooO00o;
        if (c4064oo000o0O != null) {
            c4064oo000o0O.setLayoutParams(layoutParams);
        }
        return this;
    }

    public final void OooOOOO(View view) {
        if (OooOOoo() == null) {
            return;
        }
        OooOOoo().addView(view);
    }

    public final void OooOOOo() {
        synchronized (this) {
            try {
                if (this.OooO00o != null) {
                    return;
                }
                C3763oOOoooo0 c3763oOOoooo0 = new C3763oOOoooo0(C3761oOOoooOo.OooO00o(), this.OooO0OO);
                this.OooO00o = c3763oOOoooo0;
                c3763oOOoooo0.setLayoutParams(this.OooO0o0);
                c3763oOOoooo0.setIconImage(this.OooO0Oo);
                OooOOOO(c3763oOOoooo0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final FrameLayout OooOOo(Activity activity) {
        if (activity == null) {
            return null;
        }
        try {
            return (FrameLayout) activity.getWindow().getDecorView().findViewById(android.R.id.content);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final FrameLayout OooOOoo() {
        WeakReference<FrameLayout> weakReference = this.OooO0O0;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public final FrameLayout.LayoutParams OooOo00() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388691;
        layoutParams.setMargins(13, layoutParams.topMargin, layoutParams.rightMargin, 500);
        return layoutParams;
    }

    @Override // com.ninja.engine.InterfaceC4527ooOO0oo
    public C4065oo000o0o remove() {
        new Handler(Looper.getMainLooper()).post(new OooO00o());
        return this;
    }
}
