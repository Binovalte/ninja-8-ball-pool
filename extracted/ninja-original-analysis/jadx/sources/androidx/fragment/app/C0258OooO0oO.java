package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import com.ninja.engine.C2666o0O0oOO;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.OooO0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class C0258OooO0oO implements Parcelable {
    public static final Parcelable.Creator<C0258OooO0oO> CREATOR = new OooO00o();
    public ArrayList<String> OooOOoo;
    public ArrayList<String> OooOo;
    public OooO0O0[] OooOo0;
    public ArrayList<String> OooOo00;
    public int OooOo0O;
    public String OooOo0o;
    public ArrayList<FragmentManager.OooOOO> OooOoO;
    public ArrayList<C2666o0O0oOO> OooOoO0;

    /* JADX INFO: renamed from: androidx.fragment.app.OooO0oO$OooO00o */
    public class OooO00o implements Parcelable.Creator<C0258OooO0oO> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C0258OooO0oO createFromParcel(Parcel parcel) {
            return new C0258OooO0oO(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C0258OooO0oO[] newArray(int i) {
            return new C0258OooO0oO[i];
        }
    }

    public C0258OooO0oO() {
        this.OooOo0o = null;
        this.OooOo = new ArrayList<>();
        this.OooOoO0 = new ArrayList<>();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.OooOOoo);
        parcel.writeStringList(this.OooOo00);
        parcel.writeTypedArray(this.OooOo0, i);
        parcel.writeInt(this.OooOo0O);
        parcel.writeString(this.OooOo0o);
        parcel.writeStringList(this.OooOo);
        parcel.writeTypedList(this.OooOoO0);
        parcel.writeTypedList(this.OooOoO);
    }

    public C0258OooO0oO(Parcel parcel) {
        this.OooOo0o = null;
        this.OooOo = new ArrayList<>();
        this.OooOoO0 = new ArrayList<>();
        this.OooOOoo = parcel.createStringArrayList();
        this.OooOo00 = parcel.createStringArrayList();
        this.OooOo0 = (OooO0O0[]) parcel.createTypedArray(OooO0O0.CREATOR);
        this.OooOo0O = parcel.readInt();
        this.OooOo0o = parcel.readString();
        this.OooOo = parcel.createStringArrayList();
        this.OooOoO0 = parcel.createTypedArrayList(C2666o0O0oOO.CREATOR);
        this.OooOoO = parcel.createTypedArrayList(FragmentManager.OooOOO.CREATOR);
    }
}
