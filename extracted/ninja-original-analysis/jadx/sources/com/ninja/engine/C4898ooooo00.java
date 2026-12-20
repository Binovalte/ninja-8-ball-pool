package com.ninja.engine;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.ooooo00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4898ooooo00 {
    public HashMap<Object, HashMap<String, float[]>> OooO00o = new HashMap<>();

    public float OooO00o(Object obj, String str, int i) {
        HashMap<String, float[]> map;
        float[] fArr;
        if (this.OooO00o.containsKey(obj) && (map = this.OooO00o.get(obj)) != null && map.containsKey(str) && (fArr = map.get(str)) != null && fArr.length > i) {
            return fArr[i];
        }
        return Float.NaN;
    }

    public void OooO0O0(Object obj, String str, int i, float f) {
        HashMap<String, float[]> map;
        if (this.OooO00o.containsKey(obj)) {
            map = this.OooO00o.get(obj);
            if (map == null) {
                map = new HashMap<>();
            }
            if (map.containsKey(str)) {
                float[] fArrCopyOf = map.get(str);
                if (fArrCopyOf == null) {
                    fArrCopyOf = new float[0];
                }
                if (fArrCopyOf.length <= i) {
                    fArrCopyOf = Arrays.copyOf(fArrCopyOf, i + 1);
                }
                fArrCopyOf[i] = f;
                map.put(str, fArrCopyOf);
                return;
            }
            float[] fArr = new float[i + 1];
            fArr[i] = f;
            map.put(str, fArr);
        } else {
            map = new HashMap<>();
            float[] fArr2 = new float[i + 1];
            fArr2[i] = f;
            map.put(str, fArr2);
        }
        this.OooO00o.put(obj, map);
    }
}
