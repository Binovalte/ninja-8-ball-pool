package com.ninja.engine;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class LD {
    @InterfaceC4821oooOooO0(name = "sumOfUByte")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO00o(@InterfaceC1993ka InterfaceC1367bq<C1605fD> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<C1605fD> it = interfaceC1367bq.iterator();
        int iOooOO0o = 0;
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(it.next().Ooooooo() & 255));
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUInt")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0O0(@InterfaceC1993ka InterfaceC1367bq<C4948pD> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<C4948pD> it = interfaceC1367bq.iterator();
        int iOooOO0o = 0;
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + it.next().ooOO());
        }
        return iOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfULong")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final long OooO0OO(@InterfaceC1993ka InterfaceC1367bq<C5399wD> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<C5399wD> it = interfaceC1367bq.iterator();
        long jOooOO0o = 0;
        while (it.hasNext()) {
            jOooOO0o = C5399wD.OooOO0o(jOooOO0o + it.next().ooOO());
        }
        return jOooOO0o;
    }

    @InterfaceC4821oooOooO0(name = "sumOfUShort")
    @InterfaceC5048qt(version = "1.5")
    @InterfaceC1610fI(markerClass = {InterfaceC4004oOooooOO.class})
    public static final int OooO0Oo(@InterfaceC1993ka InterfaceC1367bq<MD> interfaceC1367bq) {
        C4897ooooo0.OooOOOo(interfaceC1367bq, "<this>");
        Iterator<MD> it = interfaceC1367bq.iterator();
        int iOooOO0o = 0;
        while (it.hasNext()) {
            iOooOO0o = C4948pD.OooOO0o(iOooOO0o + C4948pD.OooOO0o(it.next().Ooooooo() & MD.OooOo0O));
        }
        return iOooOO0o;
    }
}
