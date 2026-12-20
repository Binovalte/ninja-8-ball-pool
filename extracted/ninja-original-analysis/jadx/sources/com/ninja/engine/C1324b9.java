package com.ninja.engine;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.C0177OooO0o0;
import androidx.appcompat.view.menu.C0179OooO0oo;

/* JADX INFO: renamed from: com.ninja.engine.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C1324b9 implements androidx.appcompat.view.menu.OooOO0 {
    public C0177OooO0o0 OooOOoo;
    public boolean OooOo0 = false;
    public AbstractC1261a9 OooOo00;
    public int OooOo0O;

    /* JADX INFO: renamed from: com.ninja.engine.b9$OooO00o */
    public static class OooO00o implements Parcelable {
        public static final Parcelable.Creator<OooO00o> CREATOR = new C0081OooO00o();
        public int OooOOoo;

        @InterfaceC0711Ka
        public C5420wd OooOo00;

        /* JADX INFO: renamed from: com.ninja.engine.b9$OooO00o$OooO00o, reason: collision with other inner class name */
        public class C0081OooO00o implements Parcelable.Creator<OooO00o> {
            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
            public OooO00o createFromParcel(@InterfaceC1485da Parcel parcel) {
                return new OooO00o(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @InterfaceC1485da
            /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
            public OooO00o[] newArray(int i) {
                return new OooO00o[i];
            }
        }

        public OooO00o() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
            parcel.writeInt(this.OooOOoo);
            parcel.writeParcelable(this.OooOo00, 0);
        }

        public OooO00o(@InterfaceC1485da Parcel parcel) {
            this.OooOOoo = parcel.readInt();
            this.OooOo00 = (C5420wd) parcel.readParcelable(getClass().getClassLoader());
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO(@InterfaceC1485da Context context, @InterfaceC1485da C0177OooO0o0 c0177OooO0o0) {
        this.OooOOoo = c0177OooO0o0;
        this.OooOo00.OooO0o0(c0177OooO0o0);
    }

    public void OooO00o(int i) {
        this.OooOo0O = i;
    }

    public void OooO0OO(@InterfaceC1485da AbstractC1261a9 abstractC1261a9) {
        this.OooOo00 = abstractC1261a9;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0Oo(boolean z) {
        if (this.OooOo0) {
            return;
        }
        if (z) {
            this.OooOo00.OooO0OO();
        } else {
            this.OooOo00.OooOOoo();
        }
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o(@InterfaceC0711Ka C0177OooO0o0 c0177OooO0o0, @InterfaceC0711Ka C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0o0() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooO0oO(@InterfaceC0711Ka C0177OooO0o0 c0177OooO0o0, @InterfaceC0711Ka C0179OooO0oo c0179OooO0oo) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooOO0(@InterfaceC1485da Parcelable parcelable) {
        if (parcelable instanceof OooO00o) {
            OooO00o oooO00o = (OooO00o) parcelable;
            this.OooOo00.OooOOo(oooO00o.OooOOoo);
            this.OooOo00.OooOOOo(C2671o0O0oOoO.OooO0oO(this.OooOo00.getContext(), oooO00o.OooOo00));
        }
    }

    public void OooOO0O(boolean z) {
        this.OooOo0 = z;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public boolean OooOO0o(@InterfaceC0711Ka androidx.appcompat.view.menu.OooOOO0 oooOOO0) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    @InterfaceC1485da
    public Parcelable OooOOO() {
        OooO00o oooO00o = new OooO00o();
        oooO00o.OooOOoo = this.OooOo00.getSelectedItemId();
        oooO00o.OooOo00 = C2671o0O0oOoO.OooO0oo(this.OooOo00.getBadgeDrawables());
        return oooO00o;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    @InterfaceC0711Ka
    public androidx.appcompat.view.menu.OooOO0O OooOOO0(@InterfaceC0711Ka ViewGroup viewGroup) {
        return this.OooOo00;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public int getId() {
        return this.OooOo0O;
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0oo(@InterfaceC0711Ka androidx.appcompat.view.menu.OooOO0.OooO00o oooO00o) {
    }

    @Override // androidx.appcompat.view.menu.OooOO0
    public void OooO0O0(@InterfaceC0711Ka C0177OooO0o0 c0177OooO0o0, boolean z) {
    }
}
