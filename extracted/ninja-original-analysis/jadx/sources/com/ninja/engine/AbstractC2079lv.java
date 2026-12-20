package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.lv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2079lv {
    public static final boolean OooO00o = false;

    /* JADX INFO: renamed from: com.ninja.engine.lv$OooO0O0 */
    public static class OooO0O0 extends AbstractC2079lv {
        public volatile RuntimeException OooO0O0;

        public OooO0O0() {
            super();
        }

        @Override // com.ninja.engine.AbstractC2079lv
        public void OooO0O0(boolean z) {
            this.OooO0O0 = z ? new RuntimeException("Released") : null;
        }

        @Override // com.ninja.engine.AbstractC2079lv
        public void OooO0OO() {
            if (this.OooO0O0 != null) {
                throw new IllegalStateException("Already released", this.OooO0O0);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.lv$OooO0OO */
    public static class OooO0OO extends AbstractC2079lv {
        public volatile boolean OooO0O0;

        public OooO0OO() {
            super();
        }

        @Override // com.ninja.engine.AbstractC2079lv
        public void OooO0O0(boolean z) {
            this.OooO0O0 = z;
        }

        @Override // com.ninja.engine.AbstractC2079lv
        public void OooO0OO() {
            if (this.OooO0O0) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    public AbstractC2079lv() {
    }

    @InterfaceC1485da
    public static AbstractC2079lv OooO00o() {
        return new OooO0OO();
    }

    public abstract void OooO0O0(boolean z);

    public abstract void OooO0OO();
}
