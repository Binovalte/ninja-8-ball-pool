package com.ninja.engine;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.ninja.engine.o0OoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2832o0OoOo {
    public static final int OooO00o = 16384;
    public static final AtomicReference<byte[]> OooO0O0 = new AtomicReference<>();

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo$OooO00o */
    public static class OooO00o extends InputStream {
        public static final int OooOo0 = -1;

        @InterfaceC1485da
        public final ByteBuffer OooOOoo;
        public int OooOo00 = -1;

        public OooO00o(@InterfaceC1485da ByteBuffer byteBuffer) {
            this.OooOOoo = byteBuffer;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.OooOOoo.remaining();
        }

        @Override // java.io.InputStream
        public synchronized void mark(int i) {
            this.OooOo00 = this.OooOOoo.position();
        }

        @Override // java.io.InputStream
        public boolean markSupported() {
            return true;
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.OooOOoo.hasRemaining()) {
                return this.OooOOoo.get() & 255;
            }
            return -1;
        }

        @Override // java.io.InputStream
        public synchronized void reset() throws IOException {
            int i = this.OooOo00;
            if (i == -1) {
                throw new IOException("Cannot reset to unset mark position");
            }
            this.OooOOoo.position(i);
        }

        @Override // java.io.InputStream
        public long skip(long j) {
            if (!this.OooOOoo.hasRemaining()) {
                return -1L;
            }
            long jMin = Math.min(j, available());
            ByteBuffer byteBuffer = this.OooOOoo;
            byteBuffer.position((int) (((long) byteBuffer.position()) + jMin));
            return jMin;
        }

        @Override // java.io.InputStream
        public int read(@InterfaceC1485da byte[] bArr, int i, int i2) {
            if (!this.OooOOoo.hasRemaining()) {
                return -1;
            }
            int iMin = Math.min(i2, available());
            this.OooOOoo.get(bArr, i, iMin);
            return iMin;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OoOo$OooO0O0 */
    public static final class OooO0O0 {
        public final int OooO00o;
        public final int OooO0O0;
        public final byte[] OooO0OO;

        public OooO0O0(@InterfaceC1485da byte[] bArr, int i, int i2) {
            this.OooO0OO = bArr;
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }
    }

    @InterfaceC1485da
    public static ByteBuffer OooO00o(@InterfaceC1485da File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        FileChannel channel = null;
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new IOException("File too large to map into memory");
            }
            if (length == 0) {
                throw new IOException("File unsuitable for memory mapping");
            }
            randomAccessFile = new RandomAccessFile(file, "r");
            try {
                channel = randomAccessFile.getChannel();
                MappedByteBuffer mappedByteBufferLoad = channel.map(FileChannel.MapMode.READ_ONLY, 0L, length).load();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
                return mappedByteBufferLoad;
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    @InterfaceC1485da
    public static ByteBuffer OooO0O0(@InterfaceC1485da InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        byte[] andSet = OooO0O0.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (true) {
            int i = inputStream.read(andSet);
            if (i < 0) {
                OooO0O0.set(andSet);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                return OooO0Oo(ByteBuffer.allocateDirect(byteArray.length).put(byteArray));
            }
            byteArrayOutputStream.write(andSet, 0, i);
        }
    }

    @InterfaceC0711Ka
    public static OooO0O0 OooO0OO(@InterfaceC1485da ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly() || !byteBuffer.hasArray()) {
            return null;
        }
        return new OooO0O0(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
    }

    public static ByteBuffer OooO0Oo(ByteBuffer byteBuffer) {
        return (ByteBuffer) byteBuffer.position(0);
    }

    public static void OooO0o(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        OooO0Oo(byteBuffer);
        FileChannel channel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                channel = randomAccessFile.getChannel();
                channel.write(byteBuffer);
                channel.force(false);
                channel.close();
                randomAccessFile.close();
                try {
                    channel.close();
                } catch (IOException unused) {
                }
                try {
                    randomAccessFile.close();
                } catch (IOException unused2) {
                }
            } catch (Throwable th) {
                th = th;
                if (channel != null) {
                    try {
                        channel.close();
                    } catch (IOException unused3) {
                    }
                }
                if (randomAccessFile == null) {
                    throw th;
                }
                try {
                    randomAccessFile.close();
                    throw th;
                } catch (IOException unused4) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = null;
        }
    }

    @InterfaceC1485da
    public static byte[] OooO0o0(@InterfaceC1485da ByteBuffer byteBuffer) {
        OooO0O0 oooO0O0OooO0OO = OooO0OO(byteBuffer);
        if (oooO0O0OooO0OO != null && oooO0O0OooO0OO.OooO00o == 0 && oooO0O0OooO0OO.OooO0O0 == oooO0O0OooO0OO.OooO0OO.length) {
            return byteBuffer.array();
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        byte[] bArr = new byte[byteBufferAsReadOnlyBuffer.limit()];
        OooO0Oo(byteBufferAsReadOnlyBuffer);
        byteBufferAsReadOnlyBuffer.get(bArr);
        return bArr;
    }

    @InterfaceC1485da
    public static InputStream OooO0oO(@InterfaceC1485da ByteBuffer byteBuffer) {
        return new OooO00o(byteBuffer);
    }

    public static void OooO0oo(@InterfaceC1485da ByteBuffer byteBuffer, @InterfaceC1485da OutputStream outputStream) throws IOException {
        OooO0O0 oooO0O0OooO0OO = OooO0OO(byteBuffer);
        if (oooO0O0OooO0OO != null) {
            byte[] bArr = oooO0O0OooO0OO.OooO0OO;
            int i = oooO0O0OooO0OO.OooO00o;
            outputStream.write(bArr, i, oooO0O0OooO0OO.OooO0O0 + i);
            return;
        }
        byte[] andSet = OooO0O0.getAndSet(null);
        if (andSet == null) {
            andSet = new byte[16384];
        }
        while (byteBuffer.remaining() > 0) {
            int iMin = Math.min(byteBuffer.remaining(), andSet.length);
            byteBuffer.get(andSet, 0, iMin);
            outputStream.write(andSet, 0, iMin);
        }
        OooO0O0.set(andSet);
    }
}
