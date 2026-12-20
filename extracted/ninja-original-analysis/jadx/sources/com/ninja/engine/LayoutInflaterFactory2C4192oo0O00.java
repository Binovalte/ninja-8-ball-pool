package com.ninja.engine;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.C0257OooO0o0;
import androidx.fragment.app.C0259OooO0oo;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;

/* JADX INFO: renamed from: com.ninja.engine.oo0O00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class LayoutInflaterFactory2C4192oo0O00 implements LayoutInflater.Factory2 {
    public static final String OooOo00 = "FragmentManager";
    public final FragmentManager OooOOoo;

    public LayoutInflaterFactory2C4192oo0O00(FragmentManager fragmentManager) {
        this.OooOOoo = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    @InterfaceC0711Ka
    public View onCreateView(@InterfaceC0711Ka View view, @InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        C0259OooO0oo c0259OooO0ooOooOooO;
        StringBuilder sb;
        String str2;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.OooOOoo);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C2066lj.C2067OooO0Oo.OooO00o);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(C2066lj.C2067OooO0Oo.OooO0O0);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(C2066lj.C2067OooO0Oo.OooO0OO, -1);
        String string = typedArrayObtainStyledAttributes.getString(C2066lj.C2067OooO0Oo.OooO0Oo);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !C0257OooO0o0.OooO0O0(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentOo000o = resourceId != -1 ? this.OooOOoo.oo000o(resourceId) : null;
        if (fragmentOo000o == null && string != null) {
            fragmentOo000o = this.OooOOoo.o00oO0o(string);
        }
        if (fragmentOo000o == null && id != -1) {
            fragmentOo000o = this.OooOOoo.oo000o(id);
        }
        if (fragmentOo000o == null) {
            fragmentOo000o = this.OooOOoo.o00000().OooO00o(context.getClassLoader(), attributeValue);
            fragmentOo000o.Oooo00O = true;
            fragmentOo000o.Oooo = resourceId != 0 ? resourceId : id;
            fragmentOo000o.OoooO00 = id;
            fragmentOo000o.OoooO0 = string;
            fragmentOo000o.Oooo00o = true;
            FragmentManager fragmentManager = this.OooOOoo;
            fragmentOo000o.Oooo0o0 = fragmentManager;
            fragmentOo000o.Oooo0o = fragmentManager.o00000OO();
            fragmentOo000o.o0000O0(this.OooOOoo.o00000OO().OooOOO0(), attributeSet, fragmentOo000o.OooOo00);
            c0259OooO0ooOooOooO = this.OooOOoo.OooOOO(fragmentOo000o);
            if (FragmentManager.o0000O(2)) {
                sb = new StringBuilder();
                sb.append("Fragment ");
                sb.append(fragmentOo000o);
                str2 = " has been inflated via the <fragment> tag: id=0x";
                sb.append(str2);
                sb.append(Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentOo000o.Oooo00o) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentOo000o.Oooo00o = true;
            FragmentManager fragmentManager2 = this.OooOOoo;
            fragmentOo000o.Oooo0o0 = fragmentManager2;
            fragmentOo000o.Oooo0o = fragmentManager2.o00000OO();
            fragmentOo000o.o0000O0(this.OooOOoo.o00000OO().OooOOO0(), attributeSet, fragmentOo000o.OooOo00);
            c0259OooO0ooOooOooO = this.OooOOoo.OooOooO(fragmentOo000o);
            if (FragmentManager.o0000O(2)) {
                sb = new StringBuilder();
                sb.append("Retained Fragment ");
                sb.append(fragmentOo000o);
                str2 = " has been re-attached via the <fragment> tag: id=0x";
                sb.append(str2);
                sb.append(Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        C4213oo0O0Oo0.OooOO0(fragmentOo000o, viewGroup);
        fragmentOo000o.OoooOoO = viewGroup;
        c0259OooO0ooOooOooO.OooOOO0();
        c0259OooO0ooOooOooO.OooOO0();
        View view2 = fragmentOo000o.OoooOoo;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentOo000o.OoooOoo.getTag() == null) {
            fragmentOo000o.OoooOoo.setTag(string);
        }
        fragmentOo000o.OoooOoo.addOnAttachStateChangeListener(new OooO00o(c0259OooO0ooOooOooO));
        return fragmentOo000o.OoooOoo;
    }

    @Override // android.view.LayoutInflater.Factory
    @InterfaceC0711Ka
    public View onCreateView(@InterfaceC1485da String str, @InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0O00$OooO00o */
    public class OooO00o implements View.OnAttachStateChangeListener {
        public final /* synthetic */ C0259OooO0oo OooOOoo;

        public OooO00o(C0259OooO0oo c0259OooO0oo) {
            this.OooOOoo = c0259OooO0oo;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Fragment fragmentOooOO0O = this.OooOOoo.OooOO0O();
            this.OooOOoo.OooOOO0();
            androidx.fragment.app.OooOO0O.OooOOO((ViewGroup) fragmentOooOO0O.OoooOoo.getParent(), LayoutInflaterFactory2C4192oo0O00.this.OooOOoo).OooOO0();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
