package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.ninja.engine.C2247o0000OOO;
import com.ninja.engine.InterfaceC1485da;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public static final boolean OoooOOo = false;
    public static final String OoooOo0 = "GridLayoutManager";
    public static final int OoooOoO = -1;
    public int Oooo;
    public boolean Oooo0oo;
    public final SparseIntArray OoooO;
    public View[] OoooO0;
    public int[] OoooO00;
    public final SparseIntArray OoooO0O;
    public OooO0OO OoooOO0;
    public boolean OoooOOO;
    public final Rect o000oOoO;

    public static final class OooO00o extends OooO0OO {
        public OooO00o() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.OooO0OO
        public int OooO0o(int r1) {
            return 1;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.OooO0OO
        public int OooO0o0(int r1, int r2) {
            return r1 % r2;
        }
    }

    public static class OooO0O0 extends RecyclerView.C0320OooOOo0 {
        public static final int OooO0oO = -1;
        public int OooO0o;
        public int OooO0o0;

        public OooO0O0(int r1, int r2) {
            super(r1, r2);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public int OooOO0() {
            return this.OooO0o0;
        }

        public int OooOO0O() {
            return this.OooO0o;
        }

        public OooO0O0(Context r1, AttributeSet r2) {
            super(r1, r2);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public OooO0O0(ViewGroup.LayoutParams r1) {
            super(r1);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public OooO0O0(ViewGroup.MarginLayoutParams r1) {
            super(r1);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }

        public OooO0O0(RecyclerView.C0320OooOOo0 r1) {
            super(r1);
            this.OooO0o0 = -1;
            this.OooO0o = 0;
        }
    }

    public static abstract class OooO0OO {
        public final SparseIntArray OooO00o;
        public final SparseIntArray OooO0O0;
        public boolean OooO0OO;
        public boolean OooO0Oo;

        public OooO0OO() {
            this.OooO00o = new SparseIntArray();
            this.OooO0O0 = new SparseIntArray();
            this.OooO0OO = false;
            this.OooO0Oo = false;
        }

        public static int OooO00o(SparseIntArray r4, int r5) {
            int r0 = r4.size() - 1;
            int r1 = 0;
        L3:
            if (r1 > r0) goto L8;
            int r2 = (r1 + r0) >>> 1;
            if (r4.keyAt(r2) < r5) goto L6;
            r0 = r2 - 1;
            goto L3
        L6:
            r1 = r2 + 1;
            goto L3
        L8:
            int r3 = r1 - 1;
            if (r3 >= 0) goto L11;
            return -1;
        L11:
            if (r3 < r4.size()) goto L13;
            return -1;
        L13:
            return r4.keyAt(r3);
        }

        public boolean OooO() {
            return this.OooO0Oo;
        }

        public int OooO0O0(int r3, int r4) {
            if (this.OooO0Oo == false) goto L5;
            int r0 = this.OooO0O0.get(r3, -1);
            if (r0 == (-1)) goto L9;
            return r0;
        L9:
            int r5 = OooO0Oo(r3, r4);
            this.OooO0O0.put(r3, r5);
            return r5;
        L5:
            return OooO0Oo(r3, r4);
        }

        public int OooO0OO(int r3, int r4) {
            if (this.OooO0OO == false) goto L5;
            int r0 = this.OooO00o.get(r3, -1);
            if (r0 == (-1)) goto L9;
            return r0;
        L9:
            int r5 = OooO0o0(r3, r4);
            this.OooO00o.put(r3, r5);
            return r5;
        L5:
            return OooO0o0(r3, r4);
        }

        public int OooO0Oo(int r7, int r8) {
            if (this.OooO0Oo == false) goto L10;
            int r0 = OooO00o(this.OooO0O0, r7);
            if (r0 == (-1)) goto L10;
            int r2 = this.OooO0O0.get(r0);
            int r3 = r0 + 1;
            int r4 = OooO0OO(r0, r8) + OooO0o(r0);
            if (r4 != r8) goto L11;
            r2 = r2 + 1;
        L9:
            r4 = 0;
        L11:
            int r1 = OooO0o(r7);
        L12:
            if (r3 >= r7) goto L20;
            int r5 = OooO0o(r3);
            r4 = r4 + r5;
            if (r4 != r8) goto L16;
            r2 = r2 + 1;
            r4 = 0;
        L18:
            r3 = r3 + 1;
            goto L12
        L16:
            if (r4 <= r8) goto L18;
            r2 = r2 + 1;
            r4 = r5;
            goto L18
        L20:
            if ((r4 + r1) > r8) goto L22;
            return r2;
        L22:
            return r2 + 1;
        L10:
            r2 = 0;
            r3 = 0;
            goto L9
        }

        public abstract int OooO0o(int r1);

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002b -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x002d -> B:17:0x0030). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x002f -> B:17:0x0030). Please report as a decompilation issue!!! */
        public int OooO0o0(int r6, int r7) {
            int r0 = OooO0o(r6);
            if (r0 != r7) goto L6;
            return 0;
        L6:
            if (this.OooO0OO == false) goto L10;
            int r2 = OooO00o(this.OooO00o, r6);
            if (r2 < 0) goto L10;
            int r3 = this.OooO00o.get(r2) + OooO0o(r2);
        L17:
            r2 = r2 + 1;
        L11:
            if (r2 >= r6) goto L19;
            int r4 = OooO0o(r2);
            r3 = r3 + r4;
            if (r3 != r7) goto L15;
            r3 = 0;
            goto L17
        L15:
            if (r3 <= r7) goto L17;
            r3 = r4;
            goto L17
        L19:
            if ((r0 + r3) > r7) goto L21;
            return r3;
        L21:
            return 0;
        L10:
            r2 = 0;
            r3 = 0;
            goto L11
        }

        public void OooO0oO() {
            this.OooO0O0.clear();
        }

        public void OooO0oo() {
            this.OooO00o.clear();
        }

        public boolean OooOO0() {
            return this.OooO0OO;
        }

        public void OooOO0O(boolean r2) {
            if (r2 == true) goto L4;
            this.OooO0O0.clear();
        L4:
            this.OooO0Oo = r2;
        }

        public void OooOO0o(boolean r2) {
            if (r2 == true) goto L4;
            this.OooO0O0.clear();
        L4:
            this.OooO0OO = r2;
        }
    }

    public GridLayoutManager(Context r1, int r2) {
        super(r1);
        this.Oooo0oo = false;
        this.Oooo = -1;
        this.OoooO0O = new SparseIntArray();
        this.OoooO = new SparseIntArray();
        this.OoooOO0 = new OooO00o();
        this.o000oOoO = new Rect();
        o00Oo0O0(r2);
    }

    public static int[] o0o0Oo(int[] r5, int r6, int r7) {
        int r0 = 1;
        if (r5 != null) goto L5;
    L8:
        r5 = new int[r6 + 1];
    L9:
        int r1 = 0;
        r5[0] = 0;
        int r2 = r7 / r6;
        int r8 = r7 % r6;
        int r3 = 0;
    L10:
        if (r0 > r6) goto L18;
        r1 = r1 + r8;
        if (r1 > 0) goto L14;
    L16:
        int r4 = r2;
    L17:
        r3 = r3 + r4;
        r5[r0] = r3;
        r0 = r0 + 1;
        goto L10
    L14:
        if ((r6 - r1) >= r8) goto L16;
        r4 = r2 + 1;
        r1 = r1 - r6;
        goto L17
    L18:
        return r5;
    L5:
        if (r5.length != (r6 + 1)) goto L8;
        if (r5[r5.length - 1] == r7) goto L9;
        goto L8
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean OooOo0(RecyclerView.C0320OooOOo0 r1) {
        return r1 instanceof OooO0O0;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoO(RecyclerView.C0330OooOooO r2) {
        if (this.OoooOOO == false) goto L7;
        return o00OOOO0(r2);
    L7:
        return super.OooOoO(r2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoOO(RecyclerView.C0330OooOooO r2) {
        if (this.OoooOOO == false) goto L7;
        return o00OOOO(r2);
    L7:
        return super.OooOoOO(r2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOoo(RecyclerView.C0330OooOooO r2) {
        if (this.OoooOOO == false) goto L7;
        return o00OOOO0(r2);
    L7:
        return super.OooOoo(r2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OooOooO(RecyclerView.C0330OooOooO r2) {
        if (this.OoooOOO == false) goto L7;
        return o00OOOO(r2);
    L7:
        return super.OooOooO(r2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 Oooo() {
        if (this.OooOOoo != 0) goto L7;
        return new OooO0O0(-2, -1);
    L7:
        return new OooO0O0(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 OoooO0(ViewGroup.LayoutParams r2) {
        if ((r2 instanceof ViewGroup.MarginLayoutParams) == false) goto L7;
        return new OooO0O0((ViewGroup.MarginLayoutParams) r2);
    L7:
        return new OooO0O0(r2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public RecyclerView.C0320OooOOo0 OoooO00(Context r2, AttributeSet r3) {
        return new OooO0O0(r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int OoooOoo(RecyclerView.OooOo r3, RecyclerView.C0330OooOooO r4) {
        if (this.OooOOoo != 1) goto L7;
        return this.Oooo;
    L7:
        if (r4.OooO0Oo() >= 1) goto L11;
        return 0;
    L11:
        return o00OOOoO(r3, r4, r4.OooO0Oo() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000(RecyclerView r1) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000o(@InterfaceC1485da RecyclerView.OooOo r1, @InterfaceC1485da RecyclerView.C0330OooOooO r2, @InterfaceC1485da C2247o0000OOO r3) {
        super.o0000o(r1, r2, r3);
        r3.o0000oOO(GridView.class.getName());
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public View o0000o0(View r24, int r25, RecyclerView.OooOo r26, RecyclerView.C0330OooOooO r27) {
        RecyclerView.OooOo r1 = r26;
        RecyclerView.C0330OooOooO r2 = r27;
        View r3 = Oooo0oO(r24);
        View r4 = null;
        if (r3 != null) goto L5;
        return null;
    L5:
        OooO0O0 r5 = (OooO0O0) r3.getLayoutParams();
        int r6 = r5.OooO0o0;
        int r7 = r5.OooO0o + r6;
        if (super.o0000o0(r24, r25, r26, r27) != null) goto L9;
        return null;
    L9:
        if (o00(r25) != 1) goto L11;
        boolean r8 = true;
    L13:
        if (r8 == this.OooOo) goto L15;
        int r9 = o000oOoO() - 1;
        int r10 = -1;
        int r12 = -1;
    L17:
        if (this.OooOOoo == 1) goto L19;
    L21:
        boolean r13 = false;
    L22:
        int r14 = o00OOOoO(r1, r2, r9);
        int r11 = r9;
        int r15 = 0;
        int r16 = -1;
        int r17 = -1;
        int r18 = 0;
        View r19 = null;
    L23:
        if (r11 == r10) goto L26;
        int r20 = o00OOOoO(r1, r2, r11);
        View r21 = OoooOO0(r11);
        if (r21 == r3) goto L26;
        if (r21.hasFocusable() == false) goto L35;
        if (r20 == r14) goto L35;
        if (r4 != null) goto L26;
        View r110 = r3;
        View r22 = r19;
    L33:
        int r111 = r15;
        int r23 = r10;
    L34:
        int r28 = r17;
        int r29 = r18;
    L75:
        r17 = r28;
        r18 = r29;
        r15 = r111;
        r19 = r22;
    L76:
        r11 = r11 + r12;
        r1 = r26;
        r2 = r27;
        r3 = r110;
        r10 = r23;
    L35:
        OooO0O0 r30 = (OooO0O0) r21.getLayoutParams();
        int r31 = r30.OooO0o0;
        r110 = r3;
        int r32 = r30.OooO0o + r31;
        if (r21.hasFocusable() == false) goto L41;
        if (r31 != r6) goto L41;
        if (r32 != r7) goto L41;
        return r21;
    L41:
        if (r21.hasFocusable() == false) goto L44;
        if (r4 != null) goto L44;
    L46:
        r22 = r19;
    L47:
        r111 = r15;
        r23 = r10;
        r28 = r17;
        r29 = r18;
    L71:
        if (r21.hasFocusable() == false) goto L73;
        r16 = r30.OooO0o0;
        r17 = r28;
        r18 = r29;
        r19 = r22;
        r4 = r21;
        r15 = Math.min(r32, r7) - Math.max(r31, r6);
        goto L76
    L73:
        int r33 = r30.OooO0o0;
        r18 = Math.min(r32, r7) - Math.max(r31, r6);
        r17 = r33;
        r15 = r111;
        r19 = r21;
    L44:
        if (r21.hasFocusable() == true) goto L48;
        if (r19 == null) goto L46;
    L48:
        r22 = r19;
        int r34 = Math.min(r32, r7) - Math.max(r31, r6);
        if (r21.hasFocusable() == false) goto L58;
        if (r34 > r15) goto L47;
        if (r34 != r15) goto L33;
        if (r31 <= r16) goto L55;
        boolean r35 = true;
    L56:
        if (r13 != r35) goto L33;
    L55:
        r35 = false;
        goto L56
    L58:
        if (r4 != null) goto L33;
        r111 = r15;
        r23 = r10;
        boolean r112 = true;
        if (o0000oo(r21, false, true) == false) goto L34;
        r29 = r18;
        if (r34 <= r29) goto L64;
        r28 = r17;
        goto L71
    L64:
        if (r34 != r29) goto L74;
        r28 = r17;
        if (r31 > r28) goto L69;
        r112 = false;
    L69:
        if (r13 != r112) goto L75;
    L74:
        r28 = r17;
    L26:
        View r210 = r19;
        if (r4 == null) goto L80;
        return r4;
    L80:
        return r210;
    L19:
        if (o00O0Oo() == false) goto L21;
        r13 = true;
        goto L22
    L15:
        r10 = o000oOoO();
        r9 = 0;
        r12 = 1;
        goto L17
    L11:
        r8 = false;
        goto L13
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000oOo(RecyclerView.OooOo r8, RecyclerView.C0330OooOooO r9, View r10, C2247o0000OOO r11) {
        ViewGroup.LayoutParams r0 = r10.getLayoutParams();
        if ((r0 instanceof OooO0O0) == true) goto L6;
        super.o0000oOO(r10, r11);
        return;
    L6:
        OooO0O0 r1 = (OooO0O0) r0;
        int r12 = o00OOOoO(r8, r9, r1.OooO0Oo());
        if (this.OooOOoo != 0) goto L10;
        int r2 = r1.OooOO0();
        int r3 = r1.OooOO0O();
        boolean r5 = false;
        boolean r6 = false;
        int r4 = 1;
        int r7 = r12;
    L9:
        r11.o0000ooO(C2247o0000OOO.C2250OooO0oO.OooOO0(r2, r3, r7, r4, r5, r6));
        return;
    L10:
        r7 = r1.OooOO0();
        r4 = r1.OooOO0O();
        r5 = false;
        r6 = false;
        r3 = 1;
        r2 = r12;
        goto L9
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o0000ooO(RecyclerView r1, int r2, int r3) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O000(RecyclerView r1, int r2, int r3, int r4) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000O0O(RecyclerView.OooOo r2, RecyclerView.C0330OooOooO r3) {
        if (r3.OooOO0() == false) goto L5;
        o00OOO0();
    L5:
        super.o000O0O(r2, r3);
        o00OOO();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Oo0(RecyclerView.C0330OooOooO r1) {
        super.o000Oo0(r1);
        this.Oooo0oo = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000OoO(RecyclerView r1, int r2, int r3) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000Ooo(RecyclerView r1, int r2, int r3, Object r4) {
        this.OoooOO0.OooO0oo();
        this.OoooOO0.OooO0oO();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00(int r1, RecyclerView.OooOo r2, RecyclerView.C0330OooOooO r3) {
        o00Oo0o0();
        oOooo0o();
        return super.o000o00(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o000o00o(int r1, RecyclerView.OooOo r2, RecyclerView.C0330OooOooO r3) {
        o00Oo0o0();
        oOooo0o();
        return super.o000o00o(r1, r2, r3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public void o000o0o0(Rect r5, int r6, int r7) {
        if (this.OoooO00 != null) goto L5;
        super.o000o0o0(r5, r6, r7);
    L5:
        int r0 = o00oO0o() + o00oO0O();
        int r1 = o0ooOOo() + o00ooo();
        if (this.OooOOoo != 1) goto L8;
        int r8 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(r7, r5.height() + r1, o00Ooo());
        int[] r9 = this.OoooO00;
        int r10 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(r6, r9[r9.length - 1] + r0, o00o0O());
    L9:
        o000o0Oo(r10, r8);
        return;
    L8:
        r10 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(r6, r5.width() + r0, o00o0O());
        int[] r11 = this.OoooO00;
        r8 = RecyclerView.AbstractC0317OooOOOo.OooOo0O(r7, r11[r11.length - 1] + r1, o00Ooo());
        goto L9
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public boolean o000ooO() {
        if (this.OooOooO == null) goto L5;
    L7:
        return false;
    L5:
        if (this.Oooo0oo == true) goto L7;
        return true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o000ooo0(RecyclerView.C0330OooOooO r6, LinearLayoutManager.OooO0OO r7, RecyclerView.AbstractC0317OooOOOo.OooO0OO r8) {
        int r0 = this.Oooo;
        int r2 = 0;
    L4:
        if (r2 >= this.Oooo) goto L9;
        if (r7.OooO0OO(r6) == false) goto L13;
        if (r0 <= 0) goto L14;
        int r3 = r7.OooO0Oo;
        r8.OooO00o(r3, Math.max(0, r7.OooO0oO));
        r0 = r0 - this.OoooOO0.OooO0o(r3);
        r7.OooO0Oo += r7.OooO0o0;
        r2 = r2 + 1;
        goto L4
    L14:
        return;
    L13:
        return;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public View o00O0O00(RecyclerView.OooOo r9, RecyclerView.C0330OooOooO r10, boolean r11, boolean r12) {
        int r13 = o000oOoO();
        int r0 = 1;
        if (r12 == false) goto L5;
        int r14 = o000oOoO() - 1;
        int r15 = -1;
        r0 = -1;
    L6:
        int r1 = r10.OooO0Oo();
        o0O0ooO();
        int r2 = this.OooOo0.OooOOO();
        int r3 = this.OooOo0.OooO();
        View r4 = null;
        View r5 = null;
    L7:
        if (r14 == r15) goto L27;
        View r6 = OoooOO0(r14);
        int r7 = o0ooOoO(r6);
        if (r7 < 0) goto L26;
        if (r7 >= r1) goto L26;
        if (o00OOoo(r9, r10, r7) != 0) goto L26;
        if (((RecyclerView.C0320OooOOo0) r6.getLayoutParams()).OooO0oO() == false) goto L19;
        if (r5 != null) goto L26;
        r5 = r6;
        goto L26
    L19:
        if (this.OooOo0.OooO0oO(r6) < r3) goto L21;
    L24:
        if (r4 != null) goto L26;
        r4 = r6;
        goto L26
    L21:
        if (this.OooOo0.OooO0Oo(r6) < r2) goto L24;
        return r6;
    L26:
        r14 = r14 + r0;
        goto L7
    L27:
        if (r4 == null) goto L30;
        return r4;
    L30:
        return r5;
    L5:
        r15 = r13;
        r14 = 0;
        goto L6
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o00O0Ooo(RecyclerView.OooOo r18, RecyclerView.C0330OooOooO r19, LinearLayoutManager.OooO0OO r20, LinearLayoutManager.OooO0O0 r21) {
        int r3 = this.OooOo0.OooOOO0();
        if (r3 == 1073741824) goto L5;
        boolean r9 = true;
    L7:
        if (o000oOoO() <= 0) goto L9;
        int r10 = this.OoooO00[this.Oooo];
    L10:
        if (r9 == false) goto L13;
        o00Oo0o0();
    L13:
        if (r20.OooO0o0 != 1) goto L15;
        boolean r11 = true;
    L16:
        int r12 = this.Oooo;
        if (r11 == true) goto L19;
        r12 = o00OOoo(r18, r19, r20.OooO0Oo) + o00OOooO(r18, r19, r20.OooO0Oo);
    L19:
        int r13 = 0;
    L21:
        if (r13 >= this.Oooo) goto L36;
        if (r20.OooO0OO(r19) == false) goto L36;
        if (r12 <= 0) goto L36;
        int r14 = r20.OooO0Oo;
        int r15 = o00OOooO(r18, r19, r14);
        if (r15 > this.Oooo) goto L35;
        r12 = r12 - r15;
        if (r12 < 0) goto L36;
        View r5 = r20.OooO0o0(r18);
        if (r5 == null) goto L36;
        this.OoooO0[r13] = r5;
        r13 = r13 + 1;
        goto L21
    L35:
        throw new IllegalArgumentException("Item at position " + r14 + " requires " + r15 + " spans but GridLayoutManager has only " + this.Oooo + " spans.");
    L36:
        if (r13 != 0) goto L39;
        r21.OooO0O0 = true;
        return;
    L39:
        o00OOO00(r18, r19, r13, r11);
        float r0 = 0.0f;
        int r1 = 0;
        int r6 = 0;
    L40:
        if (r1 >= r13) goto L56;
        View r16 = this.OoooO0[r1];
        if (r20.OooOO0o != null) goto L46;
        if (r11 == false) goto L45;
        OooOO0(r16);
    L49:
        OooOOo(r16, this.o000oOoO);
        o00Oo00(r16, r3, false);
        int r17 = this.OooOo0.OooO0o0(r16);
        if (r17 <= r6) goto L52;
        r6 = r17;
    L52:
        float r110 = (this.OooOo0.OooO0o(r16) * 1.0f) / ((OooO0O0) r16.getLayoutParams()).OooO0o;
        if (r110 <= r0) goto L55;
        r0 = r110;
    L55:
        r1 = r1 + 1;
        goto L40
    L45:
        OooOO0O(r16, 0);
        goto L49
    L46:
        if (r11 == false) goto L48;
        OooO0oo(r16);
        goto L49
    L48:
        OooO(r16, 0);
        goto L49
    L56:
        if (r9 == false) goto L63;
        o00OoOoO(r0, r10);
        int r2 = 0;
        r6 = 0;
    L58:
        if (r2 >= r13) goto L63;
        View r4 = this.OoooO0[r2];
        o00Oo00(r4, 1073741824, true);
        int r7 = this.OooOo0.OooO0o0(r4);
        if (r7 <= r6) goto L62;
        r6 = r7;
    L62:
        r2 = r2 + 1;
    L63:
        int r8 = 0;
    L64:
        if (r8 >= r13) goto L74;
        View r22 = this.OoooO0[r8];
        if (this.OooOo0.OooO0o0(r22) == r6) goto L73;
        OooO0O0 r23 = (OooO0O0) r22.getLayoutParams();
        Rect r24 = r23.OooO0O0;
        int r111 = ((r24.top + r24.bottom) + ((ViewGroup.MarginLayoutParams) r23).topMargin) + ((ViewGroup.MarginLayoutParams) r23).bottomMargin;
        int r112 = ((r24.left + r24.right) + ((ViewGroup.MarginLayoutParams) r23).leftMargin) + ((ViewGroup.MarginLayoutParams) r23).rightMargin;
        int r25 = o00OOOo0(r23.OooO0o0, r23.OooO0o);
        if (this.OooOOoo != 1) goto L70;
        int r26 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(r25, 1073741824, r112, ((ViewGroup.MarginLayoutParams) r23).width, false);
        int r27 = View.MeasureSpec.makeMeasureSpec(r6 - r111, 1073741824);
    L71:
        o00Oo00o(r22, r26, r27, true);
        goto L73
    L70:
        int r113 = View.MeasureSpec.makeMeasureSpec(r6 - r112, 1073741824);
        r27 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(r25, 1073741824, r111, ((ViewGroup.MarginLayoutParams) r23).height, false);
        r26 = r113;
    L73:
        r8 = r8 + 1;
        goto L64
    L74:
        r21.OooO00o = r6;
        if (this.OooOOoo != 1) goto L82;
        if (r20.OooO0o != (-1)) goto L80;
        int r28 = r20.OooO0O0;
        int r29 = r28 - r6;
    L79:
        int r30 = r29;
        int r31 = 0;
        int r32 = 0;
    L86:
        int r33 = 0;
    L87:
        if (r33 >= r13) goto L102;
        View r114 = this.OoooO0[r33];
        OooO0O0 r115 = (OooO0O0) r114.getLayoutParams();
        if (this.OooOOoo == 1) goto L91;
        int r34 = o0ooOOo() + this.OoooO00[r115.OooO0o0];
        int r116 = r34;
        int r117 = r31;
        int r118 = r32;
        r28 = this.OooOo0.OooO0o(r114) + r34;
    L96:
        o0000O0(r114, r118, r116, r117, r28);
        if (r115.OooO0oO() == false) goto L99;
    L100:
        r21.OooO0OO = true;
    L101:
        r21.OooO0Oo |= r114.hasFocusable();
        r33 = r33 + 1;
        r28 = r28;
        r31 = r117;
        r32 = r118;
        r30 = r116;
        goto L87
    L99:
        if (r115.OooO0o() == false) goto L101;
    L91:
        if (o00O0Oo() == false) goto L94;
        int r35 = o00oO0o() + this.OoooO00[this.Oooo - r115.OooO0o0];
        r117 = r35;
        r118 = r35 - this.OooOo0.OooO0o(r114);
    L93:
        r116 = r30;
        goto L96
    L94:
        int r36 = o00oO0o() + this.OoooO00[r115.OooO0o0];
        r118 = r36;
        r117 = this.OooOo0.OooO0o(r114) + r36;
        goto L93
    L102:
        Arrays.fill(this.OoooO0, null);
        return;
    L80:
        r29 = r20.OooO0O0;
        r28 = r29 + r6;
        goto L79
    L82:
        if (r20.OooO0o != (-1)) goto L85;
        int r37 = r20.OooO0O0;
        int r38 = r37 - r6;
    L84:
        r32 = r38;
        r30 = 0;
        r31 = r37;
        r28 = 0;
        goto L86
    L85:
        r38 = r20.OooO0O0;
        r37 = r38 + r6;
        goto L84
    L15:
        r11 = false;
        goto L16
    L9:
        r10 = 0;
        goto L10
    L5:
        r9 = false;
        goto L7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o00O0o0(RecyclerView.OooOo r2, RecyclerView.C0330OooOooO r3, LinearLayoutManager.OooO00o r4, int r5) {
        super.o00O0o0(r2, r3, r4, r5);
        o00Oo0o0();
        if (r3.OooO0Oo() > 0) goto L5;
    L7:
        oOooo0o();
        return;
    L5:
        if (r3.OooOO0() == true) goto L7;
        o00OOOOo(r2, r3, r4, r5);
        goto L7
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public void o00OO0(boolean r2) {
        if (r2 == true) goto L6;
        super.o00OO0(false);
        return;
    L6:
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final void o00OOO() {
        this.OoooO0O.clear();
        this.OoooO.clear();
    }

    public final void o00OOO0() {
        int r0 = o000oOoO();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        OooO0O0 r2 = (OooO0O0) OoooOO0(r1).getLayoutParams();
        int r3 = r2.OooO0Oo();
        this.OoooO0O.put(r3, r2.OooOO0O());
        this.OoooO.put(r3, r2.OooOO0());
        r1 = r1 + 1;
        goto L3
    }

    public final void o00OOO00(RecyclerView.OooOo r5, RecyclerView.C0330OooOooO r6, int r7, boolean r8) {
        int r0 = 0;
        if (r8 == false) goto L5;
        int r9 = r7;
        int r10 = 0;
        int r1 = 1;
    L6:
        if (r10 == r9) goto L8;
        View r2 = this.OoooO0[r10];
        OooO0O0 r3 = (OooO0O0) r2.getLayoutParams();
        int r4 = o00OOooO(r5, r6, o0ooOoO(r2));
        r3.OooO0o = r4;
        r3.OooO0o0 = r0;
        r0 = r0 + r4;
        r10 = r10 + r1;
        goto L6
    L8:
        return;
    L5:
        r10 = r7 - 1;
        r9 = -1;
        r1 = -1;
        goto L6
    }

    public final void o00OOO0O(int r3) {
        this.OoooO00 = o0o0Oo(this.OoooO00, this.Oooo, r3);
    }

    public final int o00OOOO(RecyclerView.C0330OooOooO r7) {
        if (o000oOoO() != 0) goto L5;
    L17:
        return 0;
    L5:
        if (r7.OooO0Oo() == 0) goto L17;
        o0O0ooO();
        View r0 = o00O00O(!o00O0OoO(), true);
        View r3 = o00O00(!o00O0OoO(), true);
        if (r0 == null) goto L17;
        if (r3 == null) goto L17;
        if (o00O0OoO() == false) goto L14;
        int r1 = this.OooOo0.OooO0Oo(r3) - this.OooOo0.OooO0oO(r0);
        int r2 = this.OoooOO0.OooO0O0(o0ooOoO(r0), this.Oooo);
        return (int) ((r1 / ((this.OoooOO0.OooO0O0(o0ooOoO(r3), this.Oooo) - r2) + 1)) * (this.OoooOO0.OooO0O0(r7.OooO0Oo() - 1, this.Oooo) + 1));
    L14:
        return this.OoooOO0.OooO0O0(r7.OooO0Oo() - 1, this.Oooo) + 1;
    }

    public final int o00OOOO0(RecyclerView.C0330OooOooO r10) {
        if (o000oOoO() != 0) goto L5;
    L19:
        return 0;
    L5:
        if (r10.OooO0Oo() == 0) goto L19;
        o0O0ooO();
        boolean r0 = o00O0OoO();
        View r2 = o00O00O(!r0, true);
        View r4 = o00O00(!r0, true);
        if (r2 == null) goto L19;
        if (r4 == null) goto L19;
        int r5 = this.OoooOO0.OooO0O0(o0ooOoO(r2), this.Oooo);
        int r6 = this.OoooOO0.OooO0O0(o0ooOoO(r4), this.Oooo);
        int r7 = Math.min(r5, r6);
        int r8 = Math.max(r5, r6);
        int r11 = this.OoooOO0.OooO0O0(r10.OooO0Oo() - 1, this.Oooo) + 1;
        if (this.OooOo == false) goto L14;
        int r12 = Math.max(0, (r11 - r8) - 1);
    L15:
        if (r0 == true) goto L18;
        return r12;
    L18:
        return Math.round((r12 * (Math.abs(this.OooOo0.OooO0Oo(r4) - this.OooOo0.OooO0oO(r2)) / ((this.OoooOO0.OooO0O0(o0ooOoO(r4), this.Oooo) - this.OoooOO0.OooO0O0(o0ooOoO(r2), this.Oooo)) + 1))) + (this.OooOo0.OooOOO() - this.OooOo0.OooO0oO(r2)));
    L14:
        r12 = Math.max(0, r7);
        goto L15
    }

    public final void o00OOOOo(RecyclerView.OooOo r5, RecyclerView.C0330OooOooO r6, LinearLayoutManager.OooO00o r7, int r8) {
        if (r8 != 1) goto L5;
        boolean r9 = true;
    L6:
        int r1 = o00OOoo(r5, r6, r7.OooO0O0);
        if (r9 == false) goto L12;
    L8:
        if (r1 <= 0) goto L23;
        int r10 = r7.OooO0O0;
        if (r10 <= 0) goto L24;
        int r11 = r10 - 1;
        r7.OooO0O0 = r11;
        r1 = o00OOoo(r5, r6, r11);
        goto L8
    L24:
        return;
    L23:
        return;
    L12:
        int r12 = r6.OooO0Oo() - 1;
        int r0 = r7.OooO0O0;
    L13:
        if (r0 >= r12) goto L17;
        int r2 = r0 + 1;
        int r3 = o00OOoo(r5, r6, r2);
        if (r3 <= r1) goto L17;
        r0 = r2;
        r1 = r3;
    L17:
        r7.OooO0O0 = r0;
        return;
    L5:
        r9 = false;
        goto L6
    }

    public int o00OOOo() {
        return this.Oooo;
    }

    public int o00OOOo0(int r4, int r5) {
        if (this.OooOOoo == 1) goto L5;
    L8:
        int[] r0 = this.OoooO00;
        return r0[r5 + r4] - r0[r4];
    L5:
        if (o00O0Oo() == false) goto L8;
        int[] r1 = this.OoooO00;
        int r2 = this.Oooo;
        return r1[r2 - r4] - r1[(r2 - r4) - r5];
    }

    public final int o00OOOoO(RecyclerView.OooOo r1, RecyclerView.C0330OooOooO r2, int r3) {
        if (r2.OooOO0() == false) goto L5;
        int r4 = r1.OooO0oO(r3);
        if (r4 != (-1)) goto L11;
        StringBuilder r5 = new StringBuilder();
        r5.append("Cannot find span size for pre layout position. ");
        r5.append(r3);
        return 0;
    L11:
        return this.OoooOO0.OooO0O0(r4, this.Oooo);
    L5:
        return this.OoooOO0.OooO0O0(r3, this.Oooo);
    }

    public final int o00OOoo(RecyclerView.OooOo r2, RecyclerView.C0330OooOooO r3, int r4) {
        if (r3.OooOO0() == false) goto L5;
        int r5 = this.OoooO.get(r4, -1);
        if (r5 == (-1)) goto L9;
        return r5;
    L9:
        int r6 = r2.OooO0oO(r4);
        if (r6 != (-1)) goto L14;
        StringBuilder r7 = new StringBuilder();
        r7.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
        r7.append(r4);
        return 0;
    L14:
        return this.OoooOO0.OooO0OO(r6, this.Oooo);
    L5:
        return this.OoooOO0.OooO0OO(r4, this.Oooo);
    }

    public final int o00OOooO(RecyclerView.OooOo r2, RecyclerView.C0330OooOooO r3, int r4) {
        if (r3.OooOO0() == false) goto L5;
        int r5 = this.OoooO0O.get(r4, -1);
        if (r5 == (-1)) goto L9;
        return r5;
    L9:
        int r6 = r2.OooO0oO(r4);
        if (r6 != (-1)) goto L14;
        StringBuilder r7 = new StringBuilder();
        r7.append("Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:");
        r7.append(r4);
        return 1;
    L14:
        return this.OoooOO0.OooO0o(r6);
    L5:
        return this.OoooOO0.OooO0o(r4);
    }

    public OooO0OO o00OOooo() {
        return this.OoooOO0;
    }

    public final void o00Oo00(View r9, int r10, boolean r11) {
        OooO0O0 r0 = (OooO0O0) r9.getLayoutParams();
        Rect r1 = r0.OooO0O0;
        int r2 = ((r1.top + r1.bottom) + ((ViewGroup.MarginLayoutParams) r0).topMargin) + ((ViewGroup.MarginLayoutParams) r0).bottomMargin;
        int r3 = ((r1.left + r1.right) + ((ViewGroup.MarginLayoutParams) r0).leftMargin) + ((ViewGroup.MarginLayoutParams) r0).rightMargin;
        int r4 = o00OOOo0(r0.OooO0o0, r0.OooO0o);
        if (this.OooOOoo != 1) goto L5;
        int r12 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(r4, r10, r3, ((ViewGroup.MarginLayoutParams) r0).width, false);
        int r5 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(this.OooOo0.OooOOOO(), o0OoOo0(), r2, ((ViewGroup.MarginLayoutParams) r0).height, true);
    L6:
        o00Oo00o(r9, r12, r5, r11);
        return;
    L5:
        int r13 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(r4, r10, r2, ((ViewGroup.MarginLayoutParams) r0).height, false);
        int r6 = RecyclerView.AbstractC0317OooOOOo.OoooOOO(this.OooOo0.OooOOOO(), o000000O(), r3, ((ViewGroup.MarginLayoutParams) r0).width, true);
        r5 = r13;
        r12 = r6;
        goto L6
    }

    public boolean o00Oo000() {
        return this.OoooOOO;
    }

    public final void o00Oo00o(View r2, int r3, int r4, boolean r5) {
        RecyclerView.C0320OooOOo0 r0 = (RecyclerView.C0320OooOOo0) r2.getLayoutParams();
        if (r5 == false) goto L5;
        boolean r6 = o000oo0(r2, r3, r4, r0);
    L6:
        if (r6 == false) goto L9;
        r2.measure(r3, r4);
        return;
    L9:
        return;
    L5:
        r6 = o000oOoo(r2, r3, r4, r0);
        goto L6
    }

    public void o00Oo0O(OooO0OO r1) {
        this.OoooOO0 = r1;
    }

    public void o00Oo0O0(int r4) {
        if (r4 != this.Oooo) goto L5;
        return;
    L5:
        this.Oooo0oo = true;
        if (r4 < 1) goto L10;
        this.Oooo = r4;
        this.OoooOO0.OooO0oo();
        o000OooO();
        return;
    L10:
        throw new IllegalArgumentException("Span count should be at least 1. Provided " + r4);
    }

    public void o00Oo0Oo(boolean r1) {
        this.OoooOOO = r1;
    }

    public final void o00Oo0o0() {
        if (o00O0OOO() != 1) goto L6;
        int r0 = o000000() - o00oO0O();
        int r1 = o00oO0o();
    L7:
        o00OOO0O(r0 - r1);
        return;
    L6:
        r0 = Ooooooo() - o00ooo();
        r1 = o0ooOOo();
        goto L7
    }

    public final void o00OoOoO(float r2, int r3) {
        o00OOO0O(Math.max(Math.round(r2 * this.Oooo), r3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0317OooOOOo
    public int o0OO00O(RecyclerView.OooOo r3, RecyclerView.C0330OooOooO r4) {
        if (this.OooOOoo != 0) goto L7;
        return this.Oooo;
    L7:
        if (r4.OooO0Oo() >= 1) goto L11;
        return 0;
    L11:
        return o00OOOoO(r3, r4, r4.OooO0Oo() - 1) + 1;
    }

    public final void oOooo0o() {
        View[] r0 = this.OoooO0;
        if (r0 != null) goto L5;
    L6:
        this.OoooO0 = new View[this.Oooo];
        return;
    L5:
        if (r0.length != this.Oooo) goto L6;
    }

    public GridLayoutManager(Context r1, int r2, int r3, boolean r4) {
        super(r1, r3, r4);
        this.Oooo0oo = false;
        this.Oooo = -1;
        this.OoooO0O = new SparseIntArray();
        this.OoooO = new SparseIntArray();
        this.OoooOO0 = new OooO00o();
        this.o000oOoO = new Rect();
        o00Oo0O0(r2);
    }

    public GridLayoutManager(Context r2, AttributeSet r3, int r4, int r5) {
        super(r2, r3, r4, r5);
        this.Oooo0oo = false;
        this.Oooo = -1;
        this.OoooO0O = new SparseIntArray();
        this.OoooO = new SparseIntArray();
        this.OoooOO0 = new OooO00o();
        this.o000oOoO = new Rect();
        o00Oo0O0(RecyclerView.AbstractC0317OooOOOo.o0OOO0o(r2, r3, r4, r5).OooO0O0);
    }
}
