package com.ninja.engine;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2215nq implements Externalizable {
    public static final long OooOo0 = 0;

    @InterfaceC1993ka
    public static final OooO00o OooOo00 = new OooO00o(null);

    @InterfaceC1993ka
    public Map<?, ?> OooOOoo;

    /* JADX INFO: renamed from: com.ninja.engine.nq$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C2215nq() {
        this(M0.OooOoO());
    }

    public final Object OooO00o() {
        return this.OooOOoo;
    }

    @Override // java.io.Externalizable
    public void readExternal(@InterfaceC1993ka ObjectInput objectInput) throws IOException {
        C4897ooooo0.OooOOOo(objectInput, "input");
        byte b = objectInput.readByte();
        if (b != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b));
        }
        int i = objectInput.readInt();
        if (i < 0) {
            throw new InvalidObjectException("Illegal size value: " + i + '.');
        }
        Map mapOooO0oo = L0.OooO0oo(i);
        for (int i2 = 0; i2 < i; i2++) {
            mapOooO0oo.put(objectInput.readObject(), objectInput.readObject());
        }
        this.OooOOoo = L0.OooO0Oo(mapOooO0oo);
    }

    @Override // java.io.Externalizable
    public void writeExternal(@InterfaceC1993ka ObjectOutput objectOutput) throws IOException {
        C4897ooooo0.OooOOOo(objectOutput, "output");
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.OooOOoo.size());
        for (Map.Entry<?, ?> entry : this.OooOOoo.entrySet()) {
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }

    public C2215nq(@InterfaceC1993ka Map<?, ?> map) {
        C4897ooooo0.OooOOOo(map, "map");
        this.OooOOoo = map;
    }
}
