package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.oOO0oo0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3541oOO0oo0o {
    public static final AbstractC3541oOO0oo0o OooO00o = new OooO00o();
    public static final AbstractC3541oOO0oo0o OooO0O0 = new OooO0O0();
    public static final AbstractC3541oOO0oo0o OooO0OO = new OooO0OO();
    public static final AbstractC3541oOO0oo0o OooO0Oo = new C3542OooO0Oo();
    public static final AbstractC3541oOO0oo0o OooO0o0 = new C3543OooO0o0();

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0o$OooO00o */
    public class OooO00o extends AbstractC3541oOO0oo0o {
        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO00o() {
            return true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0O0() {
            return true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo) {
            return enumC3413oO0oOo == EnumC3413oO0oOo.REMOTE;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0Oo(boolean z, EnumC3413oO0oOo enumC3413oO0oOo, EnumC3764oOOooooO enumC3764oOOooooO) {
            return (enumC3413oO0oOo == EnumC3413oO0oOo.RESOURCE_DISK_CACHE || enumC3413oO0oOo == EnumC3413oO0oOo.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0o$OooO0O0 */
    public class OooO0O0 extends AbstractC3541oOO0oo0o {
        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO00o() {
            return false;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0O0() {
            return false;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo) {
            return false;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0Oo(boolean z, EnumC3413oO0oOo enumC3413oO0oOo, EnumC3764oOOooooO enumC3764oOOooooO) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0o$OooO0OO */
    public class OooO0OO extends AbstractC3541oOO0oo0o {
        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO00o() {
            return true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0O0() {
            return false;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo) {
            return (enumC3413oO0oOo == EnumC3413oO0oOo.DATA_DISK_CACHE || enumC3413oO0oOo == EnumC3413oO0oOo.MEMORY_CACHE) ? false : true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0Oo(boolean z, EnumC3413oO0oOo enumC3413oO0oOo, EnumC3764oOOooooO enumC3764oOOooooO) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0o$OooO0Oo, reason: case insensitive filesystem */
    public class C3542OooO0Oo extends AbstractC3541oOO0oo0o {
        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO00o() {
            return false;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0O0() {
            return true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo) {
            return false;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0Oo(boolean z, EnumC3413oO0oOo enumC3413oO0oOo, EnumC3764oOOooooO enumC3764oOOooooO) {
            return (enumC3413oO0oOo == EnumC3413oO0oOo.RESOURCE_DISK_CACHE || enumC3413oO0oOo == EnumC3413oO0oOo.MEMORY_CACHE) ? false : true;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oOO0oo0o$OooO0o0, reason: case insensitive filesystem */
    public class C3543OooO0o0 extends AbstractC3541oOO0oo0o {
        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO00o() {
            return true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0O0() {
            return true;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo) {
            return enumC3413oO0oOo == EnumC3413oO0oOo.REMOTE;
        }

        @Override // com.ninja.engine.AbstractC3541oOO0oo0o
        public boolean OooO0Oo(boolean z, EnumC3413oO0oOo enumC3413oO0oOo, EnumC3764oOOooooO enumC3764oOOooooO) {
            return ((z && enumC3413oO0oOo == EnumC3413oO0oOo.DATA_DISK_CACHE) || enumC3413oO0oOo == EnumC3413oO0oOo.LOCAL) && enumC3764oOOooooO == EnumC3764oOOooooO.TRANSFORMED;
        }
    }

    public abstract boolean OooO00o();

    public abstract boolean OooO0O0();

    public abstract boolean OooO0OO(EnumC3413oO0oOo enumC3413oO0oOo);

    public abstract boolean OooO0Oo(boolean z, EnumC3413oO0oOo enumC3413oO0oOo, EnumC3764oOOooooO enumC3764oOOooooO);
}
