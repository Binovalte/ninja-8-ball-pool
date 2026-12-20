package com.ninja.engine;

import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.C0274OooOo0O;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes.dex */
public class O0oOOOO extends o0OOOO0O {
    public static final String OooO0OO = "LoaderManager";
    public static boolean OooO0Oo = false;

    @InterfaceC1485da
    public final O0O000O OooO00o;

    @InterfaceC1485da
    public final OooO0OO OooO0O0;

    public static class OooO00o<D> extends C1385c8<D> implements C3081o0ooOO00.OooO0OO<D> {

        @InterfaceC0711Ka
        public final Bundle OooOOO;
        public final int OooOOO0;

        @InterfaceC1485da
        public final C3081o0ooOO00<D> OooOOOO;
        public O0O000O OooOOOo;
        public C3081o0ooOO00<D> OooOOo;
        public OooO0O0<D> OooOOo0;

        public OooO00o(int i, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00, @InterfaceC0711Ka C3081o0ooOO00<D> c3081o0ooOO01) {
            this.OooOOO0 = i;
            this.OooOOO = bundle;
            this.OooOOOO = c3081o0ooOO00;
            this.OooOOo = c3081o0ooOO01;
            c3081o0ooOO00.OooOo0(i, this);
        }

        @Override // com.ninja.engine.C3081o0ooOO00.OooO0OO
        public void OooO00o(@InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00, @InterfaceC0711Ka D d) {
            if (O0oOOOO.OooO0Oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("onLoadComplete: ");
                sb.append(this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                OooOOo(d);
            } else {
                boolean z = O0oOOOO.OooO0Oo;
                OooOOOO(d);
            }
        }

        @Override // androidx.lifecycle.LiveData
        public void OooOOO() {
            if (O0oOOOO.OooO0Oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Stopping: ");
                sb.append(this);
            }
            this.OooOOOO.OooOoO();
        }

        @Override // androidx.lifecycle.LiveData
        public void OooOOO0() {
            if (O0oOOOO.OooO0Oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Starting: ");
                sb.append(this);
            }
            this.OooOOOO.OooOoO0();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.LiveData
        public void OooOOOo(@InterfaceC1485da InterfaceC5480xb<? super D> interfaceC5480xb) {
            super.OooOOOo(interfaceC5480xb);
            this.OooOOOo = null;
            this.OooOOo0 = null;
        }

        @Override // com.ninja.engine.C1385c8, androidx.lifecycle.LiveData
        public void OooOOo(D d) {
            super.OooOOo(d);
            C3081o0ooOO00<D> c3081o0ooOO00 = this.OooOOo;
            if (c3081o0ooOO00 != null) {
                c3081o0ooOO00.OooOo0o();
                this.OooOOo = null;
            }
        }

        @InterfaceC5202t0
        public C3081o0ooOO00<D> OooOOoo(boolean z) {
            if (O0oOOOO.OooO0Oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Destroying: ");
                sb.append(this);
            }
            this.OooOOOO.OooO0O0();
            this.OooOOOO.OooO00o();
            OooO0O0<D> oooO0O0 = this.OooOOo0;
            if (oooO0O0 != null) {
                OooOOOo(oooO0O0);
                if (z) {
                    oooO0O0.OooO0Oo();
                }
            }
            this.OooOOOO.OooOoo0(this);
            if ((oooO0O0 == null || oooO0O0.OooO0OO()) && !z) {
                return this.OooOOOO;
            }
            this.OooOOOO.OooOo0o();
            return this.OooOOo;
        }

        @InterfaceC1485da
        @InterfaceC5202t0
        public C3081o0ooOO00<D> OooOo(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da o0OOOO0O.OooO00o<D> oooO00o) {
            OooO0O0<D> oooO0O0 = new OooO0O0<>(this.OooOOOO, oooO00o);
            OooOO0O(o0o000o, oooO0O0);
            OooO0O0<D> oooO0O1 = this.OooOOo0;
            if (oooO0O1 != null) {
                OooOOOo(oooO0O1);
            }
            this.OooOOOo = o0o000o;
            this.OooOOo0 = oooO0O0;
            return this.OooOOOO;
        }

        @InterfaceC1485da
        public C3081o0ooOO00<D> OooOo0() {
            return this.OooOOOO;
        }

        public void OooOo00(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.OooOOO0);
            printWriter.print(" mArgs=");
            printWriter.println(this.OooOOO);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.OooOOOO);
            this.OooOOOO.OooO0oO(str + C4316oo0o0OO0.OooO00o.OooOo0O, fileDescriptor, printWriter, strArr);
            if (this.OooOOo0 != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.OooOOo0);
                this.OooOOo0.OooO00o(str + C4316oo0o0OO0.OooO00o.OooOo0O, printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(OooOo0().OooO0Oo(OooO0o()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(OooO0oo());
        }

        public boolean OooOo0O() {
            OooO0O0<D> oooO0O0;
            return (!OooO0oo() || (oooO0O0 = this.OooOOo0) == null || oooO0O0.OooO0OO()) ? false : true;
        }

        public void OooOo0o() {
            O0O000O o0o000o = this.OooOOOo;
            OooO0O0<D> oooO0O0 = this.OooOOo0;
            if (o0o000o == null || oooO0O0 == null) {
                return;
            }
            super.OooOOOo(oooO0O0);
            OooOO0O(o0o000o, oooO0O0);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.OooOOO0);
            sb.append(" : ");
            C3452oO0oooo.OooO00o(this.OooOOOO, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    public static class OooO0O0<D> implements InterfaceC5480xb<D> {

        @InterfaceC1485da
        public final C3081o0ooOO00<D> OooO00o;

        @InterfaceC1485da
        public final o0OOOO0O.OooO00o<D> OooO0O0;
        public boolean OooO0OO = false;

        public OooO0O0(@InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00, @InterfaceC1485da o0OOOO0O.OooO00o<D> oooO00o) {
            this.OooO00o = c3081o0ooOO00;
            this.OooO0O0 = oooO00o;
        }

        public void OooO00o(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.OooO0OO);
        }

        @Override // com.ninja.engine.InterfaceC5480xb
        public void OooO0O0(@InterfaceC0711Ka D d) {
            if (O0oOOOO.OooO0Oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("  onLoadFinished in ");
                sb.append(this.OooO00o);
                sb.append(": ");
                sb.append(this.OooO00o.OooO0Oo(d));
            }
            this.OooO0O0.OooO0OO(this.OooO00o, d);
            this.OooO0OO = true;
        }

        public boolean OooO0OO() {
            return this.OooO0OO;
        }

        @InterfaceC5202t0
        public void OooO0Oo() {
            if (this.OooO0OO) {
                if (O0oOOOO.OooO0Oo) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("  Resetting: ");
                    sb.append(this.OooO00o);
                }
                this.OooO0O0.OooO0O0(this.OooO00o);
            }
        }

        public String toString() {
            return this.OooO0O0.toString();
        }
    }

    public static class OooO0OO extends AbstractC5596zG {
        public static final C0274OooOo0O.OooO0O0 OooO0o = new OooO00o();
        public C2015ku<OooO00o> OooO0Oo = new C2015ku<>();
        public boolean OooO0o0 = false;

        public static class OooO00o implements C0274OooOo0O.OooO0O0 {
            @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
            @InterfaceC1485da
            public <T extends AbstractC5596zG> T OooO00o(@InterfaceC1485da Class<T> cls) {
                return new OooO0OO();
            }

            @Override // androidx.lifecycle.C0274OooOo0O.OooO0O0
            public /* synthetic */ AbstractC5596zG OooO0O0(Class cls, AbstractC3378oO0o0o0 abstractC3378oO0o0o0) {
                return DG.OooO0O0(this, cls, abstractC3378oO0o0o0);
            }
        }

        @InterfaceC1485da
        public static OooO0OO OooO(FG fg) {
            return (OooO0OO) new C0274OooOo0O(fg, OooO0o).OooO00o(OooO0OO.class);
        }

        @Override // com.ninja.engine.AbstractC5596zG
        public void OooO0o0() {
            super.OooO0o0();
            int iOooo000 = this.OooO0Oo.Oooo000();
            for (int i = 0; i < iOooo000; i++) {
                this.OooO0Oo.Oooo00O(i).OooOOoo(true);
            }
            this.OooO0Oo.OooO0Oo();
        }

        public void OooO0oO(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.OooO0Oo.Oooo000() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i = 0; i < this.OooO0Oo.Oooo000(); i++) {
                    OooO00o Oooo00O = this.OooO0Oo.Oooo00O(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.OooO0Oo.OooOo00(i));
                    printWriter.print(": ");
                    printWriter.println(Oooo00O.toString());
                    Oooo00O.OooOo00(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        public void OooO0oo() {
            this.OooO0o0 = false;
        }

        public <D> OooO00o<D> OooOO0(int i) {
            return this.OooO0Oo.OooOO0(i);
        }

        public boolean OooOO0O() {
            int iOooo000 = this.OooO0Oo.Oooo000();
            for (int i = 0; i < iOooo000; i++) {
                if (this.OooO0Oo.Oooo00O(i).OooOo0O()) {
                    return true;
                }
            }
            return false;
        }

        public boolean OooOO0o() {
            return this.OooO0o0;
        }

        public void OooOOO(int i, @InterfaceC1485da OooO00o oooO00o) {
            this.OooO0Oo.OooOo0(i, oooO00o);
        }

        public void OooOOO0() {
            int iOooo000 = this.OooO0Oo.Oooo000();
            for (int i = 0; i < iOooo000; i++) {
                this.OooO0Oo.Oooo00O(i).OooOo0o();
            }
        }

        public void OooOOOO(int i) {
            this.OooO0Oo.OooOo(i);
        }

        public void OooOOOo() {
            this.OooO0o0 = true;
        }
    }

    public O0oOOOO(@InterfaceC1485da O0O000O o0o000o, @InterfaceC1485da FG fg) {
        this.OooO00o = o0o000o;
        this.OooO0O0 = OooO0OO.OooO(fg);
    }

    @Override // com.ninja.engine.o0OOOO0O
    @InterfaceC1485da
    @InterfaceC5202t0
    public <D> C3081o0ooOO00<D> OooO(int i, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da o0OOOO0O.OooO00o<D> oooO00o) {
        if (this.OooO0O0.OooOO0o()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if (OooO0Oo) {
            StringBuilder sb = new StringBuilder();
            sb.append("restartLoader in ");
            sb.append(this);
            sb.append(": args=");
            sb.append(bundle);
        }
        OooO00o<D> oooO00oOooOO0 = this.OooO0O0.OooOO0(i);
        return OooOO0(i, bundle, oooO00o, oooO00oOooOO0 != null ? oooO00oOooOO0.OooOOoo(false) : null);
    }

    @Override // com.ninja.engine.o0OOOO0O
    @InterfaceC5202t0
    public void OooO00o(int i) {
        if (this.OooO0O0.OooOO0o()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        if (OooO0Oo) {
            StringBuilder sb = new StringBuilder();
            sb.append("destroyLoader in ");
            sb.append(this);
            sb.append(" of ");
            sb.append(i);
        }
        OooO00o oooO00oOooOO0 = this.OooO0O0.OooOO0(i);
        if (oooO00oOooOO0 != null) {
            oooO00oOooOO0.OooOOoo(true);
            this.OooO0O0.OooOOOO(i);
        }
    }

    @Override // com.ninja.engine.o0OOOO0O
    @Deprecated
    public void OooO0O0(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.OooO0O0.OooO0oO(str, fileDescriptor, printWriter, strArr);
    }

    @Override // com.ninja.engine.o0OOOO0O
    public boolean OooO0o() {
        return this.OooO0O0.OooOO0O();
    }

    @Override // com.ninja.engine.o0OOOO0O
    @InterfaceC0711Ka
    public <D> C3081o0ooOO00<D> OooO0o0(int i) {
        if (this.OooO0O0.OooOO0o()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        OooO00o<D> oooO00oOooOO0 = this.OooO0O0.OooOO0(i);
        if (oooO00oOooOO0 != null) {
            return oooO00oOooOO0.OooOo0();
        }
        return null;
    }

    @Override // com.ninja.engine.o0OOOO0O
    @InterfaceC1485da
    @InterfaceC5202t0
    public <D> C3081o0ooOO00<D> OooO0oO(int i, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da o0OOOO0O.OooO00o<D> oooO00o) {
        if (this.OooO0O0.OooOO0o()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        OooO00o<D> oooO00oOooOO0 = this.OooO0O0.OooOO0(i);
        if (OooO0Oo) {
            StringBuilder sb = new StringBuilder();
            sb.append("initLoader in ");
            sb.append(this);
            sb.append(": args=");
            sb.append(bundle);
        }
        if (oooO00oOooOO0 == null) {
            return OooOO0(i, bundle, oooO00o, null);
        }
        if (OooO0Oo) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  Re-using existing loader ");
            sb2.append(oooO00oOooOO0);
        }
        return oooO00oOooOO0.OooOo(this.OooO00o, oooO00o);
    }

    @Override // com.ninja.engine.o0OOOO0O
    public void OooO0oo() {
        this.OooO0O0.OooOOO0();
    }

    @InterfaceC1485da
    @InterfaceC5202t0
    public final <D> C3081o0ooOO00<D> OooOO0(int i, @InterfaceC0711Ka Bundle bundle, @InterfaceC1485da o0OOOO0O.OooO00o<D> oooO00o, @InterfaceC0711Ka C3081o0ooOO00<D> c3081o0ooOO00) {
        try {
            this.OooO0O0.OooOOOo();
            C3081o0ooOO00<D> c3081o0ooOO00OooO00o = oooO00o.OooO00o(i, bundle);
            if (c3081o0ooOO00OooO00o == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (c3081o0ooOO00OooO00o.getClass().isMemberClass() && !Modifier.isStatic(c3081o0ooOO00OooO00o.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + c3081o0ooOO00OooO00o);
            }
            OooO00o oooO00o2 = new OooO00o(i, bundle, c3081o0ooOO00OooO00o, c3081o0ooOO00);
            if (OooO0Oo) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Created new loader ");
                sb.append(oooO00o2);
            }
            this.OooO0O0.OooOOO(i, oooO00o2);
            this.OooO0O0.OooO0oo();
            return oooO00o2.OooOo(this.OooO00o, oooO00o);
        } catch (Throwable th) {
            this.OooO0O0.OooO0oo();
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        C3452oO0oooo.OooO00o(this.OooO00o, sb);
        sb.append("}}");
        return sb.toString();
    }
}
