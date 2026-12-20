package com.ninja.engine;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0OO00OO<K, A> {
    public final InterfaceC2693OooO0Oo<K> OooO0OO;

    @InterfaceC0711Ka
    public F<A> OooO0o0;
    public final List<OooO0O0> OooO00o = new ArrayList(1);
    public boolean OooO0O0 = false;
    public float OooO0Oo = 0.0f;

    @InterfaceC0711Ka
    public A OooO0o = null;
    public float OooO0oO = -1.0f;
    public float OooO0oo = -1.0f;

    public interface OooO0O0 {
        void OooO00o();
    }

    public static final class OooO0OO<T> implements InterfaceC2693OooO0Oo<T> {
        public OooO0OO() {
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean OooO00o(float f) {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public O0<T> OooO0O0() {
            throw new IllegalStateException("not implemented");
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean OooO0OO(float f) {
            return false;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public float OooO0Oo() {
            return 1.0f;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public float OooO0o0() {
            return 0.0f;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00OO$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC2693OooO0Oo<T> {
        boolean OooO00o(float f);

        O0<T> OooO0O0();

        boolean OooO0OO(float f);

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        float OooO0Oo();

        @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
        float OooO0o0();

        boolean isEmpty();
    }

    public static final class OooO0o<T> implements InterfaceC2693OooO0Oo<T> {

        @InterfaceC1485da
        public final O0<T> OooO00o;
        public float OooO0O0 = -1.0f;

        public OooO0o(List<? extends O0<T>> list) {
            this.OooO00o = list.get(0);
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean OooO00o(float f) {
            if (this.OooO0O0 == f) {
                return true;
            }
            this.OooO0O0 = f;
            return false;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public O0<T> OooO0O0() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean OooO0OO(float f) {
            return !this.OooO00o.OooO0oo();
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public float OooO0Oo() {
            return this.OooO00o.OooO0O0();
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public float OooO0o0() {
            return this.OooO00o.OooO0o0();
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o0OO00OO$OooO0o0, reason: case insensitive filesystem */
    public static final class C2694OooO0o0<T> implements InterfaceC2693OooO0Oo<T> {
        public final List<? extends O0<T>> OooO00o;
        public O0<T> OooO0OO = null;
        public float OooO0Oo = -1.0f;

        @InterfaceC1485da
        public O0<T> OooO0O0 = OooO0o(0.0f);

        public C2694OooO0o0(List<? extends O0<T>> list) {
            this.OooO00o = list;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean OooO00o(float f) {
            O0<T> o0 = this.OooO0OO;
            O0<T> o1 = this.OooO0O0;
            if (o0 == o1 && this.OooO0Oo == f) {
                return true;
            }
            this.OooO0OO = o1;
            this.OooO0Oo = f;
            return false;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        @InterfaceC1485da
        public O0<T> OooO0O0() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean OooO0OO(float f) {
            if (this.OooO0O0.OooO00o(f)) {
                return !this.OooO0O0.OooO0oo();
            }
            this.OooO0O0 = OooO0o(f);
            return true;
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public float OooO0Oo() {
            List<? extends O0<T>> list = this.OooO00o;
            return list.get(list.size() - 1).OooO0O0();
        }

        public final O0<T> OooO0o(float f) {
            List<? extends O0<T>> list = this.OooO00o;
            O0<T> o0 = list.get(list.size() - 1);
            if (f >= o0.OooO0o0()) {
                return o0;
            }
            for (int size = this.OooO00o.size() - 2; size >= 1; size--) {
                O0<T> o1 = this.OooO00o.get(size);
                if (this.OooO0O0 != o1 && o1.OooO00o(f)) {
                    return o1;
                }
            }
            return this.OooO00o.get(0);
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public float OooO0o0() {
            return this.OooO00o.get(0).OooO0o0();
        }

        @Override // com.ninja.engine.o0OO00OO.InterfaceC2693OooO0Oo
        public boolean isEmpty() {
            return false;
        }
    }

    public o0OO00OO(List<? extends O0<K>> list) {
        this.OooO0OO = OooOOOO(list);
    }

    public static <T> InterfaceC2693OooO0Oo<T> OooOOOO(List<? extends O0<T>> list) {
        if (list.isEmpty()) {
            return new OooO0OO();
        }
        return list.size() == 1 ? new OooO0o(list) : new C2694OooO0o0(list);
    }

    public abstract A OooO(O0<K> o0, float f);

    public void OooO00o(OooO0O0 oooO0O0) {
        this.OooO00o.add(oooO0O0);
    }

    public O0<K> OooO0O0() {
        O0000O00.OooO00o("BaseKeyframeAnimation#getCurrentKeyframe");
        O0<K> o0OooO0O0 = this.OooO0OO.OooO0O0();
        O0000O00.OooO0O0("BaseKeyframeAnimation#getCurrentKeyframe");
        return o0OooO0O0;
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public float OooO0OO() {
        if (this.OooO0oo == -1.0f) {
            this.OooO0oo = this.OooO0OO.OooO0Oo();
        }
        return this.OooO0oo;
    }

    public float OooO0Oo() {
        O0<K> o0OooO0O0 = OooO0O0();
        if (o0OooO0O0.OooO0oo()) {
            return 0.0f;
        }
        return o0OooO0O0.OooO0Oo.getInterpolation(OooO0o0());
    }

    public float OooO0o() {
        return this.OooO0Oo;
    }

    public float OooO0o0() {
        if (this.OooO0O0) {
            return 0.0f;
        }
        O0<K> o0OooO0O0 = OooO0O0();
        if (o0OooO0O0.OooO0oo()) {
            return 0.0f;
        }
        return (this.OooO0Oo - o0OooO0O0.OooO0o0()) / (o0OooO0O0.OooO0O0() - o0OooO0O0.OooO0o0());
    }

    @InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o)
    public final float OooO0oO() {
        if (this.OooO0oO == -1.0f) {
            this.OooO0oO = this.OooO0OO.OooO0o0();
        }
        return this.OooO0oO;
    }

    public A OooO0oo() {
        float fOooO0o0 = OooO0o0();
        if (this.OooO0o0 == null && this.OooO0OO.OooO00o(fOooO0o0)) {
            return this.OooO0o;
        }
        O0<K> o0OooO0O0 = OooO0O0();
        Interpolator interpolator = o0OooO0O0.OooO0o0;
        A aOooO = (interpolator == null || o0OooO0O0.OooO0o == null) ? OooO(o0OooO0O0, OooO0Oo()) : OooOO0(o0OooO0O0, fOooO0o0, interpolator.getInterpolation(fOooO0o0), o0OooO0O0.OooO0o.getInterpolation(fOooO0o0));
        this.OooO0o = aOooO;
        return aOooO;
    }

    public A OooOO0(O0<K> o0, float f, float f2, float f3) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    public void OooOO0O() {
        for (int i = 0; i < this.OooO00o.size(); i++) {
            this.OooO00o.get(i).OooO00o();
        }
    }

    public void OooOO0o() {
        this.OooO0O0 = true;
    }

    public void OooOOO(@InterfaceC0711Ka F<A> f) {
        F<A> f2 = this.OooO0o0;
        if (f2 != null) {
            f2.OooO0OO(null);
        }
        this.OooO0o0 = f;
        if (f != null) {
            f.OooO0OO(this);
        }
    }

    public void OooOOO0(@InterfaceC4054oo000OO(from = 0.0d, to = C3348oO0OooO0.OooO00o) float f) {
        if (this.OooO0OO.isEmpty()) {
            return;
        }
        if (f < OooO0oO()) {
            f = OooO0oO();
        } else if (f > OooO0OO()) {
            f = OooO0OO();
        }
        if (f == this.OooO0Oo) {
            return;
        }
        this.OooO0Oo = f;
        if (this.OooO0OO.OooO0OO(f)) {
            OooOO0O();
        }
    }
}
