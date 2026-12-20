package com.ninja.engine;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.ninja.engine.dA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1460dA {
    public final C4611ooOo00oO OooO00o;
    public final C3423oO0oOooO OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.dA$OooO0O0 */
    public static class OooO0O0 {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO = 0;
        public TimeZone OooO0Oo = TimeZone.getTimeZone("UTC");
        public boolean OooO0o0 = false;

        public C1460dA OooO00o() {
            return new C1460dA(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0);
        }

        public OooO0O0 OooO0O0(int i) {
            this.OooO0O0 = i;
            return this;
        }

        public OooO0O0 OooO0OO(int i) {
            this.OooO00o = i;
            return this;
        }

        public OooO0O0 OooO0Oo(int i) {
            this.OooO0OO = i;
            return this;
        }

        public OooO0O0 OooO0o(TimeZone timeZone) {
            this.OooO0Oo = timeZone;
            return this;
        }

        public OooO0O0 OooO0o0() {
            this.OooO0o0 = true;
            return this;
        }
    }

    public C1460dA() {
        this(0, 0, 0, TimeZone.getTimeZone("UTC"), false);
    }

    public String OooO00o(Object obj) {
        try {
            StringWriter stringWriter = new StringWriter();
            OooO0Oo(obj, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void OooO0O0(Object obj, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            OooO0OO(obj, fileOutputStream);
        } finally {
            fileOutputStream.close();
        }
    }

    public void OooO0OO(Object obj, OutputStream outputStream) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, InterfaceC4889ooooOoO.OooO00o);
        OooO0Oo(obj, outputStreamWriter);
        outputStreamWriter.flush();
    }

    public void OooO0Oo(Object obj, Writer writer) throws IOException {
        DF dfOooO00o = EF.OooO00o.OooO00o(obj);
        if (dfOooO00o == G0.OooO00o || dfOooO00o == C5292ub.OooO00o) {
            dfOooO00o.OooO00o(obj, new C2046lK(this.OooO00o, this.OooO0O0, writer));
            return;
        }
        throw new IllegalArgumentException("An object of class " + obj.getClass().getSimpleName() + " cannot produce valid TOML. Please pass in a Map or a custom type.");
    }

    public C1460dA(int i, int i2, int i3, TimeZone timeZone, boolean z) {
        this.OooO00o = new C4611ooOo00oO(i, i2, i3);
        this.OooO0O0 = new C3423oO0oOooO(timeZone, z);
    }
}
