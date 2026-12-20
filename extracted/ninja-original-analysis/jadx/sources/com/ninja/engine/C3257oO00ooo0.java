package com.ninja.engine;

import android.content.ClipData;
import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContentInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: renamed from: com.ninja.engine.oO00ooo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3257oO00ooo0 {
    public static final int OooO0O0 = 0;
    public static final int OooO0OO = 1;
    public static final int OooO0Oo = 2;
    public static final int OooO0o = 4;
    public static final int OooO0o0 = 3;
    public static final int OooO0oO = 5;
    public static final int OooO0oo = 1;

    @InterfaceC1485da
    public final InterfaceC3260OooO0oO OooO00o;

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO {
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO00o */
    @InterfaceC1300am(31)
    public static final class OooO00o {
        @InterfaceC1485da
        public static Pair<ContentInfo, ContentInfo> OooO00o(@InterfaceC1485da ContentInfo contentInfo, @InterfaceC1485da final Predicate<ClipData.Item> predicate) {
            ClipData clip = contentInfo.getClip();
            if (clip.getItemCount() == 1) {
                boolean zTest = predicate.test(clip.getItemAt(0));
                ContentInfo contentInfo2 = zTest ? contentInfo : null;
                if (zTest) {
                    contentInfo = null;
                }
                return Pair.create(contentInfo2, contentInfo);
            }
            Objects.requireNonNull(predicate);
            Pair<ClipData, ClipData> pairOooO0oo = C3257oO00ooo0.OooO0oo(clip, new InterfaceC5240th() { // from class: com.ninja.engine.oOo0000O
                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO00o(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO0OO(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th OooO0O0(InterfaceC5240th interfaceC5240th) {
                    return C5178sh.OooO00o(this, interfaceC5240th);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public /* synthetic */ InterfaceC5240th negate() {
                    return C5178sh.OooO0O0(this);
                }

                @Override // com.ninja.engine.InterfaceC5240th
                public final boolean test(Object obj) {
                    return predicate.test((ClipData.Item) obj);
                }
            });
            if (pairOooO0oo.first == null) {
                return Pair.create(null, contentInfo);
            }
            return pairOooO0oo.second == null ? Pair.create(contentInfo, null) : Pair.create(new ContentInfo.Builder(contentInfo).setClip((ClipData) pairOooO0oo.first).build(), new ContentInfo.Builder(contentInfo).setClip((ClipData) pairOooO0oo.second).build());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0O0 */
    public static final class OooO0O0 {

        @InterfaceC1485da
        public final InterfaceC3258OooO0Oo OooO00o;

        public OooO0O0(@InterfaceC1485da ClipData clipData, int i) {
            this.OooO00o = Build.VERSION.SDK_INT >= 31 ? new OooO0OO(clipData, i) : new C3259OooO0o0(clipData, i);
        }

        @InterfaceC1485da
        public C3257oO00ooo0 OooO00o() {
            return this.OooO00o.OooO00o();
        }

        @InterfaceC1485da
        public OooO0O0 OooO0O0(@InterfaceC1485da ClipData clipData) {
            this.OooO00o.OooO0o(clipData);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0OO(@InterfaceC0711Ka Bundle bundle) {
            this.OooO00o.OooO0OO(bundle);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0Oo(int i) {
            this.OooO00o.OooO0o0(i);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0o(int i) {
            this.OooO00o.OooO0O0(i);
            return this;
        }

        @InterfaceC1485da
        public OooO0O0 OooO0o0(@InterfaceC0711Ka Uri uri) {
            this.OooO00o.OooO0Oo(uri);
            return this;
        }

        public OooO0O0(@InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
            this.OooO00o = Build.VERSION.SDK_INT >= 31 ? new OooO0OO(c3257oO00ooo0) : new C3259OooO0o0(c3257oO00ooo0);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0OO */
    @InterfaceC1300am(31)
    public static final class OooO0OO implements InterfaceC3258OooO0Oo {

        @InterfaceC1485da
        public final ContentInfo.Builder OooO00o;

        public OooO0OO(@InterfaceC1485da ClipData clipData, int i) {
            this.OooO00o = C3325oO0Oo00O.OooO00o(clipData, i);
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        @InterfaceC1485da
        public C3257oO00ooo0 OooO00o() {
            return new C3257oO00ooo0(new OooO0o(this.OooO00o.build()));
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0O0(int i) {
            this.OooO00o.setSource(i);
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0OO(@InterfaceC0711Ka Bundle bundle) {
            this.OooO00o.setExtras(bundle);
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0Oo(@InterfaceC0711Ka Uri uri) {
            this.OooO00o.setLinkUri(uri);
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0o(@InterfaceC1485da ClipData clipData) {
            this.OooO00o.setClip(clipData);
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0o0(int i) {
            this.OooO00o.setFlags(i);
        }

        public OooO0OO(@InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
            C3267oO0O000o.OooO00o();
            this.OooO00o = C4586ooOOoOo0.OooO00o(c3257oO00ooo0.OooOO0o());
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0Oo, reason: case insensitive filesystem */
    public interface InterfaceC3258OooO0Oo {
        @InterfaceC1485da
        C3257oO00ooo0 OooO00o();

        void OooO0O0(int i);

        void OooO0OO(@InterfaceC0711Ka Bundle bundle);

        void OooO0Oo(@InterfaceC0711Ka Uri uri);

        void OooO0o(@InterfaceC1485da ClipData clipData);

        void OooO0o0(int i);
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0o */
    @InterfaceC1300am(31)
    public static final class OooO0o implements InterfaceC3260OooO0oO {

        @InterfaceC1485da
        public final ContentInfo OooO00o;

        public OooO0o(@InterfaceC1485da ContentInfo contentInfo) {
            this.OooO00o = C3255oO00ooOo.OooO00o(C1827ih.OooOO0o(contentInfo));
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC0711Ka
        public Uri OooO00o() {
            return this.OooO00o.getLinkUri();
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC1485da
        public ClipData OooO0O0() {
            return this.OooO00o.getClip();
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        public int OooO0OO() {
            return this.OooO00o.getFlags();
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC1485da
        public ContentInfo OooO0Oo() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        public int OooO0o() {
            return this.OooO00o.getSource();
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC0711Ka
        public Bundle OooO0o0() {
            return this.OooO00o.getExtras();
        }

        @InterfaceC1485da
        public String toString() {
            return "ContentInfoCompat{" + this.OooO00o + "}";
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0o0, reason: case insensitive filesystem */
    public static final class C3259OooO0o0 implements InterfaceC3258OooO0Oo {

        @InterfaceC1485da
        public ClipData OooO00o;
        public int OooO0O0;
        public int OooO0OO;

        @InterfaceC0711Ka
        public Uri OooO0Oo;

        @InterfaceC0711Ka
        public Bundle OooO0o0;

        public C3259OooO0o0(@InterfaceC1485da ClipData clipData, int i) {
            this.OooO00o = clipData;
            this.OooO0O0 = i;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        @InterfaceC1485da
        public C3257oO00ooo0 OooO00o() {
            return new C3257oO00ooo0(new C3261OooO0oo(this));
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0O0(int i) {
            this.OooO0O0 = i;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0OO(@InterfaceC0711Ka Bundle bundle) {
            this.OooO0o0 = bundle;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0Oo(@InterfaceC0711Ka Uri uri) {
            this.OooO0Oo = uri;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0o(@InterfaceC1485da ClipData clipData) {
            this.OooO00o = clipData;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3258OooO0Oo
        public void OooO0o0(int i) {
            this.OooO0OO = i;
        }

        public C3259OooO0o0(@InterfaceC1485da C3257oO00ooo0 c3257oO00ooo0) {
            this.OooO00o = c3257oO00ooo0.OooO0OO();
            this.OooO0O0 = c3257oO00ooo0.OooO0oO();
            this.OooO0OO = c3257oO00ooo0.OooO0o0();
            this.OooO0Oo = c3257oO00ooo0.OooO0o();
            this.OooO0o0 = c3257oO00ooo0.OooO0Oo();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0oO, reason: case insensitive filesystem */
    public interface InterfaceC3260OooO0oO {
        @InterfaceC0711Ka
        Uri OooO00o();

        @InterfaceC1485da
        ClipData OooO0O0();

        int OooO0OO();

        @InterfaceC0711Ka
        ContentInfo OooO0Oo();

        int OooO0o();

        @InterfaceC0711Ka
        Bundle OooO0o0();
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooO0oo, reason: case insensitive filesystem */
    public static final class C3261OooO0oo implements InterfaceC3260OooO0oO {

        @InterfaceC1485da
        public final ClipData OooO00o;
        public final int OooO0O0;
        public final int OooO0OO;

        @InterfaceC0711Ka
        public final Uri OooO0Oo;

        @InterfaceC0711Ka
        public final Bundle OooO0o0;

        public C3261OooO0oo(C3259OooO0o0 c3259OooO0o0) {
            this.OooO00o = (ClipData) C1827ih.OooOO0o(c3259OooO0o0.OooO00o);
            this.OooO0O0 = C1827ih.OooO0oO(c3259OooO0o0.OooO0O0, 0, 5, ExecutorServiceC4317oo0o0OOO.OooOo00);
            this.OooO0OO = C1827ih.OooOO0O(c3259OooO0o0.OooO0OO, 1);
            this.OooO0Oo = c3259OooO0o0.OooO0Oo;
            this.OooO0o0 = c3259OooO0o0.OooO0o0;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC0711Ka
        public Uri OooO00o() {
            return this.OooO0Oo;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC1485da
        public ClipData OooO0O0() {
            return this.OooO00o;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        public int OooO0OO() {
            return this.OooO0OO;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC0711Ka
        public ContentInfo OooO0Oo() {
            return null;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        public int OooO0o() {
            return this.OooO0O0;
        }

        @Override // com.ninja.engine.C3257oO00ooo0.InterfaceC3260OooO0oO
        @InterfaceC0711Ka
        public Bundle OooO0o0() {
            return this.OooO0o0;
        }

        @InterfaceC1485da
        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.OooO00o.getDescription());
            sb.append(", source=");
            sb.append(C3257oO00ooo0.OooOO0O(this.OooO0O0));
            sb.append(", flags=");
            sb.append(C3257oO00ooo0.OooO0O0(this.OooO0OO));
            if (this.OooO0Oo == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.OooO0Oo.toString().length() + C5333v7.OooO0Oo;
            }
            sb.append(str);
            sb.append(this.OooO0o0 != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.oO00ooo0$OooOO0 */
    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooOO0 {
    }

    public C3257oO00ooo0(@InterfaceC1485da InterfaceC3260OooO0oO interfaceC3260OooO0oO) {
        this.OooO00o = interfaceC3260OooO0oO;
    }

    @InterfaceC1300am(31)
    @InterfaceC1485da
    public static Pair<ContentInfo, ContentInfo> OooO(@InterfaceC1485da ContentInfo contentInfo, @InterfaceC1485da Predicate<ClipData.Item> predicate) {
        return OooO00o.OooO00o(contentInfo, predicate);
    }

    @InterfaceC1485da
    public static ClipData OooO00o(@InterfaceC1485da ClipDescription clipDescription, @InterfaceC1485da List<ClipData.Item> list) {
        ClipData clipData = new ClipData(new ClipDescription(clipDescription), list.get(0));
        for (int i = 1; i < list.size(); i++) {
            clipData.addItem(list.get(i));
        }
        return clipData;
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1485da
    public static String OooO0O0(int i) {
        return (i & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i);
    }

    @InterfaceC1485da
    public static Pair<ClipData, ClipData> OooO0oo(@InterfaceC1485da ClipData clipData, @InterfaceC1485da InterfaceC5240th<ClipData.Item> interfaceC5240th) {
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (int i = 0; i < clipData.getItemCount(); i++) {
            ClipData.Item itemAt = clipData.getItemAt(i);
            if (interfaceC5240th.test(itemAt)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(itemAt);
            } else {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                arrayList2.add(itemAt);
            }
        }
        if (arrayList == null) {
            return Pair.create(null, clipData);
        }
        return arrayList2 == null ? Pair.create(clipData, null) : Pair.create(OooO00o(clipData.getDescription(), arrayList), OooO00o(clipData.getDescription(), arrayList2));
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC1485da
    public static String OooOO0O(int i) {
        if (i == 0) {
            return "SOURCE_APP";
        }
        if (i == 1) {
            return "SOURCE_CLIPBOARD";
        }
        if (i == 2) {
            return "SOURCE_INPUT_METHOD";
        }
        if (i == 3) {
            return "SOURCE_DRAG_AND_DROP";
        }
        if (i != 4) {
            return i != 5 ? String.valueOf(i) : "SOURCE_PROCESS_TEXT";
        }
        return "SOURCE_AUTOFILL";
    }

    @InterfaceC1300am(31)
    @InterfaceC1485da
    public static C3257oO00ooo0 OooOOO0(@InterfaceC1485da ContentInfo contentInfo) {
        return new C3257oO00ooo0(new OooO0o(contentInfo));
    }

    @InterfaceC1485da
    public ClipData OooO0OO() {
        return this.OooO00o.OooO0O0();
    }

    @InterfaceC0711Ka
    public Bundle OooO0Oo() {
        return this.OooO00o.OooO0o0();
    }

    @InterfaceC0711Ka
    public Uri OooO0o() {
        return this.OooO00o.OooO00o();
    }

    public int OooO0o0() {
        return this.OooO00o.OooO0OO();
    }

    public int OooO0oO() {
        return this.OooO00o.OooO0o();
    }

    @InterfaceC1485da
    public Pair<C3257oO00ooo0, C3257oO00ooo0> OooOO0(@InterfaceC1485da InterfaceC5240th<ClipData.Item> interfaceC5240th) {
        ClipData clipDataOooO0O0 = this.OooO00o.OooO0O0();
        if (clipDataOooO0O0.getItemCount() == 1) {
            boolean zTest = interfaceC5240th.test(clipDataOooO0O0.getItemAt(0));
            return Pair.create(zTest ? this : null, zTest ? null : this);
        }
        Pair<ClipData, ClipData> pairOooO0oo = OooO0oo(clipDataOooO0O0, interfaceC5240th);
        if (pairOooO0oo.first == null) {
            return Pair.create(null, this);
        }
        return pairOooO0oo.second == null ? Pair.create(this, null) : Pair.create(new OooO0O0(this).OooO0O0((ClipData) pairOooO0oo.first).OooO00o(), new OooO0O0(this).OooO0O0((ClipData) pairOooO0oo.second).OooO00o());
    }

    @InterfaceC1300am(31)
    @InterfaceC1485da
    public ContentInfo OooOO0o() {
        ContentInfo contentInfoOooO0Oo = this.OooO00o.OooO0Oo();
        Objects.requireNonNull(contentInfoOooO0Oo);
        return C3255oO00ooOo.OooO00o(contentInfoOooO0Oo);
    }

    @InterfaceC1485da
    public String toString() {
        return this.OooO00o.toString();
    }
}
