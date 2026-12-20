package com.ninja.engine;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nPathReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,326:1\n1#2:327\n1#2:329\n52#3:328\n1313#4,2:330\n*S KotlinDebug\n*F\n+ 1 PathReadWrite.kt\nkotlin/io/path/PathsKt__PathReadWriteKt\n*L\n202#1:329\n202#1:328\n202#1:330,2\n*E\n"})
public class C5175se {
    public static /* synthetic */ BufferedReader OooO(Path path, Charset charset, int i, OpenOption[] openOptionArr, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final void OooO00o(Path path, byte[] bArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(bArr, "array");
        Files.write(path, bArr, StandardOpenOption.APPEND);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OooO0O0(Path path, InterfaceC1367bq<? extends CharSequence> interfaceC1367bq, Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        Path pathWrite = Files.write(path, C1911jq.Oooo0oO(interfaceC1367bq), charset, StandardOpenOption.APPEND);
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OooO0OO(Path path, Iterable<? extends CharSequence> iterable, Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(iterable, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        Path pathWrite = Files.write(path, iterable, charset, StandardOpenOption.APPEND);
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    public static /* synthetic */ Path OooO0Oo(Path path, InterfaceC1367bq interfaceC1367bq, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        Path pathWrite = Files.write(path, C1911jq.Oooo0oO(interfaceC1367bq), charset, StandardOpenOption.APPEND);
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final void OooO0o(@InterfaceC1993ka Path path, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "text");
        C4897ooooo0.OooOOOo(charset, "charset");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, StandardOpenOption.APPEND);
        C4897ooooo0.OooOOOO(outputStreamNewOutputStream, "newOutputStream(...)");
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStreamNewOutputStream, charset);
        try {
            outputStreamWriter.append(charSequence);
            C3078o0ooO0oo.OooO00o(outputStreamWriter, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(outputStreamWriter, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ Path OooO0o0(Path path, Iterable iterable, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(iterable, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        Path pathWrite = Files.write(path, iterable, charset, StandardOpenOption.APPEND);
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    public static /* synthetic */ void OooO0oO(Path path, CharSequence charSequence, Charset charset, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        OooO0o(path, charSequence, charset);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final BufferedReader OooO0oo(Path path, Charset charset, int i, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new BufferedReader(new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final BufferedWriter OooOO0(Path path, Charset charset, int i, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    public static /* synthetic */ BufferedWriter OooOO0O(Path path, Charset charset, int i, OpenOption[] openOptionArr, int i2, Object obj) throws IOException {
        if ((i2 & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new BufferedWriter(new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset), i);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final void OooOO0o(Path path, Charset charset, InterfaceC4234oo0OO00<? super String, C1736hE> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        C4897ooooo0.OooOOOO(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator<String> it = Ky.OooO0oo(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, null);
            } else {
                bufferedReaderNewBufferedReader.close();
            }
            C4631ooOoO000.OooO0OO(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, th);
                } else {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final InputStream OooOOO(Path path, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        InputStream inputStreamNewInputStream = Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(inputStreamNewInputStream, "newInputStream(...)");
        return inputStreamNewInputStream;
    }

    public static /* synthetic */ void OooOOO0(Path path, Charset charset, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        C4897ooooo0.OooOOOO(bufferedReaderNewBufferedReader, "newBufferedReader(...)");
        try {
            Iterator<String> it = Ky.OooO0oo(bufferedReaderNewBufferedReader).iterator();
            while (it.hasNext()) {
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, null);
            } else {
                bufferedReaderNewBufferedReader.close();
            }
            C4631ooOoO000.OooO0OO(1);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, th);
                } else {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final OutputStream OooOOOO(Path path, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(outputStreamNewOutputStream, "newOutputStream(...)");
        return outputStreamNewOutputStream;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final byte[] OooOOOo(Path path) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        byte[] allBytes = Files.readAllBytes(path);
        C4897ooooo0.OooOOOO(allBytes, "readAllBytes(...)");
        return allBytes;
    }

    public static /* synthetic */ List OooOOo(Path path, Charset charset, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        List allLines = Files.readAllLines(path, charset);
        C4897ooooo0.OooOOOO(allLines, "readAllLines(...)");
        return allLines;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final List<String> OooOOo0(Path path, Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        List<String> allLines = Files.readAllLines(path, charset);
        C4897ooooo0.OooOOOO(allLines, "readAllLines(...)");
        return allLines;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1993ka
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final String OooOOoo(@InterfaceC1993ka Path path, @InterfaceC1993ka Charset charset) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        InputStreamReader inputStreamReader = new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(new OpenOption[0], 0)), charset);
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

    public static /* synthetic */ Object OooOo(Path path, Charset charset, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            C4897ooooo0.OooOOO0(bufferedReaderNewBufferedReader);
            Object objOooOoO = interfaceC4234oo0OO00.OooOoO(Ky.OooO0oo(bufferedReaderNewBufferedReader));
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, null);
            } else if (bufferedReaderNewBufferedReader != null) {
                bufferedReaderNewBufferedReader.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return objOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, th);
                } else if (bufferedReaderNewBufferedReader != null) {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final InputStreamReader OooOo0(Path path, Charset charset, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    public static /* synthetic */ String OooOo00(Path path, Charset charset, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        return OooOOoo(path, charset);
    }

    public static /* synthetic */ InputStreamReader OooOo0O(Path path, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new InputStreamReader(Files.newInputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final <T> T OooOo0o(Path path, Charset charset, InterfaceC4234oo0OO00<? super InterfaceC1367bq<String>, ? extends T> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        BufferedReader bufferedReaderNewBufferedReader = Files.newBufferedReader(path, charset);
        try {
            C4897ooooo0.OooOOO0(bufferedReaderNewBufferedReader);
            T tOooOoO = interfaceC4234oo0OO00.OooOoO(Ky.OooO0oo(bufferedReaderNewBufferedReader));
            C4631ooOoO000.OooO0Oo(1);
            if (C1759hg.OooO00o(1, 1, 0)) {
                C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, null);
            } else if (bufferedReaderNewBufferedReader != null) {
                bufferedReaderNewBufferedReader.close();
            }
            C4631ooOoO000.OooO0OO(1);
            return tOooOoO;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C4631ooOoO000.OooO0Oo(1);
                if (C1759hg.OooO00o(1, 1, 0)) {
                    C3078o0ooO0oo.OooO00o(bufferedReaderNewBufferedReader, th);
                } else if (bufferedReaderNewBufferedReader != null) {
                    try {
                        bufferedReaderNewBufferedReader.close();
                    } catch (Throwable unused) {
                    }
                }
                C4631ooOoO000.OooO0OO(1);
                throw th2;
            }
        }
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OooOoO(Path path, InterfaceC1367bq<? extends CharSequence> interfaceC1367bq, Charset charset, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        Path pathWrite = Files.write(path, C1911jq.Oooo0oO(interfaceC1367bq), charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final void OooOoO0(Path path, byte[] bArr, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(bArr, "array");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        Files.write(path, bArr, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final Path OooOoOO(Path path, Iterable<? extends CharSequence> iterable, Charset charset, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(iterable, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        Path pathWrite = Files.write(path, iterable, charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    public static /* synthetic */ Path OooOoo(Path path, Iterable iterable, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(iterable, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        Path pathWrite = Files.write(path, iterable, charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    public static /* synthetic */ Path OooOoo0(Path path, InterfaceC1367bq interfaceC1367bq, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(interfaceC1367bq, "lines");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        Path pathWrite = Files.write(path, C1911jq.Oooo0oO(interfaceC1367bq), charset, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(pathWrite, "write(...)");
        return pathWrite;
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    public static final void OooOooO(@InterfaceC1993ka Path path, @InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka Charset charset, @InterfaceC1993ka OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charSequence, "text");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length));
        C4897ooooo0.OooOOOO(outputStreamNewOutputStream, "newOutputStream(...)");
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStreamNewOutputStream, charset);
        try {
            outputStreamWriter.append(charSequence);
            C3078o0ooO0oo.OooO00o(outputStreamWriter, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(outputStreamWriter, th);
                throw th2;
            }
        }
    }

    public static /* synthetic */ void OooOooo(Path path, CharSequence charSequence, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 2) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        OooOooO(path, charSequence, charset, openOptionArr);
    }

    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC3878oOoOo0oo.class})
    @InterfaceC4629ooOoO0
    public static final OutputStreamWriter Oooo000(Path path, Charset charset, OpenOption... openOptionArr) throws IOException {
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }

    public static /* synthetic */ OutputStreamWriter Oooo00O(Path path, Charset charset, OpenOption[] openOptionArr, int i, Object obj) throws IOException {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(path, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        C4897ooooo0.OooOOOo(openOptionArr, "options");
        return new OutputStreamWriter(Files.newOutputStream(path, (OpenOption[]) Arrays.copyOf(openOptionArr, openOptionArr.length)), charset);
    }
}
