package com.ninja.engine;

import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class TG {
    public Interpolator OooO0OO;
    public UG OooO0Oo;
    public boolean OooO0o0;
    public long OooO0O0 = -1;
    public final VG OooO0o = new OooO00o();
    public final ArrayList<SG> OooO00o = new ArrayList<>();

    public class OooO00o extends VG {
        public boolean OooO00o = false;
        public int OooO0O0 = 0;

        public OooO00o() {
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0O0(View view) {
            int i = this.OooO0O0 + 1;
            this.OooO0O0 = i;
            if (i == TG.this.OooO00o.size()) {
                UG ug = TG.this.OooO0Oo;
                if (ug != null) {
                    ug.OooO0O0(null);
                }
                OooO0Oo();
            }
        }

        @Override // com.ninja.engine.VG, com.ninja.engine.UG
        public void OooO0OO(View view) {
            if (this.OooO00o) {
                return;
            }
            this.OooO00o = true;
            UG ug = TG.this.OooO0Oo;
            if (ug != null) {
                ug.OooO0OO(null);
            }
        }

        public void OooO0Oo() {
            this.OooO0O0 = 0;
            this.OooO00o = false;
            TG.this.OooO0O0();
        }
    }

    public void OooO00o() {
        if (this.OooO0o0) {
            Iterator<SG> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                it.next().OooO0Oo();
            }
            this.OooO0o0 = false;
        }
    }

    public void OooO0O0() {
        this.OooO0o0 = false;
    }

    public TG OooO0OO(SG sg) {
        if (!this.OooO0o0) {
            this.OooO00o.add(sg);
        }
        return this;
    }

    public TG OooO0Oo(SG sg, SG sg2) {
        this.OooO00o.add(sg);
        sg2.OooOo0o(sg.OooO0o0());
        this.OooO00o.add(sg2);
        return this;
    }

    public TG OooO0o(Interpolator interpolator) {
        if (!this.OooO0o0) {
            this.OooO0OO = interpolator;
        }
        return this;
    }

    public TG OooO0o0(long j) {
        if (!this.OooO0o0) {
            this.OooO0O0 = j;
        }
        return this;
    }

    public TG OooO0oO(UG ug) {
        if (!this.OooO0o0) {
            this.OooO0Oo = ug;
        }
        return this;
    }

    public void OooO0oo() {
        if (this.OooO0o0) {
            return;
        }
        for (SG sg : this.OooO00o) {
            long j = this.OooO0O0;
            if (j >= 0) {
                sg.OooOOoo(j);
            }
            Interpolator interpolator = this.OooO0OO;
            if (interpolator != null) {
                sg.OooOo00(interpolator);
            }
            if (this.OooO0Oo != null) {
                sg.OooOo0(this.OooO0o);
            }
            sg.OooOoO0();
        }
        this.OooO0o0 = true;
    }
}
