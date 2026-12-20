package com.ninja.engine;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.ninja.engine.o00oOoOO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1585eu({"SMAP\nAppSharedPreferenceDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSharedPreferenceDelegate.kt\ncom/ninja/engine/app/AppSharedPreferenceDelegate\n+ 2 SharedPreferences.kt\nandroidx/core/content/SharedPreferencesKt\n*L\n1#1,59:1\n41#2,12:60\n*S KotlinDebug\n*F\n+ 1 AppSharedPreferenceDelegate.kt\ncom/ninja/engine/app/AppSharedPreferenceDelegate\n*L\n43#1:60,12\n*E\n"})
public class C2536o00oOoOO<Data> implements InterfaceC0957Pk<Object, Data> {
    public final Data OooO00o;

    @InterfaceC1993ka
    public final O00O0O0 OooO0O0;

    /* JADX INFO: renamed from: com.ninja.engine.o00oOoOO$OooO00o */
    public static final class OooO00o extends O000OO0O implements InterfaceC4236oo0OO00o<SharedPreferences> {
        public final /* synthetic */ Context OooOo0;
        public final /* synthetic */ String OooOo00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OooO00o(String str, Context context) {
            super(0);
            this.OooOo00 = str;
            this.OooOo0 = context;
        }

        @Override // com.ninja.engine.InterfaceC4236oo0OO00o
        /* JADX INFO: renamed from: OooO0OO, reason: merged with bridge method [inline-methods] */
        public final SharedPreferences OooOO0O() {
            return this.OooOo0.getSharedPreferences(TextUtils.isEmpty(this.OooOo00) ? C2536o00oOoOO.class.getSimpleName() : this.OooOo00, 0);
        }
    }

    public C2536o00oOoOO(@InterfaceC1993ka Context context, Data data, @InterfaceC0687Ja String str) {
        C4897ooooo0.OooOOOo(context, "context");
        this.OooO00o = data;
        this.OooO0O0 = O00Oo000.OooO00o(new OooO00o(str, context));
    }

    @Override // com.ninja.engine.InterfaceC0957Pk, com.ninja.engine.InterfaceC0812Nk
    public Data OooO00o(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o) {
        C4897ooooo0.OooOOOo(obj, "thisRef");
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        return OooO0OO(interfaceC4867ooooO00o.getName(), this.OooO00o);
    }

    @Override // com.ninja.engine.InterfaceC0957Pk
    public void OooO0O0(@InterfaceC1993ka Object obj, @InterfaceC1993ka InterfaceC4867ooooO00o<?> interfaceC4867ooooO00o, @InterfaceC0687Ja Data data) {
        C4897ooooo0.OooOOOo(obj, "thisRef");
        C4897ooooo0.OooOOOo(interfaceC4867ooooO00o, "property");
        OooO0o0(interfaceC4867ooooO00o.getName(), data);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Data OooO0OO(@InterfaceC1993ka String str, Data data) {
        Object objValueOf;
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        SharedPreferences sharedPreferencesOooO0Oo = OooO0Oo();
        if (data instanceof Integer) {
            objValueOf = Integer.valueOf(sharedPreferencesOooO0Oo.getInt(str, ((Number) data).intValue()));
        } else if (data instanceof Long) {
            objValueOf = Long.valueOf(sharedPreferencesOooO0Oo.getLong(str, ((Number) data).longValue()));
        } else if (data instanceof Float) {
            objValueOf = Float.valueOf(sharedPreferencesOooO0Oo.getFloat(str, ((Number) data).floatValue()));
        } else if (data instanceof String) {
            objValueOf = sharedPreferencesOooO0Oo.getString(str, (String) data);
            C4897ooooo0.OooOOO0(objValueOf);
        } else {
            if (!(data instanceof Boolean)) {
                throw new IllegalArgumentException("This type " + data + " can not be saved into sharedPreferences");
            }
            objValueOf = Boolean.valueOf(sharedPreferencesOooO0Oo.getBoolean(str, ((Boolean) data).booleanValue()));
        }
        if (!(objValueOf instanceof Object)) {
            objValueOf = null;
        }
        return objValueOf == null ? data : (Data) objValueOf;
    }

    public final SharedPreferences OooO0Oo() {
        return (SharedPreferences) this.OooO0O0.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void OooO0o0(@InterfaceC1993ka String str, @InterfaceC0687Ja Data data) {
        C4897ooooo0.OooOOOo(str, C1167Xf.OooOO0);
        SharedPreferences sharedPreferencesOooO0Oo = OooO0Oo();
        C4897ooooo0.OooOOOO(sharedPreferencesOooO0Oo, "<get-mSharedPreferences>(...)");
        SharedPreferences.Editor editorEdit = sharedPreferencesOooO0Oo.edit();
        if (data == 0) {
            editorEdit.remove(str);
        } else if (data instanceof Integer) {
            editorEdit.putInt(str, ((Number) data).intValue());
        } else if (data instanceof Long) {
            editorEdit.putLong(str, ((Number) data).longValue());
        } else if (data instanceof Float) {
            editorEdit.putFloat(str, ((Number) data).floatValue());
        } else if (data instanceof String) {
            editorEdit.putString(str, (String) data);
        } else {
            if (!(data instanceof Boolean)) {
                throw new IllegalArgumentException("This type " + this.OooO00o + " can not be saved into Preferences");
            }
            editorEdit.putBoolean(str, ((Boolean) data).booleanValue());
        }
        editorEdit.apply();
    }

    public /* synthetic */ C2536o00oOoOO(Context context, Object obj, String str, int i, C3469oOO000oo c3469oOO000oo) {
        this(context, obj, (i & 4) != 0 ? null : str);
    }
}
