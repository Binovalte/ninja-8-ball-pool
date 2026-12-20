package com.ninja.engine;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.qG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5011qG {

    /* JADX INFO: renamed from: com.ninja.engine.qG$OooO00o */
    public static final class OooO00o implements InterfaceC1367bq<View> {
        public final /* synthetic */ ViewGroup OooO00o;

        public OooO00o(ViewGroup viewGroup) {
            this.OooO00o = viewGroup;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        public Iterator<View> iterator() {
            return C5011qG.OooOO0O(this.OooO00o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qG$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<View, Iterator<? extends View>> {
        public static final OooO0O0 OooOo00 = new OooO0O0();

        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Iterator<View> OooOoO(View view) {
            InterfaceC1367bq<View> interfaceC1367bqOooO0o0;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (interfaceC1367bqOooO0o0 = C5011qG.OooO0o0(viewGroup)) == null) {
                return null;
            }
            return interfaceC1367bqOooO0o0.iterator();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qG$OooO0OO */
    public static final class OooO0OO implements Iterator<View>, InterfaceC4856oooo0oO {
        public int OooOOoo;
        public final /* synthetic */ ViewGroup OooOo00;

        public OooO0OO(ViewGroup viewGroup) {
            this.OooOo00 = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.OooOo00;
            int i = this.OooOOoo;
            this.OooOOoo = i + 1;
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOOoo < this.OooOo00.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.OooOo00;
            int i = this.OooOOoo - 1;
            this.OooOOoo = i;
            viewGroup.removeViewAt(i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.qG$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,680:1\n134#2:681\n*E\n"})
    public static final class C5012OooO0Oo implements InterfaceC1367bq<View> {
        public final /* synthetic */ ViewGroup OooO00o;

        public C5012OooO0Oo(ViewGroup viewGroup) {
            this.OooO00o = viewGroup;
        }

        @Override // com.ninja.engine.InterfaceC1367bq
        @InterfaceC1993ka
        public Iterator<View> iterator() {
            return new HB(C5011qG.OooO0o0(this.OooO00o).iterator(), OooO0O0.OooOo00);
        }
    }

    public static final boolean OooO(@InterfaceC1993ka ViewGroup viewGroup) {
        return viewGroup.getChildCount() == 0;
    }

    public static final boolean OooO00o(@InterfaceC1993ka ViewGroup viewGroup, @InterfaceC1993ka View view) {
        return viewGroup.indexOfChild(view) != -1;
    }

    public static final void OooO0O0(@InterfaceC1993ka ViewGroup viewGroup, @InterfaceC1993ka InterfaceC4234oo0OO00<? super View, C1736hE> interfaceC4234oo0OO00) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            interfaceC4234oo0OO00.OooOoO(viewGroup.getChildAt(i));
        }
    }

    public static final void OooO0OO(@InterfaceC1993ka ViewGroup viewGroup, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super View, C1736hE> interfaceC4244oo0OO0oo) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), viewGroup.getChildAt(i));
        }
    }

    @InterfaceC1993ka
    public static final View OooO0Oo(@InterfaceC1993ka ViewGroup viewGroup, int i) {
        View childAt = viewGroup.getChildAt(i);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + viewGroup.getChildCount());
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<View> OooO0o(@InterfaceC1993ka ViewGroup viewGroup) {
        return new C5012OooO0Oo(viewGroup);
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<View> OooO0o0(@InterfaceC1993ka ViewGroup viewGroup) {
        return new OooO00o(viewGroup);
    }

    @InterfaceC1993ka
    public static final C4661ooOoOoo OooO0oO(@InterfaceC1993ka ViewGroup viewGroup) {
        return C0555Ek.o000o00o(0, viewGroup.getChildCount());
    }

    public static final int OooO0oo(@InterfaceC1993ka ViewGroup viewGroup) {
        return viewGroup.getChildCount();
    }

    public static final boolean OooOO0(@InterfaceC1993ka ViewGroup viewGroup) {
        return viewGroup.getChildCount() != 0;
    }

    @InterfaceC1993ka
    public static final Iterator<View> OooOO0O(@InterfaceC1993ka ViewGroup viewGroup) {
        return new OooO0OO(viewGroup);
    }

    public static final void OooOO0o(@InterfaceC1993ka ViewGroup viewGroup, @InterfaceC1993ka View view) {
        viewGroup.removeView(view);
    }

    public static final void OooOOO(@InterfaceC1993ka ViewGroup.MarginLayoutParams marginLayoutParams, @InterfaceC5553yi int i) {
        marginLayoutParams.setMargins(i, i, i, i);
    }

    public static final void OooOOO0(@InterfaceC1993ka ViewGroup viewGroup, @InterfaceC1993ka View view) {
        viewGroup.addView(view);
    }

    public static final void OooOOOO(@InterfaceC1993ka ViewGroup.MarginLayoutParams marginLayoutParams, @InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        marginLayoutParams.setMargins(i, i2, i3, i4);
    }

    public static /* synthetic */ void OooOOOo(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marginLayoutParams.leftMargin;
        }
        if ((i5 & 2) != 0) {
            i2 = marginLayoutParams.topMargin;
        }
        if ((i5 & 4) != 0) {
            i3 = marginLayoutParams.rightMargin;
        }
        if ((i5 & 8) != 0) {
            i4 = marginLayoutParams.bottomMargin;
        }
        marginLayoutParams.setMargins(i, i2, i3, i4);
    }

    public static /* synthetic */ void OooOOo(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marginLayoutParams.getMarginStart();
        }
        if ((i5 & 2) != 0) {
            i2 = marginLayoutParams.topMargin;
        }
        if ((i5 & 4) != 0) {
            i3 = marginLayoutParams.getMarginEnd();
        }
        if ((i5 & 8) != 0) {
            i4 = marginLayoutParams.bottomMargin;
        }
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.bottomMargin = i4;
    }

    public static final void OooOOo0(@InterfaceC1993ka ViewGroup.MarginLayoutParams marginLayoutParams, @InterfaceC5553yi int i, @InterfaceC5553yi int i2, @InterfaceC5553yi int i3, @InterfaceC5553yi int i4) {
        marginLayoutParams.setMarginStart(i);
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.setMarginEnd(i3);
        marginLayoutParams.bottomMargin = i4;
    }
}
