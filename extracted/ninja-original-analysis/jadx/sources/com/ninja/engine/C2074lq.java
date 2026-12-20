package com.ninja.engine;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.lq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC1585eu({"SMAP\nListBuilder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListBuilder.kt\nkotlin/collections/builders/SerializedCollection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,487:1\n1#2:488\n*E\n"})
public final class C2074lq implements Externalizable {
    public static final int OooOo = 1;

    @InterfaceC1993ka
    public static final OooO00o OooOo0 = new OooO00o(null);
    public static final long OooOo0O = 0;
    public static final int OooOo0o = 0;

    @InterfaceC1993ka
    public Collection<?> OooOOoo;
    public final int OooOo00;

    /* JADX INFO: renamed from: com.ninja.engine.lq$OooO00o */
    public static final class OooO00o {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
            this();
        }
    }

    public C2074lq() {
        this(C3114o0oooOoO.Oooo00o(), 0);
    }

    public final Object OooO00o() {
        return this.OooOOoo;
    }

    @Override // java.io.Externalizable
    public void readExternal(@InterfaceC1993ka ObjectInput objectInput) throws IOException {
        List listOooO00o;
        C4897ooooo0.OooOOOo(objectInput, "input");
        byte b = objectInput.readByte();
        int i = b & 1;
        if ((b & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b) + '.');
        }
        int i2 = objectInput.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i2 + '.');
        }
        int i3 = 0;
        if (i == 0) {
            List listOooOO0 = C3112o0oooOo.OooOO0(i2);
            while (i3 < i2) {
                listOooOO0.add(objectInput.readObject());
                i3++;
            }
            listOooO00o = C3112o0oooOo.OooO00o(listOooOO0);
        } else {
            if (i != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i + '.');
            }
            Set setOooO0o0 = C5375vq.OooO0o0(i2);
            while (i3 < i2) {
                setOooO0o0.add(objectInput.readObject());
                i3++;
            }
            listOooO00o = C5375vq.OooO00o(setOooO0o0);
        }
        this.OooOOoo = listOooO00o;
    }

    @Override // java.io.Externalizable
    public void writeExternal(@InterfaceC1993ka ObjectOutput objectOutput) throws IOException {
        C4897ooooo0.OooOOOo(objectOutput, "output");
        objectOutput.writeByte(this.OooOo00);
        objectOutput.writeInt(this.OooOOoo.size());
        Iterator<?> it = this.OooOOoo.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }

    public C2074lq(@InterfaceC1993ka Collection<?> collection, int i) {
        C4897ooooo0.OooOOOo(collection, "collection");
        this.OooOOoo = collection;
        this.OooOo00 = i;
    }
}
