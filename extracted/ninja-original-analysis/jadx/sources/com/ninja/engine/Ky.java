package com.ninja.engine;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nReadWrite.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,151:1\n52#1:152\n1#2:153\n1#2:156\n1313#3,2:154\n*S KotlinDebug\n*F\n+ 1 ReadWrite.kt\nkotlin/io/TextStreamsKt\n*L\n33#1:152\n33#1:153\n33#1:154,2\n*E\n"})
@InterfaceC4821oooOooO0(name = "TextStreamsKt")
public final class Ky {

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

    @InterfaceC1993ka
    public static final byte[] OooO(@InterfaceC1993ka URL url) throws IOException {
        C4897ooooo0.OooOOOo(url, "<this>");
        InputStream inputStreamOpenStream = url.openStream();
        try {
            C4897ooooo0.OooOOO0(inputStreamOpenStream);
            byte[] bArrOooOOOo = C2846o0Ooo00.OooOOOo(inputStreamOpenStream);
            C3078o0ooO0oo.OooO00o(inputStreamOpenStream, null);
            return bArrOooOOOo;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(inputStreamOpenStream, th);
                throw th2;
            }
        }
    }

    @InterfaceC4629ooOoO0
    public static final BufferedReader OooO00o(Reader reader, int i) {
        C4897ooooo0.OooOOOo(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    @InterfaceC4629ooOoO0
    public static final BufferedWriter OooO0O0(Writer writer, int i) {
        C4897ooooo0.OooOOOo(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    public static /* synthetic */ BufferedReader OooO0OO(Reader reader, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(reader, "<this>");
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, i);
    }

    public static /* synthetic */ BufferedWriter OooO0Oo(Writer writer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 8192;
        }
        C4897ooooo0.OooOOOo(writer, "<this>");
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer, i);
    }

    public static /* synthetic */ long OooO0o(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return OooO0o0(reader, writer, i);
    }

    public static final long OooO0o0(@InterfaceC1993ka Reader reader, @InterfaceC1993ka Writer writer, int i) throws IOException {
        C4897ooooo0.OooOOOo(reader, "<this>");
        C4897ooooo0.OooOOOo(writer, "out");
        char[] cArr = new char[i];
        int i2 = reader.read(cArr);
        long j = 0;
        while (i2 >= 0) {
            writer.write(cArr, 0, i2);
            j += (long) i2;
            i2 = reader.read(cArr);
        }
        return j;
    }

    public static final void OooO0oO(@InterfaceC1993ka Reader reader, @InterfaceC1993ka InterfaceC4234oo0OO00<? super String, C1736hE> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(reader, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            Iterator<String> it = OooO0oo(bufferedReader).iterator();
            while (it.hasNext()) {
                interfaceC4234oo0OO00.OooOoO(it.next());
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            C3078o0ooO0oo.OooO00o(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C3078o0ooO0oo.OooO00o(bufferedReader, th);
                throw th2;
            }
        }
    }

    @InterfaceC1993ka
    public static final InterfaceC1367bq<String> OooO0oo(@InterfaceC1993ka BufferedReader bufferedReader) {
        C4897ooooo0.OooOOOo(bufferedReader, "<this>");
        return C1775hq.OooO0o(new o0O0OOOO(bufferedReader));
    }

    @InterfaceC1993ka
    public static final List<String> OooOO0(@InterfaceC1993ka Reader reader) throws IOException {
        C4897ooooo0.OooOOOo(reader, "<this>");
        ArrayList arrayList = new ArrayList();
        OooO0oO(reader, new OooO00o(arrayList));
        return arrayList;
    }

    @InterfaceC1993ka
    public static final String OooOO0O(@InterfaceC1993ka Reader reader) {
        C4897ooooo0.OooOOOo(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        OooO0o(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        C4897ooooo0.OooOOOO(string, "toString(...)");
        return string;
    }

    @InterfaceC4629ooOoO0
    public static final String OooOO0o(URL url, Charset charset) {
        C4897ooooo0.OooOOOo(url, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new String(OooO(url), charset);
    }

    @InterfaceC4629ooOoO0
    public static final StringReader OooOOO(String str) {
        C4897ooooo0.OooOOOo(str, "<this>");
        return new StringReader(str);
    }

    public static /* synthetic */ String OooOOO0(URL url, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = C3019o0oOooO.OooO0O0;
        }
        C4897ooooo0.OooOOOo(url, "<this>");
        C4897ooooo0.OooOOOo(charset, "charset");
        return new String(OooO(url), charset);
    }

    public static final <T> T OooOOOO(@InterfaceC1993ka Reader reader, @InterfaceC1993ka InterfaceC4234oo0OO00<? super InterfaceC1367bq<String>, ? extends T> interfaceC4234oo0OO00) throws IOException {
        C4897ooooo0.OooOOOo(reader, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader, 8192);
        try {
            T tOooOoO = interfaceC4234oo0OO00.OooOoO(OooO0oo(bufferedReader));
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
}
