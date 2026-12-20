package com.ninja.engine;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: renamed from: com.ninja.engine.Eb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0544Eb {
    public static final Logger OooO00o = Logger.getLogger(C0544Eb.class.getName());

    /* JADX INFO: renamed from: com.ninja.engine.Eb$OooO00o */
    public class OooO00o implements InterfaceC5498xt {
        public final /* synthetic */ Iz OooOOoo;
        public final /* synthetic */ OutputStream OooOo00;

        public OooO00o(Iz iz, OutputStream outputStream) {
            this.OooOOoo = iz;
            this.OooOo00 = outputStream;
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public Iz OooO0oO() {
            return this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            C1539eF.OooO0O0(c2794o0Oo0Oo.OooOo00, 0L, j);
            while (j > 0) {
                this.OooOOoo.OooO0oo();
                C0481Bp c0481Bp = c2794o0Oo0Oo.OooOOoo;
                int iMin = (int) Math.min(j, c0481Bp.OooO0OO - c0481Bp.OooO0O0);
                this.OooOo00.write(c0481Bp.OooO00o, c0481Bp.OooO0O0, iMin);
                int i = c0481Bp.OooO0O0 + iMin;
                c0481Bp.OooO0O0 = i;
                long j2 = iMin;
                j -= j2;
                c2794o0Oo0Oo.OooOo00 -= j2;
                if (i == c0481Bp.OooO0OO) {
                    c2794o0Oo0Oo.OooOOoo = c0481Bp.OooO0O0();
                    C0560Ep.OooO00o(c0481Bp);
                }
            }
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.OooOo00.close();
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
        public void flush() throws IOException {
            this.OooOo00.flush();
        }

        public String toString() {
            return "sink(" + this.OooOo00 + C5333v7.OooO0Oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Eb$OooO0O0 */
    public class OooO0O0 implements InterfaceC1509du {
        public final /* synthetic */ Iz OooOOoo;
        public final /* synthetic */ InputStream OooOo00;

        public OooO0O0(Iz iz, InputStream inputStream) {
            this.OooOOoo = iz;
            this.OooOo00 = inputStream;
        }

        @Override // com.ninja.engine.InterfaceC1509du
        public Iz OooO0oO() {
            return this.OooOOoo;
        }

        @Override // com.ninja.engine.InterfaceC1509du
        public long Oooo0(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            }
            if (j == 0) {
                return 0L;
            }
            try {
                this.OooOOoo.OooO0oo();
                C0481Bp c0481BpO0000OOo = c2794o0Oo0Oo.o0000OOo(1);
                int i = this.OooOo00.read(c0481BpO0000OOo.OooO00o, c0481BpO0000OOo.OooO0OO, (int) Math.min(j, 8192 - c0481BpO0000OOo.OooO0OO));
                if (i == -1) {
                    return -1L;
                }
                c0481BpO0000OOo.OooO0OO += i;
                long j2 = i;
                c2794o0Oo0Oo.OooOo00 += j2;
                return j2;
            } catch (AssertionError e) {
                if (C0544Eb.OooO0o0(e)) {
                    throw new IOException(e);
                }
                throw e;
            }
        }

        @Override // com.ninja.engine.InterfaceC1509du, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.OooOo00.close();
        }

        public String toString() {
            return "source(" + this.OooOo00 + C5333v7.OooO0Oo;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Eb$OooO0Oo, reason: case insensitive filesystem */
    public class C0545OooO0Oo extends C2608o0O00O {
        public final /* synthetic */ Socket OooOO0o;

        public C0545OooO0Oo(Socket socket) {
            this.OooOO0o = socket;
        }

        @Override // com.ninja.engine.C2608o0O00O
        public IOException OooOOo(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // com.ninja.engine.C2608o0O00O
        public void OooOo0o() {
            Level level;
            StringBuilder sb;
            Logger logger;
            Throwable th;
            try {
                this.OooOO0o.close();
            } catch (AssertionError e) {
                if (!C0544Eb.OooO0o0(e)) {
                    throw e;
                }
                Logger logger2 = C0544Eb.OooO00o;
                level = Level.WARNING;
                sb = new StringBuilder();
                th = e;
                logger = logger2;
                sb.append("Failed to close timed out socket ");
                sb.append(this.OooOO0o);
                logger.log(level, sb.toString(), th);
            } catch (Exception e2) {
                Logger logger3 = C0544Eb.OooO00o;
                level = Level.WARNING;
                sb = new StringBuilder();
                th = e2;
                logger = logger3;
                sb.append("Failed to close timed out socket ");
                sb.append(this.OooOO0o);
                logger.log(level, sb.toString(), th);
            }
        }
    }

    public static InterfaceC5498xt OooO(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        C2608o0O00O c2608o0O00OOooOOOo = OooOOOo(socket);
        return c2608o0O00OOooOOOo.OooOo0(OooO0oo(socket.getOutputStream(), c2608o0O00OOooOOOo));
    }

    public static InterfaceC5498xt OooO00o(File file) throws FileNotFoundException {
        if (file != null) {
            return OooO0oO(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static InterfaceC5498xt OooO0O0() {
        return new OooO0OO();
    }

    public static InterfaceC2798o0Oo0o00 OooO0OO(InterfaceC5498xt interfaceC5498xt) {
        return new C1053Sk(interfaceC5498xt);
    }

    public static InterfaceC2799o0Oo0o0O OooO0Oo(InterfaceC1509du interfaceC1509du) {
        return new C1078Tk(interfaceC1509du);
    }

    public static InterfaceC5498xt OooO0o(File file) throws FileNotFoundException {
        if (file != null) {
            return OooO0oO(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static boolean OooO0o0(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static InterfaceC5498xt OooO0oO(OutputStream outputStream) {
        return OooO0oo(outputStream, new Iz());
    }

    public static InterfaceC5498xt OooO0oo(OutputStream outputStream, Iz iz) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        if (iz != null) {
            return new OooO00o(iz, outputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    @IgnoreJRERequirement
    public static InterfaceC5498xt OooOO0(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return OooO0oO(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static InterfaceC1509du OooOO0O(File file) throws FileNotFoundException {
        if (file != null) {
            return OooOO0o(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static InterfaceC1509du OooOO0o(InputStream inputStream) {
        return OooOOO0(inputStream, new Iz());
    }

    public static InterfaceC1509du OooOOO(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        C2608o0O00O c2608o0O00OOooOOOo = OooOOOo(socket);
        return c2608o0O00OOooOOOo.OooOo0O(OooOOO0(socket.getInputStream(), c2608o0O00OOooOOOo));
    }

    public static InterfaceC1509du OooOOO0(InputStream inputStream, Iz iz) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (iz != null) {
            return new OooO0O0(iz, inputStream);
        }
        throw new IllegalArgumentException("timeout == null");
    }

    @IgnoreJRERequirement
    public static InterfaceC1509du OooOOOO(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return OooOO0o(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static C2608o0O00O OooOOOo(Socket socket) {
        return new C0545OooO0Oo(socket);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Eb$OooO0OO */
    public class OooO0OO implements InterfaceC5498xt {
        @Override // com.ninja.engine.InterfaceC5498xt
        public Iz OooO0oO() {
            return Iz.OooO0Oo;
        }

        @Override // com.ninja.engine.InterfaceC5498xt
        public void OooOOO(C2794o0Oo0Oo c2794o0Oo0Oo, long j) throws IOException {
            c2794o0Oo0Oo.skip(j);
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // com.ninja.engine.InterfaceC5498xt, java.io.Flushable
        public void flush() throws IOException {
        }
    }
}
