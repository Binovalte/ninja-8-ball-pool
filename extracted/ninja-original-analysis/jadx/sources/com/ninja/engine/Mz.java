package com.ninja.engine;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4821oooOooO0(name = "TimersKt")
public final class Mz {

    @InterfaceC1585eu({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\nkotlin/concurrent/TimersKt$timerTask$1\n*L\n1#1,148:1\n*E\n"})
    public static final class OooO00o extends TimerTask {
        public final /* synthetic */ InterfaceC4234oo0OO00<TimerTask, C1736hE> OooOOoo;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
            this.OooOOoo = interfaceC4234oo0OO00;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.OooOOoo.OooOoO(this);
        }
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooO(Timer timer, long j, long j2, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(timer, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        timer.scheduleAtFixedRate(oooO00o, j, j2);
        return oooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final Timer OooO00o(String str, boolean z, long j, long j2, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.scheduleAtFixedRate(new OooO00o(interfaceC4234oo0OO00), j, j2);
        return timerOooOO0O;
    }

    @InterfaceC4629ooOoO0
    public static final Timer OooO0O0(String str, boolean z, Date date, long j, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(date, "startAt");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.scheduleAtFixedRate(new OooO00o(interfaceC4234oo0OO00), date, j);
        return timerOooOO0O;
    }

    public static /* synthetic */ Timer OooO0OO(String str, boolean z, long j, long j2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.scheduleAtFixedRate(new OooO00o(interfaceC4234oo0OO00), j, j2);
        return timerOooOO0O;
    }

    public static /* synthetic */ Timer OooO0Oo(String str, boolean z, Date date, long j, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        C4897ooooo0.OooOOOo(date, "startAt");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.scheduleAtFixedRate(new OooO00o(interfaceC4234oo0OO00), date, j);
        return timerOooOO0O;
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooO0o(Timer timer, long j, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(timer, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        timer.schedule(oooO00o, j);
        return oooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooO0o0(Timer timer, long j, long j2, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(timer, "<this>");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        timer.schedule(oooO00o, j, j2);
        return oooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooO0oO(Timer timer, Date date, long j, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(timer, "<this>");
        C4897ooooo0.OooOOOo(date, "time");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        timer.schedule(oooO00o, date, j);
        return oooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooO0oo(Timer timer, Date date, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(timer, "<this>");
        C4897ooooo0.OooOOOo(date, "time");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        timer.schedule(oooO00o, date);
        return oooO00o;
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooOO0(Timer timer, Date date, long j, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(timer, "<this>");
        C4897ooooo0.OooOOOo(date, "time");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        OooO00o oooO00o = new OooO00o(interfaceC4234oo0OO00);
        timer.scheduleAtFixedRate(oooO00o, date, j);
        return oooO00o;
    }

    @InterfaceC1993ka
    @InterfaceC5299ui
    public static final Timer OooOO0O(@InterfaceC0687Ja String str, boolean z) {
        return str == null ? new Timer(z) : new Timer(str, z);
    }

    @InterfaceC4629ooOoO0
    public static final Timer OooOO0o(String str, boolean z, long j, long j2, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.schedule(new OooO00o(interfaceC4234oo0OO00), j, j2);
        return timerOooOO0O;
    }

    public static /* synthetic */ Timer OooOOO(String str, boolean z, long j, long j2, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.schedule(new OooO00o(interfaceC4234oo0OO00), j, j2);
        return timerOooOO0O;
    }

    @InterfaceC4629ooOoO0
    public static final Timer OooOOO0(String str, boolean z, Date date, long j, InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(date, "startAt");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.schedule(new OooO00o(interfaceC4234oo0OO00), date, j);
        return timerOooOO0O;
    }

    public static /* synthetic */ Timer OooOOOO(String str, boolean z, Date date, long j, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        C4897ooooo0.OooOOOo(date, "startAt");
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        Timer timerOooOO0O = OooOO0O(str, z);
        timerOooOO0O.schedule(new OooO00o(interfaceC4234oo0OO00), date, j);
        return timerOooOO0O;
    }

    @InterfaceC4629ooOoO0
    public static final TimerTask OooOOOo(InterfaceC4234oo0OO00<? super TimerTask, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "action");
        return new OooO00o(interfaceC4234oo0OO00);
    }
}
