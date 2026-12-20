package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.ninja.engine.AbstractC2289o000OO00;
import com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1111Us;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.O0OO0OO;
import com.ninja.engine.Sz;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class ActivityChooserView extends ViewGroup implements androidx.appcompat.widget.OooO0O0.OooO00o {
    public final OooO0o OooOOoo;
    public final ImageView OooOo;
    public final View OooOo0;
    public final ViewOnClickListenerC0187OooO0oO OooOo00;
    public final Drawable OooOo0O;
    public final FrameLayout OooOo0o;
    public final ImageView OooOoO;
    public final FrameLayout OooOoO0;
    public final int OooOoOO;
    public final DataSetObserver OooOoo;
    public AbstractC2289o000OO00 OooOoo0;
    public final ViewTreeObserver.OnGlobalLayoutListener OooOooO;
    public O0OO0OO OooOooo;
    public boolean Oooo0;
    public PopupWindow.OnDismissListener Oooo000;
    public boolean Oooo00O;
    public int Oooo00o;
    public int Oooo0O0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static class InnerLayout extends LinearLayout {
        public static final int[] OooOOoo = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Sz szOooo000 = Sz.Oooo000(context, attributeSet, OooOOoo);
            setBackgroundDrawable(szOooo000.OooO0oo(0));
            szOooo000.Oooo0();
        }
    }

    public class OooO00o extends DataSetObserver {
        public OooO00o() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.OooOOoo.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            super.onInvalidated();
            ActivityChooserView.this.OooOOoo.notifyDataSetInvalidated();
        }
    }

    public class OooO0O0 implements ViewTreeObserver.OnGlobalLayoutListener {
        public OooO0O0() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ActivityChooserView.this.OooO0O0()) {
                if (!ActivityChooserView.this.isShown()) {
                    ActivityChooserView.this.getListPopupWindow().dismiss();
                    return;
                }
                ActivityChooserView.this.getListPopupWindow().OooO00o();
                AbstractC2289o000OO00 abstractC2289o000OO00 = ActivityChooserView.this.OooOoo0;
                if (abstractC2289o000OO00 != null) {
                    abstractC2289o000OO00.OooOOO0(true);
                }
            }
        }
    }

    public class OooO0OO extends View.AccessibilityDelegate {
        public OooO0OO() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            C2247o0000OOO.o000oooO(accessibilityNodeInfo).o0000o0o(true);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$OooO0Oo, reason: case insensitive filesystem */
    public class C0185OooO0Oo extends AbstractViewOnTouchListenerC4183oo00oo0o {
        public C0185OooO0Oo(View view) {
            super(view);
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public InterfaceC1111Us OooO0O0() {
            return ActivityChooserView.this.getListPopupWindow();
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public boolean OooO0OO() {
            ActivityChooserView.this.OooO0OO();
            return true;
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public boolean OooO0Oo() {
            ActivityChooserView.this.OooO00o();
            return true;
        }
    }

    public class OooO0o extends BaseAdapter {
        public static final int OooOoO = 4;
        public static final int OooOoO0 = Integer.MAX_VALUE;
        public static final int OooOoOO = 0;
        public static final int OooOoo = 3;
        public static final int OooOoo0 = 1;
        public androidx.appcompat.widget.OooO0O0 OooOOoo;
        public boolean OooOo0;
        public int OooOo00 = 4;
        public boolean OooOo0O;
        public boolean OooOo0o;

        public OooO0o() {
        }

        public void OooO(boolean z, boolean z2) {
            if (this.OooOo0 == z && this.OooOo0O == z2) {
                return;
            }
            this.OooOo0 = z;
            this.OooOo0O = z2;
            notifyDataSetChanged();
        }

        public int OooO00o() {
            return this.OooOOoo.OooO0o();
        }

        public androidx.appcompat.widget.OooO0O0 OooO0O0() {
            return this.OooOOoo;
        }

        public ResolveInfo OooO0OO() {
            return this.OooOOoo.OooO0oo();
        }

        public int OooO0Oo() {
            return this.OooOOoo.OooOO0();
        }

        public int OooO0o() {
            int i = this.OooOo00;
            this.OooOo00 = Integer.MAX_VALUE;
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
            int count = getCount();
            View view = null;
            int iMax = 0;
            for (int i2 = 0; i2 < count; i2++) {
                view = getView(i2, view, null);
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                iMax = Math.max(iMax, view.getMeasuredWidth());
            }
            this.OooOo00 = i;
            return iMax;
        }

        public boolean OooO0o0() {
            return this.OooOo0;
        }

        public void OooO0oO(androidx.appcompat.widget.OooO0O0 oooO0O0) {
            androidx.appcompat.widget.OooO0O0 OooO0O0 = ActivityChooserView.this.OooOOoo.OooO0O0();
            if (OooO0O0 != null && ActivityChooserView.this.isShown()) {
                OooO0O0.unregisterObserver(ActivityChooserView.this.OooOoo);
            }
            this.OooOOoo = oooO0O0;
            if (oooO0O0 != null && ActivityChooserView.this.isShown()) {
                oooO0O0.registerObserver(ActivityChooserView.this.OooOoo);
            }
            notifyDataSetChanged();
        }

        public void OooO0oo(int i) {
            if (this.OooOo00 != i) {
                this.OooOo00 = i;
                notifyDataSetChanged();
            }
        }

        public void OooOO0(boolean z) {
            if (this.OooOo0o != z) {
                this.OooOo0o = z;
                notifyDataSetChanged();
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int iOooO0o = this.OooOOoo.OooO0o();
            if (!this.OooOo0 && this.OooOOoo.OooO0oo() != null) {
                iOooO0o--;
            }
            int iMin = Math.min(iOooO0o, this.OooOo00);
            return this.OooOo0o ? iMin + 1 : iMin;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType == 1) {
                    return null;
                }
                throw new IllegalArgumentException();
            }
            if (!this.OooOo0 && this.OooOOoo.OooO0oo() != null) {
                i++;
            }
            return this.OooOOoo.OooO0o0(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i) {
            return (this.OooOo0o && i == getCount() - 1) ? 1 : 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                if (view != null && view.getId() == 1) {
                    return view;
                }
                View viewInflate = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C5554yj.OooOO0.OooO0oo, viewGroup, false);
                viewInflate.setId(1);
                ((TextView) viewInflate.findViewById(C5554yj.C5557OooO0oO.o00oO0o)).setText(ActivityChooserView.this.getContext().getString(C5554yj.OooOO0O.OooO0o0));
                return viewInflate;
            }
            if (view == null || view.getId() != C5554yj.C5557OooO0oO.Oooo00o) {
                view = LayoutInflater.from(ActivityChooserView.this.getContext()).inflate(C5554yj.OooOO0.OooO0oo, viewGroup, false);
            }
            PackageManager packageManager = ActivityChooserView.this.getContext().getPackageManager();
            ImageView imageView = (ImageView) view.findViewById(C5554yj.C5557OooO0oO.OooOooo);
            ResolveInfo resolveInfo = (ResolveInfo) getItem(i);
            imageView.setImageDrawable(resolveInfo.loadIcon(packageManager));
            ((TextView) view.findViewById(C5554yj.C5557OooO0oO.o00oO0o)).setText(resolveInfo.loadLabel(packageManager));
            if (this.OooOo0 && i == 0 && this.OooOo0O) {
                view.setActivated(true);
            } else {
                view.setActivated(false);
            }
            return view;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return 3;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$OooO0o0, reason: case insensitive filesystem */
    public class C0186OooO0o0 extends DataSetObserver {
        public C0186OooO0o0() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            super.onChanged();
            ActivityChooserView.this.OooO0o0();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ActivityChooserView$OooO0oO, reason: case insensitive filesystem */
    public class ViewOnClickListenerC0187OooO0oO implements AdapterView.OnItemClickListener, View.OnClickListener, View.OnLongClickListener, PopupWindow.OnDismissListener {
        public ViewOnClickListenerC0187OooO0oO() {
        }

        public final void OooO00o() {
            PopupWindow.OnDismissListener onDismissListener = ActivityChooserView.this.Oooo000;
            if (onDismissListener != null) {
                onDismissListener.onDismiss();
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.OooOoO0) {
                if (view != activityChooserView.OooOo0o) {
                    throw new IllegalArgumentException();
                }
                activityChooserView.Oooo00O = false;
                activityChooserView.OooO0Oo(activityChooserView.Oooo00o);
                return;
            }
            activityChooserView.OooO00o();
            Intent intentOooO0O0 = ActivityChooserView.this.OooOOoo.OooO0O0().OooO0O0(ActivityChooserView.this.OooOOoo.OooO0O0().OooO0oO(ActivityChooserView.this.OooOOoo.OooO0OO()));
            if (intentOooO0O0 != null) {
                intentOooO0O0.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentOooO0O0);
            }
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            OooO00o();
            AbstractC2289o000OO00 abstractC2289o000OO00 = ActivityChooserView.this.OooOoo0;
            if (abstractC2289o000OO00 != null) {
                abstractC2289o000OO00.OooOOO0(false);
            }
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            int itemViewType = ((OooO0o) adapterView.getAdapter()).getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 1) {
                    throw new IllegalArgumentException();
                }
                ActivityChooserView.this.OooO0Oo(Integer.MAX_VALUE);
                return;
            }
            ActivityChooserView.this.OooO00o();
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (activityChooserView.Oooo00O) {
                if (i > 0) {
                    activityChooserView.OooOOoo.OooO0O0().OooOOo(i);
                    return;
                }
                return;
            }
            if (!activityChooserView.OooOOoo.OooO0o0()) {
                i++;
            }
            Intent intentOooO0O0 = ActivityChooserView.this.OooOOoo.OooO0O0().OooO0O0(i);
            if (intentOooO0O0 != null) {
                intentOooO0O0.addFlags(524288);
                ActivityChooserView.this.getContext().startActivity(intentOooO0O0);
            }
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            ActivityChooserView activityChooserView = ActivityChooserView.this;
            if (view != activityChooserView.OooOoO0) {
                throw new IllegalArgumentException();
            }
            if (activityChooserView.OooOOoo.getCount() > 0) {
                ActivityChooserView activityChooserView2 = ActivityChooserView.this;
                activityChooserView2.Oooo00O = true;
                activityChooserView2.OooO0Oo(activityChooserView2.Oooo00o);
            }
            return true;
        }
    }

    public ActivityChooserView(@InterfaceC1485da Context context) {
        this(context, null);
    }

    public boolean OooO00o() {
        if (!OooO0O0()) {
            return true;
        }
        getListPopupWindow().dismiss();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        viewTreeObserver.removeGlobalOnLayoutListener(this.OooOooO);
        return true;
    }

    public boolean OooO0O0() {
        return getListPopupWindow().OooO0OO();
    }

    public boolean OooO0OO() {
        if (OooO0O0() || !this.Oooo0) {
            return false;
        }
        this.Oooo00O = false;
        OooO0Oo(this.Oooo00o);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void OooO0Oo(int i) {
        OooO0o oooO0o;
        if (this.OooOOoo.OooO0O0() == null) {
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
        getViewTreeObserver().addOnGlobalLayoutListener(this.OooOooO);
        ?? r0 = this.OooOoO0.getVisibility() == 0 ? 1 : 0;
        int iOooO00o = this.OooOOoo.OooO00o();
        if (i == Integer.MAX_VALUE || iOooO00o <= i + r0) {
            this.OooOOoo.OooOO0(false);
            oooO0o = this.OooOOoo;
        } else {
            this.OooOOoo.OooOO0(true);
            oooO0o = this.OooOOoo;
            i--;
        }
        oooO0o.OooO0oo(i);
        O0OO0OO listPopupWindow = getListPopupWindow();
        if (listPopupWindow.OooO0OO()) {
            return;
        }
        if (this.Oooo00O || r0 == 0) {
            this.OooOOoo.OooO(true, r0);
        } else {
            this.OooOOoo.OooO(false, false);
        }
        listPopupWindow.OoooOO0(Math.min(this.OooOOoo.OooO0o(), this.OooOoOO));
        listPopupWindow.OooO00o();
        AbstractC2289o000OO00 abstractC2289o000OO00 = this.OooOoo0;
        if (abstractC2289o000OO00 != null) {
            abstractC2289o000OO00.OooOOO0(true);
        }
        listPopupWindow.OooOO0O().setContentDescription(getContext().getString(C5554yj.OooOO0O.OooO0o));
        listPopupWindow.OooOO0O().setSelector(new ColorDrawable(0));
    }

    public void OooO0o0() {
        View view;
        Drawable drawable;
        if (this.OooOOoo.getCount() > 0) {
            this.OooOo0o.setEnabled(true);
        } else {
            this.OooOo0o.setEnabled(false);
        }
        int iOooO00o = this.OooOOoo.OooO00o();
        int iOooO0Oo = this.OooOOoo.OooO0Oo();
        if (iOooO00o == 1 || (iOooO00o > 1 && iOooO0Oo > 0)) {
            this.OooOoO0.setVisibility(0);
            ResolveInfo resolveInfoOooO0OO = this.OooOOoo.OooO0OO();
            PackageManager packageManager = getContext().getPackageManager();
            this.OooOoO.setImageDrawable(resolveInfoOooO0OO.loadIcon(packageManager));
            if (this.Oooo0O0 != 0) {
                this.OooOoO0.setContentDescription(getContext().getString(this.Oooo0O0, resolveInfoOooO0OO.loadLabel(packageManager)));
            }
        } else {
            this.OooOoO0.setVisibility(8);
        }
        if (this.OooOoO0.getVisibility() == 0) {
            view = this.OooOo0;
            drawable = this.OooOo0O;
        } else {
            view = this.OooOo0;
            drawable = null;
        }
        view.setBackgroundDrawable(drawable);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public androidx.appcompat.widget.OooO0O0 getDataModel() {
        return this.OooOOoo.OooO0O0();
    }

    public O0OO0OO getListPopupWindow() {
        if (this.OooOooo == null) {
            O0OO0OO o0oo0oo = new O0OO0OO(getContext());
            this.OooOooo = o0oo0oo;
            o0oo0oo.OooOOo0(this.OooOOoo);
            this.OooOooo.OoooO0O(this);
            this.OooOooo.OooooO0(true);
            this.OooOooo.OooooOo(this.OooOo00);
            this.OooOooo.OooooOO(this.OooOo00);
        }
        return this.OooOooo;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        androidx.appcompat.widget.OooO0O0 OooO0O1 = this.OooOOoo.OooO0O0();
        if (OooO0O1 != null) {
            OooO0O1.registerObserver(this.OooOoo);
        }
        this.Oooo0 = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        androidx.appcompat.widget.OooO0O0 OooO0O1 = this.OooOOoo.OooO0O0();
        if (OooO0O1 != null) {
            OooO0O1.unregisterObserver(this.OooOoo);
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.OooOooO);
        }
        if (OooO0O0()) {
            OooO00o();
        }
        this.Oooo0 = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.OooOo0.layout(0, 0, i3 - i, i4 - i2);
        if (OooO0O0()) {
            return;
        }
        OooO00o();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        View view = this.OooOo0;
        if (this.OooOoO0.getVisibility() != 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824);
        }
        measureChild(view, i, i2);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    @Override // androidx.appcompat.widget.OooO0O0.OooO00o
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public void setActivityChooserModel(androidx.appcompat.widget.OooO0O0 oooO0O0) {
        this.OooOOoo.OooO0oO(oooO0O0);
        if (OooO0O0()) {
            OooO00o();
            OooO0OO();
        }
    }

    public void setDefaultActionButtonContentDescription(int i) {
        this.Oooo0O0 = i;
    }

    public void setExpandActivityOverflowButtonContentDescription(int i) {
        this.OooOo.setContentDescription(getContext().getString(i));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.OooOo.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i) {
        this.Oooo00o = i;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.Oooo000 = onDismissListener;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setProvider(AbstractC2289o000OO00 abstractC2289o000OO00) {
        this.OooOoo0 = abstractC2289o000OO00;
    }

    public ActivityChooserView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOoo = new OooO00o();
        this.OooOooO = new OooO0O0();
        this.Oooo00o = 4;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5554yj.OooOOO0.OoooO00, i, 0);
        C1864jG.o0OoO0o(this, context, C5554yj.OooOOO0.OoooO00, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        this.Oooo00o = typedArrayObtainStyledAttributes.getInt(C5554yj.OooOOO0.OoooO0O, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C5554yj.OooOOO0.OoooO0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(C5554yj.OooOO0.OooO0oO, (ViewGroup) this, true);
        ViewOnClickListenerC0187OooO0oO viewOnClickListenerC0187OooO0oO = new ViewOnClickListenerC0187OooO0oO();
        this.OooOo00 = viewOnClickListenerC0187OooO0oO;
        View viewFindViewById = findViewById(C5554yj.C5557OooO0oO.OooOOO);
        this.OooOo0 = viewFindViewById;
        this.OooOo0O = viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(C5554yj.C5557OooO0oO.OooOoO0);
        this.OooOoO0 = frameLayout;
        frameLayout.setOnClickListener(viewOnClickListenerC0187OooO0oO);
        frameLayout.setOnLongClickListener(viewOnClickListenerC0187OooO0oO);
        this.OooOoO = (ImageView) frameLayout.findViewById(C5554yj.C5557OooO0oO.Oooo000);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(C5554yj.C5557OooO0oO.OooOoOO);
        frameLayout2.setOnClickListener(viewOnClickListenerC0187OooO0oO);
        frameLayout2.setAccessibilityDelegate(new OooO0OO());
        frameLayout2.setOnTouchListener(new C0185OooO0Oo(frameLayout2));
        this.OooOo0o = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(C5554yj.C5557OooO0oO.Oooo000);
        this.OooOo = imageView;
        imageView.setImageDrawable(drawable);
        OooO0o oooO0o = new OooO0o();
        this.OooOOoo = oooO0o;
        oooO0o.registerDataSetObserver(new C0186OooO0o0());
        Resources resources = context.getResources();
        this.OooOoOO = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(C5554yj.C5556OooO0o0.OooOo));
    }
}
