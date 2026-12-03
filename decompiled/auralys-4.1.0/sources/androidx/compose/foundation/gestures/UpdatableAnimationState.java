package androidx.compose.foundation.gestures;

import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.VectorizedAnimationSpec;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.runtime.GapComposer$$ExternalSyntheticLambda0;
import androidx.compose.runtime.Stack;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.MotionDurationScale;
import coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda48;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class UpdatableAnimationState {
    public static final AnimationVector1D ZeroVector = new AnimationVector1D(CropImageView.DEFAULT_ASPECT_RATIO);
    public boolean isRunning;
    public long lastFrameTime = Long.MIN_VALUE;
    public AnimationVector1D lastVelocity = ZeroVector;
    public float value;
    public final VectorizedAnimationSpec vectorizedSpec;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public float F$0;
        public Function L$0;
        public Function0 L$1;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UpdatableAnimationState.this.animateToZero(null, null, this);
        }
    }

    public UpdatableAnimationState(AnimationSpec animationSpec) {
        this.vectorizedSpec = animationSpec.vectorize(ArcSplineKt.FloatToVector);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d2, code lost:
    
        if (androidx.compose.runtime.Stack.getMonotonicFrameClock(r3.getContext()).withFrameNanos(r8, r3) == r12) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: all -> 0x003a, PHI: r0 r2 r3 r13
      0x007d: PHI (r0v16 coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0) = 
      (r0v9 coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0)
      (r0v17 coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0)
     binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r2v5 kotlin.jvm.functions.Function0) = (r2v3 kotlin.jvm.functions.Function0), (r2v6 kotlin.jvm.functions.Function0) binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r3v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
      (r3v2 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
      (r3v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
     binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x007d: PHI (r13v1 float) = (r13v0 float), (r13v2 float) binds: [B:29:0x0075, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae A[Catch: all -> 0x003a, PHI: r0 r2 r3
      0x00ae: PHI (r0v12 coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0) = 
      (r0v16 coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0)
      (r0v17 coil3.compose.internal.UtilsKt$$ExternalSyntheticLambda0)
     binds: [B:32:0x008a, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x00ae: PHI (r2v4 kotlin.jvm.functions.Function0) = (r2v5 kotlin.jvm.functions.Function0), (r2v6 kotlin.jvm.functions.Function0) binds: [B:32:0x008a, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE]
      0x00ae: PHI (r3v3 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1) = 
      (r3v4 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
      (r3v5 androidx.compose.foundation.gestures.UpdatableAnimationState$animateToZero$1)
     binds: [B:32:0x008a, B:37:0x00ac] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b9 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d5, B:20:0x004b, B:36:0x00a7, B:30:0x007d, B:33:0x008b, B:38:0x00ae, B:41:0x00b9), top: B:49:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r14v7, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:36:0x00a7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object animateToZero(UtilsKt$$ExternalSyntheticLambda0 utilsKt$$ExternalSyntheticLambda0, GapComposer$$ExternalSyntheticLambda0 gapComposer$$ExternalSyntheticLambda0, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        float f;
        AnonymousClass1 anonymousClass12;
        UtilsKt$$ExternalSyntheticLambda0 utilsKt$$ExternalSyntheticLambda02;
        Function0 function0;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        AnimationVector1D animationVector1D = ZeroVector;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    function0 = (Function0) anonymousClass1.L$0;
                    ResultKt.throwOnFailure(obj);
                    function0.invoke();
                    this.lastFrameTime = Long.MIN_VALUE;
                    this.lastVelocity = animationVector1D;
                    this.isRunning = false;
                    return Unit.INSTANCE;
                }
                float f2 = anonymousClass1.F$0;
                Function0 function02 = anonymousClass1.L$1;
                ?? r14 = (Function1) anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                anonymousClass12 = anonymousClass1;
                function0 = function02;
                f = f2;
                utilsKt$$ExternalSyntheticLambda02 = r14;
                function0.invoke();
                if (f != CropImageView.DEFAULT_ASPECT_RATIO) {
                    if (Math.abs(this.value) == CropImageView.DEFAULT_ASPECT_RATIO) {
                        BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda2 = new BackHandlerKt$$ExternalSyntheticLambda2(this, utilsKt$$ExternalSyntheticLambda02, (byte) 17);
                        anonymousClass12.L$0 = function0;
                        anonymousClass12.L$1 = null;
                        anonymousClass12.label = 2;
                    }
                } else if (Math.abs(this.value) < 0.01f) {
                    MainActivity$$ExternalSyntheticLambda48 mainActivity$$ExternalSyntheticLambda48 = new MainActivity$$ExternalSyntheticLambda48(this, f, utilsKt$$ExternalSyntheticLambda02);
                    anonymousClass12.L$0 = utilsKt$$ExternalSyntheticLambda02;
                    anonymousClass12.L$1 = function0;
                    anonymousClass12.F$0 = f;
                    anonymousClass12.label = 1;
                    if (Stack.getMonotonicFrameClock(anonymousClass12.getContext()).withFrameNanos(mainActivity$$ExternalSyntheticLambda48, anonymousClass12) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    function0.invoke();
                    if (f != CropImageView.DEFAULT_ASPECT_RATIO) {
                    }
                } else if (Math.abs(this.value) == CropImageView.DEFAULT_ASPECT_RATIO) {
                }
                this.lastFrameTime = Long.MIN_VALUE;
                this.lastVelocity = animationVector1D;
                this.isRunning = false;
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            if (this.isRunning) {
                InlineClassHelperKt.throwIllegalStateException("animateToZero called while previous animation is running");
            }
            MotionDurationScale motionDurationScale = (MotionDurationScale) anonymousClass1.getContext().get(Alignment.Companion.$$INSTANCE);
            float scaleFactor = motionDurationScale != null ? motionDurationScale.getScaleFactor() : 1.0f;
            this.isRunning = true;
            f = scaleFactor;
            anonymousClass12 = anonymousClass1;
            utilsKt$$ExternalSyntheticLambda02 = utilsKt$$ExternalSyntheticLambda0;
            function0 = gapComposer$$ExternalSyntheticLambda0;
            if (Math.abs(this.value) < 0.01f) {
            }
        } catch (Throwable th) {
            this.lastFrameTime = Long.MIN_VALUE;
            this.lastVelocity = animationVector1D;
            this.isRunning = false;
            throw th;
        }
    }
}
