package com.ninja.engine;

/* JADX INFO: renamed from: com.ninja.engine.Ol, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0849Ol {

    /* JADX INFO: renamed from: com.ninja.engine.Ol$OooO00o */
    public enum OooO00o {
        RUNNING(false),
        PAUSED(false),
        CLEARED(false),
        SUCCESS(true),
        FAILED(true);

        public final boolean OooOOoo;

        OooO00o(boolean z) {
            this.OooOOoo = z;
        }

        public boolean OooO0Oo() {
            return this.OooOOoo;
        }
    }

    boolean OooO(InterfaceC0751Ll interfaceC0751Ll);

    boolean OooO00o();

    void OooO0O0(InterfaceC0751Ll interfaceC0751Ll);

    void OooO0OO(InterfaceC0751Ll interfaceC0751Ll);

    InterfaceC0849Ol OooO0o0();

    boolean OooO0oO(InterfaceC0751Ll interfaceC0751Ll);

    boolean OooO0oo(InterfaceC0751Ll interfaceC0751Ll);
}
