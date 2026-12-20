package com.ninja.engine;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: renamed from: com.ninja.engine.o0ooOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3081o0ooOO00<D> {
    public int OooO00o;
    public OooO0OO<D> OooO0O0;
    public OooO0O0<D> OooO0OO;
    public Context OooO0Oo;
    public boolean OooO0o0 = false;
    public boolean OooO0o = false;
    public boolean OooO0oO = true;
    public boolean OooO0oo = false;
    public boolean OooO = false;

    /* JADX INFO: renamed from: com.ninja.engine.o0ooOO00$OooO00o */
    public final class OooO00o extends ContentObserver {
        public OooO00o() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            C3081o0ooOO00.this.OooOOOo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0ooOO00$OooO0O0 */
    public interface OooO0O0<D> {
        void OooO00o(@InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00);
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0ooOO00$OooO0OO */
    public interface OooO0OO<D> {
        void OooO00o(@InterfaceC1485da C3081o0ooOO00<D> c3081o0ooOO00, @InterfaceC0711Ka D d);
    }

    public C3081o0ooOO00(@InterfaceC1485da Context context) {
        this.OooO0Oo = context.getApplicationContext();
    }

    @InterfaceC1485da
    public Context OooO() {
        return this.OooO0Oo;
    }

    @InterfaceC5202t0
    public void OooO00o() {
        this.OooO0o = true;
        OooOOO();
    }

    @InterfaceC5202t0
    public boolean OooO0O0() {
        return OooOOOO();
    }

    public void OooO0OO() {
        this.OooO = false;
    }

    @InterfaceC1485da
    public String OooO0Oo(@InterfaceC0711Ka D d) {
        StringBuilder sb = new StringBuilder(64);
        C3452oO0oooo.OooO00o(d, sb);
        sb.append("}");
        return sb.toString();
    }

    @InterfaceC5202t0
    public void OooO0o(@InterfaceC0711Ka D d) {
        OooO0OO<D> oooO0OO = this.OooO0O0;
        if (oooO0OO != null) {
            oooO0OO.OooO00o(this, d);
        }
    }

    @InterfaceC5202t0
    public void OooO0o0() {
        OooO0O0<D> oooO0O0 = this.OooO0OO;
        if (oooO0O0 != null) {
            oooO0O0.OooO00o(this);
        }
    }

    @Deprecated
    public void OooO0oO(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.OooO00o);
        printWriter.print(" mListener=");
        printWriter.println(this.OooO0O0);
        if (this.OooO0o0 || this.OooO0oo || this.OooO) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.OooO0o0);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.OooO0oo);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.OooO);
        }
        if (this.OooO0o || this.OooO0oO) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.OooO0o);
            printWriter.print(" mReset=");
            printWriter.println(this.OooO0oO);
        }
    }

    @InterfaceC5202t0
    public void OooO0oo() {
        OooOOo0();
    }

    public int OooOO0() {
        return this.OooO00o;
    }

    public boolean OooOO0O() {
        return this.OooO0o;
    }

    public boolean OooOO0o() {
        return this.OooO0oO;
    }

    public boolean OooOOO0() {
        return this.OooO0o0;
    }

    @InterfaceC5202t0
    public boolean OooOOOO() {
        return false;
    }

    @InterfaceC5202t0
    public void OooOOOo() {
        if (this.OooO0o0) {
            OooO0oo();
        } else {
            this.OooO0oo = true;
        }
    }

    public void OooOo() {
        if (this.OooO) {
            OooOOOo();
        }
    }

    @InterfaceC5202t0
    public void OooOo0(int i, @InterfaceC1485da OooO0OO<D> oooO0OO) {
        if (this.OooO0O0 != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.OooO0O0 = oooO0OO;
        this.OooO00o = i;
    }

    @InterfaceC5202t0
    public void OooOo0O(@InterfaceC1485da OooO0O0<D> oooO0O0) {
        if (this.OooO0OO != null) {
            throw new IllegalStateException("There is already a listener registered");
        }
        this.OooO0OO = oooO0O0;
    }

    @InterfaceC5202t0
    public void OooOo0o() {
        OooOOo();
        this.OooO0oO = true;
        this.OooO0o0 = false;
        this.OooO0o = false;
        this.OooO0oo = false;
        this.OooO = false;
    }

    @InterfaceC5202t0
    public void OooOoO() {
        this.OooO0o0 = false;
        OooOo00();
    }

    @InterfaceC5202t0
    public final void OooOoO0() {
        this.OooO0o0 = true;
        this.OooO0oO = false;
        this.OooO0o = false;
        OooOOoo();
    }

    public boolean OooOoOO() {
        boolean z = this.OooO0oo;
        this.OooO0oo = false;
        this.OooO |= z;
        return z;
    }

    @InterfaceC5202t0
    public void OooOoo(@InterfaceC1485da OooO0O0<D> oooO0O0) {
        OooO0O0<D> oooO0O1 = this.OooO0OO;
        if (oooO0O1 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (oooO0O1 != oooO0O0) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.OooO0OO = null;
    }

    @InterfaceC5202t0
    public void OooOoo0(@InterfaceC1485da OooO0OO<D> oooO0OO) {
        OooO0OO<D> oooO0OO2 = this.OooO0O0;
        if (oooO0OO2 == null) {
            throw new IllegalStateException("No listener register");
        }
        if (oooO0OO2 != oooO0OO) {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
        this.OooO0O0 = null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        C3452oO0oooo.OooO00o(this, sb);
        sb.append(" id=");
        sb.append(this.OooO00o);
        sb.append("}");
        return sb.toString();
    }

    @InterfaceC5202t0
    public void OooOOO() {
    }

    @InterfaceC5202t0
    public void OooOOo() {
    }

    @InterfaceC5202t0
    public void OooOOo0() {
    }

    @InterfaceC5202t0
    public void OooOOoo() {
    }

    @InterfaceC5202t0
    public void OooOo00() {
    }
}
