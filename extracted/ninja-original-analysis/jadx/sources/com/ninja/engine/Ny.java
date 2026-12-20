package com.ninja.engine;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.Editable;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Ny {
    public static final int OooO00o = 0;
    public static final int OooO0O0 = 1;

    @InterfaceC1300am(23)
    public static class OooO00o {
        public static int OooO00o(TextView textView) {
            return textView.getBreakStrategy();
        }

        public static ColorStateList OooO0O0(TextView textView) {
            return textView.getCompoundDrawableTintList();
        }

        public static PorterDuff.Mode OooO0OO(TextView textView) {
            return textView.getCompoundDrawableTintMode();
        }

        public static int OooO0Oo(TextView textView) {
            return textView.getHyphenationFrequency();
        }

        public static void OooO0o(TextView textView, ColorStateList colorStateList) {
            textView.setCompoundDrawableTintList(colorStateList);
        }

        public static void OooO0o0(TextView textView, int i) {
            textView.setBreakStrategy(i);
        }

        public static void OooO0oO(TextView textView, PorterDuff.Mode mode) {
            textView.setCompoundDrawableTintMode(mode);
        }

        public static void OooO0oo(TextView textView, int i) {
            textView.setHyphenationFrequency(i);
        }
    }

    @InterfaceC1300am(24)
    public static class OooO0O0 {
        public static DecimalFormatSymbols OooO00o(Locale locale) {
            return DecimalFormatSymbols.getInstance(locale);
        }
    }

    @InterfaceC1300am(26)
    public static class OooO0OO {
        public static int OooO00o(TextView textView) {
            return textView.getAutoSizeMaxTextSize();
        }

        public static int OooO0O0(TextView textView) {
            return textView.getAutoSizeMinTextSize();
        }

        public static int OooO0OO(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static int[] OooO0Oo(TextView textView) {
            return textView.getAutoSizeTextAvailableSizes();
        }

        public static void OooO0o(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        public static int OooO0o0(TextView textView) {
            return textView.getAutoSizeTextType();
        }

        public static void OooO0oO(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        public static void OooO0oo(TextView textView, int i) {
            textView.setAutoSizeTextTypeWithDefaults(i);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface OooO0o {
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ny$OooO0o0, reason: case insensitive filesystem */
    @InterfaceC1300am(34)
    public static class C0824OooO0o0 {
        public static void OooO00o(@InterfaceC1485da TextView textView, int i, @InterfaceC4054oo000OO(from = 0.0d) float f) {
            textView.setLineHeight(i, f);
        }
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ny$OooO0oO, reason: case insensitive filesystem */
    @InterfaceC1300am(26)
    public static class ActionModeCallbackC0825OooO0oO implements ActionMode.Callback {
        public static final int OooO0oO = 100;
        public final ActionMode.Callback OooO00o;
        public final TextView OooO0O0;
        public Class<?> OooO0OO;
        public Method OooO0Oo;
        public boolean OooO0o = false;
        public boolean OooO0o0;

        public ActionModeCallbackC0825OooO0oO(ActionMode.Callback callback, TextView textView) {
            this.OooO00o = callback;
            this.OooO0O0 = textView;
        }

        public final Intent OooO00o() {
            return new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain");
        }

        public final Intent OooO0O0(ResolveInfo resolveInfo, TextView textView) {
            Intent intentPutExtra = OooO00o().putExtra("android.intent.extra.PROCESS_TEXT_READONLY", !OooO0o0(textView));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            return intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
        }

        public final List<ResolveInfo> OooO0OO(Context context, PackageManager packageManager) {
            ArrayList arrayList = new ArrayList();
            if (!(context instanceof Activity)) {
                return arrayList;
            }
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(OooO00o(), 0)) {
                if (OooO0o(resolveInfo, context)) {
                    arrayList.add(resolveInfo);
                }
            }
            return arrayList;
        }

        @InterfaceC1485da
        public ActionMode.Callback OooO0Oo() {
            return this.OooO00o;
        }

        public final boolean OooO0o(ResolveInfo resolveInfo, Context context) {
            if (context.getPackageName().equals(resolveInfo.activityInfo.packageName)) {
                return true;
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (!activityInfo.exported) {
                return false;
            }
            String str = activityInfo.permission;
            return str == null || context.checkSelfPermission(str) == 0;
        }

        public final boolean OooO0o0(TextView textView) {
            return (textView instanceof Editable) && textView.onCheckIsTextEditor() && textView.isEnabled();
        }

        public final void OooO0oO(Menu menu) {
            Context context = this.OooO0O0.getContext();
            PackageManager packageManager = context.getPackageManager();
            if (!this.OooO0o) {
                this.OooO0o = true;
                try {
                    Class<?> cls = Class.forName("com.android.internal.view.menu.MenuBuilder");
                    this.OooO0OO = cls;
                    this.OooO0Oo = cls.getDeclaredMethod("removeItemAt", Integer.TYPE);
                    this.OooO0o0 = true;
                } catch (ClassNotFoundException | NoSuchMethodException unused) {
                    this.OooO0OO = null;
                    this.OooO0Oo = null;
                    this.OooO0o0 = false;
                }
            }
            try {
                Method declaredMethod = (this.OooO0o0 && this.OooO0OO.isInstance(menu)) ? this.OooO0Oo : menu.getClass().getDeclaredMethod("removeItemAt", Integer.TYPE);
                for (int size = menu.size() - 1; size >= 0; size--) {
                    MenuItem item = menu.getItem(size);
                    if (item.getIntent() != null && "android.intent.action.PROCESS_TEXT".equals(item.getIntent().getAction())) {
                        declaredMethod.invoke(menu, Integer.valueOf(size));
                    }
                }
                List<ResolveInfo> listOooO0OO = OooO0OO(context, packageManager);
                for (int i = 0; i < listOooO0OO.size(); i++) {
                    ResolveInfo resolveInfo = listOooO0OO.get(i);
                    menu.add(0, 0, i + 100, resolveInfo.loadLabel(packageManager)).setIntent(OooO0O0(resolveInfo, this.OooO0O0)).setShowAsAction(1);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused2) {
            }
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.OooO00o.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            return this.OooO00o.onCreateActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            this.OooO00o.onDestroyActionMode(actionMode);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            OooO0oO(menu);
            return this.OooO00o.onPrepareActionMode(actionMode, menu);
        }
    }

    public static int OooO(@InterfaceC1485da TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int OooO00o(@InterfaceC1485da TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return OooO0OO.OooO00o(textView);
        }
        if (textView instanceof InterfaceC2621o0O00oO0) {
            return ((InterfaceC2621o0O00oO0) textView).getAutoSizeMaxTextSize();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int OooO0O0(@InterfaceC1485da TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return OooO0OO.OooO0O0(textView);
        }
        if (textView instanceof InterfaceC2621o0O00oO0) {
            return ((InterfaceC2621o0O00oO0) textView).getAutoSizeMinTextSize();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int OooO0OO(@InterfaceC1485da TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return OooO0OO.OooO0OO(textView);
        }
        if (textView instanceof InterfaceC2621o0O00oO0) {
            return ((InterfaceC2621o0O00oO0) textView).getAutoSizeStepGranularity();
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC1485da
    public static int[] OooO0Oo(@InterfaceC1485da TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return OooO0OO.OooO0Oo(textView);
        }
        return textView instanceof InterfaceC2621o0O00oO0 ? ((InterfaceC2621o0O00oO0) textView).getAutoSizeTextAvailableSizes() : new int[0];
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0711Ka
    public static ColorStateList OooO0o(@InterfaceC1485da TextView textView) {
        C1827ih.OooOO0o(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO00o.OooO0O0(textView);
        }
        if (textView instanceof Wz) {
            return ((Wz) textView).getSupportCompoundDrawablesTintList();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int OooO0o0(@InterfaceC1485da TextView textView) {
        if (Build.VERSION.SDK_INT >= 27) {
            return OooO0OO.OooO0o0(textView);
        }
        if (textView instanceof InterfaceC2621o0O00oO0) {
            return ((InterfaceC2621o0O00oO0) textView).getAutoSizeTextType();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC0711Ka
    public static PorterDuff.Mode OooO0oO(@InterfaceC1485da TextView textView) {
        C1827ih.OooOO0o(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            return OooO00o.OooO0OO(textView);
        }
        if (textView instanceof Wz) {
            return ((Wz) textView).getSupportCompoundDrawablesTintMode();
        }
        return null;
    }

    @InterfaceC1485da
    @InterfaceC0698Jl(expression = "textView.getCompoundDrawablesRelative()")
    @Deprecated
    public static Drawable[] OooO0oo(@InterfaceC1485da TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int OooOO0(@InterfaceC1485da TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    @InterfaceC0698Jl(expression = "textView.getMaxLines()")
    @Deprecated
    public static int OooOO0O(@InterfaceC1485da TextView textView) {
        return textView.getMaxLines();
    }

    @InterfaceC0698Jl(expression = "textView.getMinLines()")
    @Deprecated
    public static int OooOO0o(@InterfaceC1485da TextView textView) {
        return textView.getMinLines();
    }

    public static TextDirectionHeuristic OooOOO(@InterfaceC1485da TextView textView) {
        if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            return TextDirectionHeuristics.LTR;
        }
        if (Build.VERSION.SDK_INT >= 28 && (textView.getInputType() & 15) == 3) {
            byte directionality = Character.getDirectionality(C0823OooO0Oo.OooO0O0(OooO0O0.OooO00o(textView.getTextLocale()))[0].codePointAt(0));
            return (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        boolean z = textView.getLayoutDirection() == 1;
        switch (textView.getTextDirection()) {
            case 2:
                return TextDirectionHeuristics.ANYRTL_LTR;
            case 3:
                return TextDirectionHeuristics.LTR;
            case 4:
                return TextDirectionHeuristics.RTL;
            case 5:
                return TextDirectionHeuristics.LOCALE;
            case 6:
                return TextDirectionHeuristics.FIRSTSTRONG_LTR;
            case 7:
                return TextDirectionHeuristics.FIRSTSTRONG_RTL;
            default:
                return z ? TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR;
        }
    }

    public static int OooOOO0(@InterfaceC1485da TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    @InterfaceC1485da
    public static C1123Vg.OooO0O0 OooOOOO(@InterfaceC1485da TextView textView) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new C1123Vg.OooO0O0(C0823OooO0Oo.OooO0OO(textView));
        }
        C1123Vg.OooO0O0.OooO00o oooO00o = new C1123Vg.OooO0O0.OooO00o(new TextPaint(textView.getPaint()));
        if (i >= 23) {
            oooO00o.OooO0O0(OooO00o.OooO00o(textView));
            oooO00o.OooO0OO(OooO00o.OooO0Oo(textView));
        }
        oooO00o.OooO0Oo(OooOOO(textView));
        return oooO00o.OooO00o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooOOOo(@InterfaceC1485da TextView textView, int i, int i2, int i3, int i4) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 27) {
            OooO0OO.OooO0o(textView, i, i2, i3, i4);
        } else if (textView instanceof InterfaceC2621o0O00oO0) {
            ((InterfaceC2621o0O00oO0) textView).setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooOOo(@InterfaceC1485da TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 27) {
            OooO0OO.OooO0oo(textView, i);
        } else if (textView instanceof InterfaceC2621o0O00oO0) {
            ((InterfaceC2621o0O00oO0) textView).setAutoSizeTextTypeWithDefaults(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooOOo0(@InterfaceC1485da TextView textView, @InterfaceC1485da int[] iArr, int i) throws IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 27) {
            OooO0OO.OooO0oO(textView, iArr, i);
        } else if (textView instanceof InterfaceC2621o0O00oO0) {
            ((InterfaceC2621o0O00oO0) textView).setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooOOoo(@InterfaceC1485da TextView textView, @InterfaceC0711Ka ColorStateList colorStateList) {
        C1827ih.OooOO0o(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO0o(textView, colorStateList);
        } else if (textView instanceof Wz) {
            ((Wz) textView).setSupportCompoundDrawablesTintList(colorStateList);
        }
    }

    @InterfaceC0698Jl(expression = "textView.setCustomSelectionActionModeCallback(callback)")
    @Deprecated
    public static void OooOo(@InterfaceC1485da TextView textView, @InterfaceC1485da ActionMode.Callback callback) {
        textView.setCustomSelectionActionModeCallback(Oooo00O(textView, callback));
    }

    @InterfaceC0698Jl(expression = "textView.setCompoundDrawablesRelative(start, top, end, bottom)")
    @Deprecated
    public static void OooOo0(@InterfaceC1485da TextView textView, @InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void OooOo00(@InterfaceC1485da TextView textView, @InterfaceC0711Ka PorterDuff.Mode mode) {
        C1827ih.OooOO0o(textView);
        if (Build.VERSION.SDK_INT >= 24) {
            OooO00o.OooO0oO(textView, mode);
        } else if (textView instanceof Wz) {
            ((Wz) textView).setSupportCompoundDrawablesTintMode(mode);
        }
    }

    @InterfaceC0698Jl(expression = "textView.setCompoundDrawablesRelativeWithIntrinsicBounds(start, top, end, bottom)")
    @Deprecated
    public static void OooOo0O(@InterfaceC1485da TextView textView, @InterfaceC3612oOOOo00 int i, @InterfaceC3612oOOOo00 int i2, @InterfaceC3612oOOOo00 int i3, @InterfaceC3612oOOOo00 int i4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @InterfaceC0698Jl(expression = "textView.setCompoundDrawablesRelativeWithIntrinsicBounds(start, top, end, bottom)")
    @Deprecated
    public static void OooOo0o(@InterfaceC1485da TextView textView, @InterfaceC0711Ka Drawable drawable, @InterfaceC0711Ka Drawable drawable2, @InterfaceC0711Ka Drawable drawable3, @InterfaceC0711Ka Drawable drawable4) {
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    public static void OooOoO(@InterfaceC1485da TextView textView, @InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        C1827ih.OooO(i);
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static void OooOoO0(@InterfaceC1485da TextView textView, @InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        C1827ih.OooO(i);
        if (Build.VERSION.SDK_INT >= 28) {
            C0823OooO0Oo.OooO0Oo(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void OooOoOO(@InterfaceC1485da TextView textView, @InterfaceC4663ooOoOooO(from = 0) @InterfaceC5553yi int i) {
        C1827ih.OooO(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static void OooOoo(@InterfaceC1485da TextView textView, @InterfaceC1485da C1123Vg c1123Vg) {
        CharSequence charSequenceOooO00o;
        if (Build.VERSION.SDK_INT >= 29) {
            charSequenceOooO00o = C0823OooO0Oo.OooO00o(c1123Vg.OooO0o());
        } else {
            boolean zOooO00o = OooOOOO(textView).OooO00o(c1123Vg.OooO0o0());
            charSequenceOooO00o = c1123Vg;
            if (!zOooO00o) {
                throw new IllegalArgumentException("Given text can not be applied to TextView.");
            }
        }
        textView.setText(charSequenceOooO00o);
    }

    public static void OooOoo0(@InterfaceC1485da TextView textView, int i, @InterfaceC4054oo000OO(from = 0.0d) float f) {
        if (Build.VERSION.SDK_INT >= 34) {
            C0824OooO0o0.OooO00o(textView, i, f);
        } else {
            OooOoOO(textView, Math.round(TypedValue.applyDimension(i, f, textView.getResources().getDisplayMetrics())));
        }
    }

    public static void OooOooO(@InterfaceC1485da TextView textView, @InterfaceC5439ww int i) {
        if (Build.VERSION.SDK_INT >= 23) {
            textView.setTextAppearance(i);
        } else {
            textView.setTextAppearance(textView.getContext(), i);
        }
    }

    public static void OooOooo(@InterfaceC1485da TextView textView, @InterfaceC1485da C1123Vg.OooO0O0 oooO0O0) {
        textView.setTextDirection(OooOOO0(oooO0O0.OooO0Oo()));
        if (Build.VERSION.SDK_INT >= 23) {
            textView.getPaint().set(oooO0O0.OooO0o0());
            OooO00o.OooO0o0(textView, oooO0O0.OooO0O0());
            OooO00o.OooO0oo(textView, oooO0O0.OooO0OO());
        } else {
            float textScaleX = oooO0O0.OooO0o0().getTextScaleX();
            textView.getPaint().set(oooO0O0.OooO0o0());
            if (textScaleX == textView.getTextScaleX()) {
                textView.setTextScaleX((textScaleX / 2.0f) + 1.0f);
            }
            textView.setTextScaleX(textScaleX);
        }
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static ActionMode.Callback Oooo000(@InterfaceC0711Ka ActionMode.Callback callback) {
        return (!(callback instanceof ActionModeCallbackC0825OooO0oO) || Build.VERSION.SDK_INT < 26) ? callback : ((ActionModeCallbackC0825OooO0oO) callback).OooO0Oo();
    }

    @InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
    @InterfaceC0711Ka
    public static ActionMode.Callback Oooo00O(@InterfaceC1485da TextView textView, @InterfaceC0711Ka ActionMode.Callback callback) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof ActionModeCallbackC0825OooO0oO) || callback == null) ? callback : new ActionModeCallbackC0825OooO0oO(callback, textView);
    }

    /* JADX INFO: renamed from: com.ninja.engine.Ny$OooO0Oo, reason: case insensitive filesystem */
    @InterfaceC1300am(28)
    public static class C0823OooO0Oo {
        public static String[] OooO0O0(DecimalFormatSymbols decimalFormatSymbols) {
            return decimalFormatSymbols.getDigitStrings();
        }

        public static PrecomputedText.Params OooO0OO(TextView textView) {
            return textView.getTextMetricsParams();
        }

        public static void OooO0Oo(TextView textView, int i) {
            textView.setFirstBaselineToTopHeight(i);
        }

        public static CharSequence OooO00o(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }
}
