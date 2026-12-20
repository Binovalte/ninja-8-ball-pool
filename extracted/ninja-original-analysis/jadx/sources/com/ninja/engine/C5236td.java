package com.ninja.engine;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.td, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5236td {
    public static final String OooO00o = "a";

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static <T extends WF> T OooO00o(InputStream inputStream) {
        return (T) new VF(inputStream, null).Oooooo0();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static <T extends WF> T OooO0O0(Parcelable parcelable) {
        if (parcelable instanceof ParcelImpl) {
            return (T) ((ParcelImpl) parcelable).OooO00o();
        }
        throw new IllegalArgumentException("Invalid parcel");
    }

    @InterfaceC0711Ka
    public static <T extends WF> T OooO0OO(@InterfaceC1485da Bundle bundle, @InterfaceC1485da String str) {
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            if (bundle2 == null) {
                return null;
            }
            bundle2.setClassLoader(C5236td.class.getClassLoader());
            return (T) OooO0O0(bundle2.getParcelable(OooO00o));
        } catch (RuntimeException unused) {
            return null;
        }
    }

    @InterfaceC0711Ka
    public static <T extends WF> List<T> OooO0Oo(Bundle bundle, String str) {
        ArrayList arrayList = new ArrayList();
        try {
            Bundle bundle2 = (Bundle) bundle.getParcelable(str);
            bundle2.setClassLoader(C5236td.class.getClassLoader());
            Iterator it = bundle2.getParcelableArrayList(OooO00o).iterator();
            while (it.hasNext()) {
                arrayList.add(OooO0O0((Parcelable) it.next()));
            }
            return arrayList;
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public static void OooO0o(@InterfaceC1485da Bundle bundle, @InterfaceC1485da String str, @InterfaceC1485da List<? extends WF> list) {
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        Iterator<? extends WF> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(OooO0oo(it.next()));
        }
        bundle2.putParcelableArrayList(OooO00o, arrayList);
        bundle.putParcelable(str, bundle2);
    }

    public static void OooO0o0(@InterfaceC1485da Bundle bundle, @InterfaceC1485da String str, @InterfaceC0711Ka WF wf) {
        if (wf == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(OooO00o, OooO0oo(wf));
        bundle.putParcelable(str, bundle2);
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static void OooO0oO(WF wf, OutputStream outputStream) {
        VF vf = new VF(null, outputStream);
        vf.o0000oo0(wf);
        vf.OooO00o();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public static Parcelable OooO0oo(WF wf) {
        return new ParcelImpl(wf);
    }
}
