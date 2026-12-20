package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;
import androidx.appcompat.view.menu.OooOO0;
import androidx.appcompat.view.menu.OooOO0O;
import androidx.appcompat.view.menu.OooOOO0;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.AbstractC2290o000OO0O;
import com.ninja.engine.C0479Bn;
import com.ninja.engine.C1321b6;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2477o00o0;
import com.ninja.engine.C2485o00o00o;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C2515o00oO000;
import com.ninja.engine.C2517o00oO00O;
import com.ninja.engine.C4373oo0oo0oo;
import com.ninja.engine.C4945pA;
import com.ninja.engine.C5076rH;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC1513dw;
import com.ninja.engine.InterfaceC1853j6;
import com.ninja.engine.InterfaceC1953k6;
import com.ninja.engine.InterfaceC3098o0ooo0O;
import com.ninja.engine.InterfaceC3158oO0000O;
import com.ninja.engine.InterfaceC3458oOO000;
import com.ninja.engine.InterfaceC3578oOOO0o0;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC5202t0;
import com.ninja.engine.InterfaceC5439ww;
import com.ninja.engine.O0O000O;
import com.ninja.engine.PH;
import com.ninja.engine.Pw;
import com.ninja.engine.Sz;
import com.ninja.engine.Y5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup implements Y5 {
    public static final String o00O0O = "Toolbar";
    public ActionMenuView OooOOoo;
    public Drawable OooOo;
    public TextView OooOo0;
    public TextView OooOo00;
    public ImageButton OooOo0O;
    public ImageView OooOo0o;
    public ImageButton OooOoO;
    public CharSequence OooOoO0;
    public View OooOoOO;
    public int OooOoo;
    public Context OooOoo0;
    public int OooOooO;
    public int OooOooo;
    public CharSequence Oooo;
    public int Oooo0;
    public int Oooo000;
    public int Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;
    public int Oooo0OO;
    public int Oooo0o;
    public C0479Bn Oooo0o0;
    public int Oooo0oO;
    public int Oooo0oo;
    public boolean OoooO;
    public ColorStateList OoooO0;
    public CharSequence OoooO00;
    public ColorStateList OoooO0O;
    public boolean OoooOO0;
    public final ArrayList<View> OoooOOO;
    public final int[] OoooOOo;
    public final C1321b6 OoooOo0;
    public ArrayList<MenuItem> OoooOoO;
    public InterfaceC0211OooO0oo OoooOoo;
    public final ActionMenuView.InterfaceC0184OooO0o0 Ooooo00;
    public C0200OooO0oO Ooooo0o;
    public androidx.appcompat.widget.OooO00o OooooO0;
    public OooO0o OooooOO;
    public OooOO0.OooO00o OooooOo;
    public boolean Oooooo;
    public C0177OooO0o0.OooO00o Oooooo0;
    public OnBackInvokedCallback OoooooO;
    public OnBackInvokedDispatcher Ooooooo;
    public final ArrayList<View> o000oOoO;
    public boolean o0OoOo0;
    public final Runnable ooOO;

    public static class OooO extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO> CREATOR = new OooO00o();
        public int OooOo0;
        public boolean OooOo0O;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(Parcel parcel) {
                return new OooO(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new OooO(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO[] newArray(int i) {
                return new OooO[i];
            }
        }

        public OooO(Parcel parcel) {
            this(parcel, null);
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0);
            parcel.writeInt(this.OooOo0O ? 1 : 0);
        }

        public OooO(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.OooOo0 = parcel.readInt();
            this.OooOo0O = parcel.readInt() != 0;
        }

        public OooO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public class OooO00o implements ActionMenuView.InterfaceC0184OooO0o0 {
        public OooO00o() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC0184OooO0o0
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.OoooOo0.OooOO0(menuItem)) {
                return true;
            }
            InterfaceC0211OooO0oo interfaceC0211OooO0oo = Toolbar.this.OoooOoo;
            if (interfaceC0211OooO0oo != null) {
                return interfaceC0211OooO0oo.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    public class OooO0O0 implements Runnable {
        public OooO0O0() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.OoooOo0();
        }
    }

    public class OooO0OO implements C0177OooO0o0.OooO00o {
        public OooO0OO() {
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public boolean OooO00o(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0, @InterfaceC1485da MenuItem menuItem) {
            C0177OooO0o0.OooO00o oooO00o = Toolbar.this.Oooooo0;
            return oooO00o != null && oooO00o.OooO00o(c0177OooO0o0, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0177OooO0o0.OooO00o
        public void OooO0O0(@InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
            if (!Toolbar.this.OooOOoo.Oooo0oO()) {
                Toolbar.this.OoooOo0.OooOO0O(c0177OooO0o0);
            }
            C0177OooO0o0.OooO00o oooO00o = Toolbar.this.Oooooo0;
            if (oooO00o != null) {
                oooO00o.OooO0O0(c0177OooO0o0);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$OooO0Oo, reason: case insensitive filesystem */
    public class ViewOnClickListenerC0208OooO0Oo implements View.OnClickListener {
        public ViewOnClickListenerC0208OooO0Oo() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.OooO0o();
        }
    }

    public class OooO0o implements OooOO0 {
        public C0177OooO0o0 OooOOoo;
        public C0179OooO0oo OooOo00;

        public OooO0o() {
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public void OooO(Context context, C0177OooO0o0 c0177OooO0o0) {
            C0179OooO0oo c0179OooO0oo;
            C0177OooO0o0 c0177OooO0o1 = this.OooOOoo;
            if (c0177OooO0o1 != null && (c0179OooO0oo = this.OooOo00) != null) {
                c0177OooO0o1.OooO0oO(c0179OooO0oo);
            }
            this.OooOOoo = c0177OooO0o0;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public void OooO0O0(C0177OooO0o0 c0177OooO0o0, boolean z) {
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public void OooO0Oo(boolean z) {
            if (this.OooOo00 != null) {
                C0177OooO0o0 c0177OooO0o0 = this.OooOOoo;
                if (c0177OooO0o0 != null) {
                    int size = c0177OooO0o0.size();
                    for (int i = 0; i < size; i++) {
                        if (this.OooOOoo.getItem(i) == this.OooOo00) {
                            return;
                        }
                    }
                }
                OooO0o(this.OooOOoo, this.OooOo00);
            }
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public boolean OooO0o(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
            KeyEvent.Callback callback = Toolbar.this.OooOoOO;
            if (callback instanceof InterfaceC3098o0ooo0O) {
                ((InterfaceC3098o0ooo0O) callback).OooO0oo();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.OooOoOO);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.OooOoO);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.OooOoOO = null;
            toolbar3.OooO00o();
            this.OooOo00 = null;
            Toolbar.this.requestLayout();
            c0179OooO0oo.OooOo00(false);
            Toolbar.this.OoooOoO();
            return true;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public boolean OooO0o0() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public boolean OooO0oO(C0177OooO0o0 c0177OooO0o0, C0179OooO0oo c0179OooO0oo) {
            Toolbar.this.OooO0oo();
            ViewParent parent = Toolbar.this.OooOoO.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.OooOoO);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.OooOoO);
            }
            Toolbar.this.OooOoOO = c0179OooO0oo.getActionView();
            this.OooOo00 = c0179OooO0oo;
            ViewParent parent2 = Toolbar.this.OooOoOO.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.OooOoOO);
                }
                C0210OooO0oO c0210OooO0oOGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c0210OooO0oOGenerateDefaultLayoutParams.OooO00o = (toolbar4.Oooo000 & C2517o00oO00O.OooOOOO) | C4373oo0oo0oo.OooO0O0;
                c0210OooO0oOGenerateDefaultLayoutParams.OooO0O0 = 2;
                toolbar4.OooOoOO.setLayoutParams(c0210OooO0oOGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.OooOoOO);
            }
            Toolbar.this.Oooo0oo();
            Toolbar.this.requestLayout();
            c0179OooO0oo.OooOo00(true);
            KeyEvent.Callback callback = Toolbar.this.OooOoOO;
            if (callback instanceof InterfaceC3098o0ooo0O) {
                ((InterfaceC3098o0ooo0O) callback).OooO0OO();
            }
            Toolbar.this.OoooOoO();
            return true;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public void OooO0oo(OooOO0.OooO00o oooO00o) {
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public void OooOO0(Parcelable parcelable) {
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public boolean OooOO0o(OooOOO0 oooOOO0) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public Parcelable OooOOO() {
            return null;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public OooOO0O OooOOO0(ViewGroup viewGroup) {
            return null;
        }

        @Override // androidx.appcompat.view.menu.OooOO0
        public int getId() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(33)
    public static class C0209OooO0o0 {
        @InterfaceC0711Ka
        @InterfaceC3578oOOO0o0
        public static OnBackInvokedDispatcher OooO00o(@InterfaceC1485da View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @InterfaceC1485da
        @InterfaceC3578oOOO0o0
        public static OnBackInvokedCallback OooO0O0(@InterfaceC1485da final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: com.ninja.engine.jA
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0OO(@InterfaceC1485da Object obj, @InterfaceC1485da Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        @InterfaceC3578oOOO0o0
        public static void OooO0Oo(@InterfaceC1485da Object obj, @InterfaceC1485da Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$OooO0oO, reason: case insensitive filesystem */
    public static class C0210OooO0oO extends AbstractC2290o000OO0O.OooO0O0 {
        public static final int OooO0OO = 0;
        public static final int OooO0Oo = 1;
        public static final int OooO0o0 = 2;
        public int OooO0O0;

        public C0210OooO0oO(int i) {
            this(-2, -1, i);
        }

        public void OooO00o(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C0210OooO0oO(int i, int i2) {
            super(i, i2);
            this.OooO0O0 = 0;
            this.OooO00o = 8388627;
        }

        public C0210OooO0oO(int i, int i2, int i3) {
            super(i, i2);
            this.OooO0O0 = 0;
            this.OooO00o = i3;
        }

        public C0210OooO0oO(@InterfaceC1485da Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.OooO0O0 = 0;
        }

        public C0210OooO0oO(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.OooO0O0 = 0;
        }

        public C0210OooO0oO(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.OooO0O0 = 0;
            OooO00o(marginLayoutParams);
        }

        public C0210OooO0oO(C0210OooO0oO c0210OooO0oO) {
            super((AbstractC2290o000OO0O.OooO0O0) c0210OooO0oO);
            this.OooO0O0 = 0;
            this.OooO0O0 = c0210OooO0oO.OooO0O0;
        }

        public C0210OooO0oO(AbstractC2290o000OO0O.OooO0O0 oooO0O0) {
            super(oooO0O0);
            this.OooO0O0 = 0;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.Toolbar$OooO0oo, reason: case insensitive filesystem */
    public interface InterfaceC0211OooO0oo {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@InterfaceC1485da Context context) {
        this(context, null);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i = 0; i < menu.size(); i++) {
            arrayList.add(menu.getItem(i));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new Pw(getContext());
    }

    public final void OooO() {
        if (this.Oooo0o0 == null) {
            this.Oooo0o0 = new C0479Bn();
        }
    }

    public void OooO00o() {
        for (int size = this.OoooOOO.size() - 1; size >= 0; size--) {
            addView(this.OoooOOO.get(size));
        }
        this.OoooOOO.clear();
    }

    public final void OooO0O0(List<View> list, int i) {
        boolean z = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i, getLayoutDirection());
        list.clear();
        if (!z) {
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                C0210OooO0oO c0210OooO0oO = (C0210OooO0oO) childAt.getLayoutParams();
                if (c0210OooO0oO.OooO0O0 == 0 && OoooOOo(childAt) && OooOOo0(c0210OooO0oO.OooO00o) == iOooO0Oo) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            C0210OooO0oO c0210OooO0oO2 = (C0210OooO0oO) childAt2.getLayoutParams();
            if (c0210OooO0oO2.OooO0O0 == 0 && OoooOOo(childAt2) && OooOOo0(c0210OooO0oO2.OooO00o) == iOooO0Oo) {
                list.add(childAt2);
            }
        }
    }

    @Override // com.ninja.engine.Y5
    @SuppressLint({"LambdaLast"})
    @InterfaceC5202t0
    public void OooO0OO(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da AbstractC0265OooO0oo.OooO0O0 oooO0O0) {
        this.OoooOo0.OooO0o0(interfaceC1853j6, o0o000o, oooO0O0);
    }

    public final void OooO0Oo(View view, boolean z) {
        C0210OooO0oO c0210OooO0oOGenerateLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            c0210OooO0oOGenerateLayoutParams = generateDefaultLayoutParams();
        } else {
            c0210OooO0oOGenerateLayoutParams = !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C0210OooO0oO) layoutParams;
        }
        c0210OooO0oOGenerateLayoutParams.OooO0O0 = 1;
        if (!z || this.OooOoOO == null) {
            addView(view, c0210OooO0oOGenerateLayoutParams);
        } else {
            view.setLayoutParams(c0210OooO0oOGenerateLayoutParams);
            this.OoooOOO.add(view);
        }
    }

    public void OooO0o() {
        OooO0o oooO0o = this.OooooOO;
        C0179OooO0oo c0179OooO0oo = oooO0o == null ? null : oooO0o.OooOo00;
        if (c0179OooO0oo != null) {
            c0179OooO0oo.collapseActionView();
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooO0o0() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.OooOOoo) != null && actionMenuView.Oooo0oo();
    }

    public void OooO0oO() {
        ActionMenuView actionMenuView = this.OooOOoo;
        if (actionMenuView != null) {
            actionMenuView.Oooo000();
        }
    }

    public void OooO0oo() {
        if (this.OooOoO == null) {
            C2485o00o00o c2485o00o00o = new C2485o00o00o(getContext(), null, C5554yj.OooO0O0.o00Oo0o0);
            this.OooOoO = c2485o00o00o;
            c2485o00o00o.setImageDrawable(this.OooOo);
            this.OooOoO.setContentDescription(this.OooOoO0);
            C0210OooO0oO c0210OooO0oOGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0210OooO0oOGenerateDefaultLayoutParams.OooO00o = (this.Oooo000 & C2517o00oO00O.OooOOOO) | C4373oo0oo0oo.OooO0O0;
            c0210OooO0oOGenerateDefaultLayoutParams.OooO0O0 = 2;
            this.OooOoO.setLayoutParams(c0210OooO0oOGenerateDefaultLayoutParams);
            this.OooOoO.setOnClickListener(new ViewOnClickListenerC0208OooO0Oo());
        }
    }

    public final void OooOO0() {
        if (this.OooOo0o == null) {
            this.OooOo0o = new C2477o00o0(getContext());
        }
    }

    public final void OooOO0O() {
        OooOO0o();
        if (this.OooOOoo.OoooO0() == null) {
            C0177OooO0o0 c0177OooO0o0 = (C0177OooO0o0) this.OooOOoo.getMenu();
            if (this.OooooOO == null) {
                this.OooooOO = new OooO0o();
            }
            this.OooOOoo.setExpandedActionViewsExclusive(true);
            c0177OooO0o0.OooO0OO(this.OooooOO, this.OooOoo0);
            OoooOoO();
        }
    }

    public final void OooOO0o() {
        if (this.OooOOoo == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.OooOOoo = actionMenuView;
            actionMenuView.setPopupTheme(this.OooOoo);
            this.OooOOoo.setOnMenuItemClickListener(this.Ooooo00);
            this.OooOOoo.OoooO0O(this.OooooOo, new OooO0OO());
            C0210OooO0oO c0210OooO0oOGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0210OooO0oOGenerateDefaultLayoutParams.OooO00o = (this.Oooo000 & C2517o00oO00O.OooOOOO) | 8388613;
            this.OooOOoo.setLayoutParams(c0210OooO0oOGenerateDefaultLayoutParams);
            OooO0Oo(this.OooOOoo, false);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOO, reason: merged with bridge method [inline-methods] */
    public C0210OooO0oO generateDefaultLayoutParams() {
        return new C0210OooO0oO(-2, -2);
    }

    public final void OooOOO0() {
        if (this.OooOo0O == null) {
            this.OooOo0O = new C2485o00o00o(getContext(), null, C5554yj.OooO0O0.o00Oo0o0);
            C0210OooO0oO c0210OooO0oOGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c0210OooO0oOGenerateDefaultLayoutParams.OooO00o = (this.Oooo000 & C2517o00oO00O.OooOOOO) | C4373oo0oo0oo.OooO0O0;
            this.OooOo0O.setLayoutParams(c0210OooO0oOGenerateDefaultLayoutParams);
        }
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOO, reason: merged with bridge method [inline-methods] */
    public C0210OooO0oO generateLayoutParams(AttributeSet attributeSet) {
        return new C0210OooO0oO(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: OooOOOo, reason: merged with bridge method [inline-methods] */
    public C0210OooO0oO generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C0210OooO0oO) {
            return new C0210OooO0oO((C0210OooO0oO) layoutParams);
        }
        if (layoutParams instanceof AbstractC2290o000OO0O.OooO0O0) {
            return new C0210OooO0oO((AbstractC2290o000OO0O.OooO0O0) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0210OooO0oO((ViewGroup.MarginLayoutParams) layoutParams) : new C0210OooO0oO(layoutParams);
    }

    public final int OooOOo(View view, int i) {
        C0210OooO0oO c0210OooO0oO = (C0210OooO0oO) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i2 = i > 0 ? (measuredHeight - i) / 2 : 0;
        int iOooOOoo = OooOOoo(c0210OooO0oO.OooO00o);
        if (iOooOOoo == 48) {
            return getPaddingTop() - i2;
        }
        if (iOooOOoo == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c0210OooO0oO).bottomMargin) - i2;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i3 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin;
        if (iMax < i3) {
            iMax = i3;
        } else {
            int i4 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i5 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).bottomMargin;
            if (i4 < i5) {
                iMax = Math.max(0, iMax - (i5 - i4));
            }
        }
        return paddingTop + iMax;
    }

    public final int OooOOo0(int i) {
        int layoutDirection = getLayoutDirection();
        int iOooO0Oo = C4373oo0oo0oo.OooO0Oo(i, layoutDirection) & 7;
        if (iOooO0Oo == 1 || iOooO0Oo == 3 || iOooO0Oo == 5) {
            return iOooO0Oo;
        }
        return layoutDirection == 1 ? 5 : 3;
    }

    public final int OooOOoo(int i) {
        int i2 = i & C2517o00oO00O.OooOOOO;
        return (i2 == 16 || i2 == 48 || i2 == 80) ? i2 : this.Oooo0oo & C2517o00oO00O.OooOOOO;
    }

    public boolean OooOo() {
        OooO0o oooO0o = this.OooooOO;
        return (oooO0o == null || oooO0o.OooOo00 == null) ? false : true;
    }

    @Override // com.ninja.engine.Y5
    @InterfaceC5202t0
    public void OooOo0(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
        this.OoooOo0.OooOO0o(interfaceC1853j6);
    }

    public final int OooOo00(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public final int OooOo0O(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final int OooOo0o(List<View> list, int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int size = list.size();
        int i3 = 0;
        int measuredWidth = 0;
        while (i3 < size) {
            View view = list.get(i3);
            C0210OooO0oO c0210OooO0oO = (C0210OooO0oO) view.getLayoutParams();
            int i4 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).leftMargin - i;
            int i5 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).rightMargin - i2;
            int iMax = Math.max(0, i4);
            int iMax2 = Math.max(0, i5);
            int iMax3 = Math.max(0, -i4);
            int iMax4 = Math.max(0, -i5);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i3++;
            i2 = iMax4;
            i = iMax3;
        }
        return measuredWidth;
    }

    public void OooOoO(@InterfaceC1953k6 int i) {
        getMenuInflater().inflate(i, getMenu());
    }

    public boolean OooOoO0() {
        ActionMenuView actionMenuView = this.OooOOoo;
        return actionMenuView != null && actionMenuView.Oooo0o0();
    }

    public boolean OooOoOO() {
        return this.o0OoOo0;
    }

    @Override // com.ninja.engine.Y5
    @InterfaceC5202t0
    public void OooOoo() {
        Iterator<MenuItem> it = this.OoooOoO.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        Oooo0o();
    }

    public final boolean OooOoo0(View view) {
        return view.getParent() == this || this.OoooOOO.contains(view);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean OooOooO() {
        ActionMenuView actionMenuView = this.OooOOoo;
        return actionMenuView != null && actionMenuView.Oooo0o();
    }

    @Override // com.ninja.engine.Y5
    @InterfaceC5202t0
    public void OooOooo(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6, @InterfaceC1485da O0O000O o0o000o) {
        this.OoooOo0.OooO0Oo(interfaceC1853j6, o0o000o);
    }

    public void Oooo(int i, int i2) {
        OooO();
        this.Oooo0o0.OooO0o0(i, i2);
    }

    public final int Oooo0(View view, int i, int[] iArr, int i2) {
        C0210OooO0oO c0210OooO0oO = (C0210OooO0oO) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).leftMargin - iArr[0];
        int iMax = i + Math.max(0, i3);
        iArr[0] = Math.max(0, -i3);
        int iOooOOo = OooOOo(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iOooOOo, iMax + measuredWidth, view.getMeasuredHeight() + iOooOOo);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c0210OooO0oO).rightMargin;
    }

    @Override // com.ninja.engine.Y5
    @InterfaceC5202t0
    public void Oooo000(@InterfaceC1485da InterfaceC1853j6 interfaceC1853j6) {
        this.OoooOo0.OooO0OO(interfaceC1853j6);
    }

    public boolean Oooo00O() {
        ActionMenuView actionMenuView = this.OooOOoo;
        return actionMenuView != null && actionMenuView.Oooo0oO();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public boolean Oooo00o() {
        Layout layout;
        TextView textView = this.OooOo00;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            if (layout.getEllipsisCount(i) > 0) {
                return true;
            }
        }
        return false;
    }

    public final int Oooo0O0(View view, int i, int[] iArr, int i2) {
        C0210OooO0oO c0210OooO0oO = (C0210OooO0oO) view.getLayoutParams();
        int i3 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).rightMargin - iArr[1];
        int iMax = i - Math.max(0, i3);
        iArr[1] = Math.max(0, -i3);
        int iOooOOo = OooOOo(view, i2);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iOooOOo, iMax, view.getMeasuredHeight() + iOooOOo);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c0210OooO0oO).leftMargin);
    }

    public final int Oooo0OO(View view, int i, int i2, int i3, int i4, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i5 = marginLayoutParams.leftMargin - iArr[0];
        int i6 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i5) + Math.max(0, i6);
        iArr[0] = Math.max(0, -i5);
        iArr[1] = Math.max(0, -i6);
        view.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + iMax + i2, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public final void Oooo0o() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.OoooOo0.OooO0oo(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.OoooOoO = currentMenuItems2;
    }

    public final void Oooo0o0(View view, int i, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i5 >= 0) {
            if (mode != 0) {
                i5 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i5);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final void Oooo0oO() {
        removeCallbacks(this.ooOO);
        post(this.ooOO);
    }

    public void Oooo0oo() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C0210OooO0oO) childAt.getLayoutParams()).OooO0O0 != 2 && childAt != this.OooOOoo) {
                removeViewAt(childCount);
                this.OoooOOO.add(childAt);
            }
        }
    }

    public void OoooO(Context context, @InterfaceC5439ww int i) {
        this.OooOooo = i;
        TextView textView = this.OooOo0;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void OoooO0(C0177OooO0o0 c0177OooO0o0, androidx.appcompat.widget.OooO00o oooO00o) {
        if (c0177OooO0o0 == null && this.OooOOoo == null) {
            return;
        }
        OooOO0o();
        C0177OooO0o0 c0177OooO0o0OoooO0 = this.OooOOoo.OoooO0();
        if (c0177OooO0o0OoooO0 == c0177OooO0o0) {
            return;
        }
        if (c0177OooO0o0OoooO0 != null) {
            c0177OooO0o0OoooO0.OoooO(this.OooooO0);
            c0177OooO0o0OoooO0.OoooO(this.OooooOO);
        }
        if (this.OooooOO == null) {
            this.OooooOO = new OooO0o();
        }
        oooO00o.Oooo0OO(true);
        if (c0177OooO0o0 != null) {
            c0177OooO0o0.OooO0OO(oooO00o, this.OooOoo0);
            c0177OooO0o0.OooO0OO(this.OooooOO, this.OooOoo0);
        } else {
            oooO00o.OooO(this.OooOoo0, null);
            this.OooooOO.OooO(this.OooOoo0, null);
            oooO00o.OooO0Oo(true);
            this.OooooOO.OooO0Oo(true);
        }
        this.OooOOoo.setPopupTheme(this.OooOoo);
        this.OooOOoo.setPresenter(oooO00o);
        this.OooooO0 = oooO00o;
        OoooOoO();
    }

    public void OoooO00(int i, int i2) {
        OooO();
        this.Oooo0o0.OooO0oO(i, i2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooO0O(OooOO0.OooO00o oooO00o, C0177OooO0o0.OooO00o oooO00o2) {
        this.OooooOo = oooO00o;
        this.Oooooo0 = oooO00o2;
        ActionMenuView actionMenuView = this.OooOOoo;
        if (actionMenuView != null) {
            actionMenuView.OoooO0O(oooO00o, oooO00o2);
        }
    }

    public void OoooOO0(int i, int i2, int i3, int i4) {
        this.Oooo00o = i;
        this.Oooo0O0 = i2;
        this.Oooo0 = i3;
        this.Oooo0OO = i4;
        requestLayout();
    }

    public final boolean OoooOOO() {
        if (!this.Oooooo) {
            return false;
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (OoooOOo(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean OoooOOo(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public boolean OoooOo0() {
        ActionMenuView actionMenuView = this.OooOOoo;
        return actionMenuView != null && actionMenuView.OoooO();
    }

    public void OoooOoO() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherOooO00o = C0209OooO0o0.OooO00o(this);
            boolean z = OooOo() && onBackInvokedDispatcherOooO00o != null && isAttachedToWindow() && this.o0OoOo0;
            if (z && this.Ooooooo == null) {
                if (this.OoooooO == null) {
                    this.OoooooO = C0209OooO0o0.OooO0O0(new Runnable() { // from class: com.ninja.engine.hA
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.OooOOoo.OooO0o();
                        }
                    });
                }
                C0209OooO0o0.OooO0OO(onBackInvokedDispatcherOooO00o, this.OoooooO);
            } else {
                if (z || (onBackInvokedDispatcher = this.Ooooooo) == null) {
                    return;
                }
                C0209OooO0o0.OooO0Oo(onBackInvokedDispatcher, this.OoooooO);
                onBackInvokedDispatcherOooO00o = null;
            }
            this.Ooooooo = onBackInvokedDispatcherOooO00o;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C0210OooO0oO);
    }

    @InterfaceC0711Ka
    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.OooOoO;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @InterfaceC0711Ka
    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.OooOoO;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C0479Bn c0479Bn = this.Oooo0o0;
        if (c0479Bn != null) {
            return c0479Bn.OooO00o();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i = this.Oooo0oO;
        return i != Integer.MIN_VALUE ? i : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C0479Bn c0479Bn = this.Oooo0o0;
        if (c0479Bn != null) {
            return c0479Bn.OooO0O0();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C0479Bn c0479Bn = this.Oooo0o0;
        if (c0479Bn != null) {
            return c0479Bn.OooO0OO();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C0479Bn c0479Bn = this.Oooo0o0;
        if (c0479Bn != null) {
            return c0479Bn.OooO0Oo();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i = this.Oooo0o;
        return i != Integer.MIN_VALUE ? i : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C0177OooO0o0 c0177OooO0o0OoooO0;
        ActionMenuView actionMenuView = this.OooOOoo;
        return (actionMenuView == null || (c0177OooO0o0OoooO0 = actionMenuView.OoooO0()) == null || !c0177OooO0o0OoooO0.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.Oooo0oO, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.Oooo0o, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.OooOo0o;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.OooOo0o;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        OooOO0O();
        return this.OooOOoo.getMenu();
    }

    @PH
    @InterfaceC0711Ka
    public View getNavButtonView() {
        return this.OooOo0O;
    }

    @InterfaceC0711Ka
    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.OooOo0O;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    @InterfaceC0711Ka
    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.OooOo0O;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public androidx.appcompat.widget.OooO00o getOuterActionMenuPresenter() {
        return this.OooooO0;
    }

    @InterfaceC0711Ka
    public Drawable getOverflowIcon() {
        OooOO0O();
        return this.OooOOoo.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.OooOoo0;
    }

    @InterfaceC5439ww
    public int getPopupTheme() {
        return this.OooOoo;
    }

    public CharSequence getSubtitle() {
        return this.OoooO00;
    }

    @PH
    @InterfaceC0711Ka
    public final TextView getSubtitleTextView() {
        return this.OooOo0;
    }

    public CharSequence getTitle() {
        return this.Oooo;
    }

    public int getTitleMarginBottom() {
        return this.Oooo0OO;
    }

    public int getTitleMarginEnd() {
        return this.Oooo0;
    }

    public int getTitleMarginStart() {
        return this.Oooo00o;
    }

    public int getTitleMarginTop() {
        return this.Oooo0O0;
    }

    @PH
    @InterfaceC0711Ka
    public final TextView getTitleTextView() {
        return this.OooOo00;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public InterfaceC3458oOO000 getWrapper() {
        if (this.Ooooo0o == null) {
            this.Ooooo0o = new C0200OooO0oO(this, true);
        }
        return this.Ooooo0o;
    }

    public void o000oOoO(Context context, @InterfaceC5439ww int i) {
        this.OooOooO = i;
        TextView textView = this.OooOo00;
        if (textView != null) {
            textView.setTextAppearance(context, i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        OoooOoO();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.ooOO);
        OoooOoO();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.OoooOO0 = false;
        }
        if (!this.OoooOO0) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.OoooOO0 = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.OoooOO0 = false;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0224  */
    /* JADX WARN: Code duplicated, block: B:103:0x0238  */
    /* JADX WARN: Code duplicated, block: B:104:0x025b  */
    /* JADX WARN: Code duplicated, block: B:106:0x025e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0280  */
    /* JADX WARN: Code duplicated, block: B:109:0x0283  */
    /* JADX WARN: Code duplicated, block: B:112:0x0297 A[LOOP:0: B:111:0x0295->B:112:0x0297, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x02b9 A[LOOP:1: B:114:0x02b7->B:115:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:119:0x02e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02f2 A[LOOP:2: B:123:0x02f0->B:124:0x02f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x0067  */
    /* JADX WARN: Code duplicated, block: B:26:0x0073  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0112  */
    /* JADX WARN: Code duplicated, block: B:54:0x0120 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    /* JADX WARN: Code duplicated, block: B:56:0x0125  */
    /* JADX WARN: Code duplicated, block: B:58:0x0129  */
    /* JADX WARN: Code duplicated, block: B:59:0x012c  */
    /* JADX WARN: Code duplicated, block: B:62:0x013c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0144 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:71:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0161  */
    /* JADX WARN: Code duplicated, block: B:75:0x0173  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    /* JADX WARN: Code duplicated, block: B:78:0x0181  */
    /* JADX WARN: Code duplicated, block: B:80:0x018d  */
    /* JADX WARN: Code duplicated, block: B:81:0x019b  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:93:0x0211  */
    /* JADX WARN: Code duplicated, block: B:95:0x0214  */
    /* JADX WARN: Code duplicated, block: B:97:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x021f  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iOooo0;
        int iOooo0O0;
        int iMax;
        int iMin;
        boolean zOoooOOo;
        boolean zOoooOOo2;
        int measuredHeight;
        TextView textView;
        TextView textView2;
        C0210OooO0oO c0210OooO0oO;
        C0210OooO0oO c0210OooO0oO2;
        boolean z2;
        int i5;
        int i6;
        int paddingTop;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int size;
        int iOooo1;
        int i19;
        int i20;
        int size2;
        int i21;
        int i22;
        int i23;
        int size3;
        ImageView imageView;
        View view;
        ActionMenuView actionMenuView;
        ImageButton imageButton;
        boolean z3 = getLayoutDirection() == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i24 = width - paddingRight;
        int[] iArr = this.OoooOOo;
        iArr[1] = 0;
        iArr[0] = 0;
        int iOooooo = C1864jG.Oooooo(this);
        int iMin2 = iOooooo >= 0 ? Math.min(iOooooo, i4 - i2) : 0;
        if (OoooOOo(this.OooOo0O)) {
            ImageButton imageButton2 = this.OooOo0O;
            if (z3) {
                iOooo0O0 = Oooo0O0(imageButton2, i24, iArr, iMin2);
                iOooo0 = paddingLeft;
            } else {
                iOooo0 = Oooo0(imageButton2, paddingLeft, iArr, iMin2);
            }
            if (OoooOOo(this.OooOoO)) {
                imageButton = this.OooOoO;
                if (z3) {
                    iOooo0O0 = Oooo0O0(imageButton, iOooo0O0, iArr, iMin2);
                } else {
                    iOooo0 = Oooo0(imageButton, iOooo0, iArr, iMin2);
                }
            }
            if (OoooOOo(this.OooOOoo)) {
                actionMenuView = this.OooOOoo;
                if (z3) {
                    iOooo0 = Oooo0(actionMenuView, iOooo0, iArr, iMin2);
                } else {
                    iOooo0O0 = Oooo0O0(actionMenuView, iOooo0O0, iArr, iMin2);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iOooo0);
            iArr[1] = Math.max(0, currentContentInsetRight - (i24 - iOooo0O0));
            iMax = Math.max(iOooo0, currentContentInsetLeft);
            iMin = Math.min(iOooo0O0, i24 - currentContentInsetRight);
            if (OoooOOo(this.OooOoOO)) {
                view = this.OooOoOO;
                if (z3) {
                    iMin = Oooo0O0(view, iMin, iArr, iMin2);
                } else {
                    iMax = Oooo0(view, iMax, iArr, iMin2);
                }
            }
            if (OoooOOo(this.OooOo0o)) {
                imageView = this.OooOo0o;
                if (z3) {
                    iMin = Oooo0O0(imageView, iMin, iArr, iMin2);
                } else {
                    iMax = Oooo0(imageView, iMax, iArr, iMin2);
                }
            }
            zOoooOOo = OoooOOo(this.OooOo00);
            zOoooOOo2 = OoooOOo(this.OooOo0);
            if (zOoooOOo) {
                C0210OooO0oO c0210OooO0oO3 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                measuredHeight = ((ViewGroup.MarginLayoutParams) c0210OooO0oO3).topMargin + this.OooOo00.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zOoooOOo2) {
                C0210OooO0oO c0210OooO0oO4 = (C0210OooO0oO) this.OooOo0.getLayoutParams();
                measuredHeight += ((ViewGroup.MarginLayoutParams) c0210OooO0oO4).topMargin + this.OooOo0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO4).bottomMargin;
            }
            if (!zOoooOOo || zOoooOOo2) {
                if (zOoooOOo) {
                    textView = this.OooOo00;
                } else {
                    textView = this.OooOo0;
                }
                if (zOoooOOo2) {
                    textView2 = this.OooOo0;
                } else {
                    textView2 = this.OooOo00;
                }
                c0210OooO0oO = (C0210OooO0oO) textView.getLayoutParams();
                c0210OooO0oO2 = (C0210OooO0oO) textView2.getLayoutParams();
                z2 = (!zOoooOOo && this.OooOo00.getMeasuredWidth() > 0) || (zOoooOOo2 && this.OooOo0.getMeasuredWidth() > 0);
                i5 = this.Oooo0oo & C2517o00oO00O.OooOOOO;
                i6 = paddingLeft;
                if (i5 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin + this.Oooo0O0;
                } else if (i5 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                    i14 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin;
                    i15 = this.Oooo0O0;
                    if (iMax2 < i14 + i15) {
                        iMax2 = i14 + i15;
                    } else {
                        i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                        i17 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).bottomMargin;
                        i18 = this.Oooo0OO;
                        if (i16 < i17 + i18) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0210OooO0oO2).bottomMargin + i18) - i16));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0210OooO0oO2).bottomMargin) - this.Oooo0OO) - measuredHeight;
                }
                if (z3) {
                    if (z2) {
                        i11 = this.Oooo00o;
                    } else {
                        i11 = 0;
                    }
                    int i25 = i11 - iArr[1];
                    iMin -= Math.max(0, i25);
                    iArr[1] = Math.max(0, -i25);
                    if (zOoooOOo) {
                        C0210OooO0oO c0210OooO0oO5 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                        int measuredWidth = iMin - this.OooOo00.getMeasuredWidth();
                        int measuredHeight2 = this.OooOo00.getMeasuredHeight() + paddingTop;
                        this.OooOo00.layout(measuredWidth, paddingTop, iMin, measuredHeight2);
                        i12 = measuredWidth - this.Oooo0;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) c0210OooO0oO5).bottomMargin;
                    } else {
                        i12 = iMin;
                    }
                    if (zOoooOOo2) {
                        int i26 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210OooO0oO) this.OooOo0.getLayoutParams())).topMargin;
                        this.OooOo0.layout(iMin - this.OooOo0.getMeasuredWidth(), i26, iMin, this.OooOo0.getMeasuredHeight() + i26);
                        i13 = iMin - this.Oooo0;
                    } else {
                        i13 = iMin;
                    }
                    if (z2) {
                        iMin = Math.min(i12, i13);
                    }
                    iMax = iMax;
                } else {
                    if (z2) {
                        i7 = this.Oooo00o;
                    } else {
                        i7 = 0;
                    }
                    i8 = 0;
                    int i27 = i7 - iArr[0];
                    iMax += Math.max(0, i27);
                    iArr[0] = Math.max(0, -i27);
                    if (zOoooOOo) {
                        C0210OooO0oO c0210OooO0oO6 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                        int measuredWidth2 = this.OooOo00.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.OooOo00.getMeasuredHeight() + paddingTop;
                        this.OooOo00.layout(iMax, paddingTop, measuredWidth2, measuredHeight3);
                        i9 = measuredWidth2 + this.Oooo0;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) c0210OooO0oO6).bottomMargin;
                    } else {
                        i9 = iMax;
                    }
                    if (zOoooOOo2) {
                        int i28 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210OooO0oO) this.OooOo0.getLayoutParams())).topMargin;
                        int measuredWidth3 = this.OooOo0.getMeasuredWidth() + iMax;
                        this.OooOo0.layout(iMax, i28, measuredWidth3, this.OooOo0.getMeasuredHeight() + i28);
                        i10 = measuredWidth3 + this.Oooo0;
                    } else {
                        i10 = iMax;
                    }
                    if (z2) {
                        iMax = Math.max(i9, i10);
                    }
                }
                OooO0O0(this.o000oOoO, 3);
                size = this.o000oOoO.size();
                iOooo1 = iMax;
                for (i19 = 0; i19 < size; i19++) {
                    iOooo1 = Oooo0(this.o000oOoO.get(i19), iOooo1, iArr, iMin2);
                }
                i20 = iMin2;
                OooO0O0(this.o000oOoO, 5);
                size2 = this.o000oOoO.size();
                for (i21 = 0; i21 < size2; i21++) {
                    iMin = Oooo0O0(this.o000oOoO.get(i21), iMin, iArr, i20);
                }
                OooO0O0(this.o000oOoO, 1);
                int iOooOo0o = OooOo0o(this.o000oOoO, iArr);
                i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (iOooOo0o / 2);
                i23 = iOooOo0o + i22;
                if (i22 >= iOooo1) {
                    if (i23 > iMin) {
                        iOooo1 = i22 - (i23 - iMin);
                    } else {
                        iOooo1 = i22;
                    }
                }
                size3 = this.o000oOoO.size();
                while (i8 < size3) {
                    iOooo1 = Oooo0(this.o000oOoO.get(i8), iOooo1, iArr, i20);
                    i8++;
                }
                this.o000oOoO.clear();
            }
            i6 = paddingLeft;
            iMin2 = iMin2;
            i8 = 0;
            OooO0O0(this.o000oOoO, 3);
            size = this.o000oOoO.size();
            iOooo1 = iMax;
            while (i19 < size) {
                iOooo1 = Oooo0(this.o000oOoO.get(i19), iOooo1, iArr, iMin2);
            }
            i20 = iMin2;
            OooO0O0(this.o000oOoO, 5);
            size2 = this.o000oOoO.size();
            while (i21 < size2) {
                iMin = Oooo0O0(this.o000oOoO.get(i21), iMin, iArr, i20);
            }
            OooO0O0(this.o000oOoO, 1);
            int iOooOo0o2 = OooOo0o(this.o000oOoO, iArr);
            i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (iOooOo0o2 / 2);
            i23 = iOooOo0o2 + i22;
            if (i22 >= iOooo1) {
                if (i23 > iMin) {
                    iOooo1 = i22 - (i23 - iMin);
                } else {
                    iOooo1 = i22;
                }
            }
            size3 = this.o000oOoO.size();
            while (i8 < size3) {
                iOooo1 = Oooo0(this.o000oOoO.get(i8), iOooo1, iArr, i20);
                i8++;
            }
            this.o000oOoO.clear();
        }
        iOooo0 = paddingLeft;
        iOooo0O0 = i24;
        if (OoooOOo(this.OooOoO)) {
            imageButton = this.OooOoO;
            if (z3) {
                iOooo0O0 = Oooo0O0(imageButton, iOooo0O0, iArr, iMin2);
            } else {
                iOooo0 = Oooo0(imageButton, iOooo0, iArr, iMin2);
            }
        }
        if (OoooOOo(this.OooOOoo)) {
            actionMenuView = this.OooOOoo;
            if (z3) {
                iOooo0 = Oooo0(actionMenuView, iOooo0, iArr, iMin2);
            } else {
                iOooo0O0 = Oooo0O0(actionMenuView, iOooo0O0, iArr, iMin2);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iOooo0);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i24 - iOooo0O0));
        iMax = Math.max(iOooo0, currentContentInsetLeft2);
        iMin = Math.min(iOooo0O0, i24 - currentContentInsetRight2);
        if (OoooOOo(this.OooOoOO)) {
            view = this.OooOoOO;
            if (z3) {
                iMin = Oooo0O0(view, iMin, iArr, iMin2);
            } else {
                iMax = Oooo0(view, iMax, iArr, iMin2);
            }
        }
        if (OoooOOo(this.OooOo0o)) {
            imageView = this.OooOo0o;
            if (z3) {
                iMin = Oooo0O0(imageView, iMin, iArr, iMin2);
            } else {
                iMax = Oooo0(imageView, iMax, iArr, iMin2);
            }
        }
        zOoooOOo = OoooOOo(this.OooOo00);
        zOoooOOo2 = OoooOOo(this.OooOo0);
        if (zOoooOOo) {
            C0210OooO0oO c0210OooO0oO7 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
            measuredHeight = ((ViewGroup.MarginLayoutParams) c0210OooO0oO7).topMargin + this.OooOo00.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO7).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zOoooOOo2) {
            C0210OooO0oO c0210OooO0oO8 = (C0210OooO0oO) this.OooOo0.getLayoutParams();
            measuredHeight += ((ViewGroup.MarginLayoutParams) c0210OooO0oO8).topMargin + this.OooOo0.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO8).bottomMargin;
        }
        if (zOoooOOo) {
            if (zOoooOOo) {
                textView = this.OooOo00;
            } else {
                textView = this.OooOo0;
            }
            if (zOoooOOo2) {
                textView2 = this.OooOo0;
            } else {
                textView2 = this.OooOo00;
            }
            c0210OooO0oO = (C0210OooO0oO) textView.getLayoutParams();
            c0210OooO0oO2 = (C0210OooO0oO) textView2.getLayoutParams();
            if (zOoooOOo) {
            }
            i5 = this.Oooo0oo & C2517o00oO00O.OooOOOO;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin + this.Oooo0O0;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin;
                i15 = this.Oooo0O0;
                if (iMax2 < i14 + i15) {
                    iMax2 = i14 + i15;
                } else {
                    i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).bottomMargin;
                    i18 = this.Oooo0OO;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0210OooO0oO2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0210OooO0oO2).bottomMargin) - this.Oooo0OO) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i11 = this.Oooo00o;
                } else {
                    i11 = 0;
                }
                int i29 = i11 - iArr[1];
                iMin -= Math.max(0, i29);
                iArr[1] = Math.max(0, -i29);
                if (zOoooOOo) {
                    C0210OooO0oO c0210OooO0oO9 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                    int measuredWidth4 = iMin - this.OooOo00.getMeasuredWidth();
                    int measuredHeight4 = this.OooOo00.getMeasuredHeight() + paddingTop;
                    this.OooOo00.layout(measuredWidth4, paddingTop, iMin, measuredHeight4);
                    i12 = measuredWidth4 - this.Oooo0;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) c0210OooO0oO9).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zOoooOOo2) {
                    int i210 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210OooO0oO) this.OooOo0.getLayoutParams())).topMargin;
                    this.OooOo0.layout(iMin - this.OooOo0.getMeasuredWidth(), i210, iMin, this.OooOo0.getMeasuredHeight() + i210);
                    i13 = iMin - this.Oooo0;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = iMax;
                i8 = 0;
            } else {
                if (z2) {
                    i7 = this.Oooo00o;
                } else {
                    i7 = 0;
                }
                i8 = 0;
                int i211 = i7 - iArr[0];
                iMax += Math.max(0, i211);
                iArr[0] = Math.max(0, -i211);
                if (zOoooOOo) {
                    C0210OooO0oO c0210OooO0oO10 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                    int measuredWidth5 = this.OooOo00.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.OooOo00.getMeasuredHeight() + paddingTop;
                    this.OooOo00.layout(iMax, paddingTop, measuredWidth5, measuredHeight5);
                    i9 = measuredWidth5 + this.Oooo0;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) c0210OooO0oO10).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zOoooOOo2) {
                    int i212 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210OooO0oO) this.OooOo0.getLayoutParams())).topMargin;
                    int measuredWidth6 = this.OooOo0.getMeasuredWidth() + iMax;
                    this.OooOo0.layout(iMax, i212, measuredWidth6, this.OooOo0.getMeasuredHeight() + i212);
                    i10 = measuredWidth6 + this.Oooo0;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        } else {
            if (zOoooOOo) {
                textView = this.OooOo00;
            } else {
                textView = this.OooOo0;
            }
            if (zOoooOOo2) {
                textView2 = this.OooOo0;
            } else {
                textView2 = this.OooOo00;
            }
            c0210OooO0oO = (C0210OooO0oO) textView.getLayoutParams();
            c0210OooO0oO2 = (C0210OooO0oO) textView2.getLayoutParams();
            if (zOoooOOo) {
            }
            i5 = this.Oooo0oo & C2517o00oO00O.OooOOOO;
            i6 = paddingLeft;
            if (i5 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin + this.Oooo0O0;
            } else if (i5 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - measuredHeight) / 2;
                i14 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).topMargin;
                i15 = this.Oooo0O0;
                if (iMax2 < i14 + i15) {
                    iMax2 = i14 + i15;
                } else {
                    i16 = (((height - paddingBottom) - measuredHeight) - iMax2) - paddingTop2;
                    i17 = ((ViewGroup.MarginLayoutParams) c0210OooO0oO).bottomMargin;
                    i18 = this.Oooo0OO;
                    if (i16 < i17 + i18) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) c0210OooO0oO2).bottomMargin + i18) - i16));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) c0210OooO0oO2).bottomMargin) - this.Oooo0OO) - measuredHeight;
            }
            if (z3) {
                if (z2) {
                    i11 = this.Oooo00o;
                } else {
                    i11 = 0;
                }
                int i213 = i11 - iArr[1];
                iMin -= Math.max(0, i213);
                iArr[1] = Math.max(0, -i213);
                if (zOoooOOo) {
                    C0210OooO0oO c0210OooO0oO11 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                    int measuredWidth7 = iMin - this.OooOo00.getMeasuredWidth();
                    int measuredHeight6 = this.OooOo00.getMeasuredHeight() + paddingTop;
                    this.OooOo00.layout(measuredWidth7, paddingTop, iMin, measuredHeight6);
                    i12 = measuredWidth7 - this.Oooo0;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) c0210OooO0oO11).bottomMargin;
                } else {
                    i12 = iMin;
                }
                if (zOoooOOo2) {
                    int i214 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210OooO0oO) this.OooOo0.getLayoutParams())).topMargin;
                    this.OooOo0.layout(iMin - this.OooOo0.getMeasuredWidth(), i214, iMin, this.OooOo0.getMeasuredHeight() + i214);
                    i13 = iMin - this.Oooo0;
                } else {
                    i13 = iMin;
                }
                if (z2) {
                    iMin = Math.min(i12, i13);
                }
                iMax = iMax;
                i8 = 0;
            } else {
                if (z2) {
                    i7 = this.Oooo00o;
                } else {
                    i7 = 0;
                }
                i8 = 0;
                int i215 = i7 - iArr[0];
                iMax += Math.max(0, i215);
                iArr[0] = Math.max(0, -i215);
                if (zOoooOOo) {
                    C0210OooO0oO c0210OooO0oO12 = (C0210OooO0oO) this.OooOo00.getLayoutParams();
                    int measuredWidth8 = this.OooOo00.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.OooOo00.getMeasuredHeight() + paddingTop;
                    this.OooOo00.layout(iMax, paddingTop, measuredWidth8, measuredHeight7);
                    i9 = measuredWidth8 + this.Oooo0;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) c0210OooO0oO12).bottomMargin;
                } else {
                    i9 = iMax;
                }
                if (zOoooOOo2) {
                    int i216 = paddingTop + ((ViewGroup.MarginLayoutParams) ((C0210OooO0oO) this.OooOo0.getLayoutParams())).topMargin;
                    int measuredWidth9 = this.OooOo0.getMeasuredWidth() + iMax;
                    this.OooOo0.layout(iMax, i216, measuredWidth9, this.OooOo0.getMeasuredHeight() + i216);
                    i10 = measuredWidth9 + this.Oooo0;
                } else {
                    i10 = iMax;
                }
                if (z2) {
                    iMax = Math.max(i9, i10);
                }
            }
        }
        OooO0O0(this.o000oOoO, 3);
        size = this.o000oOoO.size();
        iOooo1 = iMax;
        while (i19 < size) {
            iOooo1 = Oooo0(this.o000oOoO.get(i19), iOooo1, iArr, iMin2);
        }
        i20 = iMin2;
        OooO0O0(this.o000oOoO, 5);
        size2 = this.o000oOoO.size();
        while (i21 < size2) {
            iMin = Oooo0O0(this.o000oOoO.get(i21), iMin, iArr, i20);
        }
        OooO0O0(this.o000oOoO, 1);
        int iOooOo0o3 = OooOo0o(this.o000oOoO, iArr);
        i22 = (i6 + (((width - i6) - paddingRight) / 2)) - (iOooOo0o3 / 2);
        i23 = iOooOo0o3 + i22;
        if (i22 >= iOooo1) {
            if (i23 > iMin) {
                iOooo1 = i22 - (i23 - iMin);
            } else {
                iOooo1 = i22;
            }
        }
        size3 = this.o000oOoO.size();
        while (i8 < size3) {
            iOooo1 = Oooo0(this.o000oOoO.get(i8), iOooo1, iArr, i20);
            i8++;
        }
        this.o000oOoO.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int iCombineMeasuredStates2;
        int iMax2;
        int measuredHeight;
        int[] iArr = this.OoooOOo;
        boolean zOooO0O0 = C5076rH.OooO0O0(this);
        int i3 = !zOooO0O0 ? 1 : 0;
        if (OoooOOo(this.OooOo0O)) {
            Oooo0o0(this.OooOo0O, i, 0, i2, 0, this.Oooo00O);
            measuredWidth = this.OooOo0O.getMeasuredWidth() + OooOo00(this.OooOo0O);
            iMax = Math.max(0, this.OooOo0O.getMeasuredHeight() + OooOo0O(this.OooOo0O));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.OooOo0O.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (OoooOOo(this.OooOoO)) {
            Oooo0o0(this.OooOoO, i, 0, i2, 0, this.Oooo00O);
            measuredWidth = this.OooOoO.getMeasuredWidth() + OooOo00(this.OooOoO);
            iMax = Math.max(iMax, this.OooOoO.getMeasuredHeight() + OooOo0O(this.OooOoO));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.OooOoO.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr[zOooO0O0 ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (OoooOOo(this.OooOOoo)) {
            Oooo0o0(this.OooOOoo, i, iMax3, i2, 0, this.Oooo00O);
            measuredWidth2 = this.OooOOoo.getMeasuredWidth() + OooOo00(this.OooOOoo);
            iMax = Math.max(iMax, this.OooOOoo.getMeasuredHeight() + OooOo0O(this.OooOOoo));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.OooOOoo.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr[i3] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (OoooOOo(this.OooOoOO)) {
            iMax4 += Oooo0OO(this.OooOoOO, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.OooOoOO.getMeasuredHeight() + OooOo0O(this.OooOoOO));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.OooOoOO.getMeasuredState());
        }
        if (OoooOOo(this.OooOo0o)) {
            iMax4 += Oooo0OO(this.OooOo0o, i, iMax4, i2, 0, iArr);
            iMax = Math.max(iMax, this.OooOo0o.getMeasuredHeight() + OooOo0O(this.OooOo0o));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.OooOo0o.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (((C0210OooO0oO) childAt.getLayoutParams()).OooO0O0 == 0 && OoooOOo(childAt)) {
                iMax4 += Oooo0OO(childAt, i, iMax4, i2, 0, iArr);
                iMax = Math.max(iMax, childAt.getMeasuredHeight() + OooOo0O(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
            }
        }
        int i5 = this.Oooo0O0 + this.Oooo0OO;
        int i6 = this.Oooo00o + this.Oooo0;
        if (OoooOOo(this.OooOo00)) {
            Oooo0OO(this.OooOo00, i, iMax4 + i6, i2, i5, iArr);
            int measuredWidth3 = this.OooOo00.getMeasuredWidth() + OooOo00(this.OooOo00);
            measuredHeight = this.OooOo00.getMeasuredHeight() + OooOo0O(this.OooOo00);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.OooOo00.getMeasuredState());
            iMax2 = measuredWidth3;
        } else {
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
            measuredHeight = 0;
        }
        if (OoooOOo(this.OooOo0)) {
            iMax2 = Math.max(iMax2, Oooo0OO(this.OooOo0, i, iMax4 + i6, i2, measuredHeight + i5, iArr));
            measuredHeight += this.OooOo0.getMeasuredHeight() + OooOo0O(this.OooOo0);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.OooOo0.getMeasuredState());
        }
        int iMax5 = Math.max(iMax, measuredHeight);
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax4 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i, (-16777216) & iCombineMeasuredStates2), OoooOOO() ? 0 : View.resolveSizeAndState(Math.max(iMax5 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i2, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof OooO)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO oooO = (OooO) parcelable;
        super.onRestoreInstanceState(oooO.OooO00o());
        ActionMenuView actionMenuView = this.OooOOoo;
        C0177OooO0o0 c0177OooO0o0OoooO0 = actionMenuView != null ? actionMenuView.OoooO0() : null;
        int i = oooO.OooOo0;
        if (i != 0 && this.OooooOO != null && c0177OooO0o0OoooO0 != null && (menuItemFindItem = c0177OooO0o0OoooO0.findItem(i)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (oooO.OooOo0O) {
            Oooo0oO();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        OooO();
        this.Oooo0o0.OooO0o(i == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C0179OooO0oo c0179OooO0oo;
        OooO oooO = new OooO(super.onSaveInstanceState());
        OooO0o oooO0o = this.OooooOO;
        if (oooO0o != null && (c0179OooO0oo = oooO0o.OooOo00) != null) {
            oooO.OooOo0 = c0179OooO0oo.getItemId();
        }
        oooO.OooOo0O = Oooo00O();
        return oooO;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.OoooO = false;
        }
        if (!this.OoooO) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.OoooO = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.OoooO = false;
        }
        return true;
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if (this.o0OoOo0 != z) {
            this.o0OoOo0 = z;
            OoooOoO();
        }
    }

    public void setCollapseContentDescription(@InterfaceC1513dw int i) {
        setCollapseContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setCollapseIcon(@InterfaceC3612oOOOo00 int i) {
        setCollapseIcon(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setCollapsible(boolean z) {
        this.Oooooo = z;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.Oooo0oO) {
            this.Oooo0oO = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i) {
        if (i < 0) {
            i = Integer.MIN_VALUE;
        }
        if (i != this.Oooo0o) {
            this.Oooo0o = i;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(@InterfaceC3612oOOOo00 int i) {
        setLogo(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setLogoDescription(@InterfaceC1513dw int i) {
        setLogoDescription(getContext().getText(i));
    }

    public void setNavigationContentDescription(@InterfaceC1513dw int i) {
        setNavigationContentDescription(i != 0 ? getContext().getText(i) : null);
    }

    public void setNavigationIcon(@InterfaceC3612oOOOo00 int i) {
        setNavigationIcon(C2503o00o0o0O.OooO0O0(getContext(), i));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        OooOOO0();
        this.OooOo0O.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC0211OooO0oo interfaceC0211OooO0oo) {
        this.OoooOoo = interfaceC0211OooO0oo;
    }

    public void setOverflowIcon(@InterfaceC0711Ka Drawable drawable) {
        OooOO0O();
        this.OooOOoo.setOverflowIcon(drawable);
    }

    public void setPopupTheme(@InterfaceC5439ww int i) {
        if (this.OooOoo != i) {
            this.OooOoo = i;
            if (i == 0) {
                this.OooOoo0 = getContext();
            } else {
                this.OooOoo0 = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    public void setSubtitle(@InterfaceC1513dw int i) {
        setSubtitle(getContext().getText(i));
    }

    public void setSubtitleTextColor(@InterfaceC3158oO0000O int i) {
        setSubtitleTextColor(ColorStateList.valueOf(i));
    }

    public void setTitle(@InterfaceC1513dw int i) {
        setTitle(getContext().getText(i));
    }

    public void setTitleMarginBottom(int i) {
        this.Oooo0OO = i;
        requestLayout();
    }

    public void setTitleMarginEnd(int i) {
        this.Oooo0 = i;
        requestLayout();
    }

    public void setTitleMarginStart(int i) {
        this.Oooo00o = i;
        requestLayout();
    }

    public void setTitleMarginTop(int i) {
        this.Oooo0O0 = i;
        requestLayout();
    }

    public void setTitleTextColor(@InterfaceC3158oO0000O int i) {
        setTitleTextColor(ColorStateList.valueOf(i));
    }

    public Toolbar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o00Oo0o);
    }

    public void setCollapseContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            OooO0oo();
        }
        ImageButton imageButton = this.OooOoO;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null) {
            OooO0oo();
            this.OooOoO.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.OooOoO;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.OooOo);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            OooOO0();
            if (!OooOoo0(this.OooOo0o)) {
                OooO0Oo(this.OooOo0o, true);
            }
        } else {
            ImageView imageView = this.OooOo0o;
            if (imageView != null && OooOoo0(imageView)) {
                removeView(this.OooOo0o);
                this.OoooOOO.remove(this.OooOo0o);
            }
        }
        ImageView imageView2 = this.OooOo0o;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            OooOO0();
        }
        ImageView imageView = this.OooOo0o;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(@InterfaceC0711Ka CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            OooOOO0();
        }
        ImageButton imageButton = this.OooOo0O;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            C4945pA.OooO00o(this.OooOo0O, charSequence);
        }
    }

    public void setNavigationIcon(@InterfaceC0711Ka Drawable drawable) {
        if (drawable != null) {
            OooOOO0();
            if (!OooOoo0(this.OooOo0O)) {
                OooO0Oo(this.OooOo0O, true);
            }
        } else {
            ImageButton imageButton = this.OooOo0O;
            if (imageButton != null && OooOoo0(imageButton)) {
                removeView(this.OooOo0O);
                this.OoooOOO.remove(this.OooOo0O);
            }
        }
        ImageButton imageButton2 = this.OooOo0O;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.OooOo0;
            if (textView != null && OooOoo0(textView)) {
                removeView(this.OooOo0);
                this.OoooOOO.remove(this.OooOo0);
            }
        } else {
            if (this.OooOo0 == null) {
                Context context = getContext();
                C2515o00oO000 c2515o00oO000 = new C2515o00oO000(context);
                this.OooOo0 = c2515o00oO000;
                c2515o00oO000.setSingleLine();
                this.OooOo0.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.OooOooo;
                if (i != 0) {
                    this.OooOo0.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.OoooO0O;
                if (colorStateList != null) {
                    this.OooOo0.setTextColor(colorStateList);
                }
            }
            if (!OooOoo0(this.OooOo0)) {
                OooO0Oo(this.OooOo0, true);
            }
        }
        TextView textView2 = this.OooOo0;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.OoooO00 = charSequence;
    }

    public void setSubtitleTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        this.OoooO0O = colorStateList;
        TextView textView = this.OooOo0;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.OooOo00;
            if (textView != null && OooOoo0(textView)) {
                removeView(this.OooOo00);
                this.OoooOOO.remove(this.OooOo00);
            }
        } else {
            if (this.OooOo00 == null) {
                Context context = getContext();
                C2515o00oO000 c2515o00oO000 = new C2515o00oO000(context);
                this.OooOo00 = c2515o00oO000;
                c2515o00oO000.setSingleLine();
                this.OooOo00.setEllipsize(TextUtils.TruncateAt.END);
                int i = this.OooOooO;
                if (i != 0) {
                    this.OooOo00.setTextAppearance(context, i);
                }
                ColorStateList colorStateList = this.OoooO0;
                if (colorStateList != null) {
                    this.OooOo00.setTextColor(colorStateList);
                }
            }
            if (!OooOoo0(this.OooOo00)) {
                OooO0Oo(this.OooOo00, true);
            }
        }
        TextView textView2 = this.OooOo00;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.Oooo = charSequence;
    }

    public void setTitleTextColor(@InterfaceC1485da ColorStateList colorStateList) {
        this.OoooO0 = colorStateList;
        TextView textView = this.OooOo00;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public Toolbar(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Oooo0oo = 8388627;
        this.o000oOoO = new ArrayList<>();
        this.OoooOOO = new ArrayList<>();
        this.OoooOOo = new int[2];
        this.OoooOo0 = new C1321b6(new Runnable() { // from class: com.ninja.engine.iA
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooOoo();
            }
        });
        this.OoooOoO = new ArrayList<>();
        this.Ooooo00 = new OooO00o();
        this.ooOO = new OooO0O0();
        Sz szOooo00O = Sz.Oooo00O(getContext(), attributeSet, C5554yj.OooOOO0.o0O000O, i, 0);
        C1864jG.o0OoO0o(this, context, C5554yj.OooOOO0.o0O000O, attributeSet, szOooo00O.OooOoo0(), i, 0);
        this.OooOooO = szOooo00O.OooOo0(C5554yj.OooOOO0.o0O0O0o, 0);
        this.OooOooo = szOooo00O.OooOo0(C5554yj.OooOOO0.o0O00o0O, 0);
        this.Oooo0oo = szOooo00O.OooOOOo(C5554yj.OooOOO0.o0OoOoOo, this.Oooo0oo);
        this.Oooo000 = szOooo00O.OooOOOo(C5554yj.OooOOO0.o0OoOoOO, 48);
        int iOooO0o = szOooo00O.OooO0o(C5554yj.OooOOO0.o0O00oO0, 0);
        iOooO0o = szOooo00O.OooOoo(C5554yj.OooOOO0.o0O0O0o0) ? szOooo00O.OooO0o(C5554yj.OooOOO0.o0O0O0o0, iOooO0o) : iOooO0o;
        this.Oooo0OO = iOooO0o;
        this.Oooo0O0 = iOooO0o;
        this.Oooo0 = iOooO0o;
        this.Oooo00o = iOooO0o;
        int iOooO0o2 = szOooo00O.OooO0o(C5554yj.OooOOO0.o0O0oo0o, -1);
        if (iOooO0o2 >= 0) {
            this.Oooo00o = iOooO0o2;
        }
        int iOooO0o3 = szOooo00O.OooO0o(C5554yj.OooOOO0.o0oO0O0o, -1);
        if (iOooO0o3 >= 0) {
            this.Oooo0 = iOooO0o3;
        }
        int iOooO0o4 = szOooo00O.OooO0o(C5554yj.OooOOO0.o0O0O0Oo, -1);
        if (iOooO0o4 >= 0) {
            this.Oooo0O0 = iOooO0o4;
        }
        int iOooO0o5 = szOooo00O.OooO0o(C5554yj.OooOOO0.o0O0O0O, -1);
        if (iOooO0o5 >= 0) {
            this.Oooo0OO = iOooO0o5;
        }
        this.Oooo00O = szOooo00O.OooO0oO(C5554yj.OooOOO0.o0O00OOO, -1);
        int iOooO0o6 = szOooo00O.OooO0o(C5554yj.OooOOO0.o0OoO00O, Integer.MIN_VALUE);
        int iOooO0o7 = szOooo00O.OooO0o(C5554yj.OooOOO0.o0ooOoOO, Integer.MIN_VALUE);
        int iOooO0oO = szOooo00O.OooO0oO(C5554yj.OooOOO0.o0O00, 0);
        int iOooO0oO2 = szOooo00O.OooO0oO(C5554yj.OooOOO0.o0O00O0, 0);
        OooO();
        this.Oooo0o0.OooO0o0(iOooO0oO, iOooO0oO2);
        if (iOooO0o6 != Integer.MIN_VALUE || iOooO0o7 != Integer.MIN_VALUE) {
            this.Oooo0o0.OooO0oO(iOooO0o6, iOooO0o7);
        }
        this.Oooo0o = szOooo00O.OooO0o(C5554yj.OooOOO0.o0O00O0o, Integer.MIN_VALUE);
        this.Oooo0oO = szOooo00O.OooO0o(C5554yj.OooOOO0.o0O000oo, Integer.MIN_VALUE);
        this.OooOo = szOooo00O.OooO0oo(C5554yj.OooOOO0.o0O000o);
        this.OooOoO0 = szOooo00O.OooOo(C5554yj.OooOOO0.o0O000o0);
        CharSequence charSequenceOooOo = szOooo00O.OooOo(C5554yj.OooOOO0.o0O00o);
        if (!TextUtils.isEmpty(charSequenceOooOo)) {
            setTitle(charSequenceOooOo);
        }
        CharSequence charSequenceOooOo2 = szOooo00O.OooOo(C5554yj.OooOOO0.o0O00o00);
        if (!TextUtils.isEmpty(charSequenceOooOo2)) {
            setSubtitle(charSequenceOooOo2);
        }
        this.OooOoo0 = getContext();
        setPopupTheme(szOooo00O.OooOo0(C5554yj.OooOOO0.o0O00Ooo, 0));
        Drawable drawableOooO0oo = szOooo00O.OooO0oo(C5554yj.OooOOO0.o0O00OoO);
        if (drawableOooO0oo != null) {
            setNavigationIcon(drawableOooO0oo);
        }
        CharSequence charSequenceOooOo3 = szOooo00O.OooOo(C5554yj.OooOOO0.o0oO0Ooo);
        if (!TextUtils.isEmpty(charSequenceOooOo3)) {
            setNavigationContentDescription(charSequenceOooOo3);
        }
        Drawable drawableOooO0oo2 = szOooo00O.OooO0oo(C5554yj.OooOOO0.o0O00O);
        if (drawableOooO0oo2 != null) {
            setLogo(drawableOooO0oo2);
        }
        CharSequence charSequenceOooOo4 = szOooo00O.OooOo(C5554yj.OooOOO0.o0O00OO);
        if (!TextUtils.isEmpty(charSequenceOooOo4)) {
            setLogoDescription(charSequenceOooOo4);
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0O0O0oO)) {
            setTitleTextColor(szOooo00O.OooO0Oo(C5554yj.OooOOO0.o0O0O0oO));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0O00o0o)) {
            setSubtitleTextColor(szOooo00O.OooO0Oo(C5554yj.OooOOO0.o0O00o0o));
        }
        if (szOooo00O.OooOoo(C5554yj.OooOOO0.o0O00Oo)) {
            OooOoO(szOooo00O.OooOo0(C5554yj.OooOOO0.o0O00Oo, 0));
        }
        szOooo00O.Oooo0();
    }
}
