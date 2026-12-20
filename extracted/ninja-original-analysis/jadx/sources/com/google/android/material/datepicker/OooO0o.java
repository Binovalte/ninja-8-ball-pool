package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.C0300OooOo0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import com.ninja.engine.AbstractC1225Zb;
import com.ninja.engine.AbstractC1289ag;
import com.ninja.engine.AbstractC3435oO0oo0o0;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C0938Ot;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2060ld;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2871o0o000;
import com.ninja.engine.C3434oO0oo0o;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3426oO0oo0;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.PH;
import com.ninja.engine.T6;
import com.ninja.engine.WE;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public final class OooO0o<S> extends AbstractC1289ag<S> {
    public static final int o0000O = 3;
    public static final String o0000O0 = "CALENDAR_CONSTRAINTS_KEY";
    public static final String o0000O0O = "DAY_VIEW_DECORATOR_KEY";
    public static final String o0000oO = "GRID_SELECTOR_KEY";
    public static final String o0000oo = "THEME_RES_ID_KEY";
    public static final String o000OO = "CURRENT_MONTH_KEY";
    public View o0000;

    @InterfaceC0711Ka
    public com.google.android.material.datepicker.OooO00o o00000;

    @InterfaceC5439ww
    public int o000000O;

    @InterfaceC0711Ka
    public InterfaceC3426oO0oo0<S> o000000o;

    @InterfaceC0711Ka
    public T6 o00000O;

    @InterfaceC0711Ka
    public AbstractC3435oO0oo0o0 o00000O0;
    public EnumC0388OooOO0o o00000OO;
    public C2871o0o000 o00000Oo;
    public RecyclerView o00000o0;
    public View o00000oO;
    public View o00000oo;
    public View o0000O00;
    public RecyclerView o0000Ooo;

    @PH
    public static final Object o0000OO0 = "MONTHS_VIEW_GROUP_TAG";

    @PH
    public static final Object o0000OO = "NAVIGATION_PREV_TAG";

    @PH
    public static final Object o0000OOO = "NAVIGATION_NEXT_TAG";

    @PH
    public static final Object o0000OOo = "SELECTOR_TOGGLE_TAG";

    public class OooO extends RecyclerView.AbstractC0322OooOo0 {
        public final /* synthetic */ com.google.android.material.datepicker.OooO OooO00o;
        public final /* synthetic */ MaterialButton OooO0O0;

        public OooO(com.google.android.material.datepicker.OooO oooO, MaterialButton materialButton) {
            this.OooO00o = oooO;
            this.OooO0O0 = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
        public void OooO00o(@InterfaceC1485da RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.announceForAccessibility(this.OooO0O0.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0322OooOo0
        public void OooO0O0(@InterfaceC1485da RecyclerView recyclerView, int i, int i2) {
            LinearLayoutManager linearLayoutManagerOo0oOO0 = OooO0o.this.oo0oOO0();
            int iOOO00O = i < 0 ? linearLayoutManagerOo0oOO0.oOO00O() : linearLayoutManagerOo0oOO0.o00O00o0();
            OooO0o.this.o00000O = this.OooO00o.Oooo0OO(iOOO00O);
            this.OooO0O0.setText(this.OooO00o.Oooo0o0(iOOO00O));
        }
    }

    public class OooO00o implements View.OnClickListener {
        public final /* synthetic */ com.google.android.material.datepicker.OooO OooOOoo;

        public OooO00o(com.google.android.material.datepicker.OooO oooO) {
            this.OooOOoo = oooO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iO00O00o0 = OooO0o.this.oo0oOO0().o00O00o0() - 1;
            if (iO00O00o0 >= 0) {
                OooO0o.this.o00O0o00(this.OooOOoo.Oooo0OO(iO00O00o0));
            }
        }
    }

    public class OooO0O0 implements Runnable {
        public final /* synthetic */ int OooOOoo;

        public OooO0O0(int i) {
            this.OooOOoo = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            OooO0o.this.o0000Ooo.oooo00o(this.OooOOoo);
        }
    }

    public class OooO0OO extends C0918OoooOOo {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000oo0(null);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0o$OooO0Oo, reason: case insensitive filesystem */
    public class C0384OooO0Oo extends C0938Ot {
        public final /* synthetic */ int Oooo;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0384OooO0Oo(Context context, int i, boolean z, int i2) {
            super(context, i, z);
            this.Oooo = i2;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void o000ooOO(@InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO, @InterfaceC1485da int[] iArr) {
            if (this.Oooo == 0) {
                iArr[0] = OooO0o.this.o0000Ooo.getWidth();
                iArr[1] = OooO0o.this.o0000Ooo.getWidth();
            } else {
                iArr[0] = OooO0o.this.o0000Ooo.getHeight();
                iArr[1] = OooO0o.this.o0000Ooo.getHeight();
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0o$OooO0o, reason: collision with other inner class name */
    public class C0053OooO0o extends C0918OoooOOo {
        public C0053OooO0o() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.oooo00o(false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0o$OooO0o0, reason: case insensitive filesystem */
    public class C0385OooO0o0 implements OooOOO0 {
        public C0385OooO0o0() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.OooO0o.OooOOO0
        public void OooO00o(long j) {
            if (OooO0o.this.o00000.OooOO0o().OooOOo0(j)) {
                OooO0o.this.o000000o.OooOo0O(j);
                Iterator<AbstractC1225Zb<S>> it = OooO0o.this.o000000.iterator();
                while (it.hasNext()) {
                    it.next().OooO0O0(OooO0o.this.o000000o.OooOo0());
                }
                OooO0o.this.o0000Ooo.getAdapter().OooOOO0();
                if (OooO0o.this.o00000o0 != null) {
                    OooO0o.this.o00000o0.getAdapter().OooOOO0();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0o$OooO0oO, reason: case insensitive filesystem */
    public class C0386OooO0oO extends RecyclerView.OooOOOO {
        public final Calendar OooO00o = WE.OooOo();
        public final Calendar OooO0O0 = WE.OooOo();

        public C0386OooO0oO() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OooOOOO
        public void OooO(@InterfaceC1485da Canvas canvas, @InterfaceC1485da RecyclerView recyclerView, @InterfaceC1485da RecyclerView.C0330OooOooO c0330OooOooO) {
            if ((recyclerView.getAdapter() instanceof com.google.android.material.datepicker.OooOO0) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                com.google.android.material.datepicker.OooOO0 oooOO0 = (com.google.android.material.datepicker.OooOO0) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C2060ld<Long, Long> c2060ld : OooO0o.this.o000000o.OooO0o0()) {
                    Long l = c2060ld.OooO00o;
                    if (l != null && c2060ld.OooO0O0 != null) {
                        this.OooO00o.setTimeInMillis(l.longValue());
                        this.OooO0O0.setTimeInMillis(c2060ld.OooO0O0.longValue());
                        int iOooo0o0 = oooOO0.Oooo0o0(this.OooO00o.get(1));
                        int iOooo0o1 = oooOO0.Oooo0o0(this.OooO0O0.get(1));
                        View viewOooo0oo = gridLayoutManager.Oooo0oo(iOooo0o0);
                        View viewOooo0oo2 = gridLayoutManager.Oooo0oo(iOooo0o1);
                        int iO00OOOo = iOooo0o0 / gridLayoutManager.o00OOOo();
                        int iO00OOOo2 = iOooo0o1 / gridLayoutManager.o00OOOo();
                        int i = iO00OOOo;
                        while (i <= iO00OOOo2) {
                            View viewOooo0oo3 = gridLayoutManager.Oooo0oo(gridLayoutManager.o00OOOo() * i);
                            if (viewOooo0oo3 != null) {
                                canvas.drawRect((i != iO00OOOo || viewOooo0oo == null) ? 0 : viewOooo0oo.getLeft() + (viewOooo0oo.getWidth() / 2), viewOooo0oo3.getTop() + OooO0o.this.o00000Oo.OooO0Oo.OooO0o0(), (i != iO00OOOo2 || viewOooo0oo2 == null) ? recyclerView.getWidth() : viewOooo0oo2.getLeft() + (viewOooo0oo2.getWidth() / 2), viewOooo0oo3.getBottom() - OooO0o.this.o00000Oo.OooO0Oo.OooO0O0(), OooO0o.this.o00000Oo.OooO0oo);
                            }
                            i++;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0o$OooO0oo, reason: case insensitive filesystem */
    public class C0387OooO0oo extends C0918OoooOOo {
        public C0387OooO0oo() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            OooO0o oooO0o;
            int i;
            super.OooO0oO(view, c2247o0000OOO);
            if (OooO0o.this.o0000O00.getVisibility() == 0) {
                oooO0o = OooO0o.this;
                i = C1293ak.OooOOO0.o000Oo0o;
            } else {
                oooO0o = OooO0o.this;
                i = C1293ak.OooOOO0.o000Oo00;
            }
            c2247o0000OOO.o000O0o0(oooO0o.OoooOoO(i));
        }
    }

    public class OooOO0 implements View.OnClickListener {
        public OooOO0() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OooO0o.this.o00O0o0O();
        }
    }

    public class OooOO0O implements View.OnClickListener {
        public final /* synthetic */ com.google.android.material.datepicker.OooO OooOOoo;

        public OooOO0O(com.google.android.material.datepicker.OooO oooO) {
            this.OooOOoo = oooO;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iOOO00O = OooO0o.this.oo0oOO0().oOO00O() + 1;
            if (iOOO00O < OooO0o.this.o0000Ooo.getAdapter().OooO0oO()) {
                OooO0o.this.o00O0o00(this.OooOOoo.Oooo0OO(iOOO00O));
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0o$OooOO0o, reason: case insensitive filesystem */
    public enum EnumC0388OooOO0o {
        DAY,
        YEAR
    }

    public interface OooOOO0 {
        void OooO00o(long j);
    }

    @InterfaceC5553yi
    public static int o00O0OOo(@InterfaceC1485da Context context) {
        return context.getResources().getDimensionPixelSize(C1293ak.OooO0o.o0Ooo00);
    }

    @InterfaceC1485da
    public static <T> OooO0o<T> o00O0Oo(@InterfaceC1485da InterfaceC3426oO0oo0<T> interfaceC3426oO0oo0, @InterfaceC5439ww int i, @InterfaceC1485da com.google.android.material.datepicker.OooO00o oooO00o) {
        return o00O0OoO(interfaceC3426oO0oo0, i, oooO00o, null);
    }

    public static int o00O0Oo0(@InterfaceC1485da Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C1293ak.OooO0o.o0OoooOO) + resources.getDimensionPixelOffset(C1293ak.OooO0o.o0OoooOo) + resources.getDimensionPixelOffset(C1293ak.OooO0o.o0OoooO);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C1293ak.OooO0o.o0Ooo0);
        int i = C0393OooO0oo.OooOoO0;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C1293ak.OooO0o.o0Ooo00) * i) + ((i - 1) * resources.getDimensionPixelOffset(C1293ak.OooO0o.o0Oooo)) + resources.getDimensionPixelOffset(C1293ak.OooO0o.o0OoOoo);
    }

    @InterfaceC1485da
    public static <T> OooO0o<T> o00O0OoO(@InterfaceC1485da InterfaceC3426oO0oo0<T> interfaceC3426oO0oo0, @InterfaceC5439ww int i, @InterfaceC1485da com.google.android.material.datepicker.OooO00o oooO00o, @InterfaceC0711Ka AbstractC3435oO0oo0o0 abstractC3435oO0oo0o0) {
        OooO0o<T> oooO0o = new OooO0o<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable(o0000oO, interfaceC3426oO0oo0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", oooO00o);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", abstractC3435oO0oo0o0);
        bundle.putParcelable(o000OO, oooO00o.OooOoO());
        oooO0o.o000o0O(bundle);
        return oooO0o;
    }

    @Override // androidx.fragment.app.Fragment
    public void o00000O0(@InterfaceC0711Ka Bundle bundle) {
        super.o00000O0(bundle);
        if (bundle == null) {
            bundle = OooOOo0();
        }
        this.o000000O = bundle.getInt("THEME_RES_ID_KEY");
        this.o000000o = (InterfaceC3426oO0oo0) bundle.getParcelable(o0000oO);
        this.o00000 = (com.google.android.material.datepicker.OooO00o) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.o00000O0 = (AbstractC3435oO0oo0o0) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.o00000O = (T6) bundle.getParcelable(o000OO);
    }

    @Override // androidx.fragment.app.Fragment
    @InterfaceC1485da
    public View o00000o0(@InterfaceC1485da LayoutInflater layoutInflater, @InterfaceC0711Ka ViewGroup viewGroup, @InterfaceC0711Ka Bundle bundle) {
        int i;
        int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(OooOOoo(), this.o000000O);
        this.o00000Oo = new C2871o0o000(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        T6 t6OooOoo0 = this.o00000.OooOoo0();
        if (C0390OooO0oO.o00OO(contextThemeWrapper)) {
            i = C1293ak.OooOO0O.o000OOo;
            i2 = 1;
        } else {
            i = C1293ak.OooOO0O.o0OOO0o;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        viewInflate.setMinimumHeight(o00O0Oo0(o000OoOO()));
        GridView gridView = (GridView) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00O0ooo);
        C1864jG.o000OOO(gridView, new OooO0OO());
        int iOooOo = this.o00000.OooOo();
        gridView.setAdapter((ListAdapter) (iOooOo > 0 ? new C3434oO0oo0o(iOooOo) : new C3434oO0oo0o()));
        gridView.setNumColumns(t6OooOoo0.OooOo0O);
        gridView.setEnabled(false);
        this.o0000Ooo = (RecyclerView) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OO00O);
        this.o0000Ooo.setLayoutManager(new C0384OooO0Oo(OooOOoo(), i2, false, i2));
        this.o0000Ooo.setTag(o0000OO0);
        com.google.android.material.datepicker.OooO oooO = new com.google.android.material.datepicker.OooO(contextThemeWrapper, this.o000000o, this.o00000, this.o00000O0, new C0385OooO0o0());
        this.o0000Ooo.setAdapter(oooO);
        int integer = contextThemeWrapper.getResources().getInteger(C1293ak.OooO.OoooOo0);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C1293ak.C1297OooO0oo.o00OO0O0);
        this.o00000o0 = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.o00000o0.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.o00000o0.setAdapter(new com.google.android.material.datepicker.OooOO0(this));
            this.o00000o0.OooOOOo(o00O0OO0());
        }
        if (viewInflate.findViewById(C1293ak.C1297OooO0oo.o00O0o0o) != null) {
            o00O0O0o(viewInflate, oooO);
        }
        if (!C0390OooO0oO.o00OO(contextThemeWrapper)) {
            new C0300OooOo0().OooO0O0(this.o0000Ooo);
        }
        this.o0000Ooo.o000OoOO(oooO.Oooo0o(this.o00000O));
        o00O0o0();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void o0000OoO(@InterfaceC1485da Bundle bundle) {
        super.o0000OoO(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.o000000O);
        bundle.putParcelable(o0000oO, this.o000000o);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.o00000);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.o00000O0);
        bundle.putParcelable(o000OO, this.o00000O);
    }

    @Override // com.ninja.engine.AbstractC1289ag
    @InterfaceC0711Ka
    public InterfaceC3426oO0oo0<S> o00O00Oo() {
        return this.o000000o;
    }

    public final void o00O0O0o(@InterfaceC1485da View view, @InterfaceC1485da com.google.android.material.datepicker.OooO oooO) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C1293ak.C1297OooO0oo.o00O0o0o);
        materialButton.setTag(o0000OOo);
        C1864jG.o000OOO(materialButton, new C0387OooO0oo());
        View viewFindViewById = view.findViewById(C1293ak.C1297OooO0oo.o00O0oO);
        this.o00000oO = viewFindViewById;
        viewFindViewById.setTag(o0000OO);
        View viewFindViewById2 = view.findViewById(C1293ak.C1297OooO0oo.o00O0o);
        this.o00000oo = viewFindViewById2;
        viewFindViewById2.setTag(o0000OOO);
        this.o0000 = view.findViewById(C1293ak.C1297OooO0oo.o00OO0O0);
        this.o0000O00 = view.findViewById(C1293ak.C1297OooO0oo.o00O0oo);
        o00oOOo(EnumC0388OooOO0o.DAY);
        materialButton.setText(this.o00000O.OooOoO());
        this.o0000Ooo.OooOo00(new OooO(oooO, materialButton));
        materialButton.setOnClickListener(new OooOO0());
        this.o00000oo.setOnClickListener(new OooOO0O(oooO));
        this.o00000oO.setOnClickListener(new OooO00o(oooO));
    }

    public C2871o0o000 o00O0OO() {
        return this.o00000Oo;
    }

    @InterfaceC1485da
    public final RecyclerView.OooOOOO o00O0OO0() {
        return new C0386OooO0oO();
    }

    @InterfaceC0711Ka
    public T6 o00O0OOO() {
        return this.o00000O;
    }

    public final void o00O0Ooo(int i) {
        this.o0000Ooo.post(new OooO0O0(i));
    }

    public final void o00O0o0() {
        C1864jG.o000OOO(this.o0000Ooo, new C0053OooO0o());
    }

    public void o00O0o00(T6 t6) {
        RecyclerView recyclerView;
        int i;
        com.google.android.material.datepicker.OooO oooO = (com.google.android.material.datepicker.OooO) this.o0000Ooo.getAdapter();
        int iOooo0o = oooO.Oooo0o(t6);
        int iOooo0o2 = iOooo0o - oooO.Oooo0o(this.o00000O);
        boolean z = Math.abs(iOooo0o2) > 3;
        boolean z2 = iOooo0o2 > 0;
        this.o00000O = t6;
        if (!z || !z2) {
            if (z) {
                recyclerView = this.o0000Ooo;
                i = iOooo0o + 3;
            }
            o00O0Ooo(iOooo0o);
        }
        recyclerView = this.o0000Ooo;
        i = iOooo0o - 3;
        recyclerView.o000OoOO(i);
        o00O0Ooo(iOooo0o);
    }

    public void o00O0o0O() {
        EnumC0388OooOO0o enumC0388OooOO0o = this.o00000OO;
        EnumC0388OooOO0o enumC0388OooOO0o2 = EnumC0388OooOO0o.YEAR;
        if (enumC0388OooOO0o == enumC0388OooOO0o2) {
            o00oOOo(EnumC0388OooOO0o.DAY);
        } else if (enumC0388OooOO0o == EnumC0388OooOO0o.DAY) {
            o00oOOo(enumC0388OooOO0o2);
        }
    }

    public void o00oOOo(EnumC0388OooOO0o enumC0388OooOO0o) {
        this.o00000OO = enumC0388OooOO0o;
        if (enumC0388OooOO0o == EnumC0388OooOO0o.YEAR) {
            this.o00000o0.getLayoutManager().o000o00O(((com.google.android.material.datepicker.OooOO0) this.o00000o0.getAdapter()).Oooo0o0(this.o00000O.OooOo0));
            this.o0000.setVisibility(0);
            this.o0000O00.setVisibility(8);
            this.o00000oO.setVisibility(8);
            this.o00000oo.setVisibility(8);
            return;
        }
        if (enumC0388OooOO0o == EnumC0388OooOO0o.DAY) {
            this.o0000.setVisibility(8);
            this.o0000O00.setVisibility(0);
            this.o00000oO.setVisibility(0);
            this.o00000oo.setVisibility(0);
            o00O0o00(this.o00000O);
        }
    }

    @Override // com.ninja.engine.AbstractC1289ag
    public boolean oOO00O(@InterfaceC1485da AbstractC1225Zb<S> abstractC1225Zb) {
        return super.oOO00O(abstractC1225Zb);
    }

    @InterfaceC0711Ka
    public com.google.android.material.datepicker.OooO00o oo0o0O0() {
        return this.o00000;
    }

    @InterfaceC1485da
    public LinearLayoutManager oo0oOO0() {
        return (LinearLayoutManager) this.o0000Ooo.getLayoutManager();
    }
}
