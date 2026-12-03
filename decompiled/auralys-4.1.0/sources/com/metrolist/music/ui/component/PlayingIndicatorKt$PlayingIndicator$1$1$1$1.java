package com.metrolist.music.ui.component;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.random.AbstractPlatformRandom;
import kotlin.random.Random;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class PlayingIndicatorKt$PlayingIndicator$1$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Animatable $animatable;
    public final /* synthetic */ byte $r8$classId;
    public byte label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PlayingIndicatorKt$PlayingIndicator$1$1$1$1(Animatable animatable, Continuation continuation, byte b) {
        super(2, continuation);
        this.$r8$classId = b;
        this.$animatable = animatable;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                return new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(this.$animatable, continuation, (byte) 0);
            case 1:
                return new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(this.$animatable, continuation, (byte) 1);
            default:
                return new PlayingIndicatorKt$PlayingIndicator$1$1$1$1(this.$animatable, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 0:
                ((PlayingIndicatorKt$PlayingIndicator$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return coroutineSingletons;
            case 1:
                return ((PlayingIndicatorKt$PlayingIndicator$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
            default:
                ((PlayingIndicatorKt$PlayingIndicator$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(unit);
                return coroutineSingletons;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r14.$animatable, r1, r2, null, null, r14, 12) == r11) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004e -> B:12:0x0026). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00de -> B:42:0x00ac). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Float f;
        Float f2;
        TweenSpec tweenSpecTween$default;
        byte b = this.$r8$classId;
        Animatable animatable = this.$animatable;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                byte b2 = this.label;
                if (b2 != 0) {
                    if (b2 == 1) {
                        ResultKt.throwOnFailure(obj);
                        this.label = (byte) 2;
                        if (AwaitKt.delay(50L, this) != coroutineSingletons) {
                            AbstractPlatformRandom abstractPlatformRandom = Random.defaultRandom;
                            f = new Float((Random.defaultRandom.getImpl().nextFloat() * 0.9f) + 0.1f);
                            this.label = (byte) 1;
                            if (Animatable.animateTo$default(this.$animatable, f, null, null, null, this, 14) != coroutineSingletons) {
                                this.label = (byte) 2;
                                if (AwaitKt.delay(50L, this) != coroutineSingletons) {
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (b2 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                ResultKt.throwOnFailure(obj);
                AbstractPlatformRandom abstractPlatformRandom2 = Random.defaultRandom;
                f = new Float((Random.defaultRandom.getImpl().nextFloat() * 0.9f) + 0.1f);
                this.label = (byte) 1;
                if (Animatable.animateTo$default(this.$animatable, f, null, null, null, this, 14) != coroutineSingletons) {
                }
                return coroutineSingletons;
            case 1:
                byte b3 = this.label;
                if (b3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Float f3 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                    this.label = (byte) 1;
                    if (animatable.snapTo(f3, this) != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Float f4 = new Float(1.0f);
                TweenSpec tweenSpecTween$default2 = ArcSplineKt.tween$default(1200, 0, EasingKt.FastOutSlowInEasing, 2);
                this.label = (byte) 2;
                break;
            default:
                byte b4 = this.label;
                if (b4 != 0) {
                    if (b4 == 1) {
                        ResultKt.throwOnFailure(obj);
                        Float f5 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                        this.label = (byte) 2;
                        if (animatable.snapTo(f5, this) != coroutineSingletons) {
                            f2 = new Float(1.0f);
                            tweenSpecTween$default = ArcSplineKt.tween$default(3000, 0, EasingKt.LinearEasing, 2);
                            this.label = (byte) 1;
                            if (Animatable.animateTo$default(this.$animatable, f2, tweenSpecTween$default, null, null, this, 12) != coroutineSingletons) {
                                Float f52 = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                                this.label = (byte) 2;
                                if (animatable.snapTo(f52, this) != coroutineSingletons) {
                                }
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (b4 != 2) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                ResultKt.throwOnFailure(obj);
                f2 = new Float(1.0f);
                tweenSpecTween$default = ArcSplineKt.tween$default(3000, 0, EasingKt.LinearEasing, 2);
                this.label = (byte) 1;
                if (Animatable.animateTo$default(this.$animatable, f2, tweenSpecTween$default, null, null, this, 12) != coroutineSingletons) {
                }
                return coroutineSingletons;
        }
    }
}
