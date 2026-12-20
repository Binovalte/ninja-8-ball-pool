package com.ninja.engine;

import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: renamed from: com.ninja.engine.oo0ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4386oo0ooo0 {
    public static final boolean OooOOO = false;
    public static final boolean OooOOO0 = false;
    public static final boolean OooOOOO = false;
    public static final boolean OooOOOo = true;
    public static final boolean OooOOo = false;
    public static final boolean OooOOo0 = false;
    public static final boolean OooOOoo = false;
    public static final String OooOo0 = ")]}'\n";
    public static final C1391cC<?> OooOo00 = C1391cC.OooO0O0(Object.class);
    public final boolean OooO;
    public final ThreadLocal<Map<C1391cC<?>, OooO0o<?>>> OooO00o;
    public final Map<C1391cC<?>, PB<?>> OooO0O0;
    public final List<QB> OooO0OO;
    public final C3244oO00oOOo OooO0Oo;
    public final InterfaceC3897oOoo OooO0o;
    public final C3843oOoOOOO OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;
    public final boolean OooOO0;
    public final boolean OooOO0O;
    public final C4783oooOOOO OooOO0o;

    /* JADX INFO: renamed from: com.ninja.engine.oo0ooo0$OooO00o */
    public class OooO00o extends PB<Number> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Double OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return Double.valueOf(c4797oooOOoo.OooOoo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            if (number == null) {
                c4811oooOoOOo.OooOoOO();
            } else {
                C4386oo0ooo0.OooO0Oo(number.doubleValue());
                c4811oooOoOOo.o00o0O(number);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0ooo0$OooO0O0 */
    public class OooO0O0 extends PB<Number> {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Float OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return Float.valueOf((float) c4797oooOOoo.OooOoo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            if (number == null) {
                c4811oooOoOOo.OooOoOO();
            } else {
                C4386oo0ooo0.OooO0Oo(number.floatValue());
                c4811oooOoOOo.o00o0O(number);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0ooo0$OooO0OO */
    public static class OooO0OO extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return Long.valueOf(c4797oooOOoo.Oooo0OO());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            if (number == null) {
                c4811oooOoOOo.OooOoOO();
            } else {
                c4811oooOoOOo.o00ooo(number.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0ooo0$OooO0Oo, reason: case insensitive filesystem */
    public static class C4387OooO0Oo extends PB<AtomicLong> {
        public final /* synthetic */ PB OooO00o;

        public C4387OooO0Oo(PB pb) {
            this.OooO00o = pb;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public AtomicLong OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            return new AtomicLong(((Number) this.OooO00o.OooO0o0(c4797oooOOoo)).longValue());
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, AtomicLong atomicLong) throws IOException {
            this.OooO00o.OooO(c4811oooOoOOo, Long.valueOf(atomicLong.get()));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0ooo0$OooO0o */
    public static class OooO0o<T> extends PB<T> {
        public PB<T> OooO00o;

        @Override // com.ninja.engine.PB
        public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
            PB<T> pb = this.OooO00o;
            if (pb == null) {
                throw new IllegalStateException();
            }
            pb.OooO(c4811oooOoOOo, t);
        }

        @Override // com.ninja.engine.PB
        public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            PB<T> pb = this.OooO00o;
            if (pb != null) {
                return pb.OooO0o0(c4797oooOOoo);
            }
            throw new IllegalStateException();
        }

        public void OooOO0(PB<T> pb) {
            if (this.OooO00o != null) {
                throw new AssertionError();
            }
            this.OooO00o = pb;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0ooo0$OooO0o0, reason: case insensitive filesystem */
    public static class C4388OooO0o0 extends PB<AtomicLongArray> {
        public final /* synthetic */ PB OooO00o;

        public C4388OooO0o0(PB pb) {
            this.OooO00o = pb;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            ArrayList arrayList = new ArrayList();
            c4797oooOOoo.OooO00o();
            while (c4797oooOOoo.OooOOO0()) {
                arrayList.add(Long.valueOf(((Number) this.OooO00o.OooO0o0(c4797oooOOoo)).longValue()));
            }
            c4797oooOOoo.OooO0oo();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i = 0; i < size; i++) {
                atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
            }
            return atomicLongArray;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, AtomicLongArray atomicLongArray) throws IOException {
            c4811oooOoOOo.OooO0OO();
            int length = atomicLongArray.length();
            for (int i = 0; i < length; i++) {
                this.OooO00o.OooO(c4811oooOoOOo, Long.valueOf(atomicLongArray.get(i)));
            }
            c4811oooOoOOo.OooO0oo();
        }
    }

    public C4386oo0ooo0() {
        this(C3843oOoOOOO.OooOoO, EnumC3937oOoo0ooo.OooOOoo, Collections.emptyMap(), false, false, false, true, false, false, false, EnumC4538ooOOO0OO.OooOOoo, Collections.emptyList());
    }

    public static void OooO00o(Object obj, C4797oooOOoo c4797oooOOoo) {
        if (obj != null) {
            try {
                if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.END_DOCUMENT) {
                } else {
                    throw new C4791oooOOo0("JSON document was not fully consumed.");
                }
            } catch (C5325v0 e) {
                throw new C4804oooOoO0(e);
            } catch (IOException e2) {
                throw new C4791oooOOo0(e2);
            }
        }
    }

    public static PB<AtomicLong> OooO0O0(PB<Number> pb) {
        return new C4387OooO0Oo(pb).OooO0Oo();
    }

    public static PB<AtomicLongArray> OooO0OO(PB<Number> pb) {
        return new C4388OooO0o0(pb).OooO0Oo();
    }

    public static void OooO0Oo(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new IllegalArgumentException(d + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public static PB<Number> OooOo00(EnumC4538ooOOO0OO enumC4538ooOOO0OO) {
        return enumC4538ooOOO0OO == EnumC4538ooOOO0OO.OooOOoo ? SB.OooOo00 : new OooO0OO();
    }

    public <T> T OooO(AbstractC4789oooOOOoo abstractC4789oooOOOoo, Class<T> cls) throws C4804oooOoO0 {
        return (T) C5618zh.OooO0o0(cls).cast(OooOO0(abstractC4789oooOOOoo, cls));
    }

    public C3843oOoOOOO OooO0o() {
        return this.OooO0o0;
    }

    public final PB<Number> OooO0o0(boolean z) {
        return z ? SB.OooOo0O : new OooO00o();
    }

    public InterfaceC3897oOoo OooO0oO() {
        return this.OooO0o;
    }

    public final PB<Number> OooO0oo(boolean z) {
        return z ? SB.OooOo0 : new OooO0O0();
    }

    public <T> T OooOO0(AbstractC4789oooOOOoo abstractC4789oooOOOoo, Type type) throws C4804oooOoO0 {
        if (abstractC4789oooOOOoo == null) {
            return null;
        }
        return (T) OooOO0O(new C4807oooOoO0o(abstractC4789oooOOOoo), type);
    }

    public <T> T OooOO0O(C4797oooOOoo c4797oooOOoo, Type type) throws C4791oooOOo0, C4804oooOoO0 {
        boolean zOooOOo = c4797oooOOoo.OooOOo();
        boolean z = true;
        c4797oooOOoo.oo000o(true);
        try {
            try {
                try {
                    c4797oooOOoo.OooooOo();
                    z = false;
                    T tOooO0o0 = OooOOOo(C1391cC.OooO0OO(type)).OooO0o0(c4797oooOOoo);
                    c4797oooOOoo.oo000o(zOooOOo);
                    return tOooO0o0;
                } catch (IOException e) {
                    throw new C4804oooOoO0(e);
                }
            } catch (EOFException e2) {
                if (!z) {
                    throw new C4804oooOoO0(e2);
                }
                c4797oooOOoo.oo000o(zOooOOo);
                return null;
            } catch (IllegalStateException e3) {
                throw new C4804oooOoO0(e3);
            }
        } catch (Throwable th) {
            c4797oooOOoo.oo000o(zOooOOo);
            throw th;
        }
    }

    public <T> T OooOO0o(Reader reader, Class<T> cls) throws C4804oooOoO0, C4791oooOOo0 {
        C4797oooOOoo c4797oooOOooOooOo0 = OooOo0(reader);
        Object objOooOO0O = OooOO0O(c4797oooOOooOooOo0, cls);
        OooO00o(objOooOO0O, c4797oooOOooOooOo0);
        return (T) C5618zh.OooO0o0(cls).cast(objOooOO0O);
    }

    public <T> T OooOOO(String str, Class<T> cls) throws C4804oooOoO0 {
        return (T) C5618zh.OooO0o0(cls).cast(OooOOOO(str, cls));
    }

    public <T> T OooOOO0(Reader reader, Type type) throws C4791oooOOo0, C4804oooOoO0 {
        C4797oooOOoo c4797oooOOooOooOo0 = OooOo0(reader);
        T t = (T) OooOO0O(c4797oooOOooOooOo0, type);
        OooO00o(t, c4797oooOOooOooOo0);
        return t;
    }

    public <T> T OooOOOO(String str, Type type) throws C4804oooOoO0 {
        if (str == null) {
            return null;
        }
        return (T) OooOOO0(new StringReader(str), type);
    }

    public <T> PB<T> OooOOOo(C1391cC<T> c1391cC) {
        boolean z;
        PB<T> pb = (PB) this.OooO0O0.get(c1391cC == null ? OooOo00 : c1391cC);
        if (pb != null) {
            return pb;
        }
        Map<C1391cC<?>, OooO0o<?>> map = this.OooO00o.get();
        if (map == null) {
            map = new HashMap<>();
            this.OooO00o.set(map);
            z = true;
        } else {
            z = false;
        }
        OooO0o<?> oooO0o = map.get(c1391cC);
        if (oooO0o != null) {
            return oooO0o;
        }
        try {
            OooO0o<?> oooO0o2 = new OooO0o<>();
            map.put(c1391cC, oooO0o2);
            Iterator<QB> it = this.OooO0OO.iterator();
            while (it.hasNext()) {
                PB<T> pbOooO0OO = it.next().OooO0OO(this, c1391cC);
                if (pbOooO0OO != null) {
                    oooO0o2.OooOO0(pbOooO0OO);
                    this.OooO0O0.put(c1391cC, pbOooO0OO);
                    map.remove(c1391cC);
                    if (z) {
                        this.OooO00o.remove();
                    }
                    return pbOooO0OO;
                }
            }
            throw new IllegalArgumentException("GSON cannot handle " + c1391cC);
        } catch (Throwable th) {
            map.remove(c1391cC);
            if (z) {
                this.OooO00o.remove();
            }
            throw th;
        }
    }

    public <T> PB<T> OooOOo(QB qb, C1391cC<T> c1391cC) {
        if (!this.OooO0OO.contains(qb)) {
            qb = this.OooOO0o;
        }
        boolean z = false;
        for (QB qb2 : this.OooO0OO) {
            if (z) {
                PB<T> pbOooO0OO = qb2.OooO0OO(this, c1391cC);
                if (pbOooO0OO != null) {
                    return pbOooO0OO;
                }
            } else if (qb2 == qb) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c1391cC);
    }

    public <T> PB<T> OooOOo0(Class<T> cls) {
        return OooOOOo(C1391cC.OooO0O0(cls));
    }

    public boolean OooOOoo() {
        return this.OooO0oo;
    }

    public String OooOo(AbstractC4789oooOOOoo abstractC4789oooOOOoo) {
        StringWriter stringWriter = new StringWriter();
        OooOoo0(abstractC4789oooOOOoo, stringWriter);
        return stringWriter.toString();
    }

    public C4797oooOOoo OooOo0(Reader reader) {
        C4797oooOOoo c4797oooOOoo = new C4797oooOOoo(reader);
        c4797oooOOoo.oo000o(this.OooOO0O);
        return c4797oooOOoo;
    }

    public C4811oooOoOOo OooOo0O(Writer writer) throws IOException {
        if (this.OooO) {
            writer.write(OooOo0);
        }
        C4811oooOoOOo c4811oooOoOOo = new C4811oooOoOOo(writer);
        if (this.OooOO0) {
            c4811oooOoOOo.o000oOoO(C4316oo0o0OO0.OooO00o.OooOo0O);
        }
        c4811oooOoOOo.OoooOo0(this.OooO0oO);
        return c4811oooOoOOo;
    }

    public boolean OooOo0o() {
        return this.OooO0oO;
    }

    public String OooOoO(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        OooOooo(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public String OooOoO0(Object obj) {
        return obj == null ? OooOo(C4793oooOOo0o.OooOOoo) : OooOoO(obj, obj.getClass());
    }

    public void OooOoOO(AbstractC4789oooOOOoo abstractC4789oooOOOoo, C4811oooOoOOo c4811oooOoOOo) throws C4791oooOOo0 {
        boolean zOooOOO0 = c4811oooOoOOo.OooOOO0();
        c4811oooOoOOo.OoooOOO(true);
        boolean zOooOO0o = c4811oooOoOOo.OooOO0o();
        c4811oooOoOOo.OoooOO0(this.OooO0oo);
        boolean zOooOO0O = c4811oooOoOOo.OooOO0O();
        c4811oooOoOOo.OoooOo0(this.OooO0oO);
        try {
            try {
                Jv.OooO0O0(abstractC4789oooOOOoo, c4811oooOoOOo);
                c4811oooOoOOo.OoooOOO(zOooOOO0);
                c4811oooOoOOo.OoooOO0(zOooOO0o);
                c4811oooOoOOo.OoooOo0(zOooOO0O);
            } catch (IOException e) {
                throw new C4791oooOOo0(e);
            }
        } catch (Throwable th) {
            c4811oooOoOOo.OoooOOO(zOooOOO0);
            c4811oooOoOOo.OoooOO0(zOooOO0o);
            c4811oooOoOOo.OoooOo0(zOooOO0O);
            throw th;
        }
    }

    public void OooOoo(Object obj, Appendable appendable) throws C4791oooOOo0 {
        if (obj != null) {
            OooOooo(obj, obj.getClass(), appendable);
        } else {
            OooOoo0(C4793oooOOo0o.OooOOoo, appendable);
        }
    }

    public void OooOoo0(AbstractC4789oooOOOoo abstractC4789oooOOOoo, Appendable appendable) throws C4791oooOOo0 {
        try {
            OooOoOO(abstractC4789oooOOOoo, OooOo0O(Jv.OooO0OO(appendable)));
        } catch (IOException e) {
            throw new C4791oooOOo0(e);
        }
    }

    public void OooOooO(Object obj, Type type, C4811oooOoOOo c4811oooOoOOo) throws C4791oooOOo0 {
        PB pbOooOOOo = OooOOOo(C1391cC.OooO0OO(type));
        boolean zOooOOO0 = c4811oooOoOOo.OooOOO0();
        c4811oooOoOOo.OoooOOO(true);
        boolean zOooOO0o = c4811oooOoOOo.OooOO0o();
        c4811oooOoOOo.OoooOO0(this.OooO0oo);
        boolean zOooOO0O = c4811oooOoOOo.OooOO0O();
        c4811oooOoOOo.OoooOo0(this.OooO0oO);
        try {
            try {
                pbOooOOOo.OooO(c4811oooOoOOo, obj);
                c4811oooOoOOo.OoooOOO(zOooOOO0);
                c4811oooOoOOo.OoooOO0(zOooOO0o);
                c4811oooOoOOo.OoooOo0(zOooOO0O);
            } catch (IOException e) {
                throw new C4791oooOOo0(e);
            }
        } catch (Throwable th) {
            c4811oooOoOOo.OoooOOO(zOooOOO0);
            c4811oooOoOOo.OoooOO0(zOooOO0o);
            c4811oooOoOOo.OoooOo0(zOooOO0O);
            throw th;
        }
    }

    public void OooOooo(Object obj, Type type, Appendable appendable) throws C4791oooOOo0 {
        try {
            OooOooO(obj, type, OooOo0O(Jv.OooO0OO(appendable)));
        } catch (IOException e) {
            throw new C4791oooOOo0(e);
        }
    }

    public AbstractC4789oooOOOoo Oooo000(Object obj) {
        return obj == null ? C4793oooOOo0o.OooOOoo : Oooo00O(obj, obj.getClass());
    }

    public AbstractC4789oooOOOoo Oooo00O(Object obj, Type type) {
        C4810oooOoOOO c4810oooOoOOO = new C4810oooOoOOO();
        OooOooO(obj, type, c4810oooOoOOO);
        return c4810oooOoOOO.o00oO0O();
    }

    public String toString() {
        return "{serializeNulls:" + this.OooO0oO + ",factories:" + this.OooO0OO + ",instanceCreators:" + this.OooO0Oo + "}";
    }

    public C4386oo0ooo0(C3843oOoOOOO c3843oOoOOOO, InterfaceC3897oOoo interfaceC3897oOoo, Map<Type, InterfaceC4649ooOoOOOo<?>> map, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, EnumC4538ooOOO0OO enumC4538ooOOO0OO, List<QB> list) {
        this.OooO00o = new ThreadLocal<>();
        this.OooO0O0 = new ConcurrentHashMap();
        C3244oO00oOOo c3244oO00oOOo = new C3244oO00oOOo(map);
        this.OooO0Oo = c3244oO00oOOo;
        this.OooO0o0 = c3843oOoOOOO;
        this.OooO0o = interfaceC3897oOoo;
        this.OooO0oO = z;
        this.OooO = z3;
        this.OooO0oo = z4;
        this.OooOO0 = z5;
        this.OooOO0O = z6;
        ArrayList arrayList = new ArrayList();
        arrayList.add(SB.OoooOo0);
        arrayList.add(C5234tb.OooO0O0);
        arrayList.add(c3843oOoOOOO);
        arrayList.addAll(list);
        arrayList.add(SB.OooOooO);
        arrayList.add(SB.OooOOO0);
        arrayList.add(SB.OooO0oO);
        arrayList.add(SB.OooO);
        arrayList.add(SB.OooOO0O);
        PB<Number> pbOooOo00 = OooOo00(enumC4538ooOOO0OO);
        arrayList.add(SB.OooO0OO(Long.TYPE, Long.class, pbOooOo00));
        arrayList.add(SB.OooO0OO(Double.TYPE, Double.class, OooO0o0(z7)));
        arrayList.add(SB.OooO0OO(Float.TYPE, Float.class, OooO0oo(z7)));
        arrayList.add(SB.OooOo);
        arrayList.add(SB.OooOOOO);
        arrayList.add(SB.OooOOo0);
        arrayList.add(SB.OooO0O0(AtomicLong.class, OooO0O0(pbOooOo00)));
        arrayList.add(SB.OooO0O0(AtomicLongArray.class, OooO0OO(pbOooOo00)));
        arrayList.add(SB.OooOOoo);
        arrayList.add(SB.OooOoO);
        arrayList.add(SB.Oooo000);
        arrayList.add(SB.Oooo00o);
        arrayList.add(SB.OooO0O0(BigDecimal.class, SB.OooOoo0));
        arrayList.add(SB.OooO0O0(BigInteger.class, SB.OooOoo));
        arrayList.add(SB.Oooo0O0);
        arrayList.add(SB.Oooo0o0);
        arrayList.add(SB.Oooo);
        arrayList.add(SB.OoooO0);
        arrayList.add(SB.OoooOOO);
        arrayList.add(SB.Oooo0oO);
        arrayList.add(SB.OooO0Oo);
        arrayList.add(C3432oO0oo0OO.OooO0OO);
        arrayList.add(SB.OoooOO0);
        arrayList.add(Fz.OooO0O0);
        arrayList.add(C0609Gu.OooO0O0);
        arrayList.add(SB.OoooO0O);
        arrayList.add(C2582o0O0000o.OooO0OO);
        arrayList.add(SB.OooO0O0);
        arrayList.add(new C3104o0oooO(c3244oO00oOOo));
        arrayList.add(new F0(c3244oO00oOOo, z2));
        C4783oooOOOO c4783oooOOOO = new C4783oooOOOO(c3244oO00oOOo);
        this.OooOO0o = c4783oooOOOO;
        arrayList.add(c4783oooOOOO);
        arrayList.add(SB.OoooOoO);
        arrayList.add(new C2069ll(c3244oO00oOOo, interfaceC3897oOoo, c3843oOoOOOO, c4783oooOOOO));
        this.OooO0OO = Collections.unmodifiableList(arrayList);
    }
}
