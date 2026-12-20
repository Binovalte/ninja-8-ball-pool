package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.lifecycle.AbstractC0265OooO0oo;
import com.ninja.engine.C5333v7;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class OooO0O0 implements Parcelable {
    public static final Parcelable.Creator<OooO0O0> CREATOR = new OooO00o();
    public static final String Oooo00O = "FragmentManager";
    public final int[] OooOOoo;
    public final String OooOo;
    public final int[] OooOo0;
    public final ArrayList<String> OooOo00;
    public final int[] OooOo0O;
    public final int OooOo0o;
    public final int OooOoO;
    public final int OooOoO0;
    public final CharSequence OooOoOO;
    public final CharSequence OooOoo;
    public final int OooOoo0;
    public final ArrayList<String> OooOooO;
    public final ArrayList<String> OooOooo;
    public final boolean Oooo000;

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
        this.OooOOoo = parcel.createIntArray();
        this.OooOo00 = parcel.createStringArrayList();
        this.OooOo0 = parcel.createIntArray();
        this.OooOo0O = parcel.createIntArray();
        this.OooOo0o = parcel.readInt();
        this.OooOo = parcel.readString();
        this.OooOoO0 = parcel.readInt();
        this.OooOoO = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.OooOoOO = (CharSequence) creator.createFromParcel(parcel);
        this.OooOoo0 = parcel.readInt();
        this.OooOoo = (CharSequence) creator.createFromParcel(parcel);
        this.OooOooO = parcel.createStringArrayList();
        this.OooOooo = parcel.createStringArrayList();
        this.Oooo000 = parcel.readInt() != 0;
    }

    public final void OooO00o(@InterfaceC1485da androidx.fragment.app.OooO00o oooO00o) {
        int i = 0;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i >= this.OooOOoo.length) {
                oooO00o.OooO0oo = this.OooOo0o;
                oooO00o.OooOO0O = this.OooOo;
                oooO00o.OooO = true;
                oooO00o.OooOO0o = this.OooOoO;
                oooO00o.OooOOO0 = this.OooOoOO;
                oooO00o.OooOOO = this.OooOoo0;
                oooO00o.OooOOOO = this.OooOoo;
                oooO00o.OooOOOo = this.OooOooO;
                oooO00o.OooOOo0 = this.OooOooo;
                oooO00o.OooOOo = this.Oooo000;
                return;
            }
            OooOO0.OooO00o oooO00o2 = new OooOO0.OooO00o();
            int i3 = i + 1;
            oooO00o2.OooO00o = this.OooOOoo[i];
            if (FragmentManager.o0000O(2)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Instantiate ");
                sb.append(oooO00o);
                sb.append(" op #");
                sb.append(i2);
                sb.append(" base fragment #");
                sb.append(this.OooOOoo[i3]);
            }
            oooO00o2.OooO0oo = AbstractC0265OooO0oo.OooO0O0.values()[this.OooOo0[i2]];
            oooO00o2.OooO = AbstractC0265OooO0oo.OooO0O0.values()[this.OooOo0O[i2]];
            int[] iArr = this.OooOOoo;
            int i4 = i + 2;
            if (iArr[i3] == 0) {
                z = false;
            }
            oooO00o2.OooO0OO = z;
            int i5 = iArr[i4];
            oooO00o2.OooO0Oo = i5;
            int i6 = iArr[i + 3];
            oooO00o2.OooO0o0 = i6;
            int i7 = i + 5;
            int i8 = iArr[i + 4];
            oooO00o2.OooO0o = i8;
            i += 6;
            int i9 = iArr[i7];
            oooO00o2.OooO0oO = i9;
            oooO00o.OooO0Oo = i5;
            oooO00o.OooO0o0 = i6;
            oooO00o.OooO0o = i8;
            oooO00o.OooO0oO = i9;
            oooO00o.OooOOO0(oooO00o2);
            i2++;
        }
    }

    @InterfaceC1485da
    public androidx.fragment.app.OooO00o OooO0O0(@InterfaceC1485da FragmentManager fragmentManager) {
        androidx.fragment.app.OooO00o oooO00o = new androidx.fragment.app.OooO00o(fragmentManager);
        OooO00o(oooO00o);
        oooO00o.Oooo = this.OooOoO0;
        for (int i = 0; i < this.OooOo00.size(); i++) {
            String str = this.OooOo00.get(i);
            if (str != null) {
                oooO00o.OooO0OO.get(i).OooO0O0 = fragmentManager.o00Ooo(str);
            }
        }
        oooO00o.OoooOO0(1);
        return oooO00o;
    }

    @InterfaceC1485da
    public androidx.fragment.app.OooO00o OooO0oO(@InterfaceC1485da FragmentManager fragmentManager, @InterfaceC1485da Map<String, Fragment> map) {
        androidx.fragment.app.OooO00o oooO00o = new androidx.fragment.app.OooO00o(fragmentManager);
        OooO00o(oooO00o);
        for (int i = 0; i < this.OooOo00.size(); i++) {
            String str = this.OooOo00.get(i);
            if (str != null) {
                Fragment fragment = map.get(str);
                if (fragment == null) {
                    throw new IllegalStateException("Restoring FragmentTransaction " + this.OooOo + " failed due to missing saved state for Fragment (" + str + C5333v7.OooO0Oo);
                }
                oooO00o.OooO0OO.get(i).OooO0O0 = fragment;
            }
        }
        return oooO00o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.OooOOoo);
        parcel.writeStringList(this.OooOo00);
        parcel.writeIntArray(this.OooOo0);
        parcel.writeIntArray(this.OooOo0O);
        parcel.writeInt(this.OooOo0o);
        parcel.writeString(this.OooOo);
        parcel.writeInt(this.OooOoO0);
        parcel.writeInt(this.OooOoO);
        TextUtils.writeToParcel(this.OooOoOO, parcel, 0);
        parcel.writeInt(this.OooOoo0);
        TextUtils.writeToParcel(this.OooOoo, parcel, 0);
        parcel.writeStringList(this.OooOooO);
        parcel.writeStringList(this.OooOooo);
        parcel.writeInt(this.Oooo000 ? 1 : 0);
    }

    public OooO0O0(androidx.fragment.app.OooO00o oooO00o) {
        int size = oooO00o.OooO0OO.size();
        this.OooOOoo = new int[size * 6];
        if (!oooO00o.OooO) {
            throw new IllegalStateException("Not on back stack");
        }
        this.OooOo00 = new ArrayList<>(size);
        this.OooOo0 = new int[size];
        this.OooOo0O = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            OooOO0.OooO00o oooO00o2 = oooO00o.OooO0OO.get(i2);
            int i3 = i + 1;
            this.OooOOoo[i] = oooO00o2.OooO00o;
            ArrayList<String> arrayList = this.OooOo00;
            Fragment fragment = oooO00o2.OooO0O0;
            arrayList.add(fragment != null ? fragment.OooOo : null);
            int[] iArr = this.OooOOoo;
            iArr[i3] = oooO00o2.OooO0OO ? 1 : 0;
            iArr[i + 2] = oooO00o2.OooO0Oo;
            iArr[i + 3] = oooO00o2.OooO0o0;
            int i4 = i + 5;
            iArr[i + 4] = oooO00o2.OooO0o;
            i += 6;
            iArr[i4] = oooO00o2.OooO0oO;
            this.OooOo0[i2] = oooO00o2.OooO0oo.ordinal();
            this.OooOo0O[i2] = oooO00o2.OooO.ordinal();
        }
        this.OooOo0o = oooO00o.OooO0oo;
        this.OooOo = oooO00o.OooOO0O;
        this.OooOoO0 = oooO00o.Oooo;
        this.OooOoO = oooO00o.OooOO0o;
        this.OooOoOO = oooO00o.OooOOO0;
        this.OooOoo0 = oooO00o.OooOOO;
        this.OooOoo = oooO00o.OooOOOO;
        this.OooOooO = oooO00o.OooOOOo;
        this.OooOooo = oooO00o.OooOOo0;
        this.Oooo000 = oooO00o.OooOOo;
    }
}
