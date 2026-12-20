package com.ninja.engine;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o0oooo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3117o0oooo00 extends C3114o0oooOoO {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.ninja.engine.o0oooo00$OooO00o */
    @InterfaceC1585eu({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n*L\n1#1,70:1\n*E\n"})
    public static final class OooO00o<T> implements Iterable<T>, InterfaceC4855oooo0o0o {
        public final /* synthetic */ InterfaceC4236oo0OO00o<Iterator<T>> OooOOoo;

        /* JADX WARN: Multi-variable type inference failed */
        public OooO00o(InterfaceC4236oo0OO00o<? extends Iterator<? extends T>> interfaceC4236oo0OO00o) {
            this.OooOOoo = interfaceC4236oo0OO00o;
        }

        @Override // java.lang.Iterable
        @InterfaceC1993ka
        public Iterator<T> iterator() {
            return this.OooOOoo.OooOO0O();
        }
    }

    @InterfaceC4629ooOoO0
    public static final <T> Iterable<T> OoooOoo(InterfaceC4236oo0OO00o<? extends Iterator<? extends T>> interfaceC4236oo0OO00o) {
        C4897ooooo0.OooOOOo(interfaceC4236oo0OO00o, "iterator");
        return new OooO00o(interfaceC4236oo0OO00o);
    }

    @InterfaceC5299ui
    public static <T> int Ooooo00(@InterfaceC1993ka Iterable<? extends T> iterable, int i) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }

    @InterfaceC0687Ja
    @InterfaceC5299ui
    public static final <T> Integer Ooooo0o(@InterfaceC1993ka Iterable<? extends T> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        if (iterable instanceof Collection) {
            return Integer.valueOf(((Collection) iterable).size());
        }
        return null;
    }

    @InterfaceC1993ka
    public static final <T> List<T> OooooO0(@InterfaceC1993ka Iterable<? extends Iterable<? extends T>> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends Iterable<? extends T>> it = iterable.iterator();
        while (it.hasNext()) {
            C3115o0oooo.oo000o(arrayList, it.next());
        }
        return arrayList;
    }

    @InterfaceC1993ka
    public static final <T, R> C1996kd<List<T>, List<R>> OooooOO(@InterfaceC1993ka Iterable<? extends C1996kd<? extends T, ? extends R>> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        int iOoooo00 = Ooooo00(iterable, 10);
        ArrayList arrayList = new ArrayList(iOoooo00);
        ArrayList arrayList2 = new ArrayList(iOoooo00);
        for (C1996kd<? extends T, ? extends R> c1996kd : iterable) {
            arrayList.add(c1996kd.OooO0o0());
            arrayList2.add(c1996kd.OooO0o());
        }
        return MB.OooO00o(arrayList, arrayList2);
    }
}
