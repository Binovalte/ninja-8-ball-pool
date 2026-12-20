package com.ninja.engine;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.LocaleList;

/* JADX INFO: loaded from: classes.dex */
public class O000o0oO extends Paint {
    public O000o0oO() {
    }

    public O000o0oO(int i) {
        super(i);
    }

    public O000o0oO(int i, PorterDuff.Mode mode) {
        super(i);
        setXfermode(new PorterDuffXfermode(mode));
    }

    public O000o0oO(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@InterfaceC1485da LocaleList localeList) {
    }
}
