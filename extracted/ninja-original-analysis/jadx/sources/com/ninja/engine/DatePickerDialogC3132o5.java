package com.ninja.engine;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ninja.engine.o5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP, InterfaceC1105Um.OooO00o.TESTS})
public class DatePickerDialogC3132o5 extends DatePickerDialog {

    @InterfaceC2615o0O00Ooo
    public static final int OooOo0 = 16843612;

    @InterfaceC5439ww
    public static final int OooOo0O = C1293ak.OooOOO.o00o0OoO;

    @InterfaceC1485da
    public final Drawable OooOOoo;

    @InterfaceC1485da
    public final Rect OooOo00;

    public DatePickerDialogC3132o5(@InterfaceC1485da Context context) {
        this(context, 0);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setBackgroundDrawable(this.OooOOoo);
        getWindow().getDecorView().setOnTouchListener(new ViewOnTouchListenerC4641ooOoO0oo(this, this.OooOo00));
    }

    public DatePickerDialogC3132o5(@InterfaceC1485da Context context, int i) {
        this(context, i, null, -1, -1, -1);
    }

    public DatePickerDialogC3132o5(@InterfaceC1485da Context context, int i, @InterfaceC0711Ka DatePickerDialog.OnDateSetListener onDateSetListener, int i2, int i3, int i4) {
        super(context, i, onDateSetListener, i2, i3, i4);
        Context context2 = getContext();
        int iOooO0oO = C2086m1.OooO0oO(getContext(), C1293ak.OooO0OO.o00OoOO, getClass().getCanonicalName());
        int i5 = OooOo0O;
        C1851j5 c1851j5 = new C1851j5(context2, null, 16843612, i5);
        c1851j5.o00o0O(ColorStateList.valueOf(iOooO0oO));
        Rect rectOooO00o = M1.OooO00o(context2, 16843612, i5);
        this.OooOo00 = rectOooO00o;
        this.OooOOoo = M1.OooO0O0(c1851j5, rectOooO00o);
    }

    public DatePickerDialogC3132o5(@InterfaceC1485da Context context, @InterfaceC0711Ka DatePickerDialog.OnDateSetListener onDateSetListener, int i, int i2, int i3) {
        this(context, 0, onDateSetListener, i, i2, i3);
    }
}
