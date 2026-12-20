package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import com.ninja.engine.C3243oO00oOO0;
import com.ninja.engine.InterfaceC1485da;

/* JADX INFO: loaded from: classes.dex */
public class OooOO0 extends View {
    public int OooOOoo;
    public int OooOo0;
    public View OooOo00;

    public OooOO0(Context context) {
        super(context);
        this.OooOOoo = -1;
        this.OooOo00 = null;
        this.OooOo0 = 4;
        OooO00o(null);
    }

    public final void OooO00o(AttributeSet attributeSet) {
        super.setVisibility(this.OooOo0);
        this.OooOOoo = -1;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, OooOO0O.OooO0OO.o00Oo);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == OooOO0O.OooO0OO.o00OoO00) {
                    this.OooOOoo = typedArrayObtainStyledAttributes.getResourceId(index, this.OooOOoo);
                } else if (index == OooOO0O.OooO0OO.o00OoO0) {
                    this.OooOo0 = typedArrayObtainStyledAttributes.getInt(index, this.OooOo0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void OooO0O0(ConstraintLayout constraintLayout) {
        if (this.OooOo00 == null) {
            return;
        }
        ConstraintLayout.OooO0O0 oooO0O0 = (ConstraintLayout.OooO0O0) getLayoutParams();
        ConstraintLayout.OooO0O0 oooO0O1 = (ConstraintLayout.OooO0O0) this.OooOo00.getLayoutParams();
        oooO0O1.o0ooOOo.o000o0o0(0);
        C3243oO00oOO0.OooO0O0 oooO0O0Oooo00o = oooO0O0.o0ooOOo.Oooo00o();
        C3243oO00oOO0.OooO0O0 oooO0O2 = C3243oO00oOO0.OooO0O0.FIXED;
        if (oooO0O0Oooo00o != oooO0O2) {
            oooO0O0.o0ooOOo.o000o0o(oooO0O1.o0ooOOo.o00O0O());
        }
        if (oooO0O0.o0ooOOo.Ooooooo() != oooO0O2) {
            oooO0O0.o0ooOOo.o000O0O0(oooO0O1.o0ooOOo.OooOooO());
        }
        oooO0O1.o0ooOOo.o000o0o0(8);
    }

    public void OooO0OO(ConstraintLayout constraintLayout) {
        if (this.OooOOoo == -1 && !isInEditMode()) {
            setVisibility(this.OooOo0);
        }
        View viewFindViewById = constraintLayout.findViewById(this.OooOOoo);
        this.OooOo00 = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.OooO0O0) viewFindViewById.getLayoutParams()).Ooooooo = true;
            this.OooOo00.setVisibility(0);
            setVisibility(0);
        }
    }

    public View getContent() {
        return this.OooOo00;
    }

    public int getEmptyVisibility() {
        return this.OooOo0;
    }

    @Override // android.view.View
    public void onDraw(@InterfaceC1485da Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(223, 223, 223);
            Paint paint = new Paint();
            paint.setARGB(255, 210, 210, 210);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.OooOOoo == i) {
            return;
        }
        View view = this.OooOo00;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.OooO0O0) this.OooOo00.getLayoutParams()).Ooooooo = false;
            this.OooOo00 = null;
        }
        this.OooOOoo = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.OooOo0 = i;
    }

    public OooOO0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.OooOOoo = -1;
        this.OooOo00 = null;
        this.OooOo0 = 4;
        OooO00o(attributeSet);
    }

    public OooOO0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.OooOOoo = -1;
        this.OooOo00 = null;
        this.OooOo0 = 4;
        OooO00o(attributeSet);
    }

    public OooOO0(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.OooOOoo = -1;
        this.OooOo00 = null;
        this.OooOo0 = 4;
        OooO00o(attributeSet);
    }
}
