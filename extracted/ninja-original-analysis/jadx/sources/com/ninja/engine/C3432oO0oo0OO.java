package com.ninja.engine;

import java.io.IOException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.oO0oo0OO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3432oO0oo0OO extends PB<Date> {
    public static final QB OooO0OO = new OooO00o();
    public final DateFormat OooO00o = DateFormat.getDateTimeInstance(2, 2, Locale.US);
    public final DateFormat OooO0O0 = DateFormat.getDateTimeInstance(2, 2);

    /* JADX INFO: renamed from: com.ninja.engine.oO0oo0OO$OooO00o */
    public static class OooO00o implements QB {
        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            if (c1391cC.OooO0o() == Date.class) {
                return new C3432oO0oo0OO();
            }
            return null;
        }
    }

    private synchronized Date OooOO0(String str) {
        try {
            try {
                try {
                } catch (ParseException e) {
                    throw new C4804oooOoO0(str, e);
                }
            } catch (ParseException unused) {
                return C4536ooOOO0O.OooO0oO(str, new ParsePosition(0));
            }
        } catch (ParseException unused2) {
            return this.OooO00o.parse(str);
        }
        return this.OooO0O0.parse(str);
    }

    @Override // com.ninja.engine.PB
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public Date OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.NULL) {
            return OooOO0(c4797oooOOoo.OoooOo0());
        }
        c4797oooOOoo.o000oOoO();
        return null;
    }

    @Override // com.ninja.engine.PB
    /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
    public synchronized void OooO(C4811oooOoOOo c4811oooOoOOo, Date date) throws IOException {
        try {
            if (date == null) {
                c4811oooOoOOo.OooOoOO();
            } else {
                c4811oooOoOOo.o00ooo(this.OooO00o.format(date));
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
