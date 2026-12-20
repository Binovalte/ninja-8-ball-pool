package com.ninja.engine;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.oA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY})
public class C3139oA {
    public static final Comparator<View> OooO00o = new OooO00o();

    /* JADX INFO: renamed from: com.ninja.engine.oA$OooO00o */
    public class OooO00o implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: OooO00o, reason: merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            return view.getTop() - view2.getTop();
        }
    }

    @InterfaceC0711Ka
    public static TextView OooO(@InterfaceC1485da Toolbar toolbar) {
        List<TextView> listOooO0oo = OooO0oo(toolbar, toolbar.getTitle());
        if (listOooO0oo.isEmpty()) {
            return null;
        }
        return (TextView) Collections.min(listOooO0oo, OooO00o);
    }

    @InterfaceC0711Ka
    public static ActionMenuItemView OooO00o(@InterfaceC1485da Toolbar toolbar, @InterfaceC4558ooOOOoO int i) {
        ActionMenuView actionMenuViewOooO0O0 = OooO0O0(toolbar);
        if (actionMenuViewOooO0O0 == null) {
            return null;
        }
        for (int i2 = 0; i2 < actionMenuViewOooO0O0.getChildCount(); i2++) {
            View childAt = actionMenuViewOooO0O0.getChildAt(i2);
            if (childAt instanceof ActionMenuItemView) {
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) childAt;
                if (actionMenuItemView.getItemData().getItemId() == i) {
                    return actionMenuItemView;
                }
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static ActionMenuView OooO0O0(@InterfaceC1485da Toolbar toolbar) {
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static ImageView OooO0OO(@InterfaceC1485da Toolbar toolbar, @InterfaceC0711Ka Drawable drawable) {
        ImageView imageView;
        Drawable drawable2;
        if (drawable == null) {
            return null;
        }
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if ((childAt instanceof ImageView) && (drawable2 = (imageView = (ImageView) childAt).getDrawable()) != null && drawable2.getConstantState() != null && drawable2.getConstantState().equals(drawable.getConstantState())) {
                return imageView;
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static ImageView OooO0Oo(@InterfaceC1485da Toolbar toolbar) {
        return OooO0OO(toolbar, toolbar.getLogo());
    }

    @InterfaceC0711Ka
    public static View OooO0o(@InterfaceC1485da Toolbar toolbar) {
        ActionMenuView actionMenuViewOooO0O0 = OooO0O0(toolbar);
        if (actionMenuViewOooO0O0 == null || actionMenuViewOooO0O0.getChildCount() <= 1) {
            return null;
        }
        return actionMenuViewOooO0O0.getChildAt(0);
    }

    @InterfaceC0711Ka
    public static ImageButton OooO0o0(@InterfaceC1485da Toolbar toolbar) {
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon == null) {
            return null;
        }
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof ImageButton) {
                ImageButton imageButton = (ImageButton) childAt;
                if (imageButton.getDrawable() == navigationIcon) {
                    return imageButton;
                }
            }
        }
        return null;
    }

    @InterfaceC0711Ka
    public static TextView OooO0oO(@InterfaceC1485da Toolbar toolbar) {
        List<TextView> listOooO0oo = OooO0oo(toolbar, toolbar.getSubtitle());
        if (listOooO0oo.isEmpty()) {
            return null;
        }
        return (TextView) Collections.max(listOooO0oo, OooO00o);
    }

    public static List<TextView> OooO0oo(@InterfaceC1485da Toolbar toolbar, CharSequence charSequence) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < toolbar.getChildCount(); i++) {
            View childAt = toolbar.getChildAt(i);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (TextUtils.equals(textView.getText(), charSequence)) {
                    arrayList.add(textView);
                }
            }
        }
        return arrayList;
    }
}
