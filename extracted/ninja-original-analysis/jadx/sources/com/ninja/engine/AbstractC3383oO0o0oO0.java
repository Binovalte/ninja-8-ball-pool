package com.ninja.engine;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;

/* JADX INFO: renamed from: com.ninja.engine.oO0o0oO0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3383oO0o0oO0 extends BaseAdapter implements Filterable, C3382oO0o0oO.OooO00o {
    public static final int OooOoo = 2;

    @Deprecated
    public static final int OooOoo0 = 1;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOOoo;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public OooO00o OooOo;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public Cursor OooOo0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public boolean OooOo00;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public Context OooOo0O;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public int OooOo0o;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public C3382oO0o0oO OooOoO;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public DataSetObserver OooOoO0;

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
    public FilterQueryProvider OooOoOO;

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0oO0$OooO00o */
    public class OooO00o extends ContentObserver {
        public OooO00o() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            AbstractC3383oO0o0oO0.this.OooOO0O();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO0o0oO0$OooO0O0 */
    public class OooO0O0 extends DataSetObserver {
        public OooO0O0() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            AbstractC3383oO0o0oO0 abstractC3383oO0o0oO0 = AbstractC3383oO0o0oO0.this;
            abstractC3383oO0o0oO0.OooOOoo = true;
            abstractC3383oO0o0oO0.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            AbstractC3383oO0o0oO0 abstractC3383oO0o0oO0 = AbstractC3383oO0o0oO0.this;
            abstractC3383oO0o0oO0.OooOOoo = false;
            abstractC3383oO0o0oO0.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public AbstractC3383oO0o0oO0(Context context, Cursor cursor) {
        OooO0oO(context, cursor, 1);
    }

    public View OooO(Context context, Cursor cursor, ViewGroup viewGroup) {
        return OooOO0(context, cursor, viewGroup);
    }

    public CharSequence OooO00o(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    public void OooO0O0(Cursor cursor) {
        Cursor cursorOooOOO0 = OooOOO0(cursor);
        if (cursorOooOOO0 != null) {
            cursorOooOOO0.close();
        }
    }

    @Override // com.ninja.engine.C3382oO0o0oO.OooO00o
    public Cursor OooO0OO() {
        return this.OooOo0;
    }

    public Cursor OooO0Oo(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.OooOoOO;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.OooOo0;
    }

    public FilterQueryProvider OooO0o() {
        return this.OooOoOO;
    }

    public abstract void OooO0o0(View view, Context context, Cursor cursor);

    public void OooO0oO(Context context, Cursor cursor, int i) {
        OooO0O0 oooO0O0;
        if ((i & 1) == 1) {
            i |= 2;
            this.OooOo00 = true;
        } else {
            this.OooOo00 = false;
        }
        boolean z = cursor != null;
        this.OooOo0 = cursor;
        this.OooOOoo = z;
        this.OooOo0O = context;
        this.OooOo0o = z ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i & 2) == 2) {
            this.OooOo = new OooO00o();
            oooO0O0 = new OooO0O0();
        } else {
            oooO0O0 = null;
            this.OooOo = null;
        }
        this.OooOoO0 = oooO0O0;
        if (z) {
            OooO00o oooO00o = this.OooOo;
            if (oooO00o != null) {
                cursor.registerContentObserver(oooO00o);
            }
            DataSetObserver dataSetObserver = this.OooOoO0;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    @Deprecated
    public void OooO0oo(Context context, Cursor cursor, boolean z) {
        OooO0oO(context, cursor, z ? 1 : 2);
    }

    public abstract View OooOO0(Context context, Cursor cursor, ViewGroup viewGroup);

    public void OooOO0O() {
        Cursor cursor;
        if (!this.OooOo00 || (cursor = this.OooOo0) == null || cursor.isClosed()) {
            return;
        }
        this.OooOOoo = this.OooOo0.requery();
    }

    public void OooOO0o(FilterQueryProvider filterQueryProvider) {
        this.OooOoOO = filterQueryProvider;
    }

    public Cursor OooOOO0(Cursor cursor) {
        Cursor cursor2 = this.OooOo0;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            OooO00o oooO00o = this.OooOo;
            if (oooO00o != null) {
                cursor2.unregisterContentObserver(oooO00o);
            }
            DataSetObserver dataSetObserver = this.OooOoO0;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.OooOo0 = cursor;
        if (cursor != null) {
            OooO00o oooO00o2 = this.OooOo;
            if (oooO00o2 != null) {
                cursor.registerContentObserver(oooO00o2);
            }
            DataSetObserver dataSetObserver2 = this.OooOoO0;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.OooOo0o = cursor.getColumnIndexOrThrow("_id");
            this.OooOOoo = true;
            notifyDataSetChanged();
        } else {
            this.OooOo0o = -1;
            this.OooOOoo = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.OooOOoo || (cursor = this.OooOo0) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.OooOOoo) {
            return null;
        }
        this.OooOo0.moveToPosition(i);
        if (view == null) {
            view = OooO(this.OooOo0O, this.OooOo0, viewGroup);
        }
        OooO0o0(view, this.OooOo0O, this.OooOo0);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.OooOoO == null) {
            this.OooOoO = new C3382oO0o0oO(this);
        }
        return this.OooOoO;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        Cursor cursor;
        if (!this.OooOOoo || (cursor = this.OooOo0) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.OooOo0;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        Cursor cursor;
        if (this.OooOOoo && (cursor = this.OooOo0) != null && cursor.moveToPosition(i)) {
            return this.OooOo0.getLong(this.OooOo0o);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.OooOOoo) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.OooOo0.moveToPosition(i)) {
            if (view == null) {
                view = OooOO0(this.OooOo0O, this.OooOo0, viewGroup);
            }
            OooO0o0(view, this.OooOo0O, this.OooOo0);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    public AbstractC3383oO0o0oO0(Context context, Cursor cursor, int i) {
        OooO0oO(context, cursor, i);
    }

    public AbstractC3383oO0o0oO0(Context context, Cursor cursor, boolean z) {
        OooO0oO(context, cursor, z ? 1 : 2);
    }
}
