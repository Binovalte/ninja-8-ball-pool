package com.ninja.engine;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: loaded from: classes.dex */
public final class SB {
    public static final QB OooO;
    public static final PB<Class> OooO00o;
    public static final QB OooO0O0;
    public static final PB<BitSet> OooO0OO;
    public static final QB OooO0Oo;
    public static final PB<Boolean> OooO0o;
    public static final PB<Boolean> OooO0o0;
    public static final QB OooO0oO;
    public static final PB<Number> OooO0oo;
    public static final PB<Number> OooOO0;
    public static final QB OooOO0O;
    public static final PB<Number> OooOO0o;
    public static final PB<AtomicInteger> OooOOO;
    public static final QB OooOOO0;
    public static final QB OooOOOO;
    public static final PB<AtomicBoolean> OooOOOo;
    public static final PB<AtomicIntegerArray> OooOOo;
    public static final QB OooOOo0;
    public static final QB OooOOoo;
    public static final QB OooOo;
    public static final PB<Number> OooOo0;
    public static final PB<Number> OooOo00;
    public static final PB<Number> OooOo0O;
    public static final PB<Number> OooOo0o;
    public static final QB OooOoO;
    public static final PB<Character> OooOoO0;
    public static final PB<String> OooOoOO;
    public static final PB<BigInteger> OooOoo;
    public static final PB<BigDecimal> OooOoo0;
    public static final QB OooOooO;
    public static final PB<StringBuilder> OooOooo;
    public static final QB Oooo;
    public static final PB<URL> Oooo0;
    public static final QB Oooo000;
    public static final PB<StringBuffer> Oooo00O;
    public static final QB Oooo00o;
    public static final QB Oooo0O0;
    public static final PB<URI> Oooo0OO;
    public static final PB<InetAddress> Oooo0o;
    public static final QB Oooo0o0;
    public static final QB Oooo0oO;
    public static final PB<UUID> Oooo0oo;
    public static final PB<Calendar> OoooO;
    public static final QB OoooO0;
    public static final PB<Currency> OoooO00;
    public static final QB OoooO0O;
    public static final QB OoooOO0;
    public static final QB OoooOOO;
    public static final PB<AbstractC4789oooOOOoo> OoooOOo;
    public static final QB OoooOo0;
    public static final QB OoooOoO;
    public static final PB<Locale> o000oOoO;

    public static class OooO extends PB<BigInteger> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public BigInteger OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                return new BigInteger(c4797oooOOoo.OoooOo0());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, BigInteger bigInteger) throws IOException {
            c4811oooOoOOo.o00o0O(bigInteger);
        }
    }

    public static class OooO00o extends PB<AtomicIntegerArray> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            ArrayList arrayList = new ArrayList();
            c4797oooOOoo.OooO00o();
            while (c4797oooOOoo.OooOOO0()) {
                try {
                    arrayList.add(Integer.valueOf(c4797oooOOoo.Oooo0O0()));
                } catch (NumberFormatException e) {
                    throw new C4804oooOoO0(e);
                }
            }
            c4797oooOOoo.OooO0oo();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i = 0; i < size; i++) {
                atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, AtomicIntegerArray atomicIntegerArray) throws IOException {
            c4811oooOoOOo.OooO0OO();
            int length = atomicIntegerArray.length();
            for (int i = 0; i < length; i++) {
                c4811oooOoOOo.Oooooo(atomicIntegerArray.get(i));
            }
            c4811oooOoOOo.OooO0oo();
        }
    }

    public static class OooO0O0 extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                return Long.valueOf(c4797oooOOoo.Oooo0OO());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    public static class OooO0OO extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return Float.valueOf((float) c4797oooOOoo.OooOoo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooO0Oo, reason: case insensitive filesystem */
    public static class C1017OooO0Oo extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return Double.valueOf(c4797oooOOoo.OooOoo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    public static class OooO0o extends PB<Character> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Character OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            String strOoooOo0 = c4797oooOOoo.OoooOo0();
            if (strOoooOo0.length() == 1) {
                return Character.valueOf(strOoooOo0.charAt(0));
            }
            throw new C4804oooOoO0("Expecting character, got: " + strOoooOo0);
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Character ch) throws IOException {
            c4811oooOoOOo.o00ooo(ch == null ? null : String.valueOf(ch));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooO0o0, reason: case insensitive filesystem */
    public static class C1018OooO0o0 extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = c4797oooOOoo.OooooOo();
            int i = C1032OooOoo.OooO00o[enumC4806oooOoO0OOooooOo.ordinal()];
            if (i == 1 || i == 3) {
                return new O00O0O(c4797oooOOoo.OoooOo0());
            }
            if (i == 4) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            throw new C4804oooOoO0("Expecting number, got: " + enumC4806oooOoO0OOooooOo);
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooO0oO, reason: case insensitive filesystem */
    public static class C1019OooO0oO extends PB<String> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public String OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = c4797oooOOoo.OooooOo();
            if (enumC4806oooOoO0OOooooOo != EnumC4806oooOoO0O.NULL) {
                return enumC4806oooOoO0OOooooOo == EnumC4806oooOoO0O.BOOLEAN ? Boolean.toString(c4797oooOOoo.OooOoOO()) : c4797oooOOoo.OoooOo0();
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, String str) throws IOException {
            c4811oooOoOOo.o00ooo(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooO0oo, reason: case insensitive filesystem */
    public static class C1020OooO0oo extends PB<BigDecimal> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public BigDecimal OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                return new BigDecimal(c4797oooOOoo.OoooOo0());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, BigDecimal bigDecimal) throws IOException {
            c4811oooOoOOo.o00o0O(bigDecimal);
        }
    }

    public static class OooOO0 extends PB<StringBuilder> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public StringBuilder OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return new StringBuilder(c4797oooOOoo.OoooOo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, StringBuilder sb) throws IOException {
            c4811oooOoOOo.o00ooo(sb == null ? null : sb.toString());
        }
    }

    public static class OooOO0O extends PB<Class> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Class OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOO0o, reason: case insensitive filesystem */
    public static class C1021OooOO0o extends PB<StringBuffer> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public StringBuffer OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return new StringBuffer(c4797oooOOoo.OoooOo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, StringBuffer stringBuffer) throws IOException {
            c4811oooOoOOo.o00ooo(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    public static class OooOOO extends PB<URI> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public URI OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                String strOoooOo0 = c4797oooOOoo.OoooOo0();
                if ("null".equals(strOoooOo0)) {
                    return null;
                }
                return new URI(strOoooOo0);
            } catch (URISyntaxException e) {
                throw new C4791oooOOo0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, URI uri) throws IOException {
            c4811oooOoOOo.o00ooo(uri == null ? null : uri.toASCIIString());
        }
    }

    public static class OooOOO0 extends PB<URL> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public URL OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            String strOoooOo0 = c4797oooOOoo.OoooOo0();
            if ("null".equals(strOoooOo0)) {
                return null;
            }
            return new URL(strOoooOo0);
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, URL url) throws IOException {
            c4811oooOoOOo.o00ooo(url == null ? null : url.toExternalForm());
        }
    }

    public static class OooOOOO extends PB<InetAddress> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public InetAddress OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return InetAddress.getByName(c4797oooOOoo.OoooOo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, InetAddress inetAddress) throws IOException {
            c4811oooOoOOo.o00ooo(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOOOo, reason: case insensitive filesystem */
    public static class C1022OooOOOo extends PB<UUID> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public UUID OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return UUID.fromString(c4797oooOOoo.OoooOo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, UUID uuid) throws IOException {
            c4811oooOoOOo.o00ooo(uuid == null ? null : uuid.toString());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOOo, reason: case insensitive filesystem */
    public static class C1023OooOOo implements QB {

        /* JADX INFO: renamed from: com.ninja.engine.SB$OooOOo$OooO00o */
        public class OooO00o extends PB<Timestamp> {
            public final /* synthetic */ PB OooO00o;

            public OooO00o(PB pb) {
                this.OooO00o = pb;
            }

            @Override // com.ninja.engine.PB
            /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
            public Timestamp OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
                Date date = (Date) this.OooO00o.OooO0o0(c4797oooOOoo);
                if (date != null) {
                    return new Timestamp(date.getTime());
                }
                return null;
            }

            @Override // com.ninja.engine.PB
            /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
            public void OooO(C4811oooOoOOo c4811oooOoOOo, Timestamp timestamp) throws IOException {
                this.OooO00o.OooO(c4811oooOoOOo, timestamp);
            }
        }

        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            if (c1391cC.OooO0o() != Timestamp.class) {
                return null;
            }
            return new OooO00o(c4386oo0ooo0.OooOOo0(Date.class));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOOo0, reason: case insensitive filesystem */
    public static class C1024OooOOo0 extends PB<Currency> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Currency OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            return Currency.getInstance(c4797oooOOoo.OoooOo0());
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Currency currency) throws IOException {
            c4811oooOoOOo.o00ooo(currency.getCurrencyCode());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOOoo, reason: case insensitive filesystem */
    public static class C1025OooOOoo extends PB<Calendar> {
        public static final String OooO00o = "year";
        public static final String OooO0O0 = "month";
        public static final String OooO0OO = "dayOfMonth";
        public static final String OooO0Oo = "hourOfDay";
        public static final String OooO0o = "second";
        public static final String OooO0o0 = "minute";

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Calendar OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            c4797oooOOoo.OooO0O0();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.END_OBJECT) {
                String strOoooO0O = c4797oooOOoo.OoooO0O();
                int iOooo0O0 = c4797oooOOoo.Oooo0O0();
                if (OooO00o.equals(strOoooO0O)) {
                    i = iOooo0O0;
                } else if (OooO0O0.equals(strOoooO0O)) {
                    i2 = iOooo0O0;
                } else if (OooO0OO.equals(strOoooO0O)) {
                    i3 = iOooo0O0;
                } else if (OooO0Oo.equals(strOoooO0O)) {
                    i4 = iOooo0O0;
                } else if (OooO0o0.equals(strOoooO0O)) {
                    i5 = iOooo0O0;
                } else if (OooO0o.equals(strOoooO0O)) {
                    i6 = iOooo0O0;
                }
            }
            c4797oooOOoo.OooOO0();
            return new GregorianCalendar(i, i2, i3, i4, i5, i6);
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Calendar calendar) throws IOException {
            if (calendar == null) {
                c4811oooOoOOo.OooOoOO();
                return;
            }
            c4811oooOoOOo.OooO0Oo();
            c4811oooOoOOo.OooOOoo(OooO00o);
            c4811oooOoOOo.Oooooo(calendar.get(1));
            c4811oooOoOOo.OooOOoo(OooO0O0);
            c4811oooOoOOo.Oooooo(calendar.get(2));
            c4811oooOoOOo.OooOOoo(OooO0OO);
            c4811oooOoOOo.Oooooo(calendar.get(5));
            c4811oooOoOOo.OooOOoo(OooO0Oo);
            c4811oooOoOOo.Oooooo(calendar.get(11));
            c4811oooOoOOo.OooOOoo(OooO0o0);
            c4811oooOoOOo.Oooooo(calendar.get(12));
            c4811oooOoOOo.OooOOoo(OooO0o);
            c4811oooOoOOo.Oooooo(calendar.get(13));
            c4811oooOoOOo.OooOO0();
        }
    }

    public static class OooOo implements QB {
        public final /* synthetic */ C1391cC OooOOoo;
        public final /* synthetic */ PB OooOo00;

        public OooOo(C1391cC c1391cC, PB pb) {
            this.OooOOoo = c1391cC;
            this.OooOo00 = pb;
        }

        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            if (c1391cC.equals(this.OooOOoo)) {
                return this.OooOo00;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOo0, reason: case insensitive filesystem */
    public static class C1026OooOo0 extends PB<AbstractC4789oooOOOoo> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public AbstractC4789oooOOOoo OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            switch (C1032OooOoo.OooO00o[c4797oooOOoo.OooooOo().ordinal()]) {
                case 1:
                    return new C4796oooOOoOo((Number) new O00O0O(c4797oooOOoo.OoooOo0()));
                case 2:
                    return new C4796oooOOoOo(Boolean.valueOf(c4797oooOOoo.OooOoOO()));
                case 3:
                    return new C4796oooOOoOo(c4797oooOOoo.OoooOo0());
                case 4:
                    c4797oooOOoo.o000oOoO();
                    return C4793oooOOo0o.OooOOoo;
                case 5:
                    C4785oooOOOOo c4785oooOOOOo = new C4785oooOOOOo();
                    c4797oooOOoo.OooO00o();
                    while (c4797oooOOoo.OooOOO0()) {
                        c4785oooOOOOo.OooOo0o(OooO0o0(c4797oooOOoo));
                    }
                    c4797oooOOoo.OooO0oo();
                    return c4785oooOOOOo;
                case 6:
                    C4790oooOOo c4790oooOOo = new C4790oooOOo();
                    c4797oooOOoo.OooO0O0();
                    while (c4797oooOOoo.OooOOO0()) {
                        c4790oooOOo.OooOo0o(c4797oooOOoo.OoooO0O(), OooO0o0(c4797oooOOoo));
                    }
                    c4797oooOOoo.OooOO0();
                    return c4790oooOOo;
                default:
                    throw new IllegalArgumentException();
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, AbstractC4789oooOOOoo abstractC4789oooOOOoo) throws IOException {
            if (abstractC4789oooOOOoo == null || abstractC4789oooOOOoo.OooOo00()) {
                c4811oooOoOOo.OooOoOO();
                return;
            }
            if (abstractC4789oooOOOoo.OooOo0O()) {
                C4796oooOOoOo c4796oooOOoOoOooOOO = abstractC4789oooOOOoo.OooOOO();
                if (c4796oooOOoOoOooOOO.OooOoO()) {
                    c4811oooOoOOo.o00o0O(c4796oooOOoOoOooOOO.OooOOOo());
                    return;
                } else if (c4796oooOOoOoOooOOO.OooOo()) {
                    c4811oooOoOOo.oo000o(c4796oooOOoOoOooOOO.OooO0Oo());
                    return;
                } else {
                    c4811oooOoOOo.o00ooo(c4796oooOOoOoOooOOO.OooOOo());
                    return;
                }
            }
            if (abstractC4789oooOOOoo.OooOOoo()) {
                c4811oooOoOOo.OooO0OO();
                Iterator<AbstractC4789oooOOOoo> it = abstractC4789oooOOOoo.OooOO0O().iterator();
                while (it.hasNext()) {
                    OooO(c4811oooOoOOo, it.next());
                }
                c4811oooOoOOo.OooO0oo();
                return;
            }
            if (!abstractC4789oooOOOoo.OooOo0()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC4789oooOOOoo.getClass());
            }
            c4811oooOoOOo.OooO0Oo();
            for (Map.Entry<String, AbstractC4789oooOOOoo> entry : abstractC4789oooOOOoo.OooOOO0().OooOooO()) {
                c4811oooOoOOo.OooOOoo(entry.getKey());
                OooO(c4811oooOoOOo, entry.getValue());
            }
            c4811oooOoOOo.OooOO0();
        }
    }

    public static class OooOo00 extends PB<Locale> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Locale OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(c4797oooOOoo.OoooOo0(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            if (strNextToken2 == null && strNextToken3 == null) {
                return new Locale(strNextToken);
            }
            return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Locale locale) throws IOException {
            c4811oooOoOOo.o00ooo(locale == null ? null : locale.toString());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOo0O, reason: case insensitive filesystem */
    public static class C1027OooOo0O extends PB<BitSet> {
        /* JADX WARN: Code duplicated, block: B:15:0x002e  */
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public BitSet OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            BitSet bitSet = new BitSet();
            c4797oooOOoo.OooO00o();
            EnumC4806oooOoO0O enumC4806oooOoO0OOooooOo = c4797oooOOoo.OooooOo();
            int i = 0;
            while (enumC4806oooOoO0OOooooOo != EnumC4806oooOoO0O.END_ARRAY) {
                int i2 = C1032OooOoo.OooO00o[enumC4806oooOoO0OOooooOo.ordinal()];
                boolean zOooOoOO = true;
                if (i2 != 1) {
                    if (i2 == 2) {
                        zOooOoOO = c4797oooOOoo.OooOoOO();
                    } else {
                        if (i2 != 3) {
                            throw new C4804oooOoO0("Invalid bitset value type: " + enumC4806oooOoO0OOooooOo);
                        }
                        String strOoooOo0 = c4797oooOOoo.OoooOo0();
                        try {
                            if (Integer.parseInt(strOoooOo0) == 0) {
                                zOooOoOO = false;
                            }
                        } catch (NumberFormatException unused) {
                            throw new C4804oooOoO0("Error: Expecting: bitset number value (1, 0), Found: " + strOoooOo0);
                        }
                    }
                } else if (c4797oooOOoo.Oooo0O0() == 0) {
                    zOooOoOO = false;
                }
                if (zOooOoOO) {
                    bitSet.set(i);
                }
                i++;
                enumC4806oooOoO0OOooooOo = c4797oooOOoo.OooooOo();
            }
            c4797oooOOoo.OooO0oo();
            return bitSet;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, BitSet bitSet) throws IOException {
            c4811oooOoOOo.OooO0OO();
            int length = bitSet.length();
            for (int i = 0; i < length; i++) {
                c4811oooOoOOo.Oooooo(bitSet.get(i) ? 1L : 0L);
            }
            c4811oooOoOOo.OooO0oo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOo0o, reason: case insensitive filesystem */
    public static class C1028OooOo0o implements QB {
        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            Class<? super T> clsOooO0o = c1391cC.OooO0o();
            if (!Enum.class.isAssignableFrom(clsOooO0o) || clsOooO0o == Enum.class) {
                return null;
            }
            if (!clsOooO0o.isEnum()) {
                clsOooO0o = clsOooO0o.getSuperclass();
            }
            return new C1039Oooo0OO(clsOooO0o);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOoO, reason: case insensitive filesystem */
    public static class C1029OooOoO implements QB {
        public final /* synthetic */ Class OooOOoo;
        public final /* synthetic */ PB OooOo0;
        public final /* synthetic */ Class OooOo00;

        public C1029OooOoO(Class cls, Class cls2, PB pb) {
            this.OooOOoo = cls;
            this.OooOo00 = cls2;
            this.OooOo0 = pb;
        }

        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            Class<? super T> clsOooO0o = c1391cC.OooO0o();
            if (clsOooO0o == this.OooOOoo || clsOooO0o == this.OooOo00) {
                return this.OooOo0;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.OooOo00.getName() + C2676o0O0oo00.Oooo0o + this.OooOOoo.getName() + ",adapter=" + this.OooOo0 + "]";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOoO0, reason: case insensitive filesystem */
    public static class C1030OooOoO0 implements QB {
        public final /* synthetic */ Class OooOOoo;
        public final /* synthetic */ PB OooOo00;

        public C1030OooOoO0(Class cls, PB pb) {
            this.OooOOoo = cls;
            this.OooOo00 = pb;
        }

        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            if (c1391cC.OooO0o() == this.OooOOoo) {
                return this.OooOo00;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.OooOOoo.getName() + ",adapter=" + this.OooOo00 + "]";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOoOO, reason: case insensitive filesystem */
    public static class C1031OooOoOO implements QB {
        public final /* synthetic */ Class OooOOoo;
        public final /* synthetic */ PB OooOo0;
        public final /* synthetic */ Class OooOo00;

        public C1031OooOoOO(Class cls, Class cls2, PB pb) {
            this.OooOOoo = cls;
            this.OooOo00 = cls2;
            this.OooOo0 = pb;
        }

        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            Class<? super T> clsOooO0o = c1391cC.OooO0o();
            if (clsOooO0o == this.OooOOoo || clsOooO0o == this.OooOo00) {
                return this.OooOo0;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.OooOOoo.getName() + C2676o0O0oo00.Oooo0o + this.OooOo00.getName() + ",adapter=" + this.OooOo0 + "]";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOoo, reason: case insensitive filesystem */
    public static /* synthetic */ class C1032OooOoo {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[EnumC4806oooOoO0O.values().length];
            OooO00o = iArr;
            try {
                iArr[EnumC4806oooOoO0O.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.BOOLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.BEGIN_ARRAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.BEGIN_OBJECT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.END_DOCUMENT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.NAME.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.END_OBJECT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                OooO00o[EnumC4806oooOoO0O.END_ARRAY.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOoo0, reason: case insensitive filesystem */
    public static class C1033OooOoo0 implements QB {
        public final /* synthetic */ Class OooOOoo;
        public final /* synthetic */ PB OooOo00;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* JADX INFO: renamed from: com.ninja.engine.SB$OooOoo0$OooO00o */
        public class OooO00o<T1> extends PB<T1> {
            public final /* synthetic */ Class OooO00o;

            public OooO00o(Class cls) {
                this.OooO00o = cls;
            }

            @Override // com.ninja.engine.PB
            public void OooO(C4811oooOoOOo c4811oooOoOOo, T1 t1) throws IOException {
                C1033OooOoo0.this.OooOo00.OooO(c4811oooOoOOo, t1);
            }

            @Override // com.ninja.engine.PB
            public T1 OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
                T1 t1 = (T1) C1033OooOoo0.this.OooOo00.OooO0o0(c4797oooOOoo);
                if (t1 == null || this.OooO00o.isInstance(t1)) {
                    return t1;
                }
                throw new C4804oooOoO0("Expected a " + this.OooO00o.getName() + " but was " + t1.getClass().getName());
            }
        }

        public C1033OooOoo0(Class cls, PB pb) {
            this.OooOOoo = cls;
            this.OooOo00 = pb;
        }

        @Override // com.ninja.engine.QB
        public <T2> PB<T2> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T2> c1391cC) {
            Class<? super T2> clsOooO0o = c1391cC.OooO0o();
            if (this.OooOOoo.isAssignableFrom(clsOooO0o)) {
                return new OooO00o(clsOooO0o);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.OooOOoo.getName() + ",adapter=" + this.OooOo00 + "]";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOooO, reason: case insensitive filesystem */
    public static class C1034OooOooO extends PB<Boolean> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Boolean OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.STRING ? Boolean.valueOf(Boolean.parseBoolean(c4797oooOOoo.OoooOo0())) : Boolean.valueOf(c4797oooOOoo.OooOoOO());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Boolean bool) throws IOException {
            c4811oooOoOOo.o00Oo0(bool);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$OooOooo, reason: case insensitive filesystem */
    public static class C1035OooOooo extends PB<Boolean> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Boolean OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return Boolean.valueOf(c4797oooOOoo.OoooOo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Boolean bool) throws IOException {
            c4811oooOoOOo.o00ooo(bool == null ? "null" : bool.toString());
        }
    }

    public static class Oooo0 extends PB<AtomicInteger> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public AtomicInteger OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            try {
                return new AtomicInteger(c4797oooOOoo.Oooo0O0());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, AtomicInteger atomicInteger) throws IOException {
            c4811oooOoOOo.Oooooo(atomicInteger.get());
        }
    }

    public static class Oooo000 extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                return Byte.valueOf((byte) c4797oooOOoo.Oooo0O0());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$Oooo00O, reason: case insensitive filesystem */
    public static class C1036Oooo00O extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                return Short.valueOf((short) c4797oooOOoo.Oooo0O0());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$Oooo00o, reason: case insensitive filesystem */
    public static class C1037Oooo00o extends PB<Number> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public Number OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
                c4797oooOOoo.o000oOoO();
                return null;
            }
            try {
                return Integer.valueOf(c4797oooOOoo.Oooo0O0());
            } catch (NumberFormatException e) {
                throw new C4804oooOoO0(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, Number number) throws IOException {
            c4811oooOoOOo.o00o0O(number);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$Oooo0O0, reason: case insensitive filesystem */
    public static class C1038Oooo0O0 extends PB<AtomicBoolean> {
        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            return new AtomicBoolean(c4797oooOOoo.OooOoOO());
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, AtomicBoolean atomicBoolean) throws IOException {
            c4811oooOoOOo.oo000o(atomicBoolean.get());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.SB$Oooo0OO, reason: case insensitive filesystem */
    public static final class C1039Oooo0OO<T extends Enum<T>> extends PB<T> {
        public final Map<String, T> OooO00o = new HashMap();
        public final Map<T, String> OooO0O0 = new HashMap();

        public C1039Oooo0OO(Class<T> cls) {
            try {
                for (T t : cls.getEnumConstants()) {
                    String strName = t.name();
                    InterfaceC4924oq interfaceC4924oq = (InterfaceC4924oq) cls.getField(strName).getAnnotation(InterfaceC4924oq.class);
                    if (interfaceC4924oq != null) {
                        strName = interfaceC4924oq.value();
                        for (String str : interfaceC4924oq.alternate()) {
                            this.OooO00o.put(str, t);
                        }
                    }
                    this.OooO00o.put(strName, t);
                    this.OooO0O0.put(t, strName);
                }
            } catch (NoSuchFieldException e) {
                throw new AssertionError(e);
            }
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
        public T OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
            if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
                return this.OooO00o.get(c4797oooOOoo.OoooOo0());
            }
            c4797oooOOoo.o000oOoO();
            return null;
        }

        @Override // com.ninja.engine.PB
        /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
        public void OooO(C4811oooOoOOo c4811oooOoOOo, T t) throws IOException {
            c4811oooOoOOo.o00ooo(t == null ? null : this.OooO0O0.get(t));
        }
    }

    static {
        PB<Class> pbOooO0Oo = new OooOO0O().OooO0Oo();
        OooO00o = pbOooO0Oo;
        OooO0O0 = OooO0O0(Class.class, pbOooO0Oo);
        PB<BitSet> pbOooO0Oo2 = new C1027OooOo0O().OooO0Oo();
        OooO0OO = pbOooO0Oo2;
        OooO0Oo = OooO0O0(BitSet.class, pbOooO0Oo2);
        C1034OooOooO c1034OooOooO = new C1034OooOooO();
        OooO0o0 = c1034OooOooO;
        OooO0o = new C1035OooOooo();
        OooO0oO = OooO0OO(Boolean.TYPE, Boolean.class, c1034OooOooO);
        Oooo000 oooo000 = new Oooo000();
        OooO0oo = oooo000;
        OooO = OooO0OO(Byte.TYPE, Byte.class, oooo000);
        C1036Oooo00O c1036Oooo00O = new C1036Oooo00O();
        OooOO0 = c1036Oooo00O;
        OooOO0O = OooO0OO(Short.TYPE, Short.class, c1036Oooo00O);
        C1037Oooo00o c1037Oooo00o = new C1037Oooo00o();
        OooOO0o = c1037Oooo00o;
        OooOOO0 = OooO0OO(Integer.TYPE, Integer.class, c1037Oooo00o);
        PB<AtomicInteger> pbOooO0Oo3 = new Oooo0().OooO0Oo();
        OooOOO = pbOooO0Oo3;
        OooOOOO = OooO0O0(AtomicInteger.class, pbOooO0Oo3);
        PB<AtomicBoolean> pbOooO0Oo4 = new C1038Oooo0O0().OooO0Oo();
        OooOOOo = pbOooO0Oo4;
        OooOOo0 = OooO0O0(AtomicBoolean.class, pbOooO0Oo4);
        PB<AtomicIntegerArray> pbOooO0Oo5 = new OooO00o().OooO0Oo();
        OooOOo = pbOooO0Oo5;
        OooOOoo = OooO0O0(AtomicIntegerArray.class, pbOooO0Oo5);
        OooOo00 = new OooO0O0();
        OooOo0 = new OooO0OO();
        OooOo0O = new C1017OooO0Oo();
        C1018OooO0o0 c1018OooO0o0 = new C1018OooO0o0();
        OooOo0o = c1018OooO0o0;
        OooOo = OooO0O0(Number.class, c1018OooO0o0);
        OooO0o oooO0o = new OooO0o();
        OooOoO0 = oooO0o;
        OooOoO = OooO0OO(Character.TYPE, Character.class, oooO0o);
        C1019OooO0oO c1019OooO0oO = new C1019OooO0oO();
        OooOoOO = c1019OooO0oO;
        OooOoo0 = new C1020OooO0oo();
        OooOoo = new OooO();
        OooOooO = OooO0O0(String.class, c1019OooO0oO);
        OooOO0 oooOO0 = new OooOO0();
        OooOooo = oooOO0;
        Oooo000 = OooO0O0(StringBuilder.class, oooOO0);
        C1021OooOO0o c1021OooOO0o = new C1021OooOO0o();
        Oooo00O = c1021OooOO0o;
        Oooo00o = OooO0O0(StringBuffer.class, c1021OooOO0o);
        OooOOO0 oooOOO0 = new OooOOO0();
        Oooo0 = oooOOO0;
        Oooo0O0 = OooO0O0(URL.class, oooOOO0);
        OooOOO oooOOO = new OooOOO();
        Oooo0OO = oooOOO;
        Oooo0o0 = OooO0O0(URI.class, oooOOO);
        OooOOOO oooOOOO = new OooOOOO();
        Oooo0o = oooOOOO;
        Oooo0oO = OooO0o0(InetAddress.class, oooOOOO);
        C1022OooOOOo c1022OooOOOo = new C1022OooOOOo();
        Oooo0oo = c1022OooOOOo;
        Oooo = OooO0O0(UUID.class, c1022OooOOOo);
        PB<Currency> pbOooO0Oo6 = new C1024OooOOo0().OooO0Oo();
        OoooO00 = pbOooO0Oo6;
        OoooO0 = OooO0O0(Currency.class, pbOooO0Oo6);
        OoooO0O = new C1023OooOOo();
        C1025OooOOoo c1025OooOOoo = new C1025OooOOoo();
        OoooO = c1025OooOOoo;
        OoooOO0 = OooO0Oo(Calendar.class, GregorianCalendar.class, c1025OooOOoo);
        OooOo00 oooOo00 = new OooOo00();
        o000oOoO = oooOo00;
        OoooOOO = OooO0O0(Locale.class, oooOo00);
        C1026OooOo0 c1026OooOo0 = new C1026OooOo0();
        OoooOOo = c1026OooOo0;
        OoooOo0 = OooO0o0(AbstractC4789oooOOOoo.class, c1026OooOo0);
        OoooOoO = new C1028OooOo0o();
    }

    public SB() {
        throw new UnsupportedOperationException();
    }

    public static <TT> QB OooO00o(C1391cC<TT> c1391cC, PB<TT> pb) {
        return new OooOo(c1391cC, pb);
    }

    public static <TT> QB OooO0O0(Class<TT> cls, PB<TT> pb) {
        return new C1030OooOoO0(cls, pb);
    }

    public static <TT> QB OooO0OO(Class<TT> cls, Class<TT> cls2, PB<? super TT> pb) {
        return new C1029OooOoO(cls, cls2, pb);
    }

    public static <TT> QB OooO0Oo(Class<TT> cls, Class<? extends TT> cls2, PB<? super TT> pb) {
        return new C1031OooOoOO(cls, cls2, pb);
    }

    public static <T1> QB OooO0o0(Class<T1> cls, PB<T1> pb) {
        return new C1033OooOoo0(cls, pb);
    }
}
