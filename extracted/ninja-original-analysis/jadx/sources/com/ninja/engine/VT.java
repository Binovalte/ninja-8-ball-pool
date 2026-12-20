package com.ninja.engine;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import com.yworks.util.annotation.Obfuscation;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Obfuscation(applyToMembers = false)
public class VT extends TableLayout {
    public OooO0OO OooOOoo;
    public OooO0O0 OooOo0;
    public OooO00o OooOo00;

    @Obfuscation
    public interface OooO00o {
        void OooO00o(View view, int i);
    }

    @Obfuscation
    public interface OooO0O0 {
        void OooO00o(View view, int i);
    }

    @Obfuscation(applyToMembers = false)
    public static class OooO0OO {
        public VT OooO00o;

        @Obfuscation
        public void OooO0O0(@InterfaceC1485da UT ut) {
            this.OooO00o.addView(ut);
            ut.OooO0O0(this.OooO00o);
        }

        @Obfuscation
        public void OooO0OO(@InterfaceC1485da List<UT> list) {
            for (UT ut : list) {
                this.OooO00o.addView(ut);
                ut.OooO0O0(this.OooO00o);
            }
        }

        @Obfuscation
        @InterfaceC0711Ka
        public UT OooO0Oo(int i) {
            View childAt = this.OooO00o.getChildAt(i);
            if (childAt instanceof UT) {
                return (UT) childAt;
            }
            return null;
        }

        @Obfuscation
        public void OooO0o(@InterfaceC0711Ka OooO00o oooO00o) {
            this.OooO00o.OooOo00 = oooO00o;
        }

        @Obfuscation
        @InterfaceC0711Ka
        public UT OooO0o0(int i) {
            VT vt = this.OooO00o;
            if (vt == null) {
                return null;
            }
            return (UT) LayoutInflater.from(vt.getContext()).inflate(i, (ViewGroup) null);
        }

        @Obfuscation
        public void OooO0oO(@InterfaceC0711Ka OooO0O0 oooO0O0) {
            this.OooO00o.OooOo0 = oooO0O0;
        }

        public final void OooO0oo(VT vt) {
            this.OooO00o = vt;
        }
    }

    public VT(Context context) {
        super(context);
    }

    @Obfuscation
    public void OooO00o(@InterfaceC1485da OooO0OO oooO0OO) {
        this.OooOOoo = oooO0OO;
    }

    @Obfuscation
    public void setAdapter(@InterfaceC1485da OooO0OO oooO0OO) {
        this.OooOOoo = oooO0OO;
        oooO0OO.OooO0oo(this);
    }

    @Obfuscation
    public void setOnItemClickListener(@InterfaceC0711Ka OooO00o oooO00o) {
        this.OooOo00 = oooO00o;
    }

    @Obfuscation
    public void setOnItemLongClickListener(@InterfaceC0711Ka OooO0O0 oooO0O0) {
        this.OooOo0 = oooO0O0;
    }

    public VT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
