package com.ninja.engine;

import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.ninja.engine.oO0oooOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3446oO0oooOO {
    public static boolean OooO = false;

    @InterfaceC1993ka
    public static final C3446oO0oooOO OooO00o;

    @InterfaceC1993ka
    public static final String OooO0O0 = "Coroutine creation stacktrace";

    @InterfaceC1993ka
    public static final SimpleDateFormat OooO0OO;

    @InterfaceC0687Ja
    public static Thread OooO0Oo;

    @InterfaceC1993ka
    public static final /* synthetic */ C3800oOo00oo0 OooO0o;

    @InterfaceC1993ka
    public static final C3223oO00o0O<OooO00o<?>, Boolean> OooO0o0;
    public static final /* synthetic */ AtomicLongFieldUpdater OooO0oO;

    @InterfaceC1993ka
    public static final ReentrantReadWriteLock OooO0oo;
    public static boolean OooOO0;

    @InterfaceC0687Ja
    public static final InterfaceC4234oo0OO00<Boolean, C1736hE> OooOO0O;

    @InterfaceC1993ka
    public static final C3223oO00o0O<InterfaceC3365oO0o0O, C3443oO0ooOO0> OooOO0o;
    private static volatile int installations;

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO00o */
    public static final class OooO00o<T> implements InterfaceC3787oOo00OOO<T>, InterfaceC3365oO0o0O {

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final InterfaceC3787oOo00OOO<T> OooOOoo;

        @InterfaceC0687Ja
        public final InterfaceC3365oO0o0O OooOo0;

        @InterfaceC1993ka
        @InterfaceC4816oooOoo0
        public final C3443oO0ooOO0 OooOo00;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, @InterfaceC1993ka C3443oO0ooOO0 c3443oO0ooOO0, @InterfaceC0687Ja InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
            this.OooOOoo = interfaceC3787oOo00OOO;
            this.OooOo00 = c3443oO0ooOO0;
            this.OooOo0 = interfaceC3365oO0o0O;
        }

        @Override // com.ninja.engine.InterfaceC3787oOo00OOO
        @InterfaceC1993ka
        public InterfaceC3333oO0OoO OooO() {
            return this.OooOOoo.OooO();
        }

        @Override // com.ninja.engine.InterfaceC3365oO0o0O
        @InterfaceC0687Ja
        public InterfaceC3365oO0o0O OooOo00() {
            InterfaceC3365oO0o0O interfaceC3365oO0o0O = this.OooOo0;
            if (interfaceC3365oO0o0O != null) {
                return interfaceC3365oO0o0O.OooOo00();
            }
            return null;
        }

        @Override // com.ninja.engine.InterfaceC3787oOo00OOO
        public void OooOo0O(@InterfaceC1993ka Object obj) {
            C3446oO0oooOO.OooO00o.OooOooo(this);
            this.OooOOoo.OooOo0O(obj);
        }

        @Override // com.ninja.engine.InterfaceC3365oO0o0O
        @InterfaceC0687Ja
        public StackTraceElement Oooo0OO() {
            InterfaceC3365oO0o0O interfaceC3365oO0o0O = this.OooOo0;
            if (interfaceC3365oO0o0O != null) {
                return interfaceC3365oO0o0O.Oooo0OO();
            }
            return null;
        }

        @InterfaceC1993ka
        public String toString() {
            return this.OooOOoo.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0O0 */
    public static final class OooO0O0 extends O000OO0O implements InterfaceC4234oo0OO00<OooO00o<?>, C3437oO0ooO> {
        public OooO0O0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C3437oO0ooO OooOoO(@InterfaceC1993ka OooO00o<?> oooO00o) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO0OO;
            if (C3446oO0oooOO.OooO00o.OooOoO0(oooO00o) || (interfaceC3333oO0OoOOooO0OO = oooO00o.OooOo00.OooO0OO()) == null) {
                return null;
            }
            return new C3437oO0ooO(oooO00o.OooOo00, interfaceC3333oO0OoOOooO0OO);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0OO */
    public static final class OooO0OO<R> extends O000OO0O implements InterfaceC4234oo0OO00<OooO00o<?>, R> {
        public final /* synthetic */ InterfaceC4244oo0OO0oo<OooO00o<?>, InterfaceC3333oO0OoO, R> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OooO0OO(InterfaceC4244oo0OO0oo<? super OooO00o<?>, ? super InterfaceC3333oO0OoO, ? extends R> interfaceC4244oo0OO0oo) {
            super(1);
            this.OooOo00 = interfaceC4244oo0OO0oo;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final R OooOoO(@InterfaceC1993ka OooO00o<?> oooO00o) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO0OO;
            if (C3446oO0oooOO.OooO00o.OooOoO0(oooO00o) || (interfaceC3333oO0OoOOooO0OO = oooO00o.OooOo00.OooO0OO()) == null) {
                return null;
            }
            return this.OooOo00.Ooooo00(oooO00o, interfaceC3333oO0OoOOooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0Oo, reason: case insensitive filesystem */
    public static final class C3447OooO0Oo<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C3187oO00O0o.OooOO0o(Long.valueOf(((OooO00o) t).OooOo00.OooO0O0), Long.valueOf(((OooO00o) t2).OooOo00.OooO0O0));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0o */
    public static final class OooO0o<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C3187oO00O0o.OooOO0o(Long.valueOf(((OooO00o) t).OooOo00.OooO0O0), Long.valueOf(((OooO00o) t2).OooOo00.OooO0O0));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0o0, reason: case insensitive filesystem */
    public static final class C3448OooO0o0 extends O000OO0O implements InterfaceC4234oo0OO00<OooO00o<?>, Boolean> {
        public static final C3448OooO0o0 OooOo00 = new C3448OooO0o0();

        public C3448OooO0o0() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final Boolean OooOoO(@InterfaceC1993ka OooO00o<?> oooO00o) {
            return Boolean.valueOf(!C3446oO0oooOO.OooO00o.OooOoO0(oooO00o));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0oO, reason: case insensitive filesystem */
    public static final class C3449OooO0oO extends O000OO0O implements InterfaceC4234oo0OO00<OooO00o<?>, C3794oOo00o00> {
        public C3449OooO0oO() {
            super(1);
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final C3794oOo00o00 OooOoO(@InterfaceC1993ka OooO00o<?> oooO00o) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO0OO;
            if (C3446oO0oooOO.OooO00o.OooOoO0(oooO00o) || (interfaceC3333oO0OoOOooO0OO = oooO00o.OooOo00.OooO0OO()) == null) {
                return null;
            }
            return new C3794oOo00o00(oooO00o.OooOo00, interfaceC3333oO0OoOOooO0OO);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0oooOO$OooO0oo, reason: case insensitive filesystem */
    public static final class C3450OooO0oo extends O000OO0O implements InterfaceC4236oo0OO00o<C1736hE> {
        public static final C3450OooO0oo OooOo00 = new C3450OooO0oo();

        public C3450OooO0oo() {
            super(0);
        }

        public final void OooO0OO() {
            C3446oO0oooOO.OooOO0o.OooOO0o();
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        public /* bridge */ /* synthetic */ C1736hE OooOO0O() {
            OooO0OO();
            return C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.ninja.engine.oOo00oo0] */
    static {
        C3446oO0oooOO c3446oO0oooOO = new C3446oO0oooOO();
        OooO00o = c3446oO0oooOO;
        OooO0OO = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        OooO0o0 = new C3223oO00o0O<>(false, 1, null);
        final long j = 0;
        OooO0o = new Object(j) { // from class: com.ninja.engine.oOo00oo0
            volatile long sequenceNumber;

            {
                this.sequenceNumber = j;
            }
        };
        OooO0oo = new ReentrantReadWriteLock();
        OooO = true;
        OooOO0 = true;
        OooOO0O = c3446oO0oooOO.OooOo00();
        OooOO0o = new C3223oO00o0O<>(true);
        OooO0oO = AtomicLongFieldUpdater.newUpdater(C3800oOo00oo0.class, "sequenceNumber");
    }

    public final <R> List<R> OooO(InterfaceC4244oo0OO0oo<? super OooO00o<?>, ? super InterfaceC3333oO0OoO, ? extends R> interfaceC4244oo0OO0oo) {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (!c3446oO0oooOO.OooOoO()) {
                throw new IllegalStateException("Debug probes are not installed".toString());
            }
            List<R> listO00O0o = C1911jq.o00O0o(C1911jq.o000OoO(C1911jq.o00O0O0(C3124o0ooooo0.o000O0o0(c3446oO0oooOO.OooOOo0()), new C3447OooO0Oo()), new OooO0OO(interfaceC4244oo0OO0oo)));
            C4631ooOoO000.OooO0Oo(1);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            C4631ooOoO000.OooO0OO(1);
            return listO00O0o;
        } catch (Throwable th) {
            C4631ooOoO000.OooO0Oo(1);
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            C4631ooOoO000.OooO0OO(1);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0084 A[LOOP:0: B:10:0x007e->B:12:0x0084, LOOP_END] */
    public final void OooO0Oo(InterfaceC4709oooO interfaceC4709oooO, Map<InterfaceC4709oooO, C3443oO0ooOO0> map, StringBuilder sb, String str) {
        StringBuilder sb2;
        Iterator<InterfaceC4709oooO> it;
        C3443oO0ooOO0 c3443oO0ooOO0 = map.get(interfaceC4709oooO);
        if (c3443oO0ooOO0 == null) {
            if (!(interfaceC4709oooO instanceof C0852Oo)) {
                sb.append(str + OooOOo(interfaceC4709oooO) + '\n');
                sb2 = new StringBuilder();
            }
            it = interfaceC4709oooO.OooOoOO().iterator();
            while (it.hasNext()) {
                OooO0Oo(it.next(), map, sb, str);
            }
        }
        StackTraceElement stackTraceElement = (StackTraceElement) C3124o0ooooo0.o00O00oO(c3443oO0ooOO0.OooO0oo());
        sb.append(str + OooOOo(interfaceC4709oooO) + ", continuation is " + c3443oO0ooOO0.OooO0oO() + " at line " + stackTraceElement + '\n');
        sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append('\t');
        str = sb2.toString();
        it = interfaceC4709oooO.OooOoOO().iterator();
        while (it.hasNext()) {
            OooO0Oo(it.next(), map, sb, str);
        }
    }

    public final void OooO0o(@InterfaceC1993ka PrintStream printStream) {
        synchronized (printStream) {
            OooO00o.OooOO0(printStream);
            C1736hE c1736hE = C1736hE.OooO00o;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> InterfaceC3787oOo00OOO<T> OooO0o0(InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO, Pu pu) {
        if (!OooOoO()) {
            return interfaceC3787oOo00OOO;
        }
        OooO00o<?> oooO00o = new OooO00o<>(interfaceC3787oOo00OOO, new C3443oO0ooOO0(interfaceC3787oOo00OOO.OooO(), pu, OooO0oO.incrementAndGet(OooO0o)), pu);
        C3223oO00o0O<OooO00o<?>, Boolean> c3223oO00o0O = OooO0o0;
        c3223oO00o0O.put(oooO00o, Boolean.TRUE);
        if (!OooOoO()) {
            c3223oO00o0O.clear();
        }
        return oooO00o;
    }

    @InterfaceC1993ka
    public final List<C3437oO0ooO> OooO0oO() {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (!c3446oO0oooOO.OooOoO()) {
                throw new IllegalStateException("Debug probes are not installed".toString());
            }
            List<C3437oO0ooO> listO00O0o = C1911jq.o00O0o(C1911jq.o000OoO(C1911jq.o00O0O0(C3124o0ooooo0.o000O0o0(c3446oO0oooOO.OooOOo0()), new C3447OooO0Oo()), new OooO0O0()));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return listO00O0o;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @InterfaceC1993ka
    public final Object[] OooO0oo() {
        String strO0000OoO;
        List<C3437oO0ooO> listOooO0oO = OooO0oO();
        int size = listOooO0oO.size();
        ArrayList arrayList = new ArrayList(size);
        ArrayList arrayList2 = new ArrayList(size);
        ArrayList arrayList3 = new ArrayList(size);
        for (C3437oO0ooO c3437oO0ooO : listOooO0oO) {
            InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO00o = c3437oO0ooO.OooO00o();
            C4588ooOOoOoo c4588ooOOoOoo = (C4588ooOOoOoo) interfaceC3333oO0OoOOooO00o.OooO0O0(C4588ooOOoOoo.OooOo0);
            Long lValueOf = null;
            String strOooo = (c4588ooOOoOoo == null || (strO0000OoO = c4588ooOOoOoo.o0000OoO()) == null) ? null : Oooo(strO0000OoO);
            AbstractC3343oO0Ooo abstractC3343oO0Ooo = (AbstractC3343oO0Ooo) interfaceC3333oO0OoOOooO00o.OooO0O0(AbstractC3343oO0Ooo.OooOo00);
            String strOooo2 = abstractC3343oO0Ooo != null ? Oooo(abstractC3343oO0Ooo) : null;
            StringBuilder sb = new StringBuilder();
            sb.append("\n                {\n                    \"name\": ");
            sb.append(strOooo);
            sb.append(",\n                    \"id\": ");
            C3360oO0o000 c3360oO0o000 = (C3360oO0o000) interfaceC3333oO0OoOOooO00o.OooO0O0(C3360oO0o000.OooOo0);
            if (c3360oO0o000 != null) {
                lValueOf = Long.valueOf(c3360oO0o000.o0000OoO());
            }
            sb.append(lValueOf);
            sb.append(",\n                    \"dispatcher\": ");
            sb.append(strOooo2);
            sb.append(",\n                    \"sequenceNumber\": ");
            sb.append(c3437oO0ooO.OooO0o());
            sb.append(",\n                    \"state\": \"");
            sb.append(c3437oO0ooO.OooO0oO());
            sb.append("\"\n                } \n                ");
            arrayList3.add(C1841iw.OooOOOo(sb.toString()));
            arrayList2.add(c3437oO0ooO.OooO0Oo());
            arrayList.add(c3437oO0ooO.OooO0o0());
        }
        String str = '[' + C3124o0ooooo0.o00OO00o(arrayList3, null, null, null, 0, null, null, 63, null) + ']';
        Object[] array = arrayList.toArray(new Thread[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Object[] array2 = arrayList2.toArray(new InterfaceC3365oO0o0O[0]);
        if (array2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Object[] array3 = listOooO0oO.toArray(new C3437oO0ooO[0]);
        if (array3 != null) {
            return new Object[]{str, array, array2, array3};
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public final void OooOO0(PrintStream printStream) {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (!c3446oO0oooOO.OooOoO()) {
                throw new IllegalStateException("Debug probes are not installed".toString());
            }
            printStream.print("Coroutines dump " + OooO0OO.format(Long.valueOf(System.currentTimeMillis())));
            for (OooO00o oooO00o : C1911jq.o00O0O0(C1911jq.o00o0O(C3124o0ooooo0.o000O0o0(c3446oO0oooOO.OooOOo0()), C3448OooO0o0.OooOo00), new OooO0o())) {
                C3443oO0ooOO0 c3443oO0ooOO0 = oooO00o.OooOo00;
                List<StackTraceElement> listOooO0oo = c3443oO0ooOO0.OooO0oo();
                C3446oO0oooOO c3446oO0oooOO2 = OooO00o;
                List<StackTraceElement> listOooOOO = c3446oO0oooOO2.OooOOO(c3443oO0ooOO0.OooO0oO(), c3443oO0ooOO0.OooO0o0, listOooO0oo);
                printStream.print("\n\nCoroutine " + oooO00o.OooOOoo + ", state: " + ((C4897ooooo0.OooO0oO(c3443oO0ooOO0.OooO0oO(), C3442oO0ooOO.OooO0O0) && listOooOOO == listOooO0oo) ? c3443oO0ooOO0.OooO0oO() + " (Last suspension stacktrace, not an actual stacktrace)" : c3443oO0ooOO0.OooO0oO()));
                if (listOooO0oo.isEmpty()) {
                    printStream.print("\n\tat " + Qu.OooO0Oo(OooO0O0));
                    c3446oO0oooOO2.OooOooO(printStream, c3443oO0ooOO0.OooO0o0());
                } else {
                    c3446oO0oooOO2.OooOooO(printStream, listOooOOO);
                }
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @InterfaceC1993ka
    public final List<C3794oOo00o00> OooOO0O() {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (!c3446oO0oooOO.OooOoO()) {
                throw new IllegalStateException("Debug probes are not installed".toString());
            }
            List<C3794oOo00o00> listO00O0o = C1911jq.o00O0o(C1911jq.o000OoO(C1911jq.o00O0O0(C3124o0ooooo0.o000O0o0(c3446oO0oooOO.OooOOo0()), new C3447OooO0Oo()), new C3449OooO0oO()));
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return listO00O0o;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    @InterfaceC1993ka
    public final List<StackTraceElement> OooOO0o(@InterfaceC1993ka C3437oO0ooO c3437oO0ooO, @InterfaceC1993ka List<StackTraceElement> list) {
        return OooOOO(c3437oO0ooO.OooO0oO(), c3437oO0ooO.OooO0o0(), list);
    }

    public final List<StackTraceElement> OooOOO(String str, Thread thread, List<StackTraceElement> list) {
        Object objOooO0O0;
        if (!C4897ooooo0.OooO0oO(str, C3442oO0ooOO.OooO0O0) || thread == null) {
            return list;
        }
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(thread.getStackTrace());
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
        if (C1241Zm.OooO(objOooO0O0)) {
            objOooO0O0 = null;
        }
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) objOooO0O0;
        if (stackTraceElementArr == null) {
            return list;
        }
        int length = stackTraceElementArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            }
            StackTraceElement stackTraceElement = stackTraceElementArr[i];
            if (C4897ooooo0.OooO0oO(stackTraceElement.getClassName(), Qu.OooO00o) && C4897ooooo0.OooO0oO(stackTraceElement.getMethodName(), "resumeWith") && C4897ooooo0.OooO0oO(stackTraceElement.getFileName(), "ContinuationImpl.kt")) {
                break;
            }
            i++;
        }
        C1996kd<Integer, Integer> c1996kdOooOOOO = OooOOOO(i, stackTraceElementArr, list);
        int iIntValue = c1996kdOooOOOO.OooO00o().intValue();
        int iIntValue2 = c1996kdOooOOOO.OooO0O0().intValue();
        if (iIntValue == -1) {
            return list;
        }
        ArrayList arrayList = new ArrayList((((list.size() + i) - iIntValue) - 1) - iIntValue2);
        int i2 = i - iIntValue2;
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(stackTraceElementArr[i3]);
        }
        int size = list.size();
        for (int i4 = iIntValue + 1; i4 < size; i4++) {
            arrayList.add(list.get(i4));
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public final String OooOOO0(@InterfaceC1993ka C3437oO0ooO c3437oO0ooO) {
        List<StackTraceElement> listOooOO0o = OooOO0o(c3437oO0ooO, c3437oO0ooO.OooO0oo());
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : listOooOO0o) {
            StringBuilder sb = new StringBuilder();
            sb.append("\n                {\n                    \"declaringClass\": \"");
            sb.append(stackTraceElement.getClassName());
            sb.append("\",\n                    \"methodName\": \"");
            sb.append(stackTraceElement.getMethodName());
            sb.append("\",\n                    \"fileName\": ");
            String fileName = stackTraceElement.getFileName();
            sb.append(fileName != null ? Oooo(fileName) : null);
            sb.append(",\n                    \"lineNumber\": ");
            sb.append(stackTraceElement.getLineNumber());
            sb.append("\n                }\n                ");
            arrayList.add(C1841iw.OooOOOo(sb.toString()));
        }
        return '[' + C3124o0ooooo0.o00OO00o(arrayList, null, null, null, 0, null, null, 63, null) + ']';
    }

    public final C1996kd<Integer, Integer> OooOOOO(int i, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        int iValueOf;
        int iValueOf2;
        for (int i2 = 0; i2 < 3; i2++) {
            int iOooOOOo = OooO00o.OooOOOo((i - 1) - i2, stackTraceElementArr, list);
            if (iOooOOOo != -1) {
                iValueOf = Integer.valueOf(iOooOOOo);
                iValueOf2 = Integer.valueOf(i2);
                return MB.OooO00o(iValueOf, iValueOf2);
            }
        }
        iValueOf = -1;
        iValueOf2 = 0;
        return MB.OooO00o(iValueOf, iValueOf2);
    }

    public final int OooOOOo(int i, StackTraceElement[] stackTraceElementArr, List<StackTraceElement> list) {
        StackTraceElement stackTraceElement = (StackTraceElement) C2585o0O000o.o0oooO0(stackTraceElementArr, i);
        if (stackTraceElement == null) {
            return -1;
        }
        int i2 = 0;
        for (StackTraceElement stackTraceElement2 : list) {
            if (C4897ooooo0.OooO0oO(stackTraceElement2.getFileName(), stackTraceElement.getFileName()) && C4897ooooo0.OooO0oO(stackTraceElement2.getClassName(), stackTraceElement.getClassName()) && C4897ooooo0.OooO0oO(stackTraceElement2.getMethodName(), stackTraceElement.getMethodName())) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public final String OooOOo(InterfaceC4709oooO interfaceC4709oooO) {
        return interfaceC4709oooO instanceof C4779oooOOO0O ? ((C4779oooOOO0O) interfaceC4709oooO).o000O0oO() : interfaceC4709oooO.toString();
    }

    public final Set<OooO00o<?>> OooOOo0() {
        return OooO0o0.keySet();
    }

    public final void OooOo() {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            installations++;
            if (installations > 1) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return;
            }
            OooO00o.Oooo0o();
            if (C2343o000oOoo.OooO00o.OooO00o()) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return;
            }
            InterfaceC4234oo0OO00<Boolean, C1736hE> interfaceC4234oo0OO00 = OooOO0O;
            if (interfaceC4234oo0OO00 != null) {
                interfaceC4234oo0OO00.OooOoO(Boolean.TRUE);
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final boolean OooOo0() {
        return OooOO0;
    }

    public final InterfaceC4234oo0OO00<Boolean, C1736hE> OooOo00() {
        Object objOooO0O0;
        try {
            C1241Zm.OooO00o oooO00o = C1241Zm.OooOo00;
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            if (objNewInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
            }
            objOooO0O0 = C1241Zm.OooO0O0((InterfaceC4234oo0OO00) YB.OooOOo0(objNewInstance, 1));
            return (InterfaceC4234oo0OO00) (C1241Zm.OooO(objOooO0O0) ? null : objOooO0O0);
        } catch (Throwable th) {
            C1241Zm.OooO00o oooO00o2 = C1241Zm.OooOo00;
            objOooO0O0 = C1241Zm.OooO0O0(C1301an.OooO00o(th));
        }
    }

    public final boolean OooOo0O() {
        return OooO;
    }

    @InterfaceC1993ka
    public final String OooOo0o(@InterfaceC1993ka InterfaceC4709oooO interfaceC4709oooO) {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (!c3446oO0oooOO.OooOoO()) {
                throw new IllegalStateException("Debug probes are not installed".toString());
            }
            Set<OooO00o<?>> setOooOOo0 = c3446oO0oooOO.OooOOo0();
            ArrayList arrayList = new ArrayList();
            for (Object obj : setOooOOo0) {
                if (((OooO00o) obj).OooOOoo.OooO().OooO0O0(InterfaceC4709oooO.OooOO0O) != null) {
                    arrayList.add(obj);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(C3117o0oooo00.Ooooo00(arrayList, 10)), 16));
            for (Object obj2 : arrayList) {
                linkedHashMap.put(C4775oooOO0oo.OooOoo0(((OooO00o) obj2).OooOOoo.OooO()), ((OooO00o) obj2).OooOo00);
            }
            StringBuilder sb = new StringBuilder();
            OooO00o.OooO0Oo(interfaceC4709oooO, linkedHashMap, sb, "");
            String string = sb.toString();
            C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            return string;
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final boolean OooOoO() {
        return installations > 0;
    }

    public final boolean OooOoO0(OooO00o<?> oooO00o) {
        InterfaceC4709oooO interfaceC4709oooO;
        InterfaceC3333oO0OoO interfaceC3333oO0OoOOooO0OO = oooO00o.OooOo00.OooO0OO();
        if (interfaceC3333oO0OoOOooO0OO == null || (interfaceC4709oooO = (InterfaceC4709oooO) interfaceC3333oO0OoOOooO0OO.OooO0O0(InterfaceC4709oooO.OooOO0O)) == null || !interfaceC4709oooO.OooOOO0()) {
            return false;
        }
        OooO0o0.remove(oooO00o);
        return true;
    }

    public final boolean OooOoOO(StackTraceElement stackTraceElement) {
        return C4989pw.o000oooo(stackTraceElement.getClassName(), "kotlinx.coroutines", false, 2, null);
    }

    public final OooO00o<?> OooOoo(InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
        while (!(interfaceC3365oO0o0O instanceof OooO00o)) {
            interfaceC3365oO0o0O = interfaceC3365oO0o0O.OooOo00();
            if (interfaceC3365oO0o0O == null) {
                return null;
            }
        }
        return (OooO00o) interfaceC3365oO0o0O;
    }

    public final OooO00o<?> OooOoo0(InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        InterfaceC3365oO0o0O interfaceC3365oO0o0O = interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O ? (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO : null;
        if (interfaceC3365oO0o0O != null) {
            return OooOoo(interfaceC3365oO0o0O);
        }
        return null;
    }

    public final void OooOooO(PrintStream printStream, List<StackTraceElement> list) {
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            printStream.print("\n\tat " + ((StackTraceElement) it.next()));
        }
    }

    public final void OooOooo(OooO00o<?> oooO00o) {
        InterfaceC3365oO0o0O interfaceC3365oO0o0OOooo0;
        OooO0o0.remove(oooO00o);
        InterfaceC3365oO0o0O interfaceC3365oO0o0OOooO0o = oooO00o.OooOo00.OooO0o();
        if (interfaceC3365oO0o0OOooO0o == null || (interfaceC3365oO0o0OOooo0 = Oooo0(interfaceC3365oO0o0OOooO0o)) == null) {
            return;
        }
        OooOO0o.remove(interfaceC3365oO0o0OOooo0);
    }

    public final String Oooo(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(KC.OooO0O0);
        sb.append(obj);
        sb.append(KC.OooO0O0);
        return sb.toString();
    }

    public final InterfaceC3365oO0o0O Oooo0(InterfaceC3365oO0o0O interfaceC3365oO0o0O) {
        do {
            interfaceC3365oO0o0O = interfaceC3365oO0o0O.OooOo00();
            if (interfaceC3365oO0o0O == null) {
                return null;
            }
        } while (interfaceC3365oO0o0O.Oooo0OO() == null);
        return interfaceC3365oO0o0O;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1993ka
    public final <T> InterfaceC3787oOo00OOO<T> Oooo000(@InterfaceC1993ka InterfaceC3787oOo00OOO<? super T> interfaceC3787oOo00OOO) {
        if (OooOoO() && OooOoo0(interfaceC3787oOo00OOO) == null) {
            return OooO0o0(interfaceC3787oOo00OOO, OooOO0 ? Oooo0oo(Oooo0O0(new Exception())) : null);
        }
        return interfaceC3787oOo00OOO;
    }

    public final void Oooo00O(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        OoooO0O(interfaceC3787oOo00OOO, C3442oO0ooOO.OooO0O0);
    }

    public final void Oooo00o(@InterfaceC1993ka InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO) {
        OoooO0O(interfaceC3787oOo00OOO, C3442oO0ooOO.OooO0OO);
    }

    public final <T extends Throwable> List<StackTraceElement> Oooo0O0(T t) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        int length2 = stackTrace.length - 1;
        if (length2 >= 0) {
            while (true) {
                int i2 = length2 - 1;
                if (C4897ooooo0.OooO0oO(stackTrace[length2].getClassName(), "kotlin.coroutines.jvm.internal.DebugProbesKt")) {
                    i = length2;
                    break;
                }
                if (i2 < 0) {
                    break;
                }
                length2 = i2;
            }
        }
        if (!OooO) {
            int i3 = length - i;
            ArrayList arrayList = new ArrayList(i3);
            int i4 = 0;
            while (i4 < i3) {
                arrayList.add(i4 == 0 ? Qu.OooO0Oo(OooO0O0) : stackTrace[i4 + i]);
                i4++;
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList((length - i) + 1);
        arrayList2.add(Qu.OooO0Oo(OooO0O0));
        while (true) {
            i++;
            while (i < length) {
                if (OooOoOO(stackTrace[i])) {
                    arrayList2.add(stackTrace[i]);
                    int i5 = i + 1;
                    while (i5 < length && OooOoOO(stackTrace[i5])) {
                        i5++;
                    }
                    int i6 = i5 - 1;
                    int i7 = i6;
                    while (i7 > i && stackTrace[i7].getFileName() == null) {
                        i7--;
                    }
                    if (i7 > i && i7 < i6) {
                        arrayList2.add(stackTrace[i7]);
                    }
                    arrayList2.add(stackTrace[i6]);
                    i = i5;
                } else {
                    arrayList2.add(stackTrace[i]);
                }
            }
            return arrayList2;
        }
    }

    public final void Oooo0OO(boolean z) {
        OooOO0 = z;
    }

    public final void Oooo0o() {
        OooO0Oo = C1936jz.OooO0O0((21 & 1) != 0, (21 & 2) != 0 ? false : true, (21 & 4) != 0 ? null : null, (21 & 8) != 0 ? null : "Coroutines Debugger Cleaner", (21 & 16) != 0 ? -1 : 0, C3450OooO0oo.OooOo00);
    }

    public final void Oooo0o0(boolean z) {
        OooO = z;
    }

    public final void Oooo0oO() throws InterruptedException {
        Thread thread = OooO0Oo;
        if (thread == null) {
            return;
        }
        OooO0Oo = null;
        thread.interrupt();
        thread.join();
    }

    public final Pu Oooo0oo(List<StackTraceElement> list) {
        Pu pu = null;
        if (!list.isEmpty()) {
            ListIterator<StackTraceElement> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                pu = new Pu(pu, listIterator.previous());
            }
        }
        return pu;
    }

    public final void OoooO(OooO00o<?> oooO00o, InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, String str) {
        ReentrantReadWriteLock.ReadLock lock = OooO0oo.readLock();
        lock.lock();
        try {
            if (OooO00o.OooOoO()) {
                oooO00o.OooOo00.OooOO0(str, interfaceC3787oOo00OOO);
                C1736hE c1736hE = C1736hE.OooO00o;
            }
        } finally {
            lock.unlock();
        }
    }

    public final void OoooO0(InterfaceC3365oO0o0O interfaceC3365oO0o0O, String str) {
        ReentrantReadWriteLock.ReadLock lock = OooO0oo.readLock();
        lock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (c3446oO0oooOO.OooOoO()) {
                C3223oO00o0O<InterfaceC3365oO0o0O, C3443oO0ooOO0> c3223oO00o0O = OooOO0o;
                C3443oO0ooOO0 c3443oO0ooOO0Remove = c3223oO00o0O.remove(interfaceC3365oO0o0O);
                if (c3443oO0ooOO0Remove == null) {
                    OooO00o<?> oooO00oOooOoo = c3446oO0oooOO.OooOoo(interfaceC3365oO0o0O);
                    if (oooO00oOooOoo != null && (c3443oO0ooOO0Remove = oooO00oOooOoo.OooOo00) != null) {
                        InterfaceC3365oO0o0O interfaceC3365oO0o0OOooO0o = c3443oO0ooOO0Remove.OooO0o();
                        InterfaceC3365oO0o0O interfaceC3365oO0o0OOooo0 = interfaceC3365oO0o0OOooO0o != null ? c3446oO0oooOO.Oooo0(interfaceC3365oO0o0OOooO0o) : null;
                        if (interfaceC3365oO0o0OOooo0 != null) {
                            c3223oO00o0O.remove(interfaceC3365oO0o0OOooo0);
                        }
                    }
                    return;
                }
                c3443oO0ooOO0Remove.OooOO0(str, (InterfaceC3787oOo00OOO) interfaceC3365oO0o0O);
                InterfaceC3365oO0o0O interfaceC3365oO0o0OOooo1 = c3446oO0oooOO.Oooo0(interfaceC3365oO0o0O);
                if (interfaceC3365oO0o0OOooo1 == null) {
                    return;
                }
                c3223oO00o0O.put(interfaceC3365oO0o0OOooo1, c3443oO0ooOO0Remove);
                C1736hE c1736hE = C1736hE.OooO00o;
            }
        } finally {
            lock.unlock();
        }
    }

    public final void OoooO00() {
        ReentrantReadWriteLock reentrantReadWriteLock = OooO0oo;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            C3446oO0oooOO c3446oO0oooOO = OooO00o;
            if (!c3446oO0oooOO.OooOoO()) {
                throw new IllegalStateException("Agent was not installed".toString());
            }
            installations--;
            if (installations != 0) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return;
            }
            c3446oO0oooOO.Oooo0oO();
            OooO0o0.clear();
            OooOO0o.clear();
            if (C2343o000oOoo.OooO00o.OooO00o()) {
                while (i < readHoldCount) {
                    lock.lock();
                    i++;
                }
                writeLock.unlock();
                return;
            }
            InterfaceC4234oo0OO00<Boolean, C1736hE> interfaceC4234oo0OO00 = OooOO0O;
            if (interfaceC4234oo0OO00 != null) {
                interfaceC4234oo0OO00.OooOoO(Boolean.FALSE);
            }
            C1736hE c1736hE = C1736hE.OooO00o;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        } catch (Throwable th) {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
            throw th;
        }
    }

    public final void OoooO0O(InterfaceC3787oOo00OOO<?> interfaceC3787oOo00OOO, String str) {
        if (OooOoO()) {
            if (C4897ooooo0.OooO0oO(str, C3442oO0ooOO.OooO0O0) && O0000O.OooOoO0.OooOO0(1, 3, 30)) {
                InterfaceC3365oO0o0O interfaceC3365oO0o0O = interfaceC3787oOo00OOO instanceof InterfaceC3365oO0o0O ? (InterfaceC3365oO0o0O) interfaceC3787oOo00OOO : null;
                if (interfaceC3365oO0o0O == null) {
                    return;
                }
                OoooO0(interfaceC3365oO0o0O, str);
                return;
            }
            OooO00o<?> oooO00oOooOoo0 = OooOoo0(interfaceC3787oOo00OOO);
            if (oooO00oOooOoo0 == null) {
                return;
            }
            OoooO(oooO00oOooOoo0, interfaceC3787oOo00OOO, str);
        }
    }

    public static /* synthetic */ void OooOOoo(InterfaceC4709oooO interfaceC4709oooO) {
    }
}
