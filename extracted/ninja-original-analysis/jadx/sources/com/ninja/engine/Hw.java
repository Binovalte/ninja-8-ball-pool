package com.ninja.engine;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Hw extends AbstractC0453Am implements View.OnClickListener {
    public static final boolean OoooOO0 = false;
    public static final int OoooOOO = 50;
    public static final int OoooOOo = 0;
    public static final int OoooOo0 = 1;
    public static final int OoooOoO = 2;
    public static final int OoooOoo = -1;
    public static final String o000oOoO = "SuggestionsAdapter";
    public int Oooo;
    public final Context Oooo0;
    public final SearchView Oooo00O;
    public final SearchableInfo Oooo00o;
    public final WeakHashMap<String, Drawable.ConstantState> Oooo0O0;
    public final int Oooo0OO;
    public int Oooo0o;
    public boolean Oooo0o0;
    public ColorStateList Oooo0oO;
    public int Oooo0oo;
    public int OoooO;
    public int OoooO0;
    public int OoooO00;
    public int OoooO0O;

    public static final class OooO00o {
        public final TextView OooO00o;
        public final TextView OooO0O0;
        public final ImageView OooO0OO;
        public final ImageView OooO0Oo;
        public final ImageView OooO0o0;

        public OooO00o(View view) {
            this.OooO00o = (TextView) view.findViewById(android.R.id.text1);
            this.OooO0O0 = (TextView) view.findViewById(android.R.id.text2);
            this.OooO0OO = (ImageView) view.findViewById(android.R.id.icon1);
            this.OooO0Oo = (ImageView) view.findViewById(android.R.id.icon2);
            this.OooO0o0 = (ImageView) view.findViewById(C5554yj.C5557OooO0oO.OooOoO);
        }
    }

    public Hw(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.Oooo0o0 = false;
        this.Oooo0o = 1;
        this.Oooo0oo = -1;
        this.Oooo = -1;
        this.OoooO00 = -1;
        this.OoooO0 = -1;
        this.OoooO0O = -1;
        this.OoooO = -1;
        this.Oooo00O = searchView;
        this.Oooo00o = searchableInfo;
        this.Oooo0OO = searchView.getSuggestionCommitIconResId();
        this.Oooo0 = context;
        this.Oooo0O0 = weakHashMap;
    }

    public static String OooOo0(Cursor cursor, String str) {
        return OooOooO(cursor, cursor.getColumnIndex(str));
    }

    public static String OooOooO(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, com.ninja.engine.C3382oO0o0oO.OooO00o
    public CharSequence OooO00o(Cursor cursor) {
        String strOooOo0;
        String strOooOo1;
        if (cursor == null) {
            return null;
        }
        String strOooOo2 = OooOo0(cursor, "suggest_intent_query");
        if (strOooOo2 != null) {
            return strOooOo2;
        }
        if (this.Oooo00o.shouldRewriteQueryFromData() && (strOooOo1 = OooOo0(cursor, "suggest_intent_data")) != null) {
            return strOooOo1;
        }
        if (!this.Oooo00o.shouldRewriteQueryFromText() || (strOooOo0 = OooOo0(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return strOooOo0;
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, com.ninja.engine.C3382oO0o0oO.OooO00o
    public void OooO0O0(Cursor cursor) {
        if (this.Oooo0o0) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.OooO0O0(cursor);
            if (cursor != null) {
                this.Oooo0oo = cursor.getColumnIndex("suggest_text_1");
                this.Oooo = cursor.getColumnIndex("suggest_text_2");
                this.OoooO00 = cursor.getColumnIndex("suggest_text_2_url");
                this.OoooO0 = cursor.getColumnIndex("suggest_icon_1");
                this.OoooO0O = cursor.getColumnIndex("suggest_icon_2");
                this.OoooO = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, com.ninja.engine.C3382oO0o0oO.OooO00o
    public Cursor OooO0Oo(CharSequence charSequence) {
        String string = charSequence == null ? "" : charSequence.toString();
        if (this.Oooo00O.getVisibility() == 0 && this.Oooo00O.getWindowVisibility() == 0) {
            try {
                Cursor cursorOooOoo = OooOoo(this.Oooo00o, string, 50);
                if (cursorOooOoo != null) {
                    cursorOooOoo.getCount();
                    return cursorOooOoo;
                }
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0
    public void OooO0o0(View view, Context context, Cursor cursor) {
        OooO00o oooO00o = (OooO00o) view.getTag();
        int i = this.OoooO;
        int i2 = i != -1 ? cursor.getInt(i) : 0;
        if (oooO00o.OooO00o != null) {
            Oooo00O(oooO00o.OooO00o, OooOooO(cursor, this.Oooo0oo));
        }
        if (oooO00o.OooO0O0 != null) {
            String strOooOooO = OooOooO(cursor, this.OoooO00);
            CharSequence charSequenceOooOOo = strOooOooO != null ? OooOOo(strOooOooO) : OooOooO(cursor, this.Oooo);
            if (TextUtils.isEmpty(charSequenceOooOOo)) {
                TextView textView = oooO00o.OooO00o;
                if (textView != null) {
                    textView.setSingleLine(false);
                    oooO00o.OooO00o.setMaxLines(2);
                }
            } else {
                TextView textView2 = oooO00o.OooO00o;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    oooO00o.OooO00o.setMaxLines(1);
                }
            }
            Oooo00O(oooO00o.OooO0O0, charSequenceOooOOo);
        }
        ImageView imageView = oooO00o.OooO0OO;
        if (imageView != null) {
            Oooo000(imageView, OooOoO(cursor), 4);
        }
        ImageView imageView2 = oooO00o.OooO0Oo;
        if (imageView2 != null) {
            Oooo000(imageView2, OooOoOO(cursor), 8);
        }
        int i3 = this.Oooo0o;
        if (i3 != 2 && (i3 != 1 || (i2 & 1) == 0)) {
            oooO00o.OooO0o0.setVisibility(8);
            return;
        }
        oooO00o.OooO0o0.setVisibility(0);
        oooO00o.OooO0o0.setTag(oooO00o.OooO00o.getText());
        oooO00o.OooO0o0.setOnClickListener(this);
    }

    @Override // com.ninja.engine.AbstractC0453Am, com.ninja.engine.AbstractC3383oO0o0oO0
    public View OooOO0(Context context, Cursor cursor, ViewGroup viewGroup) {
        View viewOooOO0 = super.OooOO0(context, cursor, viewGroup);
        viewOooOO0.setTag(new OooO00o(viewOooOO0));
        ((ImageView) viewOooOO0.findViewById(C5554yj.C5557OooO0oO.OooOoO)).setImageResource(this.Oooo0OO);
        return viewOooOO0;
    }

    public final Drawable OooOOOo(String str) {
        Drawable.ConstantState constantState = this.Oooo0O0.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    public final CharSequence OooOOo(CharSequence charSequence) {
        if (this.Oooo0oO == null) {
            TypedValue typedValue = new TypedValue();
            this.Oooo0.getTheme().resolveAttribute(C5554yj.OooO0O0.o00OOO00, typedValue, true);
            this.Oooo0oO = this.Oooo0.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan(null, 0, 0, this.Oooo0oO, null), 0, charSequence.length(), 33);
        return spannableString;
    }

    public void OooOOo0() {
        OooO0O0(null);
        this.Oooo0o0 = true;
    }

    public final Drawable OooOOoo(ComponentName componentName) {
        PackageManager packageManager = this.Oooo0.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid icon resource ");
            sb.append(iconResource);
            sb.append(" for ");
            sb.append(componentName.flattenToShortString());
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            e.toString();
            return null;
        }
    }

    public Drawable OooOo(Uri uri) throws FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.Oooo0.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    public final Drawable OooOo00(ComponentName componentName) {
        String strFlattenToShortString = componentName.flattenToShortString();
        if (!this.Oooo0O0.containsKey(strFlattenToShortString)) {
            Drawable drawableOooOOoo = OooOOoo(componentName);
            this.Oooo0O0.put(strFlattenToShortString, drawableOooOOoo != null ? drawableOooOOoo.getConstantState() : null);
            return drawableOooOOoo;
        }
        Drawable.ConstantState constantState = this.Oooo0O0.get(strFlattenToShortString);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable(this.Oooo0.getResources());
    }

    public final Drawable OooOo0O() {
        Drawable drawableOooOo00 = OooOo00(this.Oooo00o.getSearchActivity());
        return drawableOooOo00 != null ? drawableOooOo00 : this.Oooo0.getPackageManager().getDefaultActivityIcon();
    }

    public final Drawable OooOo0o(Uri uri) {
        try {
            if ("android.resource".equals(uri.getScheme())) {
                try {
                    return OooOo(uri);
                } catch (Resources.NotFoundException unused) {
                    throw new FileNotFoundException("Resource does not exist: " + uri);
                }
            }
            InputStream inputStreamOpenInputStream = this.Oooo0.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                throw new FileNotFoundException("Failed to open " + uri);
            }
            try {
                Drawable drawableCreateFromStream = Drawable.createFromStream(inputStreamOpenInputStream, null);
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused2) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Error closing icon stream for ");
                    sb.append(uri);
                }
                return drawableCreateFromStream;
            } catch (Throwable th) {
                try {
                    inputStreamOpenInputStream.close();
                } catch (IOException unused3) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Error closing icon stream for ");
                    sb2.append(uri);
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("Icon not found: ");
            sb3.append(uri);
            sb3.append(", ");
            sb3.append(e.getMessage());
            return null;
        }
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Icon not found: ");
        sb4.append(uri);
        sb4.append(", ");
        sb4.append(e.getMessage());
        return null;
    }

    public final Drawable OooOoO(Cursor cursor) {
        int i = this.OoooO0;
        if (i == -1) {
            return null;
        }
        Drawable drawableOooOoO0 = OooOoO0(cursor.getString(i));
        return drawableOooOoO0 != null ? drawableOooOoO0 : OooOo0O();
    }

    public final Drawable OooOoO0(String str) {
        if (str == null || str.isEmpty() || C1956k9.o0000Ooo.equals(str)) {
            return null;
        }
        try {
            int i = Integer.parseInt(str);
            String str2 = "android.resource://" + this.Oooo0.getPackageName() + "/" + i;
            Drawable drawableOooOOOo = OooOOOo(str2);
            if (drawableOooOOOo != null) {
                return drawableOooOOOo;
            }
            Drawable drawableOooOO0o = C3284oO0O0oO.OooOO0o(this.Oooo0, i);
            Oooo00o(str2, drawableOooOO0o);
            return drawableOooOO0o;
        } catch (Resources.NotFoundException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append("Icon resource not found: ");
            sb.append(str);
            return null;
        } catch (NumberFormatException unused2) {
            Drawable drawableOooOOOo2 = OooOOOo(str);
            if (drawableOooOOOo2 != null) {
                return drawableOooOOOo2;
            }
            Drawable drawableOooOo0o = OooOo0o(Uri.parse(str));
            Oooo00o(str, drawableOooOo0o);
            return drawableOooOo0o;
        }
    }

    public final Drawable OooOoOO(Cursor cursor) {
        int i = this.OoooO0O;
        if (i == -1) {
            return null;
        }
        return OooOoO0(cursor.getString(i));
    }

    public Cursor OooOoo(SearchableInfo searchableInfo, String str, int i) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i > 0) {
            builderFragment.appendQueryParameter("limit", String.valueOf(i));
        }
        return this.Oooo0.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    public int OooOoo0() {
        return this.Oooo0o;
    }

    public void OooOooo(int i) {
        this.Oooo0o = i;
    }

    public final void Oooo0(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    public final void Oooo000(ImageView imageView, Drawable drawable, int i) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    public final void Oooo00O(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public final void Oooo00o(String str, Drawable drawable) {
        if (drawable != null) {
            this.Oooo0O0.put(str, drawable.getConstantState());
        }
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View viewOooO = OooO(this.Oooo0, OooO0OO(), viewGroup);
            if (viewOooO != null) {
                ((OooO00o) viewOooO.getTag()).OooO00o.setText(e.toString());
            }
            return viewOooO;
        }
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            View viewOooOO0 = OooOO0(this.Oooo0, OooO0OO(), viewGroup);
            if (viewOooOO0 != null) {
                ((OooO00o) viewOooOO0.getTag()).OooO00o.setText(e.toString());
            }
            return viewOooOO0;
        }
    }

    @Override // com.ninja.engine.AbstractC3383oO0o0oO0, android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Oooo0(OooO0OO());
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Oooo0(OooO0OO());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.Oooo00O.Ooooo00((CharSequence) tag);
        }
    }
}
