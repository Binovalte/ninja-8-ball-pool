package com.ninja.engine;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3948oOooO0Oo<Data> implements G6<File, Data> {
    public static final String OooO0O0 = "FileLoader";
    public final InterfaceC3949OooO0Oo<Data> OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO0O0 */
    public static class OooO0O0 extends OooO00o<ParcelFileDescriptor> {

        /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO0O0$OooO00o */
        public class OooO00o implements InterfaceC3949OooO0Oo<ParcelFileDescriptor> {
            @Override // com.ninja.engine.C3948oOooO0Oo.InterfaceC3949OooO0Oo
            public Class<ParcelFileDescriptor> OooO00o() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.ninja.engine.C3948oOooO0Oo.InterfaceC3949OooO0Oo
            /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
            public void OooO0O0(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // com.ninja.engine.C3948oOooO0Oo.InterfaceC3949OooO0Oo
            /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor OooO0OO(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public OooO0O0() {
            super(new OooO00o());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC3949OooO0Oo<Data> {
        Class<Data> OooO00o();

        void OooO0O0(Data data) throws IOException;

        Data OooO0OO(File file) throws FileNotFoundException;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO0o0, reason: case insensitive filesystem */
    public static class C3950OooO0o0 extends OooO00o<InputStream> {

        /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO0o0$OooO00o */
        public class OooO00o implements InterfaceC3949OooO0Oo<InputStream> {
            @Override // com.ninja.engine.C3948oOooO0Oo.InterfaceC3949OooO0Oo
            public Class<InputStream> OooO00o() {
                return InputStream.class;
            }

            @Override // com.ninja.engine.C3948oOooO0Oo.InterfaceC3949OooO0Oo
            /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
            public void OooO0O0(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // com.ninja.engine.C3948oOooO0Oo.InterfaceC3949OooO0Oo
            /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
            public InputStream OooO0OO(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public C3950OooO0o0() {
            super(new OooO00o());
        }
    }

    public C3948oOooO0Oo(InterfaceC3949OooO0Oo<Data> interfaceC3949OooO0Oo) {
        this.OooO00o = interfaceC3949OooO0Oo;
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
    public G6.OooO00o<Data> OooO0O0(@InterfaceC1485da File file, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) {
        return new G6.OooO00o<>(new C4015ob(file), new OooO0OO(file, this.OooO00o));
    }

    @Override // com.ninja.engine.G6
    /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
    public boolean OooO00o(@InterfaceC1485da File file) {
        return true;
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO00o */
    public static class OooO00o<Data> implements H6<File, Data> {
        public final InterfaceC3949OooO0Oo<Data> OooO00o;

        public OooO00o(InterfaceC3949OooO0Oo<Data> interfaceC3949OooO0Oo) {
            this.OooO00o = interfaceC3949OooO0Oo;
        }

        @Override // com.ninja.engine.H6
        @InterfaceC1485da
        public final G6<File, Data> OooO0o0(@InterfaceC1485da B7 b7) {
            return new C3948oOooO0Oo(this.OooO00o);
        }

        @Override // com.ninja.engine.H6
        public final void OooO0Oo() {
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooO0Oo$OooO0OO */
    public static final class OooO0OO<Data> implements InterfaceC3414oO0oOo0<Data> {
        public final File OooOOoo;
        public Data OooOo0;
        public final InterfaceC3949OooO0Oo<Data> OooOo00;

        public OooO0OO(File file, InterfaceC3949OooO0Oo<Data> interfaceC3949OooO0Oo) {
            this.OooOOoo = file;
            this.OooOo00 = interfaceC3949OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public Class<Data> OooO00o() {
            return this.OooOo00.OooO00o();
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0O0() {
            Data data = this.OooOo0;
            if (data != null) {
                try {
                    this.OooOo00.OooO0O0(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        @InterfaceC1485da
        public EnumC3413oO0oOo OooO0Oo() {
            return EnumC3413oO0oOo.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void OooO0o(@InterfaceC1485da EnumC0594Gh enumC0594Gh, @InterfaceC1485da InterfaceC3414oO0oOo0.OooO00o<? super Data> oooO00o) {
            try {
                Data dataOooO0OO = this.OooOo00.OooO0OO(this.OooOOoo);
                this.OooOo0 = dataOooO0OO;
                oooO00o.OooO0o0(dataOooO0OO);
            } catch (FileNotFoundException e) {
                Log.isLoggable(C3948oOooO0Oo.OooO0O0, 3);
                oooO00o.OooO0OO(e);
            }
        }

        @Override // com.ninja.engine.InterfaceC3414oO0oOo0
        public void cancel() {
        }
    }
}
