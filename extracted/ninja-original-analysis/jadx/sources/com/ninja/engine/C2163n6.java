package com.ninja.engine;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: renamed from: com.ninja.engine.n6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@TargetApi(19)
public class C2163n6 implements InterfaceC0515Dd, InterfaceC4376oo0ooO00 {
    public final String OooO0Oo;
    public final C2091m6 OooO0o;
    public final Path OooO00o = new Path();
    public final Path OooO0O0 = new Path();
    public final Path OooO0OO = new Path();
    public final List<InterfaceC0515Dd> OooO0o0 = new ArrayList();

    /* JADX INFO: renamed from: com.ninja.engine.n6$OooO00o */
    public static /* synthetic */ class OooO00o {
        public static final /* synthetic */ int[] OooO00o;

        static {
            int[] iArr = new int[C2091m6.OooO00o.values().length];
            OooO00o = iArr;
            try {
                iArr[C2091m6.OooO00o.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                OooO00o[C2091m6.OooO00o.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                OooO00o[C2091m6.OooO00o.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                OooO00o[C2091m6.OooO00o.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                OooO00o[C2091m6.OooO00o.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C2163n6(C2091m6 c2091m6) {
        this.OooO0Oo = c2091m6.OooO0OO();
        this.OooO0o = c2091m6;
    }

    public final void OooO00o() {
        for (int i = 0; i < this.OooO0o0.size(); i++) {
            this.OooO0OO.addPath(this.OooO0o0.get(i).OooO0oO());
        }
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public void OooO0O0(List<InterfaceC3253oO00ooO0> list, List<InterfaceC3253oO00ooO0> list2) {
        for (int i = 0; i < this.OooO0o0.size(); i++) {
            this.OooO0o0.get(i).OooO0O0(list, list2);
        }
    }

    @Override // com.ninja.engine.InterfaceC4376oo0ooO00
    public void OooO0Oo(ListIterator<InterfaceC3253oO00ooO0> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC3253oO00ooO0 interfaceC3253oO00ooO0Previous = listIterator.previous();
            if (interfaceC3253oO00ooO0Previous instanceof InterfaceC0515Dd) {
                this.OooO0o0.add((InterfaceC0515Dd) interfaceC3253oO00ooO0Previous);
                listIterator.remove();
            }
        }
    }

    @TargetApi(19)
    public final void OooO0o0(Path.Op op) {
        this.OooO0O0.reset();
        this.OooO00o.reset();
        for (int size = this.OooO0o0.size() - 1; size >= 1; size--) {
            InterfaceC0515Dd interfaceC0515Dd = this.OooO0o0.get(size);
            if (interfaceC0515Dd instanceof C3254oO00ooOO) {
                C3254oO00ooOO c3254oO00ooOO = (C3254oO00ooOO) interfaceC0515Dd;
                List<InterfaceC0515Dd> listOooOO0 = c3254oO00ooOO.OooOO0();
                for (int size2 = listOooOO0.size() - 1; size2 >= 0; size2--) {
                    Path pathOooO0oO = listOooOO0.get(size2).OooO0oO();
                    pathOooO0oO.transform(c3254oO00ooOO.OooOO0O());
                    this.OooO0O0.addPath(pathOooO0oO);
                }
            } else {
                this.OooO0O0.addPath(interfaceC0515Dd.OooO0oO());
            }
        }
        InterfaceC0515Dd interfaceC0515Dd2 = this.OooO0o0.get(0);
        if (interfaceC0515Dd2 instanceof C3254oO00ooOO) {
            C3254oO00ooOO c3254oO00ooOO2 = (C3254oO00ooOO) interfaceC0515Dd2;
            List<InterfaceC0515Dd> listOooOO1 = c3254oO00ooOO2.OooOO0();
            for (int i = 0; i < listOooOO1.size(); i++) {
                Path pathOooO0oO2 = listOooOO1.get(i).OooO0oO();
                pathOooO0oO2.transform(c3254oO00ooOO2.OooOO0O());
                this.OooO00o.addPath(pathOooO0oO2);
            }
        } else {
            this.OooO00o.set(interfaceC0515Dd2.OooO0oO());
        }
        this.OooO0OO.op(this.OooO00o, this.OooO0O0, op);
    }

    @Override // com.ninja.engine.InterfaceC0515Dd
    public Path OooO0oO() {
        Path.Op op;
        this.OooO0OO.reset();
        if (this.OooO0o.OooO0Oo()) {
            return this.OooO0OO;
        }
        int i = OooO00o.OooO00o[this.OooO0o.OooO0O0().ordinal()];
        if (i != 1) {
            if (i == 2) {
                op = Path.Op.UNION;
            } else if (i == 3) {
                op = Path.Op.REVERSE_DIFFERENCE;
            } else if (i == 4) {
                op = Path.Op.INTERSECT;
            } else if (i == 5) {
                op = Path.Op.XOR;
            }
            OooO0o0(op);
        } else {
            OooO00o();
        }
        return this.OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC3253oO00ooO0
    public String getName() {
        return this.OooO0Oo;
    }
}
