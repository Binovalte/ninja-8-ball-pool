package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import com.ninja.engine.AbstractC0874OooOOo;
import com.ninja.engine.C0918OoooOOo;
import com.ninja.engine.C1864jG;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.C2485o00o00o;
import com.ninja.engine.C5554yj;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class CheckableImageButton extends C2485o00o00o implements Checkable {
    public static final int[] OooOoO0 = {R.attr.state_checked};
    public boolean OooOo;
    public boolean OooOo0O;
    public boolean OooOo0o;

    public class OooO00o extends C0918OoooOOo {
        public OooO00o() {
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0o(View view, @InterfaceC1485da AccessibilityEvent accessibilityEvent) {
            super.OooO0o(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // com.ninja.engine.C0918OoooOOo
        public void OooO0oO(View view, @InterfaceC1485da C2247o0000OOO c2247o0000OOO) {
            super.OooO0oO(view, c2247o0000OOO);
            c2247o0000OOO.o0000o(CheckableImageButton.this.OooO00o());
            c2247o0000OOO.o0000oO0(CheckableImageButton.this.isChecked());
        }
    }

    public static class OooO0O0 extends AbstractC0874OooOOo {
        public static final Parcelable.Creator<OooO0O0> CREATOR = new OooO00o();
        public boolean OooOo0;

        public class OooO00o implements Parcelable.ClassLoaderCreator<OooO0O0> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO0O0 createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooO0O0(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO0O0 createFromParcel(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
                return new OooO0O0(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
            public OooO0O0[] newArray(int i) {
                return new OooO0O0[i];
            }
        }

        public OooO0O0(@InterfaceC1485da Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            OooO0O0(parcel);
        }

        private void OooO0O0(@InterfaceC1485da Parcel parcel) {
            this.OooOo0 = parcel.readInt() == 1;
        }

        @Override // com.ninja.engine.AbstractC0874OooOOo, android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.OooOo0 ? 1 : 0);
        }

        public OooO0O0(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public CheckableImageButton(Context context) {
        this(context, null);
    }

    public boolean OooO00o() {
        return this.OooOo0o;
    }

    public boolean OooO0O0() {
        return this.OooOo;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.OooOo0O;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i) {
        if (!this.OooOo0O) {
            return super.onCreateDrawableState(i);
        }
        int[] iArr = OooOoO0;
        return View.mergeDrawableStates(super.onCreateDrawableState(i + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof OooO0O0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        OooO0O0 oooO0O0 = (OooO0O0) parcelable;
        super.onRestoreInstanceState(oooO0O0.OooO00o());
        setChecked(oooO0O0.OooOo0);
    }

    @Override // android.view.View
    @InterfaceC1485da
    public Parcelable onSaveInstanceState() {
        OooO0O0 oooO0O0 = new OooO0O0(super.onSaveInstanceState());
        oooO0O0.OooOo0 = this.OooOo0O;
        return oooO0O0;
    }

    public void setCheckable(boolean z) {
        if (this.OooOo0o != z) {
            this.OooOo0o = z;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        if (!this.OooOo0o || this.OooOo0O == z) {
            return;
        }
        this.OooOo0O = z;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z) {
        this.OooOo = z;
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        if (this.OooOo) {
            super.setPressed(z);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.OooOo0O);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5554yj.OooO0O0.o000Oo00);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOo0o = true;
        this.OooOo = true;
        C1864jG.o000OOO(this, new OooO00o());
    }
}
