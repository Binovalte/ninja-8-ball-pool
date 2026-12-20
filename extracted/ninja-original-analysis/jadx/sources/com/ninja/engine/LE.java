package com.ninja.engine;

import android.content.UriMatcher;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public class LE {
    @InterfaceC1485da
    public static InterfaceC5240th<Uri> OooO0O0(@InterfaceC1485da final UriMatcher uriMatcher) {
        return new InterfaceC5240th() { // from class: com.ninja.engine.KE
            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO0OO(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                return C5178sh.OooO00o(this, interfaceC5240th);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public /* synthetic */ InterfaceC5240th negate() {
                return C5178sh.OooO0O0(this);
            }

            @Override // com.ninja.engine.InterfaceC5240th
            public final boolean test(Object obj) {
                return LE.OooO0OO(uriMatcher, (Uri) obj);
            }
        };
    }

    public static /* synthetic */ boolean OooO0OO(UriMatcher uriMatcher, Uri uri) {
        return uriMatcher.match(uri) != -1;
    }
}
