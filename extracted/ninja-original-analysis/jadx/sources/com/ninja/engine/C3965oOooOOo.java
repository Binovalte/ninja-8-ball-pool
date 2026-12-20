package com.ninja.engine;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oOooOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nFileReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileReadWrite.kt\nkotlin/io/FilesKt__FileReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,232:1\n1#2:233\n*E\n"})
public class C3965oOooOOo extends C3964oOooOOOo {

    /* JADX INFO: renamed from: com.ninja.engine.oOooOOo$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<String, C1736hE> {
        public final /* synthetic */ ArrayList<String> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(ArrayList<String> arrayList) {
            super(1);
            this.OooOo00 = arrayList;
        }

        public final void OooO0OO(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "it");
            this.OooOo00.add(str);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        public /* bridge */ /* synthetic */ C1736hE OooOoO(String str) {
            OooO0OO(str);
            return C1736hE.OooO00o;
        }
    }

    public static /* synthetic */ void OooO(File file, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        OooO0oo(file, str, charset);
    }

    public static final void OooO0oO(@InterfaceC1993ka File file, @InterfaceC1993ka byte[] bArr) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file, true);
        try {
            fileOutputStream.write(bArr);
            C1736hE c1736hE = C1736hE.OooO00o;
            C3078o0ooO0oo.OooO00o(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final void OooO0oo(@InterfaceC1993ka File file, @InterfaceC1993ka String str, @InterfaceC1993ka Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(str, "text");
        C4897ooooo0.OooOOOo(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        OooO0oO(file, bytes);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedReader OooOO0(File file, Charset charset, int i) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, i);
    }

    public static /* synthetic */ BufferedReader OooOO0O(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        return inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, i);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedWriter OooOO0o(File file, Charset charset, int i) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [byte[], java.lang.Object] */
    public static final void OooOOO(@InterfaceC1993ka File file, int i, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super byte[], ? super Integer, C1736hE> interfaceC4244oo0OO0oo) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        ?? r2 = new byte[C0555Ek.OooOo0(i, 512)];
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i2 = fileInputStream.read(r2);
                if (i2 <= 0) {
                    C1736hE c1736hE = C1736hE.OooO00o;
                    C3078o0ooO0oo.OooO00o(fileInputStream, null);
                    return;
                }
                interfaceC4244oo0OO0oo.Ooooo00(r2, Integer.valueOf(i2));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    C3078o0ooO0oo.OooO00o(fileInputStream, th);
                    throw th2;
                }
            }
        }
    }

    public static /* synthetic */ BufferedWriter OooOOO0(File file, Charset charset, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, i);
    }

    public static final void OooOOOO(@InterfaceC1993ka File file, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super byte[], ? super Integer, C1736hE> interfaceC4244oo0OO0oo) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "action");
        OooOOO(file, 4096, interfaceC4244oo0OO0oo);
    }

    public static final void OooOOOo(@InterfaceC1993ka File file, @InterfaceC1993ka Charset charset, @InterfaceC1993ka InterfaceC4234oo0OO00<? super String, C1736hE> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Ky.OooO0oO(new BufferedReader(new InputStreamReader(new FileInputStream(file), charset)), interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final FileInputStream OooOOo(File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        return new FileInputStream(file);
    }

    public static /* synthetic */ void OooOOo0(File file, Charset charset, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        OooOOOo(file, charset, interfaceC4234oo0OO00);
    }

    @InterfaceC4629ooOoO0
    public static final FileOutputStream OooOOoo(File file) {
        C4897ooooo0.OooOOOo(file, "<this>");
        return new FileOutputStream(file);
    }

    public static /* synthetic */ List OooOo(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        return OooOo0o(file, charset);
    }

    public static /* synthetic */ PrintWriter OooOo0(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return new PrintWriter(outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192));
    }

    @InterfaceC4629ooOoO0
    public static final PrintWriter OooOo00(File file, Charset charset) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), charset);
        return new PrintWriter(outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192));
    }

    @InterfaceC1993ka
    public static final byte[] OooOo0O(@InterfaceC1993ka File file) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                throw new OutOfMemoryError("File " + file + " is too big (" + length + " bytes) to fit in memory.");
            }
            int i = (int) length;
            byte[] bArrO0ooOOo = new byte[i];
            int i2 = i;
            int i3 = 0;
            while (i2 > 0) {
                int i4 = fileInputStream.read(bArrO0ooOOo, i3, i2);
                if (i4 < 0) {
                    break;
                }
                i2 -= i4;
                i3 += i4;
            }
            if (i2 > 0) {
                bArrO0ooOOo = Arrays.copyOf(bArrO0ooOOo, i3);
                C4897ooooo0.OooOOOO(bArrO0ooOOo, "copyOf(...)");
            } else {
                int i5 = fileInputStream.read();
                if (i5 != -1) {
                    C3884oOoOoOO c3884oOoOoOO = new C3884oOoOoOO(8193);
                    c3884oOoOoOO.write(i5);
                    C2846o0Ooo00.OooOO0o(fileInputStream, c3884oOoOoOO, 0, 2, null);
                    int size = c3884oOoOoOO.size() + i;
                    if (size < 0) {
                        throw new OutOfMemoryError("File " + file + " is too big to fit in memory.");
                    }
                    byte[] bArrOooO00o = c3884oOoOoOO.OooO00o();
                    byte[] bArrCopyOf = Arrays.copyOf(bArrO0ooOOo, size);
                    C4897ooooo0.OooOOOO(bArrCopyOf, "copyOf(...)");
                    bArrO0ooOOo = C2602o0O000o0.o0ooOOo(bArrOooO00o, bArrCopyOf, i, 0, c3884oOoOoOO.size());
                }
            }
            C3078o0ooO0oo.OooO00o(fileInputStream, null);
            return bArrO0ooOOo;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(fileInputStream, th);
                throw th2;
            }
        }
    }

    @InterfaceC1993ka
    public static final List<String> OooOo0o(@InterfaceC1993ka File file, @InterfaceC1993ka Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        ArrayList arrayList = new ArrayList();
        OooOOOo(file, charset, new OooO00o(arrayList));
        return arrayList;
    }

    public static /* synthetic */ String OooOoO(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        return OooOoO0(file, charset);
    }

    @InterfaceC1993ka
    public static final String OooOoO0(@InterfaceC1993ka File file, @InterfaceC1993ka Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strOooOO0O = Ky.OooOO0O(inputStreamReader);
            C3078o0ooO0oo.OooO00o(inputStreamReader, null);
            return strOooOO0O;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(inputStreamReader, th);
                throw th2;
            }
        }
    }

    @InterfaceC4629ooOoO0
    public static final InputStreamReader OooOoOO(File file, Charset charset) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    public static final <T> T OooOoo(@InterfaceC1993ka File file, @InterfaceC1993ka Charset charset, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1367bq<String>, ? extends T> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            T tOooOoO = interfaceC4234oo0OO00.OooOoO(Ky.OooO0oo(bufferedReader));
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(bufferedReader, null);
            } else {
                bufferedReader.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return tOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(bufferedReader, th);
                } else {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    public static /* synthetic */ InputStreamReader OooOoo0(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new InputStreamReader(new FileInputStream(file), charset);
    }

    public static /* synthetic */ Object OooOooO(File file, Charset charset, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            Object objOooOoO = interfaceC4234oo0OO00.OooOoO(Ky.OooO0oo(bufferedReader));
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(bufferedReader, null);
            } else {
                bufferedReader.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return objOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(bufferedReader, th);
                } else {
                    try {
                        bufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    public static final void OooOooo(@InterfaceC1993ka File file, @InterfaceC1993ka byte[] bArr) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(bArr, "array");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            C1736hE c1736hE = C1736hE.OooO00o;
            C3078o0ooO0oo.OooO00o(fileOutputStream, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ OutputStreamWriter Oooo0(File file, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }

    public static final void Oooo000(@InterfaceC1993ka File file, @InterfaceC1993ka String str, @InterfaceC1993ka Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(str, "text");
        C4897ooooo0.OooOOOo(charset, "charset");
        byte[] bytes = str.getBytes(charset);
        C4897ooooo0.OooOOOO(bytes, "getBytes(...)");
        OooOooo(file, bytes);
    }

    public static /* synthetic */ void Oooo00O(File file, String str, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        Oooo000(file, str, charset);
    }

    @InterfaceC4629ooOoO0
    public static final OutputStreamWriter Oooo00o(File file, Charset charset) {
        C4897ooooo0.OooOOOo(file, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new OutputStreamWriter(new FileOutputStream(file), charset);
    }
}
