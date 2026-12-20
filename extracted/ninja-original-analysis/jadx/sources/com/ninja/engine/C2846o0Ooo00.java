package com.ninja.engine;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.o0Ooo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "ByteStreamsKt")
public final class C2846o0Ooo00 {

    /* JADX INFO: renamed from: com.ninja.engine.o0Ooo00$OooO00o */
    public static final class OooO00o extends AbstractC2843o0OoOooO {
        public int OooOOoo = -1;
        public boolean OooOo0;
        public boolean OooOo00;
        public final /* synthetic */ BufferedInputStream OooOo0O;

        public OooO00o(BufferedInputStream bufferedInputStream) {
            this.OooOo0O = bufferedInputStream;
        }

        public final void OooO(boolean z) {
            this.OooOo0 = z;
        }

        @Override // com.ninja.engine.AbstractC2843o0OoOooO
        public byte OooO0O0() throws IOException {
            OooO0oo();
            if (this.OooOo0) {
                throw new NoSuchElementException("Input stream is over.");
            }
            byte b = (byte) this.OooOOoo;
            this.OooOo00 = false;
            return b;
        }

        public final boolean OooO0OO() {
            return this.OooOo0;
        }

        public final int OooO0o0() {
            return this.OooOOoo;
        }

        public final boolean OooO0oO() {
            return this.OooOo00;
        }

        public final void OooO0oo() throws IOException {
            if (this.OooOo00 || this.OooOo0) {
                return;
            }
            int i = this.OooOo0O.read();
            this.OooOOoo = i;
            this.OooOo00 = true;
            this.OooOo0 = i == -1;
        }

        public final void OooOO0(int i) {
            this.OooOOoo = i;
        }

        public final void OooOO0O(boolean z) {
            this.OooOo00 = z;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            OooO0oo();
            return !this.OooOo0;
        }
    }

    @InterfaceC4629ooOoO0
    public static final ByteArrayInputStream OooO(String str, Charset charset) {
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedInputStream OooO00o(InputStream inputStream, int i) {
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedOutputStream OooO0O0(OutputStream outputStream, int i) {
        C4897ooooo0.OooOOOo(outputStream, "<this>");
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i);
    }

    public static /* synthetic */ BufferedInputStream OooO0OO(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream, i);
    }

    public static /* synthetic */ BufferedOutputStream OooO0Oo(OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(outputStream, "<this>");
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream, i);
    }

    public static /* synthetic */ BufferedReader OooO0o(InputStream inputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Reader inputStreamReader = new InputStreamReader(inputStream, charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedReader OooO0o0(InputStream inputStream, Charset charset) {
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Reader inputStreamReader = new InputStreamReader(inputStream, charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedWriter OooO0oO(OutputStream outputStream, Charset charset) {
        C4897ooooo0.OooOOOo(outputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Writer outputStreamWriter = new OutputStreamWriter(outputStream, charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
    }

    public static /* synthetic */ BufferedWriter OooO0oo(OutputStream outputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(outputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Writer outputStreamWriter = new OutputStreamWriter(outputStream, charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
    }

    public static /* synthetic */ ByteArrayInputStream OooOO0(String str, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(str, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        return new ByteArrayInputStream(bytes);
    }

    public static final long OooOO0O(@InterfaceC1993ka InputStream inputStream, @InterfaceC1993ka OutputStream outputStream, int i) throws IOException {
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        C4897ooooo0.OooOOOo(outputStream, "out");
        byte[] bArr = new byte[i];
        int i2 = inputStream.read(bArr);
        long j = 0;
        while (i2 >= 0) {
            outputStream.write(bArr, 0, i2);
            j += (long) i2;
            i2 = inputStream.read(bArr);
        }
        return j;
    }

    public static /* synthetic */ long OooOO0o(InputStream inputStream, OutputStream outputStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return OooOO0O(inputStream, outputStream, i);
    }

    @InterfaceC4629ooOoO0
    public static final ByteArrayInputStream OooOOO(byte[] bArr, int i, int i2) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return new ByteArrayInputStream(bArr, i, i2);
    }

    @InterfaceC4629ooOoO0
    public static final ByteArrayInputStream OooOOO0(byte[] bArr) {
        C4897ooooo0.OooOOOo(bArr, "<this>");
        return new ByteArrayInputStream(bArr);
    }

    @InterfaceC1993ka
    public static final AbstractC2843o0OoOooO OooOOOO(@InterfaceC1993ka BufferedInputStream bufferedInputStream) {
        C4897ooooo0.OooOOOo(bufferedInputStream, "<this>");
        return new OooO00o(bufferedInputStream);
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    public static final byte[] OooOOOo(@InterfaceC1993ka InputStream inputStream) {
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        OooOO0o(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C4897ooooo0.OooOOOO(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static /* synthetic */ byte[] OooOOo(InputStream inputStream, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        return OooOOo0(inputStream, i);
    }

    @InterfaceC3490oOO0O(errorSince = "1.5", warningSince = "1.3")
    @InterfaceC1993ka
    @InterfaceC3495oOO0O0o(message = "Use readBytes() overload without estimatedSize parameter", replaceWith = @InterfaceC0661Il(expression = "readBytes()", imports = {}))
    public static final byte[] OooOOo0(@InterfaceC1993ka InputStream inputStream, int i) {
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(i, inputStream.available()));
        OooOO0o(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C4897ooooo0.OooOOOO(byteArray, "toByteArray(...)");
        return byteArray;
    }

    @InterfaceC4629ooOoO0
    public static final InputStreamReader OooOOoo(InputStream inputStream, Charset charset) {
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new InputStreamReader(inputStream, charset);
    }

    @InterfaceC4629ooOoO0
    public static final OutputStreamWriter OooOo0(OutputStream outputStream, Charset charset) {
        C4897ooooo0.OooOOOo(outputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new OutputStreamWriter(outputStream, charset);
    }

    public static /* synthetic */ InputStreamReader OooOo00(InputStream inputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(inputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new InputStreamReader(inputStream, charset);
    }

    public static /* synthetic */ OutputStreamWriter OooOo0O(OutputStream outputStream, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(outputStream, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new OutputStreamWriter(outputStream, charset);
    }
}
