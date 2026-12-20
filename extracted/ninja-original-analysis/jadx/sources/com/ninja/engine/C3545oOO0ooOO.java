package com.ninja.engine;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;
import com.app.framework.utils.ShellUtils;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ninja.engine.oOO0ooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3545oOO0ooOO implements Closeable {
    public static final String Oooo = "READ";
    public static final String Oooo0 = "journal.bkp";
    public static final String Oooo00O = "journal";
    public static final String Oooo00o = "journal.tmp";
    public static final String Oooo0O0 = "libcore.io.DiskLruCache";
    public static final String Oooo0OO = "1";
    public static final String Oooo0o = "CLEAN";
    public static final long Oooo0o0 = -1;
    public static final String Oooo0oO = "DIRTY";
    public static final String Oooo0oo = "REMOVE";
    public final File OooOOoo;
    public long OooOo;
    public final File OooOo0;
    public final File OooOo00;
    public final File OooOo0O;
    public final int OooOo0o;
    public final int OooOoO0;
    public Writer OooOoOO;
    public int OooOoo;
    public long OooOoO = 0;
    public final LinkedHashMap<String, C3546OooO0Oo> OooOoo0 = new LinkedHashMap<>(0, 0.75f, true);
    public long OooOooO = 0;
    public final ThreadPoolExecutor OooOooo = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new OooO0O0(null));
    public final Callable<Void> Oooo000 = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOO$OooO00o */
    public class OooO00o implements Callable<Void> {
        public OooO00o() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public Void call() throws Exception {
            synchronized (C3545oOO0ooOO.this) {
                try {
                    if (C3545oOO0ooOO.this.OooOoOO == null) {
                        return null;
                    }
                    C3545oOO0ooOO.this.oo0o0Oo();
                    if (C3545oOO0ooOO.this.OooooOo()) {
                        C3545oOO0ooOO.this.oo000o();
                        C3545oOO0ooOO.this.OooOoo = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOO$OooO0O0 */
    public static final class OooO0O0 implements ThreadFactory {
        public OooO0O0() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-disk-lru-cache-thread");
            thread.setPriority(1);
            return thread;
        }

        public /* synthetic */ OooO0O0(OooO00o oooO00o) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOO$OooO0OO */
    public final class OooO0OO {
        public final C3546OooO0Oo OooO00o;
        public final boolean[] OooO0O0;
        public boolean OooO0OO;

        public OooO0OO(C3546OooO0Oo c3546OooO0Oo) {
            this.OooO00o = c3546OooO0Oo;
            this.OooO0O0 = c3546OooO0Oo.OooO0o0 ? null : new boolean[C3545oOO0ooOO.this.OooOoO0];
        }

        public void OooO(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(new FileOutputStream(OooO0o(i)), C1607fF.OooO0O0);
                try {
                    outputStreamWriter2.write(str);
                    C1607fF.OooO00o(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    C1607fF.OooO00o(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        public void OooO00o() throws IOException {
            C3545oOO0ooOO.this.OooOoO0(this, false);
        }

        public void OooO0O0() {
            if (this.OooO0OO) {
                return;
            }
            try {
                OooO00o();
            } catch (IOException unused) {
            }
        }

        public File OooO0o(int i) throws IOException {
            File fileOooOO0O;
            synchronized (C3545oOO0ooOO.this) {
                try {
                    if (this.OooO00o.OooO0o != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.OooO00o.OooO0o0) {
                        this.OooO0O0[i] = true;
                    }
                    fileOooOO0O = this.OooO00o.OooOO0O(i);
                    C3545oOO0ooOO.this.OooOOoo.mkdirs();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return fileOooOO0O;
        }

        public void OooO0o0() throws IOException {
            C3545oOO0ooOO.this.OooOoO0(this, true);
            this.OooO0OO = true;
        }

        public String OooO0oO(int i) throws IOException {
            InputStream inputStreamOooO0oo = OooO0oo(i);
            if (inputStreamOooO0oo != null) {
                return C3545oOO0ooOO.OoooOo0(inputStreamOooO0oo);
            }
            return null;
        }

        public final InputStream OooO0oo(int i) throws IOException {
            synchronized (C3545oOO0ooOO.this) {
                if (this.OooO00o.OooO0o != this) {
                    throw new IllegalStateException();
                }
                if (!this.OooO00o.OooO0o0) {
                    return null;
                }
                try {
                    return new FileInputStream(this.OooO00o.OooOO0(i));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        public /* synthetic */ OooO0OO(C3545oOO0ooOO c3545oOO0ooOO, C3546OooO0Oo c3546OooO0Oo, OooO00o oooO00o) {
            this(c3546OooO0Oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOO$OooO0Oo, reason: case insensitive filesystem */
    public final class C3546OooO0Oo {
        public final String OooO00o;
        public final long[] OooO0O0;
        public File[] OooO0OO;
        public File[] OooO0Oo;
        public OooO0OO OooO0o;
        public boolean OooO0o0;
        public long OooO0oO;

        public C3546OooO0Oo(String str) {
            this.OooO00o = str;
            this.OooO0O0 = new long[C3545oOO0ooOO.this.OooOoO0];
            this.OooO0OO = new File[C3545oOO0ooOO.this.OooOoO0];
            this.OooO0Oo = new File[C3545oOO0ooOO.this.OooOoO0];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i = 0; i < C3545oOO0ooOO.this.OooOoO0; i++) {
                sb.append(i);
                this.OooO0OO[i] = new File(C3545oOO0ooOO.this.OooOOoo, sb.toString());
                sb.append(".tmp");
                this.OooO0Oo[i] = new File(C3545oOO0ooOO.this.OooOOoo, sb.toString());
                sb.setLength(length);
            }
        }

        public File OooOO0(int i) {
            return this.OooO0OO[i];
        }

        public File OooOO0O(int i) {
            return this.OooO0Oo[i];
        }

        public String OooOO0o() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.OooO0O0) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        public final void OooOOO(String[] strArr) throws IOException {
            if (strArr.length != C3545oOO0ooOO.this.OooOoO0) {
                throw OooOOO0(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.OooO0O0[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw OooOOO0(strArr);
                }
            }
        }

        public final IOException OooOOO0(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        public /* synthetic */ C3546OooO0Oo(C3545oOO0ooOO c3545oOO0ooOO, String str, OooO00o oooO00o) {
            this(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0ooOO$OooO0o0, reason: case insensitive filesystem */
    public final class C3547OooO0o0 {
        public final String OooO00o;
        public final long OooO0O0;
        public final long[] OooO0OO;
        public final File[] OooO0Oo;

        public C3547OooO0o0(String str, long j, File[] fileArr, long[] jArr) {
            this.OooO00o = str;
            this.OooO0O0 = j;
            this.OooO0Oo = fileArr;
            this.OooO0OO = jArr;
        }

        public OooO0OO OooO00o() throws IOException {
            return C3545oOO0ooOO.this.Oooo0OO(this.OooO00o, this.OooO0O0);
        }

        public File OooO0O0(int i) {
            return this.OooO0Oo[i];
        }

        public long OooO0OO(int i) {
            return this.OooO0OO[i];
        }

        public String OooO0Oo(int i) throws IOException {
            return C3545oOO0ooOO.OoooOo0(new FileInputStream(this.OooO0Oo[i]));
        }

        public /* synthetic */ C3547OooO0o0(C3545oOO0ooOO c3545oOO0ooOO, String str, long j, File[] fileArr, long[] jArr, OooO00o oooO00o) {
            this(str, j, fileArr, jArr);
        }
    }

    public C3545oOO0ooOO(File file, int i, int i2, long j) {
        this.OooOOoo = file;
        this.OooOo0o = i;
        this.OooOo00 = new File(file, Oooo00O);
        this.OooOo0 = new File(file, Oooo00o);
        this.OooOo0O = new File(file, Oooo0);
        this.OooOoO0 = i2;
        this.OooOo = j;
    }

    @TargetApi(26)
    public static void OooOOoo(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.close();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void OooOoo0(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    @TargetApi(26)
    public static void OoooO0O(Writer writer) throws IOException {
        if (Build.VERSION.SDK_INT < 26) {
            writer.flush();
            return;
        }
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            writer.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static String OoooOo0(InputStream inputStream) throws IOException {
        return C1607fF.OooO0OO(new InputStreamReader(inputStream, C1607fF.OooO0O0));
    }

    public static C3545oOO0ooOO Oooooo(File file, int i, int i2, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, Oooo0);
        if (file2.exists()) {
            File file3 = new File(file, Oooo00O);
            if (file3.exists()) {
                file2.delete();
            } else {
                o00oO0O(file2, file3, false);
            }
        }
        C3545oOO0ooOO c3545oOO0ooOO = new C3545oOO0ooOO(file, i, i2, j);
        if (c3545oOO0ooOO.OooOo00.exists()) {
            try {
                c3545oOO0ooOO.o00o0O();
                c3545oOO0ooOO.o00Oo0();
                return c3545oOO0ooOO;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                c3545oOO0ooOO.OooOoOO();
            }
        }
        file.mkdirs();
        C3545oOO0ooOO c3545oOO0ooOO2 = new C3545oOO0ooOO(file, i, i2, j);
        c3545oOO0ooOO2.oo000o();
        return c3545oOO0ooOO2;
    }

    public static void o00oO0O(File file, File file2, boolean z) throws IOException {
        if (z) {
            OooOoo0(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    public final void OooOOo() {
        if (this.OooOoOO == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void OooOoO0(OooO0OO oooO0OO, boolean z) throws IOException {
        C3546OooO0Oo c3546OooO0Oo = oooO0OO.OooO00o;
        if (c3546OooO0Oo.OooO0o != oooO0OO) {
            throw new IllegalStateException();
        }
        if (z && !c3546OooO0Oo.OooO0o0) {
            for (int i = 0; i < this.OooOoO0; i++) {
                if (!oooO0OO.OooO0O0[i]) {
                    oooO0OO.OooO00o();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!c3546OooO0Oo.OooOO0O(i).exists()) {
                    oooO0OO.OooO00o();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.OooOoO0; i2++) {
            File fileOooOO0O = c3546OooO0Oo.OooOO0O(i2);
            if (!z) {
                OooOoo0(fileOooOO0O);
            } else if (fileOooOO0O.exists()) {
                File fileOooOO0 = c3546OooO0Oo.OooOO0(i2);
                fileOooOO0O.renameTo(fileOooOO0);
                long j = c3546OooO0Oo.OooO0O0[i2];
                long length = fileOooOO0.length();
                c3546OooO0Oo.OooO0O0[i2] = length;
                this.OooOoO = (this.OooOoO - j) + length;
            }
        }
        this.OooOoo++;
        c3546OooO0Oo.OooO0o = null;
        if (c3546OooO0Oo.OooO0o0 || z) {
            c3546OooO0Oo.OooO0o0 = true;
            this.OooOoOO.append((CharSequence) Oooo0o);
            this.OooOoOO.append(' ');
            this.OooOoOO.append((CharSequence) c3546OooO0Oo.OooO00o);
            this.OooOoOO.append((CharSequence) c3546OooO0Oo.OooOO0o());
            this.OooOoOO.append('\n');
            if (z) {
                long j2 = this.OooOooO;
                this.OooOooO = 1 + j2;
                c3546OooO0Oo.OooO0oO = j2;
            }
        } else {
            this.OooOoo0.remove(c3546OooO0Oo.OooO00o);
            this.OooOoOO.append((CharSequence) Oooo0oo);
            this.OooOoOO.append(' ');
            this.OooOoOO.append((CharSequence) c3546OooO0Oo.OooO00o);
            this.OooOoOO.append('\n');
        }
        OoooO0O(this.OooOoOO);
        if (this.OooOoO > this.OooOo || OooooOo()) {
            this.OooOooo.submit(this.Oooo000);
        }
    }

    public void OooOoOO() throws IOException {
        close();
        C1607fF.OooO0O0(this.OooOOoo);
    }

    public OooO0OO Oooo0O0(String str) throws IOException {
        return Oooo0OO(str, -1L);
    }

    public final synchronized OooO0OO Oooo0OO(String str, long j) throws IOException {
        OooOOo();
        C3546OooO0Oo c3546OooO0Oo = this.OooOoo0.get(str);
        OooO00o oooO00o = null;
        if (j != -1 && (c3546OooO0Oo == null || c3546OooO0Oo.OooO0oO != j)) {
            return null;
        }
        if (c3546OooO0Oo == null) {
            c3546OooO0Oo = new C3546OooO0Oo(this, str, oooO00o);
            this.OooOoo0.put(str, c3546OooO0Oo);
        } else if (c3546OooO0Oo.OooO0o != null) {
            return null;
        }
        OooO0OO oooO0OO = new OooO0OO(this, c3546OooO0Oo, oooO00o);
        c3546OooO0Oo.OooO0o = oooO0OO;
        this.OooOoOO.append((CharSequence) Oooo0oO);
        this.OooOoOO.append(' ');
        this.OooOoOO.append((CharSequence) str);
        this.OooOoOO.append('\n');
        OoooO0O(this.OooOoOO);
        return oooO0OO;
    }

    public synchronized C3547OooO0o0 OoooOO0(String str) throws IOException {
        OooOOo();
        C3546OooO0Oo c3546OooO0Oo = this.OooOoo0.get(str);
        if (c3546OooO0Oo == null) {
            return null;
        }
        if (!c3546OooO0Oo.OooO0o0) {
            return null;
        }
        for (File file : c3546OooO0Oo.OooO0OO) {
            if (!file.exists()) {
                return null;
            }
        }
        this.OooOoo++;
        this.OooOoOO.append((CharSequence) Oooo);
        this.OooOoOO.append(' ');
        this.OooOoOO.append((CharSequence) str);
        this.OooOoOO.append('\n');
        if (OooooOo()) {
            this.OooOooo.submit(this.Oooo000);
        }
        return new C3547OooO0o0(this, str, c3546OooO0Oo.OooO0oO, c3546OooO0Oo.OooO0OO, c3546OooO0Oo.OooO0O0, null);
    }

    public synchronized long OoooOOO() {
        return this.OooOo;
    }

    public synchronized boolean Ooooo0o() {
        return this.OooOoOO == null;
    }

    public final boolean OooooOo() {
        int i = this.OooOoo;
        return i >= 2000 && i >= this.OooOoo0.size();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.OooOoOO == null) {
                return;
            }
            for (C3546OooO0Oo c3546OooO0Oo : new ArrayList(this.OooOoo0.values())) {
                if (c3546OooO0Oo.OooO0o != null) {
                    c3546OooO0Oo.OooO0o.OooO00o();
                }
            }
            oo0o0Oo();
            OooOOoo(this.OooOoOO);
            this.OooOoOO = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void flush() throws IOException {
        OooOOo();
        oo0o0Oo();
        OoooO0O(this.OooOoOO);
    }

    public File o000oOoO() {
        return this.OooOOoo;
    }

    public final void o00Oo0() throws IOException {
        OooOoo0(this.OooOo0);
        Iterator<C3546OooO0Oo> it = this.OooOoo0.values().iterator();
        while (it.hasNext()) {
            C3546OooO0Oo next = it.next();
            int i = 0;
            if (next.OooO0o == null) {
                while (i < this.OooOoO0) {
                    this.OooOoO += next.OooO0O0[i];
                    i++;
                }
            } else {
                next.OooO0o = null;
                while (i < this.OooOoO0) {
                    OooOoo0(next.OooOO0(i));
                    OooOoo0(next.OooOO0O(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    public final void o00o0O() throws IOException {
        Xv xv = new Xv(new FileInputStream(this.OooOo00), C1607fF.OooO00o);
        try {
            String strOooO0Oo = xv.OooO0Oo();
            String strOooO0Oo2 = xv.OooO0Oo();
            String strOooO0Oo3 = xv.OooO0Oo();
            String strOooO0Oo4 = xv.OooO0Oo();
            String strOooO0Oo5 = xv.OooO0Oo();
            if (!Oooo0O0.equals(strOooO0Oo) || !Oooo0OO.equals(strOooO0Oo2) || !Integer.toString(this.OooOo0o).equals(strOooO0Oo3) || !Integer.toString(this.OooOoO0).equals(strOooO0Oo4) || !"".equals(strOooO0Oo5)) {
                throw new IOException("unexpected journal header: [" + strOooO0Oo + ", " + strOooO0Oo2 + ", " + strOooO0Oo4 + ", " + strOooO0Oo5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    o00ooo(xv.OooO0Oo());
                    i++;
                } catch (EOFException unused) {
                    this.OooOoo = i - this.OooOoo0.size();
                    if (xv.OooO0OO()) {
                        oo000o();
                    } else {
                        this.OooOoOO = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.OooOo00, true), C1607fF.OooO00o));
                    }
                    C1607fF.OooO00o(xv);
                    return;
                }
            }
        } catch (Throwable th) {
            C1607fF.OooO00o(xv);
            throw th;
        }
    }

    public synchronized boolean o00oO0o(String str) throws IOException {
        try {
            OooOOo();
            C3546OooO0Oo c3546OooO0Oo = this.OooOoo0.get(str);
            if (c3546OooO0Oo != null && c3546OooO0Oo.OooO0o == null) {
                for (int i = 0; i < this.OooOoO0; i++) {
                    File fileOooOO0 = c3546OooO0Oo.OooOO0(i);
                    if (fileOooOO0.exists() && !fileOooOO0.delete()) {
                        throw new IOException("failed to delete " + fileOooOO0);
                    }
                    this.OooOoO -= c3546OooO0Oo.OooO0O0[i];
                    c3546OooO0Oo.OooO0O0[i] = 0;
                }
                this.OooOoo++;
                this.OooOoOO.append((CharSequence) Oooo0oo);
                this.OooOoOO.append(' ');
                this.OooOoOO.append((CharSequence) str);
                this.OooOoOO.append('\n');
                this.OooOoo0.remove(str);
                if (OooooOo()) {
                    this.OooOooo.submit(this.Oooo000);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void o00ooo(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith(Oooo0oo)) {
                this.OooOoo0.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        C3546OooO0Oo c3546OooO0Oo = this.OooOoo0.get(strSubstring);
        OooO00o oooO00o = null;
        if (c3546OooO0Oo == null) {
            c3546OooO0Oo = new C3546OooO0Oo(this, strSubstring, oooO00o);
            this.OooOoo0.put(strSubstring, c3546OooO0Oo);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(Oooo0o)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(" ");
            c3546OooO0Oo.OooO0o0 = true;
            c3546OooO0Oo.OooO0o = null;
            c3546OooO0Oo.OooOOO(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(Oooo0oO)) {
            c3546OooO0Oo.OooO0o = new OooO0OO(this, c3546OooO0Oo, oooO00o);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith(Oooo)) {
            return;
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public synchronized long o0OO00O() {
        return this.OooOoO;
    }

    public synchronized void o0Oo0oo(long j) {
        this.OooOo = j;
        this.OooOooo.submit(this.Oooo000);
    }

    public final synchronized void oo000o() throws IOException {
        try {
            Writer writer = this.OooOoOO;
            if (writer != null) {
                OooOOoo(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.OooOo0), C1607fF.OooO00o));
            try {
                bufferedWriter.write(Oooo0O0);
                bufferedWriter.write(ShellUtils.COMMAND_LINE_END);
                bufferedWriter.write(Oooo0OO);
                bufferedWriter.write(ShellUtils.COMMAND_LINE_END);
                bufferedWriter.write(Integer.toString(this.OooOo0o));
                bufferedWriter.write(ShellUtils.COMMAND_LINE_END);
                bufferedWriter.write(Integer.toString(this.OooOoO0));
                bufferedWriter.write(ShellUtils.COMMAND_LINE_END);
                bufferedWriter.write(ShellUtils.COMMAND_LINE_END);
                for (C3546OooO0Oo c3546OooO0Oo : this.OooOoo0.values()) {
                    bufferedWriter.write(c3546OooO0Oo.OooO0o != null ? "DIRTY " + c3546OooO0Oo.OooO00o + '\n' : "CLEAN " + c3546OooO0Oo.OooO00o + c3546OooO0Oo.OooOO0o() + '\n');
                }
                OooOOoo(bufferedWriter);
                if (this.OooOo00.exists()) {
                    o00oO0O(this.OooOo00, this.OooOo0O, true);
                }
                o00oO0O(this.OooOo0, this.OooOo00, false);
                this.OooOo0O.delete();
                this.OooOoOO = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.OooOo00, true), C1607fF.OooO00o));
            } catch (Throwable th) {
                OooOOoo(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void oo0o0Oo() throws IOException {
        while (this.OooOoO > this.OooOo) {
            o00oO0o(this.OooOoo0.entrySet().iterator().next().getKey());
        }
    }
}
