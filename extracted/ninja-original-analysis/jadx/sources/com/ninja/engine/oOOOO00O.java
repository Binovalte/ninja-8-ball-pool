package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class oOOOO00O implements InterfaceC0813Nl {
    public HashMap<String, List<String>> OooO;
    public String OooO00o;
    public String OooO0O0;
    public String OooO0OO;
    public EnumC0573Fh OooO0Oo = EnumC0573Fh.MEDIUM;
    public int OooO0o;
    public Object OooO0o0;
    public int OooO0oO;
    public String OooO0oo;

    public oOOOO00O(String str, String str2, String str3) {
        this.OooO00o = str;
        this.OooO0O0 = str2;
        this.OooO0OO = str3;
    }

    @Override // com.ninja.engine.InterfaceC0813Nl
    /* JADX INFO: renamed from: OooO, reason: merged with bridge method [inline-methods] */
    public oOOOO00O OooO0o0(EnumC0573Fh enumC0573Fh) {
        this.OooO0Oo = enumC0573Fh;
        return this;
    }

    public C3636oOOOoo00 OooO0o() {
        return new C3636oOOOoo00(this);
    }

    @Override // com.ninja.engine.InterfaceC0813Nl
    /* JADX INFO: renamed from: OooO0oO, reason: merged with bridge method [inline-methods] */
    public oOOOO00O OooO00o(int i) {
        this.OooO0oO = i;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC0813Nl
    /* JADX INFO: renamed from: OooO0oo, reason: merged with bridge method [inline-methods] */
    public oOOOO00O setHeader(String str, String str2) {
        if (this.OooO == null) {
            this.OooO = new HashMap<>();
        }
        List<String> arrayList = this.OooO.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.OooO.put(str, arrayList);
        }
        if (!arrayList.contains(str2)) {
            arrayList.add(str2);
        }
        return this;
    }

    @Override // com.ninja.engine.InterfaceC0813Nl
    /* JADX INFO: renamed from: OooOO0, reason: merged with bridge method [inline-methods] */
    public oOOOO00O OooO0Oo(int i) {
        this.OooO0o = i;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC0813Nl
    /* JADX INFO: renamed from: OooOO0O, reason: merged with bridge method [inline-methods] */
    public oOOOO00O OooO0OO(Object obj) {
        this.OooO0o0 = obj;
        return this;
    }

    @Override // com.ninja.engine.InterfaceC0813Nl
    /* JADX INFO: renamed from: OooOO0o, reason: merged with bridge method [inline-methods] */
    public oOOOO00O OooO0O0(String str) {
        this.OooO0oo = str;
        return this;
    }
}
