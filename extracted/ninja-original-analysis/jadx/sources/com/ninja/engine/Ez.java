package com.ninja.engine;

import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class Ez {
    public static final Ez OooO0OO = new Ez(null, null);

    @InterfaceC0711Ka
    public final Long OooO00o;

    @InterfaceC0711Ka
    public final TimeZone OooO0O0;

    public Ez(@InterfaceC0711Ka Long l, @InterfaceC0711Ka TimeZone timeZone) {
        this.OooO00o = l;
        this.OooO0O0 = timeZone;
    }

    public static Ez OooO00o(long j) {
        return new Ez(Long.valueOf(j), null);
    }

    public static Ez OooO0O0(long j, @InterfaceC0711Ka TimeZone timeZone) {
        return new Ez(Long.valueOf(j), timeZone);
    }

    public static Ez OooO0o0() {
        return OooO0OO;
    }

    public Calendar OooO0OO() {
        return OooO0Oo(this.OooO0O0);
    }

    public Calendar OooO0Oo(@InterfaceC0711Ka TimeZone timeZone) {
        Calendar calendar = timeZone == null ? Calendar.getInstance() : Calendar.getInstance(timeZone);
        Long l = this.OooO00o;
        if (l != null) {
            calendar.setTimeInMillis(l.longValue());
        }
        return calendar;
    }
}
