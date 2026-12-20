package com.app.framework.utils;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ShellUtils {
    public static final String COMMAND_EXIT = "exit\n";
    public static final String COMMAND_LINE_END = "\n";
    public static final String COMMAND_SH = "sh";
    public static final String COMMAND_SU = "su";

    public static class CommandResult {
        public int result;
        public String successMsg;

        public CommandResult(int i) {
            this.result = i;
        }

        public CommandResult(int i, String str) {
            this.result = i;
            this.successMsg = str;
        }
    }

    private ShellUtils() {
        throw new AssertionError();
    }

    public static boolean checkRootPermission() {
        return execCommand("echo root", true, false).result == 0;
    }

    public static CommandResult execCommand(String str, boolean z) {
        return execCommand(new String[]{str}, z, true);
    }

    public static CommandResult execCommand(String str, boolean z, boolean z2) {
        return execCommand(new String[]{str}, z, z2);
    }

    public static CommandResult execCommand(List<String> list, boolean z) {
        return execCommand(list == null ? null : (String[]) list.toArray(new String[0]), z, true);
    }

    public static CommandResult execCommand(List<String> list, boolean z, boolean z2) {
        return execCommand(list == null ? null : (String[]) list.toArray(new String[0]), z, z2);
    }

    public static CommandResult execCommand(String[] strArr, boolean z) {
        return execCommand(strArr, z, true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0103  */
    /* JADX WARN: Code duplicated, block: B:108:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[Catch: IOException -> 0x0113, TRY_LEAVE, TryCatch #3 {IOException -> 0x0113, blocks: (B:105:0x010f, B:109:0x0117), top: B:117:0x010f }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0120  */
    /* JADX WARN: Code duplicated, block: B:117:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x00cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a8 A[Catch: IOException -> 0x00ad, TRY_LEAVE, TryCatch #10 {IOException -> 0x00ad, blocks: (B:56:0x00a3, B:58:0x00a8), top: B:123:0x00a3 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5 A[Catch: IOException -> 0x00d1, TRY_LEAVE, TryCatch #4 {IOException -> 0x00d1, blocks: (B:74:0x00cd, B:78:0x00d5), top: B:119:0x00cd }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00f2 A[Catch: IOException -> 0x00ee, TRY_LEAVE, TryCatch #12 {IOException -> 0x00ee, blocks: (B:88:0x00ea, B:92:0x00f2), top: B:125:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:96:0x00fb A[PHI: r1 r2 r7 r8 r9
      0x00fb: PHI (r1v4 int) = (r1v1 int), (r1v2 int), (r1v7 int), (r1v7 int), (r1v7 int) binds: [B:81:0x00dc, B:95:0x00f9, B:61:0x00ae, B:57:0x00a6, B:58:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r2v12 ??) = (r2v9 ??), (r2v10 ??), (r2v15 ??), (r2v15 ??), (r2v15 ??) binds: [B:81:0x00dc, B:95:0x00f9, B:61:0x00ae, B:57:0x00a6, B:58:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r7v17 java.lang.StringBuilder) = 
      (r7v14 java.lang.StringBuilder)
      (r7v15 java.lang.StringBuilder)
      (r7v28 java.lang.StringBuilder)
      (r7v28 java.lang.StringBuilder)
      (r7v28 java.lang.StringBuilder)
     binds: [B:81:0x00dc, B:95:0x00f9, B:61:0x00ae, B:57:0x00a6, B:58:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r8v13 ??) = (r8v10 ??), (r8v11 ??), (r8v16 ??), (r8v16 ??), (r8v16 ??) binds: [B:81:0x00dc, B:95:0x00f9, B:61:0x00ae, B:57:0x00a6, B:58:0x00a8] A[DONT_GENERATE, DONT_INLINE]
      0x00fb: PHI (r9v16 'e' ??) = (r9v10 'e' ??), (r9v13 'e' ??), (r9v22 'e' ??), (r9v21 'e' ??), (r9v21 'e' ??) binds: [B:81:0x00dc, B:95:0x00f9, B:61:0x00ae, B:57:0x00a6, B:58:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.DataOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [com.app.framework.utils.ShellUtils$CommandResult] */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Process] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v27, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.BufferedReader] */
    public static CommandResult execCommand(String[] strArr, boolean z, boolean e) throws Throwable {
        ?? r8;
        ?? r2;
        Exception e2;
        StringBuilder sb;
        IOException e3;
        ?? r0 = 0;
        ?? r1 = 0;
        int iWaitFor = -1;
        if (strArr != null) {
            ?? length = strArr.length;
            try {
                if (length != 0) {
                    try {
                        z = Runtime.getRuntime().exec(z != 0 ? COMMAND_SU : COMMAND_SH);
                        try {
                            length = new DataOutputStream(z.getOutputStream());
                            try {
                                try {
                                    for (String str : strArr) {
                                        if (str != null) {
                                            length.write(str.getBytes());
                                            length.writeBytes(COMMAND_LINE_END);
                                            length.flush();
                                        }
                                    }
                                    length.writeBytes(COMMAND_EXIT);
                                    length.flush();
                                    iWaitFor = z.waitFor();
                                    try {
                                        if (e != 0) {
                                            sb = new StringBuilder();
                                            try {
                                                e = new BufferedReader(new InputStreamReader(z.getInputStream()));
                                                while (true) {
                                                    try {
                                                        String line = e.readLine();
                                                        e = e;
                                                        if (line == null) {
                                                            break;
                                                        }
                                                        sb.append(line + COMMAND_LINE_END);
                                                    } catch (IOException e4) {
                                                        e3 = e4;
                                                        e3.printStackTrace();
                                                        if (length != 0) {
                                                            try {
                                                                length.close();
                                                                if (e != 0) {
                                                                    e.close();
                                                                }
                                                            } catch (IOException e5) {
                                                                e = e5;
                                                                e.printStackTrace();
                                                                if (z != 0) {
                                                                    z.destroy();
                                                                }
                                                                z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                                                                return z;
                                                            }
                                                        } else if (e != 0) {
                                                            e.close();
                                                        }
                                                        if (z != 0) {
                                                        }
                                                        z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                                                        return z;
                                                    } catch (Exception e6) {
                                                        e2 = e6;
                                                        e2.printStackTrace();
                                                        if (length != 0) {
                                                            try {
                                                                length.close();
                                                                if (e != 0) {
                                                                    e.close();
                                                                }
                                                            } catch (IOException e7) {
                                                                e = e7;
                                                                e.printStackTrace();
                                                                if (z != 0) {
                                                                    z.destroy();
                                                                }
                                                                z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                                                                return z;
                                                            }
                                                        } else if (e != 0) {
                                                            e.close();
                                                        }
                                                        if (z != 0) {
                                                        }
                                                        z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                                                        return z;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        r1 = e;
                                                        r2 = length;
                                                        r8 = z;
                                                        if (r2 != 0) {
                                                            try {
                                                                r2.close();
                                                                if (r1 != 0) {
                                                                    r1.close();
                                                                }
                                                            } catch (IOException e8) {
                                                                e8.printStackTrace();
                                                                if (r8 == 0) {
                                                                    throw th;
                                                                }
                                                                r8.destroy();
                                                                throw th;
                                                            }
                                                        } else if (r1 != 0) {
                                                            r1.close();
                                                        }
                                                        if (r8 == 0) {
                                                            throw th;
                                                        }
                                                        r8.destroy();
                                                        throw th;
                                                    }
                                                }
                                                length.close();
                                                if (e != 0) {
                                                    e.close();
                                                }
                                            } catch (IOException e9) {
                                                e3 = e9;
                                                e = 0;
                                            } catch (Exception e10) {
                                                e2 = e10;
                                                e = 0;
                                            }
                                            z.destroy();
                                            z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                                            return z;
                                        }
                                        sb = null;
                                        e = 0;
                                        length.close();
                                        if (e != 0) {
                                            e.close();
                                        }
                                    } catch (IOException e11) {
                                        e = e11;
                                        e.printStackTrace();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    r2 = length;
                                    r8 = z;
                                    if (r2 != 0) {
                                        r2.close();
                                        if (r1 != 0) {
                                            r1.close();
                                        }
                                    } else if (r1 != 0) {
                                        r1.close();
                                    }
                                    if (r8 == 0) {
                                        throw th;
                                    }
                                    r8.destroy();
                                    throw th;
                                }
                            } catch (IOException e12) {
                                e3 = e12;
                                sb = null;
                                e = 0;
                            } catch (Exception e13) {
                                e2 = e13;
                                sb = null;
                                e = 0;
                            }
                        } catch (IOException e14) {
                            e = e14;
                            e3 = e;
                            sb = null;
                            e = 0;
                            length = 0;
                            e3.printStackTrace();
                            if (length != 0) {
                                length.close();
                                if (e != 0) {
                                    e.close();
                                }
                            } else if (e != 0) {
                                e.close();
                            }
                            if (z != 0) {
                                z.destroy();
                            }
                            z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                            return z;
                        } catch (Exception e15) {
                            e = e15;
                            e2 = e;
                            sb = null;
                            e = 0;
                            length = 0;
                            e2.printStackTrace();
                            if (length != 0) {
                                length.close();
                                if (e != 0) {
                                    e.close();
                                }
                            } else if (e != 0) {
                                e.close();
                            }
                            if (z != 0) {
                                z.destroy();
                            }
                            z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                            return z;
                        } catch (Throwable th3) {
                            th = th3;
                            e = 0;
                            length = 0;
                            r0 = z;
                            length = length;
                            e = e;
                            z = r0;
                            r1 = e;
                            r2 = length;
                            r8 = z;
                            if (r2 != 0) {
                                r2.close();
                                if (r1 != 0) {
                                    r1.close();
                                }
                            } else if (r1 != 0) {
                                r1.close();
                            }
                            if (r8 == 0) {
                                throw th;
                            }
                            r8.destroy();
                            throw th;
                        }
                    } catch (IOException e16) {
                        e = e16;
                        z = 0;
                    } catch (Exception e17) {
                        e = e17;
                        z = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        e = 0;
                        length = 0;
                        z = r0;
                        r1 = e;
                        r2 = length;
                        r8 = z;
                        if (r2 != 0) {
                            r2.close();
                            if (r1 != 0) {
                                r1.close();
                            }
                        } else if (r1 != 0) {
                            r1.close();
                        }
                        if (r8 == 0) {
                            throw th;
                        }
                        r8.destroy();
                        throw th;
                    }
                    z.destroy();
                    z = new CommandResult(iWaitFor, sb != null ? sb.toString() : null);
                    return z;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        return new CommandResult(-1, null);
    }
}
