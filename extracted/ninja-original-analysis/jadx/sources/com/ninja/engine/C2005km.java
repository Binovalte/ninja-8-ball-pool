package com.ninja.engine;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.km, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C2005km extends RecyclerView.AbstractC0314OooO0oo<RecyclerView.AbstractC0333Oooo00o> {
    public static final int OooOO0 = 0;
    public static final int OooOO0O = 1;
    public static final C1133Vl OooOO0o;
    public static final C1133Vl OooOOO0;
    public final Context OooO;
    public final List<Object> OooO0Oo = new ArrayList();
    public final String OooO0o;
    public final String OooO0o0;
    public final String OooO0oO;
    public final String OooO0oo;

    /* JADX INFO: renamed from: com.ninja.engine.km$OooO00o */
    public class OooO00o extends AbstractC4582ooOOoOO0<Drawable> {
        public final /* synthetic */ C2007OooO0o0 OooOo0O;

        public OooO00o(C2007OooO0o0 c2007OooO0o0) {
            this.OooOo0O = c2007OooO0o0;
        }

        @Override // com.ninja.engine.Nx
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public void OooOO0O(@InterfaceC1485da Drawable drawable, @InterfaceC0711Ka InterfaceC1733hB<? super Drawable> interfaceC1733hB) {
            this.OooOo0O.Oooo0O0.setImageDrawable(drawable);
            this.OooOo0O.Oooo0O0.setVisibility(0);
            this.OooOo0O.Oooo0.setVisibility(8);
        }

        @Override // com.ninja.engine.AbstractC4582ooOOoOO0, com.ninja.engine.Nx
        public void OooOO0o(@InterfaceC0711Ka Drawable drawable) {
            this.OooOo0O.Oooo0O0.setVisibility(8);
            this.OooOo0O.Oooo0.setVisibility(0);
        }

        @Override // com.ninja.engine.Nx
        public void OooOo00(@InterfaceC0711Ka Drawable drawable) {
            this.OooOo0O.Oooo0O0.setVisibility(8);
            this.OooOo0O.Oooo0.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.km$OooO0O0 */
    public static class OooO0O0 extends RecyclerView.AbstractC0333Oooo00o {
        public ImageView Oooo0;
        public TextView Oooo0O0;

        public OooO0O0(View view) {
            super(view);
            this.Oooo0 = (ImageView) view.findViewById(C1201Yi.OooO0o.o0000O00);
            this.Oooo0O0 = (TextView) view.findViewById(C1201Yi.OooO0o.o0000oo);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.km$OooO0OO */
    public static class OooO0OO {
        public final String OooO00o;
        public final String OooO0O0;
        public final List<C2006OooO0Oo> OooO0OO;

        public OooO0OO(String str, String str2, List<C2006OooO0Oo> list) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = list;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.km$OooO0Oo, reason: case insensitive filesystem */
    public static class C2006OooO0Oo {
        public final String OooO00o;
        public final String OooO0O0;
        public final String OooO0OO;

        public C2006OooO0Oo(String str, String str2, String str3) {
            this.OooO00o = str;
            this.OooO0O0 = str2;
            this.OooO0OO = str3;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.km$OooO0o0, reason: case insensitive filesystem */
    public static class C2007OooO0o0 extends RecyclerView.AbstractC0333Oooo00o {
        public TextView Oooo0;
        public ImageView Oooo0O0;
        public TextView Oooo0OO;
        public ImageView Oooo0o0;

        public C2007OooO0o0(View view) {
            super(view);
            this.Oooo0 = (TextView) view.findViewById(C1201Yi.OooO0o.o0000O0O);
            this.Oooo0O0 = (ImageView) view.findViewById(C1201Yi.OooO0o.o0000oO);
            this.Oooo0OO = (TextView) view.findViewById(C1201Yi.OooO0o.o000OO);
            this.Oooo0o0 = (ImageView) view.findViewById(C1201Yi.OooO0o.o0000O0);
        }
    }

    static {
        C1133Vl c1133Vl = new C1133Vl();
        AbstractC3541oOO0oo0o abstractC3541oOO0oo0o = AbstractC3541oOO0oo0o.OooO00o;
        OooOO0o = c1133Vl.OooOoO(abstractC3541oOO0oo0o);
        OooOOO0 = new C1133Vl().OooOoO(abstractC3541oOO0oo0o);
    }

    public C2005km(Context context, String str, String str2, String str3, String str4) {
        this.OooO = context;
        this.OooO0o0 = str;
        this.OooO0o = str2;
        this.OooO0oO = (str3 == null || str3.isEmpty()) ? "https://telegram.me/" : str3;
        this.OooO0oo = (str4 == null || str4.isEmpty()) ? "https://wa.me/" : str4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO(int i) {
        return !(this.OooO0Oo.get(i) instanceof OooO0OO) ? 1 : 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0Oo.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public void OooOo(@InterfaceC1485da RecyclerView.AbstractC0333Oooo00o abstractC0333Oooo00o, int i) {
        if (abstractC0333Oooo00o instanceof OooO0O0) {
            OooO0OO oooO0OO = (OooO0OO) this.OooO0Oo.get(i);
            OooO0O0 oooO0O0 = (OooO0O0) abstractC0333Oooo00o;
            oooO0O0.Oooo0O0.setText(oooO0OO.OooO00o);
            String str = oooO0OO.OooO0O0;
            if (str == null || str.isEmpty()) {
                oooO0O0.Oooo0.setVisibility(8);
                return;
            }
            String str2 = this.OooO0o0 + oooO0OO.OooO0O0;
            oooO0O0.Oooo0.setVisibility(0);
            com.bumptech.glide.OooO00o.Oooo000(this.OooO).OooOo0(str2).OooOO0(OooOOO0).o000O0Oo(oooO0O0.Oooo0);
            return;
        }
        if (abstractC0333Oooo00o instanceof C2007OooO0o0) {
            final C2006OooO0Oo c2006OooO0Oo = (C2006OooO0Oo) this.OooO0Oo.get(i);
            C2007OooO0o0 c2007OooO0o0 = (C2007OooO0o0) abstractC0333Oooo00o;
            c2007OooO0o0.Oooo0OO.setText(c2006OooO0Oo.OooO00o);
            c2007OooO0o0.Oooo0.setText(c2006OooO0Oo.OooO00o.substring(0, 1).toUpperCase());
            c2007OooO0o0.Oooo0.setVisibility(0);
            c2007OooO0o0.Oooo0O0.setVisibility(8);
            String str3 = this.OooO0o;
            if (str3 != null && !str3.isEmpty()) {
                com.bumptech.glide.OooO00o.Oooo000(this.OooO).OooOo0(this.OooO0o + c2006OooO0Oo.OooO00o + ".jpg").OooOO0(OooOO0o).o000O00(new OooO00o(c2007OooO0o0));
            }
            c2007OooO0o0.OooO00o.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.im
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.Oooo(c2006OooO0Oo, view);
                }
            });
            c2007OooO0o0.Oooo0o0.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.jm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.OooOOoo.OoooO00(c2006OooO0Oo, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    public RecyclerView.AbstractC0333Oooo00o OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        return i == 0 ? new OooO0O0(layoutInflaterFrom.inflate(C1201Yi.C1204OooO0oO.OooOo, viewGroup, false)) : new C2007OooO0o0(layoutInflaterFrom.inflate(C1201Yi.C1204OooO0oO.OooOoO0, viewGroup, false));
    }

    public final /* synthetic */ void Oooo(final C2006OooO0Oo c2006OooO0Oo, View view) {
        String str = c2006OooO0Oo.OooO0O0;
        boolean z = false;
        boolean z2 = (str == null || str.isEmpty()) ? false : true;
        String str2 = c2006OooO0Oo.OooO0OO;
        if (str2 != null && !str2.isEmpty()) {
            z = true;
        }
        if (z2 || z) {
            View viewInflate = LayoutInflater.from(this.OooO).inflate(C1201Yi.C1204OooO0oO.OooO0OO, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(C1201Yi.OooO0o.o000O0o0);
            View viewFindViewById = viewInflate.findViewById(C1201Yi.OooO0o.OooOOo0);
            View viewFindViewById2 = viewInflate.findViewById(C1201Yi.OooO0o.OooOOoo);
            textView.setText(c2006OooO0Oo.OooO00o);
            if (!z2) {
                viewFindViewById.setVisibility(8);
            }
            if (!z) {
                viewFindViewById2.setVisibility(8);
            }
            final AlertDialog alertDialogCreate = new AlertDialog.Builder(this.OooO).setView(viewInflate).create();
            if (alertDialogCreate.getWindow() != null) {
                alertDialogCreate.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
            }
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.gm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.Oooo0oO(c2006OooO0Oo, alertDialogCreate, view2);
                }
            });
            viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.hm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.OooOOoo.Oooo0oo(c2006OooO0Oo, alertDialogCreate, view2);
                }
            });
            alertDialogCreate.show();
        }
    }

    public final /* synthetic */ void Oooo0oO(C2006OooO0Oo c2006OooO0Oo, AlertDialog alertDialog, View view) {
        try {
            this.OooO.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.OooO0oO + c2006OooO0Oo.OooO0O0)));
        } catch (Exception unused) {
        }
        alertDialog.dismiss();
    }

    public final /* synthetic */ void Oooo0oo(C2006OooO0Oo c2006OooO0Oo, AlertDialog alertDialog, View view) {
        try {
            this.OooO.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.OooO0oo + c2006OooO0Oo.OooO0OO)));
        } catch (Exception unused) {
        }
        alertDialog.dismiss();
    }

    public void OoooO0(List<OooO0OO> list) {
        this.OooO0Oo.clear();
        for (OooO0OO oooO0OO : list) {
            this.OooO0Oo.add(oooO0OO);
            Iterator<C2006OooO0Oo> it = oooO0OO.OooO0OO.iterator();
            while (it.hasNext()) {
                this.OooO0Oo.add(it.next());
            }
        }
        OooOOO0();
    }

    public final /* synthetic */ void OoooO00(C2006OooO0Oo c2006OooO0Oo, View view) {
        ((ClipboardManager) this.OooO.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("reseller", c2006OooO0Oo.OooO00o));
        Toast.makeText(this.OooO, C1201Yi.OooOO0.o0000O0O, 0).show();
    }
}
