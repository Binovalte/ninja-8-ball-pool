package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import com.ninja.engine.C1827ih;
import com.ninja.engine.InterfaceC1485da;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class OooO0O0 implements com.google.android.material.datepicker.OooO00o.OooO0OO {
    public static final int OooOo0 = 1;
    public static final int OooOo0O = 2;

    @InterfaceC1485da
    public final InterfaceC0382OooO0Oo OooOOoo;

    @InterfaceC1485da
    public final List<com.google.android.material.datepicker.OooO00o.OooO0OO> OooOo00;
    public static final InterfaceC0382OooO0Oo OooOo0o = new OooO00o();
    public static final InterfaceC0382OooO0Oo OooOo = new C0052OooO0O0();
    public static final Parcelable.Creator<OooO0O0> CREATOR = new OooO0OO();

    public class OooO00o implements InterfaceC0382OooO0Oo {
        @Override // com.google.android.material.datepicker.OooO0O0.InterfaceC0382OooO0Oo
        public boolean OooO00o(@InterfaceC1485da List<com.google.android.material.datepicker.OooO00o.OooO0OO> list, long j) {
            for (com.google.android.material.datepicker.OooO00o.OooO0OO oooO0OO : list) {
                if (oooO0OO != null && oooO0OO.OooOOo0(j)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.datepicker.OooO0O0.InterfaceC0382OooO0Oo
        public int getId() {
            return 1;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0O0$OooO0O0, reason: collision with other inner class name */
    public class C0052OooO0O0 implements InterfaceC0382OooO0Oo {
        @Override // com.google.android.material.datepicker.OooO0O0.InterfaceC0382OooO0Oo
        public boolean OooO00o(@InterfaceC1485da List<com.google.android.material.datepicker.OooO00o.OooO0OO> list, long j) {
            for (com.google.android.material.datepicker.OooO00o.OooO0OO oooO0OO : list) {
                if (oooO0OO != null && !oooO0OO.OooOOo0(j)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.android.material.datepicker.OooO0O0.InterfaceC0382OooO0Oo
        public int getId() {
            return 2;
        }
    }

    public class OooO0OO implements Parcelable.Creator<OooO0O0> {
        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public OooO0O0 createFromParcel(@InterfaceC1485da Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(com.google.android.material.datepicker.OooO00o.OooO0OO.class.getClassLoader());
            int i = parcel.readInt();
            return new OooO0O0((List) C1827ih.OooOO0o(arrayList), (i != 2 && i == 1) ? OooO0O0.OooOo0o : OooO0O0.OooOo, null);
        }

        @Override // android.os.Parcelable.Creator
        @InterfaceC1485da
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public OooO0O0[] newArray(int i) {
            return new OooO0O0[i];
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.datepicker.OooO0O0$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC0382OooO0Oo {
        boolean OooO00o(@InterfaceC1485da List<com.google.android.material.datepicker.OooO00o.OooO0OO> list, long j);

        int getId();
    }

    public OooO0O0(@InterfaceC1485da List<com.google.android.material.datepicker.OooO00o.OooO0OO> list, InterfaceC0382OooO0Oo interfaceC0382OooO0Oo) {
        this.OooOo00 = list;
        this.OooOOoo = interfaceC0382OooO0Oo;
    }

    @InterfaceC1485da
    public static com.google.android.material.datepicker.OooO00o.OooO0OO OooO0oO(@InterfaceC1485da List<com.google.android.material.datepicker.OooO00o.OooO0OO> list) {
        return new OooO0O0(list, OooOo);
    }

    @InterfaceC1485da
    public static com.google.android.material.datepicker.OooO00o.OooO0OO OooO0oo(@InterfaceC1485da List<com.google.android.material.datepicker.OooO00o.OooO0OO> list) {
        return new OooO0O0(list, OooOo0o);
    }

    @Override // com.google.android.material.datepicker.OooO00o.OooO0OO
    public boolean OooOOo0(long j) {
        return this.OooOOoo.OooO00o(this.OooOo00, j);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0O0)) {
            return false;
        }
        OooO0O0 oooO0O0 = (OooO0O0) obj;
        return this.OooOo00.equals(oooO0O0.OooOo00) && this.OooOOoo.getId() == oooO0O0.OooOOoo.getId();
    }

    public int hashCode() {
        return this.OooOo00.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeList(this.OooOo00);
        parcel.writeInt(this.OooOOoo.getId());
    }

    public /* synthetic */ OooO0O0(List list, InterfaceC0382OooO0Oo interfaceC0382OooO0Oo, OooO00o oooO00o) {
        this(list, interfaceC0382OooO0Oo);
    }
}
