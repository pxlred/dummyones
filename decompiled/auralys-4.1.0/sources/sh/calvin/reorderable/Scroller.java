package sh.calvin.reorderable;

import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.lazy.LazyListState;
import com.metrolist.innertubex.cipher.EjsChallengeSolver;
import com.yalantis.ucrop.view.CropImageView;
import dagger.hilt.EntryPoints;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelResult;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class Scroller {
    public final ScrollerKt$rememberScroller$3$1 pixelPerSecondProvider;
    public StandaloneCoroutine programmaticScrollJob;
    public final CoroutineScope scope;
    public final BufferedChannel scrollInfoChannel = EntryPoints.Channel$default(-1, 6, null);
    public final LazyListState scrollableState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Direction {
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction BACKWARD;
        public static final Direction FORWARD;

        static {
            Direction direction = new Direction("BACKWARD", 0);
            BACKWARD = direction;
            Direction direction2 = new Direction("FORWARD", 1);
            FORWARD = direction2;
            $VALUES = new Direction[]{direction, direction2};
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ScrollInfo {
        public static final ScrollInfo Null = new ScrollInfo(Direction.FORWARD, CropImageView.DEFAULT_ASPECT_RATIO, Scroller$ScrollInfo$Companion$Null$1.INSTANCE, new EjsChallengeSolver.AnonymousClass2(1, null, 2));
        public final Direction direction;
        public final Function0 maxScrollDistanceProvider;
        public final Function1 onScroll;
        public final float speedMultiplier;

        public ScrollInfo(Direction direction, float f, Function0 function0, Function1 function1) {
            this.direction = direction;
            this.speedMultiplier = f;
            this.maxScrollDistanceProvider = function0;
            this.onScroll = function1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ScrollInfo)) {
                return false;
            }
            ScrollInfo scrollInfo = (ScrollInfo) obj;
            return this.direction == scrollInfo.direction && Float.compare(this.speedMultiplier, scrollInfo.speedMultiplier) == 0 && this.maxScrollDistanceProvider.equals(scrollInfo.maxScrollDistanceProvider) && this.onScroll.equals(scrollInfo.onScroll);
        }

        public final int hashCode() {
            return this.onScroll.hashCode() + ((this.maxScrollDistanceProvider.hashCode() + IntIntPair$$ExternalSyntheticOutline0.m(this.speedMultiplier, this.direction.hashCode() * 31, 31)) * 31);
        }

        public final String toString() {
            return "ScrollInfo(direction=" + this.direction + ", speedMultiplier=" + this.speedMultiplier + ", maxScrollDistanceProvider=" + this.maxScrollDistanceProvider + ", onScroll=" + this.onScroll + ')';
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: sh.calvin.reorderable.Scroller$scrollLoop$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public float F$0;
        public Scroller L$0;
        public ScrollInfo L$1;
        public Direction L$2;
        public Function0 L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Scroller.this.scrollLoop(this);
        }
    }

    public Scroller(LazyListState lazyListState, CoroutineScope coroutineScope, ScrollerKt$rememberScroller$3$1 scrollerKt$rememberScroller$3$1) {
        this.scrollableState = lazyListState;
        this.scope = coroutineScope;
        this.pixelPerSecondProvider = scrollerKt$rememberScroller$3$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0112, code lost:
    
        if (androidx.compose.foundation.gestures.ScrollableKt.animateScrollBy(r2, r10, r3, r1) == r8) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0054, code lost:
    
        r2 = r11;
     */
    /* JADX WARN: Path cross not found for [B:41:0x00c8, B:45:0x00de], limit reached: 52 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object scrollLoop(ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        Scroller scroller;
        ScrollInfo scrollInfo;
        Scroller scroller2;
        Direction direction;
        Function0 function0;
        float f;
        int iOrdinal;
        boolean canScrollBackward;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                scroller = this;
            } else {
                scroller = this;
                anonymousClass1 = scroller.new AnonymousClass1(continuationImpl);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            scrollInfo = null;
        } else {
            if (i2 == 1) {
                f = anonymousClass1.F$0;
                function0 = anonymousClass1.L$3;
                direction = anonymousClass1.L$2;
                ScrollInfo scrollInfo2 = anonymousClass1.L$1;
                scroller2 = anonymousClass1.L$0;
                ResultKt.throwOnFailure(obj);
                scrollInfo = scrollInfo2;
                LazyListState lazyListState = scroller2.scrollableState;
                iOrdinal = direction.ordinal();
                if (iOrdinal == 0) {
                    canScrollBackward = lazyListState.getCanScrollBackward();
                } else {
                    if (iOrdinal != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                    canScrollBackward = lazyListState.getCanScrollForward();
                }
                if (canScrollBackward) {
                    float fFloatValue = ((Number) function0.invoke()).floatValue();
                    if (fFloatValue <= CropImageView.DEFAULT_ASPECT_RATIO) {
                        anonymousClass1.L$0 = scroller2;
                        anonymousClass1.L$1 = scrollInfo;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.label = 2;
                        if (AwaitKt.delay(100L, anonymousClass1) != coroutineSingletons) {
                            scroller = scroller2;
                        }
                        return coroutineSingletons;
                    }
                    float f2 = fFloatValue / f;
                    long jCoerceIn = UuidKt.coerceIn((long) f2, 1L, 100L);
                    float f3 = (jCoerceIn / f2) * fFloatValue;
                    int iOrdinal2 = direction.ordinal();
                    if (iOrdinal2 == 0) {
                        f3 = -f3;
                    } else if (iOrdinal2 != 1) {
                        PathKt$$ExternalSyntheticBUOutline0.m$1();
                        return null;
                    }
                    LazyListState lazyListState2 = scroller2.scrollableState;
                    TweenSpec tweenSpecTween$default = ArcSplineKt.tween$default((int) jCoerceIn, 0, EasingKt.LinearEasing, 2);
                    anonymousClass1.L$0 = scroller2;
                    anonymousClass1.L$1 = scrollInfo;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 3;
                }
                return Unit.INSTANCE;
            }
            if (i2 != 2 && i2 != 3) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ScrollInfo scrollInfo3 = anonymousClass1.L$1;
            Scroller scroller3 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            scrollInfo = scrollInfo3;
            scroller = scroller3;
        }
        ScrollInfo scrollInfo4 = (ScrollInfo) ChannelResult.m1903getOrNullimpl(scroller.scrollInfoChannel.mo1861tryReceivePtdJZtk());
        if (scrollInfo4 != null) {
            scrollInfo = scrollInfo4;
        }
        if (scrollInfo != null && !scrollInfo.equals(ScrollInfo.Null)) {
            direction = scrollInfo.direction;
            float f4 = scrollInfo.speedMultiplier;
            Function0 function02 = scrollInfo.maxScrollDistanceProvider;
            Function1 function1 = scrollInfo.onScroll;
            float fFloatValue2 = (((Number) scroller.pixelPerSecondProvider.invoke()).floatValue() * f4) / 1000.0f;
            anonymousClass1.L$0 = scroller;
            anonymousClass1.L$1 = scrollInfo;
            anonymousClass1.L$2 = direction;
            anonymousClass1.L$3 = function02;
            anonymousClass1.F$0 = fFloatValue2;
            anonymousClass1.label = 1;
            if (function1.invoke(anonymousClass1) != coroutineSingletons) {
                scroller2 = scroller;
                f = fFloatValue2;
                function0 = function02;
                LazyListState lazyListState3 = scroller2.scrollableState;
                iOrdinal = direction.ordinal();
                if (iOrdinal == 0) {
                }
                if (canScrollBackward) {
                }
            }
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    public final boolean start$reorderable_release(Direction direction, float f, Function0 function0, Function1 function1) {
        boolean canScrollBackward;
        int iOrdinal = direction.ordinal();
        LazyListState lazyListState = this.scrollableState;
        if (iOrdinal == 0) {
            canScrollBackward = lazyListState.getCanScrollBackward();
        } else {
            if (iOrdinal != 1) {
                PathKt$$ExternalSyntheticBUOutline0.m$1();
                return false;
            }
            canScrollBackward = lazyListState.getCanScrollForward();
        }
        if (!canScrollBackward) {
            return false;
        }
        if (this.programmaticScrollJob == null) {
            this.programmaticScrollJob = AwaitKt.launch$default(this.scope, null, null, new Scroller$start$3(this, null, (byte) 0), 3);
        }
        this.scrollInfoChannel.mo1712trySendJP2dKIU(new ScrollInfo(direction, f, function0, function1));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r8 == r6) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object stop$reorderable_release(ContinuationImpl continuationImpl) {
        Scroller$stop$1 scroller$stop$1;
        if (continuationImpl instanceof Scroller$stop$1) {
            scroller$stop$1 = (Scroller$stop$1) continuationImpl;
            int i = scroller$stop$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                scroller$stop$1.label = i - Integer.MIN_VALUE;
            } else {
                scroller$stop$1 = new Scroller$stop$1(this, continuationImpl);
            }
        }
        Object obj = scroller$stop$1.result;
        int i2 = scroller$stop$1.label;
        Unit unit = Unit.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            ScrollInfo scrollInfo = ScrollInfo.Null;
            scroller$stop$1.L$0 = this;
            scroller$stop$1.label = 1;
            if (this.scrollInfoChannel.send(scrollInfo, scroller$stop$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = scroller$stop$1.L$0;
            ResultKt.throwOnFailure(obj);
            this.programmaticScrollJob = null;
            return unit;
        }
        this = scroller$stop$1.L$0;
        ResultKt.throwOnFailure(obj);
        StandaloneCoroutine standaloneCoroutine = this.programmaticScrollJob;
        if (standaloneCoroutine != null) {
            scroller$stop$1.L$0 = this;
            scroller$stop$1.label = 2;
            standaloneCoroutine.cancel(null);
            Object objJoin = standaloneCoroutine.join(scroller$stop$1);
            if (objJoin != coroutineSingletons) {
                objJoin = unit;
            }
        }
        this.programmaticScrollJob = null;
        return unit;
    }
}
