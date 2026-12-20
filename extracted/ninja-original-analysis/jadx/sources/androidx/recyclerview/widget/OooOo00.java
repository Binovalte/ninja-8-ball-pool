package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class OooOo00 {
    public static final int OooO0Oo = Integer.MIN_VALUE;
    public static final int OooO0o = 1;
    public static final int OooO0o0 = 0;
    public final RecyclerView.AbstractC0317OooOOOo OooO00o;
    public int OooO0O0;
    public final Rect OooO0OO;

    public class OooO00o extends OooOo00 {
        public OooO00o(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
            super(abstractC0317OooOOOo, null);
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO() {
            return this.OooO00o.o000000() - this.OooO00o.o00oO0O();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0Oo(View view) {
            return this.OooO00o.Oooooo0(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0320OooOOo0) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0o(View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return this.OooO00o.OooooOO(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0o0(View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return this.OooO00o.OooooOo(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0oO(View view) {
            return this.OooO00o.OooooO0(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0320OooOOo0) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0oo() {
            return this.OooO00o.o000000();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOO0() {
            return this.OooO00o.o00oO0O();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOO0o() {
            return this.OooO00o.o000000O();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOO() {
            return this.OooO00o.o00oO0o();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOO0() {
            return this.OooO00o.o0OoOo0();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOOO() {
            return (this.OooO00o.o000000() - this.OooO00o.o00oO0o()) - this.OooO00o.o00oO0O();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOo(View view) {
            this.OooO00o.o000OOo(view, true, this.OooO0OO);
            return this.OooO0OO.left;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOo0(View view) {
            this.OooO00o.o000OOo(view, true, this.OooO0OO);
            return this.OooO0OO.right;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public void OooOOoo(View view, int i) {
            view.offsetLeftAndRight(i);
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public void OooOo00(int i) {
            this.OooO00o.o0000OO0(i);
        }
    }

    public class OooO0O0 extends OooOo00 {
        public OooO0O0(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
            super(abstractC0317OooOOOo, null);
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO() {
            return this.OooO00o.Ooooooo() - this.OooO00o.o00ooo();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0Oo(View view) {
            return this.OooO00o.Ooooo00(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0320OooOOo0) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0o(View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return this.OooO00o.OooooOo(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).leftMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).rightMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0o0(View view) {
            RecyclerView.C0320OooOOo0 c0320OooOOo0 = (RecyclerView.C0320OooOOo0) view.getLayoutParams();
            return this.OooO00o.OooooOO(view) + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).topMargin + ((ViewGroup.MarginLayoutParams) c0320OooOOo0).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0oO(View view) {
            return this.OooO00o.Oooooo(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0320OooOOo0) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooO0oo() {
            return this.OooO00o.Ooooooo();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOO0() {
            return this.OooO00o.o00ooo();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOO0o() {
            return this.OooO00o.o0OoOo0();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOO() {
            return this.OooO00o.o0ooOOo();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOO0() {
            return this.OooO00o.o000000O();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOOO() {
            return (this.OooO00o.Ooooooo() - this.OooO00o.o0ooOOo()) - this.OooO00o.o00ooo();
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOo(View view) {
            this.OooO00o.o000OOo(view, true, this.OooO0OO);
            return this.OooO0OO.top;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public int OooOOo0(View view) {
            this.OooO00o.o000OOo(view, true, this.OooO0OO);
            return this.OooO0OO.bottom;
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public void OooOOoo(View view, int i) {
            view.offsetTopAndBottom(i);
        }

        @Override // androidx.recyclerview.widget.OooOo00
        public void OooOo00(int i) {
            this.OooO00o.o0000OO(i);
        }
    }

    public OooOo00(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        this.OooO0O0 = Integer.MIN_VALUE;
        this.OooO0OO = new Rect();
        this.OooO00o = abstractC0317OooOOOo;
    }

    public static OooOo00 OooO00o(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        return new OooO00o(abstractC0317OooOOOo);
    }

    public static OooOo00 OooO0O0(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, int i) {
        if (i == 0) {
            return OooO00o(abstractC0317OooOOOo);
        }
        if (i == 1) {
            return OooO0OO(abstractC0317OooOOOo);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static OooOo00 OooO0OO(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo) {
        return new OooO0O0(abstractC0317OooOOOo);
    }

    public abstract int OooO();

    public abstract int OooO0Oo(View view);

    public abstract int OooO0o(View view);

    public abstract int OooO0o0(View view);

    public abstract int OooO0oO(View view);

    public abstract int OooO0oo();

    public abstract int OooOO0();

    public RecyclerView.AbstractC0317OooOOOo OooOO0O() {
        return this.OooO00o;
    }

    public abstract int OooOO0o();

    public abstract int OooOOO();

    public abstract int OooOOO0();

    public abstract int OooOOOO();

    public int OooOOOo() {
        if (Integer.MIN_VALUE == this.OooO0O0) {
            return 0;
        }
        return OooOOOO() - this.OooO0O0;
    }

    public abstract int OooOOo(View view);

    public abstract int OooOOo0(View view);

    public abstract void OooOOoo(View view, int i);

    public void OooOo0() {
        this.OooO0O0 = OooOOOO();
    }

    public abstract void OooOo00(int i);

    public /* synthetic */ OooOo00(RecyclerView.AbstractC0317OooOOOo abstractC0317OooOOOo, OooO00o oooO00o) {
        this(abstractC0317OooOOOo);
    }
}
