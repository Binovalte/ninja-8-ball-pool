package com.ninja.engine;

import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;

/* JADX INFO: renamed from: com.ninja.engine.o00oOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2537o00oOoOo extends AbstractC4582ooOOoOO0<Bitmap> {
    public final RemoteViews OooOo;
    public final int[] OooOo0O;
    public final ComponentName OooOo0o;
    public final int OooOoO;
    public final Context OooOoO0;

    public C2537o00oOoOo(Context context, int i, int i2, int i3, RemoteViews remoteViews, ComponentName componentName) {
        super(i, i2);
        this.OooOoO0 = (Context) C1760hh.OooO0o(context, "Context can not be null!");
        this.OooOo = (RemoteViews) C1760hh.OooO0o(remoteViews, "RemoteViews object can not be null!");
        this.OooOo0o = (ComponentName) C1760hh.OooO0o(componentName, "ComponentName can not be null!");
        this.OooOoO = i3;
        this.OooOo0O = null;
    }

    @Override // com.ninja.engine.Nx
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void OooOO0O(@InterfaceC1485da Bitmap bitmap, @InterfaceC0711Ka InterfaceC1733hB<? super Bitmap> interfaceC1733hB) {
        OooO0OO(bitmap);
    }

    public final void OooO0OO(@InterfaceC0711Ka Bitmap bitmap) {
        this.OooOo.setImageViewBitmap(this.OooOoO, bitmap);
        OooO0Oo();
    }

    public final void OooO0Oo() {
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(this.OooOoO0);
        ComponentName componentName = this.OooOo0o;
        if (componentName != null) {
            appWidgetManager.updateAppWidget(componentName, this.OooOo);
        } else {
            appWidgetManager.updateAppWidget(this.OooOo0O, this.OooOo);
        }
    }

    @Override // com.ninja.engine.Nx
    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
        OooO0OO(null);
    }

    public C2537o00oOoOo(Context context, int i, int i2, int i3, RemoteViews remoteViews, int... iArr) {
        super(i, i2);
        if (iArr.length == 0) {
            throw new IllegalArgumentException("WidgetIds must have length > 0");
        }
        this.OooOoO0 = (Context) C1760hh.OooO0o(context, "Context can not be null!");
        this.OooOo = (RemoteViews) C1760hh.OooO0o(remoteViews, "RemoteViews object can not be null!");
        this.OooOo0O = (int[]) C1760hh.OooO0o(iArr, "WidgetIds can not be null!");
        this.OooOoO = i3;
        this.OooOo0o = null;
    }

    public C2537o00oOoOo(Context context, int i, RemoteViews remoteViews, ComponentName componentName) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, componentName);
    }

    public C2537o00oOoOo(Context context, int i, RemoteViews remoteViews, int... iArr) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, iArr);
    }
}
