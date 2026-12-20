package com.bumptech.glide;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.ninja.engine.AbstractC2528o00oOOo0;
import com.ninja.engine.Bv;
import com.ninja.engine.C0524Dm;
import com.ninja.engine.C0600Gm;
import com.ninja.engine.C0719Ki;
import com.ninja.engine.C0724Km;
import com.ninja.engine.C1441cw;
import com.ninja.engine.C1466dG;
import com.ninja.engine.C1804iE;
import com.ninja.engine.C1861jE;
import com.ninja.engine.C1973kE;
import com.ninja.engine.C2385o00O0Ooo;
import com.ninja.engine.C2609o0O00O0;
import com.ninja.engine.C2723o0OOO0oO;
import com.ninja.engine.C2724o0OOO0oo;
import com.ninja.engine.C2725o0OOOO;
import com.ninja.engine.C2726o0OOOO0;
import com.ninja.engine.C2824o0OoOOO;
import com.ninja.engine.C2827o0OoOOOo;
import com.ninja.engine.C2828o0OoOOo;
import com.ninja.engine.C2830o0OoOOoO;
import com.ninja.engine.C2834o0OoOo00;
import com.ninja.engine.C2835o0OoOo0O;
import com.ninja.engine.C2836o0OoOo0o;
import com.ninja.engine.C3418oO0oOoO0;
import com.ninja.engine.C3475oOO00Oo0;
import com.ninja.engine.C3529oOO0oOO0;
import com.ninja.engine.C3587oOOOO;
import com.ninja.engine.C3850oOoOOo;
import com.ninja.engine.C3942oOooO00;
import com.ninja.engine.C3948oOooO0Oo;
import com.ninja.engine.C4297oo0o0;
import com.ninja.engine.C4303oo0o00O;
import com.ninja.engine.C4304oo0o00O0;
import com.ninja.engine.C4307oo0o00o;
import com.ninja.engine.C4330oo0o0oO;
import com.ninja.engine.C4334oo0o0oo0;
import com.ninja.engine.C4505ooOO00o;
import com.ninja.engine.C4640ooOoO0oO;
import com.ninja.engine.C5174sd;
import com.ninja.engine.C5302ul;
import com.ninja.engine.C5396wA;
import com.ninja.engine.C5429wm;
import com.ninja.engine.Dv;
import com.ninja.engine.Gv;
import com.ninja.engine.H6;
import com.ninja.engine.InterfaceC0478Bm;
import com.ninja.engine.InterfaceC0711Ka;
import com.ninja.engine.InterfaceC2573o00oooOO;
import com.ninja.engine.InterfaceC2734o0OOOo0;
import com.ninja.engine.InterfaceC4298oo0o00;
import com.ninja.engine.InterfaceC4323oo0o0OoO;
import com.ninja.engine.JE;
import com.ninja.engine.ME;
import com.ninja.engine.N5;
import com.ninja.engine.NE;
import com.ninja.engine.O5;
import com.ninja.engine.R5;
import com.ninja.engine.o0OOO0OO;
import com.ninja.engine.oOOOOoO0;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: renamed from: com.bumptech.glide.OooO0o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0350OooO0o0 {

    /* JADX INFO: renamed from: com.bumptech.glide.OooO0o0$OooO00o */
    public class OooO00o implements C4330oo0o0oO.OooO0O0<C5302ul> {
        public boolean OooO00o;
        public final /* synthetic */ com.bumptech.glide.OooO00o OooO0O0;
        public final /* synthetic */ List OooO0OO;
        public final /* synthetic */ AbstractC2528o00oOOo0 OooO0Oo;

        public OooO00o(com.bumptech.glide.OooO00o oooO00o, List list, AbstractC2528o00oOOo0 abstractC2528o00oOOo0) {
            this.OooO0O0 = oooO00o;
            this.OooO0OO = list;
            this.OooO0Oo = abstractC2528o00oOOo0;
        }

        @Override // com.ninja.engine.C4330oo0o0oO.OooO0O0
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public C5302ul get() {
            if (this.OooO00o) {
                throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
            }
            C5396wA.OooO0OO("Glide registry");
            this.OooO00o = true;
            try {
                return C0350OooO0o0.OooO00o(this.OooO0O0, this.OooO0OO, this.OooO0Oo);
            } finally {
                this.OooO00o = false;
                C5396wA.OooO0o();
            }
        }
    }

    public static C5302ul OooO00o(com.bumptech.glide.OooO00o oooO00o, List<InterfaceC4323oo0o0OoO> list, @InterfaceC0711Ka AbstractC2528o00oOOo0 abstractC2528o00oOOo0) {
        InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0OooO0oo = oooO00o.OooO0oo();
        InterfaceC2573o00oooOO interfaceC2573o00oooOOOooO0oO = oooO00o.OooO0oO();
        Context applicationContext = oooO00o.OooOO0O().getApplicationContext();
        C0349OooO0Oo c0349OooO0OoOooO0oO = oooO00o.OooOO0O().OooO0oO();
        C5302ul c5302ul = new C5302ul();
        OooO0O0(applicationContext, c5302ul, interfaceC2734o0OOOo0OooO0oo, interfaceC2573o00oooOOOooO0oO, c0349OooO0OoOooO0oO);
        OooO0OO(applicationContext, oooO00o, c5302ul, list, abstractC2528o00oOOo0);
        return c5302ul;
    }

    public static void OooO0O0(Context context, C5302ul c5302ul, InterfaceC2734o0OOOo0 interfaceC2734o0OOOo0, InterfaceC2573o00oooOO interfaceC2573o00oooOO, C0349OooO0Oo c0349OooO0Oo) {
        InterfaceC0478Bm c2824o0OoOOO;
        InterfaceC0478Bm bv;
        C5302ul c5302ul2;
        c5302ul.OooOo00(new C3475oOO00Oo0());
        int i = Build.VERSION.SDK_INT;
        if (i >= 27) {
            c5302ul.OooOo00(new C3850oOoOOo());
        }
        Resources resources = context.getResources();
        List<ImageHeaderParser> listOooO0oO = c5302ul.OooO0oO();
        C2835o0OoOo0O c2835o0OoOo0O = new C2835o0OoOo0O(context, listOooO0oO, interfaceC2734o0OOOo0, interfaceC2573o00oooOO);
        InterfaceC0478Bm<ParcelFileDescriptor, Bitmap> interfaceC0478BmOooOOO0 = C1466dG.OooOOO0(interfaceC2734o0OOOo0);
        C3587oOOOO c3587oOOOO = new C3587oOOOO(c5302ul.OooO0oO(), resources.getDisplayMetrics(), interfaceC2734o0OOOo0, interfaceC2573o00oooOO);
        if (i < 28 || !c0349OooO0Oo.OooO0O0(OooO0O0.OooO0OO.class)) {
            c2824o0OoOOO = new C2824o0OoOOO(c3587oOOOO);
            bv = new Bv(c3587oOOOO, interfaceC2573o00oooOO);
        } else {
            bv = new C4640ooOoO0oO();
            c2824o0OoOOO = new C2827o0OoOOOo();
        }
        if (i >= 28) {
            c5302ul.OooO0o0("Animation", InputStream.class, Drawable.class, C2385o00O0Ooo.OooO0o(listOooO0oO, interfaceC2573o00oooOO));
            c5302ul.OooO0o0("Animation", ByteBuffer.class, Drawable.class, C2385o00O0Ooo.OooO00o(listOooO0oO, interfaceC2573o00oooOO));
        }
        C0524Dm c0524Dm = new C0524Dm(context);
        C2725o0OOOO c2725o0OOOO = new C2725o0OOOO(interfaceC2573o00oooOO);
        o0OOO0OO o0ooo0oo = new o0OOO0OO();
        C4307oo0o00o c4307oo0o00o = new C4307oo0o00o();
        ContentResolver contentResolver = context.getContentResolver();
        c5302ul.OooO00o(ByteBuffer.class, new C2828o0OoOOo()).OooO00o(InputStream.class, new Dv(interfaceC2573o00oooOO)).OooO0o0(C5302ul.OooOOO0, ByteBuffer.class, Bitmap.class, c2824o0OoOOO).OooO0o0(C5302ul.OooOOO0, InputStream.class, Bitmap.class, bv);
        if (ParcelFileDescriptorRewinder.OooO00o()) {
            c5302ul.OooO0o0(C5302ul.OooOOO0, ParcelFileDescriptor.class, Bitmap.class, new C5174sd(c3587oOOOO));
        }
        c5302ul.OooO0o0(C5302ul.OooOOO0, AssetFileDescriptor.class, Bitmap.class, C1466dG.OooO0OO(interfaceC2734o0OOOo0));
        c5302ul.OooO0o0(C5302ul.OooOOO0, ParcelFileDescriptor.class, Bitmap.class, interfaceC0478BmOooOOO0).OooO0OO(Bitmap.class, Bitmap.class, C1973kE.OooO00o.OooO00o()).OooO0o0(C5302ul.OooOOO0, Bitmap.class, Bitmap.class, new C1804iE()).OooO0O0(Bitmap.class, c2725o0OOOO).OooO0o0(C5302ul.OooOOO, ByteBuffer.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, c2824o0OoOOO)).OooO0o0(C5302ul.OooOOO, InputStream.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, bv)).OooO0o0(C5302ul.OooOOO, ParcelFileDescriptor.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, interfaceC0478BmOooOOO0)).OooO0O0(BitmapDrawable.class, new C2724o0OOO0oo(interfaceC2734o0OOOo0, c2725o0OOOO)).OooO0o0("Animation", InputStream.class, C4304oo0o00O0.class, new Gv(listOooO0oO, c2835o0OoOo0O, interfaceC2573o00oooOO)).OooO0o0("Animation", ByteBuffer.class, C4304oo0o00O0.class, c2835o0OoOo0O).OooO0O0(C4304oo0o00O0.class, new C4303oo0o00O()).OooO0OO(InterfaceC4298oo0o00.class, InterfaceC4298oo0o00.class, C1973kE.OooO00o.OooO00o()).OooO0o0(C5302ul.OooOOO0, InterfaceC4298oo0o00.class, Bitmap.class, new C4297oo0o0(interfaceC2734o0OOOo0)).OooO0Oo(Uri.class, Drawable.class, c0524Dm).OooO0Oo(Uri.class, Bitmap.class, new C5429wm(c0524Dm, interfaceC2734o0OOOo0)).OooOo0(new C2836o0OoOo0o.OooO00o()).OooO0OO(File.class, ByteBuffer.class, new C2834o0OoOo00.OooO0O0()).OooO0OO(File.class, InputStream.class, new C3948oOooO0Oo.C3950OooO0o0()).OooO0Oo(File.class, File.class, new C3942oOooO00()).OooO0OO(File.class, ParcelFileDescriptor.class, new C3948oOooO0Oo.OooO0O0()).OooO0OO(File.class, File.class, C1973kE.OooO00o.OooO00o()).OooOo0(new com.bumptech.glide.load.data.OooO0OO.OooO00o(interfaceC2573o00oooOO));
        if (ParcelFileDescriptorRewinder.OooO00o()) {
            c5302ul2 = c5302ul;
            c5302ul2.OooOo0(new ParcelFileDescriptorRewinder.OooO00o());
        } else {
            c5302ul2 = c5302ul;
        }
        H6<Integer, InputStream> h6OooO0oO = C3529oOO0oOO0.OooO0oO(context);
        H6<Integer, AssetFileDescriptor> h6OooO0OO = C3529oOO0oOO0.OooO0OO(context);
        H6<Integer, Drawable> h6OooO0o0 = C3529oOO0oOO0.OooO0o0(context);
        Class cls = Integer.TYPE;
        c5302ul2.OooO0OO(cls, InputStream.class, h6OooO0oO).OooO0OO(Integer.class, InputStream.class, h6OooO0oO).OooO0OO(cls, AssetFileDescriptor.class, h6OooO0OO).OooO0OO(Integer.class, AssetFileDescriptor.class, h6OooO0OO).OooO0OO(cls, Drawable.class, h6OooO0o0).OooO0OO(Integer.class, Drawable.class, h6OooO0o0).OooO0OO(Uri.class, InputStream.class, C0724Km.OooO0o(context)).OooO0OO(Uri.class, AssetFileDescriptor.class, C0724Km.OooO0o0(context));
        C0600Gm.C0601OooO0Oo c0601OooO0Oo = new C0600Gm.C0601OooO0Oo(resources);
        C0600Gm.OooO00o oooO00o = new C0600Gm.OooO00o(resources);
        C0600Gm.OooO0OO oooO0OO = new C0600Gm.OooO0OO(resources);
        c5302ul2.OooO0OO(Integer.class, Uri.class, c0601OooO0Oo).OooO0OO(cls, Uri.class, c0601OooO0Oo).OooO0OO(Integer.class, AssetFileDescriptor.class, oooO00o).OooO0OO(cls, AssetFileDescriptor.class, oooO00o).OooO0OO(Integer.class, InputStream.class, oooO0OO).OooO0OO(cls, InputStream.class, oooO0OO);
        c5302ul2.OooO0OO(String.class, InputStream.class, new C3418oO0oOoO0.OooO0OO()).OooO0OO(Uri.class, InputStream.class, new C3418oO0oOoO0.OooO0OO()).OooO0OO(String.class, InputStream.class, new C1441cw.OooO0OO()).OooO0OO(String.class, ParcelFileDescriptor.class, new C1441cw.OooO0O0()).OooO0OO(String.class, AssetFileDescriptor.class, new C1441cw.OooO00o()).OooO0OO(Uri.class, InputStream.class, new C2609o0O00O0.OooO0OO(context.getAssets())).OooO0OO(Uri.class, AssetFileDescriptor.class, new C2609o0O00O0.OooO0O0(context.getAssets())).OooO0OO(Uri.class, InputStream.class, new O5.OooO00o(context)).OooO0OO(Uri.class, InputStream.class, new R5.OooO00o(context));
        if (i >= 29) {
            c5302ul2.OooO0OO(Uri.class, InputStream.class, new C0719Ki.OooO0OO(context));
            c5302ul2.OooO0OO(Uri.class, ParcelFileDescriptor.class, new C0719Ki.OooO0O0(context));
        }
        c5302ul2.OooO0OO(Uri.class, InputStream.class, new JE.C0679OooO0Oo(contentResolver)).OooO0OO(Uri.class, ParcelFileDescriptor.class, new JE.OooO0O0(contentResolver)).OooO0OO(Uri.class, AssetFileDescriptor.class, new JE.OooO00o(contentResolver)).OooO0OO(Uri.class, InputStream.class, new NE.OooO00o()).OooO0OO(URL.class, InputStream.class, new ME.OooO00o()).OooO0OO(Uri.class, File.class, new N5.OooO00o(context)).OooO0OO(C4334oo0o0oo0.class, InputStream.class, new C4505ooOO00o.OooO00o()).OooO0OO(byte[].class, ByteBuffer.class, new C2830o0OoOOoO.OooO00o()).OooO0OO(byte[].class, InputStream.class, new C2830o0OoOOoO.C2831OooO0Oo()).OooO0OO(Uri.class, Uri.class, C1973kE.OooO00o.OooO00o()).OooO0OO(Drawable.class, Drawable.class, C1973kE.OooO00o.OooO00o()).OooO0Oo(Drawable.class, Drawable.class, new C1861jE()).OooOo(Bitmap.class, BitmapDrawable.class, new C2726o0OOOO0(resources)).OooOo(Bitmap.class, byte[].class, o0ooo0oo).OooOo(Drawable.class, byte[].class, new oOOOOoO0(interfaceC2734o0OOOo0, o0ooo0oo, c4307oo0o00o)).OooOo(C4304oo0o00O0.class, byte[].class, c4307oo0o00o);
        if (i >= 23) {
            InterfaceC0478Bm<ByteBuffer, Bitmap> interfaceC0478BmOooO0Oo = C1466dG.OooO0Oo(interfaceC2734o0OOOo0);
            c5302ul2.OooO0Oo(ByteBuffer.class, Bitmap.class, interfaceC0478BmOooO0Oo);
            c5302ul2.OooO0Oo(ByteBuffer.class, BitmapDrawable.class, new C2723o0OOO0oO(resources, interfaceC0478BmOooO0Oo));
        }
    }

    public static void OooO0OO(Context context, com.bumptech.glide.OooO00o oooO00o, C5302ul c5302ul, List<InterfaceC4323oo0o0OoO> list, @InterfaceC0711Ka AbstractC2528o00oOOo0 abstractC2528o00oOOo0) {
        for (InterfaceC4323oo0o0OoO interfaceC4323oo0o0OoO : list) {
            try {
                interfaceC4323oo0o0OoO.OooO0O0(context, oooO00o, c5302ul);
            } catch (AbstractMethodError e) {
                throw new IllegalStateException("Attempting to register a Glide v3 module. If you see this, you or one of your dependencies may be including Glide v3 even though you're using Glide v4. You'll need to find and remove (or update) the offending dependency. The v3 module name is: " + interfaceC4323oo0o0OoO.getClass().getName(), e);
            }
        }
        if (abstractC2528o00oOOo0 != null) {
            abstractC2528o00oOOo0.OooO0O0(context, oooO00o, c5302ul);
        }
    }

    public static C4330oo0o0oO.OooO0O0<C5302ul> OooO0Oo(com.bumptech.glide.OooO00o oooO00o, List<InterfaceC4323oo0o0OoO> list, @InterfaceC0711Ka AbstractC2528o00oOOo0 abstractC2528o00oOOo0) {
        return new OooO00o(oooO00o, list, abstractC2528o00oOOo0);
    }
}
