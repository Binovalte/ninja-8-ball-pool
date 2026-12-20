package com.ninja.engine;

import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.ninja.engine.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
@InterfaceC1300am(19)
@InterfaceC2410o00OO0OO
public class C5331v6 {
    public static final int OooO00o = 1164798569;
    public static final int OooO0O0 = 1701669481;
    public static final int OooO0OO = 1835365473;

    /* JADX INFO: renamed from: com.ninja.engine.v6$OooO00o */
    public static class OooO00o implements InterfaceC5332OooO0Oo {

        @InterfaceC1485da
        public final ByteBuffer OooO0OO;

        public OooO00o(@InterfaceC1485da ByteBuffer byteBuffer) {
            this.OooO0OO = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public int OooO00o() throws IOException {
            return this.OooO0OO.getInt();
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public void OooO0O0(int i) throws IOException {
            ByteBuffer byteBuffer = this.OooO0OO;
            byteBuffer.position(byteBuffer.position() + i);
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public long OooO0OO() throws IOException {
            return C5331v6.OooO0o0(this.OooO0OO.getInt());
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public long OooO0Oo() {
            return this.OooO0OO.position();
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public int readUnsignedShort() throws IOException {
            return C5331v6.OooO0o(this.OooO0OO.getShort());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.v6$OooO0O0 */
    public static class OooO0O0 implements InterfaceC5332OooO0Oo {

        @InterfaceC1485da
        public final byte[] OooO0OO;

        @InterfaceC1485da
        public final ByteBuffer OooO0Oo;
        public long OooO0o = 0;

        @InterfaceC1485da
        public final InputStream OooO0o0;

        public OooO0O0(@InterfaceC1485da InputStream inputStream) {
            this.OooO0o0 = inputStream;
            byte[] bArr = new byte[4];
            this.OooO0OO = bArr;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.OooO0Oo = byteBufferWrap;
            byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public int OooO00o() throws IOException {
            this.OooO0Oo.position(0);
            OooO0o0(4);
            return this.OooO0Oo.getInt();
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public void OooO0O0(int i) throws IOException {
            while (i > 0) {
                int iSkip = (int) this.OooO0o0.skip(i);
                if (iSkip < 1) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i -= iSkip;
                this.OooO0o += (long) iSkip;
            }
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public long OooO0OO() throws IOException {
            this.OooO0Oo.position(0);
            OooO0o0(4);
            return C5331v6.OooO0o0(this.OooO0Oo.getInt());
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public long OooO0Oo() {
            return this.OooO0o;
        }

        public final void OooO0o0(@InterfaceC4663ooOoOooO(from = 0, to = 4) int i) throws IOException {
            if (this.OooO0o0.read(this.OooO0OO, 0, i) != i) {
                throw new IOException("read failed");
            }
            this.OooO0o += (long) i;
        }

        @Override // com.ninja.engine.C5331v6.InterfaceC5332OooO0Oo
        public int readUnsignedShort() throws IOException {
            this.OooO0Oo.position(0);
            OooO0o0(2);
            return C5331v6.OooO0o(this.OooO0Oo.getShort());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.v6$OooO0OO */
    public static class OooO0OO {
        public final long OooO00o;
        public final long OooO0O0;

        public OooO0OO(long j, long j2) {
            this.OooO00o = j;
            this.OooO0O0 = j2;
        }

        public long OooO00o() {
            return this.OooO0O0;
        }

        public long OooO0O0() {
            return this.OooO00o;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.v6$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC5332OooO0Oo {
        public static final int OooO00o = 2;
        public static final int OooO0O0 = 4;

        int OooO00o() throws IOException;

        void OooO0O0(int i) throws IOException;

        long OooO0OO() throws IOException;

        long OooO0Oo();

        int readUnsignedShort() throws IOException;
    }

    public static OooO0OO OooO00o(InterfaceC5332OooO0Oo interfaceC5332OooO0Oo) throws IOException {
        long jOooO0OO;
        interfaceC5332OooO0Oo.OooO0O0(4);
        int unsignedShort = interfaceC5332OooO0Oo.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        interfaceC5332OooO0Oo.OooO0O0(6);
        int i = 0;
        while (true) {
            if (i >= unsignedShort) {
                jOooO0OO = -1;
                break;
            }
            int iOooO00o = interfaceC5332OooO0Oo.OooO00o();
            interfaceC5332OooO0Oo.OooO0O0(4);
            jOooO0OO = interfaceC5332OooO0Oo.OooO0OO();
            interfaceC5332OooO0Oo.OooO0O0(4);
            if (1835365473 == iOooO00o) {
                break;
            }
            i++;
        }
        if (jOooO0OO != -1) {
            interfaceC5332OooO0Oo.OooO0O0((int) (jOooO0OO - interfaceC5332OooO0Oo.OooO0Oo()));
            interfaceC5332OooO0Oo.OooO0O0(12);
            long jOooO0OO2 = interfaceC5332OooO0Oo.OooO0OO();
            for (int i2 = 0; i2 < jOooO0OO2; i2++) {
                int iOooO00o2 = interfaceC5332OooO0Oo.OooO00o();
                long jOooO0OO3 = interfaceC5332OooO0Oo.OooO0OO();
                long jOooO0OO4 = interfaceC5332OooO0Oo.OooO0OO();
                if (1164798569 == iOooO00o2 || 1701669481 == iOooO00o2) {
                    return new OooO0OO(jOooO0OO3 + jOooO0OO, jOooO0OO4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static C5266u6 OooO0O0(AssetManager assetManager, String str) throws IOException {
        InputStream inputStreamOpen = assetManager.open(str);
        try {
            C5266u6 c5266u6OooO0OO = OooO0OO(inputStreamOpen);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return c5266u6OooO0OO;
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static C5266u6 OooO0OO(InputStream inputStream) throws IOException {
        OooO0O0 oooO0O0 = new OooO0O0(inputStream);
        OooO0OO oooO0OOOooO00o = OooO00o(oooO0O0);
        oooO0O0.OooO0O0((int) (oooO0OOOooO00o.OooO0O0() - oooO0O0.OooO0Oo()));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate((int) oooO0OOOooO00o.OooO00o());
        int i = inputStream.read(byteBufferAllocate.array());
        if (i == oooO0OOOooO00o.OooO00o()) {
            return C5266u6.Oooo00O(byteBufferAllocate);
        }
        throw new IOException("Needed " + oooO0OOOooO00o.OooO00o() + " bytes, got " + i);
    }

    public static C5266u6 OooO0Oo(ByteBuffer byteBuffer) throws IOException {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) OooO00o(new OooO00o(byteBufferDuplicate)).OooO0O0());
        return C5266u6.Oooo00O(byteBufferDuplicate);
    }

    public static int OooO0o(short s) {
        return s & MD.OooOo0O;
    }

    public static long OooO0o0(int i) {
        return ((long) i) & 4294967295L;
    }
}
