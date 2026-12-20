package com.ninja.engine;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC5546yb
public interface InterfaceC2792o0Oo0OOO<E> extends InterfaceC1157Wp<E> {

    /* JADX INFO: renamed from: com.ninja.engine.o0Oo0OOO$OooO00o */
    public static final class OooO00o {
        public static /* synthetic */ void OooO00o(InterfaceC2792o0Oo0OOO interfaceC2792o0Oo0OOO, CancellationException cancellationException, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                cancellationException = null;
            }
            interfaceC2792o0Oo0OOO.OooO0Oo(cancellationException);
        }

        public static /* synthetic */ boolean OooO0O0(InterfaceC2792o0Oo0OOO interfaceC2792o0Oo0OOO, Throwable th, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i & 1) != 0) {
                th = null;
            }
            return interfaceC2792o0Oo0OOO.OooO0OO(th);
        }

        @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.ERROR, message = "Deprecated in the favour of 'trySend' method", replaceWith = @InterfaceC0661Il(expression = "trySend(element).isSuccess", imports = {}))
        public static <E> boolean OooO0OO(@InterfaceC1993ka InterfaceC2792o0Oo0OOO<E> interfaceC2792o0Oo0OOO, E e) {
            return InterfaceC1157Wp.OooO00o.OooO0OO(interfaceC2792o0Oo0OOO, e);
        }
    }

    @InterfaceC3495oOO0O0o(level = EnumC3499oOO0OO0.HIDDEN, message = "Binary compatibility only")
    /* synthetic */ boolean OooO0OO(Throwable th);

    void OooO0Oo(@InterfaceC0687Ja CancellationException cancellationException);

    @InterfaceC1993ka
    InterfaceC1132Vk<E> Oooo0o0();
}
