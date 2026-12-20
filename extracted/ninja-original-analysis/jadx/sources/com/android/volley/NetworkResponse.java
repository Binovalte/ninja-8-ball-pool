package com.android.volley;

import com.ninja.engine.InterfaceC0711Ka;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class NetworkResponse {

    @InterfaceC0711Ka
    public final List<Header> allHeaders;
    public final byte[] data;

    @InterfaceC0711Ka
    public final Map<String, String> headers;
    public final long networkTimeMs;
    public final boolean notModified;
    public final int statusCode;

    private NetworkResponse(int i, byte[] bArr, @InterfaceC0711Ka Map<String, String> map, @InterfaceC0711Ka List<Header> list, boolean z, long j) {
        this.statusCode = i;
        this.data = bArr;
        this.headers = map;
        this.allHeaders = list == null ? null : Collections.unmodifiableList(list);
        this.notModified = z;
        this.networkTimeMs = j;
    }

    @InterfaceC0711Ka
    private static List<Header> toAllHeaderList(@InterfaceC0711Ka Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @InterfaceC0711Ka
    private static Map<String, String> toHeaderMap(@InterfaceC0711Ka List<Header> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (Header header : list) {
            treeMap.put(header.getName(), header.getValue());
        }
        return treeMap;
    }

    @Deprecated
    public NetworkResponse(int i, byte[] bArr, @InterfaceC0711Ka Map<String, String> map, boolean z) {
        this(i, bArr, map, z, 0L);
    }

    @Deprecated
    public NetworkResponse(int i, byte[] bArr, @InterfaceC0711Ka Map<String, String> map, boolean z, long j) {
        this(i, bArr, map, toAllHeaderList(map), z, j);
    }

    public NetworkResponse(int i, byte[] bArr, boolean z, long j, @InterfaceC0711Ka List<Header> list) {
        this(i, bArr, toHeaderMap(list), list, z, j);
    }

    public NetworkResponse(byte[] bArr) {
        this(200, bArr, false, 0L, (List<Header>) Collections.emptyList());
    }

    @Deprecated
    public NetworkResponse(byte[] bArr, @InterfaceC0711Ka Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }
}
