package com.ninja.engine;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.RemoteViews;

/* JADX INFO: renamed from: com.ninja.engine.Fa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0566Fa extends AbstractC4582ooOOoOO0<Bitmap> {
    public final int OooOo;
    public final RemoteViews OooOo0O;
    public final Context OooOo0o;
    public final Notification OooOoO;
    public final String OooOoO0;
    public final int OooOoOO;

    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public C0566Fa(Context context, int i, int i2, int i3, RemoteViews remoteViews, Notification notification, int i4, String str) {
        super(i, i2);
        this.OooOo0o = (Context) C1760hh.OooO0o(context, "Context must not be null!");
        this.OooOoO = (Notification) C1760hh.OooO0o(notification, "Notification object can not be null!");
        this.OooOo0O = (RemoteViews) C1760hh.OooO0o(remoteViews, "RemoteViews object can not be null!");
        this.OooOoOO = i3;
        this.OooOo = i4;
        this.OooOoO0 = str;
    }

    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    private void OooO0OO(@InterfaceC0711Ka Bitmap bitmap) {
        this.OooOo0O.setImageViewBitmap(this.OooOoOO, bitmap);
        OooO0Oo();
    }

    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    private void OooO0Oo() {
        ((NotificationManager) C1760hh.OooO0o0((NotificationManager) this.OooOo0o.getSystemService("notification"))).notify(this.OooOoO0, this.OooOo, this.OooOoO);
    }

    @Override // com.ninja.engine.Nx
    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
    public void OooOO0O(@InterfaceC1485da Bitmap bitmap, @InterfaceC0711Ka InterfaceC1733hB<? super Bitmap> interfaceC1733hB) {
        OooO0OO(bitmap);
    }

    @Override // com.ninja.engine.Nx
    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
        OooO0OO(null);
    }

    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public C0566Fa(Context context, int i, RemoteViews remoteViews, Notification notification, int i2) {
        this(context, i, remoteViews, notification, i2, null);
    }

    @SuppressLint({"InlinedApi"})
    @InterfaceC1635fm("android.permission.POST_NOTIFICATIONS")
    public C0566Fa(Context context, int i, RemoteViews remoteViews, Notification notification, int i2, String str) {
        this(context, Integer.MIN_VALUE, Integer.MIN_VALUE, i, remoteViews, notification, i2, str);
    }
}
