package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: com.ninja.engine.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1791i1 implements InterfaceC1723h1 {

    @InterfaceC1993ka
    public final Matcher OooO00o;

    @InterfaceC1993ka
    public final CharSequence OooO0O0;

    @InterfaceC1993ka
    public final InterfaceC1593f1 OooO0OO;

    @InterfaceC0687Ja
    public List<String> OooO0Oo;

    /* JADX INFO: renamed from: com.ninja.engine.i1$OooO00o */
    public static final class OooO00o extends AbstractC0888OooOoo<String> {
        public OooO00o() {
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return C1791i1.this.OooO0o().groupCount() + 1;
        }

        public /* bridge */ boolean OooO0O0(String str) {
            return super.contains(str);
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public String get(int i) {
            String strGroup = C1791i1.this.OooO0o().group(i);
            return strGroup == null ? "" : strGroup;
        }

        public /* bridge */ int OooO0o0(String str) {
            return super.indexOf(str);
        }

        public /* bridge */ int OooO0oO(String str) {
            return super.lastIndexOf(str);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return OooO0O0((String) obj);
            }
            return false;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return OooO0o0((String) obj);
            }
            return -1;
        }

        @Override // com.ninja.engine.AbstractC0888OooOoo, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return OooO0oO((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.i1$OooO0O0 */
    public static final class OooO0O0 extends AbstractC0883OooOo0O<C1519e1> implements InterfaceC1655g1 {

        /* JADX INFO: renamed from: com.ninja.engine.i1$OooO0O0$OooO00o */
        public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<Integer, C1519e1> {
            public OooO00o() {
                super(1);
            }

            @InterfaceC0687Ja
            public final C1519e1 OooO0OO(int i) {
                return OooO0O0.this.get(i);
            }

            @Override // com.ninja.engine.InterfaceC4234oo0OO00
            public /* bridge */ /* synthetic */ C1519e1 OooOoO(Integer num) {
                return OooO0OO(num.intValue());
            }
        }

        public OooO0O0() {
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O
        public int OooO00o() {
            return C1791i1.this.OooO0o().groupCount() + 1;
        }

        public /* bridge */ boolean OooO0O0(C1519e1 c1519e1) {
            return super.contains(c1519e1);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof C1519e1) {
                return OooO0O0((C1519e1) obj);
            }
            return false;
        }

        @Override // com.ninja.engine.InterfaceC1593f1
        @InterfaceC0687Ja
        public C1519e1 get(int i) {
            C4661ooOoOoo c4661ooOoOooOooOO0 = C5040ql.OooOO0(C1791i1.this.OooO0o(), i);
            if (c4661ooOoOooOooOO0.OooO0O0().intValue() < 0) {
                return null;
            }
            String strGroup = C1791i1.this.OooO0o().group(i);
            C4897ooooo0.OooOOOO(strGroup, "group(...)");
            return new C1519e1(strGroup, c4661ooOoOooOooOO0);
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // com.ninja.engine.AbstractC0883OooOo0O, java.util.Collection, java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<C1519e1> iterator() {
            return C1911jq.o0000oOo(C3124o0ooooo0.o000O0o0(C3114o0oooOoO.Oooo0(this)), new OooO00o()).iterator();
        }

        @Override // com.ninja.engine.InterfaceC1655g1
        @InterfaceC0687Ja
        public C1519e1 get(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "name");
            return C1759hg.OooO00o.OooO0OO(C1791i1.this.OooO0o(), str);
        }
    }

    public C1791i1(@InterfaceC1993ka Matcher matcher, @InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(matcher, "matcher");
        C4897ooooo0.OooOOOo(charSequence, "input");
        this.OooO00o = matcher;
        this.OooO0O0 = charSequence;
        this.OooO0OO = new OooO0O0();
    }

    @Override // com.ninja.engine.InterfaceC1723h1
    @InterfaceC1993ka
    public InterfaceC1723h1.OooO0O0 OooO00o() {
        return InterfaceC1723h1.OooO00o.OooO00o(this);
    }

    @Override // com.ninja.engine.InterfaceC1723h1
    @InterfaceC1993ka
    public List<String> OooO0O0() {
        if (this.OooO0Oo == null) {
            this.OooO0Oo = new OooO00o();
        }
        List<String> list = this.OooO0Oo;
        C4897ooooo0.OooOOO0(list);
        return list;
    }

    @Override // com.ninja.engine.InterfaceC1723h1
    @InterfaceC1993ka
    public InterfaceC1593f1 OooO0OO() {
        return this.OooO0OO;
    }

    @Override // com.ninja.engine.InterfaceC1723h1
    @InterfaceC1993ka
    public C4661ooOoOoo OooO0Oo() {
        return C5040ql.OooO(OooO0o());
    }

    public final MatchResult OooO0o() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.InterfaceC1723h1
    @InterfaceC1993ka
    public String getValue() {
        String strGroup = OooO0o().group();
        C4897ooooo0.OooOOOO(strGroup, "group(...)");
        return strGroup;
    }

    @Override // com.ninja.engine.InterfaceC1723h1
    @InterfaceC0687Ja
    public InterfaceC1723h1 next() {
        int iEnd = OooO0o().end() + (OooO0o().end() == OooO0o().start() ? 1 : 0);
        if (iEnd > this.OooO0O0.length()) {
            return null;
        }
        Matcher matcher = this.OooO00o.pattern().matcher(this.OooO0O0);
        C4897ooooo0.OooOOOO(matcher, "matcher(...)");
        return C5040ql.OooO0o(matcher, iEnd, this.OooO0O0);
    }
}
