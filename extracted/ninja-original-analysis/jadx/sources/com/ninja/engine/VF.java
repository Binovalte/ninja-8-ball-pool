package com.ninja.engine;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class VF extends TF {
    public static final Charset OooOoo = Charset.forName("UTF-16");
    public static final int OooOooO = 0;
    public static final int OooOooo = 1;
    public static final int Oooo = 12;
    public static final int Oooo0 = 5;
    public static final int Oooo000 = 2;
    public static final int Oooo00O = 3;
    public static final int Oooo00o = 4;
    public static final int Oooo0O0 = 6;
    public static final int Oooo0OO = 7;
    public static final int Oooo0o = 9;
    public static final int Oooo0o0 = 8;
    public static final int Oooo0oO = 10;
    public static final int Oooo0oo = 11;
    public static final int OoooO0 = 14;
    public static final int OoooO00 = 13;
    public OooO0O0 OooOo;
    public final DataOutputStream OooOo0;
    public final DataInputStream OooOo00;
    public DataInputStream OooOo0O;
    public DataOutputStream OooOo0o;
    public int OooOoO;
    public boolean OooOoO0;
    public int OooOoOO;
    public int OooOoo0;

    public class OooO00o extends FilterInputStream {
        public OooO00o(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            VF vf = VF.this;
            int i = vf.OooOoo0;
            if (i != -1 && vf.OooOoO >= i) {
                throw new IOException();
            }
            int i2 = super.read();
            VF.this.OooOoO++;
            return i2;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j) throws IOException {
            VF vf = VF.this;
            int i = vf.OooOoo0;
            if (i != -1 && vf.OooOoO >= i) {
                throw new IOException();
            }
            long jSkip = super.skip(j);
            if (jSkip > 0) {
                VF.this.OooOoO += (int) jSkip;
            }
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            VF vf = VF.this;
            int i3 = vf.OooOoo0;
            if (i3 != -1 && vf.OooOoO >= i3) {
                throw new IOException();
            }
            int i4 = super.read(bArr, i, i2);
            if (i4 > 0) {
                VF.this.OooOoO += i4;
            }
            return i4;
        }
    }

    public static class OooO0O0 {
        public final ByteArrayOutputStream OooO00o;
        public final DataOutputStream OooO0O0;
        public final int OooO0OO;
        public final DataOutputStream OooO0Oo;

        public OooO0O0(int i, DataOutputStream dataOutputStream) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.OooO00o = byteArrayOutputStream;
            this.OooO0O0 = new DataOutputStream(byteArrayOutputStream);
            this.OooO0OO = i;
            this.OooO0Oo = dataOutputStream;
        }

        public void OooO00o() throws IOException {
            this.OooO0O0.flush();
            int size = this.OooO00o.size();
            this.OooO0Oo.writeInt((this.OooO0OO << 16) | (size >= 65535 ? 65535 : size));
            if (size >= 65535) {
                this.OooO0Oo.writeInt(size);
            }
            this.OooO00o.writeTo(this.OooO0Oo);
        }
    }

    public VF(InputStream inputStream, OutputStream outputStream) {
        this(inputStream, outputStream, new C2569o00ooo0o(), new C2569o00ooo0o(), new C2569o00ooo0o());
    }

    @Override // com.ninja.engine.TF
    public boolean OooO() {
        return true;
    }

    @Override // com.ninja.engine.TF
    public void OooO00o() {
        OooO0O0 oooO0O0 = this.OooOo;
        if (oooO0O0 != null) {
            try {
                if (oooO0O0.OooO00o.size() != 0) {
                    this.OooOo.OooO00o();
                }
                this.OooOo = null;
            } catch (IOException e) {
                throw new TF.OooO0O0(e);
            }
        }
    }

    @Override // com.ninja.engine.TF
    public TF OooO0OO() {
        return new VF(this.OooOo0O, this.OooOo0o, this.OooO00o, this.OooO0O0, this.OooO0OO);
    }

    @Override // com.ninja.engine.TF
    public boolean OooOO0o() {
        try {
            return this.OooOo0O.readBoolean();
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public Bundle OooOOOo() {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (int i = 0; i < iOooo0o0; i++) {
            o000O000(Oooo0o0(), Ooooo0o(), bundle);
        }
        return bundle;
    }

    @Override // com.ninja.engine.TF
    public byte[] OooOOoo() {
        try {
            int i = this.OooOo0O.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.OooOo0O.readFully(bArr);
            return bArr;
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public CharSequence OooOo0O() {
        return null;
    }

    @Override // com.ninja.engine.TF
    public double OooOoO0() {
        try {
            return this.OooOo0O.readDouble();
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public boolean Oooo000(int i) {
        while (true) {
            try {
                int i2 = this.OooOoOO;
                if (i2 == i) {
                    return true;
                }
                if (String.valueOf(i2).compareTo(String.valueOf(i)) > 0) {
                    return false;
                }
                int i3 = this.OooOoO;
                int i4 = this.OooOoo0;
                if (i3 < i4) {
                    this.OooOo00.skip(i4 - i3);
                }
                this.OooOoo0 = -1;
                int i5 = this.OooOo00.readInt();
                this.OooOoO = 0;
                int i6 = i5 & 65535;
                if (i6 == 65535) {
                    i6 = this.OooOo00.readInt();
                }
                this.OooOoOO = (i5 >> 16) & 65535;
                this.OooOoo0 = i6;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // com.ninja.engine.TF
    public float Oooo00O() {
        try {
            return this.OooOo0O.readFloat();
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public int Oooo0o0() {
        try {
            return this.OooOo0O.readInt();
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public long OoooO00() {
        try {
            return this.OooOo0O.readLong();
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public String Ooooo0o() {
        try {
            int i = this.OooOo0O.readInt();
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            this.OooOo0O.readFully(bArr);
            return new String(bArr, OooOoo);
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public IBinder OooooOO() {
        return null;
    }

    @Override // com.ninja.engine.TF
    public void OoooooO(int i) {
        OooO00o();
        OooO0O0 oooO0O0 = new OooO0O0(i, this.OooOo0);
        this.OooOo = oooO0O0;
        this.OooOo0o = oooO0O0.OooO0O0;
    }

    @Override // com.ninja.engine.TF
    public void Ooooooo(boolean z, boolean z2) {
        if (!z) {
            throw new RuntimeException("Serialization of this object is not allowed");
        }
        this.OooOoO0 = z2;
    }

    @Override // com.ninja.engine.TF
    public void o00000O0(float f) {
        try {
            this.OooOo0o.writeFloat(f);
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o00000o0(int i) {
        try {
            this.OooOo0o.writeInt(i);
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o0000O(Parcelable parcelable) {
        if (!this.OooOoO0) {
            throw new RuntimeException("Parcelables cannot be written to an OutputStream");
        }
    }

    @Override // com.ninja.engine.TF
    public void o0000O00(long j) {
        try {
            this.OooOo0o.writeLong(j);
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o0000o0(String str) {
        try {
            if (str != null) {
                byte[] bytes = str.getBytes(OooOoo);
                this.OooOo0o.writeInt(bytes.length);
                this.OooOo0o.write(bytes);
            } else {
                this.OooOo0o.writeInt(-1);
            }
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o0000o0o(IBinder iBinder) {
        if (!this.OooOoO0) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    @Override // com.ninja.engine.TF
    public void o0000oO0(IInterface iInterface) {
        if (!this.OooOoO0) {
            throw new RuntimeException("Binders cannot be written to an OutputStream");
        }
    }

    public final void o000O000(int i, String str, Bundle bundle) {
        switch (i) {
            case 0:
                bundle.putParcelable(str, null);
                return;
            case 1:
            case 2:
                bundle.putBundle(str, OooOOOo());
                return;
            case 3:
                bundle.putString(str, Ooooo0o());
                return;
            case 4:
                bundle.putStringArray(str, (String[]) OooOO0(new String[0]));
                return;
            case 5:
                bundle.putBoolean(str, OooOO0o());
                return;
            case 6:
                bundle.putBooleanArray(str, OooOOO());
                return;
            case 7:
                bundle.putDouble(str, OooOoO0());
                return;
            case 8:
                bundle.putDoubleArray(str, OooOoOO());
                return;
            case 9:
                bundle.putInt(str, Oooo0o0());
                return;
            case 10:
                bundle.putIntArray(str, Oooo0oO());
                return;
            case 11:
                bundle.putLong(str, OoooO00());
                return;
            case 12:
                bundle.putLongArray(str, OoooO0O());
                return;
            case 13:
                bundle.putFloat(str, Oooo00O());
                return;
            case 14:
                bundle.putFloatArray(str, Oooo0());
                return;
            default:
                throw new RuntimeException("Unknown type " + i);
        }
    }

    @Override // com.ninja.engine.TF
    public void o000OOo(double d) {
        try {
            this.OooOo0o.writeDouble(d);
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    public final void o000OoO(Object obj) {
        int iIntValue;
        if (obj == null) {
            iIntValue = 0;
        } else {
            if (obj instanceof Bundle) {
                o00000o0(1);
                o00ooo((Bundle) obj);
                return;
            }
            if (obj instanceof String) {
                o00000o0(3);
                o0000o0((String) obj);
                return;
            }
            if (obj instanceof String[]) {
                o00000o0(4);
                o0OoOo0((String[]) obj);
                return;
            }
            if (obj instanceof Boolean) {
                o00000o0(5);
                o00O0O(((Boolean) obj).booleanValue());
                return;
            }
            if (obj instanceof boolean[]) {
                o00000o0(6);
                o00Ooo((boolean[]) obj);
                return;
            }
            if (obj instanceof Double) {
                o00000o0(7);
                o000OOo(((Double) obj).doubleValue());
                return;
            }
            if (obj instanceof double[]) {
                o00000o0(8);
                o000000O((double[]) obj);
                return;
            }
            if (!(obj instanceof Integer)) {
                if (obj instanceof int[]) {
                    o00000o0(10);
                    o00000oO((int[]) obj);
                    return;
                }
                if (obj instanceof Long) {
                    o00000o0(11);
                    o0000O00(((Long) obj).longValue());
                    return;
                }
                if (obj instanceof long[]) {
                    o00000o0(12);
                    o0000oO((long[]) obj);
                    return;
                }
                if (obj instanceof Float) {
                    o00000o0(13);
                    o00000O0(((Float) obj).floatValue());
                    return;
                } else if (obj instanceof float[]) {
                    o00000o0(14);
                    o00000OO((float[]) obj);
                    return;
                } else {
                    throw new IllegalArgumentException("Unsupported type " + obj.getClass());
                }
            }
            o00000o0(9);
            iIntValue = ((Integer) obj).intValue();
        }
        o00000o0(iIntValue);
    }

    @Override // com.ninja.engine.TF
    public <T extends Parcelable> T o000oOoO() {
        return null;
    }

    @Override // com.ninja.engine.TF
    public void o00O0O(boolean z) {
        try {
            this.OooOo0o.writeBoolean(z);
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o00oO0O(byte[] bArr) {
        try {
            if (bArr != null) {
                this.OooOo0o.writeInt(bArr.length);
                this.OooOo0o.write(bArr);
            } else {
                this.OooOo0o.writeInt(-1);
            }
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o00ooo(Bundle bundle) {
        try {
            if (bundle == null) {
                this.OooOo0o.writeInt(-1);
                return;
            }
            Set<String> setKeySet = bundle.keySet();
            this.OooOo0o.writeInt(setKeySet.size());
            for (String str : setKeySet) {
                o0000o0(str);
                o000OoO(bundle.get(str));
            }
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    @Override // com.ninja.engine.TF
    public void o0Oo0oo(CharSequence charSequence) {
        if (!this.OooOoO0) {
            throw new RuntimeException("CharSequence cannot be written to an OutputStream");
        }
    }

    @Override // com.ninja.engine.TF
    public void o0ooOOo(byte[] bArr, int i, int i2) {
        try {
            if (bArr != null) {
                this.OooOo0o.writeInt(i2);
                this.OooOo0o.write(bArr, i, i2);
            } else {
                this.OooOo0o.writeInt(-1);
            }
        } catch (IOException e) {
            throw new TF.OooO0O0(e);
        }
    }

    public VF(InputStream inputStream, OutputStream outputStream, C2569o00ooo0o<String, Method> c2569o00ooo0o, C2569o00ooo0o<String, Method> c2569o00ooo0o2, C2569o00ooo0o<String, Class> c2569o00ooo0o3) {
        super(c2569o00ooo0o, c2569o00ooo0o2, c2569o00ooo0o3);
        this.OooOoO = 0;
        this.OooOoOO = -1;
        this.OooOoo0 = -1;
        DataInputStream dataInputStream = inputStream != null ? new DataInputStream(new OooO00o(inputStream)) : null;
        this.OooOo00 = dataInputStream;
        DataOutputStream dataOutputStream = outputStream != null ? new DataOutputStream(outputStream) : null;
        this.OooOo0 = dataOutputStream;
        this.OooOo0O = dataInputStream;
        this.OooOo0o = dataOutputStream;
    }
}
