package com.ninja.engine;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o0O0oOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public class C2666o0O0oOO implements Parcelable {
    public static final Parcelable.Creator<C2666o0O0oOO> CREATOR = new OooO00o();
    public final List<String> OooOOoo;
    public final List<androidx.fragment.app.OooO0O0> OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.o0O0oOO$OooO00o */
    public class OooO00o implements Parcelable.Creator<C2666o0O0oOO> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C2666o0O0oOO createFromParcel(Parcel parcel) {
            return new C2666o0O0oOO(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
        public C2666o0O0oOO[] newArray(int i) {
            return new C2666o0O0oOO[i];
        }
    }

    public C2666o0O0oOO(@InterfaceC1485da Parcel parcel) {
        this.OooOOoo = parcel.createStringArrayList();
        this.OooOo00 = parcel.createTypedArrayList(androidx.fragment.app.OooO0O0.CREATOR);
    }

    @InterfaceC1485da
    public List<androidx.fragment.app.OooO00o> OooO00o(@InterfaceC1485da FragmentManager fragmentManager, Map<String, Fragment> map) {
        HashMap map2 = new HashMap(this.OooOOoo.size());
        for (String str : this.OooOOoo) {
            Fragment fragment = map.get(str);
            if (fragment != null) {
                map2.put(fragment.OooOo, fragment);
            } else {
                C4210oo0O0OO0 c4210oo0O0OO0OooOoo = fragmentManager.o00000O0().OooOoo(str, null);
                if (c4210oo0O0OO0OooOoo != null) {
                    Fragment fragmentOooO00o = c4210oo0O0OO0OooOoo.OooO00o(fragmentManager.o00000(), fragmentManager.o00000OO().OooOOO0().getClassLoader());
                    map2.put(fragmentOooO00o.OooOo, fragmentOooO00o);
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.fragment.app.OooO0O0> it = this.OooOo00.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().OooO0oO(fragmentManager, map2));
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@InterfaceC1485da Parcel parcel, int i) {
        parcel.writeStringList(this.OooOOoo);
        parcel.writeTypedList(this.OooOo00);
    }

    public C2666o0O0oOO(List<String> list, List<androidx.fragment.app.OooO0O0> list2) {
        this.OooOOoo = list;
        this.OooOo00 = list2;
    }
}
