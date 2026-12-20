package com.ninja.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ninja.engine.oo000oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C4067oo000oO0 extends JH {
    public static final int o00 = 1;
    public static final int o000ooo = 1;
    public static final int o000ooo0 = 0;
    public static final int o000oooO = 2;
    public static final int o000oooo = 0;
    public static final int o00O00 = 3;
    public static final int o00O000 = 1;
    public static final int o00O0000 = 2;
    public static final int o00O000o = 2;
    public static final int o00oOoo = 0;
    public static final int o0O0ooO = 3;
    public int o000Ooo0;
    public int o000OooO;
    public int o000Oooo;
    public int o000o00;
    public int o000o000;
    public int o000o00O;
    public float o000o00o;
    public float o000o0O;
    public float o000o0O0;
    public float o000o0OO;
    public float o000o0Oo;
    public int o000o0o;
    public int o000o0o0;
    public int o000o0oO;
    public int o000o0oo;
    public int o000oOoo;
    public C3243oO00oOO0[] o000oo;
    public int o000oo0;
    public int o000oo00;
    public ArrayList<OooO00o> o000oo0O;
    public C3243oO00oOO0[] o000oo0o;
    public C3243oO00oOO0[] o000ooO;
    public int[] o000ooO0;
    public int o000ooOO;
    public float oooo00o;

    /* JADX INFO: renamed from: com.ninja.engine.oo000oO0$OooO00o */
    public class OooO00o {
        public int OooO;
        public int OooO00o;
        public C3243oO00oOO0 OooO0O0;
        public int OooO0OO;
        public C3801oOo00ooO OooO0Oo;
        public C3801oOo00ooO OooO0o;
        public C3801oOo00ooO OooO0o0;
        public C3801oOo00ooO OooO0oO;
        public int OooO0oo;
        public int OooOO0;
        public int OooOO0O;
        public int OooOO0o;
        public int OooOOO;
        public int OooOOO0;
        public int OooOOOO;
        public int OooOOOo;
        public final /* synthetic */ C4067oo000oO0 OooOOo;
        public int OooOOo0;

        public OooO00o(C4067oo000oO0 r2, int r3, C3801oOo00ooO r4, C3801oOo00ooO r5, C3801oOo00ooO r6, C3801oOo00ooO r7, int r8) {
            this.OooOOo = r2;
            this.OooO0O0 = null;
            this.OooO0OO = 0;
            this.OooO0oo = 0;
            this.OooO = 0;
            this.OooOO0 = 0;
            this.OooOO0O = 0;
            this.OooOO0o = 0;
            this.OooOOO0 = 0;
            this.OooOOO = 0;
            this.OooOOOO = 0;
            this.OooOOOo = 0;
            this.OooOOo0 = 0;
            this.OooO00o = r3;
            this.OooO0Oo = r4;
            this.OooO0o0 = r5;
            this.OooO0o = r6;
            this.OooO0oO = r7;
            this.OooO0oo = r2.o00();
            this.OooO = r2.o0O0ooO();
            this.OooOO0 = r2.o00O0000();
            this.OooOO0O = r2.o000oooo();
            this.OooOOo0 = r8;
        }

        public static /* synthetic */ C3243oO00oOO0 OooO00o(OooO00o r0) {
            return r0.OooO0O0;
        }

        public void OooO(int r1) {
            this.OooOOO = r1;
        }

        public void OooO0O0(C3243oO00oOO0 r7) {
            int r2 = 0;
            if (this.OooO00o != 0) goto L16;
            int r0 = C4067oo000oO0.o00O0OoO(this.OooOOo, r7, this.OooOOo0);
            if (r7.Oooo00o() != C3243oO00oOO0.OooO0O0.OooOo0) goto L7;
            this.OooOOOo++;
            r0 = 0;
        L7:
            int r3 = C4067oo000oO0.o00O0O00(this.OooOOo);
            if (r7.ooOO() == 8) goto L11;
            r2 = r3;
        L11:
            this.OooOO0o += r0 + r2;
            int r1 = C4067oo000oO0.o00O0Ooo(this.OooOOo, r7, this.OooOOo0);
            if (this.OooO0O0 != null) goto L14;
        L15:
            this.OooO0O0 = r7;
            this.OooO0OO = r1;
            this.OooOOO0 = r1;
        L28:
            this.OooOOOO++;
            return;
        L14:
            if (this.OooO0OO >= r1) goto L28;
        L16:
            int r4 = C4067oo000oO0.o00O0OoO(this.OooOOo, r7, this.OooOOo0);
            int r5 = C4067oo000oO0.o00O0Ooo(this.OooOOo, r7, this.OooOOo0);
            if (r7.Ooooooo() != C3243oO00oOO0.OooO0O0.OooOo0) goto L19;
            this.OooOOOo++;
            r5 = 0;
        L19:
            int r6 = C4067oo000oO0.o00O0O0(this.OooOOo);
            if (r7.ooOO() == 8) goto L23;
            r2 = r6;
        L23:
            this.OooOOO0 += r5 + r2;
            if (this.OooO0O0 != null) goto L26;
        L27:
            this.OooO0O0 = r7;
            this.OooO0OO = r4;
            this.OooOO0o = r4;
            goto L28
        L26:
            if (this.OooO0OO >= r4) goto L28;
            goto L27
        }

        public void OooO0OO() {
            this.OooO0OO = 0;
            this.OooO0O0 = null;
            this.OooOO0o = 0;
            this.OooOOO0 = 0;
            this.OooOOO = 0;
            this.OooOOOO = 0;
            this.OooOOOo = 0;
        }

        public void OooO0Oo(boolean r17, int r18, boolean r19) {
            int r1 = this.OooOOOO;
            int r3 = 0;
        L3:
            if (r3 >= r1) goto L11;
            if ((this.OooOOO + r3) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L11;
            C3243oO00oOO0 r4 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r3];
            if (r4 == null) goto L10;
            r4.o0000O0O();
        L10:
            r3 = r3 + 1;
        L11:
            if (r1 != 0) goto L13;
            return;
        L13:
            if (this.OooO0O0 == null) goto L222;
            if (r19 == false) goto L18;
            if (r18 != 0) goto L18;
            boolean r5 = true;
        L19:
            int r6 = 0;
            int r7 = -1;
            int r8 = -1;
        L20:
            if (r6 >= r1) goto L35;
            if (r17 == false) goto L23;
            int r9 = (r1 - 1) - r6;
        L25:
            if ((this.OooOOO + r9) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L35;
            C3243oO00oOO0 r10 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r9];
            if (r10 == null) goto L34;
            if (r10.ooOO() != 0) goto L34;
            if (r7 != (-1)) goto L33;
            r7 = r6;
        L33:
            r8 = r6;
        L34:
            r6 = r6 + 1;
            goto L20
        L23:
            r9 = r6;
        L35:
            C3243oO00oOO0 r11 = null;
            if (this.OooO00o != 0) goto L129;
            C3243oO00oOO0 r12 = this.OooO0O0;
            r12.oooo00o(C4067oo000oO0.o00O0o0(this.OooOOo));
            int r13 = this.OooO;
            if (r18 <= 0) goto L40;
            r13 = r13 + C4067oo000oO0.o00O0O0(this.OooOOo);
        L40:
            r12.OoooO0.OooO00o(this.OooO0o0, r13);
            if (r19 == false) goto L43;
            r12.OoooO.OooO00o(this.OooO0oO, this.OooOO0O);
        L43:
            if (r18 <= 0) goto L46;
            this.OooO0o0.OooO0Oo.OoooO.OooO00o(r12.OoooO0, 0);
        L46:
            if (C4067oo000oO0.o00O0o0O(this.OooOOo) == 3) goto L48;
        L61:
            C3243oO00oOO0 r14 = r12;
        L62:
            int r15 = 0;
        L63:
            if (r15 >= r1) goto L223;
            if (r17 == false) goto L66;
            int r16 = (r1 - 1) - r15;
        L68:
            if ((this.OooOOO + r16) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L224;
            C3243oO00oOO0 r110 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r16];
            if (r110 != null) goto L74;
            r110 = r11;
        L128:
            r15 = r15 + 1;
            r11 = r110;
            goto L63
        L74:
            if (r15 != 0) goto L76;
            r110.OooOO0o(r110.OoooO00, this.OooO0Oo, this.OooO0oo);
        L76:
            if (r16 != 0) goto L99;
            int r20 = C4067oo000oO0.o00O0o0o(this.OooOOo);
            float r111 = C4067oo000oO0.o00O0o(this.OooOOo);
            if (r17 == false) goto L81;
            r111 = 1.0f - r111;
        L81:
            if (this.OooOOO == 0) goto L83;
        L90:
            if (r19 == true) goto L92;
        L97:
            r110.o000O0oo(r20);
            r110.o000O0oO(r111);
            goto L99
        L92:
            if (C4067oo000oO0.o00O0OO0(this.OooOOo) == (-1)) goto L97;
            r20 = C4067oo000oO0.o00O0OO0(this.OooOOo);
            if (r17 == false) goto L96;
            float r112 = C4067oo000oO0.oo0o0O0(this.OooOOo);
        L87:
            float r113 = 1.0f - r112;
        L88:
            r111 = r113;
            goto L97
        L96:
            r113 = C4067oo000oO0.oo0o0O0(this.OooOOo);
            goto L88
        L83:
            if (C4067oo000oO0.o00O0O0O(this.OooOOo) == (-1)) goto L90;
            r20 = C4067oo000oO0.o00O0O0O(this.OooOOo);
            if (r17 == false) goto L89;
            r112 = C4067oo000oO0.o00O0O0o(this.OooOOo);
            goto L87
        L89:
            r113 = C4067oo000oO0.o00O0O0o(this.OooOOo);
        L99:
            if (r15 != (r1 - 1)) goto L101;
            r110.OooOO0o(r110.OoooO0O, this.OooO0o, this.OooOO0);
        L101:
            if (r11 == null) goto L108;
            r110.OoooO00.OooO00o(r11.OoooO0O, C4067oo000oO0.o00O0O00(this.OooOOo));
            if (r15 != r7) goto L105;
            r110.OoooO00.OooOoo0(this.OooO0oo);
        L105:
            r11.OoooO0O.OooO00o(r110.OoooO00, 0);
            if (r15 != (r8 + 1)) goto L108;
            r11.OoooO0O.OooOoo0(this.OooOO0);
        L108:
            if (r110 == r12) goto L128;
            if (C4067oo000oO0.o00O0o0O(this.OooOOo) == 3) goto L112;
        L118:
            int r21 = C4067oo000oO0.o00O0o0O(this.OooOOo);
            if (r21 != 0) goto L121;
            C3801oOo00ooO r22 = r110.OoooO0;
            C3801oOo00ooO r114 = r12.OoooO0;
        L117:
            r22.OooO00o(r114, 0);
            goto L128
        L121:
            if (r21 == 1) goto L126;
            C3801oOo00ooO r23 = r110.OoooO0;
            if (r5 == false) goto L125;
            r23.OooO00o(this.OooO0o0, this.OooO);
            r110.OoooO.OooO00o(this.OooO0oO, this.OooOO0O);
            goto L128
        L125:
            r23.OooO00o(r12.OoooO0, 0);
        L126:
            r22 = r110.OoooO;
            r114 = r12.OoooO;
            goto L117
        L112:
            if (r14.o00ooo() == false) goto L118;
            if (r110 == r14) goto L118;
            if (r110.o00ooo() == false) goto L118;
            r22 = r110.OoooOO0;
            r114 = r14.OoooOO0;
            goto L117
        L224:
            return;
        L66:
            r16 = r15;
            goto L68
        L223:
            return;
        L48:
            if (r12.o00ooo() == true) goto L61;
            int r115 = 0;
        L50:
            if (r115 >= r1) goto L61;
            if (r17 == false) goto L53;
            int r116 = (r1 - 1) - r115;
        L55:
            if ((this.OooOOO + r116) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L61;
            r14 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r116];
            if (r14.o00ooo() == true) goto L62;
            r115 = r115 + 1;
            goto L50
        L53:
            r116 = r115;
            goto L55
        L129:
            C3243oO00oOO0 r24 = this.OooO0O0;
            r24.o000O0oo(C4067oo000oO0.o00O0o0o(this.OooOOo));
            int r25 = this.OooO0oo;
            if (r18 <= 0) goto L132;
            r25 = r25 + C4067oo000oO0.o00O0O00(this.OooOOo);
        L132:
            if (r17 == false) goto L139;
            r24.OoooO0O.OooO00o(this.OooO0o, r25);
            if (r19 == false) goto L136;
            r24.OoooO00.OooO00o(this.OooO0Oo, this.OooOO0);
        L136:
            if (r18 <= 0) goto L144;
            C3801oOo00ooO r26 = this.OooO0o.OooO0Oo.OoooO00;
            C3801oOo00ooO r117 = r24.OoooO0O;
        L138:
            r26.OooO00o(r117, 0);
        L144:
            int r27 = 0;
        L145:
            if (r27 >= r1) goto L225;
            if ((this.OooOOO + r27) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L226;
            C3243oO00oOO0 r118 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r27];
            if (r118 == null) goto L199;
            if (r27 != 0) goto L164;
            r118.OooOO0o(r118.OoooO0, this.OooO0o0, this.OooO);
            int r119 = C4067oo000oO0.o00O0o0(this.OooOOo);
            float r120 = C4067oo000oO0.o00O0OO(this.OooOOo);
            if (this.OooOOO == 0) goto L156;
        L158:
            if (r19 == true) goto L160;
        L162:
            r118.oooo00o(r119);
            r118.o000o00o(r120);
            goto L164
        L160:
            if (C4067oo000oO0.o00O0Oo0(this.OooOOo) == (-1)) goto L162;
            r119 = C4067oo000oO0.o00O0Oo0(this.OooOOo);
            r120 = C4067oo000oO0.oo0oOO0(this.OooOOo);
            goto L162
        L156:
            if (C4067oo000oO0.o00O0OOO(this.OooOOo) == (-1)) goto L158;
            r119 = C4067oo000oO0.o00O0OOO(this.OooOOo);
            r120 = C4067oo000oO0.o00O0OOo(this.OooOOo);
        L164:
            if (r27 != (r1 - 1)) goto L166;
            r118.OooOO0o(r118.OoooO, this.OooO0oO, this.OooOO0O);
        L166:
            if (r11 == null) goto L173;
            r118.OoooO0.OooO00o(r11.OoooO, C4067oo000oO0.o00O0O0(this.OooOOo));
            if (r27 != r7) goto L170;
            r118.OoooO0.OooOoo0(this.OooO);
        L170:
            r11.OoooO.OooO00o(r118.OoooO0, 0);
            if (r27 != (r8 + 1)) goto L173;
            r11.OoooO.OooOoo0(this.OooOO0O);
        L173:
            if (r118 == r24) goto L198;
            int r121 = C4067oo000oO0.o00O0Oo(this.OooOOo);
            if (r17 == false) goto L187;
            if (r121 != 0) goto L178;
        L182:
            C3801oOo00ooO r28 = r118.OoooO0O;
            C3801oOo00ooO r122 = r24.OoooO0O;
        L183:
            r28.OooO00o(r122, 0);
            goto L198
        L178:
            if (r121 == 1) goto L184;
            if (r121 != 2) goto L198;
            r118.OoooO00.OooO00o(r24.OoooO00, 0);
            goto L182
        L184:
            r28 = r118.OoooO00;
            r122 = r24.OoooO00;
            goto L183
        L187:
            if (r121 == 0) goto L197;
            if (r121 == 1) goto L195;
            if (r121 != 2) goto L198;
            C3801oOo00ooO r29 = r118.OoooO00;
            if (r5 == false) goto L194;
            r29.OooO00o(this.OooO0Oo, this.OooO0oo);
            r118.OoooO0O.OooO00o(this.OooO0o, this.OooOO0);
            goto L198
        L194:
            r29.OooO00o(r24.OoooO00, 0);
        L195:
            C3801oOo00ooO r30 = r118.OoooO0O;
            C3801oOo00ooO r123 = r24.OoooO0O;
        L196:
            r30.OooO00o(r123, 0);
            goto L198
        L197:
            r30 = r118.OoooO00;
            r123 = r24.OoooO00;
        L198:
            r11 = r118;
        L199:
            r27 = r27 + 1;
            goto L145
        L226:
            return;
        L225:
            return;
        L139:
            r24.OoooO00.OooO00o(this.OooO0Oo, r25);
            if (r19 == false) goto L142;
            r24.OoooO0O.OooO00o(this.OooO0o, this.OooOO0);
        L142:
            if (r18 <= 0) goto L144;
            r26 = this.OooO0Oo.OooO0Oo.OoooO0O;
            r117 = r24.OoooO00;
        L18:
            r5 = false;
            goto L19
        }

        public int OooO0o() {
            if (this.OooO00o != 0) goto L7;
            return this.OooOO0o - C4067oo000oO0.o00O0O00(this.OooOOo);
        L7:
            return this.OooOO0o;
        }

        public int OooO0o0() {
            if (this.OooO00o != 1) goto L7;
            return this.OooOOO0 - C4067oo000oO0.o00O0O0(this.OooOOo);
        L7:
            return this.OooOOO0;
        }

        public void OooO0oO(int r9) {
            int r0 = this.OooOOOo;
            if (r0 != 0) goto L5;
            return;
        L5:
            int r1 = this.OooOOOO;
            int r10 = r9 / r0;
            int r2 = 0;
        L6:
            if (r2 >= r1) goto L26;
            if ((this.OooOOO + r2) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L26;
            C3243oO00oOO0 r3 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r2];
            if (this.OooO00o != 0) goto L19;
            if (r3 == null) goto L25;
            if (r3.Oooo00o() != C3243oO00oOO0.OooO0O0.OooOo0) goto L25;
            if (r3.OooOo0o != 0) goto L25;
            C4067oo000oO0 r4 = this.OooOOo;
            C3243oO00oOO0.OooO0O0 r5 = C3243oO00oOO0.OooO0O0.OooOOoo;
            C3243oO00oOO0.OooO0O0 r6 = r3.Ooooooo();
            int r7 = r3.OooOooO();
            int r8 = r10;
        L18:
            r4.o00O000(r3, r5, r8, r6, r7);
        L25:
            r2 = r2 + 1;
            goto L6
        L19:
            if (r3 == null) goto L25;
            if (r3.Ooooooo() != C3243oO00oOO0.OooO0O0.OooOo0) goto L25;
            if (r3.OooOo != 0) goto L25;
            r4 = this.OooOOo;
            r5 = r3.Oooo00o();
            r8 = r3.o00O0O();
            r6 = C3243oO00oOO0.OooO0O0.OooOOoo;
            r7 = r10;
        L26:
            OooO0oo();
        }

        public final void OooO0oo() {
            this.OooOO0o = 0;
            this.OooOOO0 = 0;
            this.OooO0O0 = null;
            this.OooO0OO = 0;
            int r1 = this.OooOOOO;
            int r2 = 0;
        L3:
            if (r2 >= r1) goto L26;
            if ((this.OooOOO + r2) >= C4067oo000oO0.o00O0o00(this.OooOOo)) goto L33;
            C3243oO00oOO0 r3 = C4067oo000oO0.o00oOOo(this.OooOOo)[this.OooOOO + r2];
            if (this.OooO00o != 0) goto L17;
            int r4 = r3.o00O0O();
            int r6 = C4067oo000oO0.o00O0O00(this.OooOOo);
            if (r3.ooOO() != 8) goto L12;
            r6 = 0;
        L12:
            this.OooOO0o += r4 + r6;
            int r5 = C4067oo000oO0.o00O0Ooo(this.OooOOo, r3, this.OooOOo0);
            if (this.OooO0O0 != null) goto L15;
        L16:
            this.OooO0O0 = r3;
            this.OooO0OO = r5;
            this.OooOOO0 = r5;
        L25:
            r2 = r2 + 1;
            goto L3
        L15:
            if (this.OooO0OO >= r5) goto L25;
        L17:
            int r7 = C4067oo000oO0.o00O0OoO(this.OooOOo, r3, this.OooOOo0);
            int r8 = C4067oo000oO0.o00O0Ooo(this.OooOOo, r3, this.OooOOo0);
            int r9 = C4067oo000oO0.o00O0O0(this.OooOOo);
            if (r3.ooOO() != 8) goto L20;
            r9 = 0;
        L20:
            this.OooOOO0 += r8 + r9;
            if (this.OooO0O0 != null) goto L23;
        L24:
            this.OooO0O0 = r3;
            this.OooO0OO = r7;
            this.OooOO0o = r7;
            goto L25
        L23:
            if (this.OooO0OO >= r7) goto L25;
        L33:
            return;
        }

        public void OooOO0(int r1, C3801oOo00ooO r2, C3801oOo00ooO r3, C3801oOo00ooO r4, C3801oOo00ooO r5, int r6, int r7, int r8, int r9, int r10) {
            this.OooO00o = r1;
            this.OooO0Oo = r2;
            this.OooO0o0 = r3;
            this.OooO0o = r4;
            this.OooO0oO = r5;
            this.OooO0oo = r6;
            this.OooO = r7;
            this.OooOO0 = r8;
            this.OooOO0O = r9;
            this.OooOOo0 = r10;
        }
    }

    public C4067oo000oO0() {
        this.o000Ooo0 = -1;
        this.o000OooO = -1;
        this.o000Oooo = -1;
        this.o000o000 = -1;
        this.o000o00 = -1;
        this.o000o00O = -1;
        this.o000o00o = 0.5f;
        this.oooo00o = 0.5f;
        this.o000o0O0 = 0.5f;
        this.o000o0O = 0.5f;
        this.o000o0OO = 0.5f;
        this.o000o0Oo = 0.5f;
        this.o000o0o0 = 0;
        this.o000o0o = 0;
        this.o000o0oO = 2;
        this.o000o0oo = 2;
        this.o000oOoo = 0;
        this.o000oo00 = -1;
        this.o000oo0 = 0;
        this.o000oo0O = new ArrayList();
        this.o000oo0o = null;
        this.o000oo = null;
        this.o000ooO0 = null;
        this.o000ooOO = 0;
    }

    public static /* synthetic */ int o00O0O0(C4067oo000oO0 r0) {
        return r0.o000o0o;
    }

    public static /* synthetic */ int o00O0O00(C4067oo000oO0 r0) {
        return r0.o000o0o0;
    }

    public static /* synthetic */ int o00O0O0O(C4067oo000oO0 r0) {
        return r0.o000Oooo;
    }

    public static /* synthetic */ float o00O0O0o(C4067oo000oO0 r0) {
        return r0.o000o0O0;
    }

    public static /* synthetic */ float o00O0OO(C4067oo000oO0 r0) {
        return r0.oooo00o;
    }

    public static /* synthetic */ int o00O0OO0(C4067oo000oO0 r0) {
        return r0.o000o00;
    }

    public static /* synthetic */ int o00O0OOO(C4067oo000oO0 r0) {
        return r0.o000o000;
    }

    public static /* synthetic */ float o00O0OOo(C4067oo000oO0 r0) {
        return r0.o000o0O;
    }

    public static /* synthetic */ int o00O0Oo(C4067oo000oO0 r0) {
        return r0.o000o0oO;
    }

    public static /* synthetic */ int o00O0Oo0(C4067oo000oO0 r0) {
        return r0.o000o00O;
    }

    public static /* synthetic */ int o00O0OoO(C4067oo000oO0 r0, C3243oO00oOO0 r1, int r2) {
        return r0.o00O0oo0(r1, r2);
    }

    public static /* synthetic */ int o00O0Ooo(C4067oo000oO0 r0, C3243oO00oOO0 r1, int r2) {
        return r0.o00O0oOo(r1, r2);
    }

    public static /* synthetic */ float o00O0o(C4067oo000oO0 r0) {
        return r0.o000o00o;
    }

    public static /* synthetic */ int o00O0o0(C4067oo000oO0 r0) {
        return r0.o000OooO;
    }

    public static /* synthetic */ int o00O0o00(C4067oo000oO0 r0) {
        return r0.o000ooOO;
    }

    public static /* synthetic */ int o00O0o0O(C4067oo000oO0 r0) {
        return r0.o000o0oo;
    }

    public static /* synthetic */ int o00O0o0o(C4067oo000oO0 r0) {
        return r0.o000Ooo0;
    }

    public static /* synthetic */ C3243oO00oOO0[] o00oOOo(C4067oo000oO0 r0) {
        return r0.o000ooO;
    }

    public static /* synthetic */ float oo0o0O0(C4067oo000oO0 r0) {
        return r0.o000o0OO;
    }

    public static /* synthetic */ float oo0oOO0(C4067oo000oO0 r0) {
        return r0.o000o0Oo;
    }

    @Override // com.ninja.engine.C3243oO00oOO0
    public void OooO0oO(C2635o0O0OOo0 r6, boolean r7) {
        super.OooO0oO(r6, r7);
        if (OoooOO0() != null) goto L5;
    L7:
        boolean r8 = false;
    L8:
        int r1 = this.o000oOoo;
        if (r1 == 0) goto L32;
        if (r1 != 1) goto L12;
        int r2 = this.o000oo0O.size();
        int r3 = 0;
    L25:
        if (r3 >= r2) goto L34;
        OooO00o r4 = this.o000oo0O.get(r3);
        if (r3 != (r2 - 1)) goto L29;
        boolean r5 = true;
    L30:
        r4.OooO0Oo(r8, r3, r5);
        r3 = r3 + 1;
        goto L25
    L29:
        r5 = false;
    L34:
        o00O00O(false);
        return;
    L12:
        if (r1 != 2) goto L14;
        o00O0oO(r8);
        goto L34
    L14:
        if (r1 != 3) goto L34;
        int r9 = this.o000oo0O.size();
        int r10 = 0;
    L17:
        if (r10 >= r9) goto L34;
        OooO00o r11 = this.o000oo0O.get(r10);
        if (r10 != (r9 - 1)) goto L21;
        boolean r12 = true;
    L22:
        r11.OooO0Oo(r8, r10, r12);
        r10 = r10 + 1;
        goto L17
    L21:
        r12 = false;
        goto L22
    L32:
        if (this.o000oo0O.size() <= 0) goto L34;
        this.o000oo0O.get(0).OooO0Oo(r8, 0, true);
        goto L34
    L5:
        if (((C3242oO00oOO) OoooOO0()).o00O0OO() == false) goto L7;
        r8 = true;
        goto L8
    }

    @Override // com.ninja.engine.C4447ooO0OOO0, com.ninja.engine.C3243oO00oOO0
    public void OooOOO(C3243oO00oOO0 r1, HashMap<C3243oO00oOO0, C3243oO00oOO0> r2) {
        super.OooOOO(r1, r2);
        C4067oo000oO0 r3 = (C4067oo000oO0) r1;
        this.o000Ooo0 = r3.o000Ooo0;
        this.o000OooO = r3.o000OooO;
        this.o000Oooo = r3.o000Oooo;
        this.o000o000 = r3.o000o000;
        this.o000o00 = r3.o000o00;
        this.o000o00O = r3.o000o00O;
        this.o000o00o = r3.o000o00o;
        this.oooo00o = r3.oooo00o;
        this.o000o0O0 = r3.o000o0O0;
        this.o000o0O = r3.o000o0O;
        this.o000o0OO = r3.o000o0OO;
        this.o000o0Oo = r3.o000o0Oo;
        this.o000o0o0 = r3.o000o0o0;
        this.o000o0o = r3.o000o0o;
        this.o000o0oO = r3.o000o0oO;
        this.o000o0oo = r3.o000o0oo;
        this.o000oOoo = r3.o000oOoo;
        this.o000oo00 = r3.o000oo00;
        this.o000oo0 = r3.o000oo0;
    }

    public final void o00O(C3243oO00oOO0[] r29, int r30, int r31, int r32, int[] r33) {
        if (r30 != 0) goto L5;
        return;
    L5:
        this.o000oo0O.clear();
        OooO00o r10 = new OooO00o(this, r31, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r32);
        this.o000oo0O.add(r10);
        int r0 = 0;
        int r1 = 0;
        int r2 = 0;
        int r11 = 0;
        if (r31 != 0) goto L31;
    L7:
        if (r11 >= r30) goto L55;
        r0 = r0 + 1;
        C3243oO00oOO0 r12 = r29[r11];
        int r13 = o00O0oo0(r12, r32);
        if (r12.Oooo00o() != C3243oO00oOO0.OooO0O0.OooOo0) goto L11;
        r1 = r1 + 1;
    L11:
        int r14 = r1;
        if (r2 == r32) goto L16;
        if (((this.o000o0o0 + r2) + r13) > r32) goto L16;
    L18:
        boolean r3 = false;
    L19:
        if (r3 == true) goto L25;
        if (r11 <= 0) goto L25;
        int r4 = this.o000oo00;
        if (r4 <= 0) goto L25;
        if (r0 <= r4) goto L25;
        r3 = true;
    L25:
        if (r3 == false) goto L27;
        r10 = new OooO00o(this, r31, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r32);
        r10.OooO(r11);
        this.o000oo0O.add(r10);
        r2 = r13;
        r0 = 1;
    L30:
        r10.OooO0O0(r12);
        r11 = r11 + 1;
        r1 = r14;
        goto L7
    L27:
        if (r11 <= 0) goto L29;
        r2 = r2 + (this.o000o0o0 + r13);
        goto L30
    L29:
        r2 = r13;
    L16:
        if (OooO00o.OooO00o(r10) == null) goto L18;
        r3 = true;
    L55:
        int r5 = this.o000oo0O.size();
        C3801oOo00ooO r6 = this.OoooO00;
        C3801oOo00ooO r7 = this.OoooO0;
        C3801oOo00ooO r8 = this.OoooO0O;
        C3801oOo00ooO r9 = this.OoooO;
        int r15 = o00();
        int r16 = o0O0ooO();
        int r17 = o00O0000();
        int r18 = o000oooo();
        C3243oO00oOO0.OooO0O0 r19 = Oooo00o();
        C3243oO00oOO0.OooO0O0 r110 = C3243oO00oOO0.OooO0O0.OooOo00;
        if (r19 != r110) goto L58;
    L61:
        boolean r111 = true;
    L62:
        if (r1 <= 0) goto L72;
        if (r111 == false) goto L72;
        int r20 = 0;
    L65:
        if (r20 >= r5) goto L72;
        OooO00o r112 = this.o000oo0O.get(r20);
        if (r31 != 0) goto L70;
        int r113 = r112.OooO0o();
    L69:
        r112.OooO0oO(r32 - r113);
        r20 = r20 + 1;
        goto L65
    L70:
        r113 = r112.OooO0o0();
    L72:
        int r22 = r16;
        int r21 = r17;
        int r114 = 0;
        int r115 = 0;
        int r116 = 0;
        int r23 = r15;
        C3801oOo00ooO r24 = r7;
        C3801oOo00ooO r25 = r6;
        int r26 = r18;
    L73:
        if (r116 >= r5) goto L93;
        OooO00o r27 = this.o000oo0O.get(r116);
        if (r31 == 0) goto L77;
        C3801oOo00ooO r210 = r25;
        int r28 = r114;
        int r34 = r115;
        int r35 = r116;
        if (r35 >= (r5 - 1)) goto L87;
        C3801oOo00ooO r211 = OooO00o.OooO00o(this.o000oo0O.get(r35 + 1)).OoooO00;
        int r212 = 0;
    L88:
        C3801oOo00ooO r117 = OooO00o.OooO00o(r27).OoooO0O;
        r27.OooOO0(r31, r210, r24, r211, r9, r23, r22, r212, r26, r32);
        r115 = r34 + r27.OooO0o();
        int r36 = Math.max(r28, r27.OooO0o0());
        if (r35 <= 0) goto L91;
        r115 = r115 + this.o000o0o0;
    L91:
        r114 = r36;
        r21 = r212;
        r25 = r117;
        r23 = 0;
    L92:
        r116 = r35 + 1;
        r8 = r211;
        goto L73
    L87:
        r211 = this.OoooO0O;
        r212 = o00O0000();
        goto L88
    L77:
        if (r116 >= (r5 - 1)) goto L79;
        C3801oOo00ooO r37 = OooO00o.OooO00o(this.o000oo0O.get(r116 + 1)).OoooO0;
        int r38 = 0;
    L80:
        C3801oOo00ooO r118 = OooO00o.OooO00o(r27).OoooO;
        C3801oOo00ooO r119 = r25;
        C3801oOo00ooO r213 = r25;
        int r39 = r114;
        C3801oOo00ooO r120 = r24;
        int r40 = r115;
        C3801oOo00ooO r121 = r8;
        C3801oOo00ooO r310 = r8;
        r35 = r116;
        r27.OooOO0(r31, r119, r120, r121, r37, r23, r22, r21, r38, r32);
        int r41 = Math.max(r40, r27.OooO0o());
        r114 = r39 + r27.OooO0o0();
        if (r35 <= 0) goto L83;
        r114 = r114 + this.o000o0o;
    L83:
        r25 = r213;
        r115 = r41;
        r24 = r118;
        r22 = 0;
        r211 = r310;
        int r214 = r38;
        r9 = r37;
        r26 = r214;
        goto L92
    L79:
        r37 = this.OoooO;
        r38 = o000oooo();
        goto L80
    L93:
        r33[0] = r115;
        r33[1] = r114;
        return;
    L58:
        if (Ooooooo() == r110) goto L61;
        r111 = false;
    L31:
        if (r11 >= r30) goto L55;
        r0 = r0 + 1;
        C3243oO00oOO0 r122 = r29[r11];
        int r123 = o00O0oOo(r122, r32);
        if (r122.Ooooooo() != C3243oO00oOO0.OooO0O0.OooOo0) goto L35;
        r1 = r1 + 1;
    L35:
        int r124 = r1;
        if (r2 == r32) goto L40;
        if (((this.o000o0o + r2) + r123) > r32) goto L40;
    L42:
        boolean r42 = false;
    L43:
        if (r42 == true) goto L49;
        if (r11 <= 0) goto L49;
        int r43 = this.o000oo00;
        if (r43 <= 0) goto L49;
        if (r0 <= r43) goto L49;
        r42 = true;
    L49:
        if (r42 == false) goto L51;
        r10 = new OooO00o(this, r31, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r32);
        r10.OooO(r11);
        this.o000oo0O.add(r10);
        r2 = r123;
        r0 = 1;
    L54:
        r10.OooO0O0(r122);
        r11 = r11 + 1;
        r1 = r124;
        goto L31
    L51:
        if (r11 <= 0) goto L53;
        r2 = r2 + (this.o000o0o + r123);
        goto L54
    L53:
        r2 = r123;
    L40:
        if (OooO00o.OooO00o(r10) == null) goto L42;
        r42 = true;
        goto L43
    }

    public final void o00O0oO(boolean r12) {
        if (this.o000ooO0 != null) goto L5;
        return;
    L5:
        if (this.o000oo != null) goto L7;
        return;
    L7:
        if (this.o000oo0o == null) goto L91;
        int r1 = 0;
    L11:
        if (r1 >= this.o000ooOO) goto L13;
        this.o000ooO[r1].o0000O0O();
        r1 = r1 + 1;
        goto L11
    L13:
        int[] r2 = this.o000ooO0;
        int r3 = r2[0];
        int r4 = r2[1];
        float r5 = this.o000o00o;
        C3243oO00oOO0 r6 = null;
        int r7 = 0;
    L15:
        if (r7 >= r3) goto L34;
        if (r12 == false) goto L18;
        int r8 = (r3 - r7) - 1;
        float r9 = 1.0f - this.o000o00o;
    L19:
        C3243oO00oOO0 r10 = this.o000oo[r8];
        if (r10 == null) goto L33;
        if (r10.ooOO() == 8) goto L33;
        if (r7 != 0) goto L27;
        r10.OooOO0o(r10.OoooO00, this.OoooO00, o00());
        r10.o000O0oo(this.o000Ooo0);
        r10.o000O0oO(r9);
    L27:
        if (r7 != (r3 - 1)) goto L29;
        r10.OooOO0o(r10.OoooO0O, this.OoooO0O, o00O0000());
    L29:
        if (r7 <= 0) goto L32;
        if (r6 == null) goto L32;
        r10.OooOO0o(r10.OoooO00, r6.OoooO0O, this.o000o0o0);
        r6.OooOO0o(r6.OoooO0O, r10.OoooO00, 0);
    L32:
        r6 = r10;
    L33:
        r7 = r7 + 1;
        r5 = r9;
        goto L15
    L18:
        r9 = r5;
        r8 = r7;
        goto L19
    L34:
        int r13 = 0;
    L35:
        if (r13 >= r4) goto L51;
        C3243oO00oOO0 r11 = this.o000oo0o[r13];
        if (r11 == null) goto L50;
        if (r11.ooOO() == 8) goto L50;
        if (r13 != 0) goto L44;
        r11.OooOO0o(r11.OoooO0, this.OoooO0, o0O0ooO());
        r11.oooo00o(this.o000OooO);
        r11.o000o00o(this.oooo00o);
    L44:
        if (r13 != (r4 - 1)) goto L46;
        r11.OooOO0o(r11.OoooO, this.OoooO, o000oooo());
    L46:
        if (r13 <= 0) goto L49;
        if (r6 == null) goto L49;
        r11.OooOO0o(r11.OoooO0, r6.OoooO, this.o000o0o);
        r6.OooOO0o(r6.OoooO, r11.OoooO0, 0);
    L49:
        r6 = r11;
    L50:
        r13 = r13 + 1;
        goto L35
    L51:
        int r14 = 0;
    L52:
        if (r14 >= r3) goto L92;
        int r15 = 0;
    L54:
        if (r15 >= r4) goto L72;
        int r16 = (r15 * r3) + r14;
        if (this.o000oo0 != 1) goto L58;
        r16 = (r14 * r4) + r15;
    L58:
        C3243oO00oOO0[] r17 = this.o000ooO;
        if (r16 >= r17.length) goto L71;
        C3243oO00oOO0 r18 = r17[r16];
        if (r18 == null) goto L71;
        if (r18.ooOO() == 8) goto L71;
        C3243oO00oOO0 r19 = this.o000oo[r14];
        C3243oO00oOO0 r20 = this.o000oo0o[r15];
        if (r18 == r19) goto L69;
        r18.OooOO0o(r18.OoooO00, r19.OoooO00, 0);
        r18.OooOO0o(r18.OoooO0O, r19.OoooO0O, 0);
    L69:
        if (r18 == r20) goto L71;
        r18.OooOO0o(r18.OoooO0, r20.OoooO0, 0);
        r18.OooOO0o(r18.OoooO, r20.OoooO, 0);
    L71:
        r15 = r15 + 1;
        goto L54
    L72:
        r14 = r14 + 1;
        goto L52
    L92:
        return;
    }

    public float o00O0oOO() {
        return this.o000oo00;
    }

    public final int o00O0oOo(C3243oO00oOO0 r10, int r11) {
        if (r10 != null) goto L6;
        return 0;
    L6:
        if (r10.Ooooooo() != C3243oO00oOO0.OooO0O0.OooOo0) goto L24;
        int r1 = r10.OooOo;
        if (r1 != 0) goto L11;
        return 0;
    L11:
        if (r1 != 2) goto L16;
        int r12 = (int) (r10.OooOooo * r11);
        if (r12 == r10.OooOooO()) goto L15;
        r10.o000OoOO(true);
        o00O000(r10, r10.Oooo00o(), r10.o00O0O(), C3243oO00oOO0.OooO0O0.OooOOoo, r12);
    L15:
        return r12;
    L16:
        if (r1 != 1) goto L20;
        return r10.OooOooO();
    L20:
        if (r1 != 3) goto L24;
        return (int) ((r10.o00O0O() * r10.OooooOo) + 0.5f);
    L24:
        return r10.OooOooO();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x010b -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x010d -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x0113 -> B:40:0x0057). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x0115 -> B:40:0x0057). Please report as a decompilation issue!!! */
    public final void o00O0oo(C3243oO00oOO0[] r11, int r12, int r13, int r14, int[] r15) {
        int r1 = this.o000oo00;
        if (r13 != 0) goto L18;
        if (r1 > 0) goto L17;
        r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r2 >= r12) goto L17;
        if (r2 <= 0) goto L9;
        r3 = r3 + this.o000o0o0;
    L9:
        C3243oO00oOO0 r4 = r11[r2];
        if (r4 == null) goto L16;
        r3 = r3 + o00O0oo0(r4, r14);
        if (r3 > r14) goto L17;
        r1 = r1 + 1;
    L16:
        r2 = r2 + 1;
    L17:
        int r5 = r1;
        r1 = 0;
    L33:
        if (this.o000ooO0 != null) goto L36;
        this.o000ooO0 = new int[2];
    L36:
        if (r1 != 0) goto L38;
        if (r13 != 1) goto L38;
    L40:
        boolean r6 = true;
    L42:
        if (r6 == true) goto L109;
        if (r13 != 0) goto L45;
        r1 = (int) Math.ceil(r12 / r5);
    L46:
        C3243oO00oOO0[] r7 = this.o000oo;
        if (r7 != null) goto L49;
    L52:
        this.o000oo = new C3243oO00oOO0[r5];
    L53:
        C3243oO00oOO0[] r8 = this.o000oo0o;
        if (r8 != null) goto L56;
    L59:
        this.o000oo0o = new C3243oO00oOO0[r1];
    L60:
        int r9 = 0;
    L61:
        if (r9 >= r5) goto L85;
        int r10 = 0;
    L63:
        if (r10 >= r1) goto L84;
        int r16 = (r10 * r5) + r9;
        if (r13 != 1) goto L68;
        r16 = (r9 * r1) + r10;
    L68:
        if (r16 >= r11.length) goto L83;
        C3243oO00oOO0 r17 = r11[r16];
        if (r17 == null) goto L83;
        int r18 = o00O0oo0(r17, r14);
        C3243oO00oOO0 r19 = this.o000oo[r9];
        if (r19 != null) goto L76;
    L77:
        this.o000oo[r9] = r17;
    L78:
        int r20 = o00O0oOo(r17, r14);
        C3243oO00oOO0 r21 = this.o000oo0o[r10];
        if (r21 != null) goto L81;
    L82:
        this.o000oo0o[r10] = r17;
        goto L83
    L81:
        if (r21.OooOooO() >= r20) goto L83;
    L76:
        if (r19.o00O0O() >= r18) goto L78;
    L83:
        r10 = r10 + 1;
        goto L63
    L84:
        r9 = r9 + 1;
        goto L61
    L85:
        int r22 = 0;
        int r23 = 0;
    L86:
        if (r22 >= r5) goto L93;
        C3243oO00oOO0 r24 = this.o000oo[r22];
        if (r24 == null) goto L92;
        if (r22 <= 0) goto L91;
        r23 = r23 + this.o000o0o0;
    L91:
        r23 = r23 + o00O0oo0(r24, r14);
    L92:
        r22 = r22 + 1;
        goto L86
    L93:
        int r25 = 0;
        int r26 = 0;
    L94:
        if (r25 >= r1) goto L101;
        C3243oO00oOO0 r27 = this.o000oo0o[r25];
        if (r27 == null) goto L100;
        if (r25 <= 0) goto L99;
        r26 = r26 + this.o000o0o;
    L99:
        r26 = r26 + o00O0oOo(r27, r14);
    L100:
        r25 = r25 + 1;
        goto L94
    L101:
        r15[0] = r23;
        r15[1] = r26;
        if (r13 == 0) goto L103;
        if (r26 <= r14) goto L40;
        if (r1 <= 1) goto L40;
        r1 = r1 - 1;
        goto L42
    L103:
        if (r23 <= r14) goto L40;
        if (r5 <= 1) goto L40;
        r5 = r5 - 1;
        goto L42
    L56:
        if (r8.length < r1) goto L59;
        Arrays.fill(r8, null);
        goto L60
    L49:
        if (r7.length < r5) goto L52;
        Arrays.fill(r7, null);
        goto L53
    L45:
        r5 = (int) Math.ceil(r12 / r1);
        goto L46
    L109:
        int[] r110 = this.o000ooO0;
        r110[0] = r5;
        r110[1] = r1;
        return;
    L38:
        if (r5 != 0) goto L41;
        if (r13 == 0) goto L40;
    L41:
        r6 = false;
        goto L42
    L18:
        if (r1 > 0) goto L31;
        r1 = 0;
        int r28 = 0;
        int r29 = 0;
    L20:
        if (r28 >= r12) goto L31;
        if (r28 <= 0) goto L23;
        r29 = r29 + this.o000o0o;
    L23:
        C3243oO00oOO0 r30 = r11[r28];
        if (r30 == null) goto L30;
        r29 = r29 + o00O0oOo(r30, r14);
        if (r29 > r14) goto L31;
        r1 = r1 + 1;
    L30:
        r28 = r28 + 1;
    L31:
        r5 = 0;
        goto L33
    }

    public final int o00O0oo0(C3243oO00oOO0 r10, int r11) {
        if (r10 != null) goto L6;
        return 0;
    L6:
        if (r10.Oooo00o() != C3243oO00oOO0.OooO0O0.OooOo0) goto L24;
        int r1 = r10.OooOo0o;
        if (r1 != 0) goto L11;
        return 0;
    L11:
        if (r1 != 2) goto L16;
        int r12 = (int) (r10.OooOoo0 * r11);
        if (r12 == r10.o00O0O()) goto L15;
        r10.o000OoOO(true);
        o00O000(r10, C3243oO00oOO0.OooO0O0.OooOOoo, r12, r10.Ooooooo(), r10.OooOooO());
    L15:
        return r12;
    L16:
        if (r1 != 1) goto L20;
        return r10.o00O0O();
    L20:
        if (r1 != 3) goto L24;
        return (int) ((r10.OooOooO() * r10.OooooOo) + 0.5f);
    L24:
        return r10.o00O0O();
    }

    public final void o00O0ooo(C3243oO00oOO0[] r29, int r30, int r31, int r32, int[] r33) {
        if (r30 != 0) goto L5;
        return;
    L5:
        this.o000oo0O.clear();
        OooO00o r10 = new OooO00o(this, r31, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r32);
        this.o000oo0O.add(r10);
        int r0 = 0;
        int r1 = 0;
        int r11 = 0;
        if (r31 != 0) goto L32;
    L7:
        if (r11 >= r30) goto L57;
        C3243oO00oOO0 r12 = r29[r11];
        int r13 = o00O0oo0(r12, r32);
        if (r12.Oooo00o() != C3243oO00oOO0.OooO0O0.OooOo0) goto L11;
        r0 = r0 + 1;
    L11:
        int r14 = r0;
        if (r1 == r32) goto L16;
        if (((this.o000o0o0 + r1) + r13) > r32) goto L16;
    L18:
        boolean r2 = false;
    L19:
        if (r2 == true) goto L26;
        if (r11 <= 0) goto L26;
        int r3 = this.o000oo00;
        if (r3 <= 0) goto L26;
        if ((r11 % r3) != 0) goto L26;
        r2 = true;
    L26:
        if (r2 == false) goto L29;
        r10 = new OooO00o(this, r31, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r32);
        r10.OooO(r11);
        this.o000oo0O.add(r10);
    L28:
        r1 = r13;
    L31:
        r10.OooO0O0(r12);
        r11 = r11 + 1;
        r0 = r14;
        goto L7
    L29:
        if (r11 <= 0) goto L28;
        r1 = r1 + (this.o000o0o0 + r13);
    L16:
        if (OooO00o.OooO00o(r10) == null) goto L18;
        r2 = true;
    L57:
        int r4 = this.o000oo0O.size();
        C3801oOo00ooO r5 = this.OoooO00;
        C3801oOo00ooO r6 = this.OoooO0;
        C3801oOo00ooO r7 = this.OoooO0O;
        C3801oOo00ooO r8 = this.OoooO;
        int r9 = o00();
        int r15 = o0O0ooO();
        int r16 = o00O0000();
        int r17 = o000oooo();
        C3243oO00oOO0.OooO0O0 r18 = Oooo00o();
        C3243oO00oOO0.OooO0O0 r19 = C3243oO00oOO0.OooO0O0.OooOo00;
        if (r18 != r19) goto L60;
    L63:
        boolean r110 = true;
    L64:
        if (r0 <= 0) goto L74;
        if (r110 == false) goto L74;
        int r20 = 0;
    L67:
        if (r20 >= r4) goto L74;
        OooO00o r111 = this.o000oo0O.get(r20);
        if (r31 != 0) goto L72;
        int r112 = r111.OooO0o();
    L71:
        r111.OooO0oO(r32 - r112);
        r20 = r20 + 1;
        goto L67
    L72:
        r112 = r111.OooO0o0();
    L74:
        int r22 = r15;
        int r21 = r16;
        int r113 = 0;
        int r114 = 0;
        int r115 = 0;
        int r23 = r9;
        C3801oOo00ooO r24 = r6;
        C3801oOo00ooO r25 = r5;
        int r26 = r17;
    L75:
        if (r115 >= r4) goto L95;
        OooO00o r27 = this.o000oo0O.get(r115);
        if (r31 == 0) goto L79;
        C3801oOo00ooO r210 = r25;
        int r28 = r113;
        int r34 = r114;
        int r35 = r115;
        if (r35 >= (r4 - 1)) goto L89;
        C3801oOo00ooO r211 = OooO00o.OooO00o(this.o000oo0O.get(r35 + 1)).OoooO00;
        int r212 = 0;
    L90:
        C3801oOo00ooO r116 = OooO00o.OooO00o(r27).OoooO0O;
        r27.OooOO0(r31, r210, r24, r211, r8, r23, r22, r212, r26, r32);
        r114 = r34 + r27.OooO0o();
        int r36 = Math.max(r28, r27.OooO0o0());
        if (r35 <= 0) goto L93;
        r114 = r114 + this.o000o0o0;
    L93:
        r113 = r36;
        r21 = r212;
        r25 = r116;
        r23 = 0;
    L94:
        r115 = r35 + 1;
        r7 = r211;
        goto L75
    L89:
        r211 = this.OoooO0O;
        r212 = o00O0000();
        goto L90
    L79:
        if (r115 >= (r4 - 1)) goto L81;
        C3801oOo00ooO r37 = OooO00o.OooO00o(this.o000oo0O.get(r115 + 1)).OoooO0;
        int r38 = 0;
    L82:
        C3801oOo00ooO r117 = OooO00o.OooO00o(r27).OoooO;
        C3801oOo00ooO r118 = r25;
        C3801oOo00ooO r213 = r25;
        int r39 = r113;
        C3801oOo00ooO r119 = r24;
        int r40 = r114;
        C3801oOo00ooO r120 = r7;
        C3801oOo00ooO r310 = r7;
        r35 = r115;
        r27.OooOO0(r31, r118, r119, r120, r37, r23, r22, r21, r38, r32);
        int r41 = Math.max(r40, r27.OooO0o());
        r113 = r39 + r27.OooO0o0();
        if (r35 <= 0) goto L85;
        r113 = r113 + this.o000o0o;
    L85:
        r25 = r213;
        r114 = r41;
        r24 = r117;
        r22 = 0;
        r211 = r310;
        int r214 = r38;
        r8 = r37;
        r26 = r214;
        goto L94
    L81:
        r37 = this.OoooO;
        r38 = o000oooo();
        goto L82
    L95:
        r33[0] = r114;
        r33[1] = r113;
        return;
    L60:
        if (Ooooooo() == r19) goto L63;
        r110 = false;
    L32:
        if (r11 >= r30) goto L57;
        C3243oO00oOO0 r121 = r29[r11];
        int r122 = o00O0oOo(r121, r32);
        if (r121.Ooooooo() != C3243oO00oOO0.OooO0O0.OooOo0) goto L36;
        r0 = r0 + 1;
    L36:
        int r123 = r0;
        if (r1 == r32) goto L41;
        if (((this.o000o0o + r1) + r122) > r32) goto L41;
    L43:
        boolean r42 = false;
    L44:
        if (r42 == true) goto L51;
        if (r11 <= 0) goto L51;
        int r43 = this.o000oo00;
        if (r43 <= 0) goto L51;
        if ((r11 % r43) != 0) goto L51;
        r42 = true;
    L51:
        if (r42 == false) goto L54;
        r10 = new OooO00o(this, r31, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r32);
        r10.OooO(r11);
        this.o000oo0O.add(r10);
    L53:
        r1 = r122;
    L56:
        r10.OooO0O0(r121);
        r11 = r11 + 1;
        r0 = r123;
        goto L32
    L54:
        if (r11 <= 0) goto L53;
        r1 = r1 + (this.o000o0o + r122);
    L41:
        if (OooO00o.OooO00o(r10) == null) goto L43;
        r42 = true;
        goto L44
    }

    public void o00OO(int r1) {
        this.o000o00O = r1;
    }

    public void o00OO0(float r1) {
        this.o000o0O = r1;
    }

    public final void o00OO000(C3243oO00oOO0[] r23, int r24, int r25, int r26, int[] r27) {
        if (r24 != 0) goto L6;
        return;
    L6:
        if (this.o000oo0O.size() != 0) goto L8;
        OooO00o r11 = new OooO00o(this, r25, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, r26);
        this.o000oo0O.add(r11);
    L9:
        int r0 = 0;
    L10:
        if (r0 >= r24) goto L12;
        r11.OooO0O0(r23[r0]);
        r0 = r0 + 1;
        goto L10
    L12:
        r27[0] = r11.OooO0o();
        r27[1] = r11.OooO0o0();
        return;
    L8:
        OooO00o r1 = this.o000oo0O.get(0);
        r1.OooO0OO();
        r11 = r1;
        r11.OooOO0(r25, this.OoooO00, this.OoooO0, this.OoooO0O, this.OoooO, o00(), o0O0ooO(), o00O0000(), o000oooo(), r26);
        goto L9
    }

    public void o00OO00O(float r1) {
        this.o000o0O0 = r1;
    }

    public void o00OO00o(int r1) {
        this.o000Oooo = r1;
    }

    public void o00OO0O(int r1) {
        this.o000o0oO = r1;
    }

    public void o00OO0O0(int r1) {
        this.o000o000 = r1;
    }

    public void o00OO0OO(float r1) {
        this.o000o00o = r1;
    }

    public void o00OO0o(int r1) {
        this.o000Ooo0 = r1;
    }

    public void o00OO0o0(int r1) {
        this.o000o0o0 = r1;
    }

    public void o00OO0oO(float r1) {
        this.o000o0OO = r1;
    }

    public void o00OO0oo(int r1) {
        this.o000o00 = r1;
    }

    public void o00OOO(int r1) {
        this.o000o0o = r1;
    }

    public void o00OOO0(int r1) {
        this.o000oo0 = r1;
    }

    public void o00OOO00(int r1) {
        this.o000oo00 = r1;
    }

    public void o00OOO0O(int r1) {
        this.o000o0oo = r1;
    }

    public void o00OOOO(int r1) {
        this.o000oOoo = r1;
    }

    public void o00OOOO0(int r1) {
        this.o000OooO = r1;
    }

    @Override // com.ninja.engine.JH
    public void o00oOoo(int r19, int r20, int r21, int r22) {
        if (this.o000O0oo > 0) goto L5;
    L8:
        int r12 = o00();
        int r13 = o00O0000();
        int r14 = o0O0ooO();
        int r15 = o000oooo();
        int[] r5 = new int[2];
        int r1 = (r20 - r12) - r13;
        int r2 = this.o000oo0;
        if (r2 != 1) goto L11;
        r1 = (r22 - r14) - r15;
    L11:
        int r16 = r1;
        if (r2 != 0) goto L20;
        if (this.o000Ooo0 != (-1)) goto L17;
        this.o000Ooo0 = 0;
    L17:
        if (this.o000OooO != (-1)) goto L25;
    L18:
        this.o000OooO = 0;
    L25:
        C3243oO00oOO0[] r3 = this.o000O0oO;
        int r4 = 0;
        int r6 = 0;
    L26:
        int r11 = this.o000O0oo;
        if (r4 >= r11) goto L32;
        if (this.o000O0oO[r4].ooOO() != 8) goto L31;
        r6 = r6 + 1;
    L31:
        r4 = r4 + 1;
        goto L26
    L32:
        if (r6 <= 0) goto L41;
        r3 = new C3243oO00oOO0[r11 - r6];
        int r7 = 0;
        int r8 = 0;
    L35:
        if (r7 >= this.o000O0oo) goto L40;
        C3243oO00oOO0 r17 = this.o000O0oO[r7];
        if (r17.ooOO() == 8) goto L39;
        r3[r8] = r17;
        r8 = r8 + 1;
    L39:
        r7 = r7 + 1;
        goto L35
    L40:
        int r9 = r8;
    L42:
        this.o000ooO = r3;
        this.o000ooOO = r9;
        int r0 = this.o000oOoo;
        if (r0 != 0) goto L45;
        boolean r18 = true;
        o00OO000(r3, r9, this.o000oo0, r16, r5);
    L52:
        char r10 = 0;
    L56:
        int r23 = (r5[r10] + r12) + r13;
        int r24 = (r5[r18 ? 1 : 0] + r14) + r15;
        if (r19 != 1073741824) goto L59;
        r23 = r20;
    L64:
        if (r21 != 1073741824) goto L66;
        r24 = r22;
    L71:
        oOO00O(r23, r24);
        o000o0o(r23);
        o000O0O0(r24);
        if (this.o000O0oo > 0) goto L75;
        r18 = false;
    L75:
        o00O00O(r18);
        return;
    L66:
        if (r21 != Integer.MIN_VALUE) goto L68;
        r24 = Math.min(r24, r22);
        goto L71
    L68:
        if (r21 == 0) goto L71;
        r24 = 0;
        goto L71
    L59:
        if (r19 != Integer.MIN_VALUE) goto L61;
        r23 = Math.min(r23, r20);
        goto L64
    L61:
        if (r19 == 0) goto L64;
        r23 = 0;
        goto L64
    L45:
        if (r0 != 1) goto L47;
        r18 = true;
        o00O0ooo(r3, r9, this.o000oo0, r16, r5);
        goto L52
    L47:
        if (r0 != 2) goto L49;
        r18 = true;
        o00O0oo(r3, r9, this.o000oo0, r16, r5);
        goto L52
    L49:
        if (r0 == 3) goto L51;
        r5 = r5;
        r10 = 0;
        r18 = true;
        goto L56
    L51:
        r18 = true;
        o00O(r3, r9, this.o000oo0, r16, r5);
        goto L52
    L41:
        r9 = r11;
        goto L42
    L20:
        if (this.o000Ooo0 != (-1)) goto L23;
        this.o000Ooo0 = 0;
    L23:
        if (this.o000OooO != (-1)) goto L25;
    L5:
        if (o00O000o() == true) goto L8;
        oOO00O(0, 0);
        o00O00O(false);
    }

    public void o0o0Oo(float r1) {
        this.oooo00o = r1;
    }

    public void oo0O(float r1) {
        this.o000o0Oo = r1;
    }
}
