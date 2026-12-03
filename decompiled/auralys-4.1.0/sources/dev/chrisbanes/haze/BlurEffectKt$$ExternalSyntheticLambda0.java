package dev.chrisbanes.haze;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.collection.internal.Lock;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.draw.DrawResult;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.emoji2.text.EmojiProcessor;
import coil3.util.LifecyclesKt;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class BlurEffectKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ byte $r8$classId = 1;
    public final /* synthetic */ Object f$0;
    public final /* synthetic */ float f$1;
    public final /* synthetic */ long f$2;

    public /* synthetic */ BlurEffectKt$$ExternalSyntheticLambda0(long j, Animatable animatable, float f) {
        this.f$2 = j;
        this.f$0 = animatable;
        this.f$1 = f;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b6 A[Catch: all -> 0x02b2, TRY_LEAVE, TryCatch #0 {all -> 0x02b2, blocks: (B:111:0x0295, B:113:0x029b, B:118:0x02a4, B:120:0x02ab, B:126:0x02b6), top: B:153:0x0295, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02f4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bc A[Catch: all -> 0x01b8, TRY_LEAVE, TryCatch #2 {all -> 0x01b8, blocks: (B:47:0x0198, B:49:0x019e, B:54:0x01a7, B:56:0x01b0, B:62:0x01bc), top: B:157:0x0198, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f9 A[Catch: all -> 0x014b, TryCatch #4 {all -> 0x014b, blocks: (B:24:0x0128, B:25:0x012e, B:27:0x0134, B:29:0x013e, B:31:0x0144, B:36:0x0151, B:42:0x0168, B:44:0x0177, B:46:0x017f, B:63:0x01bf, B:64:0x01cd, B:65:0x01da, B:66:0x01db, B:68:0x01e1, B:73:0x01ea, B:75:0x01f1, B:79:0x01f9, B:82:0x0203, B:83:0x0206, B:84:0x0207, B:85:0x020c, B:37:0x0155, B:47:0x0198, B:49:0x019e, B:54:0x01a7, B:56:0x01b0, B:62:0x01bc), top: B:161:0x0128, outer: #5, inners: #1, #2 }] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        long j;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        float f = this.f$1;
        Object obj2 = this.f$0;
        switch (b) {
            case 0:
                HazeEffectNode hazeEffectNode = (HazeEffectNode) obj2;
                long j2 = this.f$2;
                DrawScope drawScope = (DrawScope) obj;
                drawScope.getClass();
                Lazy lazy = HazeEffectNodeKt.renderEffectCache$delegate;
                long j3 = hazeEffectNode.backgroundColor;
                if (j3 == 16) {
                    j3 = hazeEffectNode.style.backgroundColor;
                }
                if (j3 == 16) {
                    j3 = hazeEffectNode.compositionLocalStyle.backgroundColor;
                }
                if (j3 != 16) {
                    DrawScope.m550drawRectnJ9OG0$default(drawScope, j3, 0L, 0L, CropImageView.DEFAULT_ASPECT_RATIO, 0, 126);
                }
                EmojiProcessor drawContext = drawScope.getDrawContext();
                long jM831getSizeNHjbRc = drawContext.m831getSizeNHjbRc();
                drawContext.getCanvas().save();
                try {
                    long j4 = 0;
                    ((DrawResult) drawContext.mSpanFactory).m403scale0AR0LA0(f, f, 0L);
                    Object[] objArr = 32;
                    long jM438minusMKHz9U = Offset.m438minusMKHz9U(j2, hazeEffectNode.positionOnScreen);
                    if (((((jM438minusMKHz9U & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || Offset.m434equalsimpl0(jM438minusMKHz9U, 0L)) {
                        for (HazeArea hazeArea : hazeEffectNode.areas) {
                            if (hazeArea.contentDrawing) {
                                throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                            }
                            Snapshot currentThreadSnapshot = Lock.getCurrentThreadSnapshot();
                            Function1 readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
                            Snapshot snapshotMakeCurrentNonObservable = Lock.makeCurrentNonObservable(currentThreadSnapshot);
                            try {
                                long jM1541getPositionOnScreenF1C5BW0 = hazeArea.m1541getPositionOnScreenF1C5BW0();
                                if ((jM1541getPositionOnScreenF1C5BW0 & 9223372034707292159L) == 9205357640488583168L) {
                                    jM1541getPositionOnScreenF1C5BW0 = 0;
                                }
                                Lock.restoreNonObservable(currentThreadSnapshot, snapshotMakeCurrentNonObservable, readObserver);
                                if (((((jM1541getPositionOnScreenF1C5BW0 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != 0 || Offset.m434equalsimpl0(jM1541getPositionOnScreenF1C5BW0, 0L)) {
                                    GraphicsLayer contentLayer = hazeArea.getContentLayer();
                                    if (contentLayer == null) {
                                        contentLayer = null;
                                        if (contentLayer == null) {
                                            LifecyclesKt.drawLayer(drawScope, contentLayer);
                                        }
                                    } else {
                                        if (contentLayer.isReleased) {
                                            contentLayer = null;
                                        }
                                        if (contentLayer != null) {
                                            long j5 = contentLayer.size;
                                            if (((int) (j5 >> 32)) <= 0 || ((int) (j5 & 4294967295L)) <= 0) {
                                            }
                                            if (contentLayer == null) {
                                            }
                                        }
                                    }
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (jM1541getPositionOnScreenF1C5BW0 >> 32));
                                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jM1541getPositionOnScreenF1C5BW0 & 4294967295L));
                                    ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(fIntBitsToFloat, fIntBitsToFloat2);
                                    try {
                                        GraphicsLayer contentLayer2 = hazeArea.getContentLayer();
                                        if (contentLayer2 == null) {
                                            contentLayer2 = null;
                                            if (contentLayer2 != null) {
                                                LifecyclesKt.drawLayer(drawScope, contentLayer2);
                                            }
                                            ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat, -fIntBitsToFloat2);
                                        } else {
                                            if (contentLayer2.isReleased) {
                                                contentLayer2 = null;
                                            }
                                            if (contentLayer2 != null) {
                                                long j6 = contentLayer2.size;
                                                if (((int) (j6 >> 32)) <= 0 || ((int) (j6 & 4294967295L)) <= 0) {
                                                }
                                                if (contentLayer2 != null) {
                                                }
                                                ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat, -fIntBitsToFloat2);
                                            }
                                        }
                                    } finally {
                                        ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat, -fIntBitsToFloat2);
                                    }
                                }
                            } finally {
                            }
                        }
                    } else {
                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jM438minusMKHz9U >> 32));
                        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jM438minusMKHz9U & 4294967295L));
                        ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(fIntBitsToFloat3, fIntBitsToFloat4);
                        try {
                            for (HazeArea hazeArea2 : hazeEffectNode.areas) {
                                if (hazeArea2.contentDrawing) {
                                    throw new IllegalArgumentException("Modifier.haze nodes can not draw Modifier.hazeChild nodes. This should not happen if you are providing correct values for zIndex on Modifier.haze. Alternatively you can use can `canDrawArea` to to filter out parent areas.");
                                }
                                Snapshot currentThreadSnapshot2 = Lock.getCurrentThreadSnapshot();
                                Function1 readObserver2 = currentThreadSnapshot2 != null ? currentThreadSnapshot2.getReadObserver() : null;
                                Object[] objArr2 = objArr;
                                Snapshot snapshotMakeCurrentNonObservable2 = Lock.makeCurrentNonObservable(currentThreadSnapshot2);
                                try {
                                    long jM1541getPositionOnScreenF1C5BW02 = hazeArea2.m1541getPositionOnScreenF1C5BW0();
                                    if ((jM1541getPositionOnScreenF1C5BW02 & 9223372034707292159L) != 9205357640488583168L) {
                                        j = j4;
                                        j4 = jM1541getPositionOnScreenF1C5BW02;
                                    } else {
                                        j = j4;
                                    }
                                    Lock.restoreNonObservable(currentThreadSnapshot2, snapshotMakeCurrentNonObservable2, readObserver2);
                                    if (((((j4 & 9187343241974906880L) ^ 9187343241974906880L) - 4294967297L) & (-9223372034707292160L)) != j || Offset.m434equalsimpl0(j4, j)) {
                                        GraphicsLayer contentLayer3 = hazeArea2.getContentLayer();
                                        if (contentLayer3 == null) {
                                            contentLayer3 = null;
                                            if (contentLayer3 == null) {
                                                LifecyclesKt.drawLayer(drawScope, contentLayer3);
                                            }
                                        } else {
                                            if (contentLayer3.isReleased) {
                                                contentLayer3 = null;
                                            }
                                            if (contentLayer3 != null) {
                                                long j7 = contentLayer3.size;
                                                if (((int) (j7 >> (objArr2 == true ? 1L : 0L))) <= 0 || ((int) (j7 & 4294967295L)) <= 0) {
                                                }
                                                if (contentLayer3 == null) {
                                                }
                                            }
                                        }
                                    } else {
                                        float fIntBitsToFloat5 = Float.intBitsToFloat((int) (j4 >> (objArr2 == true ? 1L : 0L)));
                                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                                        ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(fIntBitsToFloat5, fIntBitsToFloat6);
                                        try {
                                            GraphicsLayer contentLayer4 = hazeArea2.getContentLayer();
                                            if (contentLayer4 == null) {
                                                contentLayer4 = null;
                                                if (contentLayer4 != null) {
                                                    LifecyclesKt.drawLayer(drawScope, contentLayer4);
                                                }
                                                ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                            } else {
                                                if (contentLayer4.isReleased) {
                                                    contentLayer4 = null;
                                                }
                                                if (contentLayer4 != null) {
                                                    long j8 = contentLayer4.size;
                                                    if (((int) (j8 >> (objArr2 == true ? 1L : 0L))) <= 0 || ((int) (j8 & 4294967295L)) <= 0) {
                                                    }
                                                    if (contentLayer4 != null) {
                                                    }
                                                    ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat5, -fIntBitsToFloat6);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    objArr = objArr2 == true ? 1 : 0;
                                    j4 = 0;
                                } finally {
                                }
                            }
                            ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat3, -fIntBitsToFloat4);
                        } catch (Throwable th2) {
                            ((DrawResult) drawScope.getDrawContext().mSpanFactory).translate(-fIntBitsToFloat3, -fIntBitsToFloat4);
                            throw th2;
                        }
                    }
                    IntIntPair$$ExternalSyntheticOutline0.m(drawContext, jM831getSizeNHjbRc);
                    return unit;
                } catch (Throwable th3) {
                    IntIntPair$$ExternalSyntheticOutline0.m(drawContext, jM831getSizeNHjbRc);
                    throw th3;
                }
            default:
                Animatable animatable = (Animatable) obj2;
                DrawScope drawScope2 = (DrawScope) obj;
                drawScope2.getClass();
                long jMo556getSizeNHjbRc = drawScope2.mo556getSizeNHjbRc();
                float fMo81toPx0680j_4 = drawScope2.mo81toPx0680j_4(f);
                DrawScope.m552drawRoundRectuAw5IA$default(drawScope2, this.f$2, (Float.floatToRawIntBits(CropImageView.DEFAULT_ASPECT_RATIO) << 32) | (Float.floatToRawIntBits((1.0f - ((Number) animatable.getValue()).floatValue()) * Float.intBitsToFloat((int) (drawScope2.mo556getSizeNHjbRc() & 4294967295L))) & 4294967295L), (Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawScope2.mo556getSizeNHjbRc() & 4294967295L)) * ((Number) animatable.getValue()).floatValue()) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (jMo556getSizeNHjbRc >> 32))) << 32), (Float.floatToRawIntBits(fMo81toPx0680j_4) << 32) | (Float.floatToRawIntBits(fMo81toPx0680j_4) & 4294967295L), null, 240);
                return unit;
        }
    }

    public /* synthetic */ BlurEffectKt$$ExternalSyntheticLambda0(HazeEffectNode hazeEffectNode, float f, long j) {
        this.f$0 = hazeEffectNode;
        this.f$1 = f;
        this.f$2 = j;
    }
}
