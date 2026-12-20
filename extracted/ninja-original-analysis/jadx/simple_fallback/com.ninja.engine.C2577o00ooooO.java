package com.ninja.engine;

import java.util.ArrayList;

/* JADX INFO: renamed from: com.ninja.engine.o00ooooO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2577o00ooooO implements C2635o0O0OOo0.OooO00o {
    public static final boolean OooO0oO = false;
    public static final boolean OooO0oo = false;
    public C1371bu OooO00o;
    public float OooO0O0;
    public boolean OooO0OO;
    public ArrayList<C1371bu> OooO0Oo;
    public boolean OooO0o;
    public OooO00o OooO0o0;

    /* JADX INFO: renamed from: com.ninja.engine.o00ooooO$OooO00o */
    public interface OooO00o {
        C1371bu OooO(int r1);

        int OooO0Oo();

        float OooO0o(C2577o00ooooO r1, boolean r2);

        void OooO0o0();

        void OooO0oO(C1371bu r1, float r2);

        void OooO0oo(C1371bu r1, float r2, boolean r3);

        int OooOO0(C1371bu r1);

        void OooOO0O();

        float OooOO0o(int r1);

        float OooOOO(C1371bu r1, boolean r2);

        float OooOOO0(C1371bu r1);

        int OooOOOO();

        void OooOOOo(float r1);

        boolean OooOOo0(C1371bu r1);

        void clear();
    }

    public C2577o00ooooO() {
        this.OooO00o = null;
        this.OooO0O0 = 0.0f;
        this.OooO0OO = false;
        this.OooO0Oo = new ArrayList();
        this.OooO0o = false;
    }

    public boolean OooO(C2635o0O0OOo0 r3) {
        C1371bu r4 = OooOO0(r3);
        if (r4 != null) goto L5;
        boolean r5 = true;
    L7:
        if (this.OooO0o0.OooO0Oo() != 0) goto L9;
        this.OooO0o = true;
    L9:
        return r5;
    L5:
        OooOoo(r4);
        r5 = false;
        goto L7
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public C1371bu OooO00o(C2635o0O0OOo0 r1, boolean[] r2) {
        return OooOoo0(r2, null);
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0O0(C2635o0O0OOo0 r9) {
        if (r9.OooO0oo.length != 0) goto L5;
        return;
    L5:
        boolean r1 = false;
    L7:
        if (r1 == true) goto L33;
        int r3 = this.OooO0o0.OooO0Oo();
        int r4 = 0;
    L9:
        if (r4 >= r3) goto L18;
        C1371bu r5 = this.OooO0o0.OooO(r4);
        if (r5.OooOo0O == (-1)) goto L13;
    L16:
        this.OooO0Oo.add(r5);
    L17:
        r4 = r4 + 1;
        goto L9
    L13:
        if (r5.OooOoO0 == true) goto L16;
        if (r5.Oooo000 == false) goto L17;
    L18:
        int r6 = this.OooO0Oo.size();
        if (r6 > 0) goto L20;
        r1 = true;
        goto L7
    L20:
        int r7 = 0;
    L21:
        if (r7 >= r6) goto L30;
        C1371bu r8 = this.OooO0Oo.get(r7);
        if (r8.OooOoO0 == false) goto L26;
        OooO0o(r9, r8, true);
    L29:
        r7 = r7 + 1;
        goto L21
    L26:
        if (r8.Oooo000 == false) goto L28;
        Oooo00O(r9, r8, true);
        goto L29
    L28:
        OooO0o0(r9, r9.OooO0oo[r8.OooOo0O], true);
        goto L29
    L30:
        this.OooO0Oo.clear();
        goto L7
    L33:
        if (C2635o0O0OOo0.OooOoO0 == true) goto L35;
        return;
    L35:
        if (this.OooO00o != null) goto L37;
        return;
    L37:
        if (this.OooO0o0.OooO0Oo() != 0) goto L55;
        this.OooO0o = true;
        r9.OooO0O0 = true;
        return;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0OO(C2635o0O0OOo0.OooO00o r6) {
        if ((r6 instanceof C2577o00ooooO) == false) goto L8;
        C2577o00ooooO r7 = (C2577o00ooooO) r6;
        this.OooO00o = null;
        this.OooO0o0.clear();
        int r0 = 0;
    L6:
        if (r0 >= r7.OooO0o0.OooO0Oo()) goto L10;
        C1371bu r1 = r7.OooO0o0.OooO(r0);
        float r2 = r7.OooO0o0.OooOO0o(r0);
        this.OooO0o0.OooO0oo(r1, r2, true);
        r0 = r0 + 1;
        goto L6
    L10:
        return;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0Oo(C1371bu r4) {
        int r0 = r4.OooOo0o;
        float r2 = 1.0f;
        if (r0 != 1) goto L6;
    L17:
        this.OooO0o0.OooO0oO(r4, r2);
        return;
    L6:
        if (r0 != 2) goto L9;
        r2 = 1000.0f;
        goto L17
    L9:
        if (r0 != 3) goto L12;
        r2 = 1000000.0f;
        goto L17
    L12:
        if (r0 != 4) goto L15;
        r2 = 1.0E9f;
        goto L17
    L15:
        if (r0 != 5) goto L17;
        r2 = 1.0E12f;
        goto L17
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0o(C2635o0O0OOo0 r4, C1371bu r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.OooOoO0 == false) goto L18;
        this.OooO0O0 += r5.OooOo * this.OooO0o0.OooOOO0(r5);
        this.OooO0o0.OooOOO(r5, r6);
        if (r6 == false) goto L10;
        r5.OooOO0O(this);
    L10:
        if (C2635o0O0OOo0.OooOoO0 == true) goto L12;
        return;
    L12:
        if (this.OooO0o0.OooO0Oo() != 0) goto L17;
        this.OooO0o = true;
        r4.OooO0O0 = true;
        return;
    L17:
        return;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void OooO0o0(C2635o0O0OOo0 r4, C2577o00ooooO r5, boolean r6) {
        this.OooO0O0 += r5.OooO0O0 * this.OooO0o0.OooO0o(r5, r6);
        if (r6 == false) goto L6;
        r5.OooO00o.OooOO0O(this);
    L6:
        if (C2635o0O0OOo0.OooOoO0 == true) goto L8;
        return;
    L8:
        if (this.OooO00o != null) goto L10;
        return;
    L10:
        if (this.OooO0o0.OooO0Oo() != 0) goto L15;
        this.OooO0o = true;
        r4.OooO0O0 = true;
        return;
    }

    public C2577o00ooooO OooO0oO(C2635o0O0OOo0 r4, int r5) {
        this.OooO0o0.OooO0oO(r4.OooOOo0(r5, "ep"), 1.0f);
        this.OooO0o0.OooO0oO(r4.OooOOo0(r5, "em"), -1.0f);
        return this;
    }

    public C2577o00ooooO OooO0oo(C1371bu r2, int r3) {
        this.OooO0o0.OooO0oO(r2, r3);
        return this;
    }

    public C1371bu OooOO0(C2635o0O0OOo0 r15) {
        int r0 = this.OooO0o0.OooO0Oo();
        C1371bu r1 = null;
        C1371bu r3 = null;
        int r4 = 0;
        boolean r5 = false;
        boolean r6 = false;
        float r7 = 0.0f;
        float r8 = 0.0f;
    L3:
        if (r4 >= r0) goto L28;
        float r9 = this.OooO0o0.OooOO0o(r4);
        C1371bu r10 = this.OooO0o0.OooO(r4);
        if (r10.OooOoo0 != C1371bu.OooO00o.OooOOoo) goto L15;
        if (r1 != null) goto L9;
    L7:
        r5 = OooOoO(r10, r15);
        r7 = r9;
        r1 = r10;
    L27:
        r4 = r4 + 1;
        goto L3
    L9:
        if (r7 > r9) goto L7;
        if (r5 == true) goto L27;
        if (OooOoO(r10, r15) == false) goto L27;
        r7 = r9;
        r1 = r10;
        r5 = true;
        goto L27
    L15:
        if (r1 != null) goto L27;
        if (r9 >= 0.0f) goto L27;
        if (r3 != null) goto L21;
    L19:
        r6 = OooOoO(r10, r15);
        r8 = r9;
        r3 = r10;
        goto L27
    L21:
        if (r8 > r9) goto L19;
        if (r6 == true) goto L27;
        if (OooOoO(r10, r15) == false) goto L27;
        r8 = r9;
        r3 = r10;
        r6 = true;
        goto L27
    L28:
        if (r1 == null) goto L30;
        return r1;
    L30:
        return r3;
    }

    public C2577o00ooooO OooOO0O(C1371bu r6, C1371bu r7, int r8, float r9, C1371bu r10, C1371bu r11, int r12) {
        if (r7 != r10) goto L7;
        this.OooO0o0.OooO0oO(r6, 1.0f);
        this.OooO0o0.OooO0oO(r11, 1.0f);
        this.OooO0o0.OooO0oO(r7, -2.0f);
        return this;
    L7:
        if (r9 != 0.5f) goto L15;
        this.OooO0o0.OooO0oO(r6, 1.0f);
        this.OooO0o0.OooO0oO(r7, -1.0f);
        this.OooO0o0.OooO0oO(r10, -1.0f);
        this.OooO0o0.OooO0oO(r11, 1.0f);
        if (r8 > 0) goto L11;
        if (r12 > 0) goto L11;
    L24:
        return this;
    L11:
        int r13 = (-r8) + r12;
    L12:
        float r14 = r13;
    L13:
        this.OooO0O0 = r14;
        goto L24
    L15:
        if (r9 > 0.0f) goto L18;
        this.OooO0o0.OooO0oO(r6, -1.0f);
        this.OooO0o0.OooO0oO(r7, 1.0f);
        r14 = r8;
        goto L13
    L18:
        if (r9 < 1.0f) goto L20;
        this.OooO0o0.OooO0oO(r11, -1.0f);
        this.OooO0o0.OooO0oO(r10, 1.0f);
        r13 = -r12;
        goto L12
    L20:
        float r3 = 1.0f - r9;
        this.OooO0o0.OooO0oO(r6, r3 * 1.0f);
        this.OooO0o0.OooO0oO(r7, r3 * (-1.0f));
        this.OooO0o0.OooO0oO(r10, (-1.0f) * r9);
        this.OooO0o0.OooO0oO(r11, 1.0f * r9);
        if (r8 > 0) goto L23;
        if (r12 <= 0) goto L24;
    L23:
        r14 = ((-r8) * r3) + (r12 * r9);
        goto L13
    }

    public C2577o00ooooO OooOO0o(C1371bu r1, int r2) {
        this.OooO00o = r1;
        float r3 = r2;
        r1.OooOo = r3;
        this.OooO0O0 = r3;
        this.OooO0o = true;
        return this;
    }

    public C2577o00ooooO OooOOO(C1371bu r3, C1371bu r4, C1371bu r5, C1371bu r6, float r7) {
        this.OooO0o0.OooO0oO(r3, -1.0f);
        this.OooO0o0.OooO0oO(r4, 1.0f);
        this.OooO0o0.OooO0oO(r5, r7);
        this.OooO0o0.OooO0oO(r6, -r7);
        return this;
    }

    public C2577o00ooooO OooOOO0(C1371bu r3, C1371bu r4, float r5) {
        this.OooO0o0.OooO0oO(r3, -1.0f);
        this.OooO0o0.OooO0oO(r4, r5);
        return this;
    }

    public C2577o00ooooO OooOOOO(float r4, float r5, float r6, C1371bu r7, int r8, C1371bu r9, int r10, C1371bu r11, int r12, C1371bu r13, int r14) {
        if (r5 != 0.0f) goto L5;
    L8:
        this.OooO0O0 = (((-r8) - r10) + r12) + r14;
        this.OooO0o0.OooO0oO(r7, 1.0f);
        this.OooO0o0.OooO0oO(r9, -1.0f);
        this.OooO0o0.OooO0oO(r13, 1.0f);
        this.OooO0o0.OooO0oO(r11, -1.0f);
    L9:
        return this;
    L5:
        if (r4 == r6) goto L8;
        float r15 = (r4 / r5) / (r6 / r5);
        this.OooO0O0 = (((-r8) - r10) + (r12 * r15)) + (r14 * r15);
        this.OooO0o0.OooO0oO(r7, 1.0f);
        this.OooO0o0.OooO0oO(r9, -1.0f);
        this.OooO0o0.OooO0oO(r13, r15);
        this.OooO0o0.OooO0oO(r11, -r15);
        goto L9
    }

    public C2577o00ooooO OooOOOo(float r5, float r6, float r7, C1371bu r8, C1371bu r9, C1371bu r10, C1371bu r11) {
        this.OooO0O0 = 0.0f;
        if (r6 != 0.0f) goto L5;
    L14:
        this.OooO0o0.OooO0oO(r8, 1.0f);
        this.OooO0o0.OooO0oO(r9, -1.0f);
        this.OooO0o0.OooO0oO(r11, 1.0f);
        this.OooO0o0.OooO0oO(r10, -1.0f);
    L15:
        return this;
    L5:
        if (r5 == r7) goto L14;
        if (r5 != 0.0f) goto L11;
        this.OooO0o0.OooO0oO(r8, 1.0f);
        this.OooO0o0.OooO0oO(r9, -1.0f);
        goto L15
    L11:
        if (r7 != 0.0f) goto L13;
        this.OooO0o0.OooO0oO(r10, 1.0f);
        this.OooO0o0.OooO0oO(r11, -1.0f);
        goto L15
    L13:
        float r12 = (r5 / r6) / (r7 / r6);
        this.OooO0o0.OooO0oO(r8, 1.0f);
        this.OooO0o0.OooO0oO(r9, -1.0f);
        this.OooO0o0.OooO0oO(r11, r12);
        this.OooO0o0.OooO0oO(r10, -r12);
        goto L15
    }

    public C2577o00ooooO OooOOo(C1371bu r3, C1371bu r4, int r5) {
        boolean r0 = false;
        if (r5 == 0) goto L8;
        if (r5 >= 0) goto L6;
        r5 = r5 * (-1);
        r0 = true;
    L6:
        this.OooO0O0 = r5;
    L8:
        if (r0 == true) goto L10;
        this.OooO0o0.OooO0oO(r3, -1.0f);
        this.OooO0o0.OooO0oO(r4, 1.0f);
    L11:
        return this;
    L10:
        this.OooO0o0.OooO0oO(r3, 1.0f);
        this.OooO0o0.OooO0oO(r4, -1.0f);
        goto L11
    }

    public C2577o00ooooO OooOOo0(C1371bu r2, int r3) {
        if (r3 >= 0) goto L5;
        this.OooO0O0 = r3 * (-1);
        OooO00o r4 = this.OooO0o0;
        float r0 = 1.0f;
    L4:
        r4.OooO0oO(r2, r0);
        return this;
    L5:
        this.OooO0O0 = r3;
        r4 = this.OooO0o0;
        r0 = -1.0f;
        goto L4
    }

    public C2577o00ooooO OooOOoo(C1371bu r1, int r2, C1371bu r3) {
        this.OooO0O0 = r2;
        this.OooO0o0.OooO0oO(r1, -1.0f);
        return this;
    }

    public boolean OooOo() {
        C1371bu r0 = this.OooO00o;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.OooOoo0 != C1371bu.OooO00o.OooOOoo) goto L7;
    L8:
        return true;
    L7:
        if (this.OooO0O0 < 0.0f) goto L9;
        goto L8
    }

    public C2577o00ooooO OooOo0(C1371bu r3, C1371bu r4, C1371bu r5, int r6) {
        boolean r0 = false;
        if (r6 == 0) goto L8;
        if (r6 >= 0) goto L6;
        r6 = r6 * (-1);
        r0 = true;
    L6:
        this.OooO0O0 = r6;
    L8:
        if (r0 == true) goto L10;
        this.OooO0o0.OooO0oO(r3, -1.0f);
        this.OooO0o0.OooO0oO(r4, 1.0f);
        this.OooO0o0.OooO0oO(r5, -1.0f);
    L11:
        return this;
    L10:
        this.OooO0o0.OooO0oO(r3, 1.0f);
        this.OooO0o0.OooO0oO(r4, -1.0f);
        this.OooO0o0.OooO0oO(r5, 1.0f);
        goto L11
    }

    public C2577o00ooooO OooOo00(C1371bu r3, C1371bu r4, C1371bu r5, int r6) {
        boolean r0 = false;
        if (r6 == 0) goto L8;
        if (r6 >= 0) goto L6;
        r6 = r6 * (-1);
        r0 = true;
    L6:
        this.OooO0O0 = r6;
    L8:
        if (r0 == true) goto L10;
        this.OooO0o0.OooO0oO(r3, -1.0f);
        this.OooO0o0.OooO0oO(r4, 1.0f);
        this.OooO0o0.OooO0oO(r5, 1.0f);
    L11:
        return this;
    L10:
        this.OooO0o0.OooO0oO(r3, 1.0f);
        this.OooO0o0.OooO0oO(r4, -1.0f);
        this.OooO0o0.OooO0oO(r5, -1.0f);
        goto L11
    }

    public C2577o00ooooO OooOo0O(C1371bu r3, C1371bu r4, C1371bu r5, C1371bu r6, float r7) {
        this.OooO0o0.OooO0oO(r5, 0.5f);
        this.OooO0o0.OooO0oO(r6, 0.5f);
        this.OooO0o0.OooO0oO(r3, -0.5f);
        this.OooO0o0.OooO0oO(r4, -0.5f);
        this.OooO0O0 = -r7;
        return this;
    }

    public void OooOo0o() {
        float r0 = this.OooO0O0;
        if (r0 >= 0.0f) goto L6;
        this.OooO0O0 = r0 * (-1.0f);
        this.OooO0o0.OooOO0O();
        return;
    }

    public final boolean OooOoO(C1371bu r1, C2635o0O0OOo0 r2) {
        if (r1.OooOooo <= 1) goto L7;
        return false;
    L7:
        return true;
    }

    public boolean OooOoO0(C1371bu r2) {
        return this.OooO0o0.OooOOo0(r2);
    }

    public C1371bu OooOoOO(C1371bu r2) {
        return OooOoo0(null, r2);
    }

    public void OooOoo(C1371bu r4) {
        C1371bu r0 = this.OooO00o;
        if (r0 == null) goto L5;
        this.OooO0o0.OooO0oO(r0, -1.0f);
        this.OooO00o.OooOo0O = -1;
        this.OooO00o = null;
    L5:
        float r1 = this.OooO0o0.OooOOO(r4, true) * (-1.0f);
        this.OooO00o = r4;
        if (r1 != 1.0f) goto L8;
        return;
    L8:
        this.OooO0O0 /= r1;
        this.OooO0o0.OooOOOo(r1);
    }

    public final C1371bu OooOoo0(boolean[] r10, C1371bu r11) {
        int r0 = this.OooO0o0.OooO0Oo();
        C1371bu r2 = null;
        int r3 = 0;
        float r4 = 0.0f;
    L3:
        if (r3 >= r0) goto L19;
        float r5 = this.OooO0o0.OooOO0o(r3);
        if (r5 >= 0.0f) goto L18;
        C1371bu r6 = this.OooO0o0.OooO(r3);
        if (r10 != null) goto L9;
    L10:
        if (r6 == r11) goto L18;
        C1371bu.OooO00o r7 = r6.OooOoo0;
        if (r7 == C1371bu.OooO00o.OooOo0) goto L16;
        if (r7 != C1371bu.OooO00o.OooOo0O) goto L18;
    L16:
        if (r5 >= r4) goto L18;
        r4 = r5;
        r2 = r6;
        goto L18
    L9:
        if (r10[r6.OooOo0] == false) goto L10;
    L18:
        r3 = r3 + 1;
        goto L3
    L19:
        return r2;
    }

    public void OooOooO() {
        this.OooO00o = null;
        this.OooO0o0.clear();
        this.OooO0O0 = 0.0f;
        this.OooO0o = false;
    }

    public int OooOooo() {
        if (this.OooO00o == null) goto L5;
        int r0 = 4;
    L7:
        return (r0 + 8) + this.OooO0o0.OooOOOO();
    L5:
        r0 = 0;
        goto L7
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
        	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public java.lang.String Oooo000() {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r0v0 ??
            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:341)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:186)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:284)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:153)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:176)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
            	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:632)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:320)
            	at jadx.cli.SingleClassMode.process(SingleClassMode.java:61)
            	at jadx.cli.JadxCLI.runSave(JadxCLI.java:81)
            	at jadx.cli.JadxCLI.execute(JadxCLI.java:53)
            	at jadx.cli.JadxCLI.execute(JadxCLI.java:38)
            */
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ninja.engine.C2577o00ooooO.Oooo000():java.lang.String");
    }

    public void Oooo00O(C2635o0O0OOo0 r4, C1371bu r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.Oooo000 == false) goto L18;
        float r0 = this.OooO0o0.OooOOO0(r5);
        this.OooO0O0 += r5.Oooo00o * r0;
        this.OooO0o0.OooOOO(r5, r6);
        if (r6 == false) goto L9;
        r5.OooOO0O(this);
    L9:
        this.OooO0o0.OooO0oo(r4.OooOOOO.OooO0Oo[r5.Oooo00O], r0, r6);
        if (C2635o0O0OOo0.OooOoO0 == true) goto L12;
        return;
    L12:
        if (this.OooO0o0.OooO0Oo() != 0) goto L17;
        this.OooO0o = true;
        r4.OooO0O0 = true;
        return;
    L17:
        return;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public void clear() {
        this.OooO0o0.clear();
        this.OooO00o = null;
        this.OooO0O0 = 0.0f;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public C1371bu getKey() {
        return this.OooO00o;
    }

    @Override // com.ninja.engine.C2635o0O0OOo0.OooO00o
    public boolean isEmpty() {
        if (this.OooO00o == null) goto L5;
    L9:
        return false;
    L5:
        if (this.OooO0O0 != 0.0f) goto L9;
        if (this.OooO0o0.OooO0Oo() != 0) goto L9;
        return true;
    }

    public String toString() {
        return Oooo000();
    }

    public C2577o00ooooO(C2872o0o0000 r3) {
        this.OooO00o = null;
        this.OooO0O0 = 0.0f;
        this.OooO0OO = false;
        this.OooO0Oo = new ArrayList();
        this.OooO0o = false;
        this.OooO0o0 = new C2566o00ooo0(this, r3);
    }
}
