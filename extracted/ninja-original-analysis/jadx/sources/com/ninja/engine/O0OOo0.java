package com.ninja.engine;

import android.widget.ListView;

/* JADX INFO: loaded from: classes.dex */
public class O0OOo0 extends AbstractViewOnTouchListenerC2616o0O00o {
    public final ListView OoooOoo;

    public O0OOo0(@InterfaceC1485da ListView listView) {
        super(listView);
        this.OoooOoo = listView;
    }

    @Override // com.ninja.engine.AbstractViewOnTouchListenerC2616o0O00o
    public boolean OooO00o(int i) {
        return false;
    }

    @Override // com.ninja.engine.AbstractViewOnTouchListenerC2616o0O00o
    public boolean OooO0O0(int i) {
        ListView listView = this.OoooOoo;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else {
            if (i >= 0) {
                return false;
            }
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ninja.engine.AbstractViewOnTouchListenerC2616o0O00o
    public void OooOO0o(int i, int i2) {
        this.OoooOoo.scrollListBy(i2);
    }
}
