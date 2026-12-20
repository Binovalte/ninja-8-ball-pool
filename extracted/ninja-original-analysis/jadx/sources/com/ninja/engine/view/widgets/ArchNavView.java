package com.ninja.engine.view.widgets;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class ArchNavView extends View {
    private float density;
    private float endTopDp;
    private final Paint fillPaint;
    private final Path fillPath;
    private float peakDp;
    private final Paint strokePaint;
    private final Path topPath;

    public ArchNavView(Context context) {
        super(context);
        this.fillPaint = new Paint(1);
        this.strokePaint = new Paint(1);
        this.fillPath = new Path();
        this.topPath = new Path();
        this.endTopDp = 28.0f;
        this.peakDp = 10.0f;
        init();
    }

    private void buildPaths(int i, int i2) {
        float fDp = dp(this.endTopDp);
        float f = i;
        float f2 = f / 2.0f;
        float fDp2 = (dp(this.peakDp) * 2.0f) - fDp;
        this.topPath.reset();
        this.topPath.moveTo(0.0f, fDp);
        this.topPath.quadTo(f2, fDp2, f, fDp);
        this.fillPath.reset();
        this.fillPath.moveTo(0.0f, fDp);
        this.fillPath.quadTo(f2, fDp2, f, fDp);
        float f3 = i2;
        this.fillPath.lineTo(f, f3);
        this.fillPath.lineTo(0.0f, f3);
        this.fillPath.close();
    }

    private float dp(float f) {
        return f * this.density;
    }

    private void init() {
        this.density = getResources().getDisplayMetrics().density;
        this.fillPaint.setStyle(Paint.Style.FILL);
        this.strokePaint.setStyle(Paint.Style.STROKE);
        this.strokePaint.setStrokeCap(Paint.Cap.ROUND);
        this.strokePaint.setColor(654311423);
        this.strokePaint.setStrokeWidth(Math.max(1.0f, this.density));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawPath(this.fillPath, this.fillPaint);
        canvas.drawPath(this.topPath, this.strokePaint);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        buildPaths(i, i2);
        this.fillPaint.setShader(new LinearGradient(0.0f, dp(this.peakDp), 0.0f, i2, -619242434, -267447760, Shader.TileMode.CLAMP));
    }

    public void setArch(float f, float f2) {
        this.endTopDp = f;
        this.peakDp = f2;
        if (getWidth() > 0) {
            buildPaths(getWidth(), getHeight());
            invalidate();
        }
    }

    public ArchNavView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fillPaint = new Paint(1);
        this.strokePaint = new Paint(1);
        this.fillPath = new Path();
        this.topPath = new Path();
        this.endTopDp = 28.0f;
        this.peakDp = 10.0f;
        init();
    }

    public ArchNavView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.fillPaint = new Paint(1);
        this.strokePaint = new Paint(1);
        this.fillPath = new Path();
        this.topPath = new Path();
        this.endTopDp = 28.0f;
        this.peakDp = 10.0f;
        init();
    }
}
