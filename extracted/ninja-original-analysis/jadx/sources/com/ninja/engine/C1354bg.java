package com.ninja.engine;

import android.content.res.Configuration;

/* JADX INFO: renamed from: com.ninja.engine.bg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1354bg {
    public final boolean OooO00o;

    @InterfaceC1300am(26)
    @InterfaceC0687Ja
    public Configuration OooO0O0;

    public C1354bg(boolean z) {
        this.OooO00o = z;
    }

    @InterfaceC1300am(26)
    @InterfaceC1993ka
    public final Configuration OooO00o() {
        Configuration configuration = this.OooO0O0;
        if (configuration != null) {
            return configuration;
        }
        throw new IllegalStateException("PictureInPictureModeChangedInfo must be constructed with the constructor that takes a Configuration to access the newConfig. Are you running on an API 26 or higher device that makes this information available?".toString());
    }

    public final boolean OooO0O0() {
        return this.OooO00o;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @InterfaceC1300am(26)
    public C1354bg(boolean z, @InterfaceC1993ka Configuration configuration) {
        this(z);
        C4897ooooo0.OooOOOo(configuration, "newConfig");
        this.OooO0O0 = configuration;
    }
}
