package com.ninja.engine;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C5302ul {
    public static final String OooOO0O = "Animation";

    @Deprecated
    public static final String OooOO0o = "Animation";
    public static final String OooOOO = "BitmapDrawable";
    public static final String OooOOO0 = "Bitmap";
    public static final String OooOOOO = "legacy_prepend_all";
    public static final String OooOOOo = "legacy_append";
    public final I6 OooO00o;
    public final C3766oOo000 OooO0O0;
    public final C0503Cm OooO0OO;
    public final C0578Fm OooO0Oo;
    public final CA OooO0o;
    public final com.bumptech.glide.load.data.OooO0O0 OooO0o0;
    public final C4585ooOOoOo OooO0oO;
    public final C0447Ag.OooO00o<List<Throwable>> OooOO0;
    public final J6 OooO0oo = new J6();
    public final O0OOOO0 OooO = new O0OOOO0();

    /* JADX INFO: renamed from: com.ninja.engine.ul$OooO00o */
    public static class OooO00o extends RuntimeException {
        public OooO00o(@InterfaceC1485da String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ul$OooO0O0 */
    public static final class OooO0O0 extends OooO00o {
        public OooO0O0() {
            super("Failed to find image header parser.");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ul$OooO0OO */
    public static class OooO0OO extends OooO00o {
        public OooO0OO(@InterfaceC1485da Class<?> cls, @InterfaceC1485da Class<?> cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }

        public OooO0OO(@InterfaceC1485da Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public <M> OooO0OO(@InterfaceC1485da M m, @InterfaceC1485da List<G6<M, ?>> list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ul$OooO0Oo, reason: case insensitive filesystem */
    public static class C5303OooO0Oo extends OooO00o {
        public C5303OooO0Oo(@InterfaceC1485da Class<?> cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.ul$OooO0o0, reason: case insensitive filesystem */
    public static class C5304OooO0o0 extends OooO00o {
        public C5304OooO0o0(@InterfaceC1485da Class<?> cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public C5302ul() {
        C0447Ag.OooO00o<List<Throwable>> oooO00oOooO0oO = C3899oOoo00.OooO0oO();
        this.OooOO0 = oooO00oOooO0oO;
        this.OooO00o = new I6(oooO00oOooO0oO);
        this.OooO0O0 = new C3766oOo000();
        this.OooO0OO = new C0503Cm();
        this.OooO0Oo = new C0578Fm();
        this.OooO0o0 = new com.bumptech.glide.load.data.OooO0O0();
        this.OooO0o = new CA();
        this.OooO0oO = new C4585ooOOoOo();
        OooOoO(Arrays.asList("Animation", OooOOO0, OooOOO));
    }

    @InterfaceC1485da
    public <Model> List<G6<Model, ?>> OooO(@InterfaceC1485da Model model) {
        return this.OooO00o.OooO0o0(model);
    }

    @InterfaceC1485da
    public <Data> C5302ul OooO00o(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da InterfaceC3767oOo0000<Data> interfaceC3767oOo0000) {
        this.OooO0O0.OooO00o(cls, interfaceC3767oOo0000);
        return this;
    }

    @InterfaceC1485da
    public <TResource> C5302ul OooO0O0(@InterfaceC1485da Class<TResource> cls, @InterfaceC1485da InterfaceC0557Em<TResource> interfaceC0557Em) {
        this.OooO0Oo.OooO00o(cls, interfaceC0557Em);
        return this;
    }

    @InterfaceC1485da
    public <Model, Data> C5302ul OooO0OO(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<Model, Data> h6) {
        this.OooO00o.OooO00o(cls, cls2, h6);
        return this;
    }

    @InterfaceC1485da
    public <Data, TResource> C5302ul OooO0Oo(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da InterfaceC0478Bm<Data, TResource> interfaceC0478Bm) {
        OooO0o0(OooOOOo, cls, cls2, interfaceC0478Bm);
        return this;
    }

    @InterfaceC1485da
    public final <Data, TResource, Transcode> List<oOO0000O<Data, TResource, Transcode>> OooO0o(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da Class<Transcode> cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.OooO0OO.OooO0Oo(cls, cls2)) {
            for (Class cls5 : this.OooO0o.OooO0O0(cls4, cls3)) {
                arrayList.add(new oOO0000O(cls, cls4, cls5, this.OooO0OO.OooO0O0(cls, cls4), this.OooO0o.OooO00o(cls4, cls5), this.OooOO0));
            }
        }
        return arrayList;
    }

    @InterfaceC1485da
    public <Data, TResource> C5302ul OooO0o0(@InterfaceC1485da String str, @InterfaceC1485da Class<Data> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da InterfaceC0478Bm<Data, TResource> interfaceC0478Bm) {
        this.OooO0OO.OooO00o(str, interfaceC0478Bm, cls, cls2);
        return this;
    }

    @InterfaceC1485da
    public List<ImageHeaderParser> OooO0oO() {
        List<ImageHeaderParser> listOooO0O0 = this.OooO0oO.OooO0O0();
        if (listOooO0O0.isEmpty()) {
            throw new OooO0O0();
        }
        return listOooO0O0;
    }

    @InterfaceC0711Ka
    public <Data, TResource, Transcode> O0oOOO<Data, TResource, Transcode> OooO0oo(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da Class<Transcode> cls3) {
        O0oOOO<Data, TResource, Transcode> o0oOOOOooO00o = this.OooO.OooO00o(cls, cls2, cls3);
        if (this.OooO.OooO0OO(o0oOOOOooO00o)) {
            return null;
        }
        if (o0oOOOOooO00o == null) {
            List<oOO0000O<Data, TResource, Transcode>> listOooO0o = OooO0o(cls, cls2, cls3);
            o0oOOOOooO00o = listOooO0o.isEmpty() ? null : new O0oOOO<>(cls, cls2, cls3, listOooO0o, this.OooOO0);
            this.OooO.OooO0Oo(cls, cls2, cls3, o0oOOOOooO00o);
        }
        return o0oOOOOooO00o;
    }

    @InterfaceC1485da
    public <Model, TResource, Transcode> List<Class<?>> OooOO0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da Class<Transcode> cls3) {
        List<Class<?>> listOooO0O0 = this.OooO0oo.OooO0O0(cls, cls2, cls3);
        if (listOooO0O0 == null) {
            listOooO0O0 = new ArrayList<>();
            Iterator<Class<?>> it = this.OooO00o.OooO0Oo(cls).iterator();
            while (it.hasNext()) {
                for (Class<?> cls4 : this.OooO0OO.OooO0Oo(it.next(), cls2)) {
                    if (!this.OooO0o.OooO0O0(cls4, cls3).isEmpty() && !listOooO0O0.contains(cls4)) {
                        listOooO0O0.add(cls4);
                    }
                }
            }
            this.OooO0oo.OooO0OO(cls, cls2, cls3, Collections.unmodifiableList(listOooO0O0));
        }
        return listOooO0O0;
    }

    @InterfaceC1485da
    public <X> InterfaceC0557Em<X> OooOO0O(@InterfaceC1485da InterfaceC5371vm<X> interfaceC5371vm) throws C5303OooO0Oo {
        InterfaceC0557Em<X> interfaceC0557EmOooO0O0 = this.OooO0Oo.OooO0O0(interfaceC5371vm.OooO0OO());
        if (interfaceC0557EmOooO0O0 != null) {
            return interfaceC0557EmOooO0O0;
        }
        throw new C5303OooO0Oo(interfaceC5371vm.OooO0OO());
    }

    @InterfaceC1485da
    public <X> com.bumptech.glide.load.data.OooO00o<X> OooOO0o(@InterfaceC1485da X x) {
        return this.OooO0o0.OooO00o(x);
    }

    public boolean OooOOO(@InterfaceC1485da InterfaceC5371vm<?> interfaceC5371vm) {
        return this.OooO0Oo.OooO0O0(interfaceC5371vm.OooO0OO()) != null;
    }

    @InterfaceC1485da
    public <X> InterfaceC3767oOo0000<X> OooOOO0(@InterfaceC1485da X x) throws C5304OooO0o0 {
        InterfaceC3767oOo0000<X> interfaceC3767oOo0000OooO0O0 = this.OooO0O0.OooO0O0(x.getClass());
        if (interfaceC3767oOo0000OooO0O0 != null) {
            return interfaceC3767oOo0000OooO0O0;
        }
        throw new C5304OooO0o0(x.getClass());
    }

    @InterfaceC1485da
    public <Data> C5302ul OooOOOO(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da InterfaceC3767oOo0000<Data> interfaceC3767oOo0000) {
        this.OooO0O0.OooO0OO(cls, interfaceC3767oOo0000);
        return this;
    }

    @InterfaceC1485da
    public <TResource> C5302ul OooOOOo(@InterfaceC1485da Class<TResource> cls, @InterfaceC1485da InterfaceC0557Em<TResource> interfaceC0557Em) {
        this.OooO0Oo.OooO0OO(cls, interfaceC0557Em);
        return this;
    }

    @InterfaceC1485da
    public <Data, TResource> C5302ul OooOOo(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da InterfaceC0478Bm<Data, TResource> interfaceC0478Bm) {
        OooOOoo(OooOOOO, cls, cls2, interfaceC0478Bm);
        return this;
    }

    @InterfaceC1485da
    public <Model, Data> C5302ul OooOOo0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<Model, Data> h6) {
        this.OooO00o.OooO0oO(cls, cls2, h6);
        return this;
    }

    @InterfaceC1485da
    public <Data, TResource> C5302ul OooOOoo(@InterfaceC1485da String str, @InterfaceC1485da Class<Data> cls, @InterfaceC1485da Class<TResource> cls2, @InterfaceC1485da InterfaceC0478Bm<Data, TResource> interfaceC0478Bm) {
        this.OooO0OO.OooO0o0(str, interfaceC0478Bm, cls, cls2);
        return this;
    }

    @InterfaceC1485da
    public <TResource, Transcode> C5302ul OooOo(@InterfaceC1485da Class<TResource> cls, @InterfaceC1485da Class<Transcode> cls2, @InterfaceC1485da InterfaceC0699Jm<TResource, Transcode> interfaceC0699Jm) {
        this.OooO0o.OooO0OO(cls, cls2, interfaceC0699Jm);
        return this;
    }

    @InterfaceC1485da
    public C5302ul OooOo0(@InterfaceC1485da com.bumptech.glide.load.data.OooO00o.InterfaceC0042OooO00o<?> interfaceC0042OooO00o) {
        this.OooO0o0.OooO0O0(interfaceC0042OooO00o);
        return this;
    }

    @InterfaceC1485da
    public C5302ul OooOo00(@InterfaceC1485da ImageHeaderParser imageHeaderParser) {
        this.OooO0oO.OooO00o(imageHeaderParser);
        return this;
    }

    @InterfaceC1485da
    @Deprecated
    public <Data> C5302ul OooOo0O(@InterfaceC1485da Class<Data> cls, @InterfaceC1485da InterfaceC3767oOo0000<Data> interfaceC3767oOo0000) {
        return OooO00o(cls, interfaceC3767oOo0000);
    }

    @InterfaceC1485da
    @Deprecated
    public <TResource> C5302ul OooOo0o(@InterfaceC1485da Class<TResource> cls, @InterfaceC1485da InterfaceC0557Em<TResource> interfaceC0557Em) {
        return OooO0O0(cls, interfaceC0557Em);
    }

    @InterfaceC1485da
    public final C5302ul OooOoO(@InterfaceC1485da List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add(OooOOOO);
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(OooOOOo);
        this.OooO0OO.OooO0o(arrayList);
        return this;
    }

    @InterfaceC1485da
    public <Model, Data> C5302ul OooOoO0(@InterfaceC1485da Class<Model> cls, @InterfaceC1485da Class<Data> cls2, @InterfaceC1485da H6<? extends Model, ? extends Data> h6) {
        this.OooO00o.OooO(cls, cls2, h6);
        return this;
    }
}
