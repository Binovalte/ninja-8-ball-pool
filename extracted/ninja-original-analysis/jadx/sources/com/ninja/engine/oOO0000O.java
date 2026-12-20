package com.ninja.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class oOO0000O<DataType, ResourceType, Transcode> {
    public static final String OooO0o = "DecodePath";
    public final Class<DataType> OooO00o;
    public final List<? extends InterfaceC0478Bm<DataType, ResourceType>> OooO0O0;
    public final InterfaceC0699Jm<ResourceType, Transcode> OooO0OO;
    public final C0447Ag.OooO00o<List<Throwable>> OooO0Oo;
    public final String OooO0o0;

    public interface OooO00o<ResourceType> {
        @InterfaceC1485da
        InterfaceC5371vm<ResourceType> OooO00o(@InterfaceC1485da InterfaceC5371vm<ResourceType> interfaceC5371vm);
    }

    public oOO0000O(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends InterfaceC0478Bm<DataType, ResourceType>> list, InterfaceC0699Jm<ResourceType, Transcode> interfaceC0699Jm, C0447Ag.OooO00o<List<Throwable>> oooO00o) {
        this.OooO00o = cls;
        this.OooO0O0 = list;
        this.OooO0OO = interfaceC0699Jm;
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public InterfaceC5371vm<Transcode> OooO00o(com.bumptech.glide.load.data.OooO00o<DataType> oooO00o, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc, OooO00o<ResourceType> oooO00o2) throws C4316oo0o0OO0 {
        return this.OooO0OO.OooO00o(oooO00o2.OooO00o(OooO0O0(oooO00o, i, i2, c0466Bc)), c0466Bc);
    }

    @InterfaceC1485da
    public final InterfaceC5371vm<ResourceType> OooO0O0(com.bumptech.glide.load.data.OooO00o<DataType> oooO00o, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc) throws C4316oo0o0OO0 {
        List<Throwable> list = (List) C1760hh.OooO0o0(this.OooO0Oo.OooO0O0());
        try {
            return OooO0OO(oooO00o, i, i2, c0466Bc, list);
        } finally {
            this.OooO0Oo.OooO00o(list);
        }
    }

    @InterfaceC1485da
    public final InterfaceC5371vm<ResourceType> OooO0OO(com.bumptech.glide.load.data.OooO00o<DataType> oooO00o, int i, int i2, @InterfaceC1485da C0466Bc c0466Bc, List<Throwable> list) throws C4316oo0o0OO0 {
        int size = this.OooO0O0.size();
        InterfaceC5371vm<ResourceType> interfaceC5371vmOooO00o = null;
        for (int i3 = 0; i3 < size; i3++) {
            InterfaceC0478Bm<DataType, ResourceType> interfaceC0478Bm = this.OooO0O0.get(i3);
            try {
                if (interfaceC0478Bm.OooO0O0(oooO00o.OooO0OO(), c0466Bc)) {
                    interfaceC5371vmOooO00o = interfaceC0478Bm.OooO00o(oooO00o.OooO0OO(), i, i2, c0466Bc);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable(OooO0o, 2)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Failed to decode data for ");
                    sb.append(interfaceC0478Bm);
                }
                list.add(e);
            }
            if (interfaceC5371vmOooO00o != null) {
                break;
            }
        }
        if (interfaceC5371vmOooO00o != null) {
            return interfaceC5371vmOooO00o;
        }
        throw new C4316oo0o0OO0(this.OooO0o0, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.OooO00o + ", decoders=" + this.OooO0O0 + ", transcoder=" + this.OooO0OO + '}';
    }
}
