package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.C0257OooO0o0;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AbstractC0265OooO0oo;

/* JADX INFO: renamed from: com.ninja.engine.oo0O0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C4210oo0O0OO0 implements Parcelable {
    public static final Parcelable.Creator<C4210oo0O0OO0> CREATOR = new OooO00o();
    public final String OooOOoo;
    public final String OooOo;
    public final boolean OooOo0;
    public final String OooOo00;
    public final int OooOo0O;
    public final int OooOo0o;
    public final boolean OooOoO;
    public final boolean OooOoO0;
    public final boolean OooOoOO;
    public final boolean OooOoo;
    public final Bundle OooOoo0;
    public final int OooOooO;
    public Bundle OooOooo;

    /* JADX INFO: renamed from: com.ninja.engine.oo0O0OO0$OooO00o */
    public class OooO00o implements Parcelable.Creator<C4210oo0O0OO0> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C4210oo0O0OO0 createFromParcel(Parcel parcel) {
            return new C4210oo0O0OO0(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C4210oo0O0OO0[] newArray(int i) {
            return new C4210oo0O0OO0[i];
        }
    }

    public C4210oo0O0OO0(Parcel parcel) {
        this.OooOOoo = parcel.readString();
        this.OooOo00 = parcel.readString();
        this.OooOo0 = parcel.readInt() != 0;
        this.OooOo0O = parcel.readInt();
        this.OooOo0o = parcel.readInt();
        this.OooOo = parcel.readString();
        this.OooOoO0 = parcel.readInt() != 0;
        this.OooOoO = parcel.readInt() != 0;
        this.OooOoOO = parcel.readInt() != 0;
        this.OooOoo0 = parcel.readBundle();
        this.OooOoo = parcel.readInt() != 0;
        this.OooOooo = parcel.readBundle();
        this.OooOooO = parcel.readInt();
    }

    @InterfaceC1485da
    public Fragment OooO00o(@InterfaceC1485da C0257OooO0o0 c0257OooO0o0, @InterfaceC1485da ClassLoader classLoader) {
        Fragment fragmentOooO00o = c0257OooO0o0.OooO00o(classLoader, this.OooOOoo);
        Bundle bundle = this.OooOoo0;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        fragmentOooO00o.o000o0O(this.OooOoo0);
        fragmentOooO00o.OooOo = this.OooOo00;
        fragmentOooO00o.Oooo00O = this.OooOo0;
        fragmentOooO00o.Oooo0 = true;
        fragmentOooO00o.Oooo = this.OooOo0O;
        fragmentOooO00o.OoooO00 = this.OooOo0o;
        fragmentOooO00o.OoooO0 = this.OooOo;
        fragmentOooO00o.OoooOO0 = this.OooOoO0;
        fragmentOooO00o.OooOooo = this.OooOoO;
        fragmentOooO00o.OoooO = this.OooOoOO;
        fragmentOooO00o.OoooO0O = this.OooOoo;
        fragmentOooO00o.Ooooooo = AbstractC0265OooO0oo.OooO0O0.values()[this.OooOooO];
        Bundle bundle2 = this.OooOooo;
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        fragmentOooO00o.OooOo00 = bundle2;
        return fragmentOooO00o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @InterfaceC1485da
    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.OooOOoo);
        sb.append(" (");
        sb.append(this.OooOo00);
        sb.append(")}:");
        if (this.OooOo0) {
            sb.append(" fromLayout");
        }
        if (this.OooOo0o != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.OooOo0o));
        }
        String str = this.OooOo;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.OooOo);
        }
        if (this.OooOoO0) {
            sb.append(" retainInstance");
        }
        if (this.OooOoO) {
            sb.append(" removing");
        }
        if (this.OooOoOO) {
            sb.append(" detached");
        }
        if (this.OooOoo) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.OooOOoo);
        parcel.writeString(this.OooOo00);
        parcel.writeInt(this.OooOo0 ? 1 : 0);
        parcel.writeInt(this.OooOo0O);
        parcel.writeInt(this.OooOo0o);
        parcel.writeString(this.OooOo);
        parcel.writeInt(this.OooOoO0 ? 1 : 0);
        parcel.writeInt(this.OooOoO ? 1 : 0);
        parcel.writeInt(this.OooOoOO ? 1 : 0);
        parcel.writeBundle(this.OooOoo0);
        parcel.writeInt(this.OooOoo ? 1 : 0);
        parcel.writeBundle(this.OooOooo);
        parcel.writeInt(this.OooOooO);
    }

    public C4210oo0O0OO0(Fragment fragment) {
        this.OooOOoo = fragment.getClass().getName();
        this.OooOo00 = fragment.OooOo;
        this.OooOo0 = fragment.Oooo00O;
        this.OooOo0O = fragment.Oooo;
        this.OooOo0o = fragment.OoooO00;
        this.OooOo = fragment.OoooO0;
        this.OooOoO0 = fragment.OoooOO0;
        this.OooOoO = fragment.OooOooo;
        this.OooOoOO = fragment.OoooO;
        this.OooOoo0 = fragment.OooOoO0;
        this.OooOoo = fragment.OoooO0O;
        this.OooOooO = fragment.Ooooooo.ordinal();
    }
}
