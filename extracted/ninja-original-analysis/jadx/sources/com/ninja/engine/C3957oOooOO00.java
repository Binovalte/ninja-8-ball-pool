package com.ninja.engine;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oOooOO00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3957oOooOO00 implements InterfaceC1367bq<File> {

    @InterfaceC1993ka
    public final File OooO00o;

    @InterfaceC1993ka
    public final EnumC3962oOooOOO0 OooO0O0;

    @InterfaceC0687Ja
    public final InterfaceC4234oo0OO00<File, Boolean> OooO0OO;

    @InterfaceC0687Ja
    public final InterfaceC4234oo0OO00<File, C1736hE> OooO0Oo;
    public final int OooO0o;

    @InterfaceC0687Ja
    public final InterfaceC4244oo0OO0oo<File, IOException, C1736hE> OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO00o */
    @InterfaceC1585eu({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$DirectoryState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
    public static abstract class OooO00o extends OooO0OO {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(@InterfaceC1993ka File file) {
            super(file);
            C4897ooooo0.OooOOOo(file, "rootDir");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO0O0 */
    public final class OooO0O0 extends AbstractC0890OooOoo0<File> {

        @InterfaceC1993ka
        public final ArrayDeque<OooO0OO> OooOo0;

        /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO0O0$OooO00o */
        public final class OooO00o extends OooO00o {
            public boolean OooO0O0;

            @InterfaceC0687Ja
            public File[] OooO0OO;
            public int OooO0Oo;
            public final /* synthetic */ OooO0O0 OooO0o;
            public boolean OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO00o(@InterfaceC1993ka OooO0O0 oooO0O0, File file) {
                super(file);
                C4897ooooo0.OooOOOo(file, "rootDir");
                this.OooO0o = oooO0O0;
            }

            @Override // com.ninja.engine.C3957oOooOO00.OooO0OO
            @InterfaceC0687Ja
            public File OooO0O0() {
                if (!this.OooO0o0 && this.OooO0OO == null) {
                    InterfaceC4234oo0OO00 interfaceC4234oo0OO00 = C3957oOooOO00.this.OooO0OO;
                    if (interfaceC4234oo0OO00 != null && !((Boolean) interfaceC4234oo0OO00.OooOoO(OooO00o())).booleanValue()) {
                        return null;
                    }
                    File[] fileArrListFiles = OooO00o().listFiles();
                    this.OooO0OO = fileArrListFiles;
                    if (fileArrListFiles == null) {
                        InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo = C3957oOooOO00.this.OooO0o0;
                        if (interfaceC4244oo0OO0oo != null) {
                            interfaceC4244oo0OO0oo.Ooooo00(OooO00o(), new C2342o000oOoO(OooO00o(), null, "Cannot list files in a directory", 2, null));
                        }
                        this.OooO0o0 = true;
                    }
                }
                File[] fileArr = this.OooO0OO;
                if (fileArr != null) {
                    int i = this.OooO0Oo;
                    C4897ooooo0.OooOOO0(fileArr);
                    if (i < fileArr.length) {
                        File[] fileArr2 = this.OooO0OO;
                        C4897ooooo0.OooOOO0(fileArr2);
                        int i2 = this.OooO0Oo;
                        this.OooO0Oo = i2 + 1;
                        return fileArr2[i2];
                    }
                }
                if (!this.OooO0O0) {
                    this.OooO0O0 = true;
                    return OooO00o();
                }
                InterfaceC4234oo0OO00 interfaceC4234oo0OO01 = C3957oOooOO00.this.OooO0Oo;
                if (interfaceC4234oo0OO01 != null) {
                    interfaceC4234oo0OO01.OooOoO(OooO00o());
                }
                return null;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO0O0$OooO0O0, reason: collision with other inner class name */
        @InterfaceC1585eu({"SMAP\nFileTreeWalk.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileTreeWalk.kt\nkotlin/io/FileTreeWalk$FileTreeWalkIterator$SingleFileState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,273:1\n1#2:274\n*E\n"})
        public final class C0112OooO0O0 extends OooO0OO {
            public boolean OooO0O0;
            public final /* synthetic */ OooO0O0 OooO0OO;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0112OooO0O0(@InterfaceC1993ka OooO0O0 oooO0O0, File file) {
                super(file);
                C4897ooooo0.OooOOOo(file, "rootFile");
                this.OooO0OO = oooO0O0;
            }

            @Override // com.ninja.engine.C3957oOooOO00.OooO0OO
            @InterfaceC0687Ja
            public File OooO0O0() {
                if (this.OooO0O0) {
                    return null;
                }
                this.OooO0O0 = true;
                return OooO00o();
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO0O0$OooO0OO */
        public final class OooO0OO extends OooO00o {
            public boolean OooO0O0;

            @InterfaceC0687Ja
            public File[] OooO0OO;
            public int OooO0Oo;
            public final /* synthetic */ OooO0O0 OooO0o0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OooO0OO(@InterfaceC1993ka OooO0O0 oooO0O0, File file) {
                super(file);
                C4897ooooo0.OooOOOo(file, "rootDir");
                this.OooO0o0 = oooO0O0;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x007f, code lost:
            
                if (r0.length == 0) goto L31;
             */
            @Override // com.ninja.engine.C3957oOooOO00.OooO0OO
            @InterfaceC0687Ja
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public File OooO0O0() {
                InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo;
                if (!this.OooO0O0) {
                    InterfaceC4234oo0OO00 interfaceC4234oo0OO00 = C3957oOooOO00.this.OooO0OO;
                    if (interfaceC4234oo0OO00 != null && !((Boolean) interfaceC4234oo0OO00.OooOoO(OooO00o())).booleanValue()) {
                        return null;
                    }
                    this.OooO0O0 = true;
                    return OooO00o();
                }
                File[] fileArr = this.OooO0OO;
                if (fileArr != null) {
                    int i = this.OooO0Oo;
                    C4897ooooo0.OooOOO0(fileArr);
                    if (i >= fileArr.length) {
                        InterfaceC4234oo0OO00 interfaceC4234oo0OO01 = C3957oOooOO00.this.OooO0Oo;
                        if (interfaceC4234oo0OO01 != null) {
                            interfaceC4234oo0OO01.OooOoO(OooO00o());
                        }
                        return null;
                    }
                }
                if (this.OooO0OO == null) {
                    File[] fileArrListFiles = OooO00o().listFiles();
                    this.OooO0OO = fileArrListFiles;
                    if (fileArrListFiles == null && (interfaceC4244oo0OO0oo = C3957oOooOO00.this.OooO0o0) != null) {
                        interfaceC4244oo0OO0oo.Ooooo00(OooO00o(), new C2342o000oOoO(OooO00o(), null, "Cannot list files in a directory", 2, null));
                    }
                    File[] fileArr2 = this.OooO0OO;
                    if (fileArr2 != null) {
                        C4897ooooo0.OooOOO0(fileArr2);
                    }
                    InterfaceC4234oo0OO00 interfaceC4234oo0OO02 = C3957oOooOO00.this.OooO0Oo;
                    if (interfaceC4234oo0OO02 != null) {
                        interfaceC4234oo0OO02.OooOoO(OooO00o());
                    }
                    return null;
                }
                File[] fileArr3 = this.OooO0OO;
                C4897ooooo0.OooOOO0(fileArr3);
                int i2 = this.OooO0Oo;
                this.OooO0Oo = i2 + 1;
                return fileArr3[i2];
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO0O0$OooO0Oo, reason: case insensitive filesystem */
        public /* synthetic */ class C3958OooO0Oo {
            public static final /* synthetic */ int[] OooO00o;

            static {
                int[] iArr = new int[EnumC3962oOooOOO0.values().length];
                try {
                    iArr[EnumC3962oOooOOO0.TOP_DOWN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC3962oOooOOO0.BOTTOM_UP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                OooO00o = iArr;
            }
        }

        public OooO0O0() {
            ArrayDeque<OooO0OO> arrayDeque = new ArrayDeque<>();
            this.OooOo0 = arrayDeque;
            if (C3957oOooOO00.this.OooO00o.isDirectory()) {
                arrayDeque.push(OooO0oO(C3957oOooOO00.this.OooO00o));
            } else if (C3957oOooOO00.this.OooO00o.isFile()) {
                arrayDeque.push(new C0112OooO0O0(this, C3957oOooOO00.this.OooO00o));
            } else {
                OooO0O0();
            }
        }

        @Override // com.ninja.engine.AbstractC0890OooOoo0
        public void OooO00o() {
            File fileOooO0oo = OooO0oo();
            if (fileOooO0oo != null) {
                OooO0OO(fileOooO0oo);
            } else {
                OooO0O0();
            }
        }

        public final OooO00o OooO0oO(File file) {
            int i = C3958OooO0Oo.OooO00o[C3957oOooOO00.this.OooO0O0.ordinal()];
            if (i == 1) {
                return new OooO0OO(this, file);
            }
            if (i == 2) {
                return new OooO00o(this, file);
            }
            throw new Y9();
        }

        public final File OooO0oo() {
            while (true) {
                OooO0OO oooO0OOPeek = this.OooOo0.peek();
                if (oooO0OOPeek == null) {
                    return null;
                }
                File fileOooO0O0 = oooO0OOPeek.OooO0O0();
                if (fileOooO0O0 == null) {
                    this.OooOo0.pop();
                } else {
                    if (C4897ooooo0.OooO0oO(fileOooO0O0, oooO0OOPeek.OooO00o()) || !fileOooO0O0.isDirectory() || this.OooOo0.size() >= C3957oOooOO00.this.OooO0o) {
                        return fileOooO0O0;
                    }
                    this.OooOo0.push(OooO0oO(fileOooO0O0));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOooOO00$OooO0OO */
    public static abstract class OooO0OO {

        @InterfaceC1993ka
        public final File OooO00o;

        public OooO0OO(@InterfaceC1993ka File file) {
            C4897ooooo0.OooOOOo(file, "root");
            this.OooO00o = file;
        }

        @InterfaceC1993ka
        public final File OooO00o() {
            return this.OooO00o;
        }

        @InterfaceC0687Ja
        public abstract File OooO0O0();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3957oOooOO00(@InterfaceC1993ka File file, @InterfaceC1993ka EnumC3962oOooOOO0 enumC3962oOooOOO0) {
        this(file, enumC3962oOooOOO0, null, null, null, 0, 32, null);
        C4897ooooo0.OooOOOo(file, "start");
        C4897ooooo0.OooOOOo(enumC3962oOooOOO0, "direction");
    }

    @InterfaceC1993ka
    public final C3957oOooOO00 OooO(int i) {
        if (i > 0) {
            return new C3957oOooOO00(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, i);
        }
        throw new IllegalArgumentException("depth must be positive, but was " + i + '.');
    }

    @InterfaceC1993ka
    public final C3957oOooOO00 OooOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super File, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "function");
        return new C3957oOooOO00(this.OooO00o, this.OooO0O0, interfaceC4234oo0OO00, this.OooO0Oo, this.OooO0o0, this.OooO0o);
    }

    @InterfaceC1993ka
    public final C3957oOooOO00 OooOO0O(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super File, ? super IOException, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "function");
        return new C3957oOooOO00(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, interfaceC4244oo0OO0oo, this.OooO0o);
    }

    @InterfaceC1993ka
    public final C3957oOooOO00 OooOO0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super File, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "function");
        return new C3957oOooOO00(this.OooO00o, this.OooO0O0, this.OooO0OO, interfaceC4234oo0OO00, this.OooO0o0, this.OooO0o);
    }

    @Override // com.ninja.engine.InterfaceC1367bq
    @InterfaceC1993ka
    public Iterator<File> iterator() {
        return new OooO0O0();
    }

    public /* synthetic */ C3957oOooOO00(File file, EnumC3962oOooOOO0 enumC3962oOooOOO0, int i, C3469oOO000oo c3469oOO000oo) {
        this(file, (i & 2) != 0 ? EnumC3962oOooOOO0.TOP_DOWN : enumC3962oOooOOO0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3957oOooOO00(File file, EnumC3962oOooOOO0 enumC3962oOooOOO0, InterfaceC4234oo0OO00<? super File, Boolean> interfaceC4234oo0OO00, InterfaceC4234oo0OO00<? super File, C1736hE> interfaceC4234oo0OO01, InterfaceC4244oo0OO0oo<? super File, ? super IOException, C1736hE> interfaceC4244oo0OO0oo, int i) {
        this.OooO00o = file;
        this.OooO0O0 = enumC3962oOooOOO0;
        this.OooO0OO = interfaceC4234oo0OO00;
        this.OooO0Oo = interfaceC4234oo0OO01;
        this.OooO0o0 = interfaceC4244oo0OO0oo;
        this.OooO0o = i;
    }

    public /* synthetic */ C3957oOooOO00(File file, EnumC3962oOooOOO0 enumC3962oOooOOO0, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, InterfaceC4234oo0OO00 interfaceC4234oo0OO01, InterfaceC4244oo0OO0oo interfaceC4244oo0OO0oo, int i, int i2, C3469oOO000oo c3469oOO000oo) {
        this(file, (i2 & 2) != 0 ? EnumC3962oOooOOO0.TOP_DOWN : enumC3962oOooOOO0, interfaceC4234oo0OO00, interfaceC4234oo0OO01, interfaceC4244oo0OO0oo, (i2 & 32) != 0 ? Integer.MAX_VALUE : i);
    }
}
