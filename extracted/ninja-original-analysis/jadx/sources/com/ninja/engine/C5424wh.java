package com.ninja.engine;

import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.ninja.engine.wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5424wh<K, V> extends TreeMap<K, V> {
    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("( ");
        for (Map.Entry<K, V> entry : entrySet()) {
            sb.append('{');
            sb.append(entry.getKey());
            sb.append(':');
            sb.append(entry.getValue());
            sb.append("}, ");
        }
        if (!isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(" )");
        return sb.toString();
    }
}
