package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.search.SearchView;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0524Dm;
import com.ninja.engine.C1293ak;
import com.ninja.engine.C1523e5;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C1952k5;
import com.ninja.engine.C2109mJ;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C2667o0O0oOO0;
import com.ninja.engine.C3139oA;
import com.ninja.engine.C3292oO0O0oo0;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C3633oOOOoOoO;
import com.ninja.engine.C3734oOOoo00o;
import com.ninja.engine.C3915oOoo0O;
import com.ninja.engine.C4995q1;
import com.ninja.engine.C5013qH;
import com.ninja.engine.C5144s5;
import com.ninja.engine.H1;
import com.ninja.engine.InterfaceC0567Fb;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC1953k6;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC4936p1;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.InterfaceC5553yi;
import com.ninja.engine.Ny;
import com.ninja.engine.PH;
import com.ninja.engine.Ry;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.OooO0O0, InterfaceC4936p1 {
    public static final int OoooOOO = C1293ak.OooOOO.oO00oOO;
    public static final long o000oOoO = 100;
    public final View OooOOoo;
    public final FrameLayout OooOo;
    public final View OooOo0;
    public final ClippableRoundedCornerLayout OooOo00;
    public final View OooOo0O;
    public final FrameLayout OooOo0o;
    public final Toolbar OooOoO;
    public final MaterialToolbar OooOoO0;
    public final TextView OooOoOO;
    public final ImageButton OooOoo;
    public final EditText OooOoo0;
    public final View OooOooO;
    public final TouchObserverFrameLayout OooOooo;
    public boolean Oooo;
    public final boolean Oooo0;
    public final boolean Oooo000;
    public final com.google.android.material.search.OooO0O0 Oooo00O;

    @InterfaceC1485da
    public final C4995q1 Oooo00o;
    public final C3734oOOoo00o Oooo0O0;
    public final Set<OooO0OO> Oooo0OO;
    public int Oooo0o;

    @InterfaceC0711Ka
    public SearchBar Oooo0o0;
    public boolean Oooo0oO;
    public boolean Oooo0oo;

    @InterfaceC1485da
    public EnumC0412OooO0Oo OoooO;
    public boolean OoooO0;

    @InterfaceC3158oO0000O
    public final int OoooO00;
    public boolean OoooO0O;
    public Map<View, Integer> OoooOO0;

    public static class Behavior extends CoordinatorLayout.OooO0OO<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0OO
        /* JADX INFO: renamed from: Oooo0oO, reason: merged with bridge method [inline-methods] */
        public boolean OooOOOo(@InterfaceC1485da CoordinatorLayout coordinatorLayout, @InterfaceC1485da SearchView searchView, @InterfaceC1485da View view) {
            if (searchView.OooOooO() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public class OooO00o implements TextWatcher {
        public OooO00o() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            SearchView.this.OooOoo.setVisibility(charSequence.length() > 0 ? 0 : 8);
        }
    }

    public static class OooO0O0 extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO0O0> CREATOR = new OooO00o();
        public String OooOo0;
        public int OooOo0O;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooO0O0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO0O0 createFromParcel(Parcel parcel) {
                return new OooO0O0(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO0O0 createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new OooO0O0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO0O0[] newArray(int i) {
                return new OooO0O0[i];
            }
        }

        public OooO0O0(Parcel parcel) {
            this(parcel, null);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.OooOo0);
            parcel.writeInt(this.OooOo0O);
        }

        public OooO0O0(Parcel parcel, @InterfaceC0711Ka ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readString();
            this.OooOo0O = parcel.readInt();
        }

        public OooO0O0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public interface OooO0OO {
        void OooO00o(@InterfaceC1485da SearchView searchView, @InterfaceC1485da EnumC0412OooO0Oo enumC0412OooO0Oo, @InterfaceC1485da EnumC0412OooO0Oo enumC0412OooO0Oo2);
    }

    /* JADX INFO: renamed from: com.google.android.material.search.SearchView$OooO0Oo, reason: case insensitive filesystem */
    public enum EnumC0412OooO0Oo {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    public SearchView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public static /* synthetic */ boolean Oooo0o(View view, MotionEvent motionEvent) {
        return true;
    }

    public static /* synthetic */ C2109mJ Oooo0o0(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2, View view, C2109mJ c2109mJ) {
        marginLayoutParams.leftMargin = i + c2109mJ.OooOOOo();
        marginLayoutParams.rightMargin = i2 + c2109mJ.OooOOo0();
        return c2109mJ;
    }

    @InterfaceC0711Ka
    private Window getActivityWindow() {
        Activity activityOooO00o = C3292oO0O0oo0.OooO00o(getContext());
        if (activityOooO00o == null) {
            return null;
        }
        return activityOooO00o.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.Oooo0o0;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(C1293ak.OooO0o.o0OO0);
    }

    @InterfaceC5553yi
    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", C0524Dm.OooO0OO);
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z) {
        this.OooOo0O.setVisibility(z ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        C3734oOOoo00o c3734oOOoo00o = this.Oooo0O0;
        if (c3734oOOoo00o == null || this.OooOo0 == null) {
            return;
        }
        this.OooOo0.setBackgroundColor(c3734oOOoo00o.OooO0o0(this.OoooO00, f));
    }

    private void setUpHeaderLayout(int i) {
        if (i != -1) {
            OooOOo(LayoutInflater.from(getContext()).inflate(i, (ViewGroup) this.OooOo0o, false));
        }
    }

    private void setUpStatusBarSpacer(@InterfaceC5553yi int i) {
        if (this.OooOo0O.getLayoutParams().height != i) {
            this.OooOo0O.getLayoutParams().height = i;
            this.OooOo0O.requestLayout();
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0OO() {
        if (OooOoOO()) {
            return;
        }
        C2667o0O0oOO0 c2667o0O0oOO0OoooO0O = this.Oooo00O.OoooO0O();
        if (Build.VERSION.SDK_INT < 34 || this.Oooo0o0 == null || c2667o0O0oOO0OoooO0O == null) {
            OooOo0O();
        } else {
            this.Oooo00O.OooOOOo();
        }
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o() {
        if (OooOoOO() || this.Oooo0o0 == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.Oooo00O.OooOOOO();
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0o0(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        if (OooOoOO() || this.Oooo0o0 == null || Build.VERSION.SDK_INT < 34) {
            return;
        }
        this.Oooo00O.OooooOo(c2667o0O0oOO0);
    }

    @Override // com.ninja.engine.InterfaceC4936p1
    public void OooO0oO(@InterfaceC1485da C2667o0O0oOO0 c2667o0O0oOO0) {
        if (OooOoOO() || this.Oooo0o0 == null) {
            return;
        }
        this.Oooo00O.OoooOoo(c2667o0O0oOO0);
    }

    public void OooOOo(@InterfaceC1485da View view) {
        this.OooOo0o.addView(view);
        this.OooOo0o.setVisibility(0);
    }

    public void OooOOoo(@InterfaceC1485da OooO0OO oooO0OO) {
        this.Oooo0OO.add(oooO0OO);
    }

    public boolean OooOo() {
        return this.Oooo0o == 48;
    }

    public void OooOo0() {
        this.OooOoo0.setText("");
    }

    public void OooOo00() {
        this.OooOoo0.post(new Runnable() { // from class: com.ninja.engine.ip
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.Oooo00O();
            }
        });
    }

    public void OooOo0O() {
        if (this.OoooO.equals(EnumC0412OooO0Oo.HIDDEN) || this.OoooO.equals(EnumC0412OooO0Oo.HIDING)) {
            return;
        }
        this.Oooo00O.Oooo0o();
    }

    public void OooOo0o(@InterfaceC1953k6 int i) {
        this.OooOoO0.OooOoO(i);
    }

    public boolean OooOoO() {
        return this.Oooo;
    }

    public boolean OooOoO0() {
        return this.Oooo0oO;
    }

    public final boolean OooOoOO() {
        return this.OoooO.equals(EnumC0412OooO0Oo.HIDDEN) || this.OoooO.equals(EnumC0412OooO0Oo.HIDING);
    }

    public final boolean OooOoo(@InterfaceC1485da Toolbar toolbar) {
        return C3603oOOOOoO.OooOOo0(toolbar.getNavigationIcon()) instanceof C3633oOOOoOoO;
    }

    public boolean OooOoo0() {
        return this.Oooo0oo;
    }

    public boolean OooOooO() {
        return this.Oooo0o0 != null;
    }

    public boolean OooOooo() {
        return this.OoooO.equals(EnumC0412OooO0Oo.SHOWN) || this.OoooO.equals(EnumC0412OooO0Oo.SHOWING);
    }

    public final /* synthetic */ void Oooo(View view) {
        Oooooo0();
    }

    public final /* synthetic */ void Oooo0(View view) {
        OooOo0O();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean Oooo000() {
        return this.OoooO0;
    }

    public final /* synthetic */ void Oooo00O() {
        this.OooOoo0.clearFocus();
        SearchBar searchBar = this.Oooo0o0;
        if (searchBar != null) {
            searchBar.requestFocus();
        }
        C5013qH.OooOOo(this.OooOoo0, this.OoooO0);
    }

    public final /* synthetic */ void Oooo00o() {
        if (this.OooOoo0.requestFocus()) {
            this.OooOoo0.sendAccessibilityEvent(8);
        }
        C5013qH.OooOoo(this.OooOoo0, this.OoooO0);
    }

    public final /* synthetic */ void Oooo0O0(View view) {
        OooOo0();
        OoooOO0();
    }

    public final /* synthetic */ boolean Oooo0OO(View view, MotionEvent motionEvent) {
        if (!OooOo()) {
            return false;
        }
        OooOo00();
        return false;
    }

    public final /* synthetic */ C2109mJ Oooo0oO(View view, C2109mJ c2109mJ) {
        int iOooOOo = c2109mJ.OooOOo();
        setUpStatusBarSpacer(iOooOOo);
        if (!this.OoooO0O) {
            setStatusBarSpacerEnabledInternal(iOooOOo > 0);
        }
        return c2109mJ;
    }

    public final /* synthetic */ C2109mJ Oooo0oo(View view, C2109mJ c2109mJ, C5013qH.C5015OooO0o0 c5015OooO0o0) {
        boolean zOooOOoo = C5013qH.OooOOoo(this.OooOoO0);
        this.OooOoO0.setPadding((zOooOOoo ? c5015OooO0o0.OooO0OO : c5015OooO0o0.OooO00o) + c2109mJ.OooOOOo(), c5015OooO0o0.OooO0O0, (zOooOOoo ? c5015OooO0o0.OooO00o : c5015OooO0o0.OooO0OO) + c2109mJ.OooOOo0(), c5015OooO0o0.OooO0Oo);
        return c2109mJ;
    }

    public void OoooO() {
        this.OooOoo0.postDelayed(new Runnable() { // from class: com.ninja.engine.lp
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.Oooo00o();
            }
        }, 100L);
    }

    public void OoooO0(@InterfaceC1485da View view) {
        this.OooOo0o.removeView(view);
        if (this.OooOo0o.getChildCount() == 0) {
            this.OooOo0o.setVisibility(8);
        }
    }

    public void OoooO00() {
        this.OooOo0o.removeAllViews();
        this.OooOo0o.setVisibility(8);
    }

    public void OoooO0O(@InterfaceC1485da OooO0OO oooO0OO) {
        this.Oooo0OO.remove(oooO0OO);
    }

    public void OoooOO0() {
        if (this.Oooo) {
            OoooO();
        }
    }

    public final void OoooOOO(boolean z, boolean z2) {
        if (z2) {
            this.OooOoO0.setNavigationIcon((Drawable) null);
            return;
        }
        this.OooOoO0.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.hp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.Oooo0(view);
            }
        });
        if (z) {
            C3633oOOOoOoO c3633oOOOoOoO = new C3633oOOOoOoO(getContext());
            c3633oOOOoOoO.OooOOOo(H1.OooO0Oo(this, C1293ak.OooO0OO.o00OOOoO));
            this.OooOoO0.setNavigationIcon(c3633oOOOoOoO);
        }
    }

    public final void OoooOOo() {
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    public final void OoooOo0() {
        this.OooOoo.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.jp
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.Oooo0O0(view);
            }
        });
        this.OooOoo0.addTextChangedListener(new OooO00o());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void OoooOoO() {
        this.OooOooo.setOnTouchListener(new View.OnTouchListener() { // from class: com.ninja.engine.rp
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.OooOOoo.Oooo0OO(view, motionEvent);
            }
        });
    }

    public final void OoooOoo() {
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.OooOooO.getLayoutParams();
        final int i = marginLayoutParams.leftMargin;
        final int i2 = marginLayoutParams.rightMargin;
        C1864jG.o000oo0o(this.OooOooO, new InterfaceC0567Fb() { // from class: com.ninja.engine.kp
            @Override // com.ninja.engine.InterfaceC0567Fb
            public final C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
                return SearchView.Oooo0o0(marginLayoutParams, i, i2, view, c2109mJ);
            }
        });
    }

    public final void Ooooo00(@InterfaceC5439ww int i, String str, String str2) {
        if (i != -1) {
            Ny.OooOooO(this.OooOoo0, i);
        }
        this.OooOoo0.setText(str);
        this.OooOoo0.setHint(str2);
    }

    public final void Ooooo0o() {
        OooooOo();
        OoooOoo();
        OooooOO();
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void OooooO0() {
        this.OooOo00.setOnTouchListener(new View.OnTouchListener() { // from class: com.ninja.engine.qp
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return SearchView.Oooo0o(view, motionEvent);
            }
        });
    }

    public final void OooooOO() {
        setUpStatusBarSpacer(getStatusBarHeight());
        C1864jG.o000oo0o(this.OooOo0O, new InterfaceC0567Fb() { // from class: com.ninja.engine.np
            @Override // com.ninja.engine.InterfaceC0567Fb
            public final C2109mJ OooO00o(View view, C2109mJ c2109mJ) {
                return this.OooO00o.Oooo0oO(view, c2109mJ);
            }
        });
    }

    public final void OooooOo() {
        C5013qH.OooO0oo(this.OooOoO0, new C5013qH.InterfaceC5014OooO0Oo() { // from class: com.ninja.engine.mp
            @Override // com.ninja.engine.C5013qH.InterfaceC5014OooO0Oo
            public final C2109mJ OooO00o(View view, C2109mJ c2109mJ, C5013qH.C5015OooO0o0 c5015OooO0o0) {
                return this.OooO00o.Oooo0oo(view, c2109mJ, c5015OooO0o0);
            }
        });
    }

    @SuppressLint({"InlinedApi"})
    public final void Oooooo(ViewGroup viewGroup, boolean z) {
        int iIntValue;
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != this) {
                if (childAt.findViewById(this.OooOo00.getId()) != null) {
                    Oooooo((ViewGroup) childAt, z);
                } else {
                    Map<View, Integer> map = this.OoooOO0;
                    if (z) {
                        map.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        iIntValue = 4;
                    } else if (map != null && map.containsKey(childAt)) {
                        iIntValue = this.OoooOO0.get(childAt).intValue();
                    }
                    C1864jG.o000o0O(childAt, iIntValue);
                }
            }
        }
    }

    public void Oooooo0() {
        if (this.OoooO.equals(EnumC0412OooO0Oo.SHOWN) || this.OoooO.equals(EnumC0412OooO0Oo.SHOWING)) {
            return;
        }
        this.Oooo00O.OoooOoO();
    }

    public final void OoooooO(@InterfaceC1485da EnumC0412OooO0Oo enumC0412OooO0Oo) {
        if (this.Oooo0o0 == null || !this.Oooo0) {
            return;
        }
        if (enumC0412OooO0Oo.equals(EnumC0412OooO0Oo.SHOWN)) {
            this.Oooo00o.OooO0OO();
        } else if (enumC0412OooO0Oo.equals(EnumC0412OooO0Oo.HIDDEN)) {
            this.Oooo00o.OooO0o();
        }
    }

    public final void Ooooooo() {
        MaterialToolbar materialToolbar = this.OooOoO0;
        if (materialToolbar == null || OooOoo(materialToolbar)) {
            return;
        }
        int defaultNavigationIconResource = getDefaultNavigationIconResource();
        if (this.Oooo0o0 == null) {
            this.OooOoO0.setNavigationIcon(defaultNavigationIconResource);
            return;
        }
        Drawable drawableOooOOo = C3603oOOOOoO.OooOOo(C2503o00o0o0O.OooO0O0(getContext(), defaultNavigationIconResource).mutate());
        if (this.OooOoO0.getNavigationIconTint() != null) {
            C3603oOOOOoO.OooOOO(drawableOooOOo, this.OooOoO0.getNavigationIconTint().intValue());
        }
        this.OooOoO0.setNavigationIcon(new C3915oOoo0O(this.Oooo0o0.getNavigationIcon(), drawableOooOOo));
        o0OoOo0();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.Oooo000) {
            this.OooOooo.addView(view, i, layoutParams);
        } else {
            super.addView(view, i, layoutParams);
        }
    }

    @PH
    public C1523e5 getBackHelper() {
        return this.Oooo00O.OooOOo();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.OooO0O0
    @InterfaceC1485da
    public CoordinatorLayout.OooO0OO<SearchView> getBehavior() {
        return new Behavior();
    }

    @InterfaceC1485da
    public EnumC0412OooO0Oo getCurrentTransitionState() {
        return this.OoooO;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC3612oOOOo00
    public int getDefaultNavigationIconResource() {
        return C1293ak.C1296OooO0oO.o0000O00;
    }

    @InterfaceC1485da
    public EditText getEditText() {
        return this.OooOoo0;
    }

    @InterfaceC0711Ka
    public CharSequence getHint() {
        return this.OooOoo0.getHint();
    }

    @InterfaceC1485da
    public TextView getSearchPrefix() {
        return this.OooOoOO;
    }

    @InterfaceC0711Ka
    public CharSequence getSearchPrefixText() {
        return this.OooOoOO.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.Oooo0o;
    }

    @InterfaceC1485da
    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.OooOoo0.getText();
    }

    @InterfaceC1485da
    public Toolbar getToolbar() {
        return this.OooOoO0;
    }

    public final void o000oOoO(@InterfaceC1485da EnumC0412OooO0Oo enumC0412OooO0Oo, boolean z) {
        boolean z2;
        if (this.OoooO.equals(enumC0412OooO0Oo)) {
            return;
        }
        if (z) {
            if (enumC0412OooO0Oo != EnumC0412OooO0Oo.SHOWN) {
                z2 = enumC0412OooO0Oo != EnumC0412OooO0Oo.HIDDEN;
            }
            setModalForAccessibility(z2);
        }
        EnumC0412OooO0Oo enumC0412OooO0Oo2 = this.OoooO;
        this.OoooO = enumC0412OooO0Oo;
        Iterator it = new LinkedHashSet(this.Oooo0OO).iterator();
        while (it.hasNext()) {
            ((OooO0OO) it.next()).OooO00o(this, enumC0412OooO0Oo2, enumC0412OooO0Oo);
        }
        OoooooO(enumC0412OooO0Oo);
    }

    public final void o0OoOo0() {
        ImageButton imageButtonOooO0o0 = C3139oA.OooO0o0(this.OooOoO0);
        if (imageButtonOooO0o0 == null) {
            return;
        }
        int i = this.OooOo00.getVisibility() == 0 ? 1 : 0;
        Drawable drawableOooOOo0 = C3603oOOOOoO.OooOOo0(imageButtonOooO0o0.getDrawable());
        if (drawableOooOOo0 instanceof C3633oOOOoOoO) {
            ((C3633oOOOoOoO) drawableOooOOo0).OooOOoo(i);
        }
        if (drawableOooOOo0 instanceof C3915oOoo0O) {
            ((C3915oOoo0O) drawableOooOOo0).OooO00o(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1952k5.OooO0o0(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ooOO();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof OooO0O0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO0O0 oooO0O0 = (OooO0O0) parcelable;
        super.onRestoreInstanceState(oooO0O0.OooO00o());
        setText(oooO0O0.OooOo0);
        setVisible(oooO0O0.OooOo0O == 0);
    }

    @Override // android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        OooO0O0 oooO0O0 = new OooO0O0(super.onSaveInstanceState());
        Editable text = getText();
        oooO0O0.OooOo0 = text == null ? null : text.toString();
        oooO0O0.OooOo0O = this.OooOo00.getVisibility();
        return oooO0O0;
    }

    public void ooOO() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.Oooo0o = activityWindow.getAttributes().softInputMode;
        }
    }

    public void setAnimatedNavigationIcon(boolean z) {
        this.Oooo0oO = z;
    }

    public void setAutoShowKeyboard(boolean z) {
        this.Oooo = z;
    }

    @Override // android.view.View
    @InterfaceC1300am(21)
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(@InterfaceC1513dw int i) {
        this.OooOoo0.setHint(i);
    }

    public void setMenuItemsAnimated(boolean z) {
        this.Oooo0oo = z;
    }

    public void setModalForAccessibility(boolean z) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z) {
            this.OoooOO0 = new HashMap(viewGroup.getChildCount());
        }
        Oooooo(viewGroup, z);
        if (z) {
            return;
        }
        this.OoooOO0 = null;
    }

    public void setOnMenuItemClickListener(@InterfaceC0711Ka Toolbar.InterfaceC0211OooO0oo interfaceC0211OooO0oo) {
        this.OooOoO0.setOnMenuItemClickListener(interfaceC0211OooO0oo);
    }

    public void setSearchPrefixText(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoOO.setText(charSequence);
        this.OooOoOO.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setStatusBarSpacerEnabled(boolean z) {
        this.OoooO0O = true;
        setStatusBarSpacerEnabledInternal(z);
    }

    public void setText(@InterfaceC1513dw int i) {
        this.OooOoo0.setText(i);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z) {
        this.OooOoO0.setTouchscreenBlocksFocus(z);
    }

    public void setTransitionState(@InterfaceC1485da EnumC0412OooO0Oo enumC0412OooO0Oo) {
        o000oOoO(enumC0412OooO0Oo, true);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public void setUseWindowInsetsController(boolean z) {
        this.OoooO0 = z;
    }

    public void setVisible(boolean z) {
        boolean z2 = this.OooOo00.getVisibility() == 0;
        this.OooOo00.setVisibility(z ? 0 : 8);
        o0OoOo0();
        o000oOoO(z ? EnumC0412OooO0Oo.SHOWN : EnumC0412OooO0Oo.HIDDEN, z2 != z);
    }

    public void setupWithSearchBar(@InterfaceC0711Ka SearchBar searchBar) {
        this.Oooo0o0 = searchBar;
        this.Oooo00O.OoooOOo(searchBar);
        if (searchBar != null) {
            searchBar.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.op
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.Oooo(view);
                }
            });
            if (Build.VERSION.SDK_INT >= 34) {
                try {
                    searchBar.setHandwritingDelegatorCallback(new Runnable() { // from class: com.ninja.engine.pp
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.Oooooo0();
                        }
                    });
                    this.OooOoo0.setIsHandwritingDelegate(true);
                } catch (LinkageError unused) {
                }
            }
        }
        Ooooooo();
        OoooOOo();
        OoooooO(getCurrentTransitionState());
    }

    public SearchView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C1293ak.OooO0OO.o0o0OOoO);
    }

    public void setHint(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoo0.setHint(charSequence);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(@InterfaceC0711Ka CharSequence charSequence) {
        this.OooOoo0.setText(charSequence);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        int i2 = OoooOOO;
        super(C5144s5.OooO0OO(context, attributeSet, i, i2), attributeSet, i);
        this.Oooo00o = new C4995q1(this);
        this.Oooo0OO = new LinkedHashSet();
        this.Oooo0o = 16;
        this.OoooO = EnumC0412OooO0Oo.HIDDEN;
        Context context2 = getContext();
        TypedArray typedArrayOooOO0O = Ry.OooOO0O(context2, attributeSet, C1293ak.OooOOOO.oOoOoo, i, i2, new int[0]);
        this.OoooO00 = typedArrayOooOO0O.getColor(C1293ak.OooOOOO.oOoo00o0, 0);
        int resourceId = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOoo0O0, -1);
        int resourceId2 = typedArrayOooOO0O.getResourceId(C1293ak.OooOOOO.oOooooo0, -1);
        String string = typedArrayOooOO0O.getString(C1293ak.OooOOOO.oOoo0000);
        String string2 = typedArrayOooOO0O.getString(C1293ak.OooOOOO.oOoo000);
        String string3 = typedArrayOooOO0O.getString(C1293ak.OooOOOO.oOoo0OOo);
        boolean z = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoo0o00, false);
        this.Oooo0oO = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoo00O0, true);
        this.Oooo0oo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoo00, true);
        boolean z2 = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoo0O0O, false);
        this.Oooo = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoo00OO, true);
        this.Oooo0 = typedArrayOooOO0O.getBoolean(C1293ak.OooOOOO.oOoo00Oo, true);
        typedArrayOooOO0O.recycle();
        LayoutInflater.from(context2).inflate(C1293ak.OooOO0O.o0000oO, this);
        this.Oooo000 = true;
        this.OooOOoo = findViewById(C1293ak.C1297OooO0oo.o00OoO0o);
        this.OooOo00 = (ClippableRoundedCornerLayout) findViewById(C1293ak.C1297OooO0oo.o00OoO0);
        this.OooOo0 = findViewById(C1293ak.C1297OooO0oo.o00Oo0o0);
        this.OooOo0O = findViewById(C1293ak.C1297OooO0oo.o00OoOO0);
        this.OooOo0o = (FrameLayout) findViewById(C1293ak.C1297OooO0oo.o00OoO00);
        this.OooOo = (FrameLayout) findViewById(C1293ak.C1297OooO0oo.o00OoOOO);
        this.OooOoO0 = (MaterialToolbar) findViewById(C1293ak.C1297OooO0oo.o00OoOO);
        this.OooOoO = (Toolbar) findViewById(C1293ak.C1297OooO0oo.o0oOO);
        this.OooOoOO = (TextView) findViewById(C1293ak.C1297OooO0oo.o00OoO);
        this.OooOoo0 = (EditText) findViewById(C1293ak.C1297OooO0oo.o00Oo);
        this.OooOoo = (ImageButton) findViewById(C1293ak.C1297OooO0oo.o00Oo0o);
        this.OooOooO = findViewById(C1293ak.C1297OooO0oo.o00Oo0oo);
        this.OooOooo = (TouchObserverFrameLayout) findViewById(C1293ak.C1297OooO0oo.o00Oo0oO);
        this.Oooo00O = new com.google.android.material.search.OooO0O0(this);
        this.Oooo0O0 = new C3734oOOoo00o(context2);
        OooooO0();
        OoooOOo();
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        Ooooo00(resourceId2, string, string2);
        OoooOOO(z, z2);
        OoooOo0();
        OoooOoO();
        Ooooo0o();
    }
}
