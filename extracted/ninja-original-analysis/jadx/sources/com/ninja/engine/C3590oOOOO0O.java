package com.ninja.engine;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.ninja.engine.oOOOO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3590oOOOO0O {
    public static final long OooOOO = 2000;
    public static final int OooOOO0 = 4096;
    public static final long OooOOOO = 65536;
    public int OooO;
    public final C3636oOOOoo00 OooO00o;
    public HandlerC1568ei OooO0O0;
    public long OooO0OO;
    public long OooO0Oo;
    public InterfaceC3941oOooO0 OooO0o;
    public InputStream OooO0o0;
    public InterfaceC4504ooOO00Oo OooO0oO;
    public long OooO0oo;
    public String OooOO0;
    public boolean OooOO0O;
    public String OooOO0o;

    public C3590oOOOO0O(C3636oOOOoo00 c3636oOOOoo00) {
        this.OooO00o = c3636oOOOoo00;
    }

    public static C3590oOOOO0O OooO0Oo(C3636oOOOoo00 c3636oOOOoo00) {
        return new C3590oOOOO0O(c3636oOOOoo00);
    }

    public final boolean OooO() {
        int i = this.OooO;
        return i >= 200 && i < 300;
    }

    public final boolean OooO00o(C3588oOOOO00 c3588oOOOO00) throws IllegalAccessException, IOException {
        if (this.OooO != 416 && !OooO0oo(c3588oOOOO00)) {
            return false;
        }
        if (c3588oOOOO00 != null) {
            OooOO0();
        }
        OooO0o();
        this.OooO00o.Oooo0O0(0L);
        this.OooO00o.o000oOoO(0L);
        InterfaceC4504ooOO00Oo interfaceC4504ooOO00OoOooO0OO = C3213oO00OoOo.OooO0Oo().OooO0OO();
        this.OooO0oO = interfaceC4504ooOO00OoOooO0OO;
        interfaceC4504ooOO00OoOooO0OO.OooO0oo(this.OooO00o);
        InterfaceC4504ooOO00Oo interfaceC4504ooOO00OoOooO0Oo = C1737hF.OooO0Oo(this.OooO0oO, this.OooO00o);
        this.OooO0oO = interfaceC4504ooOO00OoOooO0Oo;
        this.OooO = interfaceC4504ooOO00OoOooO0Oo.OooOOo();
        return true;
    }

    public final void OooO0O0(InterfaceC3941oOooO0 interfaceC3941oOooO0) {
        InterfaceC4504ooOO00Oo interfaceC4504ooOO00Oo = this.OooO0oO;
        if (interfaceC4504ooOO00Oo != null) {
            try {
                interfaceC4504ooOO00Oo.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        InputStream inputStream = this.OooO0o0;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        if (interfaceC3941oOooO0 != null) {
            try {
                try {
                    OooOOO(interfaceC3941oOooO0);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } catch (Throwable th) {
                try {
                    interfaceC3941oOooO0.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                throw th;
            }
        }
        if (interfaceC3941oOooO0 != null) {
            try {
                interfaceC3941oOooO0.close();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    public final String OooO0OO(InputStream inputStream) throws Throwable {
        StringBuilder sb = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (IOException unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException | NullPointerException unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException | NullPointerException unused3) {
                }
            } catch (IOException unused4) {
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return sb.toString();
    }

    public final void OooO0o() {
        File file = new File(this.OooOO0o);
        if (file.exists()) {
            file.delete();
        }
    }

    public final void OooO0o0() {
        C3588oOOOO00 c3588oOOOO00 = new C3588oOOOO00();
        c3588oOOOO00.OooOOO0(this.OooO00o.OooOOo());
        c3588oOOOO00.OooOOOo(this.OooO00o.OooOooo());
        c3588oOOOO00.OooOO0O(this.OooOO0);
        c3588oOOOO00.OooO(this.OooO00o.OooOOo0());
        c3588oOOOO00.OooOO0o(this.OooO00o.OooOo00());
        c3588oOOOO00.OooOO0(this.OooO00o.OooOOoo());
        c3588oOOOO00.OooOOOO(this.OooO0oo);
        c3588oOOOO00.OooOOO(System.currentTimeMillis());
        C3213oO00OoOo.OooO0Oo().OooO0O0().OooO0O0(c3588oOOOO00);
    }

    public final C3588oOOOO00 OooO0oO() {
        return C3213oO00OoOo.OooO0Oo().OooO0O0().OooO0o0(this.OooO00o.OooOOo());
    }

    public final boolean OooO0oo(C3588oOOOO00 c3588oOOOO00) {
        return (this.OooOO0 == null || c3588oOOOO00 == null || c3588oOOOO00.OooO0OO() == null || c3588oOOOO00.OooO0OO().equals(this.OooOO0)) ? false : true;
    }

    public final void OooOO0() {
        C3213oO00OoOo.OooO0Oo().OooO0O0().remove(this.OooO00o.OooOOo());
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0216 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:10:0x0022, B:12:0x002a, B:19:0x0041, B:21:0x0063, B:23:0x0069, B:24:0x007c, B:25:0x008a, B:27:0x00a1, B:30:0x00aa, B:32:0x00b2, B:33:0x00b6, B:37:0x00d8, B:39:0x00de, B:40:0x0105, B:42:0x0114, B:43:0x0117, B:45:0x011d, B:46:0x012a, B:49:0x0130, B:50:0x0133, B:53:0x013d, B:56:0x0147, B:58:0x015e, B:60:0x0164, B:62:0x016e, B:64:0x0178, B:65:0x017b, B:67:0x0185, B:69:0x018f, B:70:0x019a, B:73:0x01a4, B:76:0x01ae, B:78:0x01b8, B:80:0x01d4, B:82:0x01dd, B:85:0x0201, B:87:0x020b, B:89:0x0212, B:91:0x0216, B:92:0x0219), top: B:97:0x001c }] */
    public C1080Tm OooOO0O() {
        C1080Tm c1080Tm = new C1080Tm();
        EnumC5317uv enumC5317uvOooOoo0 = this.OooO00o.OooOoo0();
        EnumC5317uv enumC5317uv = EnumC5317uv.CANCELLED;
        if (enumC5317uvOooOoo0 == enumC5317uv) {
            c1080Tm.OooO0o0(true);
            return c1080Tm;
        }
        EnumC5317uv enumC5317uvOooOoo1 = this.OooO00o.OooOoo0();
        EnumC5317uv enumC5317uv2 = EnumC5317uv.PAUSED;
        try {
            if (enumC5317uvOooOoo1 == enumC5317uv2) {
                c1080Tm.OooO0oO(true);
                return c1080Tm;
            }
            try {
                if (this.OooO00o.OooOo0o() != null) {
                    this.OooO0O0 = new HandlerC1568ei(this.OooO00o.OooOo0o());
                }
                this.OooOO0o = C1737hF.OooO0o0(this.OooO00o.OooOOo0(), this.OooO00o.OooOo00());
                File file = new File(this.OooOO0o);
                C3588oOOOO00 c3588oOOOO00OooO0oO = OooO0oO();
                C3588oOOOO00 c3588oOOOO00 = null;
                if (c3588oOOOO00OooO0oO != null) {
                    if (file.exists()) {
                        this.OooO00o.o000oOoO(c3588oOOOO00OooO0oO.OooO0oO());
                        this.OooO00o.Oooo0O0(c3588oOOOO00OooO0oO.OooO0O0());
                    } else {
                        OooOO0();
                        this.OooO00o.Oooo0O0(0L);
                        this.OooO00o.o000oOoO(0L);
                        c3588oOOOO00OooO0oO = null;
                    }
                }
                InterfaceC4504ooOO00Oo interfaceC4504ooOO00OoOooO0OO = C3213oO00OoOo.OooO0Oo().OooO0OO();
                this.OooO0oO = interfaceC4504ooOO00OoOooO0OO;
                interfaceC4504ooOO00OoOooO0OO.OooO0oo(this.OooO00o);
                if (this.OooO00o.OooOoo0() == enumC5317uv) {
                    c1080Tm.OooO0o0(true);
                } else if (this.OooO00o.OooOoo0() == enumC5317uv2) {
                    c1080Tm.OooO0oO(true);
                } else {
                    InterfaceC4504ooOO00Oo interfaceC4504ooOO00OoOooO0Oo = C1737hF.OooO0Oo(this.OooO0oO, this.OooO00o);
                    this.OooO0oO = interfaceC4504ooOO00OoOooO0Oo;
                    this.OooO = interfaceC4504ooOO00OoOooO0Oo.OooOOo();
                    this.OooOO0 = this.OooO0oO.OooO0O0(C3217oO00o.OooO0OO);
                    if (!OooO00o(c3588oOOOO00OooO0oO)) {
                        c3588oOOOO00 = c3588oOOOO00OooO0oO;
                    }
                    if (OooO()) {
                        OooOOO0();
                        this.OooO0oo = this.OooO00o.OooOooO();
                        if (!this.OooOO0O) {
                            OooO0o();
                        }
                        if (this.OooO0oo == 0) {
                            long jOooOoO0 = this.OooO0oO.OooOoO0();
                            this.OooO0oo = jOooOoO0;
                            this.OooO00o.o000oOoO(jOooOoO0);
                        }
                        if (this.OooOO0O && c3588oOOOO00 == null) {
                            OooO0o0();
                        }
                        if (this.OooO00o.OooOoo0() != enumC5317uv) {
                            if (this.OooO00o.OooOoo0() != enumC5317uv2) {
                                this.OooO00o.OooOO0();
                                this.OooO0o0 = this.OooO0oO.OooOOO0();
                                byte[] bArr = new byte[4096];
                                if (!file.exists() && (file.getParentFile() == null || file.getParentFile().exists() || file.getParentFile().mkdirs())) {
                                    file.createNewFile();
                                }
                                this.OooO0o = C3946oOooO0O0.OooO0Oo(file);
                                if (this.OooOO0O && this.OooO00o.OooOOoo() != 0) {
                                    this.OooO0o.OooO0OO(this.OooO00o.OooOOoo());
                                }
                                if (this.OooO00o.OooOoo0() != enumC5317uv) {
                                    if (this.OooO00o.OooOoo0() != enumC5317uv2) {
                                        while (true) {
                                            int i = this.OooO0o0.read(bArr, 0, 4096);
                                            if (i == -1) {
                                                C1737hF.OooO0oo(this.OooOO0o, C1737hF.OooO0OO(this.OooO00o.OooOOo0(), this.OooO00o.OooOo00()));
                                                c1080Tm.OooO0oo(true);
                                                if (this.OooOO0O) {
                                                    OooOO0();
                                                }
                                                OooO0O0(this.OooO0o);
                                                return c1080Tm;
                                            }
                                            this.OooO0o.OooO(bArr, 0, i);
                                            C3636oOOOoo00 c3636oOOOoo00 = this.OooO00o;
                                            c3636oOOOoo00.Oooo0O0(c3636oOOOoo00.OooOOoo() + ((long) i));
                                            OooOO0o();
                                            OooOOOO(this.OooO0o);
                                            if (this.OooO00o.OooOoo0() != EnumC5317uv.CANCELLED) {
                                                if (this.OooO00o.OooOoo0() == EnumC5317uv.PAUSED) {
                                                    OooOOO(this.OooO0o);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            c1080Tm.OooO0oO(true);
                        }
                        c1080Tm.OooO0o0(true);
                    } else {
                        C3820oOoO0ooO c3820oOoO0ooO = new C3820oOoO0ooO();
                        c3820oOoO0ooO.OooOO0O(true);
                        c3820oOoO0ooO.OooOO0o(OooO0OO(this.OooO0oO.OooO00o()));
                        c3820oOoO0ooO.OooO(this.OooO0oO.OooOO0O());
                        c3820oOoO0ooO.OooOO0(this.OooO);
                        c1080Tm.OooO0o(c3820oOoO0ooO);
                    }
                }
                OooO0O0(this.OooO0o);
                return c1080Tm;
            } catch (IOException e) {
                e = e;
                if (!this.OooOO0O) {
                    OooO0o();
                }
                C3820oOoO0ooO c3820oOoO0ooO2 = new C3820oOoO0ooO();
                c3820oOoO0ooO2.OooO0oO(true);
                c3820oOoO0ooO2.OooO0oo(e);
                c1080Tm.OooO0o(c3820oOoO0ooO2);
            } catch (IllegalAccessException e2) {
                e = e2;
                if (!this.OooOO0O) {
                    OooO0o();
                }
                C3820oOoO0ooO c3820oOoO0ooO3 = new C3820oOoO0ooO();
                c3820oOoO0ooO3.OooO0oO(true);
                c3820oOoO0ooO3.OooO0oo(e);
                c1080Tm.OooO0o(c3820oOoO0ooO3);
            }
        } catch (Throwable th) {
            OooO0O0(this.OooO0o);
            throw th;
        }
    }

    public final void OooOO0o() {
        HandlerC1568ei handlerC1568ei;
        if (this.OooO00o.OooOoo0() == EnumC5317uv.CANCELLED || (handlerC1568ei = this.OooO0O0) == null) {
            return;
        }
        handlerC1568ei.obtainMessage(1, new C1493di(this.OooO00o.OooOOoo(), this.OooO0oo)).sendToTarget();
    }

    public final void OooOOO(InterfaceC3941oOooO0 interfaceC3941oOooO0) {
        try {
            interfaceC3941oOooO0.OooO0O0();
            if (this.OooOO0O) {
                C3213oO00OoOo.OooO0Oo().OooO0O0().OooO00o(this.OooO00o.OooOOo(), this.OooO00o.OooOOoo(), System.currentTimeMillis());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public final void OooOOO0() {
        this.OooOO0O = this.OooO == 206;
    }

    public final void OooOOOO(InterfaceC3941oOooO0 interfaceC3941oOooO0) {
        long jOooOOoo = this.OooO00o.OooOOoo();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jOooOOoo - this.OooO0Oo;
        long j2 = jCurrentTimeMillis - this.OooO0OO;
        if (j <= 65536 || j2 <= 2000) {
            return;
        }
        OooOOO(interfaceC3941oOooO0);
        this.OooO0Oo = jOooOOoo;
        this.OooO0OO = jCurrentTimeMillis;
    }
}
