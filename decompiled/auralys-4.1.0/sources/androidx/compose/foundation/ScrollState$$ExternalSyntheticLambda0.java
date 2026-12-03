package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.activity.SystemBarStyle$Companion$$ExternalSyntheticLambda0;
import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitState;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.SharedMutableTransformState;
import androidx.compose.animation.VeilConfig;
import androidx.compose.animation.VeilModifierNode;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.TransitionInstance;
import androidx.compose.foundation.gestures.DraggableGestureConnection;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.lazy.LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1;
import androidx.compose.foundation.lazy.LazyListMeasureResult;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.grid.LazyGridCacheWindowPrefetchStrategy;
import androidx.compose.foundation.lazy.grid.LazyGridMeasureResult;
import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridState$prefetchScope$2$1;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory;
import androidx.compose.foundation.lazy.layout.LazyLayoutKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItem;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerWrapperFlingBehavior;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextFieldScrollerPosition;
import androidx.compose.foundation.text.contextmenu.builder.TextContextMenuBuilderScope;
import androidx.compose.foundation.text.contextmenu.modifier.AddTextContextMenuDataComponentsNode;
import androidx.compose.foundation.text.contextmenu.modifier.AddTextContextMenuDataComponentsWithContextNode;
import androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection;
import androidx.compose.foundation.text.selection.OffsetProvider;
import androidx.compose.foundation.text.selection.SelectionAdjustment$Companion;
import androidx.compose.foundation.text.selection.SelectionHandleAnchor;
import androidx.compose.foundation.text.selection.SelectionHandleInfo;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.material3.BottomSheetKt$$ExternalSyntheticLambda13;
import androidx.compose.material3.ButtonKt$$ExternalSyntheticLambda1;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.ImageBitmapConfig;
import androidx.compose.ui.graphics.Outline$Generic;
import androidx.compose.ui.graphics.Outline$Rectangle;
import androidx.compose.ui.graphics.Outline$Rounded;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.TraversableNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import androidx.compose.ui.text.input.EditCommand;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.AndroidPopup_androidKt$Popup$lambda$3$0$$inlined$onDispose$1;
import androidx.emoji2.text.EmojiProcessor;
import androidx.media3.session.MediaSessionImpl$1;
import coil3.size.SizeKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda1;
import com.yalantis.ucrop.view.CropImageView;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.math.MathKt;
import kotlin.uuid.UuidKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class ScrollState$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId;
    public final /* synthetic */ Object f$0;

    public /* synthetic */ ScrollState$$ExternalSyntheticLambda0(byte b, Object obj) {
        this.$r8$classId = b;
        this.f$0 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0208  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        FiniteAnimationSpec finiteAnimationSpec;
        FiniteAnimationSpec finiteAnimationSpec2;
        int i;
        BlendModeColorFilter blendModeColorFilter;
        boolean z;
        char c;
        char c2;
        LazyListMeasureResult lazyListMeasureResult;
        LazyListMeasureResult lazyListMeasureResult2;
        LazyGridMeasureResult lazyGridMeasureResult;
        LazyGridMeasureResult lazyGridMeasureResult2;
        LegacyTextFieldState legacyTextFieldState;
        byte b = this.$r8$classId;
        byte b2 = 5;
        float pageSizeWithSpacing$foundation = CropImageView.DEFAULT_ASPECT_RATIO;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (b) {
            case 0:
                ScrollState scrollState = (ScrollState) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = scrollState.value$delegate;
                float intValue = parcelableSnapshotMutableIntState.getIntValue() + fFloatValue + scrollState.accumulator;
                float fCoerceIn = UuidKt.coerceIn(intValue, CropImageView.DEFAULT_ASPECT_RATIO, scrollState._maxValueState.getIntValue());
                boolean z2 = intValue == fCoerceIn;
                float intValue2 = fCoerceIn - parcelableSnapshotMutableIntState.getIntValue();
                int iRound = Math.round(intValue2);
                parcelableSnapshotMutableIntState.setIntValue(parcelableSnapshotMutableIntState.getIntValue() + iRound);
                scrollState.accumulator = intValue2 - iRound;
                if (!z2) {
                    fFloatValue = intValue2;
                }
                return Float.valueOf(fFloatValue);
            case 1:
                long j = ((IntSize) obj).packedValue;
                int i2 = (int) (j >> 32);
                ((SystemBarStyle$Companion$$ExternalSyntheticLambda0) obj2).invoke(Integer.valueOf((int) (j & 4294967295L)));
                Integer num = 0;
                return new IntSize((i2 << 32) | (num.intValue() & 4294967295L));
            case 2:
                long j2 = ((IntSize) obj).packedValue;
                int i3 = (int) (j2 >> 32);
                ((SystemBarStyle$Companion$$ExternalSyntheticLambda0) obj2).invoke(Integer.valueOf((int) (j2 & 4294967295L)));
                Integer num2 = 0;
                return new IntSize((i3 << 32) | (num2.intValue() & 4294967295L));
            case 3:
                ((SystemBarStyle$Companion$$ExternalSyntheticLambda0) obj2).invoke(Integer.valueOf((int) (((IntSize) obj).packedValue >> 32)));
                Integer num3 = 0;
                return new IntSize((((int) (r1.packedValue & 4294967295L)) & 4294967295L) | (num3.intValue() << 32));
            case 4:
                ((SystemBarStyle$Companion$$ExternalSyntheticLambda0) obj2).invoke(Integer.valueOf((int) (((IntSize) obj).packedValue >> 32)));
                Integer num4 = 0;
                return new IntSize((((int) (r1.packedValue & 4294967295L)) & 4294967295L) | (num4.intValue() << 32));
            case 5:
                return new IntOffset(((SharedMutableTransformState) obj2).lastSlide);
            case 6:
                VeilModifierNode veilModifierNode = (VeilModifierNode) obj2;
                Transition.Segment segment = (Transition.Segment) obj;
                EnterExitState enterExitState = EnterExitState.PreEnter;
                EnterExitState enterExitState2 = EnterExitState.Visible;
                if (segment.isTransitioningTo(enterExitState, enterExitState2)) {
                    VeilConfig veilConfig = veilModifierNode.enter.config.veil;
                    return (veilConfig == null || (finiteAnimationSpec2 = veilConfig.animationSpec) == null) ? EnterExitTransitionKt.DefaultColorAnimationSpec : finiteAnimationSpec2;
                }
                if (!segment.isTransitioningTo(enterExitState2, EnterExitState.PostExit)) {
                    return EnterExitTransitionKt.DefaultColorAnimationSpec;
                }
                VeilConfig veilConfig2 = veilModifierNode.exit.config.veil;
                return (veilConfig2 == null || (finiteAnimationSpec = veilConfig2.animationSpec) == null) ? EnterExitTransitionKt.DefaultColorAnimationSpec : finiteAnimationSpec;
            case 7:
                return new AndroidPopup_androidKt$Popup$lambda$3$0$$inlined$onDispose$1((byte) 3, (Transition) obj2);
            case 8:
                return new AndroidPopup_androidKt$Popup$lambda$3$0$$inlined$onDispose$1((byte) 4, (TransitionInstance) obj2);
            case 9:
                BorderModifierNode borderModifierNode = (BorderModifierNode) obj2;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                if (cacheDrawScope.getDensity() * borderModifierNode.width < CropImageView.DEFAULT_ASPECT_RATIO || Size.m448getMinDimensionimpl(cacheDrawScope.cacheParams.mo398getSizeNHjbRc()) <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    return cacheDrawScope.onDrawWithContent(new BorderKt$$ExternalSyntheticLambda1(false ? 1 : 0));
                }
                final float fMin = Math.min(Dp.m796equalsimpl0(borderModifierNode.width, CropImageView.DEFAULT_ASPECT_RATIO) ? 1.0f : (float) Math.ceil(cacheDrawScope.getDensity() * borderModifierNode.width), (float) Math.ceil(Size.m448getMinDimensionimpl(cacheDrawScope.cacheParams.mo398getSizeNHjbRc()) / 2.0f));
                final float f = fMin / 2.0f;
                final long jFloatToRawIntBits = (Float.floatToRawIntBits(f) << 32) | (Float.floatToRawIntBits(f) & 4294967295L);
                final long jFloatToRawIntBits2 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo398getSizeNHjbRc() >> 32)) - fMin) << 32) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo398getSizeNHjbRc() & 4294967295L)) - fMin) & 4294967295L);
                float f2 = fMin * 2.0f;
                boolean z3 = f2 > Size.m448getMinDimensionimpl(cacheDrawScope.cacheParams.mo398getSizeNHjbRc());
                ColorKt colorKtMo56createOutlinePq9zytI = borderModifierNode.shape.mo56createOutlinePq9zytI(cacheDrawScope.cacheParams.mo398getSizeNHjbRc(), cacheDrawScope.cacheParams.getLayoutDirection(), cacheDrawScope);
                if (!(colorKtMo56createOutlinePq9zytI instanceof Outline$Generic)) {
                    if (!(colorKtMo56createOutlinePq9zytI instanceof Outline$Rounded)) {
                        boolean z4 = z3;
                        if (!(colorKtMo56createOutlinePq9zytI instanceof Outline$Rectangle)) {
                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                            return null;
                        }
                        Brush brush = borderModifierNode.brush;
                        if (z4) {
                            jFloatToRawIntBits = 0;
                        }
                        long j3 = jFloatToRawIntBits;
                        if (z4) {
                            jFloatToRawIntBits2 = cacheDrawScope.cacheParams.mo398getSizeNHjbRc();
                        }
                        return cacheDrawScope.onDrawWithContent(new BorderKt$$ExternalSyntheticLambda0(brush, j3, jFloatToRawIntBits2, z4 ? Fill.INSTANCE : new Stroke(fMin, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30)));
                    }
                    final Brush brush2 = borderModifierNode.brush;
                    RoundRect roundRect = ((Outline$Rounded) colorKtMo56createOutlinePq9zytI).roundRect;
                    if (MathKt.isSimple(roundRect)) {
                        final long j4 = roundRect.topLeftCornerRadius;
                        final Stroke stroke = new Stroke(fMin, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30);
                        final boolean z5 = z3;
                        return cacheDrawScope.onDrawWithContent(new Function1() { // from class: androidx.compose.foundation.BorderModifierNode$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) throws Throwable {
                                long j5;
                                LayoutNodeDrawScope layoutNodeDrawScope = (LayoutNodeDrawScope) obj3;
                                layoutNodeDrawScope.drawContent();
                                CanvasDrawScope canvasDrawScope = layoutNodeDrawScope.canvasDrawScope;
                                boolean z6 = z5;
                                Brush brush3 = brush2;
                                long j6 = j4;
                                if (z6) {
                                    DrawScope.m551drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush3, 0L, 0L, j6, CropImageView.DEFAULT_ASPECT_RATIO, null, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j6 >> 32));
                                    float f3 = f;
                                    if (fIntBitsToFloat < f3) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (canvasDrawScope.mo556getSizeNHjbRc() >> 32));
                                        float f4 = fMin;
                                        float f5 = fIntBitsToFloat2 - f4;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (canvasDrawScope.mo556getSizeNHjbRc() & 4294967295L)) - f4;
                                        EmojiProcessor emojiProcessor = canvasDrawScope.drawContext;
                                        long jM831getSizeNHjbRc = emojiProcessor.m831getSizeNHjbRc();
                                        emojiProcessor.getCanvas().save();
                                        try {
                                            ((DrawResult) emojiProcessor.mSpanFactory).m401clipRectN_I0leg(f4, f4, f5, fIntBitsToFloat3, 0);
                                            j5 = jM831getSizeNHjbRc;
                                            try {
                                                DrawScope.m551drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush3, 0L, 0L, j6, CropImageView.DEFAULT_ASPECT_RATIO, null, 246);
                                                IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j5);
                                            } catch (Throwable th) {
                                                th = th;
                                                IntIntPair$$ExternalSyntheticOutline0.m(emojiProcessor, j5);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j5 = jM831getSizeNHjbRc;
                                        }
                                    } else {
                                        DrawScope.m551drawRoundRectZuiqVtQ$default(layoutNodeDrawScope, brush3, jFloatToRawIntBits, jFloatToRawIntBits2, ImageKt.m50shrinkKibmq7A(j6, f3), CropImageView.DEFAULT_ASPECT_RATIO, stroke, 208);
                                    }
                                }
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    boolean z6 = z3;
                    BorderCache borderCache = borderModifierNode.borderCache;
                    if (borderCache == null) {
                        borderCache = new BorderCache();
                        borderModifierNode.borderCache = borderCache;
                    }
                    AndroidPath androidPathPath = borderCache.borderPath;
                    if (androidPathPath == null) {
                        androidPathPath = AndroidPath_androidKt.Path();
                        borderCache.borderPath = androidPathPath;
                    }
                    androidPathPath.reset();
                    AndroidPath.addRoundRect$default(androidPathPath, roundRect);
                    if (!z6) {
                        AndroidPath androidPathPath2 = AndroidPath_androidKt.Path();
                        AndroidPath.addRoundRect$default(androidPathPath2, new RoundRect(fMin, fMin, roundRect.getWidth() - fMin, roundRect.getHeight() - fMin, ImageKt.m50shrinkKibmq7A(roundRect.topLeftCornerRadius, fMin), ImageKt.m50shrinkKibmq7A(roundRect.topRightCornerRadius, fMin), ImageKt.m50shrinkKibmq7A(roundRect.bottomRightCornerRadius, fMin), ImageKt.m50shrinkKibmq7A(roundRect.bottomLeftCornerRadius, fMin)));
                        androidPathPath.m470opN5in7k0(androidPathPath, androidPathPath2, 0);
                    }
                    return cacheDrawScope.onDrawWithContent(new BackHandlerKt$$ExternalSyntheticLambda2(androidPathPath, brush2, (byte) 11));
                }
                Brush brush3 = borderModifierNode.brush;
                Outline$Generic outline$Generic = (Outline$Generic) colorKtMo56createOutlinePq9zytI;
                AndroidPath androidPath = outline$Generic.path;
                if (z3) {
                    return cacheDrawScope.onDrawWithContent(new BackHandlerKt$$ExternalSyntheticLambda2(outline$Generic, brush3, (byte) 12));
                }
                if (brush3 instanceof SolidColor) {
                    long j5 = ((SolidColor) brush3).value;
                    blendModeColorFilter = new BlendModeColorFilter(ColorKt.Color(Color.m485getRedimpl(j5), Color.m484getGreenimpl(j5), Color.m482getBlueimpl(j5), 1.0f, Color.m483getColorSpaceimpl(j5)), 5);
                    i = 1;
                } else {
                    i = 0;
                    blendModeColorFilter = null;
                }
                Rect bounds = androidPath.getBounds();
                float f3 = bounds.top;
                float f4 = bounds.left;
                BorderCache borderCache2 = borderModifierNode.borderCache;
                if (borderCache2 == null) {
                    borderCache2 = new BorderCache();
                    borderModifierNode.borderCache = borderCache2;
                }
                AndroidPath androidPathPath3 = borderCache2.borderPath;
                if (androidPathPath3 == null) {
                    androidPathPath3 = AndroidPath_androidKt.Path();
                    borderCache2.borderPath = androidPathPath3;
                }
                androidPathPath3.reset();
                AndroidPath.addRect$default(androidPathPath3, bounds);
                androidPathPath3.m470opN5in7k0(androidPathPath3, androidPath, 0);
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                AndroidPath androidPath2 = androidPathPath3;
                long jCeil = (((int) Math.ceil(bounds.right - f4)) << 32) | (((int) Math.ceil(bounds.bottom - f3)) & 4294967295L);
                BorderCache borderCache3 = borderModifierNode.borderCache;
                borderCache3.getClass();
                AndroidImageBitmap androidImageBitmapM488ImageBitmapx__hDU$default = borderCache3.imageBitmap;
                AndroidCanvas androidCanvasActualCanvas = borderCache3.canvas;
                ImageBitmapConfig imageBitmapConfig = androidImageBitmapM488ImageBitmapx__hDU$default != null ? new ImageBitmapConfig(androidImageBitmapM488ImageBitmapx__hDU$default.m459getConfig_sVssgQ()) : null;
                if (imageBitmapConfig != null && imageBitmapConfig.value == 0) {
                    z = true;
                } else {
                    ImageBitmapConfig imageBitmapConfig2 = androidImageBitmapM488ImageBitmapx__hDU$default != null ? new ImageBitmapConfig(androidImageBitmapM488ImageBitmapx__hDU$default.m459getConfig_sVssgQ()) : null;
                    if (imageBitmapConfig2 == null || i != imageBitmapConfig2.value) {
                        z = false;
                    }
                }
                if (androidImageBitmapM488ImageBitmapx__hDU$default == null || androidCanvasActualCanvas == null) {
                    c = ' ';
                    androidImageBitmapM488ImageBitmapx__hDU$default = ColorKt.m488ImageBitmapx__hDU$default((int) (jCeil >> (c == true ? 1L : 0L)), (int) (jCeil & 4294967295L), i, 24);
                    borderCache3.imageBitmap = androidImageBitmapM488ImageBitmapx__hDU$default;
                    androidCanvasActualCanvas = AndroidCanvas_androidKt.ActualCanvas(androidImageBitmapM488ImageBitmapx__hDU$default);
                    borderCache3.canvas = androidCanvasActualCanvas;
                    c2 = c;
                } else {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo398getSizeNHjbRc() >> 32));
                    Bitmap bitmap = androidImageBitmapM488ImageBitmapx__hDU$default.bitmap;
                    if (fIntBitsToFloat <= bitmap.getWidth()) {
                        c2 = ' ';
                        c = ' ';
                        c = ' ';
                        if (Float.intBitsToFloat((int) (cacheDrawScope.cacheParams.mo398getSizeNHjbRc() & 4294967295L)) > bitmap.getHeight() || !z) {
                        }
                    }
                    androidImageBitmapM488ImageBitmapx__hDU$default = ColorKt.m488ImageBitmapx__hDU$default((int) (jCeil >> (c == true ? 1L : 0L)), (int) (jCeil & 4294967295L), i, 24);
                    borderCache3.imageBitmap = androidImageBitmapM488ImageBitmapx__hDU$default;
                    androidCanvasActualCanvas = AndroidCanvas_androidKt.ActualCanvas(androidImageBitmapM488ImageBitmapx__hDU$default);
                    borderCache3.canvas = androidCanvasActualCanvas;
                    c2 = c;
                }
                CanvasDrawScope canvasDrawScope = borderCache3.canvasDrawScope;
                if (canvasDrawScope == null) {
                    canvasDrawScope = new CanvasDrawScope();
                    borderCache3.canvasDrawScope = canvasDrawScope;
                }
                EmojiProcessor emojiProcessor = canvasDrawScope.drawContext;
                CanvasDrawScope.DrawParams drawParams = canvasDrawScope.drawParams;
                long jM876toSizeozmzZPI = SizeKt.m876toSizeozmzZPI(jCeil);
                LayoutDirection layoutDirection = cacheDrawScope.cacheParams.getLayoutDirection();
                char c3 = c2;
                Density density = drawParams.density;
                LayoutDirection layoutDirection2 = drawParams.layoutDirection;
                CanvasDrawScope canvasDrawScope2 = canvasDrawScope;
                Canvas canvas = drawParams.canvas;
                long j6 = drawParams.size;
                drawParams.density = cacheDrawScope;
                drawParams.layoutDirection = layoutDirection;
                drawParams.canvas = androidCanvasActualCanvas;
                drawParams.size = jM876toSizeozmzZPI;
                androidCanvasActualCanvas.save();
                DrawScope.m550drawRectnJ9OG0$default(canvasDrawScope2, -72057594037927936L, 0L, jM876toSizeozmzZPI, CropImageView.DEFAULT_ASPECT_RATIO, 0, 58);
                float f5 = -f4;
                float f6 = -f3;
                ((DrawResult) emojiProcessor.mSpanFactory).translate(f5, f6);
                try {
                    DrawScope.m547drawPathGBMwjPU$default(canvasDrawScope2, outline$Generic.path, brush3, CropImageView.DEFAULT_ASPECT_RATIO, new Stroke(f2, CropImageView.DEFAULT_ASPECT_RATIO, 0, 0, 30), 52);
                    float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (canvasDrawScope2.mo556getSizeNHjbRc() >> (c3 == true ? 1L : 0L))) + 1.0f) / Float.intBitsToFloat((int) (canvasDrawScope2.mo556getSizeNHjbRc() >> (c3 == true ? 1L : 0L)));
                    float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (canvasDrawScope2.mo556getSizeNHjbRc() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (canvasDrawScope2.mo556getSizeNHjbRc() & 4294967295L));
                    long jMo555getCenterF1C5BW0 = canvasDrawScope2.mo555getCenterF1C5BW0();
                    AndroidImageBitmap androidImageBitmap = androidImageBitmapM488ImageBitmapx__hDU$default;
                    AndroidCanvas androidCanvas = androidCanvasActualCanvas;
                    long jM831getSizeNHjbRc = emojiProcessor.m831getSizeNHjbRc();
                    emojiProcessor.getCanvas().save();
                    try {
                        ((DrawResult) emojiProcessor.mSpanFactory).m403scale0AR0LA0(fIntBitsToFloat2, fIntBitsToFloat3, jMo555getCenterF1C5BW0);
                        DrawScope.m547drawPathGBMwjPU$default(canvasDrawScope2, androidPath2, brush3, CropImageView.DEFAULT_ASPECT_RATIO, null, 28);
                        ((DrawResult) emojiProcessor.mSpanFactory).translate(-f5, -f6);
                        androidCanvas.restore();
                        drawParams.density = density;
                        drawParams.layoutDirection = layoutDirection2;
                        drawParams.canvas = canvas;
                        drawParams.size = j6;
                        androidImageBitmap.bitmap.prepareToDraw();
                        ref$ObjectRef.element = androidImageBitmap;
                        return cacheDrawScope.onDrawWithContent(new MultiParagraph$$ExternalSyntheticLambda0(bounds, ref$ObjectRef, jCeil, blendModeColorFilter, (byte) 1));
                    } finally {
                        emojiProcessor.getCanvas().restore();
                        emojiProcessor.m832setSizeuvyYCjk(jM831getSizeNHjbRc);
                    }
                } catch (Throwable th) {
                    ((DrawResult) emojiProcessor.mSpanFactory).translate(-f5, -f6);
                    throw th;
                }
            case 10:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                ((MainActivity$$ExternalSyntheticLambda1) obj2).invoke(pointerInputChange, Float.valueOf(Float.intBitsToFloat((int) (PointerIconKt.positionChangeInternal(pointerInputChange, false) & 4294967295L))));
                pointerInputChange.consume();
                return unit;
            case 11:
                GestureConnection gestureConnection = (GestureConnection) obj;
                return Boolean.valueOf(gestureConnection instanceof DraggableGestureConnection ? ((Boolean) ((BottomSheetKt$$ExternalSyntheticLambda13) obj2).invoke(gestureConnection)).booleanValue() : true);
            case DictionaryEntry.PRONUNCIATION /* 12 */:
                MutableVector mutableVector = (MutableVector) obj2;
                Object[] objArr = mutableVector.content;
                int i4 = mutableVector.size;
                for (int i5 = 0; i5 < i4; i5++) {
                    ((MeasureResult) objArr[i5]).placeChildren();
                }
                return unit;
            case 13:
                LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1 = (LazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1) obj2;
                return lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.m161getAndMeasure0kLqBqw(((Integer) obj).intValue(), lazyListKt$rememberLazyListMeasurePolicy$1$1$measuredItemProvider$1.childConstraints);
            case 14:
                LazyListState lazyListState = (LazyListState) obj2;
                float f7 = -((Float) obj).floatValue();
                if ((f7 >= CropImageView.DEFAULT_ASPECT_RATIO || lazyListState.getCanScrollForward()) && (f7 <= CropImageView.DEFAULT_ASPECT_RATIO || lazyListState.getCanScrollBackward())) {
                    if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                        InlineClassHelperKt.throwIllegalStateException("entered drag with non-zero pending scroll");
                    }
                    lazyListState.executeRequestsInHighPriorityMode = true;
                    float f8 = lazyListState.scrollToBeConsumed + f7;
                    lazyListState.scrollToBeConsumed = f8;
                    if (Math.abs(f8) > 0.5f) {
                        float f9 = lazyListState.scrollToBeConsumed;
                        int iRound2 = Math.round(f9);
                        LazyListMeasureResult lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure = ((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).copyWithScrollDeltaWithoutRemeasure(iRound2, !lazyListState.hasLookaheadOccurred);
                        if (lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure == null || (lazyListMeasureResult2 = lazyListState.approachLayoutInfo) == null) {
                            lazyListMeasureResult = lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure;
                            if (lazyListMeasureResult != null) {
                                lazyListState.applyMeasureResult$foundation(lazyListMeasureResult, lazyListState.hasLookaheadOccurred, true);
                                LazyLayoutKt.m176invalidateScopeimpl(lazyListState.placementScopeInvalidator);
                                lazyListState.notifyPrefetchOnScroll(f9 - lazyListState.scrollToBeConsumed, lazyListMeasureResult);
                            } else {
                                LayoutNode layoutNode = lazyListState.remeasurement;
                                if (layoutNode != null) {
                                    layoutNode.forceRemeasure();
                                }
                                lazyListState.notifyPrefetchOnScroll(f9 - lazyListState.scrollToBeConsumed, lazyListState.getLayoutInfo());
                            }
                        } else {
                            LazyListMeasureResult lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure2 = lazyListMeasureResult2.copyWithScrollDeltaWithoutRemeasure(iRound2, true);
                            if (lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure2 != null) {
                                lazyListState.approachLayoutInfo = lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure2;
                                lazyListMeasureResult = lazyListMeasureResultCopyWithScrollDeltaWithoutRemeasure;
                                if (lazyListMeasureResult != null) {
                                }
                            } else {
                                lazyListMeasureResult = null;
                                if (lazyListMeasureResult != null) {
                                }
                            }
                        }
                    }
                    if (Math.abs(lazyListState.scrollToBeConsumed) > 0.5f) {
                        f7 -= lazyListState.scrollToBeConsumed;
                        lazyListState.scrollToBeConsumed = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    pageSizeWithSpacing$foundation = f7;
                }
                return Float.valueOf(-pageSizeWithSpacing$foundation);
            case 15:
                return Integer.valueOf(((LazyGridSpanLayoutProvider) obj2).getLineIndexOfItem(((Integer) obj).intValue()));
            case 16:
                LazyGridState lazyGridState = (LazyGridState) obj2;
                SynchronizedLazyImpl synchronizedLazyImpl = lazyGridState.prefetchScope$delegate;
                boolean z7 = lazyGridState.prefetchingEnabled;
                float f10 = -((Float) obj).floatValue();
                if ((f10 >= CropImageView.DEFAULT_ASPECT_RATIO || lazyGridState.getCanScrollForward()) && (f10 <= CropImageView.DEFAULT_ASPECT_RATIO || lazyGridState.getCanScrollBackward())) {
                    if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                        InlineClassHelperKt.throwIllegalStateException("entered drag with non-zero pending scroll");
                    }
                    float f11 = lazyGridState.scrollToBeConsumed + f10;
                    lazyGridState.scrollToBeConsumed = f11;
                    if (Math.abs(f11) > 0.5f) {
                        float f12 = lazyGridState.scrollToBeConsumed;
                        int iRoundToInt = MathKt.roundToInt(f12);
                        LazyGridMeasureResult lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure = ((LazyGridMeasureResult) lazyGridState.layoutInfoState.getValue()).copyWithScrollDeltaWithoutRemeasure(iRoundToInt, !lazyGridState.hasLookaheadOccurred);
                        if (lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure == null || (lazyGridMeasureResult2 = lazyGridState.approachLayoutInfo) == null) {
                            lazyGridMeasureResult = lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure;
                            if (lazyGridMeasureResult != null) {
                                lazyGridState.applyMeasureResult$foundation(lazyGridMeasureResult, lazyGridState.hasLookaheadOccurred, true);
                                LazyLayoutKt.m176invalidateScopeimpl(lazyGridState.placementScopeInvalidator);
                                float f13 = f12 - lazyGridState.scrollToBeConsumed;
                                LazyGridCacheWindowPrefetchStrategy prefetchStrategy = lazyGridState.getPrefetchStrategy();
                                if (prefetchStrategy != null && z7) {
                                    prefetchStrategy.onScroll((LazyGridState$prefetchScope$2$1) synchronizedLazyImpl.getValue(), f13, lazyGridMeasureResult);
                                }
                            } else {
                                LayoutNode layoutNode2 = lazyGridState.remeasurement;
                                if (layoutNode2 != null) {
                                    layoutNode2.forceRemeasure();
                                }
                                float f14 = f12 - lazyGridState.scrollToBeConsumed;
                                LazyGridMeasureResult layoutInfo = lazyGridState.getLayoutInfo();
                                LazyGridCacheWindowPrefetchStrategy prefetchStrategy2 = lazyGridState.getPrefetchStrategy();
                                if (prefetchStrategy2 != null && z7) {
                                    prefetchStrategy2.onScroll((LazyGridState$prefetchScope$2$1) synchronizedLazyImpl.getValue(), f14, layoutInfo);
                                }
                            }
                        } else {
                            LazyGridMeasureResult lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure2 = lazyGridMeasureResult2.copyWithScrollDeltaWithoutRemeasure(iRoundToInt, true);
                            if (lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure2 != null) {
                                lazyGridState.approachLayoutInfo = lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure2;
                                lazyGridMeasureResult = lazyGridMeasureResultCopyWithScrollDeltaWithoutRemeasure;
                                if (lazyGridMeasureResult != null) {
                                }
                            } else {
                                lazyGridMeasureResult = null;
                                if (lazyGridMeasureResult != null) {
                                }
                            }
                        }
                    }
                    if (Math.abs(lazyGridState.scrollToBeConsumed) > 0.5f) {
                        f10 -= lazyGridState.scrollToBeConsumed;
                        lazyGridState.scrollToBeConsumed = CropImageView.DEFAULT_ASPECT_RATIO;
                    }
                    pageSizeWithSpacing$foundation = f10;
                }
                return Float.valueOf(-pageSizeWithSpacing$foundation);
            case 17:
                return new AndroidPopup_androidKt$Popup$lambda$3$0$$inlined$onDispose$1(b2, (LazyLayoutItemContentFactory.CachedItemContent) obj2);
            case 18:
                return new AndroidPopup_androidKt$Popup$lambda$3$0$$inlined$onDispose$1((byte) 7, (LazyLayoutPinnableItem) obj2);
            case 19:
                SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) obj2;
                return Boolean.valueOf(saveableStateRegistry != null ? saveableStateRegistry.canBeSaved(obj) : true);
            case 20:
                float fFloatValue2 = ((Float) obj).floatValue();
                PagerState pagerState = ((PagerWrapperFlingBehavior) obj2).pagerState;
                if (pagerState.getPageSizeWithSpacing$foundation() != 0) {
                    pageSizeWithSpacing$foundation = fFloatValue2 / pagerState.getPageSizeWithSpacing$foundation();
                }
                pagerState.programmaticScrollTargetPage$delegate.setIntValue(pagerState.coerceInPageRange(pagerState.getCurrentPage() + MathKt.roundToInt(pageSizeWithSpacing$foundation)));
                return unit;
            case 21:
                ((SemanticsPropertyReceiver) obj).set(SelectionHandlesKt.SelectionHandleInfoKey, new SelectionHandleInfo(Handle.Cursor, ((OffsetProvider) obj2).mo194provideF1C5BW0(), SelectionHandleAnchor.Middle, true));
                return unit;
            case 22:
                TextFieldScrollerPosition textFieldScrollerPosition = (TextFieldScrollerPosition) obj2;
                float fFloatValue3 = ((Float) obj).floatValue();
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState = textFieldScrollerPosition.offset$delegate;
                float floatValue = parcelableSnapshotMutableFloatState.getFloatValue() + fFloatValue3;
                ParcelableSnapshotMutableFloatState parcelableSnapshotMutableFloatState2 = textFieldScrollerPosition.maximum$delegate;
                if (floatValue > parcelableSnapshotMutableFloatState2.getFloatValue()) {
                    fFloatValue3 = parcelableSnapshotMutableFloatState2.getFloatValue() - parcelableSnapshotMutableFloatState.getFloatValue();
                } else if (floatValue < CropImageView.DEFAULT_ASPECT_RATIO) {
                    fFloatValue3 = -parcelableSnapshotMutableFloatState.getFloatValue();
                }
                parcelableSnapshotMutableFloatState.setFloatValue(parcelableSnapshotMutableFloatState.getFloatValue() + fFloatValue3);
                return Float.valueOf(fFloatValue3);
            case 23:
                Drawable drawable = (Drawable) obj2;
                DrawScope drawScope = (DrawScope) obj;
                Canvas canvas2 = drawScope.getDrawContext().getCanvas();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() >> 32)), (int) Float.intBitsToFloat((int) (drawScope.mo556getSizeNHjbRc() & 4294967295L)));
                drawable.draw(AndroidCanvas_androidKt.getNativeCanvas(canvas2));
                return unit;
            case 24:
                AddTextContextMenuDataComponentsWithContextNode addTextContextMenuDataComponentsWithContextNode = (AddTextContextMenuDataComponentsWithContextNode) obj2;
                TextContextMenuBuilderScope textContextMenuBuilderScope = (TextContextMenuBuilderScope) obj;
                ButtonKt$$ExternalSyntheticLambda1 buttonKt$$ExternalSyntheticLambda1 = addTextContextMenuDataComponentsWithContextNode.builder;
                Context context = (Context) addTextContextMenuDataComponentsWithContextNode.context$delegate.getValue();
                if (context == null) {
                    context = (Context) HitTestResultKt.currentValueOf(addTextContextMenuDataComponentsWithContextNode, AndroidCompositionLocals_androidKt.LocalContext);
                }
                buttonKt$$ExternalSyntheticLambda1.invoke(textContextMenuBuilderScope, context);
                return unit;
            case 25:
                ((Function1) obj).invoke((TextContextMenuBuilderScope) obj2);
                return unit;
            case 26:
                ScrollState$$ExternalSyntheticLambda0 scrollState$$ExternalSyntheticLambda0 = (ScrollState$$ExternalSyntheticLambda0) obj2;
                TraversableNode traversableNode = (TraversableNode) obj;
                if (traversableNode instanceof AddTextContextMenuDataComponentsNode) {
                    scrollState$$ExternalSyntheticLambda0.invoke(((AddTextContextMenuDataComponentsNode) traversableNode).builder);
                    return Boolean.TRUE;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 27:
                return new AndroidPopup_androidKt$Popup$lambda$3$0$$inlined$onDispose$1((byte) 10, (BasicTextContextMenuProvider) obj2);
            case 28:
                ((RecordingInputConnection) obj2).addEditCommandWithBatch((EditCommand) obj);
                return unit;
            default:
                MediaSessionImpl$1 mediaSessionImpl$1 = (MediaSessionImpl$1) obj2;
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                long j7 = pointerInputChange2.position;
                TextFieldSelectionManager textFieldSelectionManager = (TextFieldSelectionManager) mediaSessionImpl$1.this$0;
                if (!textFieldSelectionManager.getEnabled() || textFieldSelectionManager.getValue$foundation().annotatedString.text.length() == 0 || (legacyTextFieldState = textFieldSelectionManager.state) == null || legacyTextFieldState.getLayoutResult() == null) {
                    z = false;
                } else {
                    mediaSessionImpl$1.updateMouseSelection(textFieldSelectionManager.getValue$foundation(), j7, false, SelectionAdjustment$Companion.None);
                }
                if (z) {
                    pointerInputChange2.consume();
                }
                return unit;
        }
    }

    public /* synthetic */ ScrollState$$ExternalSyntheticLambda0(Object obj, Object obj2, byte b) {
        this.$r8$classId = b;
        this.f$0 = obj;
    }
}
