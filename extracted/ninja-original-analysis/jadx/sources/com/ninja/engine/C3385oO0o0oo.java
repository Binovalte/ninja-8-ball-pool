package com.ninja.engine;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3385oO0o0oo extends AbstractC2610o0O00O0o<Cursor> {
    public final C3081o0ooOO00<Cursor>.OooO00o OooOOo;
    public Uri OooOOoo;
    public Cursor OooOo;
    public String OooOo0;
    public String[] OooOo00;
    public String[] OooOo0O;
    public String OooOo0o;
    public C2905o0o00oo0 OooOoO0;

    public C3385oO0o0oo(@InterfaceC1485da Context context) {
        super(context);
        this.OooOOo = new C3081o0ooOO00.OooO00o();
    }

    @Override // com.ninja.engine.AbstractC2610o0O00O0o, com.ninja.engine.C3081o0ooOO00
    @Deprecated
    public void OooO0oO(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.OooO0oO(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.OooOOoo);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.OooOo00));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.OooOo0);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.OooOo0O));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.OooOo0o);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.OooOo);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.OooO0oo);
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    public void OooOOo() {
        super.OooOOo();
        OooOo00();
        Cursor cursor = this.OooOo;
        if (cursor != null && !cursor.isClosed()) {
            this.OooOo.close();
        }
        this.OooOo = null;
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    public void OooOOoo() {
        Cursor cursor = this.OooOo;
        if (cursor != null) {
            OooO0o(cursor);
        }
        if (OooOoOO() || this.OooOo == null) {
            OooO0oo();
        }
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    public void OooOo00() {
        OooO0O0();
    }

    @Override // com.ninja.engine.AbstractC2610o0O00O0o
    public void OooOooO() {
        super.OooOooO();
        synchronized (this) {
            try {
                C2905o0o00oo0 c2905o0o00oo0 = this.OooOoO0;
                if (c2905o0o00oo0 != null) {
                    c2905o0o00oo0.OooO00o();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public String Oooo() {
        return this.OooOo0;
    }

    @Override // com.ninja.engine.C3081o0ooOO00
    /* JADX INFO: renamed from: Oooo0oO, reason: merged with bridge method [inline-methods] */
    public void OooO0o(Cursor cursor) {
        if (OooOO0o()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.OooOo;
        this.OooOo = cursor;
        if (OooOOO0()) {
            super.OooO0o(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @InterfaceC0711Ka
    public String[] Oooo0oo() {
        return this.OooOo00;
    }

    @Override // com.ninja.engine.AbstractC2610o0O00O0o
    /* JADX INFO: renamed from: OoooO, reason: merged with bridge method [inline-methods] */
    public Cursor Oooo0() {
        synchronized (this) {
            if (Oooo00o()) {
                throw new C5031qc();
            }
            this.OooOoO0 = new C2905o0o00oo0();
        }
        try {
            Cursor cursorOooO0O0 = C3273oO0O0O.OooO0O0(OooO().getContentResolver(), this.OooOOoo, this.OooOo00, this.OooOo0, this.OooOo0O, this.OooOo0o, this.OooOoO0);
            if (cursorOooO0O0 != null) {
                try {
                    cursorOooO0O0.getCount();
                    cursorOooO0O0.registerContentObserver(this.OooOOo);
                } catch (RuntimeException e) {
                    cursorOooO0O0.close();
                    throw e;
                }
            }
            synchronized (this) {
                this.OooOoO0 = null;
            }
            return cursorOooO0O0;
        } catch (Throwable th) {
            synchronized (this) {
                this.OooOoO0 = null;
                throw th;
            }
        }
    }

    @InterfaceC0711Ka
    public String OoooO0() {
        return this.OooOo0o;
    }

    @InterfaceC0711Ka
    public String[] OoooO00() {
        return this.OooOo0O;
    }

    @InterfaceC1485da
    public Uri OoooO0O() {
        return this.OooOOoo;
    }

    @Override // com.ninja.engine.AbstractC2610o0O00O0o
    /* JADX INFO: renamed from: OoooOO0, reason: merged with bridge method [inline-methods] */
    public void Oooo0O0(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    public void OoooOOO(@InterfaceC0711Ka String str) {
        this.OooOo0 = str;
    }

    public void OoooOOo(@InterfaceC0711Ka String[] strArr) {
        this.OooOo0O = strArr;
    }

    public void OoooOo0(@InterfaceC0711Ka String str) {
        this.OooOo0o = str;
    }

    public void OoooOoO(@InterfaceC1485da Uri uri) {
        this.OooOOoo = uri;
    }

    public void o000oOoO(@InterfaceC0711Ka String[] strArr) {
        this.OooOo00 = strArr;
    }

    public C3385oO0o0oo(@InterfaceC1485da Context context, @InterfaceC1485da Uri uri, @InterfaceC0711Ka String[] strArr, @InterfaceC0711Ka String str, @InterfaceC0711Ka String[] strArr2, @InterfaceC0711Ka String str2) {
        super(context);
        this.OooOOo = new C3081o0ooOO00.OooO00o();
        this.OooOOoo = uri;
        this.OooOo00 = strArr;
        this.OooOo0 = str;
        this.OooOo0O = strArr2;
        this.OooOo0o = str2;
    }
}
