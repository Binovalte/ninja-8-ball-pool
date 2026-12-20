package com.ninja.engine;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: renamed from: com.ninja.engine.kt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2014kt extends AbstractC0453Am {
    public int Oooo0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int[] Oooo00O;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int[] Oooo00o;
    public OooO00o Oooo0O0;
    public OooO0O0 Oooo0OO;
    public String[] Oooo0o0;

    /* JADX INFO: renamed from: com.ninja.engine.kt$OooO00o */
    public interface OooO00o {
        CharSequence OooO00o(Cursor cursor);
    }

    /* JADX INFO: renamed from: com.ninja.engine.kt$OooO0O0 */
    public interface OooO0O0 {
        boolean OooO00o(View view, Cursor cursor, int i);
    }

    @Deprecated
    public C2014kt(Context context, int i, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i, cursor);
        this.Oooo0 = -1;
        this.Oooo00o = iArr;
        this.Oooo0o0 = strArr;
        OooOOo0(cursor, strArr);
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, com.ninja.engine.C3382oO0o0oO.OooO00o
    public CharSequence OooO00o(Cursor cursor) {
        OooO00o oooO00o = this.Oooo0O0;
        if (oooO00o != null) {
            return oooO00o.OooO00o(cursor);
        }
        int i = this.Oooo0;
        return i > -1 ? cursor.getString(i) : super.OooO00o(cursor);
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0
    public void OooO0o0(View view, Context context, Cursor cursor) {
        OooO0O0 oooO0O0 = this.Oooo0OO;
        int[] iArr = this.Oooo00o;
        int length = iArr.length;
        int[] iArr2 = this.Oooo00O;
        for (int i = 0; i < length; i++) {
            View viewFindViewById = view.findViewById(iArr[i]);
            if (viewFindViewById != null) {
                if (oooO0O0 != null ? oooO0O0.OooO00o(viewFindViewById, cursor, iArr2[i]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i]);
                    if (string == null) {
                        string = "";
                    }
                    if (viewFindViewById instanceof TextView) {
                        OooOoO0((TextView) viewFindViewById, string);
                    } else {
                        if (!(viewFindViewById instanceof ImageView)) {
                            throw new IllegalStateException(viewFindViewById.getClass().getName() + " is not a  view that can be bounds by this SimpleCursorAdapter");
                        }
                        OooOo((ImageView) viewFindViewById, string);
                    }
                }
            }
        }
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0
    public Cursor OooOOO0(Cursor cursor) {
        OooOOo0(cursor, this.Oooo0o0);
        return super.OooOOO0(cursor);
    }

    public void OooOOOo(Cursor cursor, String[] strArr, int[] iArr) {
        this.Oooo0o0 = strArr;
        this.Oooo00o = iArr;
        OooOOo0(cursor, strArr);
        super.OooO0O0(cursor);
    }

    public OooO00o OooOOo() {
        return this.Oooo0O0;
    }

    public final void OooOOo0(Cursor cursor, String[] strArr) {
        if (cursor == null) {
            this.Oooo00O = null;
            return;
        }
        int length = strArr.length;
        int[] iArr = this.Oooo00O;
        if (iArr == null || iArr.length != length) {
            this.Oooo00O = new int[length];
        }
        for (int i = 0; i < length; i++) {
            this.Oooo00O[i] = cursor.getColumnIndexOrThrow(strArr[i]);
        }
    }

    public int OooOOoo() {
        return this.Oooo0;
    }

    public void OooOo(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void OooOo0(OooO00o oooO00o) {
        this.Oooo0O0 = oooO00o;
    }

    public OooO0O0 OooOo00() {
        return this.Oooo0OO;
    }

    public void OooOo0O(int i) {
        this.Oooo0 = i;
    }

    public void OooOo0o(OooO0O0 oooO0O0) {
        this.Oooo0OO = oooO0O0;
    }

    public void OooOoO0(TextView textView, String str) {
        textView.setText(str);
    }

    public C2014kt(Context context, int i, Cursor cursor, String[] strArr, int[] iArr, int i2) {
        super(context, i, cursor, i2);
        this.Oooo0 = -1;
        this.Oooo00o = iArr;
        this.Oooo0o0 = strArr;
        OooOOo0(cursor, strArr);
    }
}
