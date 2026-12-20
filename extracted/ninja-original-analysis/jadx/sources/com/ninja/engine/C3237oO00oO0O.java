package com.ninja.engine;

import android.annotation.SuppressLint;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.text.DecimalFormat;

/* JADX INFO: renamed from: com.ninja.engine.oO00oO0O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3237oO00oO0O {
    public static final int OooO = 7;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 3;
    public static final int OooO0oO = 5;
    public static final int OooO0oo = 6;
    public static final int OooOO0 = 8;
    public static final int OooOO0O = 9;
    public static final int OooOO0o = 10;
    public static final String OooOOO = new String(new char[25]).replace((char) 0, ' ');
    public static int OooOOO0 = 25;
    public final C5450x6 OooO00o;
    public ConstraintLayout OooO0O0;

    public C3237oO00oO0O(ConstraintLayout constraintLayout) {
        this.OooO00o = new C5450x6();
        OooO00o(constraintLayout);
    }

    public final String OooO(int i) {
        String string = Long.toString(OooO0oo(i));
        String str = OooOOO + OooO0oO(i);
        return "CL Perf: " + (str.substring(str.length() - OooOOO0) + " = ") + string;
    }

    public void OooO00o(ConstraintLayout constraintLayout) {
        constraintLayout.OooOOO0(this.OooO00o);
        this.OooO0O0 = constraintLayout;
    }

    /* JADX INFO: renamed from: OooO0O0, reason: merged with bridge method [inline-methods] */
    public C3237oO00oO0O clone() {
        return new C3237oO00oO0O(this);
    }

    public final String OooO0OO(C3237oO00oO0O c3237oO00oO0O, int i) {
        String str = OooO0oo(i) + " -> " + c3237oO00oO0O.OooO0oo(i);
        String str2 = OooOOO + OooO0oO(i);
        return "CL Perf: " + (str2.substring(str2.length() - OooOOO0) + " = ") + str;
    }

    public final String OooO0Oo(DecimalFormat decimalFormat, C3237oO00oO0O c3237oO00oO0O, int i) {
        String str = OooO0o(decimalFormat, OooO0oo(i) * 1.0E-6f, 7) + " -> " + OooO0o(decimalFormat, c3237oO00oO0O.OooO0oo(i) * 1.0E-6f, 7) + "ms";
        String str2 = OooOOO + OooO0oO(i);
        return "CL Perf: " + (str2.substring(str2.length() - OooOOO0) + " = ") + str;
    }

    public final String OooO0o(DecimalFormat decimalFormat, float f, int i) {
        String str = new String(new char[i]).replace((char) 0, ' ') + decimalFormat.format(f);
        return str.substring(str.length() - i);
    }

    public void OooO0o0() {
        ConstraintLayout constraintLayout = this.OooO0O0;
        if (constraintLayout != null) {
            constraintLayout.OooOOO0(null);
        }
    }

    public String OooO0oO(int i) {
        switch (i) {
            case 1:
                return "NumberOfLayouts";
            case 2:
                return "MeasureCalls";
            case 3:
                return "ChildCount";
            case 4:
                return "ChildrenMeasures";
            case 5:
                return "MeasuresWidgetsDuration ";
            case 6:
                return "MeasureDuration";
            case 7:
                return "MeasuresLayoutDuration";
            case 8:
                return "SolverVariables";
            case 9:
                return "SolverEquations";
            case 10:
                return "SimpleEquations";
            default:
                return "";
        }
    }

    public long OooO0oo(int i) {
        switch (i) {
            case 1:
                return this.OooO00o.Oooo0o;
            case 2:
                return this.OooO00o.OoooO00;
            case 3:
                return this.OooO00o.Oooo;
            case 4:
                return this.OooO00o.Oooo0oO;
            case 5:
                return this.OooO00o.OooO00o;
            case 6:
                return this.OooO00o.Oooo0oo;
            case 7:
                return this.OooO00o.OooO0O0;
            case 8:
                return this.OooO00o.OoooO;
            case 9:
                return this.OooO00o.OoooO0O;
            case 10:
                return this.OooO00o.OoooOO0;
            default:
                return 0L;
        }
    }

    public final String OooOO0(DecimalFormat decimalFormat, int i) {
        String strOooO0o = OooO0o(decimalFormat, OooO0oo(i) * 1.0E-6f, 7);
        String str = OooOOO + OooO0oO(i);
        return "CL Perf: " + (str.substring(str.length() - OooOOO0) + " = ") + strOooO0o;
    }

    @SuppressLint({"LogConditional"})
    public final void OooOO0O(String str) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[2];
        StringBuilder sb = new StringBuilder();
        sb.append("CL Perf: --------  Performance .(");
        sb.append(stackTraceElement.getFileName());
        sb.append(":");
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")  ------ ");
        DecimalFormat decimalFormat = new DecimalFormat("###.000");
        OooOO0(decimalFormat, 5);
        OooOO0(decimalFormat, 7);
        OooOO0(decimalFormat, 6);
        OooO(1);
        OooO(2);
        OooO(3);
        OooO(4);
        OooO(8);
        OooO(9);
        OooO(10);
    }

    public void OooOO0o(String str) {
        OooOO0O(str);
    }

    public void OooOOO() {
        this.OooO00o.OooO0O0();
    }

    @SuppressLint({"LogConditional"})
    public void OooOOO0(String str, C3237oO00oO0O c3237oO00oO0O) {
        if (c3237oO00oO0O == null) {
            OooOO0O(str);
            return;
        }
        DecimalFormat decimalFormat = new DecimalFormat("###.000");
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder sb = new StringBuilder();
        sb.append("CL Perf: -=  Performance .(");
        sb.append(stackTraceElement.getFileName());
        sb.append(":");
        sb.append(stackTraceElement.getLineNumber());
        sb.append(")  =- ");
        OooO0Oo(decimalFormat, c3237oO00oO0O, 5);
        OooO0Oo(decimalFormat, c3237oO00oO0O, 7);
        OooO0Oo(decimalFormat, c3237oO00oO0O, 6);
        OooO0OO(c3237oO00oO0O, 1);
        OooO0OO(c3237oO00oO0O, 2);
        OooO0OO(c3237oO00oO0O, 3);
        OooO0OO(c3237oO00oO0O, 4);
        OooO0OO(c3237oO00oO0O, 8);
        OooO0OO(c3237oO00oO0O, 9);
        OooO0OO(c3237oO00oO0O, 10);
    }

    public C3237oO00oO0O(C3237oO00oO0O c3237oO00oO0O) {
        C5450x6 c5450x6 = new C5450x6();
        this.OooO00o = c5450x6;
        c5450x6.OooO00o(c3237oO00oO0O.OooO00o);
    }
}
