package com.ninja.engine;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.app.framework.utils.ShellUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ninja.engine.xB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5455xB extends VA {
    public static final int o000000 = 0;
    public static final int o000000O = 1;
    public static final int o000OOo = 8;
    public static final int o0O0O00 = 4;
    public static final int o0OO00O = 1;
    public static final int oo0o0Oo = 2;
    public boolean o0OOO0o;
    public int o0Oo0oo;
    public ArrayList<VA> o0ooOO0;
    public boolean o0ooOOo;
    public int o0ooOoO;

    /* JADX INFO: renamed from: com.ninja.engine.xB$OooO00o */
    public class OooO00o extends C5006qB {
        public final /* synthetic */ VA OooO00o;

        public OooO00o(VA va) {
            this.OooO00o = va;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            this.OooO00o.o00000O0();
            va.oo0o0Oo(this);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xB$OooO0O0 */
    public class OooO0O0 extends C5006qB {
        public OooO0O0() {
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO0OO(@InterfaceC1485da VA va) {
            C5455xB.this.o0ooOO0.remove(va);
            if (C5455xB.this.Ooooooo()) {
                return;
            }
            C5455xB.this.o0ooOOo(VA.OooOO0O.OooO0OO, false);
            C5455xB c5455xB = C5455xB.this;
            c5455xB.OoooO = true;
            c5455xB.o0ooOOo(VA.OooOO0O.OooO0O0, false);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.xB$OooO0OO */
    public static class OooO0OO extends C5006qB {
        public C5455xB OooO00o;

        public OooO0OO(C5455xB c5455xB) {
            this.OooO00o = c5455xB;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooO0o0(@InterfaceC1485da VA va) {
            C5455xB c5455xB = this.OooO00o;
            if (c5455xB.o0OOO0o) {
                return;
            }
            c5455xB.o0000oo();
            this.OooO00o.o0OOO0o = true;
        }

        @Override // com.ninja.engine.C5006qB, com.ninja.engine.VA.OooOO0
        public void OooOOo0(@InterfaceC1485da VA va) {
            C5455xB c5455xB = this.OooO00o;
            int i = c5455xB.o0ooOoO - 1;
            c5455xB.o0ooOoO = i;
            if (i == 0) {
                c5455xB.o0OOO0o = false;
                c5455xB.OooOooo();
            }
            va.oo0o0Oo(this);
        }
    }

    public C5455xB() {
        this.o0ooOO0 = new ArrayList<>();
        this.o0ooOOo = true;
        this.o0OOO0o = false;
        this.o0Oo0oo = 0;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OooOOoo() {
        super.OooOOoo();
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).OooOOoo();
        }
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        if (o00Oo0(db.OooO0O0)) {
            for (VA va : this.o0ooOO0) {
                if (va.o00Oo0(db.OooO0O0)) {
                    va.OooOo00(db);
                    db.OooO0OO.add(va);
                }
            }
        }
    }

    @Override // com.ninja.engine.VA
    public void OooOo0O(DB db) {
        super.OooOo0O(db);
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).OooOo0O(db);
        }
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        if (o00Oo0(db.OooO0O0)) {
            for (VA va : this.o0ooOO0) {
                if (va.o00Oo0(db.OooO0O0)) {
                    va.OooOo0o(db);
                    db.OooO0OO.add(va);
                }
            }
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: OooOoOO */
    public VA clone() {
        C5455xB c5455xB = (C5455xB) super.clone();
        c5455xB.o0ooOO0 = new ArrayList<>();
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            c5455xB.o0000OOO(this.o0ooOO0.get(i).clone());
        }
        return c5455xB;
    }

    @Override // com.ninja.engine.VA
    public void OooOoo(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC1485da EB eb, @InterfaceC1485da EB eb2, @InterfaceC1485da ArrayList<DB> arrayList, @InterfaceC1485da ArrayList<DB> arrayList2) {
        long jOoooo00 = Ooooo00();
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            VA va = this.o0ooOO0.get(i);
            if (jOoooo00 > 0 && (this.o0ooOOo || i == 0)) {
                long jOoooo01 = va.Ooooo00();
                if (jOoooo01 > 0) {
                    va.o0000O00(jOoooo01 + jOoooo00);
                } else {
                    va.o0000O00(jOoooo00);
                }
            }
            va.OooOoo(viewGroup, eb, eb2, arrayList, arrayList2);
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public VA Oooo0OO(int i, boolean z) {
        for (int i2 = 0; i2 < this.o0ooOO0.size(); i2++) {
            this.o0ooOO0.get(i2).Oooo0OO(i, z);
        }
        return super.Oooo0OO(i, z);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public VA Oooo0o(@InterfaceC1485da Class<?> cls, boolean z) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).Oooo0o(cls, z);
        }
        return super.Oooo0o(cls, z);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public VA Oooo0o0(@InterfaceC1485da View view, boolean z) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).Oooo0o0(view, z);
        }
        return super.Oooo0o0(view, z);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    public VA Oooo0oO(@InterfaceC1485da String str, boolean z) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).Oooo0oO(str, z);
        }
        return super.Oooo0oO(str, z);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void OoooO00(ViewGroup viewGroup) {
        super.OoooO00(viewGroup);
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).OoooO00(viewGroup);
        }
    }

    @Override // com.ninja.engine.VA
    public boolean Ooooooo() {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            if (this.o0ooOO0.get(i).Ooooooo()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000, reason: merged with bridge method [inline-methods] */
    public C5455xB o0000O00(long j) {
        return (C5455xB) super.o0000O00(j);
    }

    @Override // com.ninja.engine.VA
    public void o0000(@InterfaceC0711Ka AbstractC5271uB abstractC5271uB) {
        super.o0000(abstractC5271uB);
        this.o0Oo0oo |= 2;
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).o0000(abstractC5271uB);
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o000000o(@InterfaceC0711Ka View view) {
        super.o000000o(view);
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).o000000o(view);
        }
    }

    @Override // com.ninja.engine.VA
    public void o00000O(boolean z) {
        super.o00000O(z);
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).o00000O(z);
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o00000O0() {
        if (this.o0ooOO0.isEmpty()) {
            o0000oo();
            OooOooo();
            return;
        }
        o000O000();
        if (this.o0ooOOo) {
            Iterator<VA> it = this.o0ooOO0.iterator();
            while (it.hasNext()) {
                it.next().o00000O0();
            }
            return;
        }
        for (int i = 1; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i - 1).OooO0o0(new OooO00o(this.o0ooOO0.get(i)));
        }
        VA va = this.o0ooOO0.get(0);
        if (va != null) {
            va.o00000O0();
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1300am(34)
    public void o00000OO(long j, long j2) {
        long jOooooo0 = Oooooo0();
        long j3 = 0;
        if (this.Oooo0O0 != null) {
            if (j < 0 && j2 < 0) {
                return;
            }
            if (j > jOooooo0 && j2 > jOooooo0) {
                return;
            }
        }
        boolean z = j < j2;
        if ((j >= 0 && j2 < 0) || (j <= jOooooo0 && j2 > jOooooo0)) {
            this.OoooO = false;
            o0ooOOo(VA.OooOO0O.OooO00o, z);
        }
        if (this.o0ooOOo) {
            for (int i = 0; i < this.o0ooOO0.size(); i++) {
                this.o0ooOO0.get(i).o00000OO(j, j2);
            }
        } else {
            int iO0000OoO = o0000OoO(j2);
            if (j >= j2) {
                while (iO0000OoO < this.o0ooOO0.size()) {
                    VA va = this.o0ooOO0.get(iO0000OoO);
                    long j4 = va.OooooO0;
                    long j5 = j - j4;
                    if (j5 < j3) {
                        break;
                    }
                    va.o00000OO(j5, j2 - j4);
                    iO0000OoO++;
                    j3 = 0;
                }
            } else {
                while (iO0000OoO >= 0) {
                    VA va2 = this.o0ooOO0.get(iO0000OoO);
                    long j6 = va2.OooooO0;
                    long j7 = j - j6;
                    va2.o00000OO(j7, j2 - j6);
                    if (j7 >= 0) {
                        break;
                    } else {
                        iO0000OoO--;
                    }
                }
            }
        }
        if (this.Oooo0O0 != null) {
            if ((j <= jOooooo0 || j2 > jOooooo0) && (j >= 0 || j2 < 0)) {
                return;
            }
            if (j > jOooooo0) {
                this.OoooO = true;
            }
            o0ooOOo(VA.OooOO0O.OooO0O0, z);
        }
    }

    @Override // com.ninja.engine.VA
    public void o00000o0(@InterfaceC0711Ka VA.OooO0o oooO0o) {
        super.o00000o0(oooO0o);
        this.o0Oo0oo |= 8;
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).o00000o0(oooO0o);
        }
    }

    @Override // com.ninja.engine.VA
    public void o00000oo(@InterfaceC0711Ka AbstractC0743Ld abstractC0743Ld) {
        super.o00000oo(abstractC0743Ld);
        this.o0Oo0oo |= 4;
        if (this.o0ooOO0 != null) {
            for (int i = 0; i < this.o0ooOO0.size(); i++) {
                this.o0ooOO0.get(i).o00000oo(abstractC0743Ld);
            }
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000O, reason: merged with bridge method [inline-methods] */
    public C5455xB OooO(@InterfaceC1485da Class<?> cls) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).OooO(cls);
        }
        return (C5455xB) super.OooO(cls);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000O0, reason: merged with bridge method [inline-methods] */
    public C5455xB OooO0o0(@InterfaceC1485da VA.OooOO0 oooOO0) {
        return (C5455xB) super.OooO0o0(oooOO0);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000O0O, reason: merged with bridge method [inline-methods] */
    public C5455xB OooO0o(@InterfaceC4558ooOOOoO int i) {
        for (int i2 = 0; i2 < this.o0ooOO0.size(); i2++) {
            this.o0ooOO0.get(i2).OooO0o(i);
        }
        return (C5455xB) super.OooO0o(i);
    }

    @InterfaceC1485da
    public C5455xB o0000OO(@InterfaceC1485da VA va) {
        o0000OOO(va);
        long j = this.OooOo0;
        if (j >= 0) {
            va.o00000Oo(j);
        }
        if ((this.o0Oo0oo & 1) != 0) {
            va.o0000Ooo(OoooOO0());
        }
        if ((this.o0Oo0oo & 2) != 0) {
            va.o0000(OoooOo0());
        }
        if ((this.o0Oo0oo & 4) != 0) {
            va.o00000oo(OoooOOo());
        }
        if ((this.o0Oo0oo & 8) != 0) {
            va.o00000o0(OoooO());
        }
        return this;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000OO0, reason: merged with bridge method [inline-methods] */
    public C5455xB OooOO0(@InterfaceC1485da String str) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).OooOO0(str);
        }
        return (C5455xB) super.OooOO0(str);
    }

    public final void o0000OOO(@InterfaceC1485da VA va) {
        this.o0ooOO0.add(va);
        va.Oooo0O0 = this;
    }

    public int o0000OOo() {
        return !this.o0ooOOo ? 1 : 0;
    }

    public int o0000Oo() {
        return this.o0ooOO0.size();
    }

    @InterfaceC0711Ka
    public VA o0000Oo0(int i) {
        if (i < 0 || i >= this.o0ooOO0.size()) {
            return null;
        }
        return this.o0ooOO0.get(i);
    }

    public final int o0000OoO(long j) {
        for (int i = 1; i < this.o0ooOO0.size(); i++) {
            if (this.o0ooOO0.get(i).OooooO0 > j) {
                return i - 1;
            }
        }
        return this.o0ooOO0.size() - 1;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000o, reason: merged with bridge method [inline-methods] */
    public C5455xB o000000(@InterfaceC1485da Class<?> cls) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).o000000(cls);
        }
        return (C5455xB) super.o000000(cls);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000o0, reason: merged with bridge method [inline-methods] */
    public C5455xB oo0o0Oo(@InterfaceC1485da VA.OooOO0 oooOO0) {
        return (C5455xB) super.oo0o0Oo(oooOO0);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000o0O, reason: merged with bridge method [inline-methods] */
    public C5455xB o0O0O00(@InterfaceC4558ooOOOoO int i) {
        for (int i2 = 0; i2 < this.o0ooOO0.size(); i2++) {
            this.o0ooOO0.get(i2).o0O0O00(i);
        }
        return (C5455xB) super.o0O0O00(i);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000o0o, reason: merged with bridge method [inline-methods] */
    public C5455xB o000OOo(@InterfaceC1485da View view) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).o000OOo(view);
        }
        return (C5455xB) super.o000OOo(view);
    }

    @Override // com.ninja.engine.VA
    public String o0000oO(String str) {
        String strO0000oO = super.o0000oO(str);
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strO0000oO);
            sb.append(ShellUtils.COMMAND_LINE_END);
            sb.append(this.o0ooOO0.get(i).o0000oO(str + C4316oo0o0OO0.OooO00o.OooOo0O));
            strO0000oO = sb.toString();
        }
        return strO0000oO;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000oO0, reason: merged with bridge method [inline-methods] */
    public C5455xB o000000O(@InterfaceC1485da String str) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).o000000O(str);
        }
        return (C5455xB) super.o000000O(str);
    }

    @InterfaceC1485da
    public C5455xB o0000oOO(@InterfaceC1485da VA va) {
        this.o0ooOO0.remove(va);
        va.Oooo0O0 = null;
        return this;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000oOo, reason: merged with bridge method [inline-methods] */
    public C5455xB o00000Oo(long j) {
        ArrayList<VA> arrayList;
        super.o00000Oo(j);
        if (this.OooOo0 >= 0 && (arrayList = this.o0ooOO0) != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.o0ooOO0.get(i).o00000Oo(j);
            }
        }
        return this;
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o0000oo0, reason: merged with bridge method [inline-methods] */
    public C5455xB o0000Ooo(@InterfaceC0711Ka TimeInterpolator timeInterpolator) {
        this.o0Oo0oo |= 1;
        ArrayList<VA> arrayList = this.o0ooOO0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                this.o0ooOO0.get(i).o0000Ooo(timeInterpolator);
            }
        }
        return (C5455xB) super.o0000Ooo(timeInterpolator);
    }

    @InterfaceC1485da
    public C5455xB o0000ooO(int i) {
        if (i == 0) {
            this.o0ooOOo = true;
        } else {
            if (i != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i);
            }
            this.o0ooOOo = false;
        }
        return this;
    }

    public final void o000O000() {
        OooO0OO oooO0OO = new OooO0OO(this);
        Iterator<VA> it = this.o0ooOO0.iterator();
        while (it.hasNext()) {
            it.next().OooO0o0(oooO0OO);
        }
        this.o0ooOoO = this.o0ooOO0.size();
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1485da
    /* JADX INFO: renamed from: o000OO, reason: merged with bridge method [inline-methods] */
    public C5455xB OooO0oO(@InterfaceC1485da View view) {
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            this.o0ooOO0.get(i).OooO0oO(view);
        }
        return (C5455xB) super.OooO0oO(view);
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1300am(34)
    public void o0OO00O() {
        this.Ooooo00 = 0L;
        OooO0O0 oooO0O0 = new OooO0O0();
        for (int i = 0; i < this.o0ooOO0.size(); i++) {
            VA va = this.o0ooOO0.get(i);
            va.OooO0o0(oooO0O0);
            va.o0OO00O();
            long jOooooo0 = va.Oooooo0();
            if (this.o0ooOOo) {
                this.Ooooo00 = Math.max(this.Ooooo00, jOooooo0);
            } else {
                long j = this.Ooooo00;
                va.OooooO0 = j;
                this.Ooooo00 = j + jOooooo0;
            }
        }
    }

    @Override // com.ninja.engine.VA
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    public void o0OOO0o(@InterfaceC0711Ka View view) {
        super.o0OOO0o(view);
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            this.o0ooOO0.get(i).o0OOO0o(view);
        }
    }

    @Override // com.ninja.engine.VA
    public boolean o0OoOo0() {
        int size = this.o0ooOO0.size();
        for (int i = 0; i < size; i++) {
            if (!this.o0ooOO0.get(i).o0OoOo0()) {
                return false;
            }
        }
        return true;
    }

    public C5455xB(@InterfaceC1485da Context context, @InterfaceC1485da AttributeSet attributeSet) {
        super(context, attributeSet);
        this.o0ooOO0 = new ArrayList<>();
        this.o0ooOOo = true;
        this.o0OOO0o = false;
        this.o0Oo0oo = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5501xw.OooO);
        o0000ooO(C1666gC.OooOO0O(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
