package com.ninja.engine;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.fd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1626fd {
    public static final int OooO0OO = -1;
    public static final int OooO0Oo = -2;
    public final DataSetObservable OooO00o = new DataSetObservable();
    public DataSetObserver OooO0O0;

    @InterfaceC1485da
    @Deprecated
    public Object OooO(@InterfaceC1485da View view, int i) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void OooO00o(@InterfaceC1485da View view, int i, @InterfaceC1485da Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void OooO0O0(@InterfaceC1485da ViewGroup viewGroup, int i, @InterfaceC1485da Object obj) {
        OooO00o(viewGroup, i, obj);
    }

    public void OooO0Oo(@InterfaceC1485da ViewGroup viewGroup) {
        OooO0OO(viewGroup);
    }

    public int OooO0o(@InterfaceC1485da Object obj) {
        return -1;
    }

    public abstract int OooO0o0();

    @InterfaceC0711Ka
    public CharSequence OooO0oO(int i) {
        return null;
    }

    public float OooO0oo(int i) {
        return 1.0f;
    }

    @InterfaceC1485da
    public Object OooOO0(@InterfaceC1485da ViewGroup viewGroup, int i) {
        return OooO(viewGroup, i);
    }

    public abstract boolean OooOO0O(@InterfaceC1485da View view, @InterfaceC1485da Object obj);

    public void OooOO0o() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.OooO0O0;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.OooO00o.notifyChanged();
    }

    public void OooOOO0(@InterfaceC1485da DataSetObserver dataSetObserver) {
        this.OooO00o.registerObserver(dataSetObserver);
    }

    @InterfaceC0711Ka
    public Parcelable OooOOOO() {
        return null;
    }

    public void OooOOo(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.OooO0O0 = dataSetObserver;
        }
    }

    public void OooOOo0(@InterfaceC1485da ViewGroup viewGroup, int i, @InterfaceC1485da Object obj) {
        OooOOOo(viewGroup, i, obj);
    }

    public void OooOo0(@InterfaceC1485da DataSetObserver dataSetObserver) {
        this.OooO00o.unregisterObserver(dataSetObserver);
    }

    public void OooOo00(@InterfaceC1485da ViewGroup viewGroup) {
        OooOOoo(viewGroup);
    }

    @Deprecated
    public void OooO0OO(@InterfaceC1485da View view) {
    }

    @Deprecated
    public void OooOOoo(@InterfaceC1485da View view) {
    }

    public void OooOOO(@InterfaceC0711Ka Parcelable parcelable, @InterfaceC0711Ka ClassLoader classLoader) {
    }

    @Deprecated
    public void OooOOOo(@InterfaceC1485da View view, int i, @InterfaceC1485da Object obj) {
    }
}
