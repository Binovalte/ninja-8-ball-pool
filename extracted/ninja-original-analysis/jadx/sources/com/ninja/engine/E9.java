package com.ninja.engine;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class E9 extends RecyclerView.AbstractC0314OooO0oo<OooO00o> {
    public final Context OooO0Oo;
    public final boolean OooO0o;
    public final List<String> OooO0o0;
    public OooO0O0 OooO0oO;

    public static class OooO00o extends RecyclerView.AbstractC0333Oooo00o {
        public final ImageView Oooo0;

        public OooO00o(@InterfaceC1485da View view) {
            super(view);
            this.Oooo0 = (ImageView) view.findViewById(C1201Yi.OooO0o.OooO0Oo);
        }
    }

    public interface OooO0O0 {
        void OooO00o(int i);
    }

    public E9(Context context) {
        this(context, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    public int OooO0oO() {
        return this.OooO0o0.size();
    }

    public final /* synthetic */ void Oooo0OO(OooO00o oooO00o, View view) {
        OooO0O0 oooO0O0 = this.OooO0oO;
        if (oooO0O0 != null) {
            oooO0O0.OooO00o(oooO00o.OooOOO0());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    @InterfaceC1485da
    /* JADX INFO: renamed from: Oooo0o, reason: merged with bridge method [inline-methods] */
    public OooO00o OooOoO(@InterfaceC1485da ViewGroup viewGroup, int i) {
        return new OooO00o(LayoutInflater.from(viewGroup.getContext()).inflate(C1201Yi.C1204OooO0oO.OooOo0O, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0314OooO0oo
    /* JADX INFO: renamed from: Oooo0o0, reason: merged with bridge method [inline-methods] */
    public void OooOo(@InterfaceC1485da final OooO00o oooO00o, int i) {
        Cloneable cloneableOooOOo0;
        String str = this.OooO0o0.get(i);
        if (this.OooO0o) {
            oooO00o.Oooo0.setScaleType(ImageView.ScaleType.FIT_CENTER);
            oooO00o.Oooo0.setBackgroundColor(0);
            cloneableOooOOo0 = com.bumptech.glide.OooO00o.Oooo000(this.OooO0Oo).OooOo0(str).Oooo0O0();
        } else {
            cloneableOooOOo0 = com.bumptech.glide.OooO00o.Oooo000(this.OooO0Oo).OooOo0(str).OooOOo0();
        }
        ((C0783Ml) cloneableOooOOo0).o000O0Oo(oooO00o.Oooo0);
        oooO00o.OooO00o.setOnClickListener(new View.OnClickListener() { // from class: com.ninja.engine.D9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.OooOOoo.Oooo0OO(oooO00o, view);
            }
        });
    }

    public void Oooo0oO(List<String> list) {
        this.OooO0o0.clear();
        this.OooO0o0.addAll(list);
        OooOOO0();
    }

    public void Oooo0oo(OooO0O0 oooO0O0) {
        this.OooO0oO = oooO0O0;
    }

    public E9(Context context, boolean z) {
        this.OooO0o0 = new ArrayList();
        this.OooO0Oo = context;
        this.OooO0o = z;
    }
}
