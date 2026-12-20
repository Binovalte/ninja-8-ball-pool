package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0OoO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class C4214oo0O0OoO extends TabHost implements TabHost.OnTabChangeListener {
    public final ArrayList<OooO0OO> OooOOoo;
    public TabHost.OnTabChangeListener OooOo;
    public Context OooOo0;
    public FrameLayout OooOo00;
    public FragmentManager OooOo0O;
    public int OooOo0o;
    public boolean OooOoO;
    public OooO0OO OooOoO0;

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0OoO$OooO00o */
    public static class OooO00o implements TabHost.TabContentFactory {
        public final Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // android.widget.TabHost.TabContentFactory
        public View createTabContent(String str) {
            View view = new View(this.OooO00o);
            view.setMinimumWidth(0);
            view.setMinimumHeight(0);
            return view;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0OoO$OooO0O0 */
    public static class OooO0O0 extends View.BaseSavedState {
        public static final Parcelable.Creator<OooO0O0> CREATOR = new OooO00o();
        public String OooOOoo;

        /* JADX INFO: renamed from: com.ninja.engine.oo0O0OoO$OooO0O0$OooO00o */
        public class OooO00o implements Parcelable.Creator<OooO0O0> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO0O0 createFromParcel(Parcel parcel) {
                return new OooO0O0(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO0O0[] newArray(int i) {
                return new OooO0O0[i];
            }
        }

        public OooO0O0(Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readString();
        }

        @InterfaceC1485da
        public String toString() {
            return "FragmentTabHost.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " curTab=" + this.OooOOoo + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.OooOOoo);
        }

        public OooO0O0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0OoO$OooO0OO */
    public static final class OooO0OO {

        @InterfaceC1485da
        public final String OooO00o;

        @InterfaceC1485da
        public final Class<?> OooO0O0;

        @InterfaceC0711Ka
        public final Bundle OooO0OO;
        public Fragment OooO0Oo;

        public OooO0OO(@InterfaceC1485da String str, @InterfaceC1485da Class<?> cls, @InterfaceC0711Ka Bundle bundle) {
            this.OooO00o = str;
            this.OooO0O0 = cls;
            this.OooO0OO = bundle;
        }
    }

    @Deprecated
    public C4214oo0O0OoO(@InterfaceC1485da Context context) {
        super(context, null);
        this.OooOOoo = new ArrayList<>();
        OooO0o(context, null);
    }

    @Deprecated
    public void OooO00o(@InterfaceC1485da TabHost.TabSpec tabSpec, @InterfaceC1485da Class<?> cls, @InterfaceC0711Ka Bundle bundle) {
        tabSpec.setContent(new OooO00o(this.OooOo0));
        String tag = tabSpec.getTag();
        OooO0OO oooO0OO = new OooO0OO(tag, cls, bundle);
        if (this.OooOoO) {
            Fragment fragmentO00oO0o = this.OooOo0O.o00oO0o(tag);
            oooO0OO.OooO0Oo = fragmentO00oO0o;
            if (fragmentO00oO0o != null && !fragmentO00oO0o.o00ooo()) {
                androidx.fragment.app.OooOO0 OooOo0 = this.OooOo0O.OooOo0();
                OooOo0.OooOo0O(oooO0OO.OooO0Oo);
                OooOo0.OooOOo0();
            }
        }
        this.OooOOoo.add(oooO0OO);
        addTab(tabSpec);
    }

    @InterfaceC0711Ka
    public final androidx.fragment.app.OooOO0 OooO0O0(@InterfaceC0711Ka String str, @InterfaceC0711Ka androidx.fragment.app.OooOO0 oooOO0) {
        Fragment fragment;
        OooO0OO oooO0OOOooO0o0 = OooO0o0(str);
        if (this.OooOoO0 != oooO0OOOooO0o0) {
            if (oooOO0 == null) {
                oooOO0 = this.OooOo0O.OooOo0();
            }
            OooO0OO oooO0OO = this.OooOoO0;
            if (oooO0OO != null && (fragment = oooO0OO.OooO0Oo) != null) {
                oooOO0.OooOo0O(fragment);
            }
            if (oooO0OOOooO0o0 != null) {
                Fragment fragment2 = oooO0OOOooO0o0.OooO0Oo;
                if (fragment2 == null) {
                    Fragment fragmentOooO00o = this.OooOo0O.o00000().OooO00o(this.OooOo0.getClassLoader(), oooO0OOOooO0o0.OooO0O0.getName());
                    oooO0OOOooO0o0.OooO0Oo = fragmentOooO00o;
                    fragmentOooO00o.o000o0O(oooO0OOOooO0o0.OooO0OO);
                    oooOO0.OooO0oO(this.OooOo0o, oooO0OOOooO0o0.OooO0Oo, oooO0OOOooO0o0.OooO00o);
                } else {
                    oooOO0.OooOOOo(fragment2);
                }
            }
            this.OooOoO0 = oooO0OOOooO0o0;
        }
        return oooOO0;
    }

    public final void OooO0OO() {
        if (this.OooOo00 == null) {
            FrameLayout frameLayout = (FrameLayout) findViewById(this.OooOo0o);
            this.OooOo00 = frameLayout;
            if (frameLayout != null) {
                return;
            }
            throw new IllegalStateException("No tab content FrameLayout found for id " + this.OooOo0o);
        }
    }

    public final void OooO0Oo(Context context) {
        if (findViewById(android.R.id.tabs) == null) {
            LinearLayout linearLayout = new LinearLayout(context);
            linearLayout.setOrientation(1);
            addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
            TabWidget tabWidget = new TabWidget(context);
            tabWidget.setId(android.R.id.tabs);
            tabWidget.setOrientation(0);
            linearLayout.addView(tabWidget, new LinearLayout.LayoutParams(-1, -2, 0.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setId(android.R.id.tabcontent);
            linearLayout.addView(frameLayout, new LinearLayout.LayoutParams(0, 0, 0.0f));
            FrameLayout frameLayout2 = new FrameLayout(context);
            this.OooOo00 = frameLayout2;
            frameLayout2.setId(this.OooOo0o);
            linearLayout.addView(frameLayout2, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
    }

    public final void OooO0o(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.inflatedId}, 0, 0);
        this.OooOo0o = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        super.setOnTabChangedListener(this);
    }

    @InterfaceC0711Ka
    public final OooO0OO OooO0o0(String str) {
        int size = this.OooOOoo.size();
        for (int i = 0; i < size; i++) {
            OooO0OO oooO0OO = this.OooOOoo.get(i);
            if (oooO0OO.OooO00o.equals(str)) {
                return oooO0OO;
            }
        }
        return null;
    }

    @Deprecated
    public void OooO0oO(@InterfaceC1485da Context context, @InterfaceC1485da FragmentManager fragmentManager) {
        OooO0Oo(context);
        super.setup();
        this.OooOo0 = context;
        this.OooOo0O = fragmentManager;
        OooO0OO();
    }

    @Deprecated
    public void OooO0oo(@InterfaceC1485da Context context, @InterfaceC1485da FragmentManager fragmentManager, int i) {
        OooO0Oo(context);
        super.setup();
        this.OooOo0 = context;
        this.OooOo0O = fragmentManager;
        this.OooOo0o = i;
        OooO0OO();
        this.OooOo00.setId(i);
        if (getId() == -1) {
            setId(android.R.id.tabhost);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String currentTabTag = getCurrentTabTag();
        int size = this.OooOOoo.size();
        androidx.fragment.app.OooOO0 OooOo0 = null;
        for (int i = 0; i < size; i++) {
            OooO0OO oooO0OO = this.OooOOoo.get(i);
            Fragment fragmentO00oO0o = this.OooOo0O.o00oO0o(oooO0OO.OooO00o);
            oooO0OO.OooO0Oo = fragmentO00oO0o;
            if (fragmentO00oO0o != null && !fragmentO00oO0o.o00ooo()) {
                if (oooO0OO.OooO00o.equals(currentTabTag)) {
                    this.OooOoO0 = oooO0OO;
                } else {
                    if (OooOo0 == null) {
                        OooOo0 = this.OooOo0O.OooOo0();
                    }
                    OooOo0.OooOo0O(oooO0OO.OooO0Oo);
                }
            }
        }
        this.OooOoO = true;
        androidx.fragment.app.OooOO0 oooOO0OooO0O0 = OooO0O0(currentTabTag, OooOo0);
        if (oooOO0OooO0O0 != null) {
            oooOO0OooO0O0.OooOOo0();
            this.OooOo0O.o00Oo0();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @Deprecated
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.OooOoO = false;
    }

    @Override // android.view.View
    @Deprecated
    public void onRestoreInstanceState(@SuppressLint({"UnknownNullness"}) Parcelable parcelable) {
        if (!(parcelable instanceof OooO0O0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO0O0 oooO0O0 = (OooO0O0) parcelable;
        super.onRestoreInstanceState(oooO0O0.getSuperState());
        setCurrentTabByTag(oooO0O0.OooOOoo);
    }

    @Override // android.view.View
    @InterfaceC1485da
    @Deprecated
    public Parcelable onSaveInstanceState() {
        OooO0O0 oooO0O0 = new OooO0O0(super.onSaveInstanceState());
        oooO0O0.OooOOoo = getCurrentTabTag();
        return oooO0O0;
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    @Deprecated
    public void onTabChanged(@InterfaceC0711Ka String str) {
        androidx.fragment.app.OooOO0 oooOO0OooO0O0;
        if (this.OooOoO && (oooOO0OooO0O0 = OooO0O0(str, null)) != null) {
            oooOO0OooO0O0.OooOOo0();
        }
        TabHost.OnTabChangeListener onTabChangeListener = this.OooOo;
        if (onTabChangeListener != null) {
            onTabChangeListener.onTabChanged(str);
        }
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setOnTabChangedListener(@InterfaceC0711Ka TabHost.OnTabChangeListener onTabChangeListener) {
        this.OooOo = onTabChangeListener;
    }

    @Override // android.widget.TabHost
    @Deprecated
    public void setup() {
        throw new IllegalStateException("Must call setup() that takes a Context and FragmentManager");
    }

    @Deprecated
    public C4214oo0O0OoO(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = new ArrayList<>();
        OooO0o(context, attributeSet);
    }
}
