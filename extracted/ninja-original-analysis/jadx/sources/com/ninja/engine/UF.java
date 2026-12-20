package com.ninja.engine;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseIntArray;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class UF extends TF {
    public static final String OooOoo = "VersionedParcelParcel";
    public static final boolean OooOoo0 = false;
    public final String OooOo;
    public final Parcel OooOo0;
    public final SparseIntArray OooOo00;
    public final int OooOo0O;
    public final int OooOo0o;
    public int OooOoO;
    public int OooOoO0;
    public int OooOoOO;

    public UF(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new C2569o00ooo0o(), new C2569o00ooo0o(), new C2569o00ooo0o());
    }

    @Override // com.ninja.engine.TF
    public void OooO00o() {
        int i = this.OooOoO0;
        if (i >= 0) {
            int i2 = this.OooOo00.get(i);
            int iDataPosition = this.OooOo0.dataPosition();
            this.OooOo0.setDataPosition(i2);
            this.OooOo0.writeInt(iDataPosition - i2);
            this.OooOo0.setDataPosition(iDataPosition);
        }
    }

    @Override // com.ninja.engine.TF
    public TF OooO0OO() {
        Parcel parcel = this.OooOo0;
        int iDataPosition = parcel.dataPosition();
        int i = this.OooOoO;
        if (i == this.OooOo0O) {
            i = this.OooOo0o;
        }
        return new UF(parcel, iDataPosition, i, this.OooOo + C4316oo0o0OO0.OooO00o.OooOo0O, this.OooO00o, this.OooO0O0, this.OooO0OO);
    }

    @Override // com.ninja.engine.TF
    public boolean OooOO0o() {
        return this.OooOo0.readInt() != 0;
    }

    @Override // com.ninja.engine.TF
    public Bundle OooOOOo() {
        return this.OooOo0.readBundle(getClass().getClassLoader());
    }

    @Override // com.ninja.engine.TF
    public byte[] OooOOoo() {
        int i = this.OooOo0.readInt();
        if (i < 0) {
            return null;
        }
        byte[] bArr = new byte[i];
        this.OooOo0.readByteArray(bArr);
        return bArr;
    }

    @Override // com.ninja.engine.TF
    public CharSequence OooOo0O() {
        return (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(this.OooOo0);
    }

    @Override // com.ninja.engine.TF
    public double OooOoO0() {
        return this.OooOo0.readDouble();
    }

    @Override // com.ninja.engine.TF
    public boolean Oooo000(int i) {
        while (this.OooOoO < this.OooOo0o) {
            int i2 = this.OooOoOO;
            if (i2 == i) {
                return true;
            }
            if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                return false;
            }
            this.OooOo0.setDataPosition(this.OooOoO);
            int i3 = this.OooOo0.readInt();
            this.OooOoOO = this.OooOo0.readInt();
            this.OooOoO += i3;
        }
        return this.OooOoOO == i;
    }

    @Override // com.ninja.engine.TF
    public float Oooo00O() {
        return this.OooOo0.readFloat();
    }

    @Override // com.ninja.engine.TF
    public int Oooo0o0() {
        return this.OooOo0.readInt();
    }

    @Override // com.ninja.engine.TF
    public long OoooO00() {
        return this.OooOo0.readLong();
    }

    @Override // com.ninja.engine.TF
    public String Ooooo0o() {
        return this.OooOo0.readString();
    }

    @Override // com.ninja.engine.TF
    public IBinder OooooOO() {
        return this.OooOo0.readStrongBinder();
    }

    @Override // com.ninja.engine.TF
    public void OoooooO(int i) {
        OooO00o();
        this.OooOoO0 = i;
        this.OooOo00.put(i, this.OooOo0.dataPosition());
        o00000o0(0);
        o00000o0(i);
    }

    @Override // com.ninja.engine.TF
    public void o00000O0(float f) {
        this.OooOo0.writeFloat(f);
    }

    @Override // com.ninja.engine.TF
    public void o00000o0(int i) {
        this.OooOo0.writeInt(i);
    }

    @Override // com.ninja.engine.TF
    public void o0000O(Parcelable parcelable) {
        this.OooOo0.writeParcelable(parcelable, 0);
    }

    @Override // com.ninja.engine.TF
    public void o0000O00(long j) {
        this.OooOo0.writeLong(j);
    }

    @Override // com.ninja.engine.TF
    public void o0000o0(String str) {
        this.OooOo0.writeString(str);
    }

    @Override // com.ninja.engine.TF
    public void o0000o0o(IBinder iBinder) {
        this.OooOo0.writeStrongBinder(iBinder);
    }

    @Override // com.ninja.engine.TF
    public void o0000oO0(IInterface iInterface) {
        this.OooOo0.writeStrongInterface(iInterface);
    }

    @Override // com.ninja.engine.TF
    public void o000OOo(double d) {
        this.OooOo0.writeDouble(d);
    }

    @Override // com.ninja.engine.TF
    public <T extends Parcelable> T o000oOoO() {
        return (T) this.OooOo0.readParcelable(getClass().getClassLoader());
    }

    @Override // com.ninja.engine.TF
    public void o00O0O(boolean z) {
        this.OooOo0.writeInt(z ? 1 : 0);
    }

    @Override // com.ninja.engine.TF
    public void o00oO0O(byte[] bArr) {
        if (bArr == null) {
            this.OooOo0.writeInt(-1);
        } else {
            this.OooOo0.writeInt(bArr.length);
            this.OooOo0.writeByteArray(bArr);
        }
    }

    @Override // com.ninja.engine.TF
    public void o00ooo(Bundle bundle) {
        this.OooOo0.writeBundle(bundle);
    }

    @Override // com.ninja.engine.TF
    public void o0Oo0oo(CharSequence charSequence) {
        TextUtils.writeToParcel(charSequence, this.OooOo0, 0);
    }

    @Override // com.ninja.engine.TF
    public void o0ooOOo(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            this.OooOo0.writeInt(-1);
        } else {
            this.OooOo0.writeInt(bArr.length);
            this.OooOo0.writeByteArray(bArr, i, i2);
        }
    }

    public UF(Parcel parcel, int i, int i2, String str, C2569o00ooo0o<String, Method> c2569o00ooo0o, C2569o00ooo0o<String, Method> c2569o00ooo0o2, C2569o00ooo0o<String, Class> c2569o00ooo0o3) {
        super(c2569o00ooo0o, c2569o00ooo0o2, c2569o00ooo0o3);
        this.OooOo00 = new SparseIntArray();
        this.OooOoO0 = -1;
        this.OooOoOO = -1;
        this.OooOo0 = parcel;
        this.OooOo0O = i;
        this.OooOo0o = i2;
        this.OooOoO = i;
        this.OooOo = str;
    }
}
