package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.ooOo0ooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC4818oooOoo0O
public final class C4628ooOo0ooo<E> {

    @InterfaceC0687Ja
    public final Object OooO00o;

    public /* synthetic */ C4628ooOo0ooo(Object obj) {
        this.OooO00o = obj;
    }

    public static String OooO(Object obj) {
        return "InlineList(holder=" + obj + ')';
    }

    public static final /* synthetic */ C4628ooOo0ooo OooO00o(Object obj) {
        return new C4628ooOo0ooo(obj);
    }

    public static /* synthetic */ Object OooO0OO(Object obj, int i, C3469oOO000oo c3469oOO000oo) {
        if ((i & 1) != 0) {
            obj = null;
        }
        return OooO0O0(obj);
    }

    public static boolean OooO0Oo(Object obj, Object obj2) {
        return (obj2 instanceof C4628ooOo0ooo) && C4897ooooo0.OooO0oO(obj, ((C4628ooOo0ooo) obj2).OooOO0());
    }

    public static final void OooO0o(Object obj, @InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof ArrayList)) {
            interfaceC4234oo0OO00.OooOoO(obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        int size = arrayList.size();
        while (true) {
            size--;
            if (-1 >= size) {
                return;
            } else {
                interfaceC4234oo0OO00.OooOoO((Object) arrayList.get(size));
            }
        }
    }

    public static final boolean OooO0o0(Object obj, Object obj2) {
        return C4897ooooo0.OooO0oO(obj, obj2);
    }

    public static int OooO0oO(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @InterfaceC1993ka
    public static final Object OooO0oo(Object obj, E e) {
        if (obj == null) {
            return OooO0O0(e);
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(e);
            return OooO0O0(obj);
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(e);
        return OooO0O0(arrayList);
    }

    public final /* synthetic */ Object OooOO0() {
        return this.OooO00o;
    }

    public boolean equals(Object obj) {
        return OooO0Oo(this.OooO00o, obj);
    }

    public int hashCode() {
        return OooO0oO(this.OooO00o);
    }

    public String toString() {
        return OooO(this.OooO00o);
    }

    @InterfaceC1993ka
    public static <E> Object OooO0O0(@InterfaceC0687Ja Object obj) {
        return obj;
    }
}
