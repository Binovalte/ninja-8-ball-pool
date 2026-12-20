package com.ninja.engine;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.ninja.engine.bn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1362bn {
    public final OooO00o OooO00o = new OooO00o();
    public final Set<String> OooO0O0 = new HashSet();
    public final Deque<oO0OO00O> OooO0OO;

    /* JADX INFO: renamed from: com.ninja.engine.bn$OooO00o */
    public static class OooO00o {
        public final StringBuilder OooO00o = new StringBuilder();

        public void OooO(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Invalid table array definition on line ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
        }

        public void OooO00o(OooO00o oooO00o) {
            this.OooO00o.append((CharSequence) oooO00o.OooO00o);
        }

        public void OooO0O0(String str, int i) {
            this.OooO00o.append("Duplicate key");
            if (i > -1) {
                StringBuilder sb = this.OooO00o;
                sb.append(" on line ");
                sb.append(i);
            }
            StringBuilder sb2 = this.OooO00o;
            sb2.append(": ");
            sb2.append(str);
        }

        public void OooO0OO(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Duplicate table definition on line ");
            sb.append(i);
            sb.append(": [");
            sb.append(str);
            sb.append("]");
        }

        public void OooO0Oo(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Invalid table definition due to empty implicit table name: ");
            sb.append(str);
        }

        public void OooO0o(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append(str);
            sb.append(" becomes a heterogeneous array on line ");
            sb.append(i);
        }

        public boolean OooO0o0() {
            return this.OooO00o.length() > 0;
        }

        public void OooO0oO(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Invalid key on line ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
        }

        public void OooO0oo(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Invalid table definition on line ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
            sb.append("]");
        }

        public void OooOO0(C4562ooOOOoo c4562ooOOOoo, char c, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Invalid text after key ");
            sb.append(c4562ooOOOoo.OooO0Oo());
            sb.append(" on line ");
            sb.append(i);
            sb.append(". Make sure to terminate the value or add a comment (#).");
        }

        public void OooOO0O(String str, String str2, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Invalid value on line ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
            sb.append(" = ");
            sb.append(str2);
        }

        public void OooOO0o(String str, AtomicInteger atomicInteger) {
            StringBuilder sb = this.OooO00o;
            sb.append("Table already exists for key defined on line ");
            sb.append(atomicInteger.get());
            sb.append(": ");
            sb.append(str);
        }

        public void OooOOO(String str, String str2, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Unterminated value on line ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
            sb.append(" = ");
            sb.append(str2.trim());
        }

        public void OooOOO0(String str, AtomicInteger atomicInteger) {
            StringBuilder sb = this.OooO00o;
            sb.append("Key already exists for table defined on line ");
            sb.append(atomicInteger.get());
            sb.append(": [");
            sb.append(str);
            sb.append("]");
        }

        public void OooOOOO(String str, int i) {
            StringBuilder sb = this.OooO00o;
            sb.append("Key is not followed by an equals sign on line ");
            sb.append(i);
            sb.append(": ");
            sb.append(str);
        }

        public String toString() {
            return this.OooO00o.toString();
        }
    }

    public C1362bn() {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.OooO0OO = arrayDeque;
        arrayDeque.push(new oO0OO00O.OooO0O0(""));
    }

    public void OooO00o(String str, Object obj, AtomicInteger atomicInteger) {
        oO0OO00O oo0oo00oPeek = this.OooO0OO.peek();
        if (!(obj instanceof Map)) {
            if (oo0oo00oPeek.OooO00o(str)) {
                oo0oo00oPeek.OooO0Oo(str, obj);
                return;
            } else if (oo0oo00oPeek.OooO0O0(str) instanceof oO0OO00O) {
                this.OooO00o.OooOO0o(str, atomicInteger);
                return;
            } else {
                this.OooO00o.OooO0O0(str, atomicInteger != null ? atomicInteger.get() : -1);
                return;
            }
        }
        String strOooO0OO = OooO0OO(str);
        if (strOooO0OO == null) {
            OooO0Oo(str, atomicInteger);
        } else {
            OooO0oO(strOooO0OO.isEmpty() ? C4562ooOOOoo.OooO0O0(str, null) : C4562ooOOOoo.OooO0O0(strOooO0OO, null), atomicInteger);
        }
        for (Map.Entry entry : ((Map) obj).entrySet()) {
            OooO00o((String) entry.getKey(), entry.getValue(), atomicInteger);
        }
        this.OooO0OO.pop();
    }

    public Map<String, Object> OooO0O0() {
        oO0OO00O last = this.OooO0OO.getLast();
        this.OooO0OO.clear();
        return ((oO0OO00O.OooO0O0) last).OooO0o0();
    }

    public final String OooO0OO(String str) {
        Iterator<oO0OO00O> itDescendingIterator = this.OooO0OO.descendingIterator();
        StringBuilder sb = new StringBuilder();
        while (itDescendingIterator.hasNext()) {
            oO0OO00O next = itDescendingIterator.next();
            if (next instanceof oO0OO00O.OooO0OO) {
                return null;
            }
            oO0OO00O.OooO0O0 oooO0O0 = (oO0OO00O.OooO0O0) next;
            if (oooO0O0.OooO0O0 == null) {
                break;
            }
            if (sb.length() > 0) {
                sb.append('.');
            }
            sb.append(oooO0O0.OooO0O0);
        }
        if (sb.length() > 0) {
            sb.append('.');
        }
        sb.append(str);
        sb.insert(0, '[').append(']');
        return sb.toString();
    }

    public final oO0OO00O OooO0Oo(String str, AtomicInteger atomicInteger) {
        oO0OO00O.OooO0O0 oooO0O0 = new oO0OO00O.OooO0O0(str);
        OooO00o(str, oooO0O0, atomicInteger);
        this.OooO0OO.push(oooO0O0);
        return oooO0O0;
    }

    public void OooO0o(C4562ooOOOoo c4562ooOOOoo, AtomicInteger atomicInteger) {
        String strOooO0OO = c4562ooOOOoo.OooO0OO();
        while (this.OooO0OO.size() > 1) {
            this.OooO0OO.pop();
        }
        O00000.OooO00o[] oooO00oArrOooO0O0 = O00000.OooO0O0(strOooO0OO);
        int i = 0;
        while (i < oooO00oArrOooO0O0.length) {
            String str = oooO00oArrOooO0O0[i].OooO00o;
            oO0OO00O oo0oo00oPeek = this.OooO0OO.peek();
            if (oo0oo00oPeek.OooO0O0(str) instanceof oO0OO00O.OooO0OO) {
                oO0OO00O.OooO0OO oooO0OO = (oO0OO00O.OooO0OO) oo0oo00oPeek.OooO0O0(str);
                this.OooO0OO.push(oooO0OO);
                if (i == oooO00oArrOooO0O0.length - 1) {
                    oooO0OO.OooO0Oo(str, new oO0OO00O.OooO0O0());
                }
                this.OooO0OO.push(oooO0OO.OooO0o0());
                this.OooO0OO.peek();
            } else if ((oo0oo00oPeek.OooO0O0(str) instanceof oO0OO00O.OooO0O0) && i < oooO00oArrOooO0O0.length - 1) {
                this.OooO0OO.push((oO0OO00O) oo0oo00oPeek.OooO0O0(str));
            } else {
                if (!oo0oo00oPeek.OooO00o(str)) {
                    this.OooO00o.OooO0OO(strOooO0OO, atomicInteger.get());
                    return;
                }
                oO0OO00O oooO0OO2 = i == oooO00oArrOooO0O0.length - 1 ? new oO0OO00O.OooO0OO() : new oO0OO00O.OooO0O0();
                OooO00o(str, oooO0OO2, atomicInteger);
                this.OooO0OO.push(oooO0OO2);
                if (oooO0OO2 instanceof oO0OO00O.OooO0OO) {
                    this.OooO0OO.push(((oO0OO00O.OooO0OO) oooO0OO2).OooO0o0());
                }
            }
            i++;
        }
    }

    public final oO0OO00O OooO0o0(String str, boolean z, AtomicInteger atomicInteger) {
        oO0OO00O.OooO0O0 oooO0O0 = new oO0OO00O.OooO0O0(str, z);
        OooO00o(str, oooO0O0, atomicInteger);
        this.OooO0OO.push(oooO0O0);
        return oooO0O0;
    }

    public void OooO0oO(C4562ooOOOoo c4562ooOOOoo, AtomicInteger atomicInteger) {
        String strOooO0OO = c4562ooOOOoo.OooO0OO();
        while (this.OooO0OO.size() > 1) {
            this.OooO0OO.pop();
        }
        O00000.OooO00o[] oooO00oArrOooO0O0 = O00000.OooO0O0(strOooO0OO);
        int i = 0;
        while (i < oooO00oArrOooO0O0.length) {
            String str = oooO00oArrOooO0O0[i].OooO00o;
            oO0OO00O oo0oo00oPeek = this.OooO0OO.peek();
            if (oo0oo00oPeek.OooO0O0(str) instanceof oO0OO00O) {
                oO0OO00O oo0oo00o = (oO0OO00O) oo0oo00oPeek.OooO0O0(str);
                if (i == oooO00oArrOooO0O0.length - 1 && !oo0oo00o.OooO0OO()) {
                    this.OooO00o.OooO0OO(strOooO0OO, atomicInteger.get());
                    return;
                }
                this.OooO0OO.push(oo0oo00o);
                if (this.OooO0OO.peek() instanceof oO0OO00O.OooO0OO) {
                    Deque<oO0OO00O> deque = this.OooO0OO;
                    deque.push(((oO0OO00O.OooO0OO) deque.peek()).OooO0o0());
                }
            } else {
                if (!oo0oo00oPeek.OooO00o(str)) {
                    this.OooO00o.OooOOO0(str, atomicInteger);
                    return;
                }
                OooO0o0(str, i < oooO00oArrOooO0O0.length - 1, atomicInteger);
            }
            i++;
        }
    }
}
