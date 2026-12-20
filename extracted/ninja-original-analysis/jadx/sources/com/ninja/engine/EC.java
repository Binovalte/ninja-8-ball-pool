package com.ninja.engine;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP})
@InterfaceC1300am(19)
public final class EC extends AbstractC3745oOOooO0O {

    @InterfaceC0711Ka
    public static Paint OooO0oO;

    @InterfaceC0711Ka
    public TextPaint OooO0o;

    public EC(@InterfaceC1485da DC dc) {
        super(dc);
    }

    @InterfaceC1485da
    public static Paint OooO0oo() {
        if (OooO0oO == null) {
            TextPaint textPaint = new TextPaint();
            OooO0oO = textPaint;
            textPaint.setColor(androidx.emoji2.text.OooO0OO.OooO0OO().OooO0oO());
            OooO0oO.setStyle(Paint.Style.FILL);
        }
        return OooO0oO;
    }

    @InterfaceC0711Ka
    public final TextPaint OooO0o(@InterfaceC0711Ka CharSequence charSequence, int i, int i2, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i, i2, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.OooO0o;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.OooO0o = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    public void OooO0oO(Canvas canvas, TextPaint textPaint, float f, float f2, float f3, float f4) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f, f3, f2, f4, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@InterfaceC1485da Canvas canvas, @SuppressLint({"UnknownNullness"}) CharSequence charSequence, @InterfaceC4663ooOoOooO(from = 0) int i, @InterfaceC4663ooOoOooO(from = 0) int i2, float f, int i3, int i4, int i5, @InterfaceC1485da Paint paint) {
        Paint paint2 = paint;
        TextPaint textPaintOooO0o = OooO0o(charSequence, i, i2, paint2);
        if (textPaintOooO0o != null && textPaintOooO0o.bgColor != 0) {
            OooO0oO(canvas, textPaintOooO0o, f, f + OooO0o0(), i3, i5);
        }
        if (androidx.emoji2.text.OooO0OO.OooO0OO().OooOOo()) {
            canvas.drawRect(f, i3, f + OooO0o0(), i5, OooO0oo());
        }
        DC dcOooO0Oo = OooO0Oo();
        float f2 = i4;
        if (textPaintOooO0o != null) {
            paint2 = textPaintOooO0o;
        }
        dcOooO0Oo.OooO00o(canvas, f, f2, paint2);
    }
}
