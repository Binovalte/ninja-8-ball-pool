package com.ninja.engine;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.ninja.engine.oOOoooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3763oOOoooo0 extends C4064oo000o0O {
    public final ImageView Oooo00O;

    public C3763oOOoooo0(@InterfaceC1485da Context context) {
        this(context, C1358bk.OooO0OO.OooO00o);
    }

    public void setIconImage(@InterfaceC3612oOOOo00 int i) {
        this.Oooo00O.setImageResource(i);
    }

    public C3763oOOoooo0(@InterfaceC1485da Context context, @O00O00OO int i) {
        super(context, null);
        View.inflate(context, i, this);
        this.Oooo00O = (ImageView) findViewById(C1358bk.OooO0O0.OooO00o);
    }
}
