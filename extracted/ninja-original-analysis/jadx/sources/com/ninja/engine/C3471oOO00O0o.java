package com.ninja.engine;

import java.io.IOException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: com.ninja.engine.oOO00O0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3471oOO00O0o extends PB<Date> {
    public static final String OooO0Oo = "DefaultDateTypeAdapter";
    public final Class<? extends Date> OooO00o;
    public final DateFormat OooO0O0;
    public final DateFormat OooO0OO;

    public C3471oOO00O0o(int i, int i2) {
        this((Class<? extends Date>) Date.class, DateFormat.getDateTimeInstance(i, i2, Locale.US), DateFormat.getDateTimeInstance(i, i2));
    }

    public final Date OooOO0(String str) {
        Date date;
        synchronized (this.OooO0OO) {
            try {
                try {
                    try {
                        date = this.OooO0OO.parse(str);
                    } catch (ParseException e) {
                        throw new C4804oooOoO0(str, e);
                    }
                } catch (ParseException unused) {
                    return C4536ooOOO0O.OooO0oO(str, new ParsePosition(0));
                }
            } catch (ParseException unused2) {
                return this.OooO0O0.parse(str);
            }
        }
        return date;
    }

    @Override // com.ninja.engine.PB
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public Date OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        if (c4797oooOOoo.OooooOo() != EnumC4806oooOoO0O.STRING) {
            throw new C4794oooOOoO("The date should be a string value");
        }
        Date dateOooOO0 = OooOO0(c4797oooOOoo.OoooOo0());
        Class<? extends Date> cls = this.OooO00o;
        if (cls == Date.class) {
            return dateOooOO0;
        }
        if (cls == Timestamp.class) {
            return new Timestamp(dateOooOO0.getTime());
        }
        if (cls == java.sql.Date.class) {
            return new java.sql.Date(dateOooOO0.getTime());
        }
        throw new AssertionError();
    }

    @Override // com.ninja.engine.PB
    /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
    public void OooO(C4811oooOoOOo c4811oooOoOOo, Date date) throws IOException {
        synchronized (this.OooO0OO) {
            c4811oooOoOOo.o00ooo(this.OooO0O0.format(date));
        }
    }

    public String toString() {
        return OooO0Oo + '(' + this.OooO0OO.getClass().getSimpleName() + ')';
    }

    public C3471oOO00O0o(Class<? extends Date> cls) {
        this(cls, DateFormat.getDateTimeInstance(2, 2, Locale.US), DateFormat.getDateTimeInstance(2, 2));
    }

    public C3471oOO00O0o(Class<? extends Date> cls, int i) {
        this(cls, DateFormat.getDateInstance(i, Locale.US), DateFormat.getDateInstance(i));
    }

    public C3471oOO00O0o(Class<? extends Date> cls, int i, int i2) {
        this(cls, DateFormat.getDateTimeInstance(i, i2, Locale.US), DateFormat.getDateTimeInstance(i, i2));
    }

    public C3471oOO00O0o(Class<? extends Date> cls, String str) {
        this(cls, new SimpleDateFormat(str, Locale.US), new SimpleDateFormat(str));
    }

    public C3471oOO00O0o(Class<? extends Date> cls, DateFormat dateFormat, DateFormat dateFormat2) {
        if (cls == Date.class || cls == java.sql.Date.class || cls == Timestamp.class) {
            this.OooO00o = cls;
            this.OooO0O0 = dateFormat;
            this.OooO0OO = dateFormat2;
            return;
        }
        throw new IllegalArgumentException("Date type must be one of " + Date.class + ", " + Timestamp.class + ", or " + java.sql.Date.class + " but was " + cls);
    }
}
