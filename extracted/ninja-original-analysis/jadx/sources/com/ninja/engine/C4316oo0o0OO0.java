package com.ninja.engine;

import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0o0OO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4316oo0o0OO0 extends Exception {
    public static final StackTraceElement[] OooOoO = new StackTraceElement[0];
    public static final long OooOoO0 = 1;
    public final List<Throwable> OooOOoo;

    @InterfaceC0711Ka
    public Exception OooOo;
    public EnumC3413oO0oOo OooOo0;
    public InterfaceC4889ooooOoO OooOo00;
    public Class<?> OooOo0O;
    public String OooOo0o;

    /* JADX INFO: renamed from: com.ninja.engine.oo0o0OO0$OooO00o */
    public static final class OooO00o implements Appendable {
        public static final String OooOo0 = "";
        public static final String OooOo0O = "  ";
        public final Appendable OooOOoo;
        public boolean OooOo00 = true;

        public OooO00o(Appendable appendable) {
            this.OooOOoo = appendable;
        }

        @InterfaceC1485da
        public final CharSequence OooO00o(@InterfaceC0711Ka CharSequence charSequence) {
            return charSequence == null ? "" : charSequence;
        }

        @Override // java.lang.Appendable
        public Appendable append(char c) throws IOException {
            if (this.OooOo00) {
                this.OooOo00 = false;
                this.OooOOoo.append(OooOo0O);
            }
            this.OooOo00 = c == '\n';
            this.OooOOoo.append(c);
            return this;
        }

        @Override // java.lang.Appendable
        public Appendable append(@InterfaceC0711Ka CharSequence charSequence) throws IOException {
            CharSequence charSequenceOooO00o = OooO00o(charSequence);
            return append(charSequenceOooO00o, 0, charSequenceOooO00o.length());
        }

        @Override // java.lang.Appendable
        public Appendable append(@InterfaceC0711Ka CharSequence charSequence, int i, int i2) throws IOException {
            CharSequence charSequenceOooO00o = OooO00o(charSequence);
            boolean z = false;
            if (this.OooOo00) {
                this.OooOo00 = false;
                this.OooOOoo.append(OooOo0O);
            }
            if (charSequenceOooO00o.length() > 0 && charSequenceOooO00o.charAt(i2 - 1) == '\n') {
                z = true;
            }
            this.OooOo00 = z;
            this.OooOOoo.append(charSequenceOooO00o, i, i2);
            return this;
        }
    }

    public C4316oo0o0OO0(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    public static void OooO0O0(List<Throwable> list, Appendable appendable) {
        try {
            OooO0OO(list, appendable);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void OooO0OO(List<Throwable> list, Appendable appendable) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            appendable.append("Cause (").append(String.valueOf(i2)).append(" of ").append(String.valueOf(size)).append("): ");
            Throwable th = list.get(i);
            if (th instanceof C4316oo0o0OO0) {
                ((C4316oo0o0OO0) th).OooO(appendable);
            } else {
                OooO0Oo(th, appendable);
            }
            i = i2;
        }
    }

    public static void OooO0Oo(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public final void OooO(Appendable appendable) {
        OooO0Oo(this, appendable);
        OooO0O0(OooO0o0(), new OooO00o(appendable));
    }

    public final void OooO00o(Throwable th, List<Throwable> list) {
        if (!(th instanceof C4316oo0o0OO0)) {
            list.add(th);
            return;
        }
        Iterator<Throwable> it = ((C4316oo0o0OO0) th).OooO0o0().iterator();
        while (it.hasNext()) {
            OooO00o(it.next(), list);
        }
    }

    @InterfaceC0711Ka
    public Exception OooO0o() {
        return this.OooOo;
    }

    public List<Throwable> OooO0o0() {
        return this.OooOOoo;
    }

    public List<Throwable> OooO0oO() {
        ArrayList arrayList = new ArrayList();
        OooO00o(this, arrayList);
        return arrayList;
    }

    public void OooO0oo(String str) {
        List<Throwable> listOooO0oO = OooO0oO();
        int size = listOooO0oO.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder();
            sb.append("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(C5333v7.OooO0Oo);
            listOooO0oO.get(i);
            i = i2;
        }
    }

    public void OooOO0(InterfaceC4889ooooOoO interfaceC4889ooooOoO, EnumC3413oO0oOo enumC3413oO0oOo) {
        OooOO0O(interfaceC4889ooooOoO, enumC3413oO0oOo, null);
    }

    public void OooOO0O(InterfaceC4889ooooOoO interfaceC4889ooooOoO, EnumC3413oO0oOo enumC3413oO0oOo, Class<?> cls) {
        this.OooOo00 = interfaceC4889ooooOoO;
        this.OooOo0 = enumC3413oO0oOo;
        this.OooOo0O = cls;
    }

    public void OooOO0o(@InterfaceC0711Ka Exception exc) {
        this.OooOo = exc;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String str;
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.OooOo0o);
        sb.append(this.OooOo0O != null ? ", " + this.OooOo0O : "");
        sb.append(this.OooOo0 != null ? ", " + this.OooOo0 : "");
        sb.append(this.OooOo00 != null ? ", " + this.OooOo00 : "");
        List<Throwable> listOooO0oO = OooO0oO();
        if (listOooO0oO.isEmpty()) {
            return sb.toString();
        }
        if (listOooO0oO.size() == 1) {
            str = "\nThere was 1 root cause:";
        } else {
            sb.append("\nThere were ");
            sb.append(listOooO0oO.size());
            str = " root causes:";
        }
        sb.append(str);
        for (Throwable th : listOooO0oO) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public C4316oo0o0OO0(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        OooO(printStream);
    }

    public C4316oo0o0OO0(String str, List<Throwable> list) {
        this.OooOo0o = str;
        setStackTrace(OooOoO);
        this.OooOOoo = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        OooO(printWriter);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
