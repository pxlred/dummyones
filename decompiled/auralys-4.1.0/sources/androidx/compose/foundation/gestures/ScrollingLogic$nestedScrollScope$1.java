package androidx.compose.foundation.gestures;

import android.widget.EdgeEffect;
import androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect;
import androidx.compose.foundation.AndroidOverscroll_androidKt;
import androidx.compose.foundation.EdgeEffectWrapper;
import androidx.compose.foundation.GlowEdgeEffectCompat;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import com.yalantis.ucrop.view.CropImageView;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class ScrollingLogic$nestedScrollScope$1 {
    public final /* synthetic */ ScrollingLogic this$0;

    public ScrollingLogic$nestedScrollScope$1(ScrollingLogic scrollingLogic) {
        this.this$0 = scrollingLogic;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x023a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013c A[PHI: r8
      0x013c: PHI (r8v9 float) = (r8v8 float), (r8v12 float) binds: [B:76:0x016a, B:65:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* renamed from: scrollByWithOverscroll-OzD1aCk, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m107scrollByWithOverscrollOzD1aCk(int i, long j) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fM34pullRightk4lQ0M;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jM438minusMKHz9U;
        boolean z;
        boolean zIsAnimating;
        boolean z2;
        int i3;
        boolean z3;
        ScrollingLogic scrollingLogic = this.this$0;
        scrollingLogic.latestScrollSource = i;
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = scrollingLogic.overscrollEffect;
        if (androidEdgeEffectOverscrollEffect == null || !scrollingLogic.getShouldDispatchOverscroll()) {
            return scrollingLogic.m103performScroll3eAAhYA(scrollingLogic.outerStateScope, j, i);
        }
        byte b = scrollingLogic.latestScrollSource;
        ScrollingLogic$$ExternalSyntheticLambda0 scrollingLogic$$ExternalSyntheticLambda0 = scrollingLogic.performScrollForOverscroll;
        EdgeEffectWrapper edgeEffectWrapper = androidEdgeEffectOverscrollEffect.edgeEffectWrapper;
        if (Size.m449isEmptyimpl(androidEdgeEffectOverscrollEffect.containerSize)) {
            return ((Offset) scrollingLogic$$ExternalSyntheticLambda0.invoke(new Offset(j))).packedValue;
        }
        if (!androidEdgeEffectOverscrollEffect.scrollCycleInProgress) {
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect)) {
                androidEdgeEffectOverscrollEffect.m33pullLeftk4lQ0M(0L);
            }
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect)) {
                androidEdgeEffectOverscrollEffect.m34pullRightk4lQ0M(0L);
            }
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect)) {
                androidEdgeEffectOverscrollEffect.m35pullTopk4lQ0M(0L);
            }
            if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect)) {
                androidEdgeEffectOverscrollEffect.m32pullBottomk4lQ0M(0L);
            }
            androidEdgeEffectOverscrollEffect.scrollCycleInProgress = true;
        }
        int i4 = AndroidOverscroll_androidKt.$r8$clinit;
        float f = b == 2 ? 4.0f : 1.0f;
        long jM440timestuRUvjQ = Offset.m440timestuRUvjQ(j, f);
        int i5 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i5) != CropImageView.DEFAULT_ASPECT_RATIO) {
            if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect) || Float.intBitsToFloat(i5) >= CropImageView.DEFAULT_ASPECT_RATIO) {
                j2 = 4294967295L;
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect) && Float.intBitsToFloat(i5) > CropImageView.DEFAULT_ASPECT_RATIO) {
                    float fM32pullBottomk4lQ0M = androidEdgeEffectOverscrollEffect.m32pullBottomk4lQ0M(jM440timestuRUvjQ);
                    if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect)) {
                        edgeEffectWrapper.getOrCreateBottomEffect().finish();
                    }
                    fIntBitsToFloat = fM32pullBottomk4lQ0M == Float.intBitsToFloat((int) (jM440timestuRUvjQ & 4294967295L)) ? Float.intBitsToFloat(i5) : fM32pullBottomk4lQ0M / f;
                }
            } else {
                float fM35pullTopk4lQ0M = androidEdgeEffectOverscrollEffect.m35pullTopk4lQ0M(jM440timestuRUvjQ);
                j2 = 4294967295L;
                if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect)) {
                    edgeEffectWrapper.getOrCreateTopEffect().finish();
                }
                fIntBitsToFloat = fM35pullTopk4lQ0M == Float.intBitsToFloat((int) (jM440timestuRUvjQ & 4294967295L)) ? Float.intBitsToFloat(i5) : fM35pullTopk4lQ0M / f;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) != CropImageView.DEFAULT_ASPECT_RATIO) {
                if (EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect) && Float.intBitsToFloat(i2) < CropImageView.DEFAULT_ASPECT_RATIO) {
                    fM34pullRightk4lQ0M = androidEdgeEffectOverscrollEffect.m33pullLeftk4lQ0M(jM440timestuRUvjQ);
                    if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect)) {
                        edgeEffectWrapper.getOrCreateLeftEffect().finish();
                    }
                    if (fM34pullRightk4lQ0M == Float.intBitsToFloat((int) (jM440timestuRUvjQ >> 32))) {
                        fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                    }
                } else if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect) || Float.intBitsToFloat(i2) <= CropImageView.DEFAULT_ASPECT_RATIO) {
                    fIntBitsToFloat2 = 0.0f;
                } else {
                    fM34pullRightk4lQ0M = androidEdgeEffectOverscrollEffect.m34pullRightk4lQ0M(jM440timestuRUvjQ);
                    if (!EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect)) {
                        edgeEffectWrapper.getOrCreateRightEffect().finish();
                    }
                    fIntBitsToFloat2 = fM34pullRightk4lQ0M == Float.intBitsToFloat((int) (jM440timestuRUvjQ >> 32)) ? Float.intBitsToFloat(i2) : fM34pullRightk4lQ0M / f;
                }
            }
            jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & j2);
            if (!Offset.m434equalsimpl0(jFloatToRawIntBits, 0L)) {
                androidEdgeEffectOverscrollEffect.invalidateOverscroll$foundation();
            }
            jM438minusMKHz9U = Offset.m438minusMKHz9U(j, jFloatToRawIntBits);
            long j3 = ((Offset) scrollingLogic$$ExternalSyntheticLambda0.invoke(new Offset(jM438minusMKHz9U))).packedValue;
            long jM438minusMKHz9U2 = Offset.m438minusMKHz9U(jM438minusMKHz9U, j3);
            if ((Float.intBitsToFloat((int) (jM438minusMKHz9U >> 32)) == CropImageView.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (jM438minusMKHz9U & j2)) != CropImageView.DEFAULT_ASPECT_RATIO) && ((Float.intBitsToFloat((int) (j3 >> 32)) != CropImageView.DEFAULT_ASPECT_RATIO || Float.intBitsToFloat((int) (j3 & j2)) != CropImageView.DEFAULT_ASPECT_RATIO) && (EdgeEffectWrapper.isStretched(edgeEffectWrapper.leftEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper.topEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper.rightEffect) || EdgeEffectWrapper.isStretched(edgeEffectWrapper.bottomEffect)))) {
                androidEdgeEffectOverscrollEffect.animateToReleaseIfNeeded();
            }
            if (b != 1) {
                int i6 = (int) (jM438minusMKHz9U2 >> 32);
                if (Float.intBitsToFloat(i6) > 0.5f) {
                    androidEdgeEffectOverscrollEffect.m33pullLeftk4lQ0M(jM438minusMKHz9U2);
                } else if (Float.intBitsToFloat(i6) < -0.5f) {
                    androidEdgeEffectOverscrollEffect.m34pullRightk4lQ0M(jM438minusMKHz9U2);
                } else {
                    z2 = false;
                    i3 = (int) (jM438minusMKHz9U2 & j2);
                    if (Float.intBitsToFloat(i3) <= 0.5f) {
                        androidEdgeEffectOverscrollEffect.m35pullTopk4lQ0M(jM438minusMKHz9U2);
                    } else if (Float.intBitsToFloat(i3) < -0.5f) {
                        androidEdgeEffectOverscrollEffect.m32pullBottomk4lQ0M(jM438minusMKHz9U2);
                    } else {
                        z3 = false;
                        z = !z2 || z3;
                    }
                    z3 = true;
                    if (z2) {
                    }
                }
                z2 = true;
                i3 = (int) (jM438minusMKHz9U2 & j2);
                if (Float.intBitsToFloat(i3) <= 0.5f) {
                }
                z3 = true;
                if (z2) {
                }
            }
            if (!Offset.m434equalsimpl0(jM438minusMKHz9U, 0L)) {
                if (!EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect) || Float.intBitsToFloat(i2) >= CropImageView.DEFAULT_ASPECT_RATIO) {
                    zIsAnimating = false;
                } else {
                    EdgeEffect orCreateLeftEffect = edgeEffectWrapper.getOrCreateLeftEffect();
                    float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
                    if (orCreateLeftEffect instanceof GlowEdgeEffectCompat) {
                        GlowEdgeEffectCompat glowEdgeEffectCompat = (GlowEdgeEffectCompat) orCreateLeftEffect;
                        float f2 = glowEdgeEffectCompat.oppositeReleaseDelta + fIntBitsToFloat3;
                        glowEdgeEffectCompat.oppositeReleaseDelta = f2;
                        if (Math.abs(f2) > glowEdgeEffectCompat.oppositeReleaseDeltaThreshold) {
                            glowEdgeEffectCompat.onRelease();
                        }
                    } else {
                        orCreateLeftEffect.onRelease();
                    }
                    zIsAnimating = EdgeEffectWrapper.isAnimating(edgeEffectWrapper.leftEffect);
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect) && Float.intBitsToFloat(i2) > CropImageView.DEFAULT_ASPECT_RATIO) {
                    EdgeEffect orCreateRightEffect = edgeEffectWrapper.getOrCreateRightEffect();
                    float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                    if (orCreateRightEffect instanceof GlowEdgeEffectCompat) {
                        GlowEdgeEffectCompat glowEdgeEffectCompat2 = (GlowEdgeEffectCompat) orCreateRightEffect;
                        float f3 = glowEdgeEffectCompat2.oppositeReleaseDelta + fIntBitsToFloat4;
                        glowEdgeEffectCompat2.oppositeReleaseDelta = f3;
                        if (Math.abs(f3) > glowEdgeEffectCompat2.oppositeReleaseDeltaThreshold) {
                            glowEdgeEffectCompat2.onRelease();
                        }
                    } else {
                        orCreateRightEffect.onRelease();
                    }
                    zIsAnimating = zIsAnimating || EdgeEffectWrapper.isAnimating(edgeEffectWrapper.rightEffect);
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect) && Float.intBitsToFloat(i5) < CropImageView.DEFAULT_ASPECT_RATIO) {
                    EdgeEffect orCreateTopEffect = edgeEffectWrapper.getOrCreateTopEffect();
                    float fIntBitsToFloat5 = Float.intBitsToFloat(i5);
                    if (orCreateTopEffect instanceof GlowEdgeEffectCompat) {
                        GlowEdgeEffectCompat glowEdgeEffectCompat3 = (GlowEdgeEffectCompat) orCreateTopEffect;
                        float f4 = glowEdgeEffectCompat3.oppositeReleaseDelta + fIntBitsToFloat5;
                        glowEdgeEffectCompat3.oppositeReleaseDelta = f4;
                        if (Math.abs(f4) > glowEdgeEffectCompat3.oppositeReleaseDeltaThreshold) {
                            glowEdgeEffectCompat3.onRelease();
                        }
                    } else {
                        orCreateTopEffect.onRelease();
                    }
                    zIsAnimating = zIsAnimating || EdgeEffectWrapper.isAnimating(edgeEffectWrapper.topEffect);
                }
                if (EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect) && Float.intBitsToFloat(i5) > CropImageView.DEFAULT_ASPECT_RATIO) {
                    EdgeEffect orCreateBottomEffect = edgeEffectWrapper.getOrCreateBottomEffect();
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i5);
                    if (orCreateBottomEffect instanceof GlowEdgeEffectCompat) {
                        GlowEdgeEffectCompat glowEdgeEffectCompat4 = (GlowEdgeEffectCompat) orCreateBottomEffect;
                        float f5 = glowEdgeEffectCompat4.oppositeReleaseDelta + fIntBitsToFloat6;
                        glowEdgeEffectCompat4.oppositeReleaseDelta = f5;
                        if (Math.abs(f5) > glowEdgeEffectCompat4.oppositeReleaseDeltaThreshold) {
                            glowEdgeEffectCompat4.onRelease();
                        }
                    } else {
                        orCreateBottomEffect.onRelease();
                    }
                    zIsAnimating = zIsAnimating || EdgeEffectWrapper.isAnimating(edgeEffectWrapper.bottomEffect);
                }
                z = zIsAnimating || z;
            }
            if (z) {
                androidEdgeEffectOverscrollEffect.invalidateOverscroll$foundation();
            }
            return Offset.m439plusMKHz9U(jFloatToRawIntBits, j3);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) != CropImageView.DEFAULT_ASPECT_RATIO) {
        }
        jFloatToRawIntBits = (Float.floatToRawIntBits(fIntBitsToFloat2) << 32) | (Float.floatToRawIntBits(fIntBitsToFloat) & j2);
        if (!Offset.m434equalsimpl0(jFloatToRawIntBits, 0L)) {
        }
        jM438minusMKHz9U = Offset.m438minusMKHz9U(j, jFloatToRawIntBits);
        long j32 = ((Offset) scrollingLogic$$ExternalSyntheticLambda0.invoke(new Offset(jM438minusMKHz9U))).packedValue;
        long jM438minusMKHz9U22 = Offset.m438minusMKHz9U(jM438minusMKHz9U, j32);
        if (Float.intBitsToFloat((int) (jM438minusMKHz9U >> 32)) == CropImageView.DEFAULT_ASPECT_RATIO) {
            androidEdgeEffectOverscrollEffect.animateToReleaseIfNeeded();
        } else {
            androidEdgeEffectOverscrollEffect.animateToReleaseIfNeeded();
        }
        if (b != 1) {
        }
        if (!Offset.m434equalsimpl0(jM438minusMKHz9U, 0L)) {
        }
        if (z) {
        }
        return Offset.m439plusMKHz9U(jFloatToRawIntBits, j32);
    }
}
