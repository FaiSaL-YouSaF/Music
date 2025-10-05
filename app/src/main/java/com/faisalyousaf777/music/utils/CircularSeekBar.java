package com.faisalyousaf777.music.utils;


import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import com.faisalyousaf777.music.R;

public class CircularSeekBar extends View {

    private int progress = 0;
    private int max;

    // Attributes
    private int startAngle = 135;   // default arc start
    private int endAngle = 405;     // default arc sweep
    private int strokeWidth = 20;
    private int progressColor = Color.BLUE;
    private int backgroundColor = Color.GRAY;
    private int thumbRadius = 20;
    private int thumbColor = Color.RED;

    private Paint progressPaint;
    private Paint backgroundPaint;
    private Paint thumbPaint;

    private RectF circleBounds = new RectF();

    public CircularSeekBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray a = getContext().obtainStyledAttributes(attrs, R.styleable.CircularSeekBar);
            strokeWidth = a.getDimensionPixelSize(R.styleable.CircularSeekBar_seekbarWidth, strokeWidth);
            progressColor = a.getColor(R.styleable.CircularSeekBar_progressColor, progressColor);
            backgroundColor = a.getColor(R.styleable.CircularSeekBar_backgroundColor, backgroundColor);
            thumbRadius = a.getDimensionPixelSize(R.styleable.CircularSeekBar_thumbSize, thumbRadius);
            thumbColor = a.getColor(R.styleable.CircularSeekBar_thumbColor, thumbColor);
            startAngle = a.getInt(R.styleable.CircularSeekBar_startAngle, startAngle);
            endAngle = a.getInt(R.styleable.CircularSeekBar_endAngle, endAngle);
            max = a.getInt(R.styleable.CircularSeekBar_max, max);
            a.recycle();
        }

        progressPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        progressPaint.setStyle(Paint.Style.STROKE);
        progressPaint.setStrokeWidth(strokeWidth);
        progressPaint.setColor(progressColor);
        progressPaint.setStrokeCap(Paint.Cap.ROUND);

        backgroundPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        backgroundPaint.setStyle(Paint.Style.STROKE);
        backgroundPaint.setStrokeWidth(strokeWidth);
        backgroundPaint.setColor(backgroundColor);

        thumbPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        thumbPaint.setStyle(Paint.Style.FILL);
        thumbPaint.setColor(thumbColor);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float width = getWidth();
        float height = getHeight();
        float radius = Math.min(width, height) / 2f - strokeWidth;

        circleBounds.set(width / 2f - radius, height / 2f - radius,
                width / 2f + radius, height / 2f + radius);

        // draw background arc
        canvas.drawArc(circleBounds, startAngle, endAngle - startAngle, false, backgroundPaint);

        // draw progress arc
        float sweepAngle = (progress / (float) max) * (endAngle - startAngle);
        canvas.drawArc(circleBounds, startAngle, sweepAngle, false, progressPaint);

        // draw thumb
        double angle = Math.toRadians(startAngle + sweepAngle);
        float thumbX = (float) (width / 2f + radius * Math.cos(angle));
        float thumbY = (float) (height / 2f + radius * Math.sin(angle));
        canvas.drawCircle(thumbX, thumbY, thumbRadius, thumbPaint);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX() - getWidth() / 2f;
        float y = event.getY() - getHeight() / 2f;

        switch (event.getAction()) {
            case MotionEvent.ACTION_MOVE:
            case MotionEvent.ACTION_DOWN:
                double angle = Math.toDegrees(Math.atan2(y, x));
                angle = (angle < 0) ? (360 + angle) : angle;

                if (angle >= startAngle && angle <= endAngle) {
                    float sweep = (float) (angle - startAngle);
                    progress = Math.round((sweep / (endAngle - startAngle)) * max);
                    invalidate();
                    if (listener != null) listener.onProgressChanged(this, progress, true);
                }
                return true;
        }
        return super.onTouchEvent(event);
    }

    // --- Public API ---
    public void setProgress(int progress) {
        this.progress = Math.min(max, Math.max(0, progress));
        invalidate();
    }

    public int getProgress() {
        return progress;
    }

    public void setOnCircularSeekBarChangeListener(OnCircularSeekBarChangeListener l) {
        this.listener = l;
    }

    private OnCircularSeekBarChangeListener listener;

    public interface OnCircularSeekBarChangeListener {
        void onProgressChanged(CircularSeekBar seekBar, int progress, boolean fromUser);
    }

    public void setMax(int max) {
        this.max = Math.max(1, max);
        if (progress > this.max) {
            progress = this.max;
        }
        invalidate();
    }
}
