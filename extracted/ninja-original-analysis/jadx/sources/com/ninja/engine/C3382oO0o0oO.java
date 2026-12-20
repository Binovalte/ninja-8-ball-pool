package com.ninja.engine;

import android.database.Cursor;
import android.widget.Filter;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0oO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C3382oO0o0oO extends Filter {
    public OooO00o OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0oO$OooO00o */
    public interface OooO00o {
        CharSequence OooO00o(Cursor cursor);

        void OooO0O0(Cursor cursor);

        Cursor OooO0OO();

        Cursor OooO0Oo(CharSequence charSequence);
    }

    public C3382oO0o0oO(OooO00o oooO00o) {
        this.OooO00o = oooO00o;
    }

    @Override // android.widget.Filter
    public CharSequence convertResultToString(Object obj) {
        return this.OooO00o.OooO00o((Cursor) obj);
    }

    @Override // android.widget.Filter
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor cursorOooO0Oo = this.OooO00o.OooO0Oo(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (cursorOooO0Oo != null) {
            filterResults.count = cursorOooO0Oo.getCount();
        } else {
            filterResults.count = 0;
            cursorOooO0Oo = null;
        }
        filterResults.values = cursorOooO0Oo;
        return filterResults;
    }

    @Override // android.widget.Filter
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor cursorOooO0OO = this.OooO00o.OooO0OO();
        Object obj = filterResults.values;
        if (obj == null || obj == cursorOooO0OO) {
            return;
        }
        this.OooO00o.OooO0O0((Cursor) obj);
    }
}
