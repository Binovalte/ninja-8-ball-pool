package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: renamed from: com.ninja.engine.oooOoOOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4811oooOoOOo implements Closeable, Flushable {
    public static final String[] OooOoo;
    public static final String[] OooOoo0 = new String[128];
    public final Writer OooOOoo;
    public boolean OooOo;
    public String OooOo0O;
    public String OooOo0o;
    public String OooOoO;
    public boolean OooOoO0;
    public boolean OooOoOO;
    public int[] OooOo00 = new int[32];
    public int OooOo0 = 0;

    static {
        for (int i = 0; i <= 31; i++) {
            OooOoo0[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = OooOoo0;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        String[] strArr2 = (String[]) strArr.clone();
        OooOoo = strArr2;
        strArr2[60] = "\\u003c";
        strArr2[62] = "\\u003e";
        strArr2[38] = "\\u0026";
        strArr2[61] = "\\u003d";
        strArr2[39] = "\\u0027";
    }

    public C4811oooOoOOo(Writer writer) {
        Oooo0OO(6);
        this.OooOo0o = ":";
        this.OooOoOO = true;
        if (writer == null) {
            throw new NullPointerException("out == null");
        }
        this.OooOOoo = writer;
    }

    public final void OooO00o() throws IOException {
        int iOooo0O0 = Oooo0O0();
        if (iOooo0O0 == 5) {
            this.OooOOoo.write(44);
        } else if (iOooo0O0 != 3) {
            throw new IllegalStateException("Nesting problem.");
        }
        OooOoO0();
        OoooO0O(4);
    }

    public final void OooO0O0() throws IOException {
        int iOooo0O0 = Oooo0O0();
        if (iOooo0O0 == 1) {
            OoooO0O(2);
        } else {
            if (iOooo0O0 != 2) {
                if (iOooo0O0 == 4) {
                    this.OooOOoo.append((CharSequence) this.OooOo0o);
                    OoooO0O(5);
                    return;
                }
                if (iOooo0O0 != 6) {
                    if (iOooo0O0 != 7) {
                        throw new IllegalStateException("Nesting problem.");
                    }
                    if (!this.OooOo) {
                        throw new IllegalStateException("JSON must have only one top-level value.");
                    }
                }
                OoooO0O(7);
                return;
            }
            this.OooOOoo.append(',');
        }
        OooOoO0();
    }

    public C4811oooOoOOo OooO0OO() throws IOException {
        o00oO0o();
        return OooOoo0(1, "[");
    }

    public C4811oooOoOOo OooO0Oo() throws IOException {
        o00oO0o();
        return OooOoo0(3, "{");
    }

    public final C4811oooOoOOo OooO0o0(int i, int i2, String str) throws IOException {
        int iOooo0O0 = Oooo0O0();
        if (iOooo0O0 != i2 && iOooo0O0 != i) {
            throw new IllegalStateException("Nesting problem.");
        }
        if (this.OooOoO != null) {
            throw new IllegalStateException("Dangling name: " + this.OooOoO);
        }
        this.OooOo0--;
        if (iOooo0O0 == i2) {
            OooOoO0();
        }
        this.OooOOoo.write(str);
        return this;
    }

    public C4811oooOoOOo OooO0oo() throws IOException {
        return OooO0o0(1, 2, "]");
    }

    public C4811oooOoOOo OooOO0() throws IOException {
        return OooO0o0(3, 5, "}");
    }

    public final boolean OooOO0O() {
        return this.OooOoOO;
    }

    public final boolean OooOO0o() {
        return this.OooOoO0;
    }

    public boolean OooOOO0() {
        return this.OooOo;
    }

    public C4811oooOoOOo OooOOo(String str) throws IOException {
        if (str == null) {
            return OooOoOO();
        }
        o00oO0o();
        OooO0O0();
        this.OooOOoo.append((CharSequence) str);
        return this;
    }

    public C4811oooOoOOo OooOOoo(String str) throws IOException {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        if (this.OooOoO != null) {
            throw new IllegalStateException();
        }
        if (this.OooOo0 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.OooOoO = str;
        return this;
    }

    public final void OooOoO0() throws IOException {
        if (this.OooOo0O == null) {
            return;
        }
        this.OooOOoo.write(ShellUtils.COMMAND_LINE_END);
        int i = this.OooOo0;
        for (int i2 = 1; i2 < i; i2++) {
            this.OooOOoo.write(this.OooOo0O);
        }
    }

    public C4811oooOoOOo OooOoOO() throws IOException {
        if (this.OooOoO != null) {
            if (!this.OooOoOO) {
                this.OooOoO = null;
                return this;
            }
            o00oO0o();
        }
        OooO0O0();
        this.OooOOoo.write("null");
        return this;
    }

    public final C4811oooOoOOo OooOoo0(int i, String str) throws IOException {
        OooO0O0();
        Oooo0OO(i);
        this.OooOOoo.write(str);
        return this;
    }

    public final int Oooo0O0() {
        int i = this.OooOo0;
        if (i != 0) {
            return this.OooOo00[i - 1];
        }
        throw new IllegalStateException("JsonWriter is closed.");
    }

    public final void Oooo0OO(int i) {
        int i2 = this.OooOo0;
        int[] iArr = this.OooOo00;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.OooOo00 = iArr2;
        }
        int[] iArr3 = this.OooOo00;
        int i3 = this.OooOo0;
        this.OooOo0 = i3 + 1;
        iArr3[i3] = i;
    }

    public final void OoooO0O(int i) {
        this.OooOo00[this.OooOo0 - 1] = i;
    }

    public final void OoooOO0(boolean z) {
        this.OooOoO0 = z;
    }

    public final void OoooOOO(boolean z) {
        this.OooOo = z;
    }

    public final void OoooOo0(boolean z) {
        this.OooOoOO = z;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0034  */
    public final void Ooooo0o(String str) throws IOException {
        String str2;
        String[] strArr = this.OooOoO0 ? OooOoo : OooOoo0;
        this.OooOOoo.write("\"");
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        this.OooOOoo.write(str, i, i2 - i);
                    }
                    this.OooOOoo.write(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    this.OooOOoo.write(str, i, i2 - i);
                }
                this.OooOOoo.write(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            this.OooOOoo.write(str, i, length - i);
        }
        this.OooOOoo.write("\"");
    }

    public C4811oooOoOOo OooooOo(double d) throws IOException {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        o00oO0o();
        OooO0O0();
        this.OooOOoo.append((CharSequence) Double.toString(d));
        return this;
    }

    public C4811oooOoOOo Oooooo(long j) throws IOException {
        o00oO0o();
        OooO0O0();
        this.OooOOoo.write(Long.toString(j));
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.OooOOoo.close();
        int i = this.OooOo0;
        if (i > 1 || (i == 1 && this.OooOo00[i - 1] != 7)) {
            throw new IOException("Incomplete document");
        }
        this.OooOo0 = 0;
    }

    public void flush() throws IOException {
        if (this.OooOo0 == 0) {
            throw new IllegalStateException("JsonWriter is closed.");
        }
        this.OooOOoo.flush();
    }

    public final void o000oOoO(String str) {
        String str2;
        if (str.length() == 0) {
            this.OooOo0O = null;
            str2 = ":";
        } else {
            this.OooOo0O = str;
            str2 = ": ";
        }
        this.OooOo0o = str2;
    }

    public C4811oooOoOOo o00Oo0(Boolean bool) throws IOException {
        if (bool == null) {
            return OooOoOO();
        }
        o00oO0o();
        OooO0O0();
        this.OooOOoo.write(bool.booleanValue() ? "true" : "false");
        return this;
    }

    public C4811oooOoOOo o00o0O(Number number) throws IOException {
        if (number == null) {
            return OooOoOO();
        }
        o00oO0o();
        String string = number.toString();
        if (this.OooOo || !(string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            OooO0O0();
            this.OooOOoo.append((CharSequence) string);
            return this;
        }
        throw new IllegalArgumentException("Numeric values must be finite, but was " + number);
    }

    public final void o00oO0o() throws IOException {
        if (this.OooOoO != null) {
            OooO00o();
            Ooooo0o(this.OooOoO);
            this.OooOoO = null;
        }
    }

    public C4811oooOoOOo o00ooo(String str) throws IOException {
        if (str == null) {
            return OooOoOO();
        }
        o00oO0o();
        OooO0O0();
        Ooooo0o(str);
        return this;
    }

    public C4811oooOoOOo oo000o(boolean z) throws IOException {
        o00oO0o();
        OooO0O0();
        this.OooOOoo.write(z ? "true" : "false");
        return this;
    }
}
