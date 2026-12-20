package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o;
import com.ninja.engine.C2503o00o0o0O;
import com.ninja.engine.C2505o00o0oO;
import com.ninja.engine.C2507o00o0oOO;
import com.ninja.engine.C3788oOo00OOo;
import com.ninja.engine.C3988oOooo0o;
import com.ninja.engine.C5076rH;
import com.ninja.engine.C5360vb;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1111Us;
import com.ninja.engine.InterfaceC1300am;
import com.ninja.engine.InterfaceC1485da;
import com.ninja.engine.InterfaceC3578oOOO0o0;
import com.ninja.engine.InterfaceC3612oOOOo00;
import com.ninja.engine.InterfaceC5575yw;
import com.ninja.engine.O0OO0OO;
import com.ninja.engine.PH;
import com.ninja.engine.Sz;
import com.ninja.engine.Ty;
import com.ninja.engine.Tz;
import com.ninja.engine.Uy;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatSpinner extends Spinner implements Tz {

    @InterfaceC5575yw
    @SuppressLint({"ResourceType"})
    public static final int[] OooOoOO = {R.attr.spinnerMode};
    public static final String OooOoo = "AppCompatSpinner";
    public static final int OooOoo0 = 15;
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final int Oooo000 = -1;
    public final C3988oOooo0o OooOOoo;
    public InterfaceC0191OooO0oo OooOo;
    public AbstractViewOnTouchListenerC4183oo00oo0o OooOo0;
    public final Context OooOo00;
    public SpinnerAdapter OooOo0O;
    public final boolean OooOo0o;
    public final Rect OooOoO;
    public int OooOoO0;

    public class OooO00o extends AbstractViewOnTouchListenerC4183oo00oo0o {
        public final /* synthetic */ OooO0o OooOoo0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(View view, OooO0o oooO0o) {
            super(view);
            this.OooOoo0 = oooO0o;
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public InterfaceC1111Us OooO0O0() {
            return this.OooOoo0;
        }

        @Override // com.ninja.engine.AbstractViewOnTouchListenerC4183oo00oo0o
        public boolean OooO0OO() {
            if (AppCompatSpinner.this.getInternalPopup().OooO0OO()) {
                return true;
            }
            AppCompatSpinner.this.OooO0O0();
            return true;
        }
    }

    public class OooO0O0 implements ViewTreeObserver.OnGlobalLayoutListener {
        public OooO0O0() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().OooO0OO()) {
                AppCompatSpinner.this.OooO0O0();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    @InterfaceC1300am(23)
    public static final class OooO0OO {
        @InterfaceC3578oOOO0o0
        public static void OooO00o(@InterfaceC1485da ThemedSpinnerAdapter themedSpinnerAdapter, @InterfaceC0711Ka Resources.Theme theme) {
            if (C5360vb.OooO00o(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$OooO0Oo, reason: case insensitive filesystem */
    @PH
    public class DialogInterfaceOnClickListenerC0188OooO0Oo implements InterfaceC0191OooO0oo, DialogInterface.OnClickListener {

        @PH
        public androidx.appcompat.app.OooO00o OooOOoo;
        public CharSequence OooOo0;
        public ListAdapter OooOo00;

        public DialogInterfaceOnClickListenerC0188OooO0Oo() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public Drawable OooO() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooO0O0(Drawable drawable) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public boolean OooO0OO() {
            androidx.appcompat.app.OooO00o oooO00o = this.OooOOoo;
            if (oooO00o != null) {
                return oooO00o.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public int OooO0Oo() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooO0o(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public CharSequence OooO0oO() {
            return this.OooOo0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOO0(CharSequence charSequence) {
            this.OooOo0 = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOO0o(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOOO(int i, int i2) {
            if (this.OooOo00 == null) {
                return;
            }
            androidx.appcompat.app.OooO00o.C0001OooO00o c0001OooO00o = new androidx.appcompat.app.OooO00o.C0001OooO00o(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.OooOo0;
            if (charSequence != null) {
                c0001OooO00o.Oooo0OO(charSequence);
            }
            androidx.appcompat.app.OooO00o OooO00o = c0001OooO00o.Oooo00o(this.OooOo00, AppCompatSpinner.this.getSelectedItemPosition(), this).OooO00o();
            this.OooOOoo = OooO00o;
            ListView listViewOooOOo0 = OooO00o.OooOOo0();
            listViewOooOOo0.setTextDirection(i);
            listViewOooOOo0.setTextAlignment(i2);
            this.OooOOoo.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOOO0(int i) {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public int OooOOOO() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public int OooOOOo() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOOo0(ListAdapter listAdapter) {
            this.OooOo00 = listAdapter;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void dismiss() {
            androidx.appcompat.app.OooO00o oooO00o = this.OooOOoo;
            if (oooO00o != null) {
                oooO00o.dismiss();
                this.OooOOoo = null;
            }
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            AppCompatSpinner.this.setSelection(i);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i, this.OooOo00.getItemId(i));
            }
            dismiss();
        }
    }

    @PH
    public class OooO0o extends O0OO0OO implements InterfaceC0191OooO0oo {
        public ListAdapter o00O0O;
        public final Rect o00Oo0;
        public int o00Ooo;
        public CharSequence ooOO;

        public class OooO00o implements AdapterView.OnItemClickListener {
            public final /* synthetic */ AppCompatSpinner OooOOoo;

            public OooO00o(AppCompatSpinner appCompatSpinner) {
                this.OooOOoo = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                AppCompatSpinner.this.setSelection(i);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    OooO0o oooO0o = OooO0o.this;
                    AppCompatSpinner.this.performItemClick(view, i, oooO0o.o00O0O.getItemId(i));
                }
                OooO0o.this.dismiss();
            }
        }

        public class OooO0O0 implements ViewTreeObserver.OnGlobalLayoutListener {
            public OooO0O0() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                OooO0o oooO0o = OooO0o.this;
                if (!oooO0o.oo000o(AppCompatSpinner.this)) {
                    OooO0o.this.dismiss();
                } else {
                    OooO0o.this.o00ooo();
                    OooO0o.super.OooO00o();
                }
            }
        }

        public class OooO0OO implements PopupWindow.OnDismissListener {
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener OooOOoo;

            public OooO0OO(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.OooOOoo = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.OooOOoo);
                }
            }
        }

        public OooO0o(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            this.o00Oo0 = new Rect();
            OoooO0O(AppCompatSpinner.this);
            OooooO0(true);
            Ooooooo(0);
            OooooOo(new OooO00o(AppCompatSpinner.this));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public CharSequence OooO0oO() {
            return this.ooOO;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOO0(CharSequence charSequence) {
            this.ooOO = charSequence;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOOO(int i, int i2) {
            ViewTreeObserver viewTreeObserver;
            boolean zOooO0OO = OooO0OO();
            o00ooo();
            OoooOoo(2);
            super.OooO00o();
            ListView listViewOooOO0O = OooOO0O();
            listViewOooOO0O.setChoiceMode(1);
            listViewOooOO0O.setTextDirection(i);
            listViewOooOO0O.setTextAlignment(i2);
            ooOO(AppCompatSpinner.this.getSelectedItemPosition());
            if (zOooO0OO || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            OooO0O0 oooO0O0 = new OooO0O0();
            viewTreeObserver.addOnGlobalLayoutListener(oooO0O0);
            OooooOO(new OooO0OO(oooO0O0));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOOO0(int i) {
            this.o00Ooo = i;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public int OooOOOo() {
            return this.o00Ooo;
        }

        @Override // com.ninja.engine.O0OO0OO, androidx.appcompat.widget.AppCompatSpinner.InterfaceC0191OooO0oo
        public void OooOOo0(ListAdapter listAdapter) {
            super.OooOOo0(listAdapter);
            this.o00O0O = listAdapter;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x008d  */
        /* JADX WARN: Code duplicated, block: B:23:0x009a  */
        public void o00ooo() {
            int i;
            int iMax;
            int iOooOOOo;
            Drawable drawableOooO = OooO();
            if (drawableOooO != null) {
                drawableOooO.getPadding(AppCompatSpinner.this.OooOoO);
                i = C5076rH.OooO0O0(AppCompatSpinner.this) ? AppCompatSpinner.this.OooOoO.right : -AppCompatSpinner.this.OooOoO.left;
            } else {
                Rect rect = AppCompatSpinner.this.OooOoO;
                rect.right = 0;
                rect.left = 0;
                i = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i2 = appCompatSpinner.OooOoO0;
            if (i2 != -2) {
                if (i2 == -1) {
                    iMax = (width - paddingLeft) - paddingRight;
                } else {
                    OoooOO0(i2);
                }
                if (C5076rH.OooO0O0(AppCompatSpinner.this)) {
                    iOooOOOo = i + (((width - paddingRight) - Oooo00o()) - OooOOOo());
                } else {
                    iOooOOOo = i + paddingLeft + OooOOOo();
                }
                OooO0o(iOooOOOo);
            }
            int iOooO00o = appCompatSpinner.OooO00o((SpinnerAdapter) this.o00O0O, OooO());
            int i3 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = AppCompatSpinner.this.OooOoO;
            int i4 = (i3 - rect2.left) - rect2.right;
            if (iOooO00o > i4) {
                iOooO00o = i4;
            }
            iMax = Math.max(iOooO00o, (width - paddingLeft) - paddingRight);
            OoooOO0(iMax);
            if (C5076rH.OooO0O0(AppCompatSpinner.this)) {
                iOooOOOo = i + (((width - paddingRight) - Oooo00o()) - OooOOOo());
            } else {
                iOooOOOo = i + paddingLeft + OooOOOo();
            }
            OooO0o(iOooOOOo);
        }

        public boolean oo000o(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.o00Oo0);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$OooO0o0, reason: case insensitive filesystem */
    public static class C0189OooO0o0 implements ListAdapter, SpinnerAdapter {
        public SpinnerAdapter OooOOoo;
        public ListAdapter OooOo00;

        public C0189OooO0o0(@InterfaceC0711Ka SpinnerAdapter spinnerAdapter, @InterfaceC0711Ka Resources.Theme theme) {
            this.OooOOoo = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.OooOo00 = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (Build.VERSION.SDK_INT >= 23 && C2505o00o0oO.OooO00o(spinnerAdapter)) {
                    OooO0OO.OooO00o(C2507o00o0oOO.OooO00o(spinnerAdapter), theme);
                } else if (spinnerAdapter instanceof Uy) {
                    Uy uy = (Uy) spinnerAdapter;
                    if (uy.getDropDownViewTheme() == null) {
                        uy.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.OooOo00;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            return getDropDownView(i, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i) {
            ListAdapter listAdapter = this.OooOo00;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.OooOOoo;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$OooO0oO, reason: case insensitive filesystem */
    public static class C0190OooO0oO extends View.BaseSavedState {
        public static final Parcelable.Creator<C0190OooO0oO> CREATOR = new OooO00o();
        public boolean OooOOoo;

        /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$OooO0oO$OooO00o */
        public class OooO00o implements Parcelable.Creator<C0190OooO0oO> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public C0190OooO0oO createFromParcel(Parcel parcel) {
                return new C0190OooO0oO(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public C0190OooO0oO[] newArray(int i) {
                return new C0190OooO0oO[i];
            }
        }

        public C0190OooO0oO(Parcel parcel) {
            super(parcel);
            this.OooOOoo = parcel.readByte() != 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeByte(this.OooOOoo ? (byte) 1 : (byte) 0);
        }

        public C0190OooO0oO(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.AppCompatSpinner$OooO0oo, reason: case insensitive filesystem */
    @PH
    public interface InterfaceC0191OooO0oo {
        Drawable OooO();

        void OooO0O0(Drawable drawable);

        boolean OooO0OO();

        int OooO0Oo();

        void OooO0o(int i);

        CharSequence OooO0oO();

        void OooOO0(CharSequence charSequence);

        void OooOO0o(int i);

        void OooOOO(int i, int i2);

        void OooOOO0(int i);

        int OooOOOO();

        int OooOOOo();

        void OooOOo0(ListAdapter listAdapter);

        void dismiss();
    }

    public AppCompatSpinner(@InterfaceC1485da Context context) {
        this(context, (AttributeSet) null);
    }

    public int OooO00o(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i) {
                view = null;
                i = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.OooOoO);
        Rect rect = this.OooOoO;
        return iMax2 + rect.left + rect.right;
    }

    public void OooO0O0() {
        this.OooOo.OooOOO(getTextDirection(), getTextAlignment());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0O0();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        return interfaceC0191OooO0oo != null ? interfaceC0191OooO0oo.OooO0Oo() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        return interfaceC0191OooO0oo != null ? interfaceC0191OooO0oo.OooOOOO() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.OooOo != null ? this.OooOoO0 : super.getDropDownWidth();
    }

    @PH
    public final InterfaceC0191OooO0oo getInternalPopup() {
        return this.OooOo;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        return interfaceC0191OooO0oo != null ? interfaceC0191OooO0oo.OooO() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.OooOo00;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        return interfaceC0191OooO0oo != null ? interfaceC0191OooO0oo.OooO0oO() : super.getPrompt();
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public ColorStateList getSupportBackgroundTintList() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0OO();
        }
        return null;
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            return c3988oOooo0o.OooO0Oo();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        if (interfaceC0191OooO0oo == null || !interfaceC0191OooO0oo.OooO0OO()) {
            return;
        }
        this.OooOo.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.OooOo == null || View.MeasureSpec.getMode(i) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), OooO00o(getAdapter(), getBackground())), View.MeasureSpec.getSize(i)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        C0190OooO0oO c0190OooO0oO = (C0190OooO0oO) parcelable;
        super.onRestoreInstanceState(c0190OooO0oO.getSuperState());
        if (!c0190OooO0oO.OooOOoo || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new OooO0O0());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        C0190OooO0oO c0190OooO0oO = new C0190OooO0oO(super.onSaveInstanceState());
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        c0190OooO0oO.OooOOoo = interfaceC0191OooO0oo != null && interfaceC0191OooO0oo.OooO0OO();
        return c0190OooO0oO;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC4183oo00oo0o abstractViewOnTouchListenerC4183oo00oo0o = this.OooOo0;
        if (abstractViewOnTouchListenerC4183oo00oo0o == null || !abstractViewOnTouchListenerC4183oo00oo0o.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        if (interfaceC0191OooO0oo == null) {
            return super.performClick();
        }
        if (interfaceC0191OooO0oo.OooO0OO()) {
            return true;
        }
        OooO0O0();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@InterfaceC0711Ka Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0o(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        super.setBackgroundResource(i);
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO0oO(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i) {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        if (interfaceC0191OooO0oo == null) {
            super.setDropDownHorizontalOffset(i);
        } else {
            interfaceC0191OooO0oo.OooOOO0(i);
            this.OooOo.OooO0o(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i) {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        if (interfaceC0191OooO0oo != null) {
            interfaceC0191OooO0oo.OooOO0o(i);
        } else {
            super.setDropDownVerticalOffset(i);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i) {
        if (this.OooOo != null) {
            this.OooOoO0 = i;
        } else {
            super.setDropDownWidth(i);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        if (interfaceC0191OooO0oo != null) {
            interfaceC0191OooO0oo.OooO0O0(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(@InterfaceC3612oOOOo00 int i) {
        setPopupBackgroundDrawable(C2503o00o0o0O.OooO0O0(getPopupContext(), i));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC0191OooO0oo interfaceC0191OooO0oo = this.OooOo;
        if (interfaceC0191OooO0oo != null) {
            interfaceC0191OooO0oo.OooOO0(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooO(colorStateList);
        }
    }

    @Override // com.ninja.engine.Tz
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode) {
        C3988oOooo0o c3988oOooo0o = this.OooOOoo;
        if (c3988oOooo0o != null) {
            c3988oOooo0o.OooOO0(mode);
        }
    }

    public AppCompatSpinner(@InterfaceC1485da Context context, int i) {
        this(context, null, C5554yj.OooO0O0.o00oOOo, i);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.OooOo0o) {
            this.OooOo0O = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.OooOo != null) {
            Context context = this.OooOo00;
            if (context == null) {
                context = getContext();
            }
            this.OooOo.OooOOo0(new C0189OooO0o0(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o00oOOo);
    }

    public AppCompatSpinner(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, -1);
    }

    public AppCompatSpinner(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, null);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0049 A[Catch: all -> 0x004e, Exception -> 0x0051, TRY_LEAVE, TryCatch #3 {Exception -> 0x0051, all -> 0x004e, blocks: (B:13:0x0043, B:15:0x0049), top: B:45:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x003d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public AppCompatSpinner(@InterfaceC1485da Context context, @InterfaceC0711Ka AttributeSet attributeSet, int i, int i2, Resources.Theme theme) throws Throwable {
        C3788oOo00OOo c3788oOo00OOo;
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] charSequenceArrOooOoO0;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, i);
        this.OooOoO = new Rect();
        Ty.OooO00o(this, getContext());
        Sz szOooo00O = Sz.Oooo00O(context, attributeSet, C5554yj.OooOOO0.o00oo0, i, 0);
        this.OooOOoo = new C3988oOooo0o(this);
        if (theme == null) {
            int iOooOo0 = szOooo00O.OooOo0(C5554yj.OooOOO0.o00oo0o0, 0);
            if (iOooOo0 != 0) {
                c3788oOo00OOo = new C3788oOo00OOo(context, iOooOo0);
            } else {
                this.OooOo00 = context;
            }
            TypedArray typedArray = null;
            if (i2 == -1) {
                try {
                    typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOoOO, i, 0);
                    try {
                        if (typedArrayObtainStyledAttributes.hasValue(0)) {
                            i2 = typedArrayObtainStyledAttributes.getInt(0, 0);
                        }
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        if (i2 == 0) {
                            DialogInterfaceOnClickListenerC0188OooO0Oo dialogInterfaceOnClickListenerC0188OooO0Oo = new DialogInterfaceOnClickListenerC0188OooO0Oo();
                            this.OooOo = dialogInterfaceOnClickListenerC0188OooO0Oo;
                            dialogInterfaceOnClickListenerC0188OooO0Oo.OooOO0(szOooo00O.OooOo0o(C5554yj.OooOOO0.o00oo0O));
                        } else if (i2 == 1) {
                            OooO0o oooO0o = new OooO0o(this.OooOo00, attributeSet, i);
                            Sz szOooo00O2 = Sz.Oooo00O(this.OooOo00, attributeSet, C5554yj.OooOOO0.o00oo0, i, 0);
                            this.OooOoO0 = szOooo00O2.OooOOo0(C5554yj.OooOOO0.o00oo0Oo, -2);
                            oooO0o.OooO0O0(szOooo00O2.OooO0oo(C5554yj.OooOOO0.o00oo0O0));
                            oooO0o.OooOO0(szOooo00O.OooOo0o(C5554yj.OooOOO0.o00oo0O));
                            szOooo00O2.Oooo0();
                            this.OooOo = oooO0o;
                            this.OooOo0 = new OooO00o(this, oooO0o);
                        }
                        charSequenceArrOooOoO0 = szOooo00O.OooOoO0(C5554yj.OooOOO0.o00oo0OO);
                        if (charSequenceArrOooOoO0 != null) {
                            ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrOooOoO0);
                            arrayAdapter.setDropDownViewResource(C5554yj.OooOO0.Oooo000);
                            setAdapter((SpinnerAdapter) arrayAdapter);
                        }
                        szOooo00O.Oooo0();
                        this.OooOo0o = true;
                        spinnerAdapter = this.OooOo0O;
                        if (spinnerAdapter != null) {
                            setAdapter(spinnerAdapter);
                            this.OooOo0O = null;
                        }
                        this.OooOOoo.OooO0o0(attributeSet, i);
                    } catch (Throwable th) {
                        th = th;
                        typedArray = typedArrayObtainStyledAttributes;
                        if (typedArray != null) {
                            typedArray.recycle();
                        }
                        throw th;
                    }
                } catch (Exception unused2) {
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                typedArrayObtainStyledAttributes.recycle();
            }
            if (i2 == 0) {
                DialogInterfaceOnClickListenerC0188OooO0Oo dialogInterfaceOnClickListenerC0188OooO0Oo2 = new DialogInterfaceOnClickListenerC0188OooO0Oo();
                this.OooOo = dialogInterfaceOnClickListenerC0188OooO0Oo2;
                dialogInterfaceOnClickListenerC0188OooO0Oo2.OooOO0(szOooo00O.OooOo0o(C5554yj.OooOOO0.o00oo0O));
            } else if (i2 == 1) {
                OooO0o oooO0o2 = new OooO0o(this.OooOo00, attributeSet, i);
                Sz szOooo00O3 = Sz.Oooo00O(this.OooOo00, attributeSet, C5554yj.OooOOO0.o00oo0, i, 0);
                this.OooOoO0 = szOooo00O3.OooOOo0(C5554yj.OooOOO0.o00oo0Oo, -2);
                oooO0o2.OooO0O0(szOooo00O3.OooO0oo(C5554yj.OooOOO0.o00oo0O0));
                oooO0o2.OooOO0(szOooo00O.OooOo0o(C5554yj.OooOOO0.o00oo0O));
                szOooo00O3.Oooo0();
                this.OooOo = oooO0o2;
                this.OooOo0 = new OooO00o(this, oooO0o2);
            }
            charSequenceArrOooOoO0 = szOooo00O.OooOoO0(C5554yj.OooOOO0.o00oo0OO);
            if (charSequenceArrOooOoO0 != null) {
                ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrOooOoO0);
                arrayAdapter2.setDropDownViewResource(C5554yj.OooOO0.Oooo000);
                setAdapter((SpinnerAdapter) arrayAdapter2);
            }
            szOooo00O.Oooo0();
            this.OooOo0o = true;
            spinnerAdapter = this.OooOo0O;
            if (spinnerAdapter != null) {
                setAdapter(spinnerAdapter);
                this.OooOo0O = null;
            }
            this.OooOOoo.OooO0o0(attributeSet, i);
        }
        c3788oOo00OOo = new C3788oOo00OOo(context, theme);
        this.OooOo00 = c3788oOo00OOo;
        TypedArray typedArray2 = null;
        if (i2 == -1) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, OooOoOO, i, 0);
            if (typedArrayObtainStyledAttributes.hasValue(0)) {
                i2 = typedArrayObtainStyledAttributes.getInt(0, 0);
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        if (i2 == 0) {
            DialogInterfaceOnClickListenerC0188OooO0Oo dialogInterfaceOnClickListenerC0188OooO0Oo3 = new DialogInterfaceOnClickListenerC0188OooO0Oo();
            this.OooOo = dialogInterfaceOnClickListenerC0188OooO0Oo3;
            dialogInterfaceOnClickListenerC0188OooO0Oo3.OooOO0(szOooo00O.OooOo0o(C5554yj.OooOOO0.o00oo0O));
        } else if (i2 == 1) {
            OooO0o oooO0o3 = new OooO0o(this.OooOo00, attributeSet, i);
            Sz szOooo00O4 = Sz.Oooo00O(this.OooOo00, attributeSet, C5554yj.OooOOO0.o00oo0, i, 0);
            this.OooOoO0 = szOooo00O4.OooOOo0(C5554yj.OooOOO0.o00oo0Oo, -2);
            oooO0o3.OooO0O0(szOooo00O4.OooO0oo(C5554yj.OooOOO0.o00oo0O0));
            oooO0o3.OooOO0(szOooo00O.OooOo0o(C5554yj.OooOOO0.o00oo0O));
            szOooo00O4.Oooo0();
            this.OooOo = oooO0o3;
            this.OooOo0 = new OooO00o(this, oooO0o3);
        }
        charSequenceArrOooOoO0 = szOooo00O.OooOoO0(C5554yj.OooOOO0.o00oo0OO);
        if (charSequenceArrOooOoO0 != null) {
            ArrayAdapter arrayAdapter3 = new ArrayAdapter(context, R.layout.simple_spinner_item, charSequenceArrOooOoO0);
            arrayAdapter3.setDropDownViewResource(C5554yj.OooOO0.Oooo000);
            setAdapter((SpinnerAdapter) arrayAdapter3);
        }
        szOooo00O.Oooo0();
        this.OooOo0o = true;
        spinnerAdapter = this.OooOo0O;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.OooOo0O = null;
        }
        this.OooOOoo.OooO0o0(attributeSet, i);
    }
}
