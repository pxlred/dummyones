package androidx.compose.ui.graphics.layer;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.view.View;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContextKt;
import androidx.compose.ui.graphics.layer.GraphicsLayerImpl;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupLayout;
import androidx.emoji2.text.EmojiProcessor;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ViewLayer extends View {
    public static final PopupLayout.AnonymousClass2 LayerOutlineProvider = new PopupLayout.AnonymousClass2((byte) 2);
    public boolean canUseCompositingLayer;
    public final CanvasDrawScope canvasDrawScope;
    public final CanvasHolder canvasHolder;
    public Density density;
    public Function1 drawBlock;
    public boolean isInvalidated;
    public Outline layerOutline;
    public LayoutDirection layoutDirection;
    public float outsetLeft;
    public float outsetTop;
    public final DrawChildContainer ownerView;
    public GraphicsLayer parentLayer;

    public ViewLayer(DrawChildContainer drawChildContainer, CanvasHolder canvasHolder, CanvasDrawScope canvasDrawScope) {
        super(drawChildContainer.getContext());
        this.ownerView = drawChildContainer;
        this.canvasHolder = canvasHolder;
        this.canvasDrawScope = canvasDrawScope;
        setOutlineProvider(LayerOutlineProvider);
        this.canUseCompositingLayer = true;
        this.density = DrawContextKt.DefaultDensity;
        this.layoutDirection = LayoutDirection.Ltr;
        this.drawBlock = GraphicsLayerImpl.Companion.DefaultDrawBlock;
        setWillNotDraw(false);
        setClipBounds(null);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        AndroidCanvas androidCanvas;
        EmojiProcessor emojiProcessor;
        Density density;
        LayoutDirection layoutDirection;
        androidx.compose.ui.graphics.Canvas canvas2;
        long jM831getSizeNHjbRc;
        GraphicsLayer graphicsLayer;
        float f = this.outsetLeft;
        CanvasDrawScope canvasDrawScope = this.canvasDrawScope;
        CanvasHolder canvasHolder = this.canvasHolder;
        if (f > CropImageView.DEFAULT_ASPECT_RATIO || this.outsetTop > CropImageView.DEFAULT_ASPECT_RATIO) {
            int iSave = canvas.save();
            canvas.translate(this.outsetLeft, this.outsetTop);
            androidCanvas = canvasHolder.androidCanvas;
            Canvas canvas3 = androidCanvas.internalCanvas;
            androidCanvas.internalCanvas = canvas;
            Density density2 = this.density;
            LayoutDirection layoutDirection2 = this.layoutDirection;
            float width = getWidth();
            float height = getHeight();
            long jFloatToRawIntBits = (4294967295L & Float.floatToRawIntBits(height)) | (Float.floatToRawIntBits(width) << 32);
            GraphicsLayer graphicsLayer2 = this.parentLayer;
            Function1 function1 = this.drawBlock;
            EmojiProcessor emojiProcessor2 = canvasDrawScope.drawContext;
            emojiProcessor = canvasDrawScope.drawContext;
            density = emojiProcessor2.getDensity();
            layoutDirection = emojiProcessor.getLayoutDirection();
            canvas2 = emojiProcessor.getCanvas();
            jM831getSizeNHjbRc = emojiProcessor.m831getSizeNHjbRc();
            graphicsLayer = (GraphicsLayer) emojiProcessor.mMetadataRepo;
            emojiProcessor.setDensity(density2);
            emojiProcessor.setLayoutDirection(layoutDirection2);
            emojiProcessor.setCanvas(androidCanvas);
            emojiProcessor.m832setSizeuvyYCjk(jFloatToRawIntBits);
            emojiProcessor.mMetadataRepo = graphicsLayer2;
            androidCanvas.save();
            try {
                function1.invoke(canvasDrawScope);
                androidCanvas.restore();
                emojiProcessor.setDensity(density);
                emojiProcessor.setLayoutDirection(layoutDirection);
                emojiProcessor.setCanvas(canvas2);
                emojiProcessor.m832setSizeuvyYCjk(jM831getSizeNHjbRc);
                emojiProcessor.mMetadataRepo = graphicsLayer;
                canvasHolder.androidCanvas.internalCanvas = canvas3;
                canvas.restoreToCount(iSave);
            } finally {
            }
        } else {
            androidCanvas = canvasHolder.androidCanvas;
            Canvas canvas4 = androidCanvas.internalCanvas;
            androidCanvas.internalCanvas = canvas;
            Density density3 = this.density;
            LayoutDirection layoutDirection3 = this.layoutDirection;
            float width2 = getWidth();
            float height2 = getHeight();
            long jFloatToRawIntBits2 = (4294967295L & Float.floatToRawIntBits(height2)) | (Float.floatToRawIntBits(width2) << 32);
            GraphicsLayer graphicsLayer3 = this.parentLayer;
            Function1 function12 = this.drawBlock;
            EmojiProcessor emojiProcessor3 = canvasDrawScope.drawContext;
            emojiProcessor = canvasDrawScope.drawContext;
            density = emojiProcessor3.getDensity();
            layoutDirection = emojiProcessor.getLayoutDirection();
            canvas2 = emojiProcessor.getCanvas();
            jM831getSizeNHjbRc = emojiProcessor.m831getSizeNHjbRc();
            graphicsLayer = (GraphicsLayer) emojiProcessor.mMetadataRepo;
            emojiProcessor.setDensity(density3);
            emojiProcessor.setLayoutDirection(layoutDirection3);
            emojiProcessor.setCanvas(androidCanvas);
            emojiProcessor.m832setSizeuvyYCjk(jFloatToRawIntBits2);
            emojiProcessor.mMetadataRepo = graphicsLayer3;
            androidCanvas.save();
            try {
                function12.invoke(canvasDrawScope);
                androidCanvas.restore();
                emojiProcessor.setDensity(density);
                emojiProcessor.setLayoutDirection(layoutDirection);
                emojiProcessor.setCanvas(canvas2);
                emojiProcessor.m832setSizeuvyYCjk(jM831getSizeNHjbRc);
                emojiProcessor.mMetadataRepo = graphicsLayer;
                canvasHolder.androidCanvas.internalCanvas = canvas4;
            } finally {
            }
        }
        this.isInvalidated = false;
    }

    public final boolean getCanUseCompositingLayer$ui_graphics() {
        return this.canUseCompositingLayer;
    }

    public final CanvasHolder getCanvasHolder() {
        return this.canvasHolder;
    }

    public final View getOwnerView() {
        return this.ownerView;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.canUseCompositingLayer;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.isInvalidated) {
            return;
        }
        this.isInvalidated = true;
        super.invalidate();
    }

    public final void setCanUseCompositingLayer$ui_graphics(boolean z) {
        if (this.canUseCompositingLayer != z) {
            this.canUseCompositingLayer = z;
            invalidate();
        }
    }

    public final void setInvalidated(boolean z) {
        this.isInvalidated = z;
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
