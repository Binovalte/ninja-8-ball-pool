package com.ninja.engine;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oo0o00oo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4309oo0o00oo {
    public C0783Ml<Bitmap> OooO;
    public final InterfaceC4298oo0o00 OooO00o;
    public final Handler OooO0O0;
    public final List<OooO0O0> OooO0OO;
    public final ComponentCallbacks2C1054Sl OooO0Oo;
    public boolean OooO0o;
    public final InterfaceC2734o0OOOo0 OooO0o0;
    public boolean OooO0oO;
    public boolean OooO0oo;
    public OooO00o OooOO0;
    public boolean OooOO0O;
    public OooO00o OooOO0o;
    public EA<Bitmap> OooOOO;
    public Bitmap OooOOO0;
    public OooO00o OooOOOO;

    @InterfaceC0711Ka
    public InterfaceC4310OooO0Oo OooOOOo;
    public int OooOOo;
    public int OooOOo0;
    public int OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00oo$OooO00o */
    @PH
    public static class OooO00o extends AbstractC4582ooOOoOO0<Bitmap> {
        public final long OooOo;
        public final Handler OooOo0O;
        public final int OooOo0o;
        public Bitmap OooOoO0;

        public OooO00o(Handler handler, int i, long j) {
            this.OooOo0O = handler;
            this.OooOo0o = i;
            this.OooOo = j;
        }

        public Bitmap OooO00o() {
            return this.OooOoO0;
        }

        @Override // com.ninja.engine.Nx
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public void OooOO0O(@InterfaceC1485da Bitmap bitmap, @InterfaceC0711Ka InterfaceC1733hB<? super Bitmap> interfaceC1733hB) {
            this.OooOoO0 = bitmap;
            this.OooOo0O.sendMessageAtTime(this.OooOo0O.obtainMessage(1, this), this.OooOo);
        }

        @Override // com.ninja.engine.Nx
        public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
            this.OooOoO0 = null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00oo$OooO0O0 */
    public interface OooO0O0 {
        void OooO00o();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00oo$OooO0OO */
    public class OooO0OO implements Handler.Callback {
        public static final int OooO0Oo = 1;
        public static final int OooO0o0 = 2;

        public OooO0OO() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 1) {
                C4309oo0o00oo.this.OooOOOO((OooO00o) message.obj);
                return true;
            }
            if (i != 2) {
                return false;
            }
            C4309oo0o00oo.this.OooO0Oo.OooOoo((OooO00o) message.obj);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oo0o00oo$OooO0Oo, reason: case insensitive filesystem */
    @PH
    public interface InterfaceC4310OooO0Oo {
        void OooO00o();
    }

    public C4309oo0o00oo(com.bumptech.glide.OooO00o oooO00o, InterfaceC4298oo0o00 interfaceC4298oo0o00, int i, int i2, EA<Bitmap> ea, Bitmap bitmap) {
        this(oooO00o.OooO0oo(), com.bumptech.glide.OooO00o.Oooo000(oooO00o.OooOO0()), interfaceC4298oo0o00, null, OooOO0O(com.bumptech.glide.OooO00o.Oooo000(oooO00o.OooOO0()), i, i2), ea, bitmap);
    }

    public static InterfaceC4889ooooOoO OooO0oO() {
        return new C4015ob(Double.valueOf(Math.random()));
    }

    public static C0783Ml<Bitmap> OooOO0O(ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl, int i, int i2) {
        return componentCallbacks2C1054Sl.OooOo().OooOO0(C1133Vl.o0000o(AbstractC3541oOO0oo0o.OooO0O0).o0000OOo(true).o0000O00(true).o000000O(i, i2));
    }

    public int OooO() {
        return this.OooOOoo;
    }

    public void OooO00o() {
        this.OooO0OO.clear();
        OooOOOo();
        OooOo0();
        OooO00o oooO00o = this.OooOO0;
        if (oooO00o != null) {
            this.OooO0Oo.OooOoo(oooO00o);
            this.OooOO0 = null;
        }
        OooO00o oooO00o2 = this.OooOO0o;
        if (oooO00o2 != null) {
            this.OooO0Oo.OooOoo(oooO00o2);
            this.OooOO0o = null;
        }
        OooO00o oooO00o3 = this.OooOOOO;
        if (oooO00o3 != null) {
            this.OooO0Oo.OooOoo(oooO00o3);
            this.OooOOOO = null;
        }
        this.OooO00o.clear();
        this.OooOO0O = true;
    }

    public ByteBuffer OooO0O0() {
        return this.OooO00o.OooOO0o().asReadOnlyBuffer();
    }

    public Bitmap OooO0OO() {
        OooO00o oooO00o = this.OooOO0;
        return oooO00o != null ? oooO00o.OooO00o() : this.OooOOO0;
    }

    public int OooO0Oo() {
        OooO00o oooO00o = this.OooOO0;
        if (oooO00o != null) {
            return oooO00o.OooOo0o;
        }
        return -1;
    }

    public int OooO0o() {
        return this.OooO00o.OooO0o0();
    }

    public Bitmap OooO0o0() {
        return this.OooOOO0;
    }

    public EA<Bitmap> OooO0oo() {
        return this.OooOOO;
    }

    public int OooOO0() {
        return this.OooO00o.OooOOoo();
    }

    public int OooOO0o() {
        return this.OooO00o.OooOOo() + this.OooOOo0;
    }

    public final void OooOOO() {
        if (!this.OooO0o || this.OooO0oO) {
            return;
        }
        if (this.OooO0oo) {
            C1760hh.OooO0O0(this.OooOOOO == null, "Pending target must be null when starting from the first frame");
            this.OooO00o.OooOOO0();
            this.OooO0oo = false;
        }
        OooO00o oooO00o = this.OooOOOO;
        if (oooO00o != null) {
            this.OooOOOO = null;
            OooOOOO(oooO00o);
            return;
        }
        this.OooO0oO = true;
        long jUptimeMillis = SystemClock.uptimeMillis() + ((long) this.OooO00o.OooO0o());
        this.OooO00o.OooO0Oo();
        this.OooOO0o = new OooO00o(this.OooO0O0, this.OooO00o.OooOOO(), jUptimeMillis);
        this.OooO.OooOO0(C1133Vl.o000OO0O(OooO0oO())).OooOOO(this.OooO00o).o000O00(this.OooOO0o);
    }

    public int OooOOO0() {
        return this.OooOOo;
    }

    @PH
    public void OooOOOO(OooO00o oooO00o) {
        InterfaceC4310OooO0Oo interfaceC4310OooO0Oo = this.OooOOOo;
        if (interfaceC4310OooO0Oo != null) {
            interfaceC4310OooO0Oo.OooO00o();
        }
        this.OooO0oO = false;
        if (this.OooOO0O) {
            this.OooO0O0.obtainMessage(2, oooO00o).sendToTarget();
            return;
        }
        if (!this.OooO0o) {
            if (this.OooO0oo) {
                this.OooO0O0.obtainMessage(2, oooO00o).sendToTarget();
                return;
            } else {
                this.OooOOOO = oooO00o;
                return;
            }
        }
        if (oooO00o.OooO00o() != null) {
            OooOOOo();
            OooO00o oooO00o2 = this.OooOO0;
            this.OooOO0 = oooO00o;
            for (int size = this.OooO0OO.size() - 1; size >= 0; size--) {
                this.OooO0OO.get(size).OooO00o();
            }
            if (oooO00o2 != null) {
                this.OooO0O0.obtainMessage(2, oooO00o2).sendToTarget();
            }
        }
        OooOOO();
    }

    public final void OooOOOo() {
        Bitmap bitmap = this.OooOOO0;
        if (bitmap != null) {
            this.OooO0o0.OooO0Oo(bitmap);
            this.OooOOO0 = null;
        }
    }

    public void OooOOo() {
        C1760hh.OooO0O0(!this.OooO0o, "Can't restart a running animation");
        this.OooO0oo = true;
        OooO00o oooO00o = this.OooOOOO;
        if (oooO00o != null) {
            this.OooO0Oo.OooOoo(oooO00o);
            this.OooOOOO = null;
        }
    }

    public void OooOOo0(EA<Bitmap> ea, Bitmap bitmap) {
        this.OooOOO = (EA) C1760hh.OooO0o0(ea);
        this.OooOOO0 = (Bitmap) C1760hh.OooO0o0(bitmap);
        this.OooO = this.OooO.OooOO0(new C1133Vl().o0000O0O(ea));
        this.OooOOo0 = C1465dF.OooO(bitmap);
        this.OooOOo = bitmap.getWidth();
        this.OooOOoo = bitmap.getHeight();
    }

    @PH
    public void OooOOoo(@InterfaceC0711Ka InterfaceC4310OooO0Oo interfaceC4310OooO0Oo) {
        this.OooOOOo = interfaceC4310OooO0Oo;
    }

    public final void OooOo0() {
        this.OooO0o = false;
    }

    public final void OooOo00() {
        if (this.OooO0o) {
            return;
        }
        this.OooO0o = true;
        this.OooOO0O = false;
        OooOOO();
    }

    public void OooOo0O(OooO0O0 oooO0O0) {
        if (this.OooOO0O) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (this.OooO0OO.contains(oooO0O0)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = this.OooO0OO.isEmpty();
        this.OooO0OO.add(oooO0O0);
        if (zIsEmpty) {
            OooOo00();
        }
    }

    public void OooOo0o(OooO0O0 oooO0O0) {
        this.OooO0OO.remove(oooO0O0);
        if (this.OooO0OO.isEmpty()) {
            OooOo0();
        }
    }

    public C4309oo0o00oo(InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, ComponentCallbacks2C1054Sl componentCallbacks2C1054Sl, InterfaceC4298oo0o00 interfaceC4298oo0o00, Handler handler, C0783Ml<Bitmap> c0783Ml, EA<Bitmap> ea, Bitmap bitmap) {
        this.OooO0OO = new ArrayList();
        this.OooO0Oo = componentCallbacks2C1054Sl;
        handler = handler == null ? new Handler(Looper.getMainLooper(), new OooO0OO()) : handler;
        this.OooO0o0 = interfaceC2734o0OOOo0;
        this.OooO0O0 = handler;
        this.OooO = c0783Ml;
        this.OooO00o = interfaceC4298oo0o00;
        OooOOo0(ea, bitmap);
    }
}
