package com.inhatc.android_graphic;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;

import androidx.annotation.NonNull;

public class imgAndroiView extends View {
    Drawable imgAndroi;
    int ix, iy;
    int imgWidth, imgHeight;

    public imgAndroiView(Context context, AttributeSet attrs) {
        super(context, attrs);
        imgAndroi = this.getResources().getDrawable(R.drawable.img_androi);
        imgWidth = imgAndroi.getIntrinsicWidth();
        imgHeight = imgAndroi.getIntrinsicHeight();
        ix = 0;
        iy = 0;
    }

    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        imgAndroi.setBounds(ix, iy, ix+imgWidth, iy+imgHeight);
        imgAndroi.draw(canvas);
        super.onDraw(canvas);
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        ix = (w-imgWidth)/2;
        iy = (h-imgHeight)/2;
        super.onSizeChanged(w, h, oldw, oldh);
    }

    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        switch (keyCode){
            case KeyEvent.KEYCODE_DPAD_LEFT:
                if (ix - 15 < 0)
                    break;
                ix -= 15;
                break;
            case KeyEvent.KEYCODE_DPAD_RIGHT:
                if (ix + 15 > getWidth()-imgWidth)
                    break;
                ix += 15;
                break;
            case KeyEvent.KEYCODE_DPAD_UP:
                if (iy - 15 < 0)
                    break;
                iy -= 15;
                break;
            case KeyEvent.KEYCODE_DPAD_DOWN:
                if (iy + 15 > getHeight()-imgHeight)
                    break;
                iy += 15;
                break;
        }
        this.invalidate();
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        ix = (int)event.getX();
        iy = (int)event.getY();
        this.invalidate();
        return super.onTouchEvent(event);
    }
}
