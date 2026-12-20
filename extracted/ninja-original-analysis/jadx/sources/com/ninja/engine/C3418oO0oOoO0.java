package com.ninja.engine;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.oO0oOoO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3418oO0oOoO0<Model, Data> implements G6<Model, Data> {
    public static final String OooO0O0 = "data:image";
    public static final String OooO0OO = ";base64";
    public final OooO00o<Data> OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oO0oOoO0$OooO00o */
    public interface OooO00o<Data> {
        Class<Data> OooO00o();

        void OooO0O0(Data data) throws IOException;

        Data OooO0OO(String str) throws IllegalArgumentException;
    }

    public C3418oO0oOoO0(OooO00o<Data> oooO00o) {
        this.OooO00o = oooO00o;
    }

    @Override // com.ninja.engine.G6
    public boolean OooO00o(@InterfaceC1485da Model model) {
        return model.toString().startsWith(OooO0O0);
    }

    @Override // com.ninja.engine.G6
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da Model model, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(model), new OooO0O0(model.toString(), this.OooO00o));
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oOoO0$OooO0O0 */
    public static final class OooO0O0<Data> implements InterfaceC3414oO0oOo0<Data> {
        public final String OooOOoo;
        public Data OooOo0;
        public final OooO00o<Data> OooOo00;

        public OooO0O0(String str, OooO00o<Data> oooO00o) {
            this.OooOOoo = str;
            this.OooOo00 = oooO00o;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<Data> OooO00o() {
            return this.OooOo00.OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
            try {
                this.OooOo00.OooO0O0(this.OooOo0);
            } catch (IOException unused) {
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super Data> oooO00o) {
            try {
                Data dataOooO0OO = this.OooOo00.OooO0OO(this.OooOOoo);
                this.OooOo0 = dataOooO0OO;
                oooO00o.OooO0o0(dataOooO0OO);
            } catch (IllegalArgumentException e) {
                oooO00o.OooO0OO(e);
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oOoO0$OooO0OO */
    public static final class OooO0OO<Model> implements H6<Model, InputStream> {
        public final OooO00o<InputStream> OooO00o = new OooO00o();

        /* JADX INFO: renamed from: com.ninja.engine.oO0oOoO0$OooO0OO$OooO00o */
        public class OooO00o implements OooO00o<InputStream> {
            public OooO00o() {
            }

            @Override // com.ninja.engine.C3418oO0oOoO0.OooO00o
            public Class<InputStream> OooO00o() {
                return InputStream.class;
            }

            @Override // com.ninja.engine.C3418oO0oOoO0.OooO00o
            /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
            public void OooO0O0(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.ninja.engine.C3418oO0oOoO0.OooO00o
            /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
            public InputStream OooO0OO(String str) {
                if (!str.startsWith(C3418oO0oOoO0.OooO0O0)) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(C3418oO0oOoO0.OooO0OO)) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public G6<Model, InputStream> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C3418oO0oOoO0(this.OooO00o);
        }

        @Override // com.ninja.engine.H6
        public void OooO0Oo() {
        }
    }
}
