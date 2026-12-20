package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import androidx.appcompat.view.menu.OooO;
import androidx.appcompat.view.menu.OooOO0;
import androidx.appcompat.view.menu.OooOO0O;
import androidx.appcompat.view.menu.OooOOO0;
import com.ninja.engine.AbstractC2289o000OO00;
import com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o;
import com.ninja.engine.C2286o000O0oO;
import com.ninja.engine.C2477o00o0;
import com.ninja.engine.C3603oOOOOoO;
import com.ninja.engine.C4945pA;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1111Us;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class OooO00o extends androidx.appcompat.view.menu.OooO00o implements AbstractC2289o000OO00.OooO00o {
    public static final String OoooOOO = "ActionMenuPresenter";
    public C0192OooO0Oo OooOoo;
    public Drawable OooOooO;
    public boolean OooOooo;
    public final SparseBooleanArray Oooo;
    public int Oooo0;
    public boolean Oooo000;
    public boolean Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public boolean Oooo0OO;
    public boolean Oooo0o;
    public boolean Oooo0o0;
    public boolean Oooo0oO;
    public int Oooo0oo;
    public OooO0O0 OoooO;
    public C0003OooO00o OoooO0;
    public C0193OooO0o0 OoooO00;
    public OooO0OO OoooO0O;
    public final OooO0o OoooOO0;
    public int o000oOoO;

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO00o$OooO00o, reason: collision with other inner class name */
    public class C0003OooO00o extends OooO {
        public C0003OooO00o(Context context, OooOOO0 oooOOO0, View view) {
            super(context, oooOOO0, view, false, C5554yj.OooO0O0.Oooo00O);
            if (!((C0179OooO0oo) oooOOO0.getItem()).OooOOOO()) {
                View view2 = OooO00o.this.OooOoo;
                OooO0oo(view2 == null ? (View) OooO00o.this.OooOoOO : view2);
            }
            OooO00o(OooO00o.this.OoooOO0);
        }

        @Override // androidx.appcompat.view.menu.OooO
        public void OooO0oO() {
            OooO00o oooO00o = OooO00o.this;
            oooO00o.OoooO0 = null;
            oooO00o.o000oOoO = 0;
            super.OooO0oO();
        }
    }

    public class OooO0O0 extends ActionMenuItemView.OooO0O0 {
        public OooO0O0() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.OooO0O0
        public InterfaceC1111Us OooO00o() {
            C0003OooO00o c0003OooO00o = OooO00o.this.OoooO0;
            if (c0003OooO00o != null) {
                return c0003OooO00o.OooO0o0();
            }
            return null;
        }
    }

    public class OooO0OO implements Runnable {
        public C0193OooO0o0 OooOOoo;

        public OooO0OO(C0193OooO0o0 c0193OooO0o0) {
            this.OooOOoo = c0193OooO0o0;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OooO00o.this.OooOo0 != null) {
                OooO00o.this.OooOo0.OooO0Oo();
            }
            View view = (View) OooO00o.this.OooOoOO;
            if (view != null && view.getWindowToken() != null && this.OooOOoo.OooOOOO()) {
                OooO00o.this.OoooO00 = this.OooOOoo;
            }
            OooO00o.this.OoooO0O = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO00o$OooO0Oo, reason: case insensitive filesystem */
    public class C0192OooO0Oo extends C2477o00o0 implements ActionMenuView.OooO00o {

        /* JADX INFO: renamed from: androidx.appcompat.widget.OooO00o$OooO0Oo$OooO00o, reason: collision with other inner class name */
        public class C0004OooO00o extends AbstractViewOnTouchListenerC4183oo00oo0o {
            public final /* synthetic */ OooO00o OooOoo0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0004OooO00o(View view, OooO00o oooO00o) {
                super(view);
                this.OooOoo0 = oooO00o;
            }

            @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
            public InterfaceC1111Us OooO0O0() {
                C0193OooO0o0 c0193OooO0o0 = OooO00o.this.OoooO00;
                if (c0193OooO0o0 == null) {
                    return null;
                }
                return c0193OooO0o0.OooO0o0();
            }

            @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
            public boolean OooO0OO() {
                OooO00o.this.OoooO00();
                return true;
            }

            @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
            public boolean OooO0Oo() {
                OooO00o oooO00o = OooO00o.this;
                if (oooO00o.OoooO0O != null) {
                    return false;
                }
                oooO00o.OooOooo();
                return true;
            }
        }

        public C0192OooO0Oo(Context context) {
            super(context, null, C5554yj.OooO0O0.Oooo000);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            C4945pA.OooO00o(this, getContentDescription());
            setOnTouchListener(new C0004OooO00o(this, OooO00o.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.OooO00o
        public boolean OooO00o() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.OooO00o
        public boolean OooO0OO() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            OooO00o.this.OoooO00();
            return true;
        }

        @Override // android.widget.ImageView
        public boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                C3603oOOOOoO.OooOO0o(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    public class OooO0o implements OooOO0.OooO00o {
        public OooO0o() {
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, boolean z) {
            if (c0177OooO0o0 instanceof OooOOO0) {
                c0177OooO0o0.Oooo00O().OooO0o(false);
            }
            OooOO0.OooO00o oooO00oOooOOo0 = OooO00o.this.OooOOo0();
            if (oooO00oOooOOo0 != null) {
                oooO00oOooOOo0.OooO0O0(c0177OooO0o0, z);
            }
        }

        @Override // androidx.appcompat.view.menu.OooOO0.OooO00o
        public boolean OooO0OO(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            if (c0177OooO0o0 == OooO00o.this.OooOo0) {
                return false;
            }
            OooO00o.this.o000oOoO = ((OooOOO0) c0177OooO0o0).getItem().getItemId();
            OooOO0.OooO00o oooO00oOooOOo0 = OooO00o.this.OooOOo0();
            if (oooO00oOooOOo0 != null) {
                return oooO00oOooOOo0.OooO0OO(c0177OooO0o0);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO00o$OooO0o0, reason: case insensitive filesystem */
    public class C0193OooO0o0 extends OooO {
        public C0193OooO0o0(Context context, C0177OooO0o0 c0177OooO0o0, View view, boolean z) {
            super(context, c0177OooO0o0, view, z, C5554yj.OooO0O0.Oooo00O);
            OooOO0(8388613);
            OooO00o(OooO00o.this.OoooOO0);
        }

        @Override // androidx.appcompat.view.menu.OooO
        public void OooO0oO() {
            if (OooO00o.this.OooOo0 != null) {
                OooO00o.this.OooOo0.close();
            }
            OooO00o.this.OoooO00 = null;
            super.OooO0oO();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.OooO00o$OooO0oO, reason: case insensitive filesystem */
    @SuppressLint({"BanParcelableUsage"})
    public static class C0194OooO0oO implements Parcelable {
        public static final Parcelable.Creator<C0194OooO0oO> CREATOR = new C0005OooO00o();
        public int OooOOoo;

        /* JADX INFO: renamed from: androidx.appcompat.widget.OooO00o$OooO0oO$OooO00o, reason: collision with other inner class name */
        public class C0005OooO00o implements Parcelable.Creator<C0194OooO0oO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0194OooO0oO createFromParcel(Parcel parcel) {
                return new C0194OooO0oO(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0194OooO0oO[] newArray(int i) {
                return new C0194OooO0oO[i];
            }
        }

        public C0194OooO0oO() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.OooOOoo);
        }

        public C0194OooO0oO(Parcel parcel) {
            this.OooOOoo = parcel.readInt();
        }
    }

    public OooO00o(Context context) {
        super(context, C5554yj.OooOO0.OooO0Oo, C5554yj.OooOO0.OooO0OO);
        this.Oooo = new SparseBooleanArray();
        this.OoooOO0 = new OooO0o();
    }

    @Override // androidx.appcompat.view.menu.OooO00o, androidx.appcompat.view.menu.OooOO0
    public void OooO(@InterfaceC1485da Context context, @InterfaceC0711Ka C0177OooO0o0 c0177OooO0o0) {
        super.OooO(context, c0177OooO0o0);
        Resources resources = context.getResources();
        C2286o000O0oO c2286o000O0oOOooO0O0 = C2286o000O0oO.OooO0O0(context);
        if (!this.Oooo00O) {
            this.Oooo000 = c2286o000O0oOOooO0O0.OooO0oo();
        }
        if (!this.Oooo0o) {
            this.Oooo00o = c2286o000O0oOOooO0O0.OooO0OO();
        }
        if (!this.Oooo0OO) {
            this.Oooo0O0 = c2286o000O0oOOooO0O0.OooO0Oo();
        }
        int measuredWidth = this.Oooo00o;
        if (this.Oooo000) {
            if (this.OooOoo == null) {
                C0192OooO0Oo c0192OooO0Oo = new C0192OooO0Oo(this.OooOOoo);
                this.OooOoo = c0192OooO0Oo;
                if (this.OooOooo) {
                    c0192OooO0Oo.setImageDrawable(this.OooOooO);
                    this.OooOooO = null;
                    this.OooOooo = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.OooOoo.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.OooOoo.getMeasuredWidth();
        } else {
            this.OooOoo = null;
        }
        this.Oooo0 = measuredWidth;
        this.Oooo0oo = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // com.ninja.engine.AbstractC2289o000OO00.OooO00o
    public void OooO00o(boolean z) {
        if (z) {
            super.OooOO0o(null);
            return;
        }
        C0177OooO0o0 c0177OooO0o0 = this.OooOo0;
        if (c0177OooO0o0 != null) {
            c0177OooO0o0.OooO0o(false);
        }
    }

    @Override // androidx.appcompat.view.menu.OooO00o, androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        OooOoo0();
        super.OooO0O0(c0177OooO0o0, z);
    }

    @Override // androidx.appcompat.view.menu.OooO00o, androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        super.OooO0Oo(z);
        ((View) this.OooOoOO).requestLayout();
        C0177OooO0o0 c0177OooO0o0 = this.OooOo0;
        boolean z2 = false;
        if (c0177OooO0o0 != null) {
            ArrayList<C0179OooO0oo> arrayListOooOo0O = c0177OooO0o0.OooOo0O();
            int size = arrayListOooOo0O.size();
            for (int i = 0; i < size; i++) {
                AbstractC2289o000OO00 abstractC2289o000OO00OooO00o = arrayListOooOo0O.get(i).OooO00o();
                if (abstractC2289o000OO00OooO00o != null) {
                    abstractC2289o000OO00OooO00o.OooOO0O(this);
                }
            }
        }
        C0177OooO0o0 c0177OooO0o1 = this.OooOo0;
        ArrayList<C0179OooO0oo> arrayListOooOoo = c0177OooO0o1 != null ? c0177OooO0o1.OooOoo() : null;
        if (this.Oooo000 && arrayListOooOoo != null) {
            int size2 = arrayListOooOoo.size();
            if (size2 == 1) {
                z2 = !arrayListOooOoo.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        C0192OooO0Oo c0192OooO0Oo = this.OooOoo;
        if (z2) {
            if (c0192OooO0Oo == null) {
                this.OooOoo = new C0192OooO0Oo(this.OooOOoo);
            }
            ViewGroup viewGroup = (ViewGroup) this.OooOoo.getParent();
            if (viewGroup != this.OooOoOO) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.OooOoo);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.OooOoOO;
                actionMenuView.addView(this.OooOoo, actionMenuView.Oooo0O0());
            }
        } else if (c0192OooO0Oo != null) {
            Object parent = c0192OooO0Oo.getParent();
            Object obj = this.OooOoOO;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.OooOoo);
            }
        }
        ((ActionMenuView) this.OooOoOO).setOverflowReserved(this.Oooo000);
    }

    @Override // androidx.appcompat.view.menu.OooO00o, androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o0() {
        ArrayList<C0179OooO0oo> arrayListOooo00o;
        int size;
        int i;
        int iOooo;
        OooO00o oooO00o = this;
        C0177OooO0o0 c0177OooO0o0 = oooO00o.OooOo0;
        View view = null;
        int i2 = 0;
        if (c0177OooO0o0 != null) {
            arrayListOooo00o = c0177OooO0o0.Oooo00o();
            size = arrayListOooo00o.size();
        } else {
            arrayListOooo00o = null;
            size = 0;
        }
        int i3 = oooO00o.Oooo0O0;
        int i4 = oooO00o.Oooo0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) oooO00o.OooOoOO;
        boolean z = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            C0179OooO0oo c0179OooO0oo = arrayListOooo00o.get(i7);
            if (c0179OooO0oo.OooO0Oo()) {
                i5++;
            } else if (c0179OooO0oo.OooOOo0()) {
                i6++;
            } else {
                z = true;
            }
            if (oooO00o.Oooo0oO && c0179OooO0oo.isActionViewExpanded()) {
                i3 = 0;
            }
        }
        if (oooO00o.Oooo000 && (z || i6 + i5 > i3)) {
            i3--;
        }
        int i8 = i3 - i5;
        SparseBooleanArray sparseBooleanArray = oooO00o.Oooo;
        sparseBooleanArray.clear();
        if (oooO00o.Oooo0o0) {
            int i9 = oooO00o.Oooo0oo;
            iOooo = i4 / i9;
            i = i9 + ((i4 % i9) / iOooo);
        } else {
            i = 0;
            iOooo = 0;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            C0179OooO0oo c0179OooO0oo2 = arrayListOooo00o.get(i10);
            if (c0179OooO0oo2.OooO0Oo()) {
                View viewOooOOo = oooO00o.OooOOo(c0179OooO0oo2, view, viewGroup);
                if (oooO00o.Oooo0o0) {
                    iOooo -= ActionMenuView.Oooo(viewOooOOo, i, iOooo, iMakeMeasureSpec, i2);
                } else {
                    viewOooOOo.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewOooOOo.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                int groupId = c0179OooO0oo2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                c0179OooO0oo2.OooOo(true);
            } else {
                if (c0179OooO0oo2.OooOOo0()) {
                    int groupId2 = c0179OooO0oo2.getGroupId();
                    boolean z2 = sparseBooleanArray.get(groupId2);
                    boolean z3 = (i8 > 0 || z2) && i4 > 0 && (!oooO00o.Oooo0o0 || iOooo > 0);
                    boolean z4 = z3;
                    if (z3) {
                        View viewOooOOo2 = oooO00o.OooOOo(c0179OooO0oo2, null, viewGroup);
                        if (oooO00o.Oooo0o0) {
                            int iOooo2 = ActionMenuView.Oooo(viewOooOOo2, i, iOooo, iMakeMeasureSpec, 0);
                            iOooo -= iOooo2;
                            if (iOooo2 == 0) {
                                z4 = false;
                            }
                        } else {
                            viewOooOOo2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        }
                        boolean z5 = z4;
                        int measuredWidth2 = viewOooOOo2.getMeasuredWidth();
                        i4 -= measuredWidth2;
                        if (i11 == 0) {
                            i11 = measuredWidth2;
                        }
                        z3 = z5 & (!oooO00o.Oooo0o0 ? i4 + i11 <= 0 : i4 < 0);
                    }
                    if (z3 && groupId2 != 0) {
                        sparseBooleanArray.put(groupId2, true);
                    } else if (z2) {
                        sparseBooleanArray.put(groupId2, false);
                        for (int i12 = 0; i12 < i10; i12++) {
                            C0179OooO0oo c0179OooO0oo3 = arrayListOooo00o.get(i12);
                            if (c0179OooO0oo3.getGroupId() == groupId2) {
                                if (c0179OooO0oo3.OooOOOO()) {
                                    i8++;
                                }
                                c0179OooO0oo3.OooOo(false);
                            }
                        }
                    }
                    if (z3) {
                        i8--;
                    }
                    c0179OooO0oo2.OooOo(z3);
                } else {
                    size = size;
                    c0179OooO0oo2.OooOo(false);
                }
                i10++;
                view = null;
                oooO00o = this;
                size = size;
                i2 = 0;
            }
            i10++;
            view = null;
            oooO00o = this;
            size = size;
            i2 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooOO0(Parcelable parcelable) {
        int i;
        MenuItem menuItemFindItem;
        if ((parcelable instanceof C0194OooO0oO) && (i = ((C0194OooO0oO) parcelable).OooOOoo) > 0 && (menuItemFindItem = this.OooOo0.findItem(i)) != null) {
            OooOO0o((OooOOO0) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.appcompat.view.menu.OooO00o
    public void OooOO0O(C0179OooO0oo c0179OooO0oo, OooOO0O.OooO00o oooO00o) {
        oooO00o.OooO0oO(c0179OooO0oo, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) oooO00o;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.OooOoOO);
        if (this.OoooO == null) {
            this.OoooO = new OooO0O0();
        }
        actionMenuItemView.setPopupCallback(this.OoooO);
    }

    @Override // androidx.appcompat.view.menu.OooO00o, androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(OooOOO0 oooOOO0) {
        boolean z = false;
        if (!oooOOO0.hasVisibleItems()) {
            return false;
        }
        OooOOO0 oooOOO1 = oooOOO0;
        while (oooOOO1.o00Ooo() != this.OooOo0) {
            oooOOO1 = (OooOOO0) oooOOO1.o00Ooo();
        }
        View viewOooOoo = OooOoo(oooOOO1.getItem());
        if (viewOooOoo == null) {
            return false;
        }
        this.o000oOoO = oooOOO0.getItem().getItemId();
        int size = oooOOO0.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = oooOOO0.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
        }
        C0003OooO00o c0003OooO00o = new C0003OooO00o(this.OooOo00, oooOOO0, viewOooOoo);
        this.OoooO0 = c0003OooO00o;
        c0003OooO00o.OooO(z);
        this.OoooO0.OooOO0o();
        super.OooOO0o(oooOOO0);
        return true;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public Parcelable OooOOO() {
        C0194OooO0oO c0194OooO0oO = new C0194OooO0oO();
        c0194OooO0oO.OooOOoo = this.o000oOoO;
        return c0194OooO0oO;
    }

    @Override // androidx.appcompat.view.menu.OooO00o, androidx.appcompat.view.menu.OooOO0
    public OooOO0O OooOOO0(ViewGroup viewGroup) {
        OooOO0O oooOO0O = this.OooOoOO;
        OooOO0O oooOO0OOooOOO0 = super.OooOOO0(viewGroup);
        if (oooOO0O != oooOO0OOooOOO0) {
            ((ActionMenuView) oooOO0OOooOOO0).setPresenter(this);
        }
        return oooOO0OOooOOO0;
    }

    @Override // androidx.appcompat.view.menu.OooO00o
    public boolean OooOOOo(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.OooOoo) {
            return false;
        }
        return super.OooOOOo(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.OooO00o
    public View OooOOo(C0179OooO0oo c0179OooO0oo, View view, ViewGroup viewGroup) {
        View actionView = c0179OooO0oo.getActionView();
        if (actionView == null || c0179OooO0oo.OooOOO0()) {
            actionView = super.OooOOo(c0179OooO0oo, view, viewGroup);
        }
        actionView.setVisibility(c0179OooO0oo.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.OooO00o
    public boolean OooOo00(int i, C0179OooO0oo c0179OooO0oo) {
        return c0179OooO0oo.OooOOOO();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final View OooOoo(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.OooOoOO;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof OooOO0O.OooO00o) && ((OooOO0O.OooO00o) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean OooOoo0() {
        return OooOooo() | Oooo000();
    }

    public Drawable OooOooO() {
        C0192OooO0Oo c0192OooO0Oo = this.OooOoo;
        if (c0192OooO0Oo != null) {
            return c0192OooO0Oo.getDrawable();
        }
        if (this.OooOooo) {
            return this.OooOooO;
        }
        return null;
    }

    public boolean OooOooo() {
        Object obj;
        OooO0OO oooO0OO = this.OoooO0O;
        if (oooO0OO != null && (obj = this.OooOoOO) != null) {
            ((View) obj).removeCallbacks(oooO0OO);
            this.OoooO0O = null;
            return true;
        }
        C0193OooO0o0 c0193OooO0o0 = this.OoooO00;
        if (c0193OooO0o0 == null) {
            return false;
        }
        c0193OooO0o0.dismiss();
        return true;
    }

    public void Oooo(int i, boolean z) {
        this.Oooo00o = i;
        this.Oooo0o0 = z;
        this.Oooo0o = true;
    }

    public boolean Oooo0() {
        return this.Oooo000;
    }

    public boolean Oooo000() {
        C0003OooO00o c0003OooO00o = this.OoooO0;
        if (c0003OooO00o == null) {
            return false;
        }
        c0003OooO00o.dismiss();
        return true;
    }

    public boolean Oooo00O() {
        return this.OoooO0O != null || Oooo00o();
    }

    public boolean Oooo00o() {
        C0193OooO0o0 c0193OooO0o0 = this.OoooO00;
        return c0193OooO0o0 != null && c0193OooO0o0.OooO0o();
    }

    public void Oooo0O0(Configuration configuration) {
        if (!this.Oooo0OO) {
            this.Oooo0O0 = C2286o000O0oO.OooO0O0(this.OooOo00).OooO0Oo();
        }
        C0177OooO0o0 c0177OooO0o0 = this.OooOo0;
        if (c0177OooO0o0 != null) {
            c0177OooO0o0.Oooo0oo(true);
        }
    }

    public void Oooo0OO(boolean z) {
        this.Oooo0oO = z;
    }

    public void Oooo0o(ActionMenuView actionMenuView) {
        this.OooOoOO = actionMenuView;
        actionMenuView.OooO0o0(this.OooOo0);
    }

    public void Oooo0o0(int i) {
        this.Oooo0O0 = i;
        this.Oooo0OO = true;
    }

    public void Oooo0oO(Drawable drawable) {
        C0192OooO0Oo c0192OooO0Oo = this.OooOoo;
        if (c0192OooO0Oo != null) {
            c0192OooO0Oo.setImageDrawable(drawable);
        } else {
            this.OooOooo = true;
            this.OooOooO = drawable;
        }
    }

    public void Oooo0oo(boolean z) {
        this.Oooo000 = z;
        this.Oooo00O = true;
    }

    public boolean OoooO00() {
        C0177OooO0o0 c0177OooO0o0;
        if (!this.Oooo000 || Oooo00o() || (c0177OooO0o0 = this.OooOo0) == null || this.OooOoOO == null || this.OoooO0O != null || c0177OooO0o0.OooOoo().isEmpty()) {
            return false;
        }
        OooO0OO oooO0OO = new OooO0OO(new C0193OooO0o0(this.OooOo00, this.OooOo0, this.OooOoo, true));
        this.OoooO0O = oooO0OO;
        ((View) this.OooOoOO).post(oooO0OO);
        return true;
    }
}
