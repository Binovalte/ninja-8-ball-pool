package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.zg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5617zg {
    public static final boolean OooO00o = false;

    /* JADX INFO: renamed from: com.ninja.engine.zg$OooO00o */
    public interface OooO00o<T> {
        boolean OooO00o(T t);

        T OooO0O0();

        void OooO0OO(T[] tArr, int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.zg$OooO0O0 */
    public static class OooO0O0<T> implements OooO00o<T> {
        public final Object[] OooO00o;
        public int OooO0O0;

        public OooO0O0(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.OooO00o = new Object[i];
        }

        @Override // com.ninja.engine.C5617zg.OooO00o
        public boolean OooO00o(T t) {
            int i = this.OooO0O0;
            Object[] objArr = this.OooO00o;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.OooO0O0 = i + 1;
            return true;
        }

        @Override // com.ninja.engine.C5617zg.OooO00o
        public T OooO0O0() {
            int i = this.OooO0O0;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.OooO00o;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.OooO0O0 = i - 1;
            return t;
        }

        @Override // com.ninja.engine.C5617zg.OooO00o
        public void OooO0OO(T[] tArr, int i) {
            if (i > tArr.length) {
                i = tArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                T t = tArr[i2];
                int i3 = this.OooO0O0;
                Object[] objArr = this.OooO00o;
                if (i3 < objArr.length) {
                    objArr[i3] = t;
                    this.OooO0O0 = i3 + 1;
                }
            }
        }

        public final boolean OooO0Oo(T t) {
            for (int i = 0; i < this.OooO0O0; i++) {
                if (this.OooO00o[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }
}
