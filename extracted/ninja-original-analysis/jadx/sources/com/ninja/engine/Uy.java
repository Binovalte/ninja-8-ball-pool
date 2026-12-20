package com.ninja.engine;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.widget.SpinnerAdapter;

/* JADX INFO: loaded from: classes.dex */
public interface Uy extends SpinnerAdapter {

    public static final class OooO00o {
        public final Context OooO00o;
        public final LayoutInflater OooO0O0;
        public LayoutInflater OooO0OO;

        public OooO00o(@InterfaceC1485da Context context) {
            this.OooO00o = context;
            this.OooO0O0 = LayoutInflater.from(context);
        }

        @InterfaceC1485da
        public LayoutInflater OooO00o() {
            LayoutInflater layoutInflater = this.OooO0OO;
            return layoutInflater != null ? layoutInflater : this.OooO0O0;
        }

        @InterfaceC0711Ka
        public Resources.Theme OooO0O0() {
            LayoutInflater layoutInflater = this.OooO0OO;
            if (layoutInflater == null) {
                return null;
            }
            return layoutInflater.getContext().getTheme();
        }

        public void OooO0OO(@InterfaceC0711Ka Resources.Theme theme) {
            LayoutInflater layoutInflaterFrom;
            if (theme == null) {
                layoutInflaterFrom = null;
            } else {
                layoutInflaterFrom = theme.equals(this.OooO00o.getTheme()) ? this.OooO0O0 : LayoutInflater.from(new C3788oOo00OOo(this.OooO00o, theme));
            }
            this.OooO0OO = layoutInflaterFrom;
        }
    }

    @InterfaceC0711Ka
    Resources.Theme getDropDownViewTheme();

    void setDropDownViewTheme(@InterfaceC0711Ka Resources.Theme theme);
}
