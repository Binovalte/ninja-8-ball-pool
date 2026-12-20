package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.OooOOOO;
import androidx.recyclerview.widget.RecyclerView;
import com.ninja.engine.AbstractC2919o0o0O0oO;
import com.ninja.engine.AbstractC3322oO0Oo;
import com.ninja.engine.B5;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1827ih;
import com.ninja.engine.C2399o00O0oOo;
import com.ninja.engine.C3179oO000o0o;
import com.ninja.engine.C5517y7;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1253a1;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC2916o0o0O0OO;
import com.ninja.engine.PH;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends RecyclerView.AbstractC0317OooOOOo implements InterfaceC2916o0o0O0OO, RecyclerView.AbstractC0328OooOoo.OooO0O0 {
    public static final int Oooo0 = 0;
    public static final String Oooo00o = "CarouselLayoutManager";
    public static final int Oooo0O0 = 1;
    public static final int Oooo0OO = 0;
    public static final int Oooo0o0 = 1;

    @PH
    public int OooOOoo;

    @InterfaceC1485da
    public AbstractC3322oO0Oo OooOo;

    @PH
    public int OooOo0;

    @PH
    public int OooOo00;
    public boolean OooOo0O;
    public final OooO0OO OooOo0o;

    @InterfaceC0711Ka
    public com.google.android.material.carousel.OooO0O0 OooOoO;

    @InterfaceC0711Ka
    public com.google.android.material.carousel.OooO0OO OooOoO0;
    public int OooOoOO;
    public AbstractC2919o0o0O0oO OooOoo;

    @InterfaceC0711Ka
    public Map<Integer, com.google.android.material.carousel.OooO0O0> OooOoo0;
    public final View.OnLayoutChangeListener OooOooO;
    public int OooOooo;
    public int Oooo000;
    public int Oooo00O;

    public class OooO00o extends OooOOOO {
        public OooO00o(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo
        @InterfaceC0711Ka
        public PointF OooO00o(int i) {
            return CarouselLayoutManager.this.OooO0OO(i);
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public int OooOo0(View view, int i) {
            if (CarouselLayoutManager.this.OooOoO0 == null || !CarouselLayoutManager.this.OooO0oO()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.o00O00o0(carouselLayoutManager.o0ooOoO(view));
        }

        @Override // androidx.recyclerview.widget.OooOOOO
        public int OooOo0O(View view, int i) {
            if (CarouselLayoutManager.this.OooOoO0 == null || CarouselLayoutManager.this.OooO0oO()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.o00O00o0(carouselLayoutManager.o0ooOoO(view));
        }
    }

    public static final class OooO0O0 {
        public final View OooO00o;
        public final float OooO0O0;
        public final float OooO0OO;
        public final C0379OooO0Oo OooO0Oo;

        public OooO0O0(View view, float f, float f2, C0379OooO0Oo c0379OooO0Oo) {
            this.OooO00o = view;
            this.OooO0O0 = f;
            this.OooO0OO = f2;
            this.OooO0Oo = c0379OooO0Oo;
        }
    }

    public static class OooO0OO extends RecyclerView.OooOOOO {
        public final Paint OooO00o;
        public List<com.google.android.material.carousel.OooO0O0.OooO0OO> OooO0O0;

        public OooO0OO() {
            Paint paint = new Paint();
            this.OooO00o = paint;
            this.OooO0O0 = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
        public void OooOO0O(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
            float fO00O0Ooo;
            float fO00O0o0;
            float fO00O0o00;
            float fO00O0Oo;
            super.OooOO0O(canvas, recyclerView, c0330OooOooO);
            this.OooO00o.setStrokeWidth(recyclerView.getResources().getDimension(C1293ak.OooO0o.o00OOOO));
            for (com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO : this.OooO0O0) {
                this.OooO00o.setColor(C3179oO000o0o.OooOO0(-65281, -16776961, oooO0OO.OooO0OO));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).OooO0oO()) {
                    fO00O0Ooo = oooO0OO.OooO0O0;
                    fO00O0o0 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).o00O0o0();
                    fO00O0o00 = oooO0OO.OooO0O0;
                    fO00O0Oo = ((CarouselLayoutManager) recyclerView.getLayoutManager()).o00O0Oo();
                } else {
                    fO00O0Ooo = ((CarouselLayoutManager) recyclerView.getLayoutManager()).o00O0Ooo();
                    fO00O0o0 = oooO0OO.OooO0O0;
                    fO00O0o00 = ((CarouselLayoutManager) recyclerView.getLayoutManager()).o00O0o00();
                    fO00O0Oo = oooO0OO.OooO0O0;
                }
                canvas.drawLine(fO00O0Ooo, fO00O0o0, fO00O0o00, fO00O0Oo, this.OooO00o);
            }
        }

        public void OooOO0o(List<com.google.android.material.carousel.OooO0O0.OooO0OO> list) {
            this.OooO0O0 = Collections.unmodifiableList(list);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$OooO0Oo, reason: case insensitive filesystem */
    public static class C0379OooO0Oo {
        public final com.google.android.material.carousel.OooO0O0.OooO0OO OooO00o;
        public final com.google.android.material.carousel.OooO0O0.OooO0OO OooO0O0;

        public C0379OooO0Oo(com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO, com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO2) {
            C1827ih.OooO00o(oooO0OO.OooO00o <= oooO0OO2.OooO00o);
            this.OooO00o = oooO0OO;
            this.OooO0O0 = oooO0OO2;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.carousel.CarouselLayoutManager$OooO0o0, reason: case insensitive filesystem */
    public static class C0380OooO0o0 {
        public static final int OooO00o = -1;
        public static final int OooO0O0 = 1;
        public static final int OooO0OO = Integer.MIN_VALUE;
    }

    public CarouselLayoutManager() {
        this(new C5517y7());
    }

    public static int o00O00o(int i, int i2, int i3, int i4) {
        int i5 = i2 + i;
        if (i5 < i3) {
            return i3 - i2;
        }
        return i5 > i4 ? i4 - i2 : i;
    }

    public static C0379OooO0Oo o00O0oO(List<com.google.android.material.carousel.OooO0O0.OooO0OO> list, float f, boolean z) {
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = Float.MAX_VALUE;
        float f5 = -3.4028235E38f;
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        for (int i5 = 0; i5 < list.size(); i5++) {
            com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO = list.get(i5);
            float f6 = z ? oooO0OO.OooO0O0 : oooO0OO.OooO00o;
            float fAbs = Math.abs(f6 - f);
            if (f6 <= f && fAbs <= f2) {
                i = i5;
                f2 = fAbs;
            }
            if (f6 > f && fAbs <= f3) {
                i3 = i5;
                f3 = fAbs;
            }
            if (f6 <= f4) {
                i2 = i5;
                f4 = f6;
            }
            if (f6 > f5) {
                i4 = i5;
                f5 = f6;
            }
        }
        if (i == -1) {
            i = i2;
        }
        if (i3 == -1) {
            i3 = i4;
        }
        return new C0379OooO0Oo(list.get(i), list.get(i3));
    }

    private int o00OO0O0(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0 || i == 0) {
            return 0;
        }
        if (this.OooOoO0 == null) {
            o00OO00O(oooOo);
        }
        int iO00O00o = o00O00o(i, this.OooOOoo, this.OooOo00, this.OooOo0);
        this.OooOOoo += iO00O00o;
        o00OO(this.OooOoO0);
        float fOooO0o = this.OooOoO.OooO0o() / 2.0f;
        float fO00O00OO = o00O00OO(o0ooOoO(OoooOO0(0)));
        Rect rect = new Rect();
        float f = (o00O0oOO() ? this.OooOoO.OooO0oo() : this.OooOoO.OooO00o()).OooO0O0;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < o000oOoO(); i2++) {
            View viewOoooOO0 = OoooOO0(i2);
            float fAbs = Math.abs(f - o00OO000(viewOoooOO0, fO00O00OO, fOooO0o, rect));
            if (viewOoooOO0 != null && fAbs < f2) {
                this.Oooo000 = o0ooOoO(viewOoooOO0);
                f2 = fAbs;
            }
            fO00O00OO = o00oOoo(fO00O00OO, this.OooOoO.OooO0o());
        }
        o00O0(oooOo, c0330OooOooO);
        return iO00O00o;
    }

    private int oo00o(int i) {
        int iOo0oOO0 = oo0oOO0();
        if (i == 1) {
            return -1;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 17) {
            if (iOo0oOO0 == 0) {
                return o00O0oOO() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i == 33) {
            return iOo0oOO0 == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i == 66) {
            if (iOo0oOO0 == 0) {
                return o00O0oOO() ? -1 : 1;
            }
            return Integer.MIN_VALUE;
        }
        if (i == 130) {
            return iOo0oOO0 == 1 ? 1 : Integer.MIN_VALUE;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown focus request:");
        sb.append(i);
        return Integer.MIN_VALUE;
    }

    @Override // com.ninja.engine.InterfaceC2916o0o0O0OO
    public int OooO00o() {
        return o000000();
    }

    @Override // com.ninja.engine.InterfaceC2916o0o0O0OO
    public int OooO0O0() {
        return Ooooooo();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0328OooOoo.OooO0O0
    @InterfaceC0711Ka
    public PointF OooO0OO(int i) {
        if (this.OooOoO0 == null) {
            return null;
        }
        int iO00O0OOo = o00O0OOo(i, oo0o0O0(i));
        return OooO0oO() ? new PointF(iO00O0OOo, 0.0f) : new PointF(0.0f, iO00O0OOo);
    }

    @Override // com.ninja.engine.InterfaceC2916o0o0O0OO
    public int OooO0o0() {
        return this.Oooo00O;
    }

    @Override // com.ninja.engine.InterfaceC2916o0o0O0OO
    public boolean OooO0oO() {
        return this.OooOoo.OooO00o == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOOoo() {
        return OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOo00() {
        return !OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoO(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OooOOoo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoO0(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0 || this.OooOoO0 == null || OooO0o() <= 1) {
            return 0;
        }
        return (int) (o000000() * (this.OooOoO0.OooO0oO().OooO0o() / OooOoOO(c0330OooOooO)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoOO(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OooOo0 - this.OooOo00;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoo(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OooOOoo;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoo0(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        if (o000oOoO() == 0 || this.OooOoO0 == null || OooO0o() <= 1) {
            return 0;
        }
        return (int) (Ooooooo() * (this.OooOoO0.OooO0oO().OooO0o() / OooOooO(c0330OooOooO)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOooO(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        return this.OooOo0 - this.OooOo00;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 Oooo() {
        return new RecyclerView.C0320OooOOo0(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void Ooooo0o(@InterfaceC1485da View view, @InterfaceC1485da Rect rect) {
        super.Ooooo0o(view, rect);
        float fCenterY = rect.centerY();
        if (OooO0oO()) {
            fCenterY = rect.centerX();
        }
        float fO00O0OOO = o00O0OOO(fCenterY, o00O0oO(this.OooOoO.OooO0oO(), fCenterY, true));
        float fWidth = OooO0oO() ? (rect.width() - fO00O0OOO) / 2.0f : 0.0f;
        float fHeight = OooO0oO() ? 0.0f : (rect.height() - fO00O0OOO) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o00000OO() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000Oo0(RecyclerView recyclerView) {
        super.o0000Oo0(recyclerView);
        this.OooOo.OooO0o0(recyclerView.getContext());
        o00OO00o();
        recyclerView.addOnLayoutChangeListener(this.OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000OoO(RecyclerView recyclerView, RecyclerView.OooOo oooOo) {
        super.o0000OoO(recyclerView, oooOo);
        recyclerView.removeOnLayoutChangeListener(this.OooOooO);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    @InterfaceC0711Ka
    public View o0000o0(@InterfaceC1485da View view, int i, @InterfaceC1485da RecyclerView.OooOo oooOo, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
        int iOo00o;
        if (o000oOoO() == 0 || (iOo00o = oo00o(i)) == Integer.MIN_VALUE) {
            return null;
        }
        int iO0ooOoO = o0ooOoO(view);
        if (iOo00o == -1) {
            if (iO0ooOoO == 0) {
                return null;
            }
            o00O000o(oooOo, o0ooOoO(OoooOO0(0)) - 1, 0);
            return o00O0O0();
        }
        if (iO0ooOoO == OooO0o() - 1) {
            return null;
        }
        o00O000o(oooOo, o0ooOoO(OoooOO0(o000oOoO() - 1)) + 1, -1);
        return o00O0O00();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000o0O(@InterfaceC1485da AccessibilityEvent accessibilityEvent) {
        super.o0000o0O(accessibilityEvent);
        if (o000oOoO() > 0) {
            accessibilityEvent.setFromIndex(o0ooOoO(OoooOO0(0)));
            accessibilityEvent.setToIndex(o0ooOoO(OoooOO0(o000oOoO() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000ooO(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        super.o0000ooO(recyclerView, i, i2);
        o00OOO00();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O0O(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (c0330OooOooO.OooO0Oo() <= 0 || o00O0O0O() <= 0.0f) {
            o000OOO(oooOo);
            this.OooOoOO = 0;
            return;
        }
        boolean zO00O0oOO = o00O0oOO();
        boolean z = this.OooOoO0 == null;
        if (z) {
            o00OO00O(oooOo);
        }
        int iO00O00oO = o00O00oO(this.OooOoO0);
        int iO00O00Oo = o00O00Oo(c0330OooOooO, this.OooOoO0);
        this.OooOo00 = zO00O0oOO ? iO00O00Oo : iO00O00oO;
        if (zO00O0oOO) {
            iO00O00Oo = iO00O00oO;
        }
        this.OooOo0 = iO00O00Oo;
        if (z) {
            this.OooOOoo = iO00O00oO;
            this.OooOoo0 = this.OooOoO0.OooO(OooO0o(), this.OooOo00, this.OooOo0, o00O0oOO());
            int i = this.Oooo000;
            if (i != -1) {
                this.OooOOoo = o00O0o0o(i, oo0o0O0(i));
            }
        }
        int i2 = this.OooOOoo;
        this.OooOOoo = i2 + o00O00o(0, i2, this.OooOo00, this.OooOo0);
        this.OooOoOO = B5.OooO0o0(this.OooOoOO, 0, c0330OooOooO.OooO0Oo());
        o00OO(this.OooOoO0);
        OooOooo(oooOo);
        o00O0(oooOo, c0330OooOooO);
        this.OooOooo = OooO0o();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000OO(@InterfaceC1485da View view, int i, int i2) {
        if (!(view instanceof InterfaceC1253a1)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
        Rect rect = new Rect();
        OooOOo(view, rect);
        int i3 = i + rect.left + rect.right;
        int i4 = i2 + rect.top + rect.bottom;
        com.google.android.material.carousel.OooO0OO oooO0OO = this.OooOoO0;
        float fOooO0o = (oooO0OO == null || this.OooOoo.OooO00o != 0) ? ((ViewGroup.MarginLayoutParams) c0320OooOOo0).width : oooO0OO.OooO0oO().OooO0o();
        com.google.android.material.carousel.OooO0OO oooO0OO2 = this.OooOoO0;
        view.measure(RecyclerView.AbstractC0317OooOOOo.OoooOOO(o000000(), o000000O(), o00oO0o() + o00oO0O() + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin + i3, (int) fOooO0o, OooOOoo()), RecyclerView.AbstractC0317OooOOOo.OoooOOO(Ooooooo(), o0OoOo0(), o0ooOOo() + o00ooo() + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin + i4, (int) ((oooO0OO2 == null || this.OooOoo.OooO00o != 1) ? ((ViewGroup.MarginLayoutParams) c0320OooOOo0).height : oooO0OO2.OooO0oO().OooO0o()), OooOo00()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Oo0(RecyclerView.C0330OooOooO c0330OooOooO) {
        super.o000Oo0(c0330OooOooO);
        if (o000oOoO() == 0) {
            this.OooOoOO = 0;
        } else {
            this.OooOoOO = o0ooOoO(OoooOO0(0));
        }
        o00OOO0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000OoO(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
        super.o000OoO(recyclerView, i, i2);
        o00OOO00();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o000Ooo0(@InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da View view, @InterfaceC1485da Rect rect, boolean z, boolean z2) {
        int iO00O0o;
        if (this.OooOoO0 == null || (iO00O0o = o00O0o(o0ooOoO(view), oo0o0O0(o0ooOoO(view)))) == 0) {
            return false;
        }
        o00OO0O(recyclerView, o00O0o(o0ooOoO(view), this.OooOoO0.OooOO0(this.OooOOoo + o00O00o(iO00O0o, this.OooOOoo, this.OooOo00, this.OooOo0), this.OooOo00, this.OooOo0)));
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (OooOOoo()) {
            return o00OO0O0(i, oooOo, c0330OooOooO);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000o00O(int i) {
        this.Oooo000 = i;
        if (this.OooOoO0 == null) {
            return;
        }
        this.OooOOoo = o00O0o0o(i, oo0o0O0(i));
        this.OooOoOO = B5.OooO0o0(i, 0, Math.max(0, OooO0o() - 1));
        o00OO(this.OooOoO0);
        o000OooO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00o(int i, RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        if (OooOo00()) {
            return o00OO0O0(i, oooOo, c0330OooOooO);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000oo0O(RecyclerView recyclerView, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        OooO00o oooO00o = new OooO00o(recyclerView.getContext());
        oooO00o.OooOOo0(i);
        o000oo0o(oooO00o);
    }

    public final OooO0O0 o00O(RecyclerView.OooOo oooOo, float f, int i) {
        View viewOooOOOo = oooOo.OooOOOo(i);
        o000OO(viewOooOOOo, 0, 0);
        float fO00oOoo = o00oOoo(f, this.OooOoO.OooO0o() / 2.0f);
        C0379OooO0Oo c0379OooO0OoO00O0oO = o00O0oO(this.OooOoO.OooO0oO(), fO00oOoo, false);
        return new OooO0O0(viewOooOOOo, fO00oOoo, oOO00O(viewOooOOOo, fO00oOoo, c0379OooO0OoO00O0oO), c0379OooO0OoO00O0oO);
    }

    public final void o00O0(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO) {
        o00OO0(oooOo);
        if (o000oOoO() == 0) {
            o00O00O(oooOo, this.OooOoOO - 1);
            o00O00(oooOo, c0330OooOooO, this.OooOoOO);
        } else {
            int iO0ooOoO = o0ooOoO(OoooOO0(0));
            int iO0ooOoO2 = o0ooOoO(OoooOO0(o000oOoO() - 1));
            o00O00O(oooOo, iO0ooOoO - 1);
            o00O00(oooOo, c0330OooOooO, iO0ooOoO2 + 1);
        }
        o00OOO0();
    }

    public final void o00O00(RecyclerView.OooOo oooOo, RecyclerView.C0330OooOooO c0330OooOooO, int i) {
        float fO00O00OO = o00O00OO(i);
        while (i < c0330OooOooO.OooO0Oo()) {
            OooO0O0 oooO0O0O00O = o00O(oooOo, fO00O00OO, i);
            if (o00O0oOo(oooO0O0O00O.OooO0OO, oooO0O0O00O.OooO0Oo)) {
                return;
            }
            fO00O00OO = o00oOoo(fO00O00OO, this.OooOoO.OooO0o());
            if (!o00O0oo0(oooO0O0O00O.OooO0OO, oooO0O0O00O.OooO0Oo)) {
                o0O0ooO(oooO0O0O00O.OooO00o, -1, oooO0O0O00O);
            }
            i++;
        }
    }

    public final float o00O000(float f, float f2) {
        return o00O0oOO() ? f + f2 : f - f2;
    }

    public final void o00O000o(@InterfaceC1485da RecyclerView.OooOo oooOo, int i, int i2) {
        if (i < 0 || i >= OooO0o()) {
            return;
        }
        OooO0O0 oooO0O0O00O = o00O(oooOo, o00O00OO(i), i);
        o0O0ooO(oooO0O0O00O.OooO00o, i2, oooO0O0O00O);
    }

    public final void o00O00O(RecyclerView.OooOo oooOo, int i) {
        float fO00O00OO = o00O00OO(i);
        while (i >= 0) {
            OooO0O0 oooO0O0O00O = o00O(oooOo, fO00O00OO, i);
            if (o00O0oo0(oooO0O0O00O.OooO0OO, oooO0O0O00O.OooO0Oo)) {
                return;
            }
            fO00O00OO = o00O000(fO00O00OO, this.OooOoO.OooO0o());
            if (!o00O0oOo(oooO0O0O00O.OooO0OO, oooO0O0O00O.OooO0Oo)) {
                o0O0ooO(oooO0O0O00O.OooO00o, 0, oooO0O0O00O);
            }
            i--;
        }
    }

    public final float o00O00OO(int i) {
        return o00oOoo(o00oOOo() - this.OooOOoo, this.OooOoO.OooO0o() * i);
    }

    public final int o00O00Oo(RecyclerView.C0330OooOooO c0330OooOooO, com.google.android.material.carousel.OooO0OO oooO0OO) {
        boolean zO00O0oOO = o00O0oOO();
        com.google.android.material.carousel.OooO0O0 oooO0O0OooOO0o = zO00O0oOO ? oooO0OO.OooOO0o() : oooO0OO.OooO0oo();
        com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OOOooO00o = zO00O0oOO ? oooO0O0OooOO0o.OooO00o() : oooO0O0OooOO0o.OooO0oo();
        int iOooO0Oo = (int) (((((c0330OooOooO.OooO0Oo() - 1) * oooO0O0OooOO0o.OooO0o()) * (zO00O0oOO ? -1.0f : 1.0f)) - (oooO0OOOooO00o.OooO00o - o00oOOo())) + (o00O0OoO() - oooO0OOOooO00o.OooO00o) + (zO00O0oOO ? -oooO0OOOooO00o.OooO0oO : oooO0OOOooO00o.OooO0oo));
        return zO00O0oOO ? Math.min(0, iOooO0Oo) : Math.max(0, iOooO0Oo);
    }

    public int o00O00o0(int i) {
        return (int) (this.OooOOoo - o00O0o0o(i, oo0o0O0(i)));
    }

    public final int o00O00oO(@InterfaceC1485da com.google.android.material.carousel.OooO0OO oooO0OO) {
        boolean zO00O0oOO = o00O0oOO();
        com.google.android.material.carousel.OooO0O0 oooO0O0OooO0oo = zO00O0oOO ? oooO0OO.OooO0oo() : oooO0OO.OooOO0o();
        return (int) (o00oOOo() - o00O000((zO00O0oOO ? oooO0O0OooO0oo.OooO0oo() : oooO0O0OooO0oo.OooO00o()).OooO00o, oooO0O0OooO0oo.OooO0o() / 2.0f));
    }

    public final View o00O0O0() {
        return OoooOO0(o00O0oOO() ? o000oOoO() - 1 : 0);
    }

    public final View o00O0O00() {
        return OoooOO0(o00O0oOO() ? 0 : o000oOoO() - 1);
    }

    public final int o00O0O0O() {
        return OooO0oO() ? OooO00o() : OooO0O0();
    }

    public final float o00O0O0o(View view) {
        Rect rect = new Rect();
        super.Ooooo0o(view, rect);
        return OooO0oO() ? rect.centerX() : rect.centerY();
    }

    public final int o00O0OO() {
        if (OoooOoO() || !this.OooOo.OooO0o()) {
            return 0;
        }
        return oo0oOO0() == 1 ? o0ooOOo() : o00oO0o();
    }

    public final int o00O0OO0() {
        int i;
        int i2;
        if (o000oOoO() <= 0) {
            return 0;
        }
        RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) OoooOO0(0).getLayoutParams();
        if (this.OooOoo.OooO00o == 0) {
            i = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin;
            i2 = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
        } else {
            i = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin;
            i2 = ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        }
        return i + i2;
    }

    public final float o00O0OOO(float f, C0379OooO0Oo c0379OooO0Oo) {
        com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO = c0379OooO0Oo.OooO00o;
        float f2 = oooO0OO.OooO0Oo;
        com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO2 = c0379OooO0Oo.OooO0O0;
        return C2399o00O0oOo.OooO0O0(f2, oooO0OO2.OooO0Oo, oooO0OO.OooO0O0, oooO0OO2.OooO0O0, f);
    }

    public int o00O0OOo(int i, @InterfaceC1485da com.google.android.material.carousel.OooO0O0 oooO0O0) {
        return o00O0o0o(i, oooO0O0) - this.OooOOoo;
    }

    public final int o00O0Oo() {
        return this.OooOoo.OooO0oo();
    }

    public int o00O0Oo0(int i, boolean z) {
        int iO00O0OOo = o00O0OOo(i, this.OooOoO0.OooOO0O(this.OooOOoo, this.OooOo00, this.OooOo0, true));
        int iO00O0OOo2 = this.OooOoo0 != null ? o00O0OOo(i, oo0o0O0(i)) : iO00O0OOo;
        return (!z || Math.abs(iO00O0OOo2) >= Math.abs(iO00O0OOo)) ? iO00O0OOo : iO00O0OOo2;
    }

    public final int o00O0OoO() {
        return this.OooOoo.OooO();
    }

    public final int o00O0Ooo() {
        return this.OooOoo.OooOO0();
    }

    public final int o00O0o(int i, @InterfaceC1485da com.google.android.material.carousel.OooO0O0 oooO0O0) {
        int i2 = Integer.MAX_VALUE;
        for (com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO : oooO0O0.OooO0o0()) {
            float fOooO0o = (i * oooO0O0.OooO0o()) + (oooO0O0.OooO0o() / 2.0f);
            int iO00O0O0O = (o00O0oOO() ? (int) ((o00O0O0O() - oooO0OO.OooO00o) - fOooO0o) : (int) (fOooO0o - oooO0OO.OooO00o)) - this.OooOOoo;
            if (Math.abs(i2) > Math.abs(iO00O0O0O)) {
                i2 = iO00O0O0O;
            }
        }
        return i2;
    }

    public final int o00O0o0() {
        return this.OooOoo.OooOOO0();
    }

    public final int o00O0o00() {
        return this.OooOoo.OooOO0O();
    }

    public final int o00O0o0O() {
        if (OoooOoO() || !this.OooOo.OooO0o()) {
            return 0;
        }
        return oo0oOO0() == 1 ? o00ooo() : o00oO0O();
    }

    public final int o00O0o0o(int i, com.google.android.material.carousel.OooO0O0 oooO0O0) {
        return o00O0oOO() ? (int) (((o00O0O0O() - oooO0O0.OooO0oo().OooO00o) - (i * oooO0O0.OooO0o())) - (oooO0O0.OooO0o() / 2.0f)) : (int) (((i * oooO0O0.OooO0o()) - oooO0O0.OooO00o().OooO00o) + (oooO0O0.OooO0o() / 2.0f));
    }

    public boolean o00O0oOO() {
        return OooO0oO() && o00O0O() == 1;
    }

    public final boolean o00O0oOo(float f, C0379OooO0Oo c0379OooO0Oo) {
        float fO00O000 = o00O000(f, o00O0OOO(f, c0379OooO0Oo) / 2.0f);
        if (o00O0oOO()) {
            if (fO00O000 >= 0.0f) {
                return false;
            }
        } else if (fO00O000 <= o00O0O0O()) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void o00O0oo(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        view.post(new Runnable() { // from class: com.ninja.engine.o0o0O0o0
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.o00OO00o();
            }
        });
    }

    public final boolean o00O0oo0(float f, C0379OooO0Oo c0379OooO0Oo) {
        float fO00oOoo = o00oOoo(f, o00O0OOO(f, c0379OooO0Oo) / 2.0f);
        if (o00O0oOO()) {
            if (fO00oOoo <= o00O0O0O()) {
                return false;
            }
        } else if (fO00oOoo >= 0.0f) {
            return false;
        }
        return true;
    }

    public final void o00O0ooo() {
        if (this.OooOo0O && Log.isLoggable(Oooo00o, 3)) {
            for (int i = 0; i < o000oOoO(); i++) {
                View viewOoooOO0 = OoooOO0(i);
                float fO00O0O0o = o00O0O0o(viewOoooOO0);
                StringBuilder sb = new StringBuilder();
                sb.append("item position ");
                sb.append(o0ooOoO(viewOoooOO0));
                sb.append(", center:");
                sb.append(fO00O0O0o);
                sb.append(", child index:");
                sb.append(i);
            }
        }
    }

    public final void o00OO(@InterfaceC1485da com.google.android.material.carousel.OooO0OO oooO0OO) {
        com.google.android.material.carousel.OooO0O0 oooO0O0OooOO0;
        int i = this.OooOo0;
        int i2 = this.OooOo00;
        if (i <= i2) {
            oooO0O0OooOO0 = o00O0oOO() ? oooO0OO.OooO0oo() : oooO0OO.OooOO0o();
        } else {
            oooO0O0OooOO0 = oooO0OO.OooOO0(this.OooOOoo, i2, i);
        }
        this.OooOoO = oooO0O0OooOO0;
        this.OooOo0o.OooOO0o(this.OooOoO.OooO0oO());
    }

    public final void o00OO0(RecyclerView.OooOo oooOo) {
        while (o000oOoO() > 0) {
            View viewOoooOO0 = OoooOO0(0);
            float fO00O0O0o = o00O0O0o(viewOoooOO0);
            if (!o00O0oo0(fO00O0O0o, o00O0oO(this.OooOoO.OooO0oO(), fO00O0O0o, true))) {
                break;
            } else {
                o000OOoO(viewOoooOO0, oooOo);
            }
        }
        while (o000oOoO() - 1 >= 0) {
            View viewOoooOO1 = OoooOO0(o000oOoO() - 1);
            float fO00O0O0o2 = o00O0O0o(viewOoooOO1);
            if (!o00O0oOo(fO00O0O0o2, o00O0oO(this.OooOoO.OooO0oO(), fO00O0O0o2, true))) {
                return;
            } else {
                o000OOoO(viewOoooOO1, oooOo);
            }
        }
    }

    public final float o00OO000(View view, float f, float f2, Rect rect) {
        float fO00oOoo = o00oOoo(f, f2);
        C0379OooO0Oo c0379OooO0OoO00O0oO = o00O0oO(this.OooOoO.OooO0oO(), fO00oOoo, false);
        float fOOO00O = oOO00O(view, fO00oOoo, c0379OooO0OoO00O0oO);
        super.Ooooo0o(view, rect);
        oo0O(view, fO00oOoo, c0379OooO0OoO00O0oO);
        this.OooOoo.OooOOOo(view, rect, f2, fOOO00O);
        return fOOO00O;
    }

    public final void o00OO00O(RecyclerView.OooOo oooOo) {
        View viewOooOOOo = oooOo.OooOOOo(0);
        o000OO(viewOooOOOo, 0, 0);
        com.google.android.material.carousel.OooO0O0 oooO0O0OooO0oO = this.OooOo.OooO0oO(this, viewOooOOOo);
        if (o00O0oOO()) {
            oooO0O0OooO0oO = com.google.android.material.carousel.OooO0O0.OooOOO(oooO0O0OooO0oO, o00O0O0O());
        }
        this.OooOoO0 = com.google.android.material.carousel.OooO0OO.OooO0o(this, oooO0O0OooO0oO, o00O0OO0(), o00O0OO(), o00O0o0O());
    }

    public final void o00OO00o() {
        this.OooOoO0 = null;
        o000OooO();
    }

    public final void o00OO0O(RecyclerView recyclerView, int i) {
        if (OooO0oO()) {
            recyclerView.scrollBy(i, 0);
        } else {
            recyclerView.scrollBy(0, i);
        }
    }

    public void o00OO0OO(int i) {
        this.Oooo00O = i;
        o00OO00o();
    }

    public void o00OO0o(@InterfaceC1485da AbstractC3322oO0Oo abstractC3322oO0Oo) {
        this.OooOo = abstractC3322oO0Oo;
        o00OO00o();
    }

    public final void o00OO0o0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1293ak.OooOOOO.o00ooo00);
            o00OO0OO(typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.o00ooo0, 0));
            o00OO0oo(typedArrayObtainStyledAttributes.getInt(C1293ak.OooOOOO.oOooo0Oo, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void o00OO0oO(@InterfaceC1485da RecyclerView recyclerView, boolean z) {
        this.OooOo0O = z;
        recyclerView.o000O0o0(this.OooOo0o);
        if (z) {
            recyclerView.OooOOOo(this.OooOo0o);
        }
        recyclerView.o0000O00();
    }

    public void o00OO0oo(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        OooOOO(null);
        AbstractC2919o0o0O0oO abstractC2919o0o0O0oO = this.OooOoo;
        if (abstractC2919o0o0O0oO == null || i != abstractC2919o0o0O0oO.OooO00o) {
            this.OooOoo = AbstractC2919o0o0O0oO.OooO0OO(this, i);
            o00OO00o();
        }
    }

    public final void o00OOO0() {
        if (!this.OooOo0O || o000oOoO() < 1) {
            return;
        }
        int i = 0;
        while (i < o000oOoO() - 1) {
            int iO0ooOoO = o0ooOoO(OoooOO0(i));
            int i2 = i + 1;
            int iO0ooOoO2 = o0ooOoO(OoooOO0(i2));
            if (iO0ooOoO > iO0ooOoO2) {
                o00O0ooo();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i + "] had adapter position [" + iO0ooOoO + "] and child at index [" + i2 + "] had adapter position [" + iO0ooOoO2 + "].");
            }
            i = i2;
        }
    }

    public final void o00OOO00() {
        int iOooO0o = OooO0o();
        int i = this.OooOooo;
        if (iOooO0o == i || this.OooOoO0 == null) {
            return;
        }
        if (this.OooOo.OooOO0(this, i)) {
            o00OO00o();
        }
        this.OooOooo = iOooO0o;
    }

    public final int o00oOOo() {
        return this.OooOoo.OooOO0o();
    }

    public final float o00oOoo(float f, float f2) {
        return o00O0oOO() ? f - f2 : f + f2;
    }

    public final void o0O0ooO(View view, int i, OooO0O0 oooO0O0) {
        float fOooO0o = this.OooOoO.OooO0o() / 2.0f;
        OooOO0O(view, i);
        float f = oooO0O0.OooO0OO;
        this.OooOoo.OooOOO(view, (int) (f - fOooO0o), (int) (f + fOooO0o));
        oo0O(view, oooO0O0.OooO0O0, oooO0O0.OooO0Oo);
    }

    public final float oOO00O(View view, float f, C0379OooO0Oo c0379OooO0Oo) {
        com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO = c0379OooO0Oo.OooO00o;
        float f2 = oooO0OO.OooO0O0;
        com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO2 = c0379OooO0Oo.OooO0O0;
        float fOooO0O0 = C2399o00O0oOo.OooO0O0(f2, oooO0OO2.OooO0O0, oooO0OO.OooO00o, oooO0OO2.OooO00o, f);
        if (c0379OooO0Oo.OooO0O0 != this.OooOoO.OooO0OO() && c0379OooO0Oo.OooO00o != this.OooOoO.OooOO0()) {
            return fOooO0O0;
        }
        float fOooO0o = this.OooOoo.OooO0o((RecyclerView.C0320OooOOo0) view.getLayoutParams()) / this.OooOoO.OooO0o();
        com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO3 = c0379OooO0Oo.OooO0O0;
        return fOooO0O0 + ((f - oooO0OO3.OooO00o) * ((1.0f - oooO0OO3.OooO0OO) + fOooO0o));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void oo0O(View view, float f, C0379OooO0Oo c0379OooO0Oo) {
        if (view instanceof InterfaceC1253a1) {
            com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO = c0379OooO0Oo.OooO00o;
            float f2 = oooO0OO.OooO0OO;
            com.google.android.material.carousel.OooO0O0.OooO0OO oooO0OO2 = c0379OooO0Oo.OooO0O0;
            float fOooO0O0 = C2399o00O0oOo.OooO0O0(f2, oooO0OO2.OooO0OO, oooO0OO.OooO00o, oooO0OO2.OooO00o, f);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFOooO0oO = this.OooOoo.OooO0oO(height, width, C2399o00O0oOo.OooO0O0(0.0f, height / 2.0f, 0.0f, 1.0f, fOooO0O0), C2399o00O0oOo.OooO0O0(0.0f, width / 2.0f, 0.0f, 1.0f, fOooO0O0));
            float fOOO00O = oOO00O(view, f, c0379OooO0Oo);
            RectF rectF = new RectF(fOOO00O - (rectFOooO0oO.width() / 2.0f), fOOO00O - (rectFOooO0oO.height() / 2.0f), fOOO00O + (rectFOooO0oO.width() / 2.0f), (rectFOooO0oO.height() / 2.0f) + fOOO00O);
            RectF rectF2 = new RectF(o00O0Ooo(), o00O0o0(), o00O0o00(), o00O0Oo());
            if (this.OooOo.OooO0o()) {
                this.OooOoo.OooO00o(rectFOooO0oO, rectF, rectF2);
            }
            this.OooOoo.OooOOOO(rectFOooO0oO, rectF, rectF2);
            ((InterfaceC1253a1) view).setMaskRectF(rectFOooO0oO);
        }
    }

    public final com.google.android.material.carousel.OooO0O0 oo0o0O0(int i) {
        com.google.android.material.carousel.OooO0O0 oooO0O0;
        Map<Integer, com.google.android.material.carousel.OooO0O0> map = this.OooOoo0;
        return (map == null || (oooO0O0 = map.get(Integer.valueOf(B5.OooO0o0(i, 0, Math.max(0, OooO0o() + (-1)))))) == null) ? this.OooOoO0.OooO0oO() : oooO0O0;
    }

    public int oo0oOO0() {
        return this.OooOoo.OooO00o;
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.OooOo0O = false;
        this.OooOo0o = new OooO0OO();
        this.OooOoOO = 0;
        this.OooOooO = new View.OnLayoutChangeListener() { // from class: com.ninja.engine.o0o0O0o
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                this.OooO00o.o00O0oo(view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        };
        this.Oooo000 = -1;
        this.Oooo00O = 0;
        o00OO0o(new C5517y7());
        o00OO0o0(context, attributeSet);
    }

    public CarouselLayoutManager(@InterfaceC1485da AbstractC3322oO0Oo abstractC3322oO0Oo) {
        this(abstractC3322oO0Oo, 0);
    }

    public CarouselLayoutManager(@InterfaceC1485da AbstractC3322oO0Oo abstractC3322oO0Oo, int i) {
        this.OooOo0O = false;
        this.OooOo0o = new OooO0OO();
        this.OooOoOO = 0;
        this.OooOooO = new View.OnLayoutChangeListener() { // from class: com.ninja.engine.o0o0O0o
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                this.OooO00o.o00O0oo(view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        };
        this.Oooo000 = -1;
        this.Oooo00O = 0;
        o00OO0o(abstractC3322oO0Oo);
        o00OO0oo(i);
    }
}
