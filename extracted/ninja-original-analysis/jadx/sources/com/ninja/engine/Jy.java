package com.ninja.engine;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class Jy extends VA {
    public static final String o0ooOO0 = "android:textscale:scale";

    public class OooO00o implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ TextView OooO00o;

        public OooO00o(TextView textView) {
            this.OooO00o = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@InterfaceC1485da ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.OooO00o.setScaleX(fFloatValue);
            this.OooO00o.setScaleY(fFloatValue);
        }
    }

    private void o0000O0(@InterfaceC1485da DB db) {
        View view = db.OooO0O0;
        if (view instanceof TextView) {
            db.OooO00o.put(o0ooOO0, Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // com.ninja.engine.VA
    public void OooOo00(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    public void OooOo0o(@InterfaceC1485da DB db) {
        o0000O0(db);
    }

    @Override // com.ninja.engine.VA
    public Animator OooOoo0(@InterfaceC1485da ViewGroup viewGroup, @InterfaceC0711Ka DB db, @InterfaceC0711Ka DB db2) {
        if (db == null || db2 == null || !(db.OooO0O0 instanceof TextView)) {
            return null;
        }
        View view = db2.OooO0O0;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map<String, Object> map = db.OooO00o;
        Map<String, Object> map2 = db2.OooO00o;
        float fFloatValue = map.get(o0ooOO0) != null ? ((Float) map.get(o0ooOO0)).floatValue() : 1.0f;
        float fFloatValue2 = map2.get(o0ooOO0) != null ? ((Float) map2.get(o0ooOO0)).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new OooO00o(textView));
        return valueAnimatorOfFloat;
    }
}
