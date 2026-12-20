package com.ninja.engine;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;

/* JADX INFO: loaded from: classes.dex */
public interface Tz {
    @InterfaceC0711Ka
    ColorStateList getSupportBackgroundTintList();

    @InterfaceC0711Ka
    PorterDuff.Mode getSupportBackgroundTintMode();

    void setSupportBackgroundTintList(@InterfaceC0711Ka ColorStateList colorStateList);

    void setSupportBackgroundTintMode(@InterfaceC0711Ka PorterDuff.Mode mode);
}
