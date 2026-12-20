package com.ninja.engine;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.ninja.engine.Am, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0453Am extends AbstractC3383oO0o0oO0 {
    public int OooOooO;
    public int OooOooo;
    public LayoutInflater Oooo000;

    @Deprecated
    public AbstractC0453Am(Context context, int i, Cursor cursor) {
        super(context, cursor);
        this.OooOooo = i;
        this.OooOooO = i;
        this.Oooo000 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0
    public View OooO(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.Oooo000.inflate(this.OooOooo, viewGroup, false);
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0
    public View OooOO0(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.Oooo000.inflate(this.OooOooO, viewGroup, false);
    }

    public void OooOOO(int i) {
        this.OooOooo = i;
    }

    public void OooOOOO(int i) {
        this.OooOooO = i;
    }

    public AbstractC0453Am(Context context, int i, Cursor cursor, int i2) {
        super(context, cursor, i2);
        this.OooOooo = i;
        this.OooOooO = i;
        this.Oooo000 = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Deprecated
    public AbstractC0453Am(Context context, int i, Cursor cursor, boolean z) {
        super(context, cursor, z);
        this.OooOooo = i;
        this.OooOooO = i;
        this.Oooo000 = (LayoutInflater) context.getSystemService("layout_inflater");
    }
}
