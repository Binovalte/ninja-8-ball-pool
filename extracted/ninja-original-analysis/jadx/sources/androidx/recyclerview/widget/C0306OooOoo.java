package androidx.recyclerview.widget;

import android.view.View;
import com.ninja.engine.C2517o00oO00O;
import com.ninja.engine.o0OOO0O0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0306OooOoo {
    public static final int OooO = 4;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 0;
    public static final int OooO0o0 = 4;
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 2;
    public static final int OooOO0 = 4;
    public static final int OooOO0O = 16;
    public static final int OooOO0o = 32;
    public static final int OooOOO = 8;
    public static final int OooOOO0 = 64;
    public static final int OooOOOO = 256;
    public static final int OooOOOo = 512;
    public static final int OooOOo = 12;
    public static final int OooOOo0 = 1024;
    public static final int OooOOoo = 4096;
    public static final int OooOo0 = 16384;
    public static final int OooOo00 = 8192;
    public static final int OooOo0O = 7;
    public final OooO0O0 OooO00o;
    public OooO00o OooO0O0 = new OooO00o();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo$OooO00o */
    public static class OooO00o {
        public int OooO00o = 0;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;
        public int OooO0o0;

        public void OooO00o(int i) {
            this.OooO00o = i | this.OooO00o;
        }

        public boolean OooO0O0() {
            int i = this.OooO00o;
            if ((i & 7) != 0 && (i & OooO0OO(this.OooO0Oo, this.OooO0O0)) == 0) {
                return false;
            }
            int i2 = this.OooO00o;
            if ((i2 & C2517o00oO00O.OooOOOO) != 0 && (i2 & (OooO0OO(this.OooO0Oo, this.OooO0OO) << 4)) == 0) {
                return false;
            }
            int i3 = this.OooO00o;
            if ((i3 & o0OOO0O0.OooO0O0.OooO0o) != 0 && (i3 & (OooO0OO(this.OooO0o0, this.OooO0O0) << 8)) == 0) {
                return false;
            }
            int i4 = this.OooO00o;
            return (i4 & 28672) == 0 || (i4 & (OooO0OO(this.OooO0o0, this.OooO0OO) << 12)) != 0;
        }

        public int OooO0OO(int i, int i2) {
            if (i > i2) {
                return 1;
            }
            return i == i2 ? 2 : 4;
        }

        public void OooO0Oo() {
            this.OooO00o = 0;
        }

        public void OooO0o0(int i, int i2, int i3, int i4) {
            this.OooO0O0 = i;
            this.OooO0OO = i2;
            this.OooO0Oo = i3;
            this.OooO0o0 = i4;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo$OooO0O0 */
    public interface OooO0O0 {
        View OooO00o(int i);

        int OooO0O0(View view);

        int OooO0OO();

        int OooO0Oo();

        int OooO0o0(View view);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.OooOoo$OooO0OO */
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0OO {
    }

    public C0306OooOoo(OooO0O0 oooO0O0) {
        this.OooO00o = oooO0O0;
    }

    public View OooO00o(int i, int i2, int i3, int i4) {
        int iOooO0OO = this.OooO00o.OooO0OO();
        int iOooO0Oo = this.OooO00o.OooO0Oo();
        int i5 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            View viewOooO00o = this.OooO00o.OooO00o(i);
            this.OooO0O0.OooO0o0(iOooO0OO, iOooO0Oo, this.OooO00o.OooO0O0(viewOooO00o), this.OooO00o.OooO0o0(viewOooO00o));
            if (i3 != 0) {
                this.OooO0O0.OooO0Oo();
                this.OooO0O0.OooO00o(i3);
                if (this.OooO0O0.OooO0O0()) {
                    return viewOooO00o;
                }
            }
            if (i4 != 0) {
                this.OooO0O0.OooO0Oo();
                this.OooO0O0.OooO00o(i4);
                if (this.OooO0O0.OooO0O0()) {
                    view = viewOooO00o;
                }
            }
            i += i5;
        }
        return view;
    }

    public boolean OooO0O0(View view, int i) {
        this.OooO0O0.OooO0o0(this.OooO00o.OooO0OO(), this.OooO00o.OooO0Oo(), this.OooO00o.OooO0O0(view), this.OooO00o.OooO0o0(view));
        if (i == 0) {
            return false;
        }
        this.OooO0O0.OooO0Oo();
        this.OooO0O0.OooO00o(i);
        return this.OooO0O0.OooO0O0();
    }
}
