package com.ninja.engine;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;

/* JADX INFO: renamed from: com.ninja.engine.o0o0O0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2919o0o0O0oO {
    public final int OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.o0o0O0oO$OooO00o */
    public class OooO00o extends AbstractC2919o0o0O0oO {
        public final /* synthetic */ CarouselLayoutManager OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(int i, CarouselLayoutManager carouselLayoutManager) {
            super(i, null);
            this.OooO0O0 = carouselLayoutManager;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooO() {
            return OooO0oo();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooO00o(RectF rectF, RectF rectF2, RectF rectF3) {
            float f = rectF2.top;
            float f2 = rectF3.top;
            if (f < f2 && rectF2.bottom > f2) {
                float f3 = f2 - f;
                rectF.top += f3;
                rectF3.top += f3;
            }
            float f4 = rectF2.bottom;
            float f5 = rectF3.bottom;
            if (f4 <= f5 || rectF2.top >= f5) {
                return;
            }
            float f6 = f4 - f5;
            rectF.bottom = Math.max(rectF.bottom - f6, rectF.top);
            rectF2.bottom = Math.max(rectF2.bottom - f6, rectF2.top);
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public float OooO0o(RecyclerView.C0320OooOOo0 c0320OooOOo0) {
            return ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooO0o0(View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return this.OooO0O0.OooooOo(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public RectF OooO0oO(float f, float f2, float f3, float f4) {
            return new RectF(0.0f, f3, f2, f - f3);
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooO0oo() {
            return this.OooO0O0.Ooooooo();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOO0() {
            return this.OooO0O0.o00oO0o();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOO0O() {
            return this.OooO0O0.o000000() - this.OooO0O0.o00oO0O();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOO0o() {
            return OooOOO0();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooOOO(View view, int i, int i2) {
            int iOooOO0 = OooOO0();
            this.OooO0O0.o0000O0(view, iOooOO0, i, iOooOO0 + OooO0o0(view), i2);
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOOO0() {
            return 0;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooOOOO(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.bottom <= rectF3.top) {
                float fFloor = ((float) Math.floor(rectF.bottom)) - 1.0f;
                rectF.bottom = fFloor;
                rectF.top = Math.min(rectF.top, fFloor);
            }
            if (rectF2.top >= rectF3.bottom) {
                float fCeil = ((float) Math.ceil(rectF.top)) + 1.0f;
                rectF.top = fCeil;
                rectF.bottom = Math.max(fCeil, rectF.bottom);
            }
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooOOOo(View view, Rect rect, float f, float f2) {
            view.offsetTopAndBottom((int) (f2 - (rect.top + f)));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0o0O0oO$OooO0O0 */
    public class OooO0O0 extends AbstractC2919o0o0O0oO {
        public final /* synthetic */ CarouselLayoutManager OooO0O0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO0O0(int i, CarouselLayoutManager carouselLayoutManager) {
            super(i, null);
            this.OooO0O0 = carouselLayoutManager;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooO() {
            return this.OooO0O0.o00O0oOO() ? OooOO0() : OooOO0O();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooO00o(RectF rectF, RectF rectF2, RectF rectF3) {
            float f = rectF2.left;
            float f2 = rectF3.left;
            if (f < f2 && rectF2.right > f2) {
                float f3 = f2 - f;
                rectF.left += f3;
                rectF2.left += f3;
            }
            float f4 = rectF2.right;
            float f5 = rectF3.right;
            if (f4 <= f5 || rectF2.left >= f5) {
                return;
            }
            float f6 = f4 - f5;
            rectF.right = Math.max(rectF.right - f6, rectF.left);
            rectF2.right = Math.max(rectF2.right - f6, rectF2.left);
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public float OooO0o(RecyclerView.C0320OooOOo0 c0320OooOOo0) {
            return ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooO0o0(View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return this.OooO0O0.OooooOO(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public RectF OooO0oO(float f, float f2, float f3, float f4) {
            return new RectF(f4, 0.0f, f2 - f4, f);
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooO0oo() {
            return this.OooO0O0.Ooooooo() - this.OooO0O0.o00ooo();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOO0() {
            return 0;
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOO0O() {
            return this.OooO0O0.o000000();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOO0o() {
            return this.OooO0O0.o00O0oOO() ? OooOO0O() : OooOO0();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooOOO(View view, int i, int i2) {
            int iOooOOO0 = OooOOO0();
            this.OooO0O0.o0000O0(view, i, iOooOOO0, i2, iOooOOO0 + OooO0o0(view));
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public int OooOOO0() {
            return this.OooO0O0.o0ooOOo();
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooOOOO(RectF rectF, RectF rectF2, RectF rectF3) {
            if (rectF2.right <= rectF3.left) {
                float fFloor = ((float) Math.floor(rectF.right)) - 1.0f;
                rectF.right = fFloor;
                rectF.left = Math.min(rectF.left, fFloor);
            }
            if (rectF2.left >= rectF3.right) {
                float fCeil = ((float) Math.ceil(rectF.left)) + 1.0f;
                rectF.left = fCeil;
                rectF.right = Math.max(fCeil, rectF.right);
            }
        }

        @Override // com.ninja.engine.AbstractC2919o0o0O0oO
        public void OooOOOo(View view, Rect rect, float f, float f2) {
            view.offsetLeftAndRight((int) (f2 - (rect.left + f)));
        }
    }

    public AbstractC2919o0o0O0oO(int i) {
        this.OooO00o = i;
    }

    public static AbstractC2919o0o0O0oO OooO0O0(CarouselLayoutManager carouselLayoutManager) {
        return new OooO0O0(0, carouselLayoutManager);
    }

    public static AbstractC2919o0o0O0oO OooO0OO(CarouselLayoutManager carouselLayoutManager, int i) {
        if (i == 0) {
            return OooO0O0(carouselLayoutManager);
        }
        if (i == 1) {
            return OooO0Oo(carouselLayoutManager);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static AbstractC2919o0o0O0oO OooO0Oo(CarouselLayoutManager carouselLayoutManager) {
        return new OooO00o(1, carouselLayoutManager);
    }

    public abstract int OooO();

    public abstract void OooO00o(RectF rectF, RectF rectF2, RectF rectF3);

    public abstract float OooO0o(RecyclerView.C0320OooOOo0 c0320OooOOo0);

    public abstract int OooO0o0(View view);

    public abstract RectF OooO0oO(float f, float f2, float f3, float f4);

    public abstract int OooO0oo();

    public abstract int OooOO0();

    public abstract int OooOO0O();

    public abstract int OooOO0o();

    public abstract void OooOOO(View view, int i, int i2);

    public abstract int OooOOO0();

    public abstract void OooOOOO(RectF rectF, RectF rectF2, RectF rectF3);

    public abstract void OooOOOo(View view, Rect rect, float f, float f2);

    public /* synthetic */ AbstractC2919o0o0O0oO(int i, OooO00o oooO00o) {
        this(i);
    }
}
