package com.ninja.engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.oO00oO0o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3238oO00oO0o {
    public static final boolean OooO00o = false;

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO00o */
    public static class OooO00o {
        public String OooO00o;
        public String OooO0O0;
        public HashMap<String, String> OooO0OO;

        public OooO00o(String r1, String r2, HashMap<String, String> r3) {
            this.OooO00o = r1;
            this.OooO0O0 = r2;
            this.OooO0OO = r3;
        }

        public String OooO00o() {
            return this.OooO00o;
        }

        public HashMap<String, String> OooO0O0() {
            return this.OooO0OO;
        }

        public String OooO0OO() {
            return this.OooO0O0;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0O0 */
    public static class OooO0O0 implements OooO0OO {
        public float OooO;
        public float OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public boolean OooO0Oo;
        public String OooO0o;
        public String OooO0o0;
        public float OooO0oO;
        public float OooO0oo;

        public OooO0O0(float r2, float r3, float r4, String r5, String r6) {
            this.OooO0Oo = false;
            this.OooO0oO = 0.0f;
            this.OooO00o = r2;
            this.OooO0O0 = r3;
            this.OooO0OO = r4;
            if (r5 != null) goto L5;
            r5 = "";
        L5:
            this.OooO0o0 = r5;
            if (r6 != null) goto L8;
            r6 = "";
        L8:
            this.OooO0o = r6;
            this.OooO = r3;
            this.OooO0oo = r2;
        }

        public ArrayList<String> OooO00o() {
            ArrayList<String> r0 = new ArrayList();
            int r1 = (int) this.OooO0oo;
            int r2 = (int) this.OooO;
            int r3 = r1;
        L3:
            if (r1 > r2) goto L5;
            r0.add(this.OooO0o0 + r3 + this.OooO0o);
            r3 = r3 + ((int) this.OooO0OO);
            r1 = r1 + 1;
            goto L3
        L5:
            return r0;
        }

        @Override // com.ninja.engine.C3238oO00oO0o.OooO0OO
        public float value() {
            float r0 = this.OooO0oO;
            if (r0 < this.OooO) goto L6;
            this.OooO0Oo = true;
        L6:
            if (this.OooO0Oo == true) goto L9;
            this.OooO0oO = r0 + this.OooO0OO;
        L9:
            return this.OooO0oO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0OO */
    public interface OooO0OO {
        float value();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0Oo, reason: case insensitive filesystem */
    public static class C3239OooO0Oo implements OooO0OO {
        public float OooO00o;
        public float OooO0O0;
        public float OooO0OO;
        public boolean OooO0Oo;

        public C3239OooO0Oo(float r2, float r3) {
            this.OooO0Oo = false;
            this.OooO00o = r2;
            this.OooO0O0 = r3;
            this.OooO0OO = r2;
        }

        @Override // com.ninja.engine.C3238oO00oO0o.OooO0OO
        public float value() {
            if (this.OooO0Oo == true) goto L6;
            this.OooO0OO += this.OooO0O0;
        L6:
            return this.OooO0OO;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0o */
    public static final enum OooO0o extends Enum<OooO0o> {
        public static final OooO0o OooOOoo = null;
        public static final OooO0o OooOo0 = null;
        public static final OooO0o OooOo00 = null;
        public static final /* synthetic */ OooO0o[] OooOo0O = null;

        static {
            OooOOoo = new OooO0o("NONE", 0);
            OooOo00 = new OooO0o("SHOW_ALL", 1);
            OooOo0 = new OooO0o("UNKNOWN", 2);
            OooOo0O = OooO0OO();
        }

        public OooO0o(String r1, int r2) {
            super(r1, r2);
        }

        public static /* synthetic */ OooO0o[] OooO0OO() {
            return new OooO0o[]{OooOOoo, OooOo00, OooOo0};
        }

        public static OooO0o valueOf(String r1) {
            return (OooO0o) Enum.valueOf(OooO0o.class, r1);
        }

        public static OooO0o[] values() {
            return (OooO0o[]) OooOo0O.clone();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0o0, reason: case insensitive filesystem */
    public static class C3240OooO0o0 {
        public HashMap<String, Integer> OooO00o;
        public HashMap<String, OooO0OO> OooO0O0;
        public HashMap<String, ArrayList<String>> OooO0OO;

        public C3240OooO0o0() {
            this.OooO00o = new HashMap();
            this.OooO0O0 = new HashMap();
            this.OooO0OO = new HashMap();
        }

        public float OooO00o(Object r2) {
            if ((r2 instanceof C2868o0Ooooo0) == false) goto L13;
            String r3 = ((C2868o0Ooooo0) r2).OooO0o0();
            if (this.OooO0O0.containsKey(r3) == false) goto L9;
            return this.OooO0O0.get(r3).value();
        L9:
            if (this.OooO00o.containsKey(r3) == true) goto L11;
            return 0.0f;
        L11:
            return this.OooO00o.get(r3).floatValue();
        L13:
            if ((r2 instanceof C2860o0Oooo) == true) goto L15;
            return 0.0f;
        L15:
            return ((C2860o0Oooo) r2).OooOO0();
        }

        public ArrayList<String> OooO0O0(String r2) {
            if (this.OooO0OO.containsKey(r2) == true) goto L5;
            return null;
        L5:
            return this.OooO0OO.get(r2);
        }

        public void OooO0OO(String r3, float r4, float r5) {
            if (this.OooO0O0.containsKey(r3) == true) goto L5;
        L7:
            this.OooO0O0.put(r3, new C3239OooO0Oo(r4, r5));
            return;
        L5:
            if ((this.OooO0O0.get(r3) instanceof C3241OooO0oO) == false) goto L7;
        }

        public void OooO0Oo(String r8, float r9, float r10, float r11, String r12, String r13) {
            if (this.OooO0O0.containsKey(r8) == true) goto L5;
        L7:
            OooO0O0 r0 = new OooO0O0(r9, r10, r11, r12, r13);
            this.OooO0O0.put(r8, r0);
            this.OooO0OO.put(r8, r0.OooO00o());
            return;
        L5:
            if ((this.OooO0O0.get(r8) instanceof C3241OooO0oO) == false) goto L7;
        }

        public void OooO0o(String r2, ArrayList<String> r3) {
            this.OooO0OO.put(r2, r3);
        }

        public void OooO0o0(String r2, int r3) {
            this.OooO00o.put(r2, Integer.valueOf(r3));
        }

        public void OooO0oO(String r2, float r3) {
            C3241OooO0oO r0 = new C3241OooO0oO(r3);
            this.OooO0O0.put(r2, r0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00oO0o$OooO0oO, reason: case insensitive filesystem */
    public static class C3241OooO0oO implements OooO0OO {
        public float OooO00o;

        public C3241OooO0oO(float r1) {
            this.OooO00o = r1;
        }

        @Override // com.ninja.engine.C3238oO00oO0o.OooO0OO
        public float value() {
            return this.OooO00o;
        }
    }

    public C3238oO00oO0o() {
    }

    public static void OooO(C1510dv r21, C3240OooO0o0 r22, C2863o0OoooO r23, C3350oO0OooOo r24, String r25) throws C2866o0OoooOo {
        boolean r5 = r21.OooOoOO();
        boolean r6 = !r5;
        C2856o0Ooo0oo r7 = r23.Oooo0o0(r25);
        if (r7 != null) goto L5;
    L158:
        String r2 = r23.Ooooo00(r25);
        if (r2 == null) goto L198;
        boolean r8 = r2.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
        Object r3 = r2;
        if (r8 == false) goto L163;
        r3 = C1510dv.OooOOOO;
    L163:
        C3350oO0OooOo r4 = r21.OooO0o(r3);
        r25.hashCode();
        switch(r25.hashCode()) {
            case -1720785339: goto L183;
            case -1383228885: goto L179;
            case 100571: goto L175;
            case 115029: goto L171;
            case 109757538: goto L167;
            default: goto L165;
        };
    L165:
        byte r9 = -1;
    L186:
        switch(r9) {
            case 0: goto L195;
            case 1: goto L194;
            case 2: goto L192;
            case 3: goto L191;
            case 4: goto L188;
            default: goto L203;
        };
    L188:
        if (r6 == false) goto L190;
    L189:
        r24.Ooooo0o(r4);
        return;
    L190:
        r24.o00O0O(r4);
        return;
    L191:
        r24.o00000O0(r4);
        return;
    L192:
        if (r6 == false) goto L189;
    L194:
        r24.OooOOo0(r4);
        return;
    L195:
        r21.OooO0OO(r24.getKey());
        r21.OooO0OO(r4.getKey());
        r24.OooOO0O(r4);
        return;
    L203:
        return;
    L167:
        if (r25.equals("start") == false) goto L165;
        r9 = 4;
        goto L186
    L171:
        if (r25.equals("top") == false) goto L165;
        r9 = 3;
        goto L186
    L175:
        if (r25.equals("end") == false) goto L165;
        r9 = 2;
        goto L186
    L179:
        if (r25.equals("bottom") == false) goto L165;
        r9 = 1;
        goto L186
    L183:
        if (r25.equals("baseline") == false) goto L165;
        r9 = 0;
        goto L186
    L198:
        return;
    L5:
        if (r7.size() <= 1) goto L158;
        String r10 = r7.OoooOo0(0);
        String r11 = r7.OoooOoo(1);
        if (r7.size() <= 2) goto L9;
        float r12 = OooOooo(r21, r22.OooO00o(r7.OoooOOO(2)));
    L11:
        if (r7.size() <= 3) goto L13;
        float r15 = OooOooo(r21, r22.OooO00o(r7.OoooOOO(3)));
    L14:
        boolean r13 = r10.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
        Object r14 = r10;
        if (r13 == false) goto L17;
        r14 = C1510dv.OooOOOO;
    L17:
        C3350oO0OooOo r16 = r21.OooO0o(r14);
        r25.hashCode();
        float r26 = r15;
        switch(r25.hashCode()) {
            case -1720785339: goto L49;
            case -1498085729: goto L45;
            case -1383228885: goto L41;
            case 100571: goto L37;
            case 115029: goto L33;
            case 3317767: goto L29;
            case 108511772: goto L25;
            case 109757538: goto L21;
            default: goto L19;
        };
    L19:
        byte r17 = -1;
    L52:
        switch(r17) {
            case 0: goto L104;
            case 1: goto L99;
            case 2: goto L79;
            case 3: goto L78;
            case 4: goto L58;
            case 5: goto L57;
            case 6: goto L56;
            case 7: goto L54;
            default: goto L124;
        };
    L54:
        boolean r0 = r6;
    L55:
        boolean r19 = true;
    L125:
        if (r19 == false) goto L157;
        r11.hashCode();
        switch(r11.hashCode()) {
            case 100571: goto L142;
            case 3317767: goto L138;
            case 108511772: goto L134;
            case 109757538: goto L130;
            default: goto L128;
        };
    L128:
        byte r18 = -1;
    L145:
        switch(r18) {
            case 0: goto L149;
            case 1: goto L146;
            case 2: goto L148;
            case 3: goto L147;
            default: goto L146;
        };
    L146:
        boolean r20 = true;
    L150:
        if (r0 == false) goto L154;
        if (r20 == false) goto L153;
        r24.Ooooo0o(r16);
        goto L157
    L153:
        r24.OooooO0(r16);
        goto L157
    L154:
        if (r20 == false) goto L156;
        r24.ooOO(r16);
        goto L157
    L156:
        r24.o00O0O(r16);
        goto L157
    L147:
        r20 = r6;
        goto L150
    L148:
        r20 = false;
        goto L150
    L149:
        r20 = r5;
        goto L150
    L130:
        if (r11.equals("start") == false) goto L128;
        r18 = 3;
        goto L145
    L134:
        if (r11.equals("right") == false) goto L128;
        r18 = 2;
        goto L145
    L138:
        if (r11.equals("left") == false) goto L128;
        r18 = 1;
        goto L145
    L142:
        if (r11.equals("end") == false) goto L128;
        r18 = 0;
    L157:
        r24.OooooOo(Float.valueOf(r12)).Oooooo(Float.valueOf(r26));
        return;
    L56:
        r0 = false;
        goto L55
    L57:
        r0 = true;
        goto L55
    L58:
        r11.hashCode();
        switch(r11.hashCode()) {
            case -1720785339: goto L70;
            case -1383228885: goto L66;
            case 115029: goto L62;
            default: goto L60;
        };
    L60:
        byte r1 = -1;
    L73:
        switch(r1) {
            case 0: goto L77;
            case 1: goto L76;
            case 2: goto L75;
            default: goto L124;
        };
    L75:
        r24.o00000O0(r16);
        goto L124
    L76:
        r24.o00000(r16);
        goto L124
    L77:
        r21.OooO0OO(r16.getKey());
        r24.o000000o(r16);
        goto L124
    L62:
        if (r11.equals("top") == false) goto L60;
        r1 = 2;
        goto L73
    L66:
        if (r11.equals("bottom") == false) goto L60;
        r1 = 1;
        goto L73
    L70:
        if (r11.equals("baseline") == false) goto L60;
        r1 = 0;
        goto L73
    L78:
        r0 = r5;
        goto L55
    L79:
        r11.hashCode();
        switch(r11.hashCode()) {
            case -1720785339: goto L91;
            case -1383228885: goto L87;
            case 115029: goto L83;
            default: goto L81;
        };
    L81:
        byte r27 = -1;
    L94:
        switch(r27) {
            case 0: goto L98;
            case 1: goto L97;
            case 2: goto L96;
            default: goto L124;
        };
    L96:
        r24.OooOOo(r16);
        goto L124
    L97:
        r24.OooOOo0(r16);
        goto L124
    L98:
        r21.OooO0OO(r16.getKey());
        r24.OooOOOo(r16);
        goto L124
    L83:
        if (r11.equals("top") == false) goto L81;
        r27 = 2;
        goto L94
    L87:
        if (r11.equals("bottom") == false) goto L81;
        r27 = 1;
        goto L94
    L91:
        if (r11.equals("baseline") == false) goto L81;
        r27 = 0;
        goto L94
    L99:
        float r28 = r22.OooO00o(r7.Oooo00O(1));
        if (r7.size() <= 2) goto L102;
        float r29 = OooOooo(r21, r22.OooO00o(r7.OoooOOO(2)));
    L103:
        r24.OooOo0(r16, r28, r29);
        goto L124
    L102:
        r29 = 0.0f;
        goto L103
    L104:
        r11.hashCode();
        switch(r11.hashCode()) {
            case -1720785339: goto L116;
            case -1383228885: goto L112;
            case 115029: goto L108;
            default: goto L106;
        };
    L106:
        byte r30 = -1;
    L119:
        switch(r30) {
            case 0: goto L123;
            case 1: goto L122;
            case 2: goto L121;
            default: goto L124;
        };
    L121:
        r21.OooO0OO(r24.getKey());
        r24.OooOOO0(r16);
        goto L124
    L122:
        r21.OooO0OO(r24.getKey());
        r24.OooOO0o(r16);
        goto L124
    L123:
        r21.OooO0OO(r24.getKey());
        r21.OooO0OO(r16.getKey());
        r24.OooOO0O(r16);
        goto L124
    L108:
        if (r11.equals("top") == false) goto L106;
        r30 = 2;
        goto L119
    L112:
        if (r11.equals("bottom") == false) goto L106;
        r30 = 1;
        goto L119
    L116:
        if (r11.equals("baseline") == false) goto L106;
        r30 = 0;
    L124:
        r0 = true;
        r19 = false;
        goto L125
    L21:
        if (r25.equals("start") == false) goto L19;
        r17 = 7;
        goto L52
    L25:
        if (r25.equals("right") == false) goto L19;
        r17 = 6;
        goto L52
    L29:
        if (r25.equals("left") == false) goto L19;
        r17 = 5;
        goto L52
    L33:
        if (r25.equals("top") == false) goto L19;
        r17 = 4;
        goto L52
    L37:
        if (r25.equals("end") == false) goto L19;
        r17 = 3;
        goto L52
    L41:
        if (r25.equals("bottom") == false) goto L19;
        r17 = 2;
        goto L52
    L45:
        if (r25.equals("circular") == false) goto L19;
        r17 = 1;
        goto L52
    L49:
        if (r25.equals("baseline") == false) goto L19;
        r17 = 0;
        goto L52
    L13:
        r15 = 0.0f;
        goto L14
    L9:
        r12 = 0.0f;
        goto L11
    }

    public static void OooO00o(C1510dv r8, C3240OooO0o0 r9, C3350oO0OooOo r10, C2863o0OoooO r11, String r12) throws C2866o0OoooOo {
        r12.hashCode();
        byte r3 = 2;
        switch(r12.hashCode()) {
            case -1448775240: goto L98;
            case -1364013995: goto L94;
            case -1349088399: goto L90;
            case -1249320806: goto L86;
            case -1249320805: goto L82;
            case -1249320804: goto L78;
            case -1225497657: goto L74;
            case -1225497656: goto L70;
            case -1225497655: goto L66;
            case -1221029593: goto L62;
            case -1068318794: goto L58;
            case -987906986: goto L54;
            case -987906985: goto L50;
            case -908189618: goto L46;
            case -908189617: goto L42;
            case -247669061: goto L38;
            case -61505906: goto L34;
            case 92909918: goto L30;
            case 98116417: goto L26;
            case 111045711: goto L22;
            case 113126854: goto L18;
            case 398344448: goto L14;
            case 1404070310: goto L10;
            case 1941332754: goto L6;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L102:
        switch(r0) {
            case 0: goto L156;
            case 1: goto L151;
            case 2: goto L150;
            case 3: goto L149;
            case 4: goto L148;
            case 5: goto L147;
            case 6: goto L146;
            case 7: goto L145;
            case 8: goto L144;
            case 9: goto L143;
            case 10: goto L142;
            case 11: goto L141;
            case 12: goto L140;
            case 13: goto L139;
            case 14: goto L138;
            case 15: goto L134;
            case 16: goto L133;
            case 17: goto L131;
            case 18: goto L130;
            case 19: goto L129;
            case 20: goto L128;
            case 21: goto L127;
            case 22: goto L123;
            case 23: goto L104;
            default: goto L103;
        };
    L103:
        OooO(r8, r9, r11, r10, r12);
        return;
    L104:
        String r13 = r11.OoooOoO(r12);
        r13.hashCode();
        switch(r13.hashCode()) {
            case -1901805651: goto L115;
            case 3178655: goto L111;
            case 466743410: goto L108;
            default: goto L106;
        };
    L106:
        r3 = -1;
    L118:
        switch(r3) {
            case 0: goto L122;
            case 1: goto L121;
            case 2: goto L120;
            default: goto L185;
        };
    L120:
        r10.o00000oO(0);
        return;
    L121:
        r10.o00000oO(8);
        return;
    L122:
        r10.o00000oO(4);
        float r14 = 0.0f;
    L132:
        r10.OooO0oO(r14);
        return;
    L185:
        return;
    L108:
        if (r13.equals("visible") == true) goto L118;
    L111:
        if (r13.equals("gone") == false) goto L106;
        r3 = 1;
        goto L118
    L115:
        if (r13.equals("invisible") == false) goto L106;
        r3 = 0;
        goto L118
    L123:
        String r15 = r11.OoooOoO(r12);
        boolean r16 = r15.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
        Object r17 = r15;
        if (r16 == false) goto L126;
        r17 = C1510dv.OooOOOO;
    L126:
        C3350oO0OooOo r18 = r8.OooO0o(r17);
        r10.o000000(r18);
        r10.OooOoo(r18);
        return;
    L127:
        r10.o0ooOOo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L128:
        r10.oo0o0Oo(OooOOO0(r11, r12, r8, r8.OooOO0O()));
        return;
    L129:
        r10.o0000Ooo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L130:
        r10.OoooOoo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L131:
        r14 = r9.OooO00o(r11.Oooo00o(r12));
        goto L132
    L133:
        r10.o0Oo0oo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L134:
        float r19 = r9.OooO00o(r11.Oooo00o(r12));
        if (r8.OooOoOO() == false) goto L137;
        r19 = 1.0f - r19;
    L137:
        r10.OoooOoo(r19);
        return;
    L138:
        r10.oo000o(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L139:
        r10.o00ooo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L140:
        r10.Ooooooo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L141:
        r10.OoooooO(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L142:
        OooOo(r11.Oooo00o(r12), r10);
        return;
    L143:
        r10.o00oO0O(OooOOO0(r11, r12, r8, r8.OooOO0O()));
        return;
    L144:
        r10.o00000Oo(OooOooo(r8, r9.OooO00o(r11.Oooo00o(r12))));
        return;
    L145:
        r10.o00000OO(OooOooo(r8, r9.OooO00o(r11.Oooo00o(r12))));
        return;
    L146:
        r10.o00000O(OooOooo(r8, r9.OooO00o(r11.Oooo00o(r12))));
        return;
    L147:
        r10.o00o0O(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L148:
        r10.o00Ooo(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L149:
        r10.o00Oo0(r9.OooO00o(r11.Oooo00o(r12)));
        return;
    L150:
        OooOO0O(r11, r10, r12);
        return;
    L151:
        String r20 = r11.OoooOoO(r12);
        boolean r110 = r20.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
        Object r21 = r20;
        if (r110 == false) goto L154;
        r21 = C1510dv.OooOOOO;
    L154:
        C3350oO0OooOo r22 = r8.OooO0o(r21);
        r10.o000000(r22);
        r10.OooOoo(r22);
    L155:
        r10.o00000O0(r22);
        r10.OooOOo0(r22);
        return;
    L156:
        String r23 = r11.OoooOoO(r12);
        boolean r111 = r23.equals(androidx.constraintlayout.widget.OooO0o.o000o00o);
        Object r24 = r23;
        if (r111 == false) goto L159;
        r24 = C1510dv.OooOOOO;
    L159:
        r22 = r8.OooO0o(r24);
        goto L155
    L6:
        if (r12.equals("visibility") == false) goto L4;
        r0 = 23;
        goto L102
    L10:
        if (r12.equals("centerHorizontally") == false) goto L4;
        r0 = 22;
        goto L102
    L14:
        if (r12.equals("hWeight") == false) goto L4;
        r0 = 21;
        goto L102
    L18:
        if (r12.equals("width") == false) goto L4;
        r0 = 20;
        goto L102
    L22:
        if (r12.equals("vBias") == false) goto L4;
        r0 = 19;
        goto L102
    L26:
        if (r12.equals("hBias") == false) goto L4;
        r0 = 18;
        goto L102
    L30:
        if (r12.equals("alpha") == false) goto L4;
        r0 = 17;
        goto L102
    L34:
        if (r12.equals("vWeight") == false) goto L4;
        r0 = 16;
        goto L102
    L38:
        if (r12.equals("hRtlBias") == false) goto L4;
        r0 = 15;
        goto L102
    L42:
        if (r12.equals("scaleY") == false) goto L4;
        r0 = 14;
        goto L102
    L46:
        if (r12.equals("scaleX") == false) goto L4;
        r0 = Xv.OooOo;
        goto L102
    L50:
        if (r12.equals("pivotY") == false) goto L4;
        r0 = 12;
        goto L102
    L54:
        if (r12.equals("pivotX") == false) goto L4;
        r0 = 11;
        goto L102
    L58:
        if (r12.equals("motion") == false) goto L4;
        r0 = 10;
        goto L102
    L62:
        if (r12.equals("height") == false) goto L4;
        r0 = 9;
        goto L102
    L66:
        if (r12.equals("translationZ") == false) goto L4;
        r0 = 8;
        goto L102
    L70:
        if (r12.equals("translationY") == false) goto L4;
        r0 = 7;
        goto L102
    L74:
        if (r12.equals("translationX") == false) goto L4;
        r0 = 6;
        goto L102
    L78:
        if (r12.equals("rotationZ") == false) goto L4;
        r0 = 5;
        goto L102
    L82:
        if (r12.equals("rotationY") == false) goto L4;
        r0 = 4;
        goto L102
    L86:
        if (r12.equals("rotationX") == false) goto L4;
        r0 = 3;
        goto L102
    L90:
        if (r12.equals("custom") == false) goto L4;
        r0 = 2;
        goto L102
    L94:
        if (r12.equals("center") == false) goto L4;
        r0 = 1;
        goto L102
    L98:
        if (r12.equals("centerVertically") == false) goto L4;
        r0 = 0;
        goto L102
    }

    public static int OooO0O0(String r2, String... r3) {
        int r0 = 0;
    L4:
        if (r0 >= r3.length) goto L9;
        if (r3[r0].equals(r2) == true) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    public static String OooO0OO(C2863o0OoooO r3) throws C2866o0OoooOo {
        Iterator<String> r0 = r3.OooooO0().iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().equals("type") == false) goto L4;
        return r3.OoooOoO("type");
    L9:
        return null;
    }

    public static void OooO0Oo(C2863o0OoooO r6, String r7, C2863o0OoooO r8) throws C2866o0OoooOo {
        if (r6.Ooooo0o(r7) == true) goto L5;
        r6.OooooOO(r7, r8);
        return;
    L5:
        C2863o0OoooO r9 = r6.OoooOO0(r7);
        Iterator<String> r10 = r8.OooooO0().iterator();
    L7:
        if (r10.hasNext() == false) goto L47;
        String r0 = r10.next();
        if (r0.equals("clear") == false) goto L10;
        C2856o0Ooo0oo r1 = r8.Oooo0O0("clear");
        int r2 = 0;
    L13:
        if (r2 >= r1.size()) goto L7;
        String r3 = r1.OoooOoo(r2);
        if (r3 == null) goto L37;
        byte r5 = -1;
        switch(r3.hashCode()) {
            case -1727069561: goto L29;
            case -1606703562: goto L25;
            case 414334925: goto L21;
            default: goto L32;
        };
    L32:
        switch(r5) {
            case 0: goto L36;
            case 1: goto L35;
            case 2: goto L34;
            default: goto L33;
        };
    L33:
        r9.Oooooo(r3);
        goto L37
    L34:
        r9.Oooooo("width");
        r3 = "height";
        goto L33
    L35:
        r9.Oooooo("start");
        r9.Oooooo("end");
        r9.Oooooo("top");
        r9.Oooooo("bottom");
        r9.Oooooo("baseline");
        r9.Oooooo("center");
        r9.Oooooo("centerHorizontally");
        r3 = "centerVertically";
        goto L33
    L36:
        r9.Oooooo("visibility");
        r9.Oooooo("alpha");
        r9.Oooooo("pivotX");
        r9.Oooooo("pivotY");
        r9.Oooooo("rotationX");
        r9.Oooooo("rotationY");
        r9.Oooooo("rotationZ");
        r9.Oooooo("scaleX");
        r9.Oooooo("scaleY");
        r9.Oooooo("translationX");
        r3 = "translationY";
        goto L33
    L21:
        if (r3.equals("dimensions") == false) goto L32;
        r5 = 2;
        goto L32
    L25:
        if (r3.equals("constraints") == false) goto L32;
        r5 = 1;
        goto L32
    L29:
        if (r3.equals("transforms") == false) goto L32;
        r5 = 0;
    L37:
        r2 = r2 + 1;
        goto L13
    L10:
        r9.OooooOO(r0, r8.Oooo00o(r0));
        goto L7
    }

    public static void OooO0o(int r6, C1510dv r7, C3240OooO0o0 r8, C2856o0Ooo0oo r9) throws C2866o0OoooOo {
        if (r6 != 0) goto L5;
        C2928o0o0OOOo r10 = r7.OooOo0O();
    L6:
        C2861o0Oooo0 r2 = r9.Oooo00O(1);
        if ((r2 instanceof C2856o0Ooo0oo) == false) goto L40;
        C2856o0Ooo0oo r3 = (C2856o0Ooo0oo) r2;
        if (r3.size() < 1) goto L49;
        int r4 = 0;
    L13:
        if (r4 >= r3.size()) goto L16;
        r10.o0000(new Object[]{r3.OoooOo0(r4)});
        r4 = r4 + 1;
        goto L13
    L16:
        if (r9.size() <= 2) goto L48;
        C2861o0Oooo0 r11 = r9.Oooo00O(2);
        if ((r11 instanceof C2863o0OoooO) == true) goto L20;
        return;
    L20:
        C2863o0OoooO r12 = (C2863o0OoooO) r11;
        Iterator<String> r5 = r12.OooooO0().iterator();
    L22:
        if (r5.hasNext() == false) goto L50;
        String r13 = r5.next();
        r13.hashCode();
        if (r13.equals("style") == false) goto L25;
        C2861o0Oooo0 r14 = r12.Oooo00o(r13);
        if ((r14 instanceof C2856o0Ooo0oo) == false) goto L31;
        C2856o0Ooo0oo r15 = (C2856o0Ooo0oo) r14;
        if (r15.size() <= 1) goto L31;
        String r16 = r15.OoooOo0(0);
        r10.o0000O(r15.Oooo0oo(1));
    L32:
        r16.hashCode();
        if (r16.equals("packed") == false) goto L35;
        C1510dv.OooO00o r17 = C1510dv.OooO00o.OooOo0;
    L37:
        r10.o0000o0(r17);
        goto L22
    L35:
        if (r16.equals("spread_inside") == true) goto L38;
        r17 = C1510dv.OooO00o.OooOOoo;
        goto L37
    L38:
        r17 = C1510dv.OooO00o.OooOo00;
    L31:
        r16 = r14.OooO0o0();
        goto L32
    L25:
        OooO(r7, r8, r12, r10, r13);
        goto L22
    L50:
        return;
    L48:
        return;
    L49:
        return;
    L40:
        return;
    L5:
        r10 = r7.Oooo0o();
        goto L6
    }

    public static void OooO0o0(C1510dv r8, String r9, C2863o0OoooO r10) throws C2866o0OoooOo {
        boolean r2 = !r8.OooOoOO();
        C2674o0O0oo r11 = r8.OooO0O0(r9, C1510dv.OooO0OO.OooOo0O);
        ArrayList<String> r3 = r10.OooooO0();
        if (r3 != null) goto L5;
        return;
    L5:
        Iterator<String> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L70;
        String r5 = r4.next();
        r5.hashCode();
        byte r6 = 2;
        switch(r5.hashCode()) {
            case -1081309778: goto L20;
            case -962590849: goto L16;
            case -567445985: goto L12;
            default: goto L10;
        };
    L10:
        byte r7 = -1;
    L23:
        switch(r7) {
            case 0: goto L67;
            case 1: goto L31;
            case 2: goto L25;
            default: goto L7;
        };
    L25:
        C2856o0Ooo0oo r12 = r10.Oooo0o0(r5);
        if (r12 == null) goto L7;
        int r13 = 0;
    L29:
        if (r13 >= r12.size()) goto L7;
        r11.o0000(new Object[]{r8.OooO0o(r12.Oooo00O(r13).OooO0o0())});
        r13 = r13 + 1;
        goto L29
    L31:
        String r14 = r10.OoooOoO(r5);
        r14.hashCode();
        switch(r14.hashCode()) {
            case -1383228885: goto L54;
            case 100571: goto L50;
            case 115029: goto L47;
            case 3317767: goto L43;
            case 108511772: goto L39;
            case 109757538: goto L35;
            default: goto L33;
        };
    L33:
        r6 = -1;
    L57:
        switch(r6) {
            case 0: goto L66;
            case 1: goto L64;
            case 2: goto L63;
            case 3: goto L60;
            case 4: goto L62;
            case 5: goto L59;
            default: goto L7;
        };
    L59:
        if (r2 == false) goto L62;
    L60:
        C1510dv.OooO0OO r15 = C1510dv.OooO0OO.OooOOoo;
    L61:
        r11.o0000O0O(r15);
    L62:
        r15 = C1510dv.OooO0OO.OooOo00;
        goto L61
    L63:
        r15 = C1510dv.OooO0OO.OooOo0o;
        goto L61
    L64:
        if (r2 == false) goto L60;
    L66:
        r15 = C1510dv.OooO0OO.OooOo;
        goto L61
    L35:
        if (r14.equals("start") == false) goto L33;
        r6 = 5;
        goto L57
    L39:
        if (r14.equals("right") == false) goto L33;
        r6 = 4;
        goto L57
    L43:
        if (r14.equals("left") == false) goto L33;
        r6 = 3;
        goto L57
    L47:
        if (r14.equals("top") == true) goto L57;
    L50:
        if (r14.equals("end") == false) goto L33;
        r6 = 1;
        goto L57
    L54:
        if (r14.equals("bottom") == false) goto L33;
        r6 = 0;
        goto L57
    L67:
        float r16 = r10.OoooO00(r5);
        if (Float.isNaN(r16) == true) goto L7;
        r11.OooooOo(Float.valueOf(OooOooo(r8, r16)));
        goto L7
    L12:
        if (r5.equals("contains") == false) goto L10;
        r7 = 2;
        goto L23
    L16:
        if (r5.equals("direction") == false) goto L10;
        r7 = 1;
        goto L23
    L20:
        if (r5.equals("margin") == false) goto L10;
        r7 = 0;
        goto L23
    }

    public static void OooO0oO(String r20, C1510dv r21, String r22, C3240OooO0o0 r23, C2863o0OoooO r24) throws C2866o0OoooOo {
        int r4 = 0;
        if (r20.charAt(0) != 'h') goto L5;
        C2928o0o0OOOo r5 = r21.OooOo0O();
    L6:
        r5.OooO0O0(r22);
        Iterator<String> r13 = r24.OooooO0().iterator();
    L8:
        if (r13.hasNext() == false) goto L93;
        String r6 = r13.next();
        r6.hashCode();
        int r14 = 6;
        int r12 = 4;
        int r11 = 3;
        int r10 = 2;
        byte r8 = -1;
        switch(r6.hashCode()) {
            case -1383228885: goto L41;
            case -567445985: goto L37;
            case 100571: goto L33;
            case 115029: goto L29;
            case 3317767: goto L25;
            case 108511772: goto L21;
            case 109757538: goto L17;
            case 109780401: goto L13;
            default: goto L44;
        };
    L44:
        switch(r8) {
            case 0: goto L91;
            case 1: goto L60;
            case 2: goto L91;
            case 3: goto L91;
            case 4: goto L91;
            case 5: goto L91;
            case 6: goto L91;
            case 7: goto L46;
            default: goto L92;
        };
    L46:
        C2861o0Oooo0 r7 = r24.Oooo00o(r6);
        if ((r7 instanceof C2856o0Ooo0oo) == false) goto L51;
        C2856o0Ooo0oo r9 = (C2856o0Ooo0oo) r7;
        if (r9.size() <= 1) goto L51;
        String r15 = r9.OoooOo0(r4);
        r5.o0000O(r9.Oooo0oo(1));
    L52:
        r15.hashCode();
        if (r15.equals("packed") == false) goto L55;
        C1510dv.OooO00o r16 = C1510dv.OooO00o.OooOo0;
    L57:
        r5.o0000o0(r16);
        goto L92
    L55:
        if (r15.equals("spread_inside") == true) goto L58;
        r16 = C1510dv.OooO00o.OooOOoo;
        goto L57
    L58:
        r16 = C1510dv.OooO00o.OooOo00;
    L51:
        r15 = r7.OooO0o0();
        goto L52
    L60:
        C2861o0Oooo0 r17 = r24.Oooo00o(r6);
        if ((r17 instanceof C2856o0Ooo0oo) == false) goto L89;
        C2856o0Ooo0oo r18 = (C2856o0Ooo0oo) r17;
        if (r18.size() < 1) goto L89;
        int r19 = 0;
    L67:
        if (r19 >= r18.size()) goto L92;
        C2861o0Oooo0 r25 = r18.Oooo00O(r19);
        if ((r25 instanceof C2856o0Ooo0oo) == false) goto L86;
        C2856o0Ooo0oo r26 = (C2856o0Ooo0oo) r25;
        if (r26.size() <= 0) goto L87;
        String r27 = r26.Oooo00O(r4).OooO0o0();
        int r28 = r26.size();
        float r110 = Float.NaN;
        if (r28 == r10) goto L82;
        if (r28 == r11) goto L81;
        if (r28 == r12) goto L80;
        if (r28 == r14) goto L79;
        float r29 = Float.NaN;
        float r111 = Float.NaN;
    L78:
        float r112 = Float.NaN;
        float r113 = Float.NaN;
    L83:
        r5.o0000O0O(r27, r29, r110, r111, r112, r113);
        goto L87
    L79:
        r29 = r26.Oooo0oo(1);
        float r114 = OooOooo(r21, r26.Oooo0oo(r10));
        float r115 = OooOooo(r21, r26.Oooo0oo(r11));
        float r116 = OooOooo(r21, r26.Oooo0oo(r12));
        r113 = OooOooo(r21, r26.Oooo0oo(5));
        r112 = r116;
        r110 = r114;
        r111 = r115;
        goto L83
    L80:
        r29 = r26.Oooo0oo(1);
        r110 = OooOooo(r21, r26.Oooo0oo(2));
        r112 = Float.NaN;
        r113 = Float.NaN;
        r111 = OooOooo(r21, r26.Oooo0oo(3));
        goto L83
    L81:
        r29 = r26.Oooo0oo(1);
        r111 = OooOooo(r21, r26.Oooo0oo(r10));
        r110 = r111;
        goto L78
    L82:
        r29 = r26.Oooo0oo(1);
        r111 = Float.NaN;
    L87:
        r18 = r18;
        r19 = r19 + 1;
        r4 = 0;
        r10 = 2;
        r11 = 3;
        r12 = 4;
        r14 = 6;
        goto L67
    L86:
        r19 = r19;
        r18 = r18;
        r5.o0000(new Object[]{r25.OooO0o0()});
    L89:
        System.err.println(r22 + " contains should be an array \"" + r17.OooO0o0() + "\"");
        return;
    L91:
        OooO(r21, r23, r24, r5, r6);
    L92:
        r4 = 0;
        goto L8
    L13:
        if (r6.equals("style") == false) goto L44;
        r8 = 7;
        goto L44
    L17:
        if (r6.equals("start") == false) goto L44;
        r8 = 6;
        goto L44
    L21:
        if (r6.equals("right") == false) goto L44;
        r8 = 5;
        goto L44
    L25:
        if (r6.equals("left") == false) goto L44;
        r8 = 4;
        goto L44
    L29:
        if (r6.equals("top") == false) goto L44;
        r8 = 3;
        goto L44
    L33:
        if (r6.equals("end") == false) goto L44;
        r8 = 2;
        goto L44
    L37:
        if (r6.equals("contains") == false) goto L44;
        r8 = 1;
        goto L44
    L41:
        if (r6.equals("bottom") == false) goto L44;
        r8 = 0;
        goto L44
    L93:
        return;
    L5:
        r5 = r21.Oooo0o();
        goto L6
    }

    public static long OooO0oo(String r2) {
        if (r2.startsWith("#") == false) goto L9;
        String r3 = r2.substring(1);
        if (r3.length() != 6) goto L8;
        r3 = "FF" + r3;
    L8:
        return Long.parseLong(r3, 16);
    L9:
        return -1;
    }

    public static void OooOO0(InterfaceC3323oO0Oo0 r8, C2863o0OoooO r9) throws C2866o0OoooOo {
        ArrayList<String> r0 = r9.OooooO0();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L27;
        String r2 = r1.next();
        C2863o0OoooO r3 = r9.OoooOO0(r2);
        String r4 = r3.Ooooo00("Extends");
        if (r4 == null) goto L26;
        if (r4.isEmpty() == true) goto L26;
        String r5 = r8.OooO0O0(r4);
        if (r5 == null) goto L7;
        C2863o0OoooO r6 = C2865o0OoooOO.OooO0Oo(r5);
        ArrayList<String> r7 = r3.OooooO0();
        if (r7 == null) goto L7;
        Iterator<String> r10 = r7.iterator();
    L20:
        if (r10.hasNext() == false) goto L24;
        String r11 = r10.next();
        C2861o0Oooo0 r12 = r3.Oooo00o(r11);
        if ((r12 instanceof C2863o0OoooO) == false) goto L20;
        OooO0Oo(r6, r11, (C2863o0OoooO) r12);
        goto L20
    L24:
        String r13 = r6.OooOoo();
    L25:
        r8.OooO0Oo(r2, r13);
    L26:
        r13 = r3.OooOoo();
        goto L25
    }

    public static void OooOO0O(C2863o0OoooO r6, C3350oO0OooOo r7, String r8) throws C2866o0OoooOo {
        C2863o0OoooO r9 = r6.o000oOoO(r8);
        if (r9 != null) goto L5;
        return;
    L5:
        ArrayList<String> r10 = r9.OooooO0();
        if (r10 != null) goto L8;
        return;
    L8:
        Iterator<String> r11 = r10.iterator();
    L10:
        if (r11.hasNext() == false) goto L19;
        String r0 = r11.next();
        C2861o0Oooo0 r1 = r9.Oooo00o(r0);
        if ((r1 instanceof C2860o0Oooo) == true) goto L13;
        if ((r1 instanceof C2868o0Ooooo0) == false) goto L10;
        long r2 = OooO0oo(r1.OooO0o0());
        if (r2 == (-1)) goto L10;
        r7.OooO0o0(r0, (int) r2);
        goto L10
    L13:
        r7.OooO0o(r0, r1.OooOO0());
        goto L10
    }

    public static void OooOO0o(String r11, ArrayList<OooO00o> r12) throws C2866o0OoooOo {
        C2863o0OoooO r13 = C2865o0OoooOO.OooO0Oo(r11);
        ArrayList<String> r0 = r13.OooooO0();
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.size() <= 0) goto L26;
        String r1 = r0.get(0);
        C2861o0Oooo0 r14 = r13.Oooo00o(r1);
        r1.hashCode();
        if (r1.equals("Design") == true) goto L11;
        return;
    L11:
        if ((r14 instanceof C2863o0OoooO) == true) goto L13;
        return;
    L13:
        C2863o0OoooO r15 = (C2863o0OoooO) r14;
        ArrayList<String> r2 = r15.OooooO0();
        int r3 = 0;
    L15:
        if (r3 >= r2.size()) goto L34;
        String r4 = r2.get(r3);
        C2863o0OoooO r5 = (C2863o0OoooO) r15.Oooo00o(r4);
        System.out.printf("element found " + r4 + "", new Object[0]);
        String r6 = r5.Ooooo00("type");
        if (r6 == null) goto L25;
        HashMap r7 = new HashMap();
        int r8 = r5.size();
        int r9 = 0;
    L19:
        if (r9 >= r8) goto L24;
        C2862o0Oooo0o r10 = (C2862o0Oooo0o) r5.Oooo00O(r3);
        String r16 = r10.OooO0o0();
        String r17 = r10.o0OoOo0().OooO0o0();
        if (r17 == null) goto L23;
        r7.put(r16, r17);
    L23:
        r9 = r9 + 1;
        goto L19
    L24:
        r12.add(new OooO00o(r1, r6, r7));
    L25:
        r3 = r3 + 1;
        goto L15
    L34:
        return;
    }

    public static C3524oOO0oO0 OooOOO(String r4) {
        C3524oOO0oO0 r1 = C3524oOO0oO0.OooO0O0(0);
        r4.hashCode();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case -1460244870: goto L18;
            case -995424086: goto L14;
            case -895684237: goto L10;
            case 3657802: goto L6;
            default: goto L21;
        };
    L21:
        switch(r3) {
            case 0: goto L32;
            case 1: goto L38;
            case 2: goto L29;
            case 3: goto L36;
            default: goto L23;
        };
    L29:
        Object r5 = C3524oOO0oO0.OooOO0O;
    L37:
        return C3524oOO0oO0.OooO(r5);
    L32:
        r5 = C3524oOO0oO0.OooOO0;
        goto L37
    L23:
        if (r4.endsWith("%") == false) goto L26;
        return C3524oOO0oO0.OooO0o0(0, Float.parseFloat(r4.substring(0, r4.indexOf(37))) / 100.0f).OooOo0O(0);
    L26:
        if (r4.contains(":") == true) goto L35;
        return r1;
    L35:
        return C3524oOO0oO0.OooO0o(r4).OooOo0o(C3524oOO0oO0.OooOO0O);
    L36:
        return C3524oOO0oO0.OooOO0();
    L38:
        return C3524oOO0oO0.OooO0Oo();
    L6:
        if (r4.equals("wrap") == false) goto L21;
        r3 = 3;
        goto L21
    L10:
        if (r4.equals("spread") == false) goto L21;
        r3 = 2;
        goto L21
    L14:
        if (r4.equals(androidx.constraintlayout.widget.OooO0o.o000o00o) == false) goto L21;
        r3 = 1;
        goto L21
    L18:
        if (r4.equals("preferWrap") == false) goto L21;
        r3 = 0;
        goto L21
    }

    public static C3524oOO0oO0 OooOOO0(C2863o0OoooO r3, String r4, C1510dv r5, InterfaceC3330oO0Oo0o0 r6) throws C2866o0OoooOo {
        C2861o0Oooo0 r0 = r3.Oooo00o(r4);
        C3524oOO0oO0 r1 = C3524oOO0oO0.OooO0O0(0);
        if ((r0 instanceof C2868o0Ooooo0) == false) goto L6;
        return OooOOO(r0.OooO0o0());
    L6:
        if ((r0 instanceof C2860o0Oooo) == false) goto L9;
        return C3524oOO0oO0.OooO0O0(r5.OooO0oO(Float.valueOf(r6.OooO00o(r3.Oooo(r4)))));
    L9:
        if ((r0 instanceof C2863o0OoooO) == false) goto L32;
        C2863o0OoooO r2 = (C2863o0OoooO) r0;
        String r7 = r2.Ooooo00("value");
        if (r7 == null) goto L13;
        r1 = OooOOO(r7);
    L13:
        C2861o0Oooo0 r8 = r2.OoooOOo("min");
        if (r8 != null) goto L16;
    L21:
        C2861o0Oooo0 r9 = r2.OoooOOo("max");
        if (r9 != null) goto L24;
        return r1;
    L24:
        if ((r9 instanceof C2860o0Oooo) == false) goto L27;
        r1.OooOOOO(r5.OooO0oO(Float.valueOf(r6.OooO00o(((C2860o0Oooo) r9).OooOO0()))));
        return r1;
    L27:
        if ((r9 instanceof C2868o0Ooooo0) == false) goto L35;
        r1.OooOOOo(C3524oOO0oO0.OooOO0);
        return r1;
    L35:
        return r1;
    L16:
        if ((r8 instanceof C2860o0Oooo) == false) goto L19;
        r1.OooOOo0(r5.OooO0oO(Float.valueOf(r6.OooO00o(((C2860o0Oooo) r8).OooOO0()))));
        goto L21
    L19:
        if ((r8 instanceof C2868o0Ooooo0) == false) goto L21;
        r1.OooOOo(C3524oOO0oO0.OooOO0);
        goto L21
    L32:
        return r1;
    }

    public static void OooOOOO(String r17, C1510dv r18, String r19, C3240OooO0o0 r20, C2863o0OoooO r21) throws C2866o0OoooOo {
        if (r17.charAt(0) != 'v') goto L5;
        boolean r4 = true;
    L6:
        C4141oo00OOo r5 = r18.OooOO0o(r19, r4);
        Iterator<String> r6 = r21.OooooO0().iterator();
    L8:
        if (r6.hasNext() == false) goto L209;
        String r7 = r6.next();
        r7.hashCode();
        int r9 = 4;
        byte r10 = -1;
        switch(r7.hashCode()) {
            case -1254185091: goto L61;
            case -1237307863: goto L57;
            case -1198076529: goto L53;
            case -853376977: goto L49;
            case -836499749: goto L45;
            case -806339567: goto L41;
            case -732635235: goto L37;
            case -567445985: goto L33;
            case -488900360: goto L29;
            case 3169614: goto L25;
            case 3575610: goto L21;
            case 3586688: goto L17;
            case 3657802: goto L13;
            default: goto L11;
        };
    L11:
        byte r8 = -1;
    L65:
        switch(r8) {
            case 0: goto L202;
            case 1: goto L184;
            case 2: goto L169;
            case 3: goto L149;
            case 4: goto L131;
            case 5: goto L118;
            case 6: goto L102;
            case 7: goto L75;
            case 8: goto L74;
            case 9: goto L73;
            case 10: goto L70;
            case 11: goto L68;
            case 12: goto L67;
            default: goto L66;
        };
    L67:
        r5.o000OoOo(C1510dv.EnumC1512OooO0o0.OooO0o0(r21.Oooo00o(r7).OooO0o0()));
        goto L8
    L68:
        r5.o000Oo(r21.Oooo00o(r7).OooOOO());
        goto L8
    L70:
        if (r21.Oooo00o(r7).OooO0o0().equals("hFlow") == true) goto L71;
        r5.o000OOO(1);
        goto L8
    L71:
        r5.o000OOO(0);
        goto L8
    L73:
        r5.o000O0o0(r21.Oooo00o(r7).OooOOO());
        goto L8
    L74:
        r5.o000OO0o(r21.Oooo00o(r7).OooOOO());
        goto L8
    L75:
        C2861o0Oooo0 r11 = r21.Oooo00o(r7);
        if ((r11 instanceof C2856o0Ooo0oo) == false) goto L100;
        C2856o0Ooo0oo r12 = (C2856o0Ooo0oo) r11;
        if (r12.size() < 1) goto L100;
        int r13 = 0;
    L82:
        if (r13 >= r12.size()) goto L8;
        C2861o0Oooo0 r14 = r12.Oooo00O(r13);
        if ((r14 instanceof C2856o0Ooo0oo) == false) goto L98;
        C2856o0Ooo0oo r15 = (C2856o0Ooo0oo) r14;
        if (r15.size() <= 0) goto L99;
        String r16 = r15.Oooo00O(0).OooO0o0();
        int r110 = r15.size();
        if (r110 == 2) goto L96;
        if (r110 == 3) goto L95;
        if (r110 == r9) goto L93;
        float r22 = Float.NaN;
        float r111 = Float.NaN;
    L92:
        float r112 = Float.NaN;
    L97:
        r5.o0000O0O(r16, r111, r112, r22);
        goto L99
    L93:
        float r113 = r15.Oooo0oo(1);
        r112 = OooOooo(r18, r15.Oooo0oo(2));
        r22 = OooOooo(r18, r15.Oooo0oo(3));
    L94:
        r111 = r113;
        goto L97
    L95:
        r113 = r15.Oooo0oo(1);
        r22 = OooOooo(r18, r15.Oooo0oo(2));
        r112 = r22;
        goto L94
    L96:
        r111 = r15.Oooo0oo(1);
        r22 = Float.NaN;
    L99:
        r13 = r13 + 1;
        r9 = 4;
        goto L82
    L98:
        r5.o0000(new Object[]{r14.OooO0o0()});
    L100:
        System.err.println(r19 + " contains should be an array \"" + r11.OooO0o0() + "\"");
        return;
    L102:
        C2861o0Oooo0 r23 = r21.Oooo00o(r7);
        Float r24 = Float.valueOf(0.5f);
        Float r25 = Float.valueOf(0.5f);
        if ((r23 instanceof C2856o0Ooo0oo) == false) goto L109;
        C2856o0Ooo0oo r114 = (C2856o0Ooo0oo) r23;
        if (r114.size() <= 1) goto L109;
        r24 = Float.valueOf(r114.Oooo0oo(0));
        Float r26 = Float.valueOf(r114.Oooo0oo(1));
        if (r114.size() <= 2) goto L210;
        r25 = Float.valueOf(r114.Oooo0oo(2));
    L210:
        r5.o0000Ooo(r26.floatValue());     // Catch: NumberFormatException -> L113
        if (r24.floatValue() == 0.5f) goto L115;
        r5.o000O0Oo(r24.floatValue());     // Catch: NumberFormatException -> L113
    L115:
        if (r25.floatValue() == 0.5f) goto L8;
        r5.o000OO00(r25.floatValue());     // Catch: NumberFormatException -> L113
    L109:
        r26 = Float.valueOf(r23.OooOO0());
        goto L210
    L118:
        C2861o0Oooo0 r27 = r21.Oooo00o(r7);
        if ((r27 instanceof C2856o0Ooo0oo) == false) goto L129;
        C2856o0Ooo0oo r28 = (C2856o0Ooo0oo) r27;
        if (r28.size() <= 1) goto L129;
        float r29 = r28.OoooO0(0);
        float r115 = r28.OoooO0(1);
        if (r28.size() <= 2) goto L128;
        float r30 = r28.OoooO0(2);
        float r31 = ((C2856o0Ooo0oo) r27).OoooO0(3);     // Catch: ArrayIndexOutOfBoundsException -> L127
    L130:
        r5.o000OOoO(Math.round(OooOooo(r18, r29)));
        r5.o000Oo0O(Math.round(OooOooo(r18, r115)));
        r5.o000Oo00(Math.round(OooOooo(r18, r30)));
        r5.o000OOo0(Math.round(OooOooo(r18, r31)));
    L127:
        r31 = 0.0f;
        goto L130
    L128:
        r30 = r29;
        r31 = r115;
    L129:
        r29 = r27.OooOOO();
        r31 = r29;
        r30 = r31;
        r115 = r30;
        goto L130
    L131:
        C2861o0Oooo0 r32 = r21.Oooo00o(r7);
        if ((r32 instanceof C2856o0Ooo0oo) == false) goto L139;
        C2856o0Ooo0oo r33 = (C2856o0Ooo0oo) r32;
        if (r33.size() <= 1) goto L139;
        String r34 = r33.OoooOo0(0);
        String r35 = r33.OoooOo0(1);
        if (r33.size() <= 2) goto L138;
        String r36 = r33.OoooOo0(2);
    L141:
        if (r35.equals("") == true) goto L144;
        r5.o000OoOO(C1510dv.OooO00o.OooO0o0(r35));
    L144:
        if (r34.equals("") == true) goto L147;
        r5.o000OO0O(C1510dv.OooO00o.OooO0o0(r34));
    L147:
        if (r36.equals("") == true) goto L8;
        r5.o0OoO0o(C1510dv.OooO00o.OooO0o0(r36));
        goto L8
    L138:
        r36 = "";
    L139:
        r35 = r32.OooO0o0();
        r34 = "";
        r36 = r34;
        goto L141
    L149:
        String r37 = r21.Oooo00o(r7).OooO0o0();
        r37.hashCode();
        switch(r37.hashCode()) {
            case -1720785339: goto L161;
            case -1383228885: goto L157;
            case 115029: goto L153;
            default: goto L164;
        };
    L164:
        switch(r10) {
            case 0: goto L168;
            case 1: goto L167;
            case 2: goto L166;
            default: goto L165;
        };
    L166:
        r5.o000Oo0o(0);
        goto L8
    L167:
        r5.o000Oo0o(1);
        goto L8
    L168:
        r5.o000Oo0o(3);
        goto L8
    L165:
        r5.o000Oo0o(2);
        goto L8
    L153:
        if (r37.equals("top") == false) goto L164;
        r10 = 2;
        goto L164
    L157:
        if (r37.equals("bottom") == false) goto L164;
        r10 = 1;
        goto L164
    L161:
        if (r37.equals("baseline") == false) goto L164;
        r10 = 0;
        goto L164
    L169:
        C2861o0Oooo0 r38 = r21.Oooo00o(r7);
        Float r39 = Float.valueOf(0.5f);
        Float r40 = Float.valueOf(0.5f);
        if ((r38 instanceof C2856o0Ooo0oo) == false) goto L176;
        C2856o0Ooo0oo r116 = (C2856o0Ooo0oo) r38;
        if (r116.size() <= 1) goto L176;
        r39 = Float.valueOf(r116.Oooo0oo(0));
        Float r41 = Float.valueOf(r116.Oooo0oo(1));
        if (r116.size() <= 2) goto L177;
        r40 = Float.valueOf(r116.Oooo0oo(2));
    L177:
        r5.OoooOoo(r41.floatValue());     // Catch: NumberFormatException -> L113
        if (r39.floatValue() == 0.5f) goto L181;
        r5.o000O00O(r39.floatValue());     // Catch: NumberFormatException -> L113
    L181:
        if (r40.floatValue() == 0.5f) goto L8;
        r5.o000O0oo(r40.floatValue());     // Catch: NumberFormatException -> L113
    L176:
        r41 = Float.valueOf(r38.OooOO0());
        goto L177
    L184:
        C2861o0Oooo0 r42 = r21.Oooo00o(r7);
        if ((r42 instanceof C2856o0Ooo0oo) == false) goto L192;
        C2856o0Ooo0oo r43 = (C2856o0Ooo0oo) r42;
        if (r43.size() <= 1) goto L192;
        String r44 = r43.OoooOo0(0);
        String r45 = r43.OoooOo0(1);
        if (r43.size() <= 2) goto L191;
        String r46 = r43.OoooOo0(2);
    L194:
        if (r45.equals("") == true) goto L197;
        r5.o000O0oO(C1510dv.OooO00o.OooO0o0(r45));
    L197:
        if (r44.equals("") == true) goto L200;
        r5.o000O0(C1510dv.OooO00o.OooO0o0(r44));
    L200:
        if (r46.equals("") == true) goto L8;
        r5.o000O(C1510dv.OooO00o.OooO0o0(r46));
        goto L8
    L191:
        r46 = "";
    L192:
        r45 = r42.OooO0o0();
        r44 = "";
        r46 = r44;
        goto L194
    L202:
        String r47 = r21.Oooo00o(r7).OooO0o0();
        r47.hashCode();
        if (r47.equals("end") == false) goto L205;
        r5.o000O0O0(1);
        goto L8
    L205:
        if (r47.equals("start") == false) goto L206;
        r5.o000O0O0(0);
        goto L8
    L206:
        r5.o000O0O0(2);
        goto L8
    L66:
        OooO00o(r18, r20, r18.OooO0o(r19), r21, r7);
        goto L8
    L13:
        if (r7.equals("wrap") == false) goto L11;
        r8 = 12;
        goto L65
    L17:
        if (r7.equals("vGap") == false) goto L11;
        r8 = 11;
        goto L65
    L21:
        if (r7.equals("type") == false) goto L11;
        r8 = 10;
        goto L65
    L25:
        if (r7.equals("hGap") == false) goto L11;
        r8 = 9;
        goto L65
    L29:
        if (r7.equals("maxElement") == false) goto L11;
        r8 = 8;
        goto L65
    L33:
        if (r7.equals("contains") == false) goto L11;
        r8 = 7;
        goto L65
    L37:
        if (r7.equals("vFlowBias") == false) goto L11;
        r8 = 6;
        goto L65
    L41:
        if (r7.equals("padding") == false) goto L11;
        r8 = 5;
        goto L65
    L45:
        if (r7.equals("vStyle") == false) goto L11;
        r8 = 4;
        goto L65
    L49:
        if (r7.equals("vAlign") == false) goto L11;
        r8 = 3;
        goto L65
    L53:
        if (r7.equals("hFlowBias") == false) goto L11;
        r8 = 2;
        goto L65
    L57:
        if (r7.equals("hStyle") == false) goto L11;
        r8 = 1;
        goto L65
    L61:
        if (r7.equals("hAlign") == false) goto L11;
        r8 = 0;
        goto L65
    L209:
        return;
    L5:
        r4 = false;
        goto L6
    }

    public static void OooOOOo(C1510dv r5, C3240OooO0o0 r6, C2863o0OoooO r7) throws C2866o0OoooOo {
        ArrayList<String> r0 = r7.OooooO0();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L16;
        String r2 = r1.next();
        C2861o0Oooo0 r3 = r7.Oooo00o(r2);
        ArrayList<String> r4 = r6.OooO0O0(r2);
        if (r4 == null) goto L7;
        if ((r3 instanceof C2863o0OoooO) == false) goto L7;
        Iterator<String> r8 = r4.iterator();
    L14:
        if (r8.hasNext() == false) goto L7;
        OooOoo(r5, r6, r8.next(), (C2863o0OoooO) r3);
        goto L14
    }

    public static void OooOOo(int r1, C1510dv r2, C2856o0Ooo0oo r3) throws C2866o0OoooOo {
        C2861o0Oooo0 r4 = r3.Oooo00O(1);
        if ((r4 instanceof C2863o0OoooO) == true) goto L5;
        return;
    L5:
        C2863o0OoooO r5 = (C2863o0OoooO) r4;
        String r0 = r5.Ooooo00("id");
        if (r0 != null) goto L8;
        return;
    L8:
        OooOOoo(r1, r2, r0, r5);
    }

    public static void OooOOo0(String r10, C1510dv r11, String r12, C3240OooO0o0 r13, C2863o0OoooO r14) throws C2866o0OoooOo {
        C4700ooo0O0oo r15 = r11.OooOOO0(r12, r10);
        Iterator<String> r2 = r14.OooooO0().iterator();
    L4:
        if (r2.hasNext() == false) goto L122;
        String r3 = r2.next();
        r3.hashCode();
        byte r7 = -1;
        switch(r3.hashCode()) {
            case -1439500848: goto L53;
            case -806339567: goto L49;
            case -567445985: goto L45;
            case 3169614: goto L41;
            case 3506649: goto L37;
            case 3586688: goto L33;
            case 97513095: goto L29;
            case 109497044: goto L25;
            case 109638249: goto L21;
            case 144441793: goto L17;
            case 949721053: goto L13;
            case 2033353925: goto L9;
            default: goto L57;
        };
    L9:
        if (r3.equals("columnWeights") == false) goto L57;
        r7 = 11;
        goto L57
    L13:
        if (r3.equals("columns") == false) goto L57;
        r7 = 10;
        goto L57
    L17:
        if (r3.equals("rowWeights") == false) goto L57;
        r7 = 9;
        goto L57
    L21:
        if (r3.equals("spans") == false) goto L57;
        r7 = 8;
        goto L57
    L25:
        if (r3.equals("skips") == false) goto L57;
        r7 = 7;
        goto L57
    L29:
        if (r3.equals("flags") == false) goto L57;
        r7 = 6;
        goto L57
    L33:
        if (r3.equals("vGap") == false) goto L57;
        r7 = 5;
        goto L57
    L37:
        if (r3.equals("rows") == false) goto L57;
        r7 = 4;
        goto L57
    L41:
        if (r3.equals("hGap") == false) goto L57;
        r7 = 3;
        goto L57
    L45:
        if (r3.equals("contains") == false) goto L57;
        r7 = 2;
        goto L57
    L49:
        if (r3.equals("padding") == false) goto L57;
        r7 = 1;
        goto L57
    L53:
        if (r3.equals("orientation") == false) goto L57;
        r7 = 0;
    L57:
        switch(r7) {
            case 0: goto L121;
            case 1: goto L108;
            case 2: goto L102;
            case 3: goto L101;
            case 4: goto L98;
            case 5: goto L97;
            case 6: goto L82;
            case 7: goto L77;
            case 8: goto L72;
            case 9: goto L67;
            case 10: goto L64;
            case 11: goto L59;
            default: goto L58;
        };
    L59:
        String r4 = r14.Oooo00o(r3).OooO0o0();
        if (r4 == null) goto L4;
        if (r4.contains(",") == false) goto L4;
        r15.o0000oO0(r4);
        goto L4
    L64:
        int r5 = r14.Oooo00o(r3).OooOOO();
        if (r5 <= 0) goto L4;
        r15.o0000oOO(r5);
        goto L4
    L67:
        String r6 = r14.Oooo00o(r3).OooO0o0();
        if (r6 == null) goto L4;
        if (r6.contains(",") == false) goto L4;
        r15.o000O0O(r6);
        goto L4
    L72:
        String r8 = r14.Oooo00o(r3).OooO0o0();
        if (r8 == null) goto L4;
        if (r8.contains(":") == false) goto L4;
        r15.o000O00O(r8);
        goto L4
    L77:
        String r9 = r14.Oooo00o(r3).OooO0o0();
        if (r9 == null) goto L4;
        if (r9.contains(":") == false) goto L4;
        r15.o000O00(r9);
        goto L4
    L82:
        String r16 = "";
        C2861o0Oooo0 r17 = r14.Oooo00o(r3);     // Catch: Exception -> L86
        if ((r17 instanceof C2860o0Oooo) == false) goto L88;
        int r18 = r17.OooOOO();     // Catch: Exception -> L86
    L92:
        if (r16 == null) goto L96;
        if (r16.isEmpty() == true) goto L96;
        r15.o0000oo0(r16);
    L96:
        r15.o0000oOo(r18);
        goto L4
    L88:
        r16 = r17.OooO0o0();     // Catch: Exception -> L86
    L91:
        r18 = 0;
    L86:
        e = move-exception;
        System.err.println("Error parsing grid flags " + e);
        goto L91
    L97:
        r15.o000O0(OooOooo(r11, r14.Oooo00o(r3).OooOO0()));
        goto L4
    L98:
        int r19 = r14.Oooo00o(r3).OooOOO();
        if (r19 <= 0) goto L4;
        r15.o000Oo0(r19);
        goto L4
    L101:
        r15.o0000ooO(OooOooo(r11, r14.Oooo00o(r3).OooOO0()));
        goto L4
    L102:
        C2856o0Ooo0oo r20 = r14.Oooo0o0(r3);
        if (r20 == null) goto L4;
        int r21 = 0;
    L106:
        if (r21 >= r20.size()) goto L4;
        r15.o0000(new Object[]{r11.OooO0o(r20.Oooo00O(r21).OooO0o0())});
        r21 = r21 + 1;
        goto L106
    L108:
        C2861o0Oooo0 r22 = r14.Oooo00o(r3);
        if ((r22 instanceof C2856o0Ooo0oo) == false) goto L119;
        C2856o0Ooo0oo r23 = (C2856o0Ooo0oo) r22;
        if (r23.size() <= 1) goto L119;
        float r24 = r23.OoooO0(0);
        float r25 = r23.OoooO0(1);
        if (r23.size() <= 2) goto L118;
        float r26 = r23.OoooO0(2);
        float r27 = ((C2856o0Ooo0oo) r22).OoooO0(3);     // Catch: ArrayIndexOutOfBoundsException -> L117
    L120:
        r15.o000O0o(Math.round(OooOooo(r11, r24)));
        r15.o000Ooo(Math.round(OooOooo(r11, r25)));
        r15.o000OoO(Math.round(OooOooo(r11, r26)));
        r15.o000O000(Math.round(OooOooo(r11, r27)));
    L117:
        r27 = 0.0f;
        goto L120
    L118:
        r26 = r24;
        r27 = r25;
    L119:
        r24 = r22.OooOOO();
        r27 = r24;
        r26 = r27;
        r25 = r26;
        goto L120
    L121:
        r15.o000(r14.Oooo00o(r3).OooOOO());
        goto L4
    L58:
        OooO00o(r11, r13, r11.OooO0o(r12), r14, r3);
        goto L4
    }

    public static void OooOOoo(int r17, C1510dv r18, String r19, C2863o0OoooO r20) throws C2866o0OoooOo {
        ArrayList<String> r2 = r20.OooooO0();
        if (r2 != null) goto L5;
        return;
    L5:
        C3350oO0OooOo r3 = r18.OooO0o(r19);
        if (r17 != 0) goto L8;
        r18.OooOo(r19);
    L10:
        if (r18.OooOoOO() == false) goto L14;
        if (r17 == 0) goto L14;
        boolean r4 = false;
    L15:
        C4396oo0oooo0 r5 = (C4396oo0oooo0) r3.OooO0OO();
        Iterator<String> r6 = r2.iterator();
        float r7 = 0.0f;
        boolean r8 = false;
    L16:
        boolean r9 = true;
    L18:
        if (r6.hasNext() == false) goto L81;
        String r10 = r6.next();
        r10.hashCode();
        switch(r10.hashCode()) {
            case -678927291: goto L39;
            case 100571: goto L35;
            case 3317767: goto L31;
            case 108511772: goto L27;
            case 109757538: goto L23;
            default: goto L21;
        };
    L21:
        byte r11 = -1;
    L42:
        switch(r11) {
            case 0: goto L49;
            case 1: goto L48;
            case 2: goto L47;
            case 3: goto L45;
            case 4: goto L44;
            default: goto L18;
        };
    L47:
        r7 = OooOooo(r18, r20.Oooo(r10));
        goto L16
    L44:
        r7 = OooOooo(r18, r20.Oooo(r10));
        r9 = r4;
        goto L18
    L45:
        r7 = OooOooo(r18, r20.Oooo(r10));
    L46:
        r9 = false;
        goto L18
    L48:
        r7 = OooOooo(r18, r20.Oooo(r10));
        r9 = !r4;
        goto L18
    L49:
        C2856o0Ooo0oo r12 = r20.Oooo0o0(r10);
        if (r12 == null) goto L51;
        if (r12.size() <= 1) goto L76;
        String r13 = r12.OoooOo0(0);
        float r14 = r12.Oooo0oo(1);
        r13.hashCode();
        switch(r13.hashCode()) {
            case 100571: goto L71;
            case 3317767: goto L67;
            case 108511772: goto L63;
            case 109757538: goto L59;
            default: goto L57;
        };
    L57:
        byte r15 = -1;
    L74:
        switch(r15) {
            case 0: goto L80;
            case 1: goto L79;
            case 2: goto L78;
            case 3: goto L77;
            default: goto L75;
        };
    L79:
        r7 = r14;
    L52:
        r8 = true;
    L75:
        r7 = r14;
        goto L76
    L77:
        r9 = r4;
        goto L75
    L80:
        r9 = !r4;
        goto L75
    L78:
        r7 = r14;
        r8 = true;
        goto L46
    L59:
        if (r13.equals("start") == false) goto L57;
        r15 = 3;
        goto L74
    L63:
        if (r13.equals("right") == false) goto L57;
        r15 = 2;
        goto L74
    L67:
        if (r13.equals("left") == false) goto L57;
        r15 = 1;
        goto L74
    L71:
        if (r13.equals("end") == false) goto L57;
        r15 = 0;
    L76:
        r8 = true;
        goto L18
    L51:
        r7 = r20.Oooo(r10);
        goto L52
    L23:
        if (r10.equals("start") == false) goto L21;
        r11 = 4;
        goto L42
    L27:
        if (r10.equals("right") == false) goto L21;
        r11 = 3;
        goto L42
    L31:
        if (r10.equals("left") == false) goto L21;
        r11 = 2;
        goto L42
    L35:
        if (r10.equals("end") == false) goto L21;
        r11 = 1;
        goto L42
    L39:
        if (r10.equals("percent") == false) goto L21;
        r11 = 0;
        goto L42
    L81:
        if (r8 == false) goto L85;
        if (r9 == false) goto L84;
        r5.OooO0oO(r7);
        return;
    L84:
        r5.OooO0oO(1.0f - r7);
        return;
    L85:
        Float r0 = Float.valueOf(r7);
        if (r9 == false) goto L88;
        r5.OooO(r0);
        return;
    L88:
        r5.OooO0o0(r0);
        return;
    L14:
        r4 = true;
        goto L15
    L8:
        r18.Oooo0oo(r19);
        goto L10
    }

    public static void OooOo(C2861o0Oooo0 r12, C3350oO0OooOo r13) throws C2866o0OoooOo {
        if ((r12 instanceof C2863o0OoooO) == true) goto L5;
        return;
    L5:
        C2863o0OoooO r14 = (C2863o0OoooO) r12;
        C1734hC r0 = new C1734hC();
        ArrayList<String> r1 = r14.OooooO0();
        if (r1 != null) goto L8;
        return;
    L8:
        Iterator<String> r2 = r1.iterator();
    L10:
        if (r2.hasNext() == false) goto L54;
        String r3 = r2.next();
        r3.hashCode();
        switch(r3.hashCode()) {
            case -1897525331: goto L31;
            case -1310311125: goto L27;
            case -1285003983: goto L23;
            case -791482387: goto L19;
            case -236944793: goto L15;
            default: goto L13;
        };
    L13:
        byte r4 = -1;
    L34:
        switch(r4) {
            case 0: goto L53;
            case 1: goto L52;
            case 2: goto L42;
            case 3: goto L38;
            case 4: goto L36;
            default: goto L10;
        };
    L36:
        int r5 = InterfaceC1967kC.InterfaceC1969OooO0o0.OooOo0;
    L37:
        r0.OooO0OO(r5, r14.OoooOoO(r3));
        goto L10
    L38:
        String r6 = r14.OoooOoO(r3);
        int r7 = OooO0O0(r6, new String[]{"none", "startVertical", "startHorizontal", "flip", "below", "above"});
        if (r7 == (-1)) goto L40;
        r0.OooO0O0(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOo0o, r7);
        goto L10
    L40:
        System.err.println(r14.OooOOOO() + " pathArc = '" + r6 + "'");
        goto L10
    L42:
        C2861o0Oooo0 r8 = r14.Oooo00o(r3);
        if ((r8 instanceof C2856o0Ooo0oo) == true) goto L44;
        r0.OooO0O0(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOoO, r14.OoooO0O(r3));
        goto L10
    L44:
        C2856o0Ooo0oo r9 = (C2856o0Ooo0oo) r8;
        int r10 = r9.size();
        if (r10 <= 0) goto L10;
        r0.OooO0O0(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOoO, r9.OoooO0(0));
        if (r10 <= 1) goto L10;
        r0.OooO0OO(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOoOO, r9.OoooOo0(1));
        if (r10 <= 2) goto L10;
        r0.OooO00o(InterfaceC1967kC.InterfaceC1969OooO0o0.OooOOo, r9.Oooo0oo(2));
        goto L10
    L52:
        r5 = InterfaceC1967kC.InterfaceC1969OooO0o0.OooOOoo;
        goto L37
    L53:
        r0.OooO00o(600, r14.Oooo(r3));
        goto L10
    L15:
        if (r3.equals("relativeTo") == false) goto L13;
        r4 = 4;
        goto L34
    L19:
        if (r3.equals("pathArc") == false) goto L13;
        r4 = 3;
        goto L34
    L23:
        if (r3.equals("quantize") == false) goto L13;
        r4 = 2;
        goto L34
    L27:
        if (r3.equals("easing") == false) goto L13;
        r4 = 1;
        goto L34
    L31:
        if (r3.equals("stagger") == false) goto L13;
        r4 = 0;
        goto L34
    L54:
        r13.ooOO = r0;
    }

    public static void OooOo0(C1510dv r7, C3240OooO0o0 r8, C2856o0Ooo0oo r9) throws C2866o0OoooOo {
        int r1 = 0;
    L4:
        if (r1 >= r9.size()) goto L35;
        C2861o0Oooo0 r2 = r9.Oooo00O(r1);
        if ((r2 instanceof C2856o0Ooo0oo) == false) goto L34;
        C2856o0Ooo0oo r3 = (C2856o0Ooo0oo) r2;
        if (r3.size() <= 1) goto L34;
        String r4 = r3.OoooOo0(0);
        r4.hashCode();
        byte r6 = -1;
        switch(r4.hashCode()) {
            case -1785507558: goto L25;
            case -1252464839: goto L21;
            case -851656725: goto L17;
            case 965681512: goto L13;
            default: goto L28;
        };
    L28:
        switch(r6) {
            case 0: goto L33;
            case 1: goto L32;
            case 2: goto L31;
            case 3: goto L30;
            default: goto L34;
        };
    L30:
        OooOOo(0, r7, r3);
        goto L34
    L31:
        OooO0o(1, r7, r8, r3);
        goto L34
    L32:
        OooO0o(0, r7, r8, r3);
        goto L34
    L33:
        OooOOo(1, r7, r3);
        goto L34
    L13:
        if (r4.equals("hGuideline") == false) goto L28;
        r6 = 3;
        goto L28
    L17:
        if (r4.equals("vChain") == false) goto L28;
        r6 = 2;
        goto L28
    L21:
        if (r4.equals("hChain") == false) goto L28;
        r6 = 1;
        goto L28
    L25:
        if (r4.equals("vGuideline") == false) goto L28;
        r6 = 0;
    L34:
        r1 = r1 + 1;
        goto L4
    }

    public static void OooOo00(InterfaceC3323oO0Oo0 r1, C2863o0OoooO r2) {
        String r3 = r2.Ooooo00("export");
        if (r3 == null) goto L6;
        r1.OooO0o(r3);
        return;
    }

    public static void OooOo0O(String r1, C1510dv r2, C3240OooO0o0 r3) throws C2866o0OoooOo {
        OooOooO(C2865o0OoooOO.OooO0Oo(r1), r2, r3);     // Catch: C2866o0OoooOo -> L4
        return;
    L4:
        e = move-exception;
        System.err.println("Error parsing JSON " + e);
    }

    public static void OooOo0o(String r10, C1665gB r11, int r12) {
        C2863o0OoooO r13 = C2865o0OoooOO.OooO0Oo(r10);     // Catch: C2866o0OoooOo -> L18
        ArrayList<String> r0 = r13.OooooO0();     // Catch: C2866o0OoooOo -> L18
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();     // Catch: C2866o0OoooOo -> L18
    L6:
        if (r1.hasNext() == false) goto L46;
        String r2 = r1.next();     // Catch: C2866o0OoooOo -> L18
        C2861o0Oooo0 r3 = r13.Oooo00o(r2);     // Catch: C2866o0OoooOo -> L18
        if ((r3 instanceof C2863o0OoooO) == false) goto L6;
        C2863o0OoooO r4 = ((C2863o0OoooO) r3).o000oOoO("custom");     // Catch: C2866o0OoooOo -> L18
        if (r4 == null) goto L6;
        Iterator<String> r5 = r4.OooooO0().iterator();     // Catch: C2866o0OoooOo -> L18
    L14:
        if (r5.hasNext() == false) goto L6;
        String r6 = r5.next();     // Catch: C2866o0OoooOo -> L18
        C2861o0Oooo0 r7 = r4.Oooo00o(r6);     // Catch: C2866o0OoooOo -> L18
        if ((r7 instanceof C2860o0Oooo) == true) goto L17;
        if ((r7 instanceof C2868o0Ooooo0) == false) goto L14;
        long r8 = OooO0oo(r7.OooO0o0());     // Catch: C2866o0OoooOo -> L18
        if (r8 == (-1)) goto L14;
        r11.OooOOO(r12, r2, r6, (int) r8);     // Catch: C2866o0OoooOo -> L18
        goto L14
    L17:
        r11.OooOOOO(r12, r2, r6, r7.OooOO0());     // Catch: C2866o0OoooOo -> L18
        goto L14
    L46:
        return;
    L18:
        e = move-exception;
        System.err.println("Error parsing JSON " + e);
    }

    public static void OooOoO(InterfaceC3323oO0Oo0 r3, C2863o0OoooO r4) throws C2866o0OoooOo {
        ArrayList<String> r0 = r4.OooooO0();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        String r2 = r1.next();
        r3.OooO0OO(r2, r4.OoooOO0(r2).OooOoo());
        goto L7
    }

    public static void OooOoO0(InterfaceC3323oO0Oo0 r7, String r8) {
        C2863o0OoooO r9 = C2865o0OoooOO.OooO0Oo(r8);     // Catch: C2866o0OoooOo -> L20
        ArrayList<String> r0 = r9.OooooO0();     // Catch: C2866o0OoooOo -> L20
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();     // Catch: C2866o0OoooOo -> L20
    L6:
        if (r1.hasNext() == false) goto L55;
        String r2 = r1.next();     // Catch: C2866o0OoooOo -> L20
        C2861o0Oooo0 r3 = r9.Oooo00o(r2);     // Catch: C2866o0OoooOo -> L20
        if ((r3 instanceof C2863o0OoooO) == false) goto L6;
        C2863o0OoooO r4 = (C2863o0OoooO) r3;     // Catch: C2866o0OoooOo -> L20
        int r5 = r2.hashCode();     // Catch: C2866o0OoooOo -> L20
        if (r5 == (-2137403731)) goto L26;
        if (r5 == (-241441378)) goto L23;
        if (r5 == 1101852654) goto L18;
    L28:
        byte r6 = -1;
    L29:
        if (r6 != 0) goto L30;
        OooOO0(r7, r4);     // Catch: C2866o0OoooOo -> L20
        goto L6
    L30:
        if (r6 != 1) goto L31;
        OooOoO(r7, r4);     // Catch: C2866o0OoooOo -> L20
        goto L6
    L31:
        if (r6 != 2) goto L6;
        OooOo00(r7, r4);     // Catch: C2866o0OoooOo -> L20
        goto L6
    L18:
        if (r2.equals("ConstraintSets") == false) goto L28;
        r6 = 0;
        goto L29
    L23:
        if (r2.equals("Transitions") == false) goto L28;
        r6 = 1;
        goto L29
    L26:
        if (r2.equals("Header") == false) goto L28;
        r6 = 2;
        goto L29
    L55:
        return;
    L20:
        e = move-exception;
        System.err.println("Error parsing JSON " + e);
    }

    public static void OooOoOO(C1510dv r9, C3240OooO0o0 r10, C2863o0OoooO r11) throws C2866o0OoooOo {
        ArrayList<String> r0 = r11.OooooO0();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L33;
        String r3 = r1.next();
        C2861o0Oooo0 r2 = r11.Oooo00o(r3);
        if ((r2 instanceof C2860o0Oooo) == true) goto L10;
        if ((r2 instanceof C2863o0OoooO) == false) goto L7;
        C2863o0OoooO r4 = (C2863o0OoooO) r2;
        if (r4.Ooooo0o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO) == false) goto L19;
        if (r4.Ooooo0o("to") == false) goto L19;
        r10.OooO0Oo(r3, r10.OooO00o(r4.Oooo00o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)), r10.OooO00o(r4.Oooo00o("to")), 1.0f, r4.Ooooo00("prefix"), r4.Ooooo00("postfix"));
    L19:
        if (r4.Ooooo0o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO) == false) goto L24;
        if (r4.Ooooo0o("step") == false) goto L24;
        r10.OooO0OO(r3, r10.OooO00o(r4.Oooo00o(InterfaceC1967kC.InterfaceC1971OooO0oo.OooO0OO)), r10.OooO00o(r4.Oooo00o("step")));
    L24:
        if (r4.Ooooo0o("ids") == true) goto L25;
        if (r4.Ooooo0o("tag") == false) goto L7;
        r10.OooO0o(r3, r9.OooOOOo(r4.OoooOoO("tag")));
        goto L7
    L25:
        C2856o0Ooo0oo r5 = r4.Oooo0O0("ids");
        ArrayList<String> r6 = new ArrayList();
        int r7 = 0;
    L27:
        if (r7 >= r5.size()) goto L29;
        r6.add(r5.OoooOo0(r7));
        r7 = r7 + 1;
        goto L27
    L29:
        r10.OooO0o(r3, r6);
        goto L7
    L10:
        r10.OooO0o0(r3, r2.OooOOO());
        goto L7
    }

    public static void OooOoo(C1510dv r0, C3240OooO0o0 r1, String r2, C2863o0OoooO r3) throws C2866o0OoooOo {
        OooOoo0(r0, r1, r0.OooO0o(r2), r3);
    }

    public static void OooOoo0(C1510dv r2, C3240OooO0o0 r3, C3350oO0OooOo r4, C2863o0OoooO r5) throws C2866o0OoooOo {
        if (r4.OoooOo0() != null) goto L6;
        r4.oo0o0Oo(C3524oOO0oO0.OooOO0());
    L6:
        if (r4.Oooo00O() != null) goto L8;
        r4.o00oO0O(C3524oOO0oO0.OooOO0());
    L8:
        ArrayList<String> r0 = r5.OooooO0();
        if (r0 != null) goto L11;
        return;
    L11:
        Iterator<String> r1 = r0.iterator();
    L13:
        if (r1.hasNext() == false) goto L15;
        OooO00o(r2, r3, r4, r5, r1.next());
        goto L13
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.OooOo00})
    public static void OooOooO(@InterfaceC1485da C2863o0OoooO r9, @InterfaceC1485da C1510dv r10, @InterfaceC1485da C3240OooO0o0 r11) throws C2866o0OoooOo {
        ArrayList<String> r0 = r9.OooooO0();
        if (r0 != null) goto L5;
        return;
    L5:
        Iterator<String> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L91;
        String r2 = r1.next();
        C2861o0Oooo0 r3 = r9.Oooo00o(r2);
        r2.hashCode();
        byte r4 = 2;
        switch(r2.hashCode()) {
            case -1824489883: goto L20;
            case 1875016085: goto L16;
            case 1921490263: goto L12;
            default: goto L10;
        };
    L10:
        byte r5 = -1;
    L23:
        switch(r5) {
            case 0: goto L89;
            case 1: goto L86;
            case 2: goto L83;
            default: goto L25;
        };
    L83:
        if ((r3 instanceof C2863o0OoooO) == false) goto L7;
        OooOoOO(r10, r11, (C2863o0OoooO) r3);
        goto L7
    L86:
        if ((r3 instanceof C2863o0OoooO) == false) goto L7;
        OooOOOo(r10, r11, (C2863o0OoooO) r3);
        goto L7
    L89:
        if ((r3 instanceof C2856o0Ooo0oo) == false) goto L7;
        OooOo0(r10, r11, (C2856o0Ooo0oo) r3);
        goto L7
    L25:
        if ((r3 instanceof C2863o0OoooO) == true) goto L26;
        if ((r3 instanceof C2860o0Oooo) == false) goto L7;
        r11.OooO0o0(r2, r3.OooOOO());
        goto L7
    L26:
        C2863o0OoooO r6 = (C2863o0OoooO) r3;
        String r7 = OooO0OO(r6);
        if (r7 != null) goto L29;
        OooOoo(r10, r11, r2, r6);
        goto L7
    L29:
        switch(r7.hashCode()) {
            case -1785507558: goto L67;
            case -1354837162: goto L63;
            case -1252464839: goto L60;
            case -851656725: goto L56;
            case -333143113: goto L52;
            case 113114: goto L48;
            case 3181382: goto L44;
            case 98238902: goto L40;
            case 111168196: goto L36;
            case 965681512: goto L32;
            default: goto L30;
        };
    L30:
        r4 = -1;
    L70:
        switch(r4) {
            case 0: goto L77;
            case 1: goto L76;
            case 2: goto L75;
            case 3: goto L75;
            case 4: goto L74;
            case 5: goto L76;
            case 6: goto L76;
            case 7: goto L73;
            case 8: goto L73;
            case 9: goto L72;
            default: goto L7;
        };
    L72:
        OooOOoo(0, r10, r2, r6);
        goto L7
    L73:
        OooOOOO(r7, r10, r2, r11, r6);
        goto L7
    L74:
        OooO0o0(r10, r2, r6);
        goto L7
    L75:
        OooO0oO(r7, r10, r2, r11, r6);
        goto L7
    L76:
        OooOOo0(r7, r10, r2, r11, r6);
        goto L7
    L77:
        OooOOoo(1, r10, r2, r6);
        goto L7
    L32:
        if (r7.equals("hGuideline") == false) goto L30;
        r4 = 9;
        goto L70
    L36:
        if (r7.equals("vFlow") == false) goto L30;
        r4 = 8;
        goto L70
    L40:
        if (r7.equals("hFlow") == false) goto L30;
        r4 = 7;
        goto L70
    L44:
        if (r7.equals("grid") == false) goto L30;
        r4 = 6;
        goto L70
    L48:
        if (r7.equals("row") == false) goto L30;
        r4 = 5;
        goto L70
    L52:
        if (r7.equals("barrier") == false) goto L30;
        r4 = 4;
        goto L70
    L56:
        if (r7.equals("vChain") == false) goto L30;
        r4 = 3;
        goto L70
    L60:
        if (r7.equals("hChain") == true) goto L70;
    L63:
        if (r7.equals("column") == false) goto L30;
        r4 = 1;
        goto L70
    L67:
        if (r7.equals("vGuideline") == false) goto L30;
        r4 = 0;
        goto L70
    L12:
        if (r2.equals("Variables") == false) goto L10;
        r5 = 2;
        goto L23
    L16:
        if (r2.equals("Generate") == false) goto L10;
        r5 = 1;
        goto L23
    L20:
        if (r2.equals("Helpers") == false) goto L10;
        r5 = 0;
        goto L23
    }

    public static float OooOooo(C1510dv r0, float r1) {
        return r0.OooOO0O().OooO00o(r1);
    }
}
