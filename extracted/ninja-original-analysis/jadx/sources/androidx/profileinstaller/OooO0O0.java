package androidx.profileinstaller;

import android.content.res.AssetManager;
import android.os.Build;
import com.ninja.engine.C1149Wh;
import com.ninja.engine.C1169Xh;
import com.ninja.engine.C3505oOO0Oo;
import com.ninja.engine.C3771oOo000O;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1485da;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class OooO0O0 {

    @InterfaceC1485da
    public final AssetManager OooO00o;

    @InterfaceC1485da
    public final Executor OooO0O0;

    @InterfaceC1485da
    public final OooO0OO.OooO0Oo OooO0OO;

    @InterfaceC1485da
    public final String OooO0o;

    @InterfaceC1485da
    public final File OooO0o0;

    @InterfaceC1485da
    public final String OooO0oO;

    @InterfaceC1485da
    public final String OooO0oo;

    @InterfaceC0711Ka
    public C3505oOO0Oo[] OooOO0;

    @InterfaceC0711Ka
    public byte[] OooOO0O;
    public boolean OooO = false;

    @InterfaceC0711Ka
    public final byte[] OooO0Oo = OooO0Oo();

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public OooO0O0(@InterfaceC1485da AssetManager assetManager, @InterfaceC1485da Executor executor, @InterfaceC1485da OooO0OO.OooO0Oo oooO0Oo, @InterfaceC1485da String str, @InterfaceC1485da String str2, @InterfaceC1485da String str3, @InterfaceC1485da File file) {
        this.OooO00o = assetManager;
        this.OooO0O0 = executor;
        this.OooO0OO = oooO0Oo;
        this.OooO0o = str;
        this.OooO0oO = str2;
        this.OooO0oo = str3;
        this.OooO0o0 = file;
    }

    @InterfaceC0711Ka
    public static byte[] OooO0Oo() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            return null;
        }
        if (i >= 31) {
            return C1169Xh.OooO00o;
        }
        switch (i) {
            case 24:
            case 25:
                return C1169Xh.OooO0o0;
            case 26:
                return C1169Xh.OooO0Oo;
            case 27:
                return C1169Xh.OooO0OO;
            case 28:
            case 29:
            case 30:
                return C1169Xh.OooO0O0;
            default:
                return null;
        }
    }

    public static boolean OooOO0O() {
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            return false;
        }
        return i >= 31 || i == 24 || i == 25;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public OooO0O0 OooO() {
        OooO0O0 OooO0O0;
        OooO0OO();
        if (this.OooO0Oo == null) {
            return this;
        }
        InputStream inputStreamOooO0o = OooO0o(this.OooO00o);
        if (inputStreamOooO0o != null) {
            this.OooOO0 = OooOO0(inputStreamOooO0o);
        }
        C3505oOO0Oo[] c3505oOO0OoArr = this.OooOO0;
        return (c3505oOO0OoArr == null || !OooOO0O() || (OooO0O0 = OooO0O0(c3505oOO0OoArr, this.OooO0Oo)) == null) ? this : OooO0O0;
    }

    @InterfaceC0711Ka
    public final OooO0O0 OooO0O0(C3505oOO0Oo[] c3505oOO0OoArr, byte[] bArr) {
        OooO0OO.OooO0Oo oooO0Oo;
        int i;
        try {
            InputStream inputStreamOooO0oo = OooO0oo(this.OooO00o, this.OooO0oo);
            if (inputStreamOooO0oo == null) {
                if (inputStreamOooO0oo != null) {
                    inputStreamOooO0oo.close();
                }
                return null;
            }
            try {
                this.OooOO0 = C1149Wh.OooOOo(inputStreamOooO0oo, C1149Wh.OooOOOo(inputStreamOooO0oo, C1149Wh.OooO), bArr, c3505oOO0OoArr);
                inputStreamOooO0oo.close();
                return this;
            } catch (Throwable th) {
                try {
                    inputStreamOooO0oo.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            e = e;
            oooO0Oo = this.OooO0OO;
            i = 9;
            oooO0Oo.OooO0O0(i, e);
        } catch (IOException e2) {
            e = e2;
            oooO0Oo = this.OooO0OO;
            i = 7;
            oooO0Oo.OooO0O0(i, e);
        } catch (IllegalStateException e3) {
            e = e3;
            this.OooOO0 = null;
            oooO0Oo = this.OooO0OO;
            i = 8;
            oooO0Oo.OooO0O0(i, e);
        }
    }

    public final void OooO0OO() {
        if (!this.OooO) {
            throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
        }
    }

    @InterfaceC0711Ka
    public final InputStream OooO0o(AssetManager assetManager) {
        OooO0OO.OooO0Oo oooO0Oo;
        int i;
        try {
            return OooO0oo(assetManager, this.OooO0oO);
        } catch (FileNotFoundException e) {
            e = e;
            oooO0Oo = this.OooO0OO;
            i = 6;
            oooO0Oo.OooO0O0(i, e);
            return null;
        } catch (IOException e2) {
            e = e2;
            oooO0Oo = this.OooO0OO;
            i = 7;
            oooO0Oo.OooO0O0(i, e);
            return null;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooO0o0() {
        if (this.OooO0Oo == null) {
            OooOO0o(3, Integer.valueOf(Build.VERSION.SDK_INT));
            return false;
        }
        if (!this.OooO0o0.exists()) {
            try {
                if (!this.OooO0o0.createNewFile()) {
                    OooOO0o(4, null);
                    return false;
                }
            } catch (IOException unused) {
                OooOO0o(4, null);
                return false;
            }
        } else if (!this.OooO0o0.canWrite()) {
            OooOO0o(4, null);
            return false;
        }
        this.OooO = true;
        return true;
    }

    public final /* synthetic */ void OooO0oO(int i, Object obj) {
        this.OooO0OO.OooO0O0(i, obj);
    }

    @InterfaceC0711Ka
    public final InputStream OooO0oo(AssetManager assetManager, String str) throws IOException {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                this.OooO0OO.OooO00o(5, null);
            }
            return null;
        }
    }

    @InterfaceC0711Ka
    public final C3505oOO0Oo[] OooOO0(InputStream inputStream) {
        try {
            try {
                try {
                    try {
                        C3505oOO0Oo[] c3505oOO0OoArrOooOo = C1149Wh.OooOo(inputStream, C1149Wh.OooOOOo(inputStream, C1149Wh.OooO0oo), this.OooO0o);
                        try {
                            return c3505oOO0OoArrOooOo;
                        } catch (IOException e) {
                            return c3505oOO0OoArrOooOo;
                        }
                    } catch (IOException e2) {
                        this.OooO0OO.OooO0O0(7, e2);
                        return null;
                    }
                } catch (IllegalStateException e3) {
                    this.OooO0OO.OooO0O0(8, e3);
                    inputStream.close();
                    return null;
                }
            } catch (IOException e4) {
                this.OooO0OO.OooO0O0(7, e4);
                inputStream.close();
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException e5) {
                this.OooO0OO.OooO0O0(7, e5);
            }
        }
    }

    public final void OooOO0o(final int i, @InterfaceC0711Ka final Object obj) {
        this.OooO0O0.execute(new Runnable() { // from class: com.ninja.engine.oOO0OOO
            @Override // java.lang.Runnable
            public final void run() {
                this.OooOOoo.OooO0oO(i, obj);
            }
        });
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    public boolean OooOOO() {
        byte[] bArr = this.OooOO0O;
        if (bArr == null) {
            return false;
        }
        OooO0OO();
        try {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(this.OooO0o0);
                    try {
                        FileChannel channel = fileOutputStream.getChannel();
                        try {
                            FileLock fileLockTryLock = channel.tryLock();
                            try {
                                C3771oOo000O.OooOO0o(byteArrayInputStream, fileOutputStream, fileLockTryLock);
                                OooOO0o(1, null);
                                if (fileLockTryLock != null) {
                                    fileLockTryLock.close();
                                }
                                channel.close();
                                fileOutputStream.close();
                                byteArrayInputStream.close();
                                this.OooOO0O = null;
                                this.OooOO0 = null;
                                return true;
                            } catch (Throwable th) {
                                if (fileLockTryLock != null) {
                                    try {
                                        fileLockTryLock.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            if (channel != null) {
                                try {
                                    channel.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                        throw th5;
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                    throw th7;
                }
            } catch (FileNotFoundException e) {
                OooOO0o(6, e);
                this.OooOO0O = null;
                this.OooOO0 = null;
                return false;
            } catch (IOException e2) {
                OooOO0o(7, e2);
                this.OooOO0O = null;
                this.OooOO0 = null;
                return false;
            }
        } catch (Throwable th9) {
            this.OooOO0O = null;
            this.OooOO0 = null;
            throw th9;
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
    @InterfaceC1485da
    public OooO0O0 OooOOO0() {
        OooO0OO.OooO0Oo oooO0Oo;
        int i;
        C3505oOO0Oo[] c3505oOO0OoArr = this.OooOO0;
        byte[] bArr = this.OooO0Oo;
        if (c3505oOO0OoArr != null && bArr != null) {
            OooO0OO();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    C1149Wh.Oooo000(byteArrayOutputStream, bArr);
                    if (!C1149Wh.OooOoo(byteArrayOutputStream, bArr, c3505oOO0OoArr)) {
                        this.OooO0OO.OooO0O0(5, null);
                        this.OooOO0 = null;
                        byteArrayOutputStream.close();
                        return this;
                    }
                    this.OooOO0O = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    this.OooOO0 = null;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                e = e;
                oooO0Oo = this.OooO0OO;
                i = 7;
                oooO0Oo.OooO0O0(i, e);
            } catch (IllegalStateException e2) {
                e = e2;
                oooO0Oo = this.OooO0OO;
                i = 8;
                oooO0Oo.OooO0O0(i, e);
            }
        }
        return this;
    }
}
