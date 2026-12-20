package androidx.lifecycle;

import com.ninja.engine.C3469oOO000oo;
import com.ninja.engine.C4897ooooo0;
import com.ninja.engine.InterfaceC0687Ja;
import com.ninja.engine.InterfaceC1105Um;
import com.ninja.engine.InterfaceC1993ka;
import com.ninja.engine.InterfaceC2874o0o0000O;
import com.ninja.engine.InterfaceC4832oooo000O;
import com.ninja.engine.InterfaceC5202t0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: androidx.lifecycle.OooO0oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0265OooO0oo {

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    @InterfaceC1993ka
    public AtomicReference<Object> OooO00o = new AtomicReference<>();

    /* JADX INFO: renamed from: androidx.lifecycle.OooO0oo$OooO00o */
    public enum OooO00o {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;


        @InterfaceC1993ka
        public static final C0018OooO00o Companion = new C0018OooO00o(null);

        /* JADX INFO: renamed from: androidx.lifecycle.OooO0oo$OooO00o$OooO00o, reason: collision with other inner class name */
        public static final class C0018OooO00o {

            /* JADX INFO: renamed from: androidx.lifecycle.OooO0oo$OooO00o$OooO00o$OooO00o, reason: collision with other inner class name */
            public /* synthetic */ class C0019OooO00o {
                public static final /* synthetic */ int[] OooO00o;

                static {
                    int[] iArr = new int[OooO0O0.values().length];
                    try {
                        iArr[OooO0O0.CREATED.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[OooO0O0.STARTED.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[OooO0O0.RESUMED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[OooO0O0.DESTROYED.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[OooO0O0.INITIALIZED.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    OooO00o = iArr;
                }
            }

            public C0018OooO00o() {
            }

            @InterfaceC4832oooo000O
            @InterfaceC0687Ja
            public final OooO00o OooO00o(@InterfaceC1993ka OooO0O0 oooO0O0) {
                C4897ooooo0.OooOOOo(oooO0O0, "state");
                int i = C0019OooO00o.OooO00o[oooO0O0.ordinal()];
                if (i == 1) {
                    return OooO00o.ON_DESTROY;
                }
                if (i == 2) {
                    return OooO00o.ON_STOP;
                }
                if (i != 3) {
                    return null;
                }
                return OooO00o.ON_PAUSE;
            }

            @InterfaceC4832oooo000O
            @InterfaceC0687Ja
            public final OooO00o OooO0O0(@InterfaceC1993ka OooO0O0 oooO0O0) {
                C4897ooooo0.OooOOOo(oooO0O0, "state");
                int i = C0019OooO00o.OooO00o[oooO0O0.ordinal()];
                if (i == 1) {
                    return OooO00o.ON_STOP;
                }
                if (i == 2) {
                    return OooO00o.ON_PAUSE;
                }
                if (i != 4) {
                    return null;
                }
                return OooO00o.ON_DESTROY;
            }

            @InterfaceC4832oooo000O
            @InterfaceC0687Ja
            public final OooO00o OooO0OO(@InterfaceC1993ka OooO0O0 oooO0O0) {
                C4897ooooo0.OooOOOo(oooO0O0, "state");
                int i = C0019OooO00o.OooO00o[oooO0O0.ordinal()];
                if (i == 1) {
                    return OooO00o.ON_START;
                }
                if (i == 2) {
                    return OooO00o.ON_RESUME;
                }
                if (i != 5) {
                    return null;
                }
                return OooO00o.ON_CREATE;
            }

            @InterfaceC4832oooo000O
            @InterfaceC0687Ja
            public final OooO00o OooO0Oo(@InterfaceC1993ka OooO0O0 oooO0O0) {
                C4897ooooo0.OooOOOo(oooO0O0, "state");
                int i = C0019OooO00o.OooO00o[oooO0O0.ordinal()];
                if (i == 1) {
                    return OooO00o.ON_CREATE;
                }
                if (i == 2) {
                    return OooO00o.ON_START;
                }
                if (i != 3) {
                    return null;
                }
                return OooO00o.ON_RESUME;
            }

            public /* synthetic */ C0018OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.OooO0oo$OooO00o$OooO0O0 */
        public /* synthetic */ class OooO0O0 {
            public static final /* synthetic */ int[] OooO00o;

            static {
                int[] iArr = new int[OooO00o.values().length];
                try {
                    iArr[OooO00o.ON_CREATE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OooO00o.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OooO00o.ON_START.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[OooO00o.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[OooO00o.ON_RESUME.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[OooO00o.ON_DESTROY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[OooO00o.ON_ANY.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                OooO00o = iArr;
            }
        }

        @InterfaceC4832oooo000O
        @InterfaceC0687Ja
        public static final OooO00o OooO0Oo(@InterfaceC1993ka OooO0O0 oooO0O0) {
            return Companion.OooO00o(oooO0O0);
        }

        @InterfaceC4832oooo000O
        @InterfaceC0687Ja
        public static final OooO00o OooO0o0(@InterfaceC1993ka OooO0O0 oooO0O0) {
            return Companion.OooO0O0(oooO0O0);
        }

        @InterfaceC4832oooo000O
        @InterfaceC0687Ja
        public static final OooO00o OooO0oo(@InterfaceC1993ka OooO0O0 oooO0O0) {
            return Companion.OooO0OO(oooO0O0);
        }

        @InterfaceC4832oooo000O
        @InterfaceC0687Ja
        public static final OooO00o OooOO0(@InterfaceC1993ka OooO0O0 oooO0O0) {
            return Companion.OooO0Oo(oooO0O0);
        }

        @InterfaceC1993ka
        public final OooO0O0 OooO0o() {
            switch (OooO0O0.OooO00o[ordinal()]) {
                case 1:
                case 2:
                    return OooO0O0.CREATED;
                case 3:
                case 4:
                    return OooO0O0.STARTED;
                case 5:
                    return OooO0O0.RESUMED;
                case 6:
                    return OooO0O0.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.OooO0oo$OooO0O0 */
    public enum OooO0O0 {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public final boolean OooO0Oo(@InterfaceC1993ka OooO0O0 oooO0O0) {
            C4897ooooo0.OooOOOo(oooO0O0, "state");
            return compareTo(oooO0O0) >= 0;
        }
    }

    @InterfaceC5202t0
    public abstract void OooO00o(@InterfaceC1993ka InterfaceC2874o0o0000O interfaceC2874o0o0000O);

    @InterfaceC1993ka
    @InterfaceC5202t0
    public abstract OooO0O0 OooO0O0();

    @InterfaceC1993ka
    public final AtomicReference<Object> OooO0OO() {
        return this.OooO00o;
    }

    @InterfaceC5202t0
    public abstract void OooO0Oo(@InterfaceC1993ka InterfaceC2874o0o0000O interfaceC2874o0o0000O);

    public final void OooO0o0(@InterfaceC1993ka AtomicReference<Object> atomicReference) {
        C4897ooooo0.OooOOOo(atomicReference, "<set-?>");
        this.OooO00o = atomicReference;
    }
}
