package com.ninja.engine;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import java.util.List;

/* JADX INFO: renamed from: com.ninja.engine.o00OO00O, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
public class C2406o00OO00O {
    public static void OooO00o(@InterfaceC1485da AnimatorSet animatorSet, @InterfaceC1485da List<Animator> list) {
        int size = list.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            Animator animator = list.get(i);
            jMax = Math.max(jMax, animator.getStartDelay() + animator.getDuration());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        list.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(list);
    }
}
