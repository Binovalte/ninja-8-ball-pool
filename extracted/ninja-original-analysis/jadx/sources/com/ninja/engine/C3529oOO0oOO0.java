package com.ninja.engine;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oOO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3529oOO0oOO0<DataT> implements G6<Integer, DataT> {
    public final Context OooO00o;
    public final InterfaceC3531OooO0o0<DataT> OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oOO0$OooO0o0, reason: case insensitive filesystem */
    public interface InterfaceC3531OooO0o0<DataT> {
        Class<DataT> OooO00o();

        void OooO0O0(DataT datat) throws IOException;

        DataT OooO0OO(@InterfaceC0711Ka Resources.Theme theme, Resources resources, int i);
    }

    public C3529oOO0oOO0(Context context, InterfaceC3531OooO0o0<DataT> interfaceC3531OooO0o0) {
        this.OooO00o = context.getApplicationContext();
        this.OooO0O0 = interfaceC3531OooO0o0;
    }

    public static H6<Integer, AssetFileDescriptor> OooO0OO(Context context) {
        return new OooO00o(context);
    }

    public static H6<Integer, Drawable> OooO0o0(Context context) {
        return new OooO0O0(context);
    }

    public static H6<Integer, InputStream> OooO0oO(Context context) {
        return new OooO0OO(context);
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<DataT> OooO0O0(@InterfaceC1485da Integer num, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        Resources.Theme theme = (Resources.Theme) c0466Bc.OooO0OO(C0524Dm.OooO0O0);
        return new G6.OooO00o<>(new C4015ob(num), new C3530OooO0Oo(theme, theme != null ? theme.getResources() : this.OooO00o.getResources(), this.OooO0O0, num.intValue()));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da Integer num) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oOO0$OooO00o */
    public static final class OooO00o implements H6<Integer, AssetFileDescriptor>, InterfaceC3531OooO0o0<AssetFileDescriptor> {
        public final Context OooO00o;

        public OooO00o(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        public Class<AssetFileDescriptor> OooO00o() {
            return AssetFileDescriptor.class;
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Integer, AssetFileDescriptor> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C3529oOO0oOO0(this.OooO00o, this);
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor OooO0OO(@InterfaceC0711Ka Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResourceFd(i);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oOO0$OooO0O0 */
    public static final class OooO0O0 implements H6<Integer, Drawable>, InterfaceC3531OooO0o0<Drawable> {
        public final Context OooO00o;

        public OooO0O0(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        public Class<Drawable> OooO00o() {
            return Drawable.class;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Integer, Drawable> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C3529oOO0oOO0(this.OooO00o, this);
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
        public Drawable OooO0OO(@InterfaceC0711Ka Resources.Theme theme, Resources resources, int i) {
            return C3608oOOOOooO.OooO00o(this.OooO00o, i, theme);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(Drawable drawable) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oOO0$OooO0OO */
    public static final class OooO0OO implements H6<Integer, InputStream>, InterfaceC3531OooO0o0<InputStream> {
        public final Context OooO00o;

        public OooO0OO(Context context) {
            this.OooO00o = context;
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        public Class<InputStream> OooO00o() {
            return InputStream.class;
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public void OooO0O0(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Integer, InputStream> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C3529oOO0oOO0(this.OooO00o, this);
        }

        @Override // com.ninja.engine.C3529oOO0oOO0.InterfaceC3531OooO0o0
        /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
        public InputStream OooO0OO(@InterfaceC0711Ka Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResource(i);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oOO0$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3530OooO0Oo<DataT> implements InterfaceC3414oO0oOo0<DataT> {

        @InterfaceC0711Ka
        public final Resources.Theme OooOOoo;
        public final InterfaceC3531OooO0o0<DataT> OooOo0;
        public final Resources OooOo00;
        public final int OooOo0O;

        @InterfaceC0711Ka
        public DataT OooOo0o;

        public C3530OooO0Oo(@InterfaceC0711Ka Resources.Theme theme, Resources resources, InterfaceC3531OooO0o0<DataT> interfaceC3531OooO0o0, int i) {
            this.OooOOoo = theme;
            this.OooOo00 = resources;
            this.OooOo0 = interfaceC3531OooO0o0;
            this.OooOo0O = i;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<DataT> OooO00o() {
            return this.OooOo0.OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
            DataT datat = this.OooOo0o;
            if (datat != null) {
                try {
                    this.OooOo0.OooO0O0(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [DataT, java.lang.Object] */
        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super DataT> oooO00o) {
            try {
                DataT datatOooO0OO = this.OooOo0.OooO0OO(this.OooOOoo, this.OooOo00, this.OooOo0O);
                this.OooOo0o = datatOooO0OO;
                oooO00o.OooO0o0(datatOooO0OO);
            } catch (Resources.NotFoundException e) {
                oooO00o.OooO0OO(e);
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }
}
