package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class oO0OO00O {

    public static class OooO0O0 extends oO0OO00O {
        public final Map<String, Object> OooO00o;
        public final String OooO0O0;
        public final boolean OooO0OO;

        public OooO0O0() {
            this(null, false);
        }

        @Override // com.ninja.engine.oO0OO00O
        public boolean OooO00o(String str) {
            return !this.OooO00o.containsKey(str) || (this.OooO00o.get(str) instanceof OooO0OO);
        }

        @Override // com.ninja.engine.oO0OO00O
        public Object OooO0O0(String str) {
            return this.OooO00o.get(str);
        }

        @Override // com.ninja.engine.oO0OO00O
        public boolean OooO0OO() {
            return this.OooO0OO;
        }

        @Override // com.ninja.engine.oO0OO00O
        public void OooO0Oo(String str, Object obj) {
            this.OooO00o.put(str, obj);
        }

        public Map<String, Object> OooO0o0() {
            Object objOooO0o0;
            for (Map.Entry<String, Object> entry : this.OooO00o.entrySet()) {
                if (entry.getValue() instanceof OooO0O0) {
                    objOooO0o0 = ((OooO0O0) entry.getValue()).OooO0o0();
                } else if (entry.getValue() instanceof OooO0OO) {
                    objOooO0o0 = ((OooO0OO) entry.getValue()).OooO0o();
                }
                entry.setValue(objOooO0o0);
            }
            return this.OooO00o;
        }

        public String toString() {
            return this.OooO00o.toString();
        }

        public OooO0O0(String str) {
            this(str, false);
        }

        public OooO0O0(String str, boolean z) {
            super();
            this.OooO00o = new HashMap();
            this.OooO0O0 = str;
            this.OooO0OO = z;
        }
    }

    public static class OooO0OO extends oO0OO00O {
        public final List<OooO0O0> OooO00o;

        public OooO0OO() {
            super();
            ArrayList arrayList = new ArrayList();
            this.OooO00o = arrayList;
            arrayList.add(new OooO0O0());
        }

        @Override // com.ninja.engine.oO0OO00O
        public boolean OooO00o(String str) {
            return OooO0o0().OooO00o(str);
        }

        @Override // com.ninja.engine.oO0OO00O
        public Object OooO0O0(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // com.ninja.engine.oO0OO00O
        public boolean OooO0OO() {
            return false;
        }

        @Override // com.ninja.engine.oO0OO00O
        public void OooO0Oo(String str, Object obj) {
            this.OooO00o.add((OooO0O0) obj);
        }

        public List<Map<String, Object>> OooO0o() {
            ArrayList arrayList = new ArrayList();
            Iterator<OooO0O0> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().OooO0o0());
            }
            return arrayList;
        }

        public OooO0O0 OooO0o0() {
            List<OooO0O0> list = this.OooO00o;
            return list.get(list.size() - 1);
        }

        public String toString() {
            return this.OooO00o.toString();
        }
    }

    public oO0OO00O() {
    }

    public abstract boolean OooO00o(String str);

    public abstract Object OooO0O0(String str);

    public abstract boolean OooO0OO();

    public abstract void OooO0Oo(String str, Object obj);
}
