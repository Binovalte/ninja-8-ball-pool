package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class O00O00 {
    public final C2374o00O0O0 OooO;
    public final List<InterfaceC4563ooOOOoo0> OooO00o;
    public final C1517e OooO0O0;
    public final String OooO0OO;
    public final long OooO0Oo;
    public final long OooO0o;
    public final OooO00o OooO0o0;

    @InterfaceC0711Ka
    public final String OooO0oO;
    public final List<V0> OooO0oo;
    public final int OooOO0;
    public final int OooOO0O;
    public final int OooOO0o;
    public final float OooOOO;
    public final float OooOOO0;
    public final int OooOOOO;
    public final int OooOOOo;

    @InterfaceC0711Ka
    public final C2362o00O0 OooOOo;

    @InterfaceC0711Ka
    public final C4158oo00o OooOOo0;

    @InterfaceC0711Ka
    public final C2366o00O000o OooOOoo;
    public final OooO0O0 OooOo0;
    public final List<O0<Float>> OooOo00;
    public final boolean OooOo0O;

    public enum OooO00o {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    public enum OooO0O0 {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public O00O00(List<InterfaceC4563ooOOOoo0> list, C1517e c1517e, String str, long j, OooO00o oooO00o, long j2, @InterfaceC0711Ka String str2, List<V0> list2, C2374o00O0O0 c2374o00O0O0, int i, int i2, int i3, float f, float f2, int i4, int i5, @InterfaceC0711Ka C4158oo00o c4158oo00o, @InterfaceC0711Ka C2362o00O0 c2362o00O0, List<O0<Float>> list3, OooO0O0 oooO0O0, @InterfaceC0711Ka C2366o00O000o c2366o00O000o, boolean z) {
        this.OooO00o = list;
        this.OooO0O0 = c1517e;
        this.OooO0OO = str;
        this.OooO0Oo = j;
        this.OooO0o0 = oooO00o;
        this.OooO0o = j2;
        this.OooO0oO = str2;
        this.OooO0oo = list2;
        this.OooO = c2374o00O0O0;
        this.OooOO0 = i;
        this.OooOO0O = i2;
        this.OooOO0o = i3;
        this.OooOOO0 = f;
        this.OooOOO = f2;
        this.OooOOOO = i4;
        this.OooOOOo = i5;
        this.OooOOo0 = c4158oo00o;
        this.OooOOo = c2362o00O0;
        this.OooOo00 = list3;
        this.OooOo0 = oooO0O0;
        this.OooOOoo = c2366o00O000o;
        this.OooOo0O = z;
    }

    public int OooO() {
        return this.OooOOOo;
    }

    public C1517e OooO00o() {
        return this.OooO0O0;
    }

    public long OooO0O0() {
        return this.OooO0Oo;
    }

    public List<O0<Float>> OooO0OO() {
        return this.OooOo00;
    }

    public OooO00o OooO0Oo() {
        return this.OooO0o0;
    }

    public OooO0O0 OooO0o() {
        return this.OooOo0;
    }

    public List<V0> OooO0o0() {
        return this.OooO0oo;
    }

    public String OooO0oO() {
        return this.OooO0OO;
    }

    public long OooO0oo() {
        return this.OooO0o;
    }

    public int OooOO0() {
        return this.OooOOOO;
    }

    @InterfaceC0711Ka
    public String OooOO0O() {
        return this.OooO0oO;
    }

    public List<InterfaceC4563ooOOOoo0> OooOO0o() {
        return this.OooO00o;
    }

    public int OooOOO() {
        return this.OooOO0O;
    }

    public int OooOOO0() {
        return this.OooOO0o;
    }

    public int OooOOOO() {
        return this.OooOO0;
    }

    public float OooOOOo() {
        return this.OooOOO / this.OooO0O0.OooO0o0();
    }

    @InterfaceC0711Ka
    public C2362o00O0 OooOOo() {
        return this.OooOOo;
    }

    @InterfaceC0711Ka
    public C4158oo00o OooOOo0() {
        return this.OooOOo0;
    }

    @InterfaceC0711Ka
    public C2366o00O000o OooOOoo() {
        return this.OooOOoo;
    }

    public C2374o00O0O0 OooOo0() {
        return this.OooO;
    }

    public float OooOo00() {
        return this.OooOOO0;
    }

    public boolean OooOo0O() {
        return this.OooOo0O;
    }

    public String OooOo0o(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(OooO0oO());
        sb.append(ShellUtils.COMMAND_LINE_END);
        O00O00 o00o00OooOo0O = this.OooO0O0.OooOo0O(OooO0oo());
        if (o00o00OooOo0O != null) {
            String str2 = "\t\tParents: ";
            while (true) {
                sb.append(str2);
                sb.append(o00o00OooOo0O.OooO0oO());
                o00o00OooOo0O = this.OooO0O0.OooOo0O(o00o00OooOo0O.OooO0oo());
                if (o00o00OooOo0O == null) {
                    break;
                }
                str2 = "->";
            }
            sb.append(str);
            sb.append(ShellUtils.COMMAND_LINE_END);
        }
        if (!OooO0o0().isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(OooO0o0().size());
            sb.append(ShellUtils.COMMAND_LINE_END);
        }
        if (OooOOOO() != 0 && OooOOO() != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(OooOOOO()), Integer.valueOf(OooOOO()), Integer.valueOf(OooOOO0())));
        }
        if (!this.OooO00o.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (InterfaceC4563ooOOOoo0 interfaceC4563ooOOOoo0 : this.OooO00o) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(interfaceC4563ooOOOoo0);
                sb.append(ShellUtils.COMMAND_LINE_END);
            }
        }
        return sb.toString();
    }

    public String toString() {
        return OooOo0o("");
    }
}
