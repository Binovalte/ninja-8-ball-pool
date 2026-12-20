package com.ninja.engine;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1300am(24)
public final class OO00o0 implements OO000O0 {
    public final LocaleList OooO00o;

    public OO00o0(Object obj) {
        this.OooO00o = oO0000O0.OooO00o(obj);
    }

    @Override // com.ninja.engine.OO000O0
    public int OooO00o(Locale locale) {
        return this.OooO00o.indexOf(locale);
    }

    @Override // com.ninja.engine.OO000O0
    public String OooO0O0() {
        return this.OooO00o.toLanguageTags();
    }

    @Override // com.ninja.engine.OO000O0
    public Object OooO0OO() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.OO000O0
    @InterfaceC0711Ka
    public Locale OooO0Oo(@InterfaceC1485da String[] strArr) {
        return this.OooO00o.getFirstMatch(strArr);
    }

    public boolean equals(Object obj) {
        return this.OooO00o.equals(((OO000O0) obj).OooO0OO());
    }

    @Override // com.ninja.engine.OO000O0
    public Locale get(int i) {
        return this.OooO00o.get(i);
    }

    public int hashCode() {
        return this.OooO00o.hashCode();
    }

    @Override // com.ninja.engine.OO000O0
    public boolean isEmpty() {
        return this.OooO00o.isEmpty();
    }

    @Override // com.ninja.engine.OO000O0
    public int size() {
        return this.OooO00o.size();
    }

    public String toString() {
        return this.OooO00o.toString();
    }
}
