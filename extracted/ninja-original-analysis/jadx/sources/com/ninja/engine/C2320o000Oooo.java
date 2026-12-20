package com.ninja.engine;

import android.annotation.SuppressLint;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.ninja.engine.o000Oooo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2320o000Oooo {

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO */
    @InterfaceC1300am(19)
    public static class OooO extends AbstractC2319o000OooO<C1198Yf, List<Uri>> {

        @InterfaceC1993ka
        public static final OooO00o OooO0O0 = new OooO00o(null);
        public final int OooO00o;

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            @SuppressLint({"NewApi", "ClassVerificationFailure"})
            public final int OooO00o() {
                if (OooOO0.OooO00o.OooOO0()) {
                    return MediaStore.getPickImagesMaxLimit();
                }
                return Integer.MAX_VALUE;
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        public OooO() {
            this(0, 1, null);
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        @SuppressLint({"NewApi", "ClassVerificationFailure"})
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka C1198Yf c1198Yf) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(c1198Yf, "input");
            OooOO0.OooO00o oooO00o = OooOO0.OooO00o;
            if (oooO00o.OooOO0()) {
                Intent intent = new Intent("android.provider.action.PICK_IMAGES");
                intent.setType(oooO00o.OooO0o0(c1198Yf.OooO00o()));
                if (this.OooO00o > MediaStore.getPickImagesMaxLimit()) {
                    throw new IllegalArgumentException("Max items must be less or equals MediaStore.getPickImagesMaxLimit()".toString());
                }
                intent.putExtra("android.provider.extra.PICK_IMAGES_MAX", this.OooO00o);
                return intent;
            }
            if (oooO00o.OooO(context)) {
                ResolveInfo resolveInfoOooO0Oo = oooO00o.OooO0Oo(context);
                if (resolveInfoOooO0Oo == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                ActivityInfo activityInfo = resolveInfoOooO0Oo.activityInfo;
                Intent intent2 = new Intent(OooOO0.OooO0O0);
                intent2.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
                intent2.setType(oooO00o.OooO0o0(c1198Yf.OooO00o()));
                intent2.putExtra(OooOO0.OooO0o0, this.OooO00o);
                return intent2;
            }
            if (oooO00o.OooO0o(context)) {
                ResolveInfo resolveInfoOooO0OO = oooO00o.OooO0OO(context);
                if (resolveInfoOooO0OO == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                ActivityInfo activityInfo2 = resolveInfoOooO0OO.activityInfo;
                Intent intent3 = new Intent(OooOO0.OooO0Oo);
                intent3.setClassName(activityInfo2.applicationInfo.packageName, activityInfo2.name);
                intent3.putExtra(OooOO0.OooO0o0, this.OooO00o);
                return intent3;
            }
            Intent intent4 = new Intent("android.intent.action.OPEN_DOCUMENT");
            intent4.setType(oooO00o.OooO0o0(c1198Yf.OooO00o()));
            intent4.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            if (intent4.getType() != null) {
                return intent4;
            }
            intent4.setType("*/*");
            intent4.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
            return intent4;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final List<Uri> OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            List<Uri> listOooO00o;
            if (i != -1) {
                intent = null;
            }
            return (intent == null || (listOooO00o = C2321OooO0Oo.OooO00o.OooO00o(intent)) == null) ? C3114o0oooOoO.Oooo00o() : listOooO00o;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<List<Uri>> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka C1198Yf c1198Yf) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(c1198Yf, "input");
            return null;
        }

        public OooO(int i) {
            this.OooO00o = i;
            if (i <= 1) {
                throw new IllegalArgumentException("Max items must be higher than 1".toString());
            }
        }

        public /* synthetic */ OooO(int i, int i2, C3469oOO000oo c3469oOO000oo) {
            this((i2 & 1) != 0 ? OooO0O0.OooO00o() : i);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO00o */
    public static class OooO00o extends AbstractC2319o000OooO<Uri, Boolean> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(uri, "input");
            Intent intentPutExtra = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", uri);
            C4897ooooo0.OooOOOO(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
            return intentPutExtra;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Boolean OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            return Boolean.valueOf(i == -1);
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Boolean> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(uri, "input");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0O0 */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$CreateDocument\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @InterfaceC1300am(19)
    public static class OooO0O0 extends AbstractC2319o000OooO<String, Uri> {

        @InterfaceC1993ka
        public final String OooO00o;

        @InterfaceC3495oOO0O0o(message = "Using a wildcard mime type with CreateDocument is not recommended as it breaks the automatic handling of file extensions. Instead, specify the mime type by using the constructor that takes an concrete mime type (e.g.., CreateDocument(\"image/png\")).", replaceWith = @InterfaceC0661Il(expression = "CreateDocument(\"todo/todo\")", imports = {}))
        public OooO0O0() {
            this("*/*");
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            Intent intentPutExtra = new Intent("android.intent.action.CREATE_DOCUMENT").setType(this.OooO00o).putExtra("android.intent.extra.TITLE", str);
            C4897ooooo0.OooOOOO(intentPutExtra, "Intent(Intent.ACTION_CRE…ntent.EXTRA_TITLE, input)");
            return intentPutExtra;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Uri OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Uri> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            return null;
        }

        public OooO0O0(@InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(str, "mimeType");
            this.OooO00o = str;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0OO */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$GetContent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    public static class OooO0OO extends AbstractC2319o000OooO<String, Uri> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str);
            C4897ooooo0.OooOOOO(type, "Intent(Intent.ACTION_GET…          .setType(input)");
            return type;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Uri OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Uri> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(18)
    public static class C2321OooO0Oo extends AbstractC2319o000OooO<String, List<Uri>> {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o(null);

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0Oo$OooO00o */
        @InterfaceC1300am(18)
        public static final class OooO00o {
            public OooO00o() {
            }

            @InterfaceC1993ka
            public final List<Uri> OooO00o(@InterfaceC1993ka Intent intent) {
                C4897ooooo0.OooOOOo(intent, "<this>");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Uri data = intent.getData();
                if (data != null) {
                    linkedHashSet.add(data);
                }
                ClipData clipData = intent.getClipData();
                if (clipData == null && linkedHashSet.isEmpty()) {
                    return C3114o0oooOoO.Oooo00o();
                }
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i = 0; i < itemCount; i++) {
                        Uri uri = clipData.getItemAt(i).getUri();
                        if (uri != null) {
                            linkedHashSet.add(uri);
                        }
                    }
                }
                return new ArrayList(linkedHashSet);
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            Intent intentPutExtra = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(str).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
            C4897ooooo0.OooOOOO(intentPutExtra, "Intent(Intent.ACTION_GET…TRA_ALLOW_MULTIPLE, true)");
            return intentPutExtra;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final List<Uri> OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            List<Uri> listOooO00o;
            if (i != -1) {
                intent = null;
            }
            return (intent == null || (listOooO00o = OooO00o.OooO00o(intent)) == null) ? C3114o0oooOoO.Oooo00o() : listOooO00o;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<List<Uri>> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0o */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$OpenDocumentTree\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @InterfaceC1300am(21)
    public static class OooO0o extends AbstractC2319o000OooO<Uri, Uri> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC0687Ja Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            if (Build.VERSION.SDK_INT >= 26 && uri != null) {
                intent.putExtra("android.provider.extra.INITIAL_URI", uri);
            }
            return intent;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Uri OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Uri> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC0687Ja Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$OpenDocument\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @InterfaceC1300am(19)
    public static class C2322OooO0o0 extends AbstractC2319o000OooO<String[], Uri> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String[] strArr) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(strArr, "input");
            Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).setType("*/*");
            C4897ooooo0.OooOOOO(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
            return type;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Uri OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Uri> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String[] strArr) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(strArr, "input");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(19)
    public static class C2323OooO0oO extends AbstractC2319o000OooO<String[], List<Uri>> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String[] strArr) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(strArr, "input");
            Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", strArr).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
            C4897ooooo0.OooOOOO(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
            return type;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final List<Uri> OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            List<Uri> listOooO00o;
            if (i != -1) {
                intent = null;
            }
            return (intent == null || (listOooO00o = C2321OooO0Oo.OooO00o.OooO00o(intent)) == null) ? C3114o0oooOoO.Oooo00o() : listOooO00o;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<List<Uri>> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String[] strArr) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(strArr, "input");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooO0oo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$PickContact\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    public static final class C2324OooO0oo extends AbstractC2319o000OooO<Void, Uri> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC0687Ja Void r2) {
            C4897ooooo0.OooOOOo(context, "context");
            Intent type = new Intent("android.intent.action.PICK").setType("vnd.android.cursor.dir/contact");
            C4897ooooo0.OooOOOO(type, "Intent(Intent.ACTION_PIC…ct.Contacts.CONTENT_TYPE)");
            return type;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public Uri OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0 */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$PickVisualMedia\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @InterfaceC1300am(19)
    public static class OooOO0 extends AbstractC2319o000OooO<C1198Yf, Uri> {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o(null);

        @InterfaceC1993ka
        public static final String OooO0O0 = "androidx.activity.result.contract.action.PICK_IMAGES";

        @InterfaceC1993ka
        public static final String OooO0OO = "androidx.activity.result.contract.extra.PICK_IMAGES_MAX";

        @InterfaceC1993ka
        public static final String OooO0Oo = "com.google.android.gms.provider.action.PICK_IMAGES";

        @InterfaceC1993ka
        public static final String OooO0o0 = "com.google.android.gms.provider.extra.PICK_IMAGES_MAX";

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            @InterfaceC4832oooo000O
            public final boolean OooO(@InterfaceC1993ka Context context) {
                C4897ooooo0.OooOOOo(context, "context");
                return OooO0Oo(context) != null;
            }

            @InterfaceC4832oooo000O
            @InterfaceC0687Ja
            public final ResolveInfo OooO0OO(@InterfaceC1993ka Context context) {
                C4897ooooo0.OooOOOo(context, "context");
                return context.getPackageManager().resolveActivity(new Intent(OooOO0.OooO0Oo), 1114112);
            }

            @InterfaceC4832oooo000O
            @InterfaceC0687Ja
            public final ResolveInfo OooO0Oo(@InterfaceC1993ka Context context) {
                C4897ooooo0.OooOOOo(context, "context");
                return context.getPackageManager().resolveActivity(new Intent(OooOO0.OooO0O0), 1114112);
            }

            @InterfaceC4832oooo000O
            public final boolean OooO0o(@InterfaceC1993ka Context context) {
                C4897ooooo0.OooOOOo(context, "context");
                return OooO0OO(context) != null;
            }

            @InterfaceC0687Ja
            public final String OooO0o0(@InterfaceC1993ka OooO0o oooO0o) {
                C4897ooooo0.OooOOOo(oooO0o, "input");
                if (oooO0o instanceof OooO0OO) {
                    return "image/*";
                }
                if (oooO0o instanceof C2326OooO0o0) {
                    return "video/*";
                }
                if (oooO0o instanceof C2325OooO0Oo) {
                    return ((C2325OooO0Oo) oooO0o).OooO00o();
                }
                if (oooO0o instanceof OooO0O0) {
                    return null;
                }
                throw new Y9();
            }

            @InterfaceC4832oooo000O
            @SuppressLint({"ClassVerificationFailure", "NewApi"})
            @InterfaceC3495oOO0O0o(message = "This method is deprecated in favor of isPhotoPickerAvailable(context) to support the picker provided by updatable system apps", replaceWith = @InterfaceC0661Il(expression = "isPhotoPickerAvailable(context)", imports = {}))
            public final boolean OooO0oO() {
                return OooOO0();
            }

            @InterfaceC4832oooo000O
            @SuppressLint({"ClassVerificationFailure", "NewApi"})
            public final boolean OooO0oo(@InterfaceC1993ka Context context) {
                C4897ooooo0.OooOOOo(context, "context");
                return OooOO0() || OooO(context) || OooO0o(context);
            }

            @InterfaceC4832oooo000O
            @SuppressLint({"ClassVerificationFailure", "NewApi"})
            public final boolean OooOO0() {
                int i = Build.VERSION.SDK_INT;
                if (i >= 33) {
                    return true;
                }
                return i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2;
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }

            public static /* synthetic */ void OooO00o() {
            }

            public static /* synthetic */ void OooO0O0() {
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0$OooO0O0 */
        public static final class OooO0O0 implements OooO0o {

            @InterfaceC1993ka
            public static final OooO0O0 OooO00o = new OooO0O0();
        }

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0$OooO0OO */
        public static final class OooO0OO implements OooO0o {

            @InterfaceC1993ka
            public static final OooO0OO OooO00o = new OooO0OO();
        }

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0$OooO0Oo, reason: case insensitive filesystem */
        public static final class C2325OooO0Oo implements OooO0o {

            @InterfaceC1993ka
            public final String OooO00o;

            public C2325OooO0Oo(@InterfaceC1993ka String str) {
                C4897ooooo0.OooOOOo(str, "mimeType");
                this.OooO00o = str;
            }

            @InterfaceC1993ka
            public final String OooO00o() {
                return this.OooO00o;
            }
        }

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0$OooO0o */
        public interface OooO0o {
        }

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0$OooO0o0, reason: case insensitive filesystem */
        public static final class C2326OooO0o0 implements OooO0o {

            @InterfaceC1993ka
            public static final C2326OooO0o0 OooO00o = new C2326OooO0o0();
        }

        @InterfaceC4832oooo000O
        @SuppressLint({"ClassVerificationFailure", "NewApi"})
        @InterfaceC3495oOO0O0o(message = "This method is deprecated in favor of isPhotoPickerAvailable(context) to support the picker provided by updatable system apps", replaceWith = @InterfaceC0661Il(expression = "isPhotoPickerAvailable(context)", imports = {}))
        public static final boolean OooO() {
            return OooO00o.OooO0oO();
        }

        @InterfaceC4832oooo000O
        @InterfaceC0687Ja
        public static final ResolveInfo OooO0o0(@InterfaceC1993ka Context context) {
            return OooO00o.OooO0OO(context);
        }

        @InterfaceC4832oooo000O
        @InterfaceC0687Ja
        public static final ResolveInfo OooO0oO(@InterfaceC1993ka Context context) {
            return OooO00o.OooO0Oo(context);
        }

        @InterfaceC4832oooo000O
        public static final boolean OooO0oo(@InterfaceC1993ka Context context) {
            return OooO00o.OooO0o(context);
        }

        @InterfaceC4832oooo000O
        @SuppressLint({"ClassVerificationFailure", "NewApi"})
        public static final boolean OooOO0(@InterfaceC1993ka Context context) {
            return OooO00o.OooO0oo(context);
        }

        @InterfaceC4832oooo000O
        public static final boolean OooOO0O(@InterfaceC1993ka Context context) {
            return OooO00o.OooO(context);
        }

        @InterfaceC4832oooo000O
        @SuppressLint({"ClassVerificationFailure", "NewApi"})
        public static final boolean OooOO0o() {
            return OooO00o.OooOO0();
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka C1198Yf c1198Yf) {
            ActivityInfo activityInfo;
            Intent intent;
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(c1198Yf, "input");
            OooO00o oooO00o = OooO00o;
            if (oooO00o.OooOO0()) {
                Intent intent2 = new Intent("android.provider.action.PICK_IMAGES");
                intent2.setType(oooO00o.OooO0o0(c1198Yf.OooO00o()));
                return intent2;
            }
            if (oooO00o.OooO(context)) {
                ResolveInfo resolveInfoOooO0Oo = oooO00o.OooO0Oo(context);
                if (resolveInfoOooO0Oo == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                activityInfo = resolveInfoOooO0Oo.activityInfo;
                intent = new Intent(OooO0O0);
            } else {
                if (!oooO00o.OooO0o(context)) {
                    Intent intent3 = new Intent("android.intent.action.OPEN_DOCUMENT");
                    intent3.setType(oooO00o.OooO0o0(c1198Yf.OooO00o()));
                    if (intent3.getType() != null) {
                        return intent3;
                    }
                    intent3.setType("*/*");
                    intent3.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    return intent3;
                }
                ResolveInfo resolveInfoOooO0OO = oooO00o.OooO0OO(context);
                if (resolveInfoOooO0OO == null) {
                    throw new IllegalStateException("Required value was null.".toString());
                }
                activityInfo = resolveInfoOooO0OO.activityInfo;
                intent = new Intent(OooO0Oo);
            }
            intent.setClassName(activityInfo.applicationInfo.packageName, activityInfo.name);
            intent.setType(oooO00o.OooO0o0(c1198Yf.OooO00o()));
            return intent;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Uri> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka C1198Yf c1198Yf) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(c1198Yf, "input");
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooOOO0, reason: merged with bridge method [inline-methods] */
        public final Uri OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent == null) {
                return null;
            }
            Uri data = intent.getData();
            if (data == null) {
                data = (Uri) C3124o0ooooo0.o00O00oO(C2321OooO0Oo.OooO00o.OooO00o(intent));
            }
            return data;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0O */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,959:1\n12541#2,2:960\n8676#2,2:962\n9358#2,4:964\n11365#2:968\n11700#2,3:969\n*S KotlinDebug\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestMultiplePermissions\n*L\n188#1:960,2\n195#1:962,2\n195#1:964,4\n208#1:968\n208#1:969,3\n*E\n"})
    public static final class OooOO0O extends AbstractC2319o000OooO<String[], Map<String, Boolean>> {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o(null);

        @InterfaceC1993ka
        public static final String OooO0O0 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS";

        @InterfaceC1993ka
        public static final String OooO0OO = "androidx.activity.result.contract.extra.PERMISSIONS";

        @InterfaceC1993ka
        public static final String OooO0Oo = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS";

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0O$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            @InterfaceC1993ka
            public final Intent OooO00o(@InterfaceC1993ka String[] strArr) {
                C4897ooooo0.OooOOOo(strArr, "input");
                Intent intentPutExtra = new Intent(OooOO0O.OooO0O0).putExtra(OooOO0O.OooO0OO, strArr);
                C4897ooooo0.OooOOOO(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String[] strArr) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(strArr, "input");
            return OooO00o.OooO00o(strArr);
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public Map<String, Boolean> OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i == -1 && intent != null) {
                String[] stringArrayExtra = intent.getStringArrayExtra(OooO0OO);
                int[] intArrayExtra = intent.getIntArrayExtra(OooO0Oo);
                if (intArrayExtra == null || stringArrayExtra == null) {
                    return M0.OooOoO();
                }
                ArrayList arrayList = new ArrayList(intArrayExtra.length);
                for (int i2 : intArrayExtra) {
                    arrayList.add(Boolean.valueOf(i2 == 0));
                }
                return M0.o000000(C3124o0ooooo0.o00oooo0(C2585o0O000o.o0OoOOOO(stringArrayExtra), arrayList));
            }
            return M0.OooOoO();
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public AbstractC2319o000OooO.OooO00o<Map<String, Boolean>> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String[] strArr) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(strArr, "input");
            if (strArr.length == 0) {
                return new AbstractC2319o000OooO.OooO00o<>(M0.OooOoO());
            }
            for (String str : strArr) {
                if (C3284oO0O0oO.OooO00o(context, str) != 0) {
                    return null;
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(C0555Ek.OooOo0(L0.OooOO0(strArr.length), 16));
            for (String str2 : strArr) {
                C1996kd c1996kdOooO00o = MB.OooO00o(str2, Boolean.TRUE);
                linkedHashMap.put(c1996kdOooO00o.OooO0o0(), c1996kdOooO00o.OooO0o());
            }
            return new AbstractC2319o000OooO.OooO00o<>(linkedHashMap);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOO0o, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestPermission\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,959:1\n12774#2,2:960\n*S KotlinDebug\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$RequestPermission\n*L\n228#1:960,2\n*E\n"})
    public static final class C2327OooOO0o extends AbstractC2319o000OooO<String, Boolean> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            return OooOO0O.OooO00o.OooO00o(new String[]{str});
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public Boolean OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (intent == null || i != -1) {
                return Boolean.FALSE;
            }
            int[] intArrayExtra = intent.getIntArrayExtra(OooOO0O.OooO0Oo);
            boolean z = false;
            if (intArrayExtra != null) {
                for (int i2 : intArrayExtra) {
                    if (i2 == 0) {
                        z = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public AbstractC2319o000OooO.OooO00o<Boolean> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka String str) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(str, "input");
            if (C3284oO0O0oO.OooO00o(context, str) == 0) {
                return new AbstractC2319o000OooO.OooO00o<>(Boolean.TRUE);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOO */
    public static final class OooOOO extends AbstractC2319o000OooO<C4696ooOoooOO, C2315o000OoOO> {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o(null);

        @InterfaceC1993ka
        public static final String OooO0O0 = "androidx.activity.result.contract.action.INTENT_SENDER_REQUEST";

        @InterfaceC1993ka
        public static final String OooO0OO = "androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST";

        @InterfaceC1993ka
        public static final String OooO0Oo = "androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION";

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOO$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka C4696ooOoooOO c4696ooOoooOO) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(c4696ooOoooOO, "input");
            Intent intentPutExtra = new Intent(OooO0O0).putExtra(OooO0OO, c4696ooOoooOO);
            C4897ooooo0.OooOOOO(intentPutExtra, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
            return intentPutExtra;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public C2315o000OoOO OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            return new C2315o000OoOO(i, intent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOO0 */
    public static final class OooOOO0 extends AbstractC2319o000OooO<Intent, C2315o000OoOO> {

        @InterfaceC1993ka
        public static final OooO00o OooO00o = new OooO00o(null);

        @InterfaceC1993ka
        public static final String OooO0O0 = "androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE";

        /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOO0$OooO00o */
        public static final class OooO00o {
            public OooO00o() {
            }

            public /* synthetic */ OooO00o(C3469oOO000oo c3469oOO000oo) {
                this();
            }
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka Intent intent) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(intent, "input");
            return intent;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public C2315o000OoOO OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            return new C2315o000OoOO(i, intent);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOOO */
    public static class OooOOOO extends AbstractC2319o000OooO<Uri, Boolean> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(uri, "input");
            Intent intentPutExtra = new Intent("android.media.action.IMAGE_CAPTURE").putExtra("output", uri);
            C4897ooooo0.OooOOOO(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
            return intentPutExtra;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Boolean OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            return Boolean.valueOf(i == -1);
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Boolean> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(uri, "input");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOOo, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$TakePicturePreview\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    public static class C2328OooOOOo extends AbstractC2319o000OooO<Void, Bitmap> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC0687Ja Void r2) {
            C4897ooooo0.OooOOOo(context, "context");
            return new Intent("android.media.action.IMAGE_CAPTURE");
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Bitmap OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return (Bitmap) intent.getParcelableExtra("data");
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Bitmap> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC0687Ja Void r2) {
            C4897ooooo0.OooOOOo(context, "context");
            return null;
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.o000Oooo$OooOOo0, reason: case insensitive filesystem */
    @InterfaceC1585eu({"SMAP\nActivityResultContracts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityResultContracts.kt\nandroidx/activity/result/contract/ActivityResultContracts$TakeVideo\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,959:1\n1#2:960\n*E\n"})
    @InterfaceC3495oOO0O0o(message = "The thumbnail bitmap is rarely returned and is not a good signal to determine\n      whether the video was actually successfully captured. Use {@link CaptureVideo} instead.")
    public static class C2329OooOOo0 extends AbstractC2319o000OooO<Uri, Bitmap> {
        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC2877o0o000O0
        @InterfaceC1993ka
        /* JADX INFO: renamed from: OooO0Oo, reason: merged with bridge method [inline-methods] */
        public Intent OooO00o(@InterfaceC1993ka Context context, @InterfaceC1993ka Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(uri, "input");
            Intent intentPutExtra = new Intent("android.media.action.VIDEO_CAPTURE").putExtra("output", uri);
            C4897ooooo0.OooOOOO(intentPutExtra, "Intent(MediaStore.ACTION…tore.EXTRA_OUTPUT, input)");
            return intentPutExtra;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o, reason: merged with bridge method [inline-methods] */
        public final Bitmap OooO0OO(int i, @InterfaceC0687Ja Intent intent) {
            if (i != -1) {
                intent = null;
            }
            if (intent != null) {
                return (Bitmap) intent.getParcelableExtra("data");
            }
            return null;
        }

        @Override // com.ninja.engine.AbstractC2319o000OooO
        @InterfaceC0687Ja
        /* JADX INFO: renamed from: OooO0o0, reason: merged with bridge method [inline-methods] */
        public final AbstractC2319o000OooO.OooO00o<Bitmap> OooO0O0(@InterfaceC1993ka Context context, @InterfaceC1993ka Uri uri) {
            C4897ooooo0.OooOOOo(context, "context");
            C4897ooooo0.OooOOOo(uri, "input");
            return null;
        }
    }
}
