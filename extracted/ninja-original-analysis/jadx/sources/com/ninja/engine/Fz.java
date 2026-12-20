package com.ninja.engine;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class Fz extends PB<Time> {
    public static final QB OooO0O0 = new OooO00o();
    public final DateFormat OooO00o = new SimpleDateFormat("hh:mm:ss a");

    public static class OooO00o implements QB {
        @Override // com.ninja.engine.QB
        public <T> PB<T> OooO0OO(C4386oo0ooo0 c4386oo0ooo0, C1391cC<T> c1391cC) {
            if (c1391cC.OooO0o() == Time.class) {
                return new Fz();
            }
            return null;
        }
    }

    @Override // com.ninja.engine.PB
    /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
    public synchronized Time OooO0o0(C4797oooOOoo c4797oooOOoo) throws IOException {
        if (c4797oooOOoo.OooooOo() == EnumC4806oooOoO0O.NULL) {
            c4797oooOOoo.o000oOoO();
            return null;
        }
        try {
            return new Time(this.OooO00o.parse(c4797oooOOoo.OoooOo0()).getTime());
        } catch (ParseException e) {
            throw new C4804oooOoO0(e);
        }
    }

    @Override // com.ninja.engine.PB
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public synchronized void OooO(C4811oooOoOOo c4811oooOoOOo, Time time) throws IOException {
        c4811oooOoOOo.o00ooo(time == null ? null : this.OooO00o.format((Date) time));
    }
}
