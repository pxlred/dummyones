package dev.chrisbanes.haze;

import android.content.Context;
import android.os.Trace;
import android.renderscript.RenderScript;
import android.view.Surface;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.node.HitTestResultKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.MultiParagraph$$ExternalSyntheticLambda0;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import coil3.size.SizeKt;
import coil3.util.LifecyclesKt;
import com.metrolist.music.db.DatabaseDao_Impl;
import com.metrolist.music.playback.MusicService;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class RenderScriptBlurEffect implements BlurEffect {
    public static boolean isEnabled = true;
    public final GraphicsLayer contentLayer;
    public StandaloneCoroutine currentJob;
    public final CanvasDrawScope drawScope = new CanvasDrawScope();
    public boolean drawSkipped;
    public final HazeEffectNode node;
    public final RenderScript renderScript;
    public RenderScriptContext renderScriptContext;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: dev.chrisbanes.haze.RenderScriptBlurEffect$updateSurface$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public float F$0;
        public int I$0;
        public int I$1;
        public int I$2;
        public int I$3;
        public int I$4;
        public GraphicsLayer L$0;
        public String L$2;
        public RenderScriptContext L$4;
        public String L$7;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RenderScriptBlurEffect.this.updateSurface(null, CropImageView.DEFAULT_ASPECT_RATIO, this);
        }
    }

    public RenderScriptBlurEffect(HazeEffectNode hazeEffectNode) {
        this.node = hazeEffectNode;
        this.renderScript = RenderScript.create((Context) HitTestResultKt.currentValueOf(hazeEffectNode, AndroidCompositionLocals_androidKt.LocalContext));
        this.contentLayer = ((GraphicsContext) HitTestResultKt.currentValueOf(hazeEffectNode, CompositionLocalsKt.LocalGraphicsContext)).createGraphicsLayer();
    }

    @Override // dev.chrisbanes.haze.BlurEffect
    public final void cleanup() {
        StandaloneCoroutine standaloneCoroutine = this.currentJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        ((GraphicsContext) HitTestResultKt.currentValueOf(this.node, CompositionLocalsKt.LocalGraphicsContext)).releaseGraphicsLayer(this.contentLayer);
        RenderScriptContext renderScriptContext = this.renderScriptContext;
        if (renderScriptContext != null) {
            renderScriptContext.isDestroyed = true;
            renderScriptContext.blurScript.destroy();
            renderScriptContext.inputAlloc.destroy();
            renderScriptContext.outputAlloc.destroy();
            renderScriptContext.rs.destroy();
        }
    }

    @Override // dev.chrisbanes.haze.BlurEffect
    public final void drawEffect(LayoutNodeDrawScope layoutNodeDrawScope) throws Throwable {
        LayoutNodeDrawScope layoutNodeDrawScope2;
        HazeEffectNode hazeEffectNode;
        StandaloneCoroutine standaloneCoroutine;
        RenderScriptBlurEffect renderScriptBlurEffect = this;
        StaticProvidableCompositionLocal staticProvidableCompositionLocal = AndroidCompositionLocals_androidKt.LocalContext;
        HazeEffectNode hazeEffectNode2 = renderScriptBlurEffect.node;
        Context context = (Context) HitTestResultKt.currentValueOf(hazeEffectNode2, staticProvidableCompositionLocal);
        long j = hazeEffectNode2.layerOffset;
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        float fM1544calculateInputScaleFactor3ABfNKs$default = HazeEffectNodeKt.m1544calculateInputScaleFactor3ABfNKs$default(hazeEffectNode2);
        ref$FloatRef.element = fM1544calculateInputScaleFactor3ABfNKs$default;
        Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        layoutNodeDrawScope.getDensity();
        float fMo81toPx0680j_4 = layoutNodeDrawScope.mo81toPx0680j_4(HazeEffectNodeKt.resolveBlurRadius(hazeEffectNode2)) * fM1544calculateInputScaleFactor3ABfNKs$default;
        ref$FloatRef2.element = fMo81toPx0680j_4;
        if (fMo81toPx0680j_4 > 25.0f) {
            ref$FloatRef.element = (25.0f / fMo81toPx0680j_4) * ref$FloatRef.element;
            ref$FloatRef2.element = 25.0f;
        }
        GraphicsLayer graphicsLayer = renderScriptBlurEffect.contentLayer;
        if (IntSize.m810equalsimpl0(graphicsLayer.size, 0L) || (standaloneCoroutine = renderScriptBlurEffect.currentJob) == null || !standaloneCoroutine.isActive()) {
            renderScriptBlurEffect.drawSkipped = false;
            GraphicsLayer graphicsLayerM1538createScaledContentLayerwZMzALA = CanvasKt.m1538createScaledContentLayerwZMzALA(layoutNodeDrawScope, hazeEffectNode2, ref$FloatRef.element, hazeEffectNode2.layerSize, j);
            layoutNodeDrawScope2 = layoutNodeDrawScope;
            if (graphicsLayerM1538createScaledContentLayerwZMzALA != null) {
                graphicsLayerM1538createScaledContentLayerwZMzALA.setClip(hazeEffectNode2.blurredEdgeTreatment != null);
                Continuation continuation = null;
                if (IntSize.m810equalsimpl0(graphicsLayer.size, 0L)) {
                    hazeEffectNode = hazeEffectNode2;
                    AwaitKt.runBlockingK(EmptyCoroutineContext.INSTANCE, new RenderScriptBlurEffect$drawEffect$2$1(renderScriptBlurEffect, graphicsLayerM1538createScaledContentLayerwZMzALA, ref$FloatRef2, continuation, (byte) 0));
                    renderScriptBlurEffect = this;
                } else {
                    hazeEffectNode = hazeEffectNode2;
                    CoroutineScope coroutineScope = hazeEffectNode.getCoroutineScope();
                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                    renderScriptBlurEffect = this;
                    renderScriptBlurEffect.currentJob = AwaitKt.launch$default(coroutineScope, MainDispatcherLoader.dispatcher.immediate, null, new RenderScriptBlurEffect$drawEffect$2$1(renderScriptBlurEffect, graphicsLayerM1538createScaledContentLayerwZMzALA, ref$FloatRef2, continuation, (byte) 1), 2);
                }
            } else {
                hazeEffectNode = hazeEffectNode2;
            }
        } else {
            renderScriptBlurEffect.drawSkipped = true;
            layoutNodeDrawScope2 = layoutNodeDrawScope;
            hazeEffectNode = hazeEffectNode2;
        }
        GraphicsContext graphicsContext = (GraphicsContext) HitTestResultKt.currentValueOf(hazeEffectNode, CompositionLocalsKt.LocalGraphicsContext);
        GraphicsLayer graphicsLayerCreateGraphicsLayer = graphicsContext.createGraphicsLayer();
        try {
            graphicsLayerCreateGraphicsLayer.getClass();
            graphicsLayerCreateGraphicsLayer.setAlpha(hazeEffectNode.alpha);
            Lazy lazy = HazeEffectNodeKt.renderEffectCache$delegate;
            graphicsLayerCreateGraphicsLayer.setClip(hazeEffectNode.blurredEdgeTreatment != null);
            layoutNodeDrawScope2.m651recordJVtK1S4(SizeKt.m875toIntSizeuvyYCjk(layoutNodeDrawScope2.canvasDrawScope.mo556getSizeNHjbRc()), graphicsLayerCreateGraphicsLayer, new MultiParagraph$$ExternalSyntheticLambda0(j, ref$FloatRef, renderScriptBlurEffect, context));
            LifecyclesKt.drawLayer(layoutNodeDrawScope2, graphicsLayerCreateGraphicsLayer);
        } finally {
            graphicsContext.releaseGraphicsLayer(graphicsLayerCreateGraphicsLayer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int] */
    /* JADX WARN: Type inference failed for: r7v4, types: [int] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [int] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object updateSurface(GraphicsLayer graphicsLayer, float f, ContinuationImpl continuationImpl) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r10;
        String str;
        RenderScriptContext renderScriptContext;
        float f2;
        int i;
        int i2;
        ?? r7;
        int i3;
        int i4;
        GraphicsLayer graphicsLayer2;
        Unit unit;
        String str2;
        GraphicsLayer graphicsLayer3 = graphicsLayer;
        if (continuationImpl instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass12 = (AnonymousClass1) continuationImpl;
            int i5 = anonymousClass12.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                anonymousClass12.label = i5 - Integer.MIN_VALUE;
                anonymousClass1 = anonymousClass12;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i6 = anonymousClass1.label;
        Unit unit2 = Unit.INSTANCE;
        HazeEffectNode hazeEffectNode = this.node;
        ?? r9 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    r9 = "Haze-RenderScriptBlurEffect-updateSurface";
                    DatabaseDao_Impl.AnonymousClass17.beginAsyncSection("Haze-RenderScriptBlurEffect-updateSurface");
                    try {
                        long j = graphicsLayer3.size;
                        RenderScriptContext renderScriptContext2 = this.renderScriptContext;
                        if (renderScriptContext2 == null || !IntSize.m810equalsimpl0(renderScriptContext2.size, j)) {
                            if (renderScriptContext2 != null) {
                                renderScriptContext2.isDestroyed = true;
                                renderScriptContext2.blurScript.destroy();
                                renderScriptContext2.inputAlloc.destroy();
                                renderScriptContext2.outputAlloc.destroy();
                                renderScriptContext2.rs.destroy();
                            }
                            RenderScript renderScript = this.renderScript;
                            renderScript.getClass();
                            renderScriptContext2 = new RenderScriptContext(renderScript, j);
                            this.renderScriptContext = renderScriptContext2;
                        }
                        str = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                        DatabaseDao_Impl.AnonymousClass17.beginAsyncSection("Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface");
                        try {
                            Surface surface = renderScriptContext2.inputAlloc.getSurface();
                            surface.getClass();
                            CanvasKt.drawGraphicsLayer(surface, graphicsLayer3, HitTestResultKt.requireLayoutNode(hazeEffectNode).density, this.drawScope);
                            anonymousClass1.L$0 = graphicsLayer3;
                            anonymousClass1.L$2 = "Haze-RenderScriptBlurEffect-updateSurface";
                            anonymousClass1.L$4 = renderScriptContext2;
                            anonymousClass1.L$7 = "Haze-RenderScriptBlurEffect-updateSurface-drawLayerToSurface";
                            anonymousClass1.F$0 = f;
                            anonymousClass1.I$0 = 0;
                            anonymousClass1.I$1 = 0;
                            anonymousClass1.I$2 = 0;
                            anonymousClass1.I$3 = 0;
                            anonymousClass1.I$4 = 0;
                            anonymousClass1.label = 1;
                            Object objReceive = renderScriptContext2.channel.receive(anonymousClass1);
                            if (objReceive != coroutineSingletons) {
                                objReceive = unit2;
                            }
                            if (objReceive != coroutineSingletons) {
                                renderScriptContext = renderScriptContext2;
                                f2 = f;
                                i = 0;
                                i2 = 0;
                                r7 = 0;
                                i3 = 0;
                                i4 = 0;
                                graphicsLayer2 = graphicsLayer3;
                                DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str);
                                if (hazeEffectNode.isAttached) {
                                }
                            }
                            return coroutineSingletons;
                        } catch (Throwable th) {
                            th = th;
                            DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r10 = 0;
                        DatabaseDao_Impl.AnonymousClass17.endAsyncSection(r10, r9);
                        throw th;
                    }
                }
                if (i6 == 1) {
                    int i7 = anonymousClass1.I$4;
                    i2 = anonymousClass1.I$3;
                    r7 = anonymousClass1.I$2;
                    i3 = anonymousClass1.I$1;
                    i4 = anonymousClass1.I$0;
                    f2 = anonymousClass1.F$0;
                    str = anonymousClass1.L$7;
                    renderScriptContext = anonymousClass1.L$4;
                    r9 = anonymousClass1.L$2;
                    GraphicsLayer graphicsLayer4 = anonymousClass1.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        i = i7;
                        graphicsLayer2 = graphicsLayer4;
                        DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str);
                        if (hazeEffectNode.isAttached) {
                            unit = unit2;
                        } else {
                            if (f2 > CropImageView.DEFAULT_ASPECT_RATIO) {
                                DatabaseDao_Impl.AnonymousClass17.beginAsyncSection("Haze-RenderScriptBlurEffect-updateSurface-applyBlur");
                                try {
                                    DefaultScheduler defaultScheduler = Dispatchers.Default;
                                    unit = unit2;
                                    MusicService.AnonymousClass13 anonymousClass13 = new MusicService.AnonymousClass13(renderScriptContext, f2, null);
                                    anonymousClass1.L$0 = null;
                                    anonymousClass1.L$2 = r9;
                                    anonymousClass1.L$4 = renderScriptContext;
                                    anonymousClass1.L$7 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                    anonymousClass1.F$0 = f2;
                                    anonymousClass1.I$0 = i4;
                                    anonymousClass1.I$1 = i3;
                                    anonymousClass1.I$2 = r7;
                                    anonymousClass1.I$3 = i2;
                                    anonymousClass1.I$4 = i;
                                    anonymousClass1.label = 2;
                                    if (AwaitKt.withContext(defaultScheduler, anonymousClass13, anonymousClass1) != coroutineSingletons) {
                                        str2 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                        graphicsLayer3 = r7;
                                        anonymousClass1 = r9;
                                        DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str2);
                                        Trace.beginSection(DatabaseDao_Impl.AnonymousClass17.truncatedTraceSectionLabel("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer"));
                                        this.contentLayer.m557recordmLhObY(HitTestResultKt.requireLayoutNode(hazeEffectNode).density, (LayoutDirection) HitTestResultKt.currentValueOf(hazeEffectNode, CompositionLocalsKt.LocalLayoutDirection), (r2.getWidth() << 32) | (r2.getHeight() & 4294967295L), new RenderScriptBlurEffect$updateSurface$2$4((byte) 22, renderScriptContext.outputBitmap));
                                        Trace.endSection();
                                        r7 = graphicsLayer3;
                                        r9 = anonymousClass1;
                                    }
                                    return coroutineSingletons;
                                } catch (Throwable th3) {
                                    th = th3;
                                    str2 = "Haze-RenderScriptBlurEffect-updateSurface-applyBlur";
                                    DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str2);
                                    throw th;
                                }
                            }
                            unit = unit2;
                            this.contentLayer.m557recordmLhObY(HitTestResultKt.requireLayoutNode(hazeEffectNode).density, (LayoutDirection) HitTestResultKt.currentValueOf(hazeEffectNode, CompositionLocalsKt.LocalLayoutDirection), graphicsLayer2.size, new RenderScriptBlurEffect$updateSurface$2$4((byte) 0, graphicsLayer2));
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str);
                        throw th;
                    }
                } else {
                    if (i6 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r1 = anonymousClass1.I$2;
                    str2 = anonymousClass1.L$7;
                    renderScriptContext = anonymousClass1.L$4;
                    ?? r3 = anonymousClass1.L$2;
                    try {
                        ResultKt.throwOnFailure(obj);
                        unit = unit2;
                        graphicsLayer3 = r1;
                        anonymousClass1 = r3;
                        DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str2);
                        Trace.beginSection(DatabaseDao_Impl.AnonymousClass17.truncatedTraceSectionLabel("Haze-RenderScriptBlurEffect-updateSurface-drawToContentLayer"));
                        try {
                            this.contentLayer.m557recordmLhObY(HitTestResultKt.requireLayoutNode(hazeEffectNode).density, (LayoutDirection) HitTestResultKt.currentValueOf(hazeEffectNode, CompositionLocalsKt.LocalLayoutDirection), (r2.getWidth() << 32) | (r2.getHeight() & 4294967295L), new RenderScriptBlurEffect$updateSurface$2$4((byte) 22, renderScriptContext.outputBitmap));
                            Trace.endSection();
                            r7 = graphicsLayer3;
                            r9 = anonymousClass1;
                        } catch (Throwable th5) {
                            Trace.endSection();
                            throw th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        DatabaseDao_Impl.AnonymousClass17.endAsyncSection(0, str2);
                        throw th;
                    }
                }
                DatabaseDao_Impl.AnonymousClass17.endAsyncSection(r7, r9);
                return unit;
            } catch (Throwable th7) {
                th = th7;
                r10 = graphicsLayer3;
                r9 = anonymousClass1;
            }
        } catch (Throwable th8) {
            th = th8;
            r10 = 1;
        }
    }
}
