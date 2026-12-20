package com.ninja.engine;

import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.NetworkOnMainThreadException;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseBooleanArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public abstract class TF {
    public static final int OooO = -5;
    public static final String OooO0Oo = "VersionedParcel";
    public static final int OooO0o = -2;
    public static final int OooO0o0 = -1;
    public static final int OooO0oO = -3;
    public static final int OooO0oo = -4;
    public static final int OooOO0 = -6;
    public static final int OooOO0O = -7;
    public static final int OooOO0o = -9;
    public static final int OooOOO = 2;
    public static final int OooOOO0 = 1;
    public static final int OooOOOO = 3;
    public static final int OooOOOo = 4;
    public static final int OooOOo = 7;
    public static final int OooOOo0 = 5;
    public static final int OooOOoo = 8;
    public final C2569o00ooo0o<String, Method> OooO00o;
    public final C2569o00ooo0o<String, Method> OooO0O0;
    public final C2569o00ooo0o<String, Class> OooO0OO;

    public class OooO00o extends ObjectInputStream {
        public OooO00o(InputStream inputStream) {
            super(inputStream);
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException, IOException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    public static class OooO0O0 extends RuntimeException {
        public OooO0O0(Throwable th) {
            super(th);
        }
    }

    public TF(C2569o00ooo0o<String, Method> c2569o00ooo0o, C2569o00ooo0o<String, Method> c2569o00ooo0o2, C2569o00ooo0o<String, Class> c2569o00ooo0o3) {
        this.OooO00o = c2569o00ooo0o;
        this.OooO0O0 = c2569o00ooo0o2;
        this.OooO0OO = c2569o00ooo0o3;
    }

    @InterfaceC1485da
    public static Throwable OooO0o(@InterfaceC1485da Throwable th) {
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    public boolean OooO() {
        return false;
    }

    public abstract void OooO00o();

    public final Exception OooO0O0(int i, String str) {
        switch (i) {
            case OooOO0o /* -9 */:
                return (Exception) o000oOoO();
            case -8:
            default:
                return new RuntimeException("Unknown exception code: " + i + " msg " + str);
            case OooOO0O /* -7 */:
                return new UnsupportedOperationException(str);
            case OooOO0 /* -6 */:
                return new NetworkOnMainThreadException();
            case OooO /* -5 */:
                return new IllegalStateException(str);
            case -4:
                return new NullPointerException(str);
            case -3:
                return new IllegalArgumentException(str);
            case -2:
                return new BadParcelableException(str);
            case -1:
                return new SecurityException(str);
        }
    }

    public abstract TF OooO0OO();

    public final Class OooO0Oo(Class<? extends WF> cls) throws ClassNotFoundException {
        Class cls2 = this.OooO0OO.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.OooO0OO.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method OooO0o0(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.OooO00o.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, TF.class.getClassLoader()).getDeclaredMethod("read", TF.class);
        this.OooO00o.put(str, declaredMethod);
        return declaredMethod;
    }

    public final <T> int OooO0oO(T t) {
        if (t instanceof String) {
            return 4;
        }
        if (t instanceof Parcelable) {
            return 2;
        }
        if (t instanceof WF) {
            return 1;
        }
        if (t instanceof Serializable) {
            return 3;
        }
        if (t instanceof IBinder) {
            return 5;
        }
        if (t instanceof Integer) {
            return 7;
        }
        if (t instanceof Float) {
            return 8;
        }
        throw new IllegalArgumentException(t.getClass().getName() + " cannot be VersionedParcelled");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Method OooO0oo(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.OooO0O0.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsOooO0Oo = OooO0Oo(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsOooO0Oo.getDeclaredMethod("write", cls, TF.class);
        this.OooO0O0.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public <T> T[] OooOO0(T[] tArr) {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(iOooo0o0);
        if (iOooo0o0 != 0) {
            int iOooo0o1 = Oooo0o0();
            if (iOooo0o0 < 0) {
                return null;
            }
            if (iOooo0o1 == 1) {
                while (iOooo0o0 > 0) {
                    arrayList.add(Oooooo0());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 2) {
                while (iOooo0o0 > 0) {
                    arrayList.add(o000oOoO());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 3) {
                while (iOooo0o0 > 0) {
                    arrayList.add(OoooOOo());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 4) {
                while (iOooo0o0 > 0) {
                    arrayList.add(Ooooo0o());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 5) {
                while (iOooo0o0 > 0) {
                    arrayList.add(OooooOO());
                    iOooo0o0--;
                }
            }
        }
        return (T[]) arrayList.toArray(tArr);
    }

    public <T> T[] OooOO0O(T[] tArr, int i) {
        return !Oooo000(i) ? tArr : (T[]) OooOO0(tArr);
    }

    public abstract boolean OooOO0o();

    public boolean[] OooOOO() {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        boolean[] zArr = new boolean[iOooo0o0];
        for (int i = 0; i < iOooo0o0; i++) {
            zArr[i] = Oooo0o0() != 0;
        }
        return zArr;
    }

    public boolean OooOOO0(boolean z, int i) {
        return !Oooo000(i) ? z : OooOO0o();
    }

    public boolean[] OooOOOO(boolean[] zArr, int i) {
        return !Oooo000(i) ? zArr : OooOOO();
    }

    public abstract Bundle OooOOOo();

    public byte OooOOo(byte b, int i) {
        return !Oooo000(i) ? b : (byte) (Oooo0o0() & 255);
    }

    public Bundle OooOOo0(Bundle bundle, int i) {
        return !Oooo000(i) ? bundle : OooOOOo();
    }

    public abstract byte[] OooOOoo();

    public final <T, S extends Collection<T>> S OooOo(S s) {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        if (iOooo0o0 != 0) {
            int iOooo0o1 = Oooo0o0();
            if (iOooo0o0 < 0) {
                return null;
            }
            if (iOooo0o1 == 1) {
                while (iOooo0o0 > 0) {
                    s.add(Oooooo0());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 2) {
                while (iOooo0o0 > 0) {
                    s.add(o000oOoO());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 3) {
                while (iOooo0o0 > 0) {
                    s.add(OoooOOo());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 4) {
                while (iOooo0o0 > 0) {
                    s.add(Ooooo0o());
                    iOooo0o0--;
                }
            } else if (iOooo0o1 == 5) {
                while (iOooo0o0 > 0) {
                    s.add(OooooOO());
                    iOooo0o0--;
                }
            }
        }
        return s;
    }

    public char[] OooOo0(char[] cArr, int i) {
        if (!Oooo000(i)) {
            return cArr;
        }
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        char[] cArr2 = new char[iOooo0o0];
        for (int i2 = 0; i2 < iOooo0o0; i2++) {
            cArr2[i2] = (char) Oooo0o0();
        }
        return cArr2;
    }

    public byte[] OooOo00(byte[] bArr, int i) {
        return !Oooo000(i) ? bArr : OooOOoo();
    }

    public abstract CharSequence OooOo0O();

    public CharSequence OooOo0o(CharSequence charSequence, int i) {
        return !Oooo000(i) ? charSequence : OooOo0O();
    }

    public double OooOoO(double d, int i) {
        return !Oooo000(i) ? d : OooOoO0();
    }

    public abstract double OooOoO0();

    public double[] OooOoOO() {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        double[] dArr = new double[iOooo0o0];
        for (int i = 0; i < iOooo0o0; i++) {
            dArr[i] = OooOoO0();
        }
        return dArr;
    }

    public final Exception OooOoo(int i, String str) {
        return OooO0O0(i, str);
    }

    public double[] OooOoo0(double[] dArr, int i) {
        return !Oooo000(i) ? dArr : OooOoOO();
    }

    public Exception OooOooO(Exception exc, int i) {
        int iOooOooo;
        return (Oooo000(i) && (iOooOooo = OooOooo()) != 0) ? OooOoo(iOooOooo, Ooooo0o()) : exc;
    }

    public final int OooOooo() {
        return Oooo0o0();
    }

    public <T> List<T> Oooo(List<T> list, int i) {
        return !Oooo000(i) ? list : (List) OooOo(new ArrayList());
    }

    public float[] Oooo0() {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        float[] fArr = new float[iOooo0o0];
        for (int i = 0; i < iOooo0o0; i++) {
            fArr[i] = Oooo00O();
        }
        return fArr;
    }

    public abstract boolean Oooo000(int i);

    public abstract float Oooo00O();

    public float Oooo00o(float f, int i) {
        return !Oooo000(i) ? f : Oooo00O();
    }

    public float[] Oooo0O0(float[] fArr, int i) {
        return !Oooo000(i) ? fArr : Oooo0();
    }

    public <T extends WF> T Oooo0OO(String str, TF tf) {
        try {
            return (T) OooO0o0(str).invoke(null, tf);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    public int Oooo0o(int i, int i2) {
        return !Oooo000(i2) ? i : Oooo0o0();
    }

    public abstract int Oooo0o0();

    public int[] Oooo0oO() {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        int[] iArr = new int[iOooo0o0];
        for (int i = 0; i < iOooo0o0; i++) {
            iArr[i] = Oooo0o0();
        }
        return iArr;
    }

    public int[] Oooo0oo(int[] iArr, int i) {
        return !Oooo000(i) ? iArr : Oooo0oO();
    }

    public long[] OoooO(long[] jArr, int i) {
        return !Oooo000(i) ? jArr : OoooO0O();
    }

    public long OoooO0(long j, int i) {
        return !Oooo000(i) ? j : OoooO00();
    }

    public abstract long OoooO00();

    public long[] OoooO0O() {
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        long[] jArr = new long[iOooo0o0];
        for (int i = 0; i < iOooo0o0; i++) {
            jArr[i] = OoooO00();
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <K, V> Map<K, V> OoooOO0(Map<K, V> map, int i) {
        if (!Oooo000(i)) {
            return map;
        }
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        C2569o00ooo0o c2569o00ooo0o = new C2569o00ooo0o();
        if (iOooo0o0 == 0) {
            return c2569o00ooo0o;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        OooOo(arrayList);
        OooOo(arrayList2);
        for (int i2 = 0; i2 < iOooo0o0; i2++) {
            c2569o00ooo0o.put(arrayList.get(i2), arrayList2.get(i2));
        }
        return c2569o00ooo0o;
    }

    public <T extends Parcelable> T OoooOOO(T t, int i) {
        return !Oooo000(i) ? t : (T) o000oOoO();
    }

    public Serializable OoooOOo() {
        String strOoooo0o = Ooooo0o();
        if (strOoooo0o == null) {
            return null;
        }
        try {
            return (Serializable) new OooO00o(new ByteArrayInputStream(OooOOoo())).readObject();
        } catch (IOException e) {
            throw new RuntimeException("VersionedParcelable encountered IOException reading a Serializable object (name = " + strOoooo0o + C5333v7.OooO0Oo, e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = " + strOoooo0o + C5333v7.OooO0Oo, e2);
        }
    }

    public <T> Set<T> OoooOo0(Set<T> set, int i) {
        return !Oooo000(i) ? set : (Set) OooOo(new C2578o00ooooo());
    }

    @InterfaceC1300am(api = 21)
    public Size OoooOoO(Size size, int i) {
        if (!Oooo000(i)) {
            return size;
        }
        if (OooOO0o()) {
            return new Size(Oooo0o0(), Oooo0o0());
        }
        return null;
    }

    @InterfaceC1300am(api = 21)
    public SizeF OoooOoo(SizeF sizeF, int i) {
        if (!Oooo000(i)) {
            return sizeF;
        }
        if (OooOO0o()) {
            return new SizeF(Oooo00O(), Oooo00O());
        }
        return null;
    }

    public SparseBooleanArray Ooooo00(SparseBooleanArray sparseBooleanArray, int i) {
        if (!Oooo000(i)) {
            return sparseBooleanArray;
        }
        int iOooo0o0 = Oooo0o0();
        if (iOooo0o0 < 0) {
            return null;
        }
        SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray(iOooo0o0);
        for (int i2 = 0; i2 < iOooo0o0; i2++) {
            sparseBooleanArray2.put(Oooo0o0(), OooOO0o());
        }
        return sparseBooleanArray2;
    }

    public abstract String Ooooo0o();

    public String OooooO0(String str, int i) {
        return !Oooo000(i) ? str : Ooooo0o();
    }

    public abstract IBinder OooooOO();

    public IBinder OooooOo(IBinder iBinder, int i) {
        return !Oooo000(i) ? iBinder : OooooOO();
    }

    public <T extends WF> T Oooooo(T t, int i) {
        return !Oooo000(i) ? t : (T) Oooooo0();
    }

    public <T extends WF> T Oooooo0() {
        String strOoooo0o = Ooooo0o();
        if (strOoooo0o == null) {
            return null;
        }
        return (T) Oooo0OO(strOoooo0o, OooO0OO());
    }

    public abstract void OoooooO(int i);

    /* JADX WARN: Multi-variable type inference failed */
    public final void o000(WF wf) {
        try {
            o0000o0(OooO0Oo(wf.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(wf.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    public <T> void o0000(List<T> list, int i) {
        o0O0O00(list, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void o00000(Exception exc, int i) {
        int i2;
        OoooooO(i);
        if (exc == 0) {
            o000OO();
            return;
        }
        if ((exc instanceof Parcelable) && exc.getClass().getClassLoader() == Parcelable.class.getClassLoader()) {
            i2 = -9;
        } else if (exc instanceof SecurityException) {
            i2 = -1;
        } else if (exc instanceof BadParcelableException) {
            i2 = -2;
        } else if (exc instanceof IllegalArgumentException) {
            i2 = -3;
        } else if (exc instanceof NullPointerException) {
            i2 = -4;
        } else if (exc instanceof IllegalStateException) {
            i2 = -5;
        } else if (exc instanceof NetworkOnMainThreadException) {
            i2 = -6;
        } else {
            i2 = exc instanceof UnsupportedOperationException ? -7 : 0;
        }
        o00000o0(i2);
        if (i2 == 0) {
            if (!(exc instanceof RuntimeException)) {
                throw new RuntimeException(exc);
            }
            throw ((RuntimeException) exc);
        }
        o0000o0(exc.getMessage());
        if (i2 != -9) {
            return;
        }
        o0000O((Parcelable) exc);
    }

    public void o000000(double d, int i) {
        OoooooO(i);
        o000OOo(d);
    }

    public void o000000O(double[] dArr) {
        if (dArr == null) {
            o00000o0(-1);
            return;
        }
        o00000o0(dArr.length);
        for (double d : dArr) {
            o000OOo(d);
        }
    }

    public void o000000o(double[] dArr, int i) {
        OoooooO(i);
        o000000O(dArr);
    }

    public void o00000O(float f, int i) {
        OoooooO(i);
        o00000O0(f);
    }

    public abstract void o00000O0(float f);

    public void o00000OO(float[] fArr) {
        if (fArr == null) {
            o00000o0(-1);
            return;
        }
        o00000o0(fArr.length);
        for (float f : fArr) {
            o00000O0(f);
        }
    }

    public void o00000Oo(float[] fArr, int i) {
        OoooooO(i);
        o00000OO(fArr);
    }

    public abstract void o00000o0(int i);

    public void o00000oO(int[] iArr) {
        if (iArr == null) {
            o00000o0(-1);
            return;
        }
        o00000o0(iArr.length);
        for (int i : iArr) {
            o00000o0(i);
        }
    }

    public void o00000oo(int[] iArr, int i) {
        OoooooO(i);
        o00000oO(iArr);
    }

    public abstract void o0000O(Parcelable parcelable);

    public void o0000O0(long[] jArr, int i) {
        OoooooO(i);
        o0000oO(jArr);
    }

    public abstract void o0000O00(long j);

    public <K, V> void o0000O0O(Map<K, V> map, int i) {
        OoooooO(i);
        if (map == null) {
            o00000o0(-1);
            return;
        }
        int size = map.size();
        o00000o0(size);
        if (size == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<K, V> entry : map.entrySet()) {
            arrayList.add(entry.getKey());
            arrayList2.add(entry.getValue());
        }
        oo0o0Oo(arrayList);
        oo0o0Oo(arrayList2);
    }

    public final void o0000OO(Serializable serializable) {
        if (serializable == null) {
            o0000o0(null);
            return;
        }
        String name = serializable.getClass().getName();
        o0000o0(name);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(serializable);
            objectOutputStream.close();
            o00oO0O(byteArrayOutputStream.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException("VersionedParcelable encountered IOException writing serializable object (name = " + name + C5333v7.OooO0Oo, e);
        }
    }

    public void o0000OO0(Parcelable parcelable, int i) {
        OoooooO(i);
        o0000O(parcelable);
    }

    public void o0000OOO(Serializable serializable, int i) {
        OoooooO(i);
        o0000OO(serializable);
    }

    public <T> void o0000OOo(Set<T> set, int i) {
        o0O0O00(set, i);
    }

    @InterfaceC1300am(api = 21)
    public void o0000Oo(SizeF sizeF, int i) {
        OoooooO(i);
        o00O0O(sizeF != null);
        if (sizeF != null) {
            o00000O0(sizeF.getWidth());
            o00000O0(sizeF.getHeight());
        }
    }

    @InterfaceC1300am(api = 21)
    public void o0000Oo0(Size size, int i) {
        OoooooO(i);
        o00O0O(size != null);
        if (size != null) {
            o00000o0(size.getWidth());
            o00000o0(size.getHeight());
        }
    }

    public void o0000OoO(SparseBooleanArray sparseBooleanArray, int i) {
        OoooooO(i);
        if (sparseBooleanArray == null) {
            o00000o0(-1);
            return;
        }
        int size = sparseBooleanArray.size();
        o00000o0(size);
        for (int i2 = 0; i2 < size; i2++) {
            o00000o0(sparseBooleanArray.keyAt(i2));
            o00O0O(sparseBooleanArray.valueAt(i2));
        }
    }

    public void o0000Ooo(int i, int i2) {
        OoooooO(i2);
        o00000o0(i);
    }

    public void o0000o(IBinder iBinder, int i) {
        OoooooO(i);
        o0000o0o(iBinder);
    }

    public abstract void o0000o0(String str);

    public void o0000o0O(String str, int i) {
        OoooooO(i);
        o0000o0(str);
    }

    public abstract void o0000o0o(IBinder iBinder);

    public void o0000oO(long[] jArr) {
        if (jArr == null) {
            o00000o0(-1);
            return;
        }
        o00000o0(jArr.length);
        for (long j : jArr) {
            o0000O00(j);
        }
    }

    public abstract void o0000oO0(IInterface iInterface);

    public void o0000oOO(IInterface iInterface, int i) {
        OoooooO(i);
        o0000oO0(iInterface);
    }

    public <T extends WF> void o0000oOo(T t, TF tf) {
        try {
            OooO0oo(t.getClass()).invoke(null, t, tf);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (!(e4.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
            }
            throw ((RuntimeException) e4.getCause());
        }
    }

    public void o0000oo(long j, int i) {
        OoooooO(i);
        o0000O00(j);
    }

    public void o0000oo0(WF wf) {
        if (wf == null) {
            o0000o0(null);
            return;
        }
        o000(wf);
        TF tfOooO0OO = OooO0OO();
        o0000oOo(wf, tfOooO0OO);
        tfOooO0OO.OooO00o();
    }

    public void o0000ooO(WF wf, int i) {
        OoooooO(i);
        o0000oo0(wf);
    }

    public void o000OO() {
        o00000o0(0);
    }

    public abstract void o000OOo(double d);

    public abstract <T extends Parcelable> T o000oOoO();

    public abstract void o00O0O(boolean z);

    public void o00Oo0(boolean z, int i) {
        OoooooO(i);
        o00O0O(z);
    }

    public void o00Ooo(boolean[] zArr) {
        if (zArr == null) {
            o00000o0(-1);
            return;
        }
        o00000o0(zArr.length);
        for (boolean z : zArr) {
            o00000o0(z ? 1 : 0);
        }
    }

    public void o00o0O(boolean[] zArr, int i) {
        OoooooO(i);
        o00Ooo(zArr);
    }

    public abstract void o00oO0O(byte[] bArr);

    public void o00oO0o(byte b, int i) {
        OoooooO(i);
        o00000o0(b);
    }

    public abstract void o00ooo(Bundle bundle);

    public final <T> void o0O0O00(Collection<T> collection, int i) {
        OoooooO(i);
        oo0o0Oo(collection);
    }

    public void o0OO00O(CharSequence charSequence, int i) {
        OoooooO(i);
        o0Oo0oo(charSequence);
    }

    public void o0OOO0o(char[] cArr, int i) {
        OoooooO(i);
        if (cArr == null) {
            o00000o0(-1);
            return;
        }
        o00000o0(cArr.length);
        for (char c : cArr) {
            o00000o0(c);
        }
    }

    public abstract void o0Oo0oo(CharSequence charSequence);

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void o0OoOo0(T[] tArr) {
        if (tArr == 0) {
            o00000o0(-1);
            return;
        }
        int length = tArr.length;
        o00000o0(length);
        if (length > 0) {
            int i = 0;
            int iOooO0oO = OooO0oO(tArr[0]);
            o00000o0(iOooO0oO);
            if (iOooO0oO == 1) {
                while (i < length) {
                    o0000oo0((WF) tArr[i]);
                    i++;
                }
                return;
            }
            if (iOooO0oO == 2) {
                while (i < length) {
                    o0000O((Parcelable) tArr[i]);
                    i++;
                }
                return;
            }
            if (iOooO0oO == 3) {
                while (i < length) {
                    o0000OO((Serializable) tArr[i]);
                    i++;
                }
            } else if (iOooO0oO == 4) {
                while (i < length) {
                    o0000o0((String) tArr[i]);
                    i++;
                }
            } else {
                if (iOooO0oO != 5) {
                    return;
                }
                while (i < length) {
                    o0000o0o((IBinder) tArr[i]);
                    i++;
                }
            }
        }
    }

    public void o0ooOO0(byte[] bArr, int i) {
        OoooooO(i);
        o00oO0O(bArr);
    }

    public abstract void o0ooOOo(byte[] bArr, int i, int i2);

    public void o0ooOoO(byte[] bArr, int i, int i2, int i3) {
        OoooooO(i3);
        o0ooOOo(bArr, i, i2);
    }

    public void oo000o(Bundle bundle, int i) {
        OoooooO(i);
        o00ooo(bundle);
    }

    public final <T> void oo0o0Oo(Collection<T> collection) {
        if (collection == null) {
            o00000o0(-1);
        }
        int size = collection.size();
        o00000o0(size);
        if (size > 0) {
            int iOooO0oO = OooO0oO(collection.iterator().next());
            o00000o0(iOooO0oO);
            switch (iOooO0oO) {
                case 1:
                    Iterator<T> it = collection.iterator();
                    while (it.hasNext()) {
                        o0000oo0((WF) it.next());
                    }
                    break;
                case 2:
                    Iterator<T> it2 = collection.iterator();
                    while (it2.hasNext()) {
                        o0000O((Parcelable) it2.next());
                    }
                    break;
                case 3:
                    Iterator<T> it3 = collection.iterator();
                    while (it3.hasNext()) {
                        o0000OO((Serializable) it3.next());
                    }
                    break;
                case 4:
                    Iterator<T> it4 = collection.iterator();
                    while (it4.hasNext()) {
                        o0000o0((String) it4.next());
                    }
                    break;
                case 5:
                    Iterator<T> it5 = collection.iterator();
                    while (it5.hasNext()) {
                        o0000o0o((IBinder) it5.next());
                    }
                    break;
                case 7:
                    Iterator<T> it6 = collection.iterator();
                    while (it6.hasNext()) {
                        o00000o0(((Integer) it6.next()).intValue());
                    }
                    break;
                case 8:
                    Iterator<T> it7 = collection.iterator();
                    while (it7.hasNext()) {
                        o00000O0(((Float) it7.next()).floatValue());
                    }
                    break;
            }
        }
    }

    public <T> void ooOO(T[] tArr, int i) {
        OoooooO(i);
        o0OoOo0(tArr);
    }

    public void Ooooooo(boolean z, boolean z2) {
    }
}
