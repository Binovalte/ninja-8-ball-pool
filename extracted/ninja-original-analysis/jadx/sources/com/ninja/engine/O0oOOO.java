package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class O0oOOO<Data, ResourceType, Transcode> {
    public final Class<Data> OooO00o;
    public final C0447Ag.OooO00o<List<Throwable>> OooO0O0;
    public final List<? extends oOO0000O<Data, ResourceType, Transcode>> OooO0OO;
    public final String OooO0Oo;

    public O0oOOO(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<oOO0000O<Data, ResourceType, Transcode>> list, C0447Ag.OooO00o<List<Throwable>> oooO00o) {
        this.OooO00o = cls;
        this.OooO0O0 = oooO00o;
        this.OooO0OO = (List) C1760hh.OooO0Oo(list);
        this.OooO0Oo = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public Class<Data> OooO00o() {
        return this.OooO00o;
    }

    public InterfaceC5371vm<Transcode> OooO0O0(com.bumptech.glide.load.data.OooO00o<Data> oooO00o, @InterfaceC1485da C0466Bc c0466Bc, int i, int i2, oOO0000O.OooO00o<ResourceType> oooO00o2) throws C4316oo0o0OO0 {
        List<Throwable> list = (List) C1760hh.OooO0o0(this.OooO0O0.OooO0O0());
        try {
            return OooO0OO(oooO00o, c0466Bc, i, i2, oooO00o2, list);
        } finally {
            this.OooO0O0.OooO00o(list);
        }
    }

    public final InterfaceC5371vm<Transcode> OooO0OO(com.bumptech.glide.load.data.OooO00o<Data> oooO00o, @InterfaceC1485da C0466Bc c0466Bc, int i, int i2, oOO0000O.OooO00o<ResourceType> oooO00o2, List<Throwable> list) throws C4316oo0o0OO0 {
        int size = this.OooO0OO.size();
        InterfaceC5371vm<Transcode> interfaceC5371vmOooO00o = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                interfaceC5371vmOooO00o = this.OooO0OO.get(i3).OooO00o(oooO00o, i, i2, c0466Bc, oooO00o2);
            } catch (C4316oo0o0OO0 e) {
                list.add(e);
            }
            if (interfaceC5371vmOooO00o != null) {
                break;
            }
        }
        if (interfaceC5371vmOooO00o != null) {
            return interfaceC5371vmOooO00o;
        }
        throw new C4316oo0o0OO0(this.OooO0Oo, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.OooO0OO.toArray()) + '}';
    }
}
