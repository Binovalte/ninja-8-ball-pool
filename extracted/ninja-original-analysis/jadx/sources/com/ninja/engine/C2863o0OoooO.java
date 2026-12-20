package com.ninja.engine;

import com.app.framework.utils.ShellUtils;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.o0OoooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2863o0OoooO extends C2844o0Ooo implements Iterable<C2862o0Oooo0o> {

    /* JADX INFO: renamed from: com.ninja.engine.o0OoooO$OooO00o */
    public static class OooO00o implements Iterator<C2862o0Oooo0o> {
        public C2863o0OoooO OooOOoo;
        public int OooOo00 = 0;

        public OooO00o(C2863o0OoooO c2863o0OoooO) {
            this.OooOOoo = c2863o0OoooO;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C2862o0Oooo0o next() {
            C2862o0Oooo0o c2862o0Oooo0o = (C2862o0Oooo0o) this.OooOOoo.OooOoO.get(this.OooOo00);
            this.OooOo00++;
            return c2862o0Oooo0o;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.OooOo00 < this.OooOOoo.size();
        }
    }

    public C2863o0OoooO(char[] cArr) {
        super(cArr);
    }

    public static C2863o0OoooO OoooooO(char[] cArr) {
        return new C2863o0OoooO(cArr);
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo() {
        StringBuilder sb = new StringBuilder(OooO0oO() + "{ ");
        boolean z = true;
        for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(c2861o0Oooo0.OooOoo());
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override // com.ninja.engine.C2861o0Oooo0
    public String OooOoo0(int i, int i2) {
        StringBuilder sb = new StringBuilder(OooO0oO());
        sb.append("{\n");
        boolean z = true;
        for (C2861o0Oooo0 c2861o0Oooo0 : this.OooOoO) {
            if (z) {
                z = false;
            } else {
                sb.append(",\n");
            }
            sb.append(c2861o0Oooo0.OooOoo0(C2861o0Oooo0.OooOoO0 + i, i2 - 1));
        }
        sb.append(ShellUtils.COMMAND_LINE_END);
        OooO0OO(sb, i);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.ninja.engine.C2844o0Ooo, com.ninja.engine.C2861o0Oooo0
    @InterfaceC1485da
    /* JADX INFO: renamed from: Ooooooo, reason: merged with bridge method [inline-methods] */
    public C2863o0OoooO clone() {
        return (C2863o0OoooO) super.clone();
    }

    @Override // java.lang.Iterable
    public Iterator<C2862o0Oooo0o> iterator() {
        return new OooO00o(this);
    }

    public String o0OoOo0() {
        return OooOoo0(0, 0);
    }
}
