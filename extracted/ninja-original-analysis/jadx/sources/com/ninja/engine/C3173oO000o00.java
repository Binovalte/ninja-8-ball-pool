package com.ninja.engine;

import android.content.Context;
import android.util.Pair;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.ninja.engine.oO000o00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3173oO000o00 {
    public static byte OooO = 0;
    public static final short OooO00o = 2;
    public static final short OooO0O0 = 1;
    public static final short OooO0OO = 512;
    public static final short OooO0Oo = 513;
    public static final byte OooO0o = 1;
    public static final short OooO0o0 = 514;
    public static final byte OooO0oO = 127;
    public static final String OooO0oo = "color";
    public static final C3174OooO0Oo OooOO0 = new C3174OooO0Oo(1, C0524Dm.OooO0OO);
    public static final Comparator<OooO0O0> OooOO0O = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO */
    public static class OooO {
        public byte[] OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public void OooO0O0(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0OO));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0Oo));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO00o */
    public class OooO00o implements Comparator<OooO0O0> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(OooO0O0 oooO0O0, OooO0O0 oooO0O1) {
            return oooO0O0.OooO0OO - oooO0O1.OooO0OO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0O0 */
    public static class OooO0O0 {
        public final byte OooO00o;
        public final byte OooO0O0;
        public final short OooO0OO;
        public final String OooO0Oo;

        @InterfaceC3158oO0000O
        public final int OooO0o0;

        public OooO0O0(int i, String str, int i2) {
            this.OooO0Oo = str;
            this.OooO0o0 = i2;
            this.OooO0OO = (short) (65535 & i);
            this.OooO0O0 = (byte) ((i >> 16) & 255);
            this.OooO00o = (byte) ((i >> 24) & 255);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0OO */
    public static class OooO0OO {
        public static final short OooO0o = 288;
        public static final int OooO0oO = 128;
        public final C3175OooO0o0 OooO00o;
        public final C3174OooO0Oo OooO0O0;
        public final C3177OooO0oo OooO0OO = new C3177OooO0oo(false, "?1", "?2", "?3", "?4", "?5", "color");
        public final C3177OooO0oo OooO0Oo;
        public final OooOO0O OooO0o0;

        public OooO0OO(C3174OooO0Oo c3174OooO0Oo, List<OooO0O0> list) {
            this.OooO0O0 = c3174OooO0Oo;
            String[] strArr = new String[list.size()];
            for (int i = 0; i < list.size(); i++) {
                strArr[i] = list.get(i).OooO0Oo;
            }
            this.OooO0Oo = new C3177OooO0oo(true, strArr);
            this.OooO0o0 = new OooOO0O(list);
            this.OooO00o = new C3175OooO0o0(C3173oO000o00.OooO0OO, OooO0o, OooO00o());
        }

        public int OooO00o() {
            return this.OooO0OO.OooO00o() + 288 + this.OooO0Oo.OooO00o() + this.OooO0o0.OooO0O0();
        }

        public void OooO0O0(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.OooO00o.OooO00o(byteArrayOutputStream);
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0.OooO00o));
            char[] charArray = this.OooO0O0.OooO0O0.toCharArray();
            for (int i = 0; i < 128; i++) {
                if (i < charArray.length) {
                    byteArrayOutputStream.write(C3173oO000o00.OooO0oo(charArray[i]));
                } else {
                    byteArrayOutputStream.write(C3173oO000o00.OooO0oo((char) 0));
                }
            }
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(288));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0OO.OooO00o() + 288));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(0));
            this.OooO0OO.OooO0OO(byteArrayOutputStream);
            this.OooO0Oo.OooO0OO(byteArrayOutputStream);
            this.OooO0o0.OooO0OO(byteArrayOutputStream);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0Oo, reason: case insensitive filesystem */
    public static class C3174OooO0Oo {
        public final int OooO00o;
        public final String OooO0O0;

        public C3174OooO0Oo(int i, String str) {
            this.OooO00o = i;
            this.OooO0O0 = str;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0o */
    public static class OooO0o {
        public static final short OooO0OO = 8;
        public static final short OooO0Oo = 2;
        public static final byte OooO0o = 28;
        public static final short OooO0o0 = 8;
        public static final int OooO0oO = 16;
        public final int OooO00o;
        public final int OooO0O0;

        public OooO0o(int i, @InterfaceC3158oO0000O int i2) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
        }

        public void OooO00o(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(C3173oO000o00.OooOO0O((short) 8));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0O((short) 2));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO00o));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0O((short) 8));
            byteArrayOutputStream.write(new byte[]{0, OooO0o});
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0o0, reason: case insensitive filesystem */
    public static class C3175OooO0o0 {
        public final short OooO00o;
        public final short OooO0O0;
        public final int OooO0OO;

        public C3175OooO0o0(short s, short s2, int i) {
            this.OooO00o = s;
            this.OooO0O0 = s2;
            this.OooO0OO = i;
        }

        public void OooO00o(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            byteArrayOutputStream.write(C3173oO000o00.OooOO0O(this.OooO00o));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0O(this.OooO0O0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0OO));
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0oO, reason: case insensitive filesystem */
    public static class C3176OooO0oO {
        public static final short OooO0o0 = 12;
        public final C3175OooO0o0 OooO00o;
        public final int OooO0O0;
        public final List<OooO0OO> OooO0Oo = new ArrayList();
        public final C3177OooO0oo OooO0OO = new C3177OooO0oo(new String[0]);

        public C3176OooO0oO(Map<C3174OooO0Oo, List<OooO0O0>> map) {
            this.OooO0O0 = map.size();
            for (Map.Entry<C3174OooO0Oo, List<OooO0O0>> entry : map.entrySet()) {
                List<OooO0O0> value = entry.getValue();
                Collections.sort(value, C3173oO000o00.OooOO0O);
                this.OooO0Oo.add(new OooO0OO(entry.getKey(), value));
            }
            this.OooO00o = new C3175OooO0o0((short) 2, (short) 12, OooO00o());
        }

        public final int OooO00o() {
            Iterator<OooO0OO> it = this.OooO0Oo.iterator();
            int iOooO00o = 0;
            while (it.hasNext()) {
                iOooO00o += it.next().OooO00o();
            }
            return this.OooO0OO.OooO00o() + 12 + iOooO00o;
        }

        public void OooO0O0(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.OooO00o.OooO00o(byteArrayOutputStream);
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0));
            this.OooO0OO.OooO0OO(byteArrayOutputStream);
            Iterator<OooO0OO> it = this.OooO0Oo.iterator();
            while (it.hasNext()) {
                it.next().OooO0O0(byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooO0oo, reason: case insensitive filesystem */
    public static class C3177OooO0oo {
        public static final int OooOOO = 256;
        public static final short OooOOO0 = 28;
        public static final int OooOOOO = -1;
        public final List<List<OooO>> OooO;
        public final C3175OooO0o0 OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;
        public final int OooO0Oo;
        public final List<Integer> OooO0o;
        public final int OooO0o0;
        public final List<Integer> OooO0oO;
        public final List<byte[]> OooO0oo;
        public final boolean OooOO0;
        public final int OooOO0O;
        public final int OooOO0o;

        public C3177OooO0oo(boolean z, String... strArr) {
            this.OooO0o = new ArrayList();
            this.OooO0oO = new ArrayList();
            this.OooO0oo = new ArrayList();
            this.OooO = new ArrayList();
            this.OooOO0 = z;
            int length = 0;
            for (String str : strArr) {
                Pair<byte[], List<OooO>> pairOooO0O0 = OooO0O0(str);
                this.OooO0o.add(Integer.valueOf(length));
                Object obj = pairOooO0O0.first;
                length += ((byte[]) obj).length;
                this.OooO0oo.add((byte[]) obj);
                this.OooO.add((List) pairOooO0O0.second);
            }
            int size = 0;
            for (List<OooO> list : this.OooO) {
                for (OooO oooO : list) {
                    this.OooO0o.add(Integer.valueOf(length));
                    length += oooO.OooO00o.length;
                    this.OooO0oo.add(oooO.OooO00o);
                }
                this.OooO0oO.add(Integer.valueOf(size));
                size += (list.size() * 12) + 4;
            }
            int i = length % 4;
            int i2 = i == 0 ? 0 : 4 - i;
            this.OooOO0O = i2;
            int size2 = this.OooO0oo.size();
            this.OooO0O0 = size2;
            this.OooO0OO = this.OooO0oo.size() - strArr.length;
            boolean z2 = this.OooO0oo.size() - strArr.length > 0;
            if (!z2) {
                this.OooO0oO.clear();
                this.OooO.clear();
            }
            int size3 = (size2 * 4) + 28 + (this.OooO0oO.size() * 4);
            this.OooO0Oo = size3;
            int i3 = length + i2;
            this.OooO0o0 = z2 ? size3 + i3 : 0;
            int i4 = size3 + i3 + (z2 ? size : 0);
            this.OooOO0o = i4;
            this.OooO00o = new C3175OooO0o0((short) 1, (short) 28, i4);
        }

        public int OooO00o() {
            return this.OooOO0o;
        }

        public final Pair<byte[], List<OooO>> OooO0O0(String str) {
            return new Pair<>(this.OooOO0 ? C3173oO000o00.OooOOO0(str) : C3173oO000o00.OooOO0o(str), Collections.emptyList());
        }

        public void OooO0OO(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.OooO00o.OooO00o(byteArrayOutputStream);
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0OO));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooOO0 ? 256 : 0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0Oo));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0o0));
            Iterator<Integer> it = this.OooO0o.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(C3173oO000o00.OooOO0(it.next().intValue()));
            }
            Iterator<Integer> it2 = this.OooO0oO.iterator();
            while (it2.hasNext()) {
                byteArrayOutputStream.write(C3173oO000o00.OooOO0(it2.next().intValue()));
            }
            Iterator<byte[]> it3 = this.OooO0oo.iterator();
            while (it3.hasNext()) {
                byteArrayOutputStream.write(it3.next());
            }
            int i = this.OooOO0O;
            if (i > 0) {
                byteArrayOutputStream.write(new byte[i]);
            }
            Iterator<List<OooO>> it4 = this.OooO.iterator();
            while (it4.hasNext()) {
                Iterator<OooO> it5 = it4.next().iterator();
                while (it5.hasNext()) {
                    it5.next().OooO0O0(byteArrayOutputStream);
                }
                byteArrayOutputStream.write(C3173oO000o00.OooOO0(-1));
            }
        }

        public C3177OooO0oo(String... strArr) {
            this(false, strArr);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooOO0 */
    public static class OooOO0 {
        public static final int OooO0o = -1;
        public static final short OooO0oO = 84;
        public static final byte OooO0oo = 64;
        public final C3175OooO0o0 OooO00o;
        public final int OooO0O0;
        public final byte[] OooO0OO;
        public final int[] OooO0Oo;
        public final OooO0o[] OooO0o0;

        public OooOO0(List<OooO0O0> list, Set<Short> set, int i) {
            byte[] bArr = new byte[64];
            this.OooO0OO = bArr;
            this.OooO0O0 = i;
            bArr[0] = OooO0oo;
            this.OooO0o0 = new OooO0o[list.size()];
            for (int i2 = 0; i2 < list.size(); i2++) {
                this.OooO0o0[i2] = new OooO0o(i2, list.get(i2).OooO0o0);
            }
            this.OooO0Oo = new int[i];
            int i3 = 0;
            for (short s = 0; s < i; s = (short) (s + 1)) {
                if (set.contains(Short.valueOf(s))) {
                    this.OooO0Oo[s] = i3;
                    i3 += 16;
                } else {
                    this.OooO0Oo[s] = -1;
                }
            }
            this.OooO00o = new C3175OooO0o0(C3173oO000o00.OooO0Oo, (short) 84, OooO00o());
        }

        public int OooO00o() {
            return OooO0O0() + (this.OooO0o0.length * 16);
        }

        public final int OooO0O0() {
            return OooO0OO() + 84;
        }

        public final int OooO0OO() {
            return this.OooO0Oo.length * 4;
        }

        public void OooO0Oo(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.OooO00o.OooO00o(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{C3173oO000o00.OooO, 0, 0, 0});
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0));
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(OooO0O0()));
            byteArrayOutputStream.write(this.OooO0OO);
            for (int i : this.OooO0Oo) {
                byteArrayOutputStream.write(C3173oO000o00.OooOO0(i));
            }
            for (OooO0o oooO0o : this.OooO0o0) {
                oooO0o.OooO00o(byteArrayOutputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO000o00$OooOO0O */
    public static class OooOO0O {
        public static final int OooO0o = 1073741824;
        public static final short OooO0o0 = 16;
        public final C3175OooO0o0 OooO00o;
        public final int OooO0O0;
        public final int[] OooO0OO;
        public final OooOO0 OooO0Oo;

        public OooOO0O(List<OooO0O0> list) {
            this.OooO0O0 = list.get(list.size() - 1).OooO0OO + 1;
            HashSet hashSet = new HashSet();
            Iterator<OooO0O0> it = list.iterator();
            while (it.hasNext()) {
                hashSet.add(Short.valueOf(it.next().OooO0OO));
            }
            this.OooO0OO = new int[this.OooO0O0];
            for (short s = 0; s < this.OooO0O0; s = (short) (s + 1)) {
                if (hashSet.contains(Short.valueOf(s))) {
                    this.OooO0OO[s] = 1073741824;
                }
            }
            this.OooO00o = new C3175OooO0o0(C3173oO000o00.OooO0o0, (short) 16, OooO00o());
            this.OooO0Oo = new OooOO0(list, hashSet, this.OooO0O0);
        }

        public final int OooO00o() {
            return (this.OooO0O0 * 4) + 16;
        }

        public int OooO0O0() {
            return OooO00o() + this.OooO0Oo.OooO00o();
        }

        public void OooO0OO(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
            this.OooO00o.OooO00o(byteArrayOutputStream);
            byteArrayOutputStream.write(new byte[]{C3173oO000o00.OooO, 0, 0, 0});
            byteArrayOutputStream.write(C3173oO000o00.OooOO0(this.OooO0O0));
            for (int i : this.OooO0OO) {
                byteArrayOutputStream.write(C3173oO000o00.OooOO0(i));
            }
            this.OooO0Oo.OooO0Oo(byteArrayOutputStream);
        }
    }

    public static byte[] OooO(Context context, Map<Integer, Integer> map) throws IOException {
        C3174OooO0Oo c3174OooO0Oo;
        if (map.entrySet().isEmpty()) {
            throw new IllegalArgumentException("No color resources provided for harmonization.");
        }
        C3174OooO0Oo c3174OooO0Oo2 = new C3174OooO0Oo(127, context.getPackageName());
        HashMap map2 = new HashMap();
        OooO0O0 oooO0O0 = null;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            OooO0O0 oooO0O1 = new OooO0O0(entry.getKey().intValue(), context.getResources().getResourceName(entry.getKey().intValue()), entry.getValue().intValue());
            if (!context.getResources().getResourceTypeName(entry.getKey().intValue()).equals("color")) {
                throw new IllegalArgumentException("Non color resource found: name=" + oooO0O1.OooO0Oo + ", typeId=" + Integer.toHexString(oooO0O1.OooO0O0 & 255));
            }
            if (oooO0O1.OooO00o == 1) {
                c3174OooO0Oo = OooOO0;
            } else {
                if (oooO0O1.OooO00o != 127) {
                    throw new IllegalArgumentException("Not supported with unknown package id: " + ((int) oooO0O1.OooO00o));
                }
                c3174OooO0Oo = c3174OooO0Oo2;
            }
            if (!map2.containsKey(c3174OooO0Oo)) {
                map2.put(c3174OooO0Oo, new ArrayList());
            }
            ((List) map2.get(c3174OooO0Oo)).add(oooO0O1);
            oooO0O0 = oooO0O1;
        }
        byte b = oooO0O0.OooO0O0;
        OooO = b;
        if (b == 0) {
            throw new IllegalArgumentException("No color resources found for harmonization.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new C3176OooO0oO(map2).OooO0O0(byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] OooO0oo(char c) {
        return new byte[]{(byte) (c & 255), (byte) ((c >> '\b') & 255)};
    }

    public static byte[] OooOO0(int i) {
        return new byte[]{(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 24) & 255)};
    }

    public static byte[] OooOO0O(short s) {
        return new byte[]{(byte) (s & 255), (byte) ((s >> 8) & 255)};
    }

    public static byte[] OooOO0o(String str) {
        char[] charArray = str.toCharArray();
        int length = charArray.length * 2;
        byte[] bArr = new byte[length + 4];
        byte[] bArrOooOO0O = OooOO0O((short) charArray.length);
        bArr[0] = bArrOooOO0O[0];
        bArr[1] = bArrOooOO0O[1];
        for (int i = 0; i < charArray.length; i++) {
            byte[] bArrOooO0oo = OooO0oo(charArray[i]);
            int i2 = i * 2;
            bArr[i2 + 2] = bArrOooO0oo[0];
            bArr[i2 + 3] = bArrOooO0oo[1];
        }
        bArr[length + 2] = 0;
        bArr[length + 3] = 0;
        return bArr;
    }

    public static byte[] OooOOO0(String str) {
        byte[] bytes = str.getBytes(Charset.forName(InterfaceC4889ooooOoO.OooO00o));
        byte length = (byte) bytes.length;
        int length2 = bytes.length;
        byte[] bArr = new byte[length2 + 3];
        System.arraycopy(bytes, 0, bArr, 2, length);
        bArr[1] = length;
        bArr[0] = length;
        bArr[length2 + 2] = 0;
        return bArr;
    }
}
