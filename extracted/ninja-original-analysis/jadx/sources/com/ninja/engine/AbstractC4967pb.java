package com.ninja.engine;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.ninja.engine.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nObjectList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1618:1\n305#1,6:1619\n331#1,6:1625\n305#1,6:1633\n305#1,6:1639\n305#1,6:1645\n305#1,6:1651\n305#1,6:1657\n318#1,6:1663\n331#1,6:1669\n345#1,6:1675\n75#1:1681\n75#1:1682\n318#1,6:1683\n318#1,6:1689\n318#1,6:1695\n345#1,6:1701\n75#1:1707\n331#1,6:1708\n75#1:1714\n331#1,6:1715\n345#1,6:1721\n345#1,6:1727\n318#1,6:1733\n305#1,6:1739\n80#1:1745\n1855#2,2:1631\n*S KotlinDebug\n*F\n+ 1 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n101#1:1619,6\n115#1:1625,6\n168#1:1633,6\n186#1:1639,6\n209#1:1645,6\n227#1:1651,6\n244#1:1657,6\n260#1:1663,6\n277#1:1669,6\n293#1:1675,6\n358#1:1681\n369#1:1682\n399#1:1683,6\n405#1:1689,6\n421#1:1695,6\n435#1:1701,6\n461#1:1707\n472#1:1708,6\n483#1:1714\n492#1:1715,6\n509#1:1721,6\n515#1:1727,6\n545#1:1733,6\n576#1:1739,6\n592#1:1745\n157#1:1631,2\n*E\n"})
public abstract class AbstractC4967pb<E> {

    @InterfaceC1993ka
    @InterfaceC4816oooOoo0
    public Object[] OooO00o;

    @InterfaceC4816oooOoo0
    public int OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.pb$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4234oo0OO00<E, CharSequence> {
        public final /* synthetic */ AbstractC4967pb<E> OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(AbstractC4967pb<E> abstractC4967pb) {
            super(1);
            this.OooOo00 = abstractC4967pb;
        }

        @Override // com.ninja.engine.InterfaceC4234oo0OO00
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final CharSequence OooOoO(E e) {
            return e == this.OooOo00 ? "(this)" : String.valueOf(e);
        }
    }

    public AbstractC4967pb(int i) {
        this.OooO00o = i == 0 ? C5030qb.OooO00o : new Object[i];
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String OoooO00(AbstractC4967pb abstractC4967pb, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC4234oo0OO00 interfaceC4234oo0OO00, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            interfaceC4234oo0OO00 = null;
        }
        return abstractC4967pb.Oooo(charSequence, charSequence5, charSequence6, i3, charSequence7, interfaceC4234oo0OO00);
    }

    public final int OooO() {
        return this.OooO0O0;
    }

    public final boolean OooO00o() {
        return Oooo0();
    }

    public final boolean OooO0O0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(objArr[i2]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1993ka
    public abstract List<E> OooO0OO();

    public final boolean OooO0Oo(E e) {
        return OooOooo(e) >= 0;
    }

    public final boolean OooO0o(@InterfaceC1993ka Iterable<? extends E> iterable) {
        C4897ooooo0.OooOOOo(iterable, "elements");
        Iterator<? extends E> it = iterable.iterator();
        while (it.hasNext()) {
            if (!OooO0Oo(it.next())) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean OooO0o0(@InterfaceC1993ka AbstractC4967pb<E> abstractC4967pb) {
        C4897ooooo0.OooOOOo(abstractC4967pb, "elements");
        Object[] objArr = abstractC4967pb.OooO00o;
        int i = abstractC4967pb.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (!OooO0Oo(objArr[i2])) {
                return false;
            }
        }
        return true;
    }

    public final boolean OooO0oO(@InterfaceC1993ka List<? extends E> list) {
        C4897ooooo0.OooOOOo(list, "elements");
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!OooO0Oo(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final boolean OooO0oo(@InterfaceC1993ka E[] eArr) {
        C4897ooooo0.OooOOOo(eArr, "elements");
        for (E e : eArr) {
            if (!OooO0Oo(e)) {
                return false;
            }
        }
        return true;
    }

    public final int OooOO0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (interfaceC4234oo0OO00.OooOoO(objArr[i3]).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    public final E OooOO0O(@InterfaceC4663ooOoOooO(from = 0) int i) {
        if (i >= 0 && i < this.OooO0O0) {
            return (E) this.OooO00o[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final E OooOO0o(@InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC1993ka InterfaceC4234oo0OO00<? super Integer, ? extends E> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "defaultValue");
        return (i < 0 || i >= this.OooO0O0) ? interfaceC4234oo0OO00.OooOoO(Integer.valueOf(i)) : (E) this.OooO00o[i];
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    public final E OooOOO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            ?? r3 = (Object) objArr[i2];
            if (interfaceC4234oo0OO00.OooOoO(r3).booleanValue()) {
                return r3;
            }
        }
        throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
    }

    public final E OooOOO0() {
        if (Oooo00o()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return (E) this.OooO00o[0];
    }

    @InterfaceC0687Ja
    public final E OooOOOO() {
        if (Oooo00o()) {
            return null;
        }
        return OooOoO0(0);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [E, java.lang.Object] */
    @InterfaceC0687Ja
    public final E OooOOOo(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            ?? r3 = (Object) objArr[i2];
            if (interfaceC4234oo0OO00.OooOoO(r3).booleanValue()) {
                return r3;
            }
        }
        return null;
    }

    public final <R> R OooOOo(R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super R, ? super E, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i2), r, objArr[i2]);
        }
        return r;
    }

    public final <R> R OooOOo0(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super R, ? super E, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            r = interfaceC4244oo0OO0oo.Ooooo00(r, objArr[i2]);
        }
        return r;
    }

    public final <R> R OooOOoo(R r, @InterfaceC1993ka InterfaceC4244oo0OO0oo<? super E, ? super R, ? extends R> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "operation");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = interfaceC4244oo0OO0oo.Ooooo00(objArr[i], r);
        }
    }

    public final void OooOo(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super E, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i), objArr[i]);
            }
        }
    }

    public final void OooOo0(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC4234oo0OO00.OooOoO(objArr[i2]);
        }
    }

    public final <R> R OooOo00(R r, @InterfaceC1993ka InterfaceC4245oo0OOO00<? super Integer, ? super E, ? super R, ? extends R> interfaceC4245oo0OOO00) {
        C4897ooooo0.OooOOOo(interfaceC4245oo0OOO00, "operation");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = interfaceC4245oo0OOO00.OooOo0o(Integer.valueOf(i), objArr[i], r);
        }
    }

    public final void OooOo0O(@InterfaceC1993ka InterfaceC4244oo0OO0oo<? super Integer, ? super E, C1736hE> interfaceC4244oo0OO0oo) {
        C4897ooooo0.OooOOOo(interfaceC4244oo0OO0oo, "block");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            interfaceC4244oo0OO0oo.Ooooo00(Integer.valueOf(i2), objArr[i2]);
        }
    }

    public final void OooOo0o(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, C1736hE> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "block");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                interfaceC4234oo0OO00.OooOoO(objArr[i]);
            }
        }
    }

    public final E OooOoO0(@InterfaceC4663ooOoOooO(from = 0) int i) {
        if (i >= 0 && i < this.OooO0O0) {
            return (E) this.OooO00o[i];
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Index ");
        sb.append(i);
        sb.append(" must be in 0..");
        sb.append(this.OooO0O0 - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @InterfaceC1993ka
    public final C4661ooOoOoo OooOoOO() {
        return C0555Ek.o000o00o(0, this.OooO0O0);
    }

    @InterfaceC4663ooOoOooO(from = 0)
    public final int OooOoo() {
        return this.OooO0O0;
    }

    @InterfaceC4663ooOoOooO(from = -1)
    public final int OooOoo0() {
        return this.OooO0O0 - 1;
    }

    public final int OooOooo(E e) {
        int i = 0;
        if (e == null) {
            Object[] objArr = this.OooO00o;
            int i2 = this.OooO0O0;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        Object[] objArr2 = this.OooO00o;
        int i3 = this.OooO0O0;
        while (i < i3) {
            if (e.equals(objArr2[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4, @InterfaceC0687Ja InterfaceC4234oo0OO00<? super E, ? extends CharSequence> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        Object[] objArr = this.OooO00o;
        int i2 = this.OooO0O0;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[i3];
            if (i3 == i) {
                sb.append(charSequence4);
                String string = sb.toString();
                C4897ooooo0.OooOOOO(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append(charSequence);
            }
            if (interfaceC4234oo0OO00 == null) {
                sb.append(obj);
            } else {
                sb.append(interfaceC4234oo0OO00.OooOoO(obj));
            }
        }
        sb.append(charSequence3);
        String string2 = sb.toString();
        C4897ooooo0.OooOOOO(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final boolean Oooo0() {
        return this.OooO0O0 != 0;
    }

    public final int Oooo000(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        for (int i2 = 0; i2 < i; i2++) {
            if (interfaceC4234oo0OO00.OooOoO(objArr[i2]).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public final int Oooo00O(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!interfaceC4234oo0OO00.OooOoO(objArr[i]).booleanValue());
        return i;
    }

    public final boolean Oooo00o() {
        return this.OooO0O0 == 0;
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0O0() {
        return OoooO00(this, null, null, null, 0, null, null, 63, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0OO(@InterfaceC1993ka CharSequence charSequence) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        return OoooO00(this, charSequence, null, null, 0, null, null, 62, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0o(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return OoooO00(this, charSequence, charSequence2, charSequence3, 0, null, null, 56, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0o0(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        return OoooO00(this, charSequence, charSequence2, null, 0, null, null, 60, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0oO(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        return OoooO00(this, charSequence, charSequence2, charSequence3, i, null, null, 48, null);
    }

    @InterfaceC4823oooOooOo
    @InterfaceC1993ka
    public final String Oooo0oo(@InterfaceC1993ka CharSequence charSequence, @InterfaceC1993ka CharSequence charSequence2, @InterfaceC1993ka CharSequence charSequence3, int i, @InterfaceC1993ka CharSequence charSequence4) {
        C4897ooooo0.OooOOOo(charSequence, "separator");
        C4897ooooo0.OooOOOo(charSequence2, "prefix");
        C4897ooooo0.OooOOOo(charSequence3, "postfix");
        C4897ooooo0.OooOOOo(charSequence4, "truncated");
        return OoooO00(this, charSequence, charSequence2, charSequence3, i, charSequence4, null, 32, null);
    }

    public final int OoooO(E e) {
        if (e == null) {
            Object[] objArr = this.OooO00o;
            for (int i = this.OooO0O0 - 1; -1 < i; i--) {
                if (objArr[i] == null) {
                    return i;
                }
            }
        } else {
            Object[] objArr2 = this.OooO00o;
            for (int i2 = this.OooO0O0 - 1; -1 < i2; i2--) {
                if (e.equals(objArr2[i2])) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public final E OoooO0() {
        if (Oooo00o()) {
            throw new NoSuchElementException("ObjectList is empty.");
        }
        return (E) this.OooO00o[this.OooO0O0 - 1];
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    public final E OoooO0O(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        ?? r2;
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        do {
            i--;
            if (-1 >= i) {
                throw new NoSuchElementException("ObjectList contains no element matching the predicate.");
            }
            r2 = (Object) objArr[i];
        } while (!interfaceC4234oo0OO00.OooOoO(r2).booleanValue());
        return r2;
    }

    @InterfaceC0687Ja
    public final E OoooOO0() {
        if (Oooo00o()) {
            return null;
        }
        return (E) this.OooO00o[this.OooO0O0 - 1];
    }

    public final boolean OoooOOO() {
        return Oooo00o();
    }

    public final boolean OoooOOo(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        for (int i = this.OooO0O0 - 1; -1 < i; i--) {
            if (interfaceC4234oo0OO00.OooOoO(objArr[i]).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@InterfaceC0687Ja Object obj) {
        if (obj instanceof AbstractC4967pb) {
            AbstractC4967pb abstractC4967pb = (AbstractC4967pb) obj;
            int i = abstractC4967pb.OooO0O0;
            int i2 = this.OooO0O0;
            if (i == i2) {
                Object[] objArr = this.OooO00o;
                Object[] objArr2 = abstractC4967pb.OooO00o;
                C4661ooOoOoo c4661ooOoOooO000o00o = C0555Ek.o000o00o(0, i2);
                int iOooO0oo = c4661ooOoOooO000o00o.OooO0oo();
                int iOooO = c4661ooOoOooO000o00o.OooO();
                if (iOooO0oo > iOooO) {
                    return true;
                }
                while (C4897ooooo0.OooO0oO(objArr[iOooO0oo], objArr2[iOooO0oo])) {
                    if (iOooO0oo == iOooO) {
                        return true;
                    }
                    iOooO0oo++;
                }
                return false;
            }
        }
        return false;
    }

    public int hashCode() {
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [E, java.lang.Object] */
    @InterfaceC0687Ja
    public final E o000oOoO(@InterfaceC1993ka InterfaceC4234oo0OO00<? super E, Boolean> interfaceC4234oo0OO00) {
        ?? r2;
        C4897ooooo0.OooOOOo(interfaceC4234oo0OO00, "predicate");
        Object[] objArr = this.OooO00o;
        int i = this.OooO0O0;
        do {
            i--;
            if (-1 >= i) {
                return null;
            }
            r2 = (Object) objArr[i];
        } while (!interfaceC4234oo0OO00.OooOoO(r2).booleanValue());
        return r2;
    }

    @InterfaceC1993ka
    public String toString() {
        return OoooO00(this, null, "[", "]", 0, null, new OooO00o(this), 25, null);
    }

    public /* synthetic */ AbstractC4967pb(int i, C3469oOO000oo c3469oOO000oo) {
        this(i);
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOoO() {
    }

    @InterfaceC5299ui
    public static /* synthetic */ void OooOooO() {
    }
}
