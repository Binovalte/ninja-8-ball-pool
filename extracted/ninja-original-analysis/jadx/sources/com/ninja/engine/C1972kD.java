package com.ninja.engine;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.kD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1972kD {
    @InterfaceC4821oooOooO0(name = "sumOfUByte")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO00o(@InterfaceC1993ka Iterable<C1605fD> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<C1605fD> it = iterable.iterator();
        int iOooOO0o = 0;
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(it.next().Ooooooo() & 255));
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0O0(@InterfaceC1993ka Iterable<C4948pD> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<C4948pD> it = iterable.iterator();
        int iOooOO0o = 0;
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + it.next().ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooO0OO(@InterfaceC1993ka Iterable<C5399wD> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<C5399wD> it = iterable.iterator();
        long jOooOO0o = 0;
        while (it.hasNext()) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + it.next().ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUShort")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0Oo(@InterfaceC1993ka Iterable<MD> iterable) {
        C4897ooooo0.OooOOOo(iterable, "<this>");
        Iterator<MD> it = iterable.iterator();
        int iOooOO0o = 0;
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(it.next().Ooooooo() & MD.OooOo0O));
        }
        return iOooOO0o;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final int[] OooO0o(@InterfaceC1993ka Collection<C4948pD> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        int[] iArrOooO0OO = C5008qD.OooO0OO(collection.size());
        Iterator<C4948pD> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            C5008qD.OooOOoo(iArrOooO0OO, i, it.next().ooOO());
            i++;
        }
        return iArrOooO0OO;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final byte[] OooO0o0(@InterfaceC1993ka Collection<C1605fD> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        byte[] bArrOooO0OO = C1667gD.OooO0OO(collection.size());
        Iterator<C1605fD> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            C1667gD.OooOOoo(bArrOooO0OO, i, it.next().Ooooooo());
            i++;
        }
        return bArrOooO0OO;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final long[] OooO0oO(@InterfaceC1993ka Collection<C5399wD> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        long[] jArrOooO0OO = C5457xD.OooO0OO(collection.size());
        Iterator<C5399wD> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            C5457xD.OooOOoo(jArrOooO0OO, i, it.next().ooOO());
            i++;
        }
        return jArrOooO0OO;
    }

    @InterfaceC5048qt(version = "1.3")
    @InterfaceC1993ka
    @InterfaceC4004oOooooOO
    public static final short[] OooO0oo(@InterfaceC1993ka Collection<MD> collection) {
        C4897ooooo0.OooOOOo(collection, "<this>");
        short[] sArrOooO0OO = ND.OooO0OO(collection.size());
        Iterator<MD> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            ND.OooOOoo(sArrOooO0OO, i, it.next().Ooooooo());
            i++;
        }
        return sArrOooO0OO;
    }
}
