package com.ninja.engine;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.ninja.engine.vy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C5383vy {
    public float OooO0OO;
    public float OooO0Oo;

    @InterfaceC0711Ka
    public C4991py OooO0oO;
    public final TextPaint OooO00o = new TextPaint(1);
    public final AbstractC5136ry OooO0O0 = new OooO00o();
    public boolean OooO0o0 = true;

    @InterfaceC0711Ka
    public WeakReference<OooO0O0> OooO0o = new WeakReference<>(null);

    /* JADX INFO: renamed from: com.ninja.engine.vy$OooO00o */
    public class OooO00o extends AbstractC5136ry {
        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC5136ry
        public void OooO00o(int i) {
            C5383vy.this.OooO0o0 = true;
            OooO0O0 oooO0O0 = (OooO0O0) C5383vy.this.OooO0o.get();
            if (oooO0O0 != null) {
                oooO0O0.OooO00o();
            }
        }

        @Override // com.ninja.engine.AbstractC5136ry
        public void OooO0O0(@InterfaceC1485da Typeface typeface, boolean z) {
            if (z) {
                return;
            }
            C5383vy.this.OooO0o0 = true;
            OooO0O0 oooO0O0 = (OooO0O0) C5383vy.this.OooO0o.get();
            if (oooO0O0 != null) {
                oooO0O0.OooO00o();
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.vy$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o();

        @InterfaceC1485da
        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public C5383vy(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        OooOO0O(oooO0O0);
    }

    public boolean OooO() {
        return this.OooO0o0;
    }

    public final float OooO0OO(@InterfaceC0711Ka String str) {
        if (str == null) {
            return 0.0f;
        }
        return Math.abs(this.OooO00o.getFontMetrics().ascent);
    }

    public final float OooO0Oo(@InterfaceC0711Ka CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.OooO00o.measureText(charSequence, 0, charSequence.length());
    }

    public float OooO0o(@InterfaceC0711Ka String str) {
        if (!this.OooO0o0) {
            return this.OooO0Oo;
        }
        OooOO0(str);
        return this.OooO0Oo;
    }

    @InterfaceC0711Ka
    public C4991py OooO0o0() {
        return this.OooO0oO;
    }

    @InterfaceC1485da
    public TextPaint OooO0oO() {
        return this.OooO00o;
    }

    public float OooO0oo(String str) {
        if (!this.OooO0o0) {
            return this.OooO0OO;
        }
        OooOO0(str);
        return this.OooO0OO;
    }

    public final void OooOO0(String str) {
        this.OooO0OO = OooO0Oo(str);
        this.OooO0Oo = OooO0OO(str);
        this.OooO0o0 = false;
    }

    public void OooOO0O(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        this.OooO0o = new WeakReference<>(oooO0O0);
    }

    public void OooOO0o(@InterfaceC0711Ka C4991py c4991py, Context context) {
        if (this.OooO0oO != c4991py) {
            this.OooO0oO = c4991py;
            if (c4991py != null) {
                c4991py.OooOOOO(context, this.OooO00o, this.OooO0O0);
                OooO0O0 oooO0O0 = this.OooO0o.get();
                if (oooO0O0 != null) {
                    this.OooO00o.drawableState = oooO0O0.getState();
                }
                c4991py.OooOOO(context, this.OooO00o, this.OooO0O0);
                this.OooO0o0 = true;
            }
            OooO0O0 oooO0O1 = this.OooO0o.get();
            if (oooO0O1 != null) {
                oooO0O1.OooO00o();
                oooO0O1.onStateChange(oooO0O1.getState());
            }
        }
    }

    public void OooOOO(boolean z) {
        this.OooO0o0 = z;
    }

    public void OooOOO0(boolean z) {
        this.OooO0o0 = z;
    }

    public void OooOOOO(Context context) {
        this.OooO0oO.OooOOO(context, this.OooO00o, this.OooO0O0);
    }
}
