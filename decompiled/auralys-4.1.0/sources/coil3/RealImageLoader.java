package coil3;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.widget.ImageView;
import androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2;
import androidx.collection.MutableScatterSet;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimateAsState;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.ArcSplineKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.SeekableTransitionState;
import androidx.compose.animation.core.TransitionInstance;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.gestures.AnchoredDragFinishedSignal;
import androidx.compose.foundation.gestures.AnchoredDraggableState$anchoredDragScope$1;
import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.gestures.DefaultDraggableAnchors;
import androidx.compose.foundation.gestures.DefaultScrollableState;
import androidx.compose.foundation.gestures.DefaultScrollableState$scrollScope$1;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.foundation.gestures.ScrollingLogic$nestedScrollScope$1;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.MutableInteractionSourceImpl;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.foundation.lazy.layout.LazyLayoutBeyondBoundsInfo;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1$1;
import androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1;
import androidx.compose.material3.FloatingActionButtonElevationAnimatable;
import androidx.compose.material3.SliderKt$$ExternalSyntheticLambda5;
import androidx.compose.material3.SliderKt$sliderTapModifier$1$1$1;
import androidx.compose.material3.SliderState;
import androidx.compose.material3.SliderState$$ExternalSyntheticLambda0;
import androidx.compose.material3.TooltipStateImpl;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2;
import androidx.compose.runtime.Stack;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.GlobalSnapshotManager;
import androidx.datastore.core.AtomicInt;
import androidx.datastore.core.Data;
import androidx.datastore.core.DataStoreImpl;
import androidx.datastore.core.Message$Update;
import androidx.datastore.core.NoValueDataState;
import androidx.datastore.core.SimpleActor$offer$2;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.media3.extractor.flv.TagPayloadReader;
import androidx.navigation.NavBackStackEntry;
import androidx.room.coroutines.Pool;
import coil3.Extras;
import coil3.RealImageLoader;
import coil3.decode.BitmapFactoryDecoder;
import coil3.decode.ExifOrientationStrategy$$ExternalSyntheticLambda0;
import coil3.decode.StaticImageDecoder;
import coil3.fetch.BitmapFetcher;
import coil3.intercept.EngineInterceptor;
import coil3.key.UriKeyer;
import coil3.map.FileMapper;
import coil3.memory.RealMemoryCache;
import coil3.memory.RealStrongMemoryCache$cache$1;
import coil3.network.HttpException;
import coil3.request.BaseRequestDelegate;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.request.ImageResult;
import coil3.request.LifecycleRequestDelegate;
import coil3.request.NullRequestData;
import coil3.request.NullRequestDataException;
import coil3.request.RequestDelegate;
import coil3.request.SuccessResult;
import coil3.request.ViewTargetRequestDelegate;
import coil3.size.Precision;
import coil3.size.RealViewSizeResolver;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.size.SizeKt;
import coil3.size.SizeResolver;
import coil3.target.GenericViewTarget;
import coil3.target.Target;
import coil3.transition.NoneTransition;
import coil3.transition.Transition;
import coil3.transition.TransitionTarget;
import coil3.util.AndroidSystemCallbacks$ActivityCallbacks;
import coil3.util.UtilsKt;
import coil3.util.Utils_androidKt;
import com.atilika.kuromoji.ipadic.compile.DictionaryEntry;
import com.dokar.quickjs.QuickJs;
import com.google.common.base.Splitter;
import com.google.common.math.IntMath;
import com.metrolist.innertubex.InnerTube$feedback$2;
import com.metrolist.innertubex.cipher.QuickJsEngine$execute$2$invokeSuspend$$inlined$evaluate$default$1;
import com.metrolist.music.MainActivity$$ExternalSyntheticLambda22;
import com.metrolist.music.ui.menu.QueueMenuKt$QueueMenu$7$1$1$1;
import com.metrolist.music.viewmodels.HomeViewModel$2$1;
import com.yalantis.ucrop.view.CropImageView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__IndentKt;
import kotlin.uuid.UuidKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import okhttp3.Cache;
import okhttp3.Dispatcher;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okio.Okio__OkioKt;
import okio.Path;
import okio.PriorityQueue;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class RealImageLoader {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ComponentRegistry components;
    public final Options options;
    public final Splitter requestService;
    public final ContextScope scope;
    public volatile /* synthetic */ int shutdown$volatile;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class Options {
        public final Context application;
        public final ComponentRegistry componentRegistry;
        public final ImageRequest.Defaults defaults;
        public final Lazy diskCacheLazy;
        public final SynchronizedLazyImpl mainCoroutineContextLazy;
        public final SynchronizedLazyImpl memoryCacheLazy;

        public Options(Context context, ImageRequest.Defaults defaults, SynchronizedLazyImpl synchronizedLazyImpl, SynchronizedLazyImpl synchronizedLazyImpl2, Lazy lazy, ComponentRegistry componentRegistry) {
            this.application = context;
            this.defaults = defaults;
            this.mainCoroutineContextLazy = synchronizedLazyImpl;
            this.memoryCacheLazy = synchronizedLazyImpl2;
            this.diskCacheLazy = lazy;
            this.componentRegistry = componentRegistry;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Options) {
                Options options = (Options) obj;
                return Intrinsics.areEqual(this.application, options.application) && this.defaults.equals(options.defaults) && this.mainCoroutineContextLazy == options.mainCoroutineContextLazy && this.memoryCacheLazy == options.memoryCacheLazy && this.diskCacheLazy.equals(options.diskCacheLazy) && this.componentRegistry == options.componentRegistry;
            }
            return false;
        }

        public final int hashCode() {
            return (this.componentRegistry.hashCode() + ((EventListener$Factory$$ExternalSyntheticLambda0.NONE.hashCode() + ((this.diskCacheLazy.hashCode() + ((this.memoryCacheLazy.hashCode() + ((this.mainCoroutineContextLazy.hashCode() + ((this.defaults.hashCode() + (this.application.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        }

        public final String toString() {
            return "Options(application=" + this.application + ", defaults=" + this.defaults + ", mainCoroutineContextLazy=" + this.mainCoroutineContextLazy + ", memoryCacheLazy=" + this.memoryCacheLazy + ", diskCacheLazy=" + this.diskCacheLazy + ", eventListenerFactory=" + EventListener$Factory$$ExternalSyntheticLambda0.NONE + ", componentRegistry=" + this.componentRegistry + ", logger=null)";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.RealImageLoader$execute$3, reason: invalid class name */
    public final class AnonymousClass3 extends ContinuationImpl {
        public int I$0;
        public RequestDelegate L$1;
        public ImageRequest L$2;
        public EventListener$Companion$NONE$1 L$3;
        public Image L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RealImageLoader.this.execute(null, 0, this);
        }
    }

    static {
        AtomicIntegerFieldUpdater.newUpdater(RealImageLoader.class, "shutdown$volatile");
    }

    public RealImageLoader(Options options) {
        this.options = options;
        byte b = 0;
        this.scope = AwaitKt.CoroutineScope(StringsKt__IndentKt.plus(AwaitKt.SupervisorJob$default(), new RealImageLoaderKt$CoroutineScope$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key.$$INSTANCE, b)));
        final Cache.RealCacheRequest realCacheRequest = new Cache.RealCacheRequest();
        realCacheRequest.editor = new WeakReference(this);
        realCacheRequest.cacheOut = new AndroidSystemCallbacks$ActivityCallbacks(realCacheRequest, this);
        realCacheRequest.body = new ComponentCallbacks2() { // from class: coil3.util.AndroidSystemCallbacks$ComponentCallbacks
            @Override // android.content.ComponentCallbacks
            public final void onConfigurationChanged(Configuration configuration) {
                Cache.RealCacheRequest realCacheRequest2 = realCacheRequest;
                synchronized (realCacheRequest2) {
                    if (((RealImageLoader) ((WeakReference) realCacheRequest2.editor).get()) == null) {
                        realCacheRequest2.shutdown();
                    }
                }
            }

            @Override // android.content.ComponentCallbacks
            public final void onLowMemory() {
                onTrimMemory(80);
            }

            @Override // android.content.ComponentCallbacks2
            public final void onTrimMemory(int i) {
                RealMemoryCache memoryCache;
                long size;
                Cache.RealCacheRequest realCacheRequest2 = realCacheRequest;
                synchronized (realCacheRequest2) {
                    try {
                        RealImageLoader realImageLoader = (RealImageLoader) ((WeakReference) realCacheRequest2.editor).get();
                        if (realImageLoader != null) {
                            RealImageLoader.Options options2 = realImageLoader.options;
                            if (i >= 40) {
                                RealMemoryCache memoryCache2 = realImageLoader.getMemoryCache();
                                if (memoryCache2 != null) {
                                    synchronized (memoryCache2.lock) {
                                        ((RealStrongMemoryCache$cache$1) memoryCache2.strongMemoryCache.cache).trimToSize(-1L);
                                        PriorityQueue priorityQueue = memoryCache2.weakMemoryCache;
                                        priorityQueue.size = 0;
                                        ((LinkedHashMap) priorityQueue.array).clear();
                                    }
                                }
                            } else if (i >= 20) {
                                ((AndroidSystemCallbacks$ActivityCallbacks) realCacheRequest2.cacheOut).register(options2.application);
                            } else if (i >= 10 && (memoryCache = realImageLoader.getMemoryCache()) != null) {
                                synchronized (memoryCache.lock) {
                                    size = ((RealStrongMemoryCache$cache$1) memoryCache.strongMemoryCache.cache).getSize();
                                }
                                long j = size / 2;
                                synchronized (memoryCache.lock) {
                                    ((RealStrongMemoryCache$cache$1) memoryCache.strongMemoryCache.cache).trimToSize(j);
                                }
                            }
                        } else {
                            realCacheRequest2.shutdown();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        Splitter splitter = new Splitter(this);
        this.requestService = splitter;
        ImageLoader$Builder imageLoader$Builder = new ImageLoader$Builder(options.componentRegistry);
        ArrayList arrayList = (ArrayList) imageLoader$Builder.application;
        ArrayList arrayList2 = (ArrayList) imageLoader$Builder.diskCacheLazy;
        ArrayList arrayList3 = (ArrayList) imageLoader$Builder.memoryCacheLazy;
        ArrayList arrayList4 = (ArrayList) imageLoader$Builder.extras;
        ImageRequest.Defaults defaults = options.defaults;
        Object obj = defaults.extras.data.get(UriKt.serviceLoaderEnabledKey);
        byte b2 = 3;
        if (((Boolean) (obj == null ? Boolean.TRUE : obj)).booleanValue()) {
            arrayList2.add(new RealImageLoaderKt$$ExternalSyntheticLambda0(b));
            arrayList4.add(new RealImageLoaderKt$$ExternalSyntheticLambda0(b2));
        }
        byte b3 = 1;
        imageLoader$Builder.add(new FileMapper(b3), Reflection.getOrCreateKotlinClass(android.net.Uri.class));
        imageLoader$Builder.add(new FileMapper(b2), Reflection.getOrCreateKotlinClass(Integer.class));
        arrayList3.add(new Pair(new UriKeyer((byte) 1), Reflection.getOrCreateKotlinClass(Uri.class)));
        imageLoader$Builder.add(new BitmapFetcher.Factory(b3), Reflection.getOrCreateKotlinClass(Uri.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 4), Reflection.getOrCreateKotlinClass(Uri.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 9), Reflection.getOrCreateKotlinClass(Uri.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 6), Reflection.getOrCreateKotlinClass(Drawable.class));
        Extras.Key key = ImageLoaders_androidKt.bitmapFactoryMaxParallelismKey;
        Object obj2 = defaults.extras.data.get(ImageLoaders_androidKt.bitmapFactoryMaxParallelismKey);
        int iIntValue = ((Number) (obj2 == null ? 4 : obj2)).intValue();
        int i = SemaphoreKt.MAX_SPIN_CYCLES;
        SemaphoreImpl semaphoreImpl = new SemaphoreImpl(iIntValue);
        int i2 = Build.VERSION.SDK_INT;
        Object obj3 = ExifOrientationStrategy$$ExternalSyntheticLambda0.RESPECT_PERFORMANCE;
        if (i2 >= 29) {
            Object obj4 = defaults.extras.data.get(ImageLoaders_androidKt.imageDecoderEnabledKey);
            if (((Boolean) (obj4 == null ? Boolean.TRUE : obj4)).booleanValue()) {
                Object obj5 = defaults.extras.data.get(ImageLoaders_androidKt.bitmapFactoryExifOrientationStrategyKey);
                if (((ExifOrientationStrategy$$ExternalSyntheticLambda0) (obj5 == null ? obj3 : obj5)).equals(obj3)) {
                    arrayList4.add(new ComponentRegistry$Builder$$ExternalSyntheticLambda1(new StaticImageDecoder.Factory(semaphoreImpl), b3));
                }
            }
        }
        Object obj6 = defaults.extras.data.get(ImageLoaders_androidKt.bitmapFactoryExifOrientationStrategyKey);
        arrayList4.add(new ComponentRegistry$Builder$$ExternalSyntheticLambda1(new BitmapFactoryDecoder.Factory(semaphoreImpl, (ExifOrientationStrategy$$ExternalSyntheticLambda0) (obj6 != null ? obj6 : obj3)), b3));
        imageLoader$Builder.add(new FileMapper(b), Reflection.getOrCreateKotlinClass(File.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 8), Reflection.getOrCreateKotlinClass(Uri.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 3), Reflection.getOrCreateKotlinClass(ByteBuffer.class));
        imageLoader$Builder.add(new FileMapper((byte) 4), Reflection.getOrCreateKotlinClass(String.class));
        byte b4 = 2;
        imageLoader$Builder.add(new FileMapper(b4), Reflection.getOrCreateKotlinClass(Path.class));
        arrayList3.add(new Pair(new UriKeyer((byte) 2), Reflection.getOrCreateKotlinClass(Uri.class)));
        arrayList3.add(new Pair(new UriKeyer((byte) 0), Reflection.getOrCreateKotlinClass(Uri.class)));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 7), Reflection.getOrCreateKotlinClass(Uri.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory(b4), Reflection.getOrCreateKotlinClass(byte[].class));
        imageLoader$Builder.add(new BitmapFetcher.Factory((byte) 5), Reflection.getOrCreateKotlinClass(Uri.class));
        imageLoader$Builder.add(new BitmapFetcher.Factory(b), Reflection.getOrCreateKotlinClass(Bitmap.class));
        arrayList.add(new EngineInterceptor(this, realCacheRequest, splitter));
        this.components = new ComponentRegistry(IntMath.toImmutableList(arrayList), IntMath.toImmutableList((ArrayList) imageLoader$Builder.defaults), IntMath.toImmutableList(arrayList3), IntMath.toImmutableList(arrayList2), IntMath.toImmutableList(arrayList4));
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01a4, code lost:
    
        if (r1.awaitStarted(r9) == r14) goto L133;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b4 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0215, B:137:0x021b, B:138:0x0224, B:140:0x0228, B:143:0x0234, B:144:0x0239, B:28:0x006a, B:119:0x01ad, B:121:0x01b4, B:123:0x01be, B:124:0x01c8, B:125:0x01cb), top: B:170:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x021b A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0215, B:137:0x021b, B:138:0x0224, B:140:0x0228, B:143:0x0234, B:144:0x0239, B:28:0x006a, B:119:0x01ad, B:121:0x01b4, B:123:0x01be, B:124:0x01c8, B:125:0x01cb), top: B:170:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0224 A[Catch: all -> 0x003f, TryCatch #5 {all -> 0x003f, blocks: (B:15:0x003a, B:135:0x0215, B:137:0x021b, B:138:0x0224, B:140:0x0228, B:143:0x0234, B:144:0x0239, B:28:0x006a, B:119:0x01ad, B:121:0x01b4, B:123:0x01be, B:124:0x01c8, B:125:0x01cb), top: B:170:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x024e A[Catch: all -> 0x025b, TRY_LEAVE, TryCatch #2 {all -> 0x025b, blocks: (B:151:0x024a, B:153:0x024e, B:158:0x025d, B:159:0x0263), top: B:165:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x025d A[Catch: all -> 0x025b, TRY_ENTER, TryCatch #2 {all -> 0x025b, blocks: (B:151:0x024a, B:153:0x024e, B:158:0x025d, B:159:0x0263), top: B:165:0x024a }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Type inference failed for: r17v0, types: [coil3.RealImageLoader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [coil3.EventListener$Companion$NONE$1] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4, types: [coil3.EventListener$Companion$NONE$1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v23, types: [int] */
    /* JADX WARN: Type inference failed for: r4v24, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [coil3.request.ImageRequest] */
    /* JADX WARN: Type inference failed for: r5v1, types: [coil3.request.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object execute(ImageRequest imageRequest, int i, Continuation continuation) {
        AnonymousClass3 anonymousClass3;
        ImageRequest imageRequestBuild;
        RequestDelegate lifecycleRequestDelegate;
        SizeResolver realViewSizeResolver;
        RequestDelegate requestDelegate;
        Scale scale;
        ImageView.ScaleType scaleType;
        ImageRequest imageRequest2;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$1;
        Target target;
        ImageRequest imageRequest3;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$12;
        RequestDelegate requestDelegate2;
        Image image;
        ImageRequest imageRequest4;
        ImageRequest imageRequest5;
        Object objWithContext;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$13;
        RequestDelegate requestDelegate3;
        ImageRequest imageRequest6;
        ImageResult imageResult;
        ?? r5 = imageRequest;
        int i2 = i;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            ?? r4 = anonymousClass3.label;
            if ((r4 & Integer.MIN_VALUE) != 0) {
                ?? r42 = r4 - Integer.MIN_VALUE;
                anonymousClass3.label = r42;
                imageRequestBuild = r42;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
                imageRequestBuild = r4;
            }
        }
        AnonymousClass3 anonymousClass32 = anonymousClass3;
        Object size = anonymousClass32.result;
        ?? r3 = anonymousClass32.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (r3 == 0) {
                ResultKt.throwOnFailure(size);
                Job job = AwaitKt.getJob(anonymousClass32.getContext());
                boolean z = i2 == 0;
                Splitter splitter = this.requestService;
                splitter.getClass();
                RealImageLoader realImageLoader = (RealImageLoader) splitter.trimmer;
                Target target2 = r5.target;
                if (target2 instanceof GenericViewTarget) {
                    Lifecycle lifecycleFindLifecycle = (Lifecycle) UriKt.getExtra((ImageRequest) r5, ImageRequests_androidKt.lifecycleKey);
                    if (lifecycleFindLifecycle == null) {
                        lifecycleFindLifecycle = Splitter.findLifecycle(r5);
                    }
                    lifecycleRequestDelegate = new ViewTargetRequestDelegate(realImageLoader, r5, (GenericViewTarget) target2, lifecycleFindLifecycle, job);
                } else {
                    Lifecycle lifecycleFindLifecycle2 = (Lifecycle) UriKt.getExtra((ImageRequest) r5, ImageRequests_androidKt.lifecycleKey);
                    if (lifecycleFindLifecycle2 == null) {
                        lifecycleFindLifecycle2 = z ? Splitter.findLifecycle(r5) : null;
                    }
                    lifecycleRequestDelegate = lifecycleFindLifecycle2 != null ? new LifecycleRequestDelegate(lifecycleFindLifecycle2, job) : new BaseRequestDelegate(job);
                }
                lifecycleRequestDelegate.assertActive();
                ImageRequest.Builder builderNewBuilder$default = ImageRequest.newBuilder$default(r5);
                Target target3 = r5.target;
                builderNewBuilder$default.defaults = realImageLoader.options.defaults;
                ImageRequest.Defined defined = r5.defined;
                SizeResolver sizeResolver = defined.sizeResolver;
                if (sizeResolver == null) {
                    if (target3 instanceof GenericViewTarget) {
                        View view = ((GenericViewTarget) target3).getView();
                        realViewSizeResolver = ((view instanceof ImageView) && ((scaleType = ((ImageView) view).getScaleType()) == ImageView.ScaleType.CENTER || scaleType == ImageView.ScaleType.MATRIX)) ? SizeResolver.ORIGINAL : new RealViewSizeResolver(view);
                    } else {
                        realViewSizeResolver = SizeResolver.ORIGINAL;
                    }
                    builderNewBuilder$default.sizeResolver = realViewSizeResolver;
                } else {
                    realViewSizeResolver = sizeResolver;
                }
                if (defined.scale == null) {
                    GenericViewTarget genericViewTarget = target3 instanceof GenericViewTarget ? (GenericViewTarget) target3 : null;
                    View view2 = genericViewTarget != null ? genericViewTarget.getView() : null;
                    ImageView imageView = view2 instanceof ImageView ? (ImageView) view2 : null;
                    if (imageView != null) {
                        Bitmap.Config[] configArr = Utils_androidKt.VALID_TRANSFORMATION_CONFIGS;
                        ImageView.ScaleType scaleType2 = imageView.getScaleType();
                        int i3 = scaleType2 == null ? -1 : Utils_androidKt.WhenMappings.$EnumSwitchMapping$1[scaleType2.ordinal()];
                        scale = (i3 == 1 || i3 == 2 || i3 == 3 || i3 == 4) ? Scale.FIT : Scale.FILL;
                    } else {
                        scale = r5.scale;
                    }
                    builderNewBuilder$default.scale = scale;
                }
                if (defined.precision == null) {
                    Precision precision = Precision.INEXACT;
                    if (sizeResolver != null || !Intrinsics.areEqual(realViewSizeResolver, SizeResolver.ORIGINAL)) {
                        if ((target3 instanceof GenericViewTarget) && (realViewSizeResolver instanceof RealViewSizeResolver)) {
                            GenericViewTarget genericViewTarget2 = (GenericViewTarget) target3;
                            if (!(genericViewTarget2.getView() instanceof ImageView) || genericViewTarget2.getView() != ((RealViewSizeResolver) realViewSizeResolver).view) {
                            }
                        }
                        precision = Precision.EXACT;
                    }
                    builderNewBuilder$default.precision = precision;
                }
                imageRequestBuild = builderNewBuilder$default.build();
                r3 = EventListener$Companion$NONE$1.NONE;
                try {
                    if (imageRequestBuild.data.equals(NullRequestData.INSTANCE)) {
                        throw new NullRequestDataException("The request's data is null.");
                    }
                    lifecycleRequestDelegate.start();
                    if (i2 == 0) {
                        anonymousClass32.L$1 = lifecycleRequestDelegate;
                        anonymousClass32.L$2 = imageRequestBuild;
                        anonymousClass32.L$3 = r3;
                        anonymousClass32.I$0 = i2;
                        anonymousClass32.label = 1;
                    }
                    requestDelegate = lifecycleRequestDelegate;
                    eventListener$Companion$NONE$1 = r3;
                    imageRequest2 = imageRequestBuild;
                    imageRequest2.getClass();
                    target = imageRequest2.target;
                    if (target != null) {
                    }
                    eventListener$Companion$NONE$1.getClass();
                    SizeResolver sizeResolver2 = imageRequest2.sizeResolver;
                    anonymousClass32.L$1 = requestDelegate;
                    anonymousClass32.L$2 = imageRequest2;
                    anonymousClass32.L$3 = eventListener$Companion$NONE$1;
                    anonymousClass32.L$4 = null;
                    anonymousClass32.I$0 = i2;
                    anonymousClass32.label = 2;
                    size = sizeResolver2.size(anonymousClass32);
                    if (size != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                } catch (Throwable th) {
                    th = th;
                    r5 = lifecycleRequestDelegate;
                    if (th instanceof CancellationException) {
                        r3.getClass();
                        imageRequestBuild.getClass();
                        throw th;
                    }
                    ErrorResult ErrorResult = UtilsKt.ErrorResult(imageRequestBuild, th);
                    onError(ErrorResult, imageRequestBuild.target, r3);
                    return ErrorResult;
                }
            }
            if (r3 == 1) {
                i2 = anonymousClass32.I$0;
                EventListener$Companion$NONE$1 eventListener$Companion$NONE$14 = anonymousClass32.L$3;
                ImageRequest imageRequest7 = anonymousClass32.L$2;
                requestDelegate = anonymousClass32.L$1;
                ResultKt.throwOnFailure(size);
                eventListener$Companion$NONE$1 = eventListener$Companion$NONE$14;
                imageRequest2 = imageRequest7;
                imageRequest2.getClass();
                target = imageRequest2.target;
                if (target != null) {
                    Image image2 = (Image) imageRequest2.placeholderFactory.invoke(imageRequest2);
                    if (image2 == null) {
                        image2 = (Image) imageRequest2.defaults.placeholderFactory.invoke(imageRequest2);
                    }
                    target.onStart(image2);
                }
                eventListener$Companion$NONE$1.getClass();
                SizeResolver sizeResolver22 = imageRequest2.sizeResolver;
                anonymousClass32.L$1 = requestDelegate;
                anonymousClass32.L$2 = imageRequest2;
                anonymousClass32.L$3 = eventListener$Companion$NONE$1;
                anonymousClass32.L$4 = null;
                anonymousClass32.I$0 = i2;
                anonymousClass32.label = 2;
                size = sizeResolver22.size(anonymousClass32);
                if (size != coroutineSingletons) {
                    imageRequest3 = imageRequest2;
                    eventListener$Companion$NONE$12 = eventListener$Companion$NONE$1;
                    requestDelegate2 = requestDelegate;
                    image = null;
                    imageRequest4 = imageRequest3;
                    int i4 = i2;
                    Size size2 = (Size) size;
                    eventListener$Companion$NONE$12.getClass();
                    CoroutineContext coroutineContext = imageRequest4.interceptorCoroutineContext;
                    imageRequest5 = imageRequest4;
                    RealImageLoader$execute$result$1 realImageLoader$execute$result$1 = new RealImageLoader$execute$result$1((Object) imageRequest5, (Object) this, (Object) size2, (Object) eventListener$Companion$NONE$12, (Object) image, (Continuation) null, (byte) 0);
                    anonymousClass32.L$1 = requestDelegate2;
                    anonymousClass32.L$2 = imageRequest5;
                    anonymousClass32.L$3 = eventListener$Companion$NONE$12;
                    anonymousClass32.L$4 = null;
                    anonymousClass32.I$0 = i4;
                    anonymousClass32.label = 3;
                    objWithContext = AwaitKt.withContext(coroutineContext, realImageLoader$execute$result$1, anonymousClass32);
                    if (objWithContext != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (r3 != 2) {
                if (r3 != 3) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eventListener$Companion$NONE$13 = anonymousClass32.L$3;
                imageRequest6 = anonymousClass32.L$2;
                requestDelegate3 = anonymousClass32.L$1;
                ResultKt.throwOnFailure(size);
                imageResult = (ImageResult) size;
                if (!(imageResult instanceof SuccessResult)) {
                    onSuccess((SuccessResult) imageResult, imageRequest6.target, eventListener$Companion$NONE$13);
                } else {
                    if (!(imageResult instanceof ErrorResult)) {
                        throw new HttpException();
                    }
                    onError((ErrorResult) imageResult, imageRequest6.target, eventListener$Companion$NONE$13);
                }
                requestDelegate3.complete();
                return imageResult;
            }
            i2 = anonymousClass32.I$0;
            Image image3 = anonymousClass32.L$4;
            eventListener$Companion$NONE$12 = anonymousClass32.L$3;
            ImageRequest imageRequest8 = anonymousClass32.L$2;
            RequestDelegate requestDelegate4 = anonymousClass32.L$1;
            try {
                ResultKt.throwOnFailure(size);
                imageRequest3 = imageRequest8;
                image = image3;
                requestDelegate2 = requestDelegate4;
                imageRequest4 = imageRequest3;
                int i42 = i2;
                try {
                    Size size22 = (Size) size;
                    eventListener$Companion$NONE$12.getClass();
                    CoroutineContext coroutineContext2 = imageRequest4.interceptorCoroutineContext;
                    imageRequest5 = imageRequest4;
                    try {
                        RealImageLoader$execute$result$1 realImageLoader$execute$result$12 = new RealImageLoader$execute$result$1((Object) imageRequest5, (Object) this, (Object) size22, (Object) eventListener$Companion$NONE$12, (Object) image, (Continuation) null, (byte) 0);
                        anonymousClass32.L$1 = requestDelegate2;
                        anonymousClass32.L$2 = imageRequest5;
                        anonymousClass32.L$3 = eventListener$Companion$NONE$12;
                        anonymousClass32.L$4 = null;
                        anonymousClass32.I$0 = i42;
                        anonymousClass32.label = 3;
                        objWithContext = AwaitKt.withContext(coroutineContext2, realImageLoader$execute$result$12, anonymousClass32);
                        if (objWithContext != coroutineSingletons) {
                            eventListener$Companion$NONE$13 = eventListener$Companion$NONE$12;
                            requestDelegate3 = requestDelegate2;
                            imageRequest6 = imageRequest5;
                            size = objWithContext;
                            imageResult = (ImageResult) size;
                            if (!(imageResult instanceof SuccessResult)) {
                            }
                            requestDelegate3.complete();
                            return imageResult;
                        }
                        return coroutineSingletons;
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = eventListener$Companion$NONE$12;
                        r5 = requestDelegate2;
                        imageRequestBuild = imageRequest5;
                        try {
                            if (th instanceof CancellationException) {
                            }
                        } finally {
                            r5.complete();
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    imageRequest5 = imageRequest4;
                }
            } catch (Throwable th4) {
                th = th4;
                r3 = eventListener$Companion$NONE$12;
                imageRequestBuild = imageRequest8;
                r5 = requestDelegate4;
                if (th instanceof CancellationException) {
                }
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final RealMemoryCache getMemoryCache() {
        return (RealMemoryCache) this.options.memoryCacheLazy.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onError(ErrorResult errorResult, Target target, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1) {
        ImageRequest imageRequest = errorResult.request;
        Image image = errorResult.image;
        if (target instanceof TransitionTarget) {
            Transition transitionCreate = ((Transition.Factory) UriKt.getExtra(imageRequest, ImageRequests_androidKt.transitionFactoryKey)).create((TransitionTarget) target, errorResult);
            if (!(transitionCreate instanceof NoneTransition)) {
                eventListener$Companion$NONE$1.getClass();
                transitionCreate.transition();
            }
        } else if (target != null) {
            target.onError(image);
        }
        eventListener$Companion$NONE$1.getClass();
        imageRequest.getClass();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSuccess(SuccessResult successResult, Target target, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1) {
        ImageRequest imageRequest = successResult.request;
        Image image = successResult.image;
        if (target instanceof TransitionTarget) {
            Transition transitionCreate = ((Transition.Factory) UriKt.getExtra(imageRequest, ImageRequests_androidKt.transitionFactoryKey)).create((TransitionTarget) target, successResult);
            if (!(transitionCreate instanceof NoneTransition)) {
                eventListener$Companion$NONE$1.getClass();
                transitionCreate.transition();
            }
        } else if (target != null) {
            target.onSuccess(image);
        }
        eventListener$Companion$NONE$1.getClass();
        imageRequest.getClass();
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.RealImageLoader$execute$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Object $request;
        public Object L$0;
        public boolean label;
        public Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Object obj3, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.L$0 = obj2;
            this.$request = obj3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$request;
            switch (b) {
                case 0:
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2((RealImageLoader) this.this$0, (ImageRequest) obj2, continuation, (byte) 0);
                    anonymousClass2.L$0 = obj;
                    return anonymousClass2;
                case 1:
                    AnonymousClass2 anonymousClass22 = new AnonymousClass2((TransitionInstance) this.this$0, (MutableState) obj2, continuation, (byte) 1);
                    anonymousClass22.L$0 = obj;
                    return anonymousClass22;
                case 2:
                    return new AnonymousClass2((AnimateAsState) this.this$0, this.L$0, (AnimationSpec) obj2, continuation, (byte) 2);
                case 3:
                    return new AnonymousClass2((TagPayloadReader) obj2, continuation, (byte) 3);
                case 4:
                    return new AnonymousClass2((MutableInteractionSourceImpl) this.L$0, (PressInteraction.Cancel) this.this$0, (DisposableHandle) obj2, continuation, (byte) 4, false);
                case 5:
                    return new AnonymousClass2((MutableInteractionSourceImpl) this.L$0, (FocusInteraction) this.this$0, (DisposableHandle) obj2, continuation, (byte) 5, false);
                case 6:
                    return new AnonymousClass2((Function2) this.this$0, this.L$0, (CoroutineScope) obj2, continuation, (byte) 6);
                case 7:
                    AnonymousClass2 anonymousClass23 = new AnonymousClass2((Function0) this.this$0, (Function2) obj2, continuation, (byte) 7);
                    anonymousClass23.L$0 = obj;
                    return anonymousClass23;
                case 8:
                    AnonymousClass2 anonymousClass24 = new AnonymousClass2((Function3) this.this$0, (NodeChain) obj2, continuation, (byte) 8);
                    anonymousClass24.L$0 = obj;
                    return anonymousClass24;
                case 9:
                    AnonymousClass2 anonymousClass25 = new AnonymousClass2((Function4) this.this$0, (NodeChain) obj2, continuation, (byte) 9);
                    anonymousClass25.L$0 = obj;
                    return anonymousClass25;
                case 10:
                    AnonymousClass2 anonymousClass26 = new AnonymousClass2((DefaultScrollableState) this.this$0, (Function2) obj2, continuation, (byte) 10);
                    anonymousClass26.L$0 = obj;
                    return anonymousClass26;
                case 11:
                    return new AnonymousClass2((DefaultScrollableState) this.L$0, (MutatePriority) this.this$0, (Function2) obj2, continuation, (byte) 11, false);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    AnonymousClass2 anonymousClass27 = new AnonymousClass2((InnerTube$feedback$2) this.this$0, (ScrollingLogic) obj2, continuation, (byte) 12);
                    anonymousClass27.L$0 = obj;
                    return anonymousClass27;
                case 13:
                    AnonymousClass2 anonymousClass28 = new AnonymousClass2((ScrollingLogic) this.this$0, (Function2) obj2, continuation, (byte) 13);
                    anonymousClass28.L$0 = obj;
                    return anonymousClass28;
                case 14:
                    return new AnonymousClass2((TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1) this.L$0, (PressGestureScopeImpl) this.this$0, (PointerInputChange) obj2, continuation, (byte) 14, false);
                case 15:
                    return new AnonymousClass2((LazyLayoutItemAnimation) this.L$0, (FiniteAnimationSpec) this.this$0, (GraphicsLayer) obj2, continuation, (byte) 15, false);
                case 16:
                    return new AnonymousClass2((BringIntoViewResponderNode) this.L$0, (NodeCoordinator) this.this$0, (ComponentRegistry$Builder$$ExternalSyntheticLambda2) obj2, continuation, (byte) 16, false);
                case 17:
                    AnonymousClass2 anonymousClass29 = new AnonymousClass2((State) this.this$0, (Animatable) obj2, continuation, (byte) 17);
                    anonymousClass29.L$0 = obj;
                    return anonymousClass29;
                case 18:
                    AnonymousClass2 anonymousClass210 = new AnonymousClass2((InteractionSource) this.this$0, (FloatingActionButtonElevationAnimatable) obj2, continuation, (byte) 18);
                    anonymousClass210.L$0 = obj;
                    return anonymousClass210;
                case 19:
                    return new AnonymousClass2((PointerInputScope) this.L$0, (MutableInteractionSourceImpl) this.this$0, (SliderState) obj2, continuation, (byte) 19, false);
                case 20:
                    return new AnonymousClass2((FocusStateImpl) this.L$0, (MutableState) this.this$0, (TooltipStateImpl) obj2, continuation, (byte) 20, false);
                case 21:
                    AnonymousClass2 anonymousClass211 = new AnonymousClass2((Recomposer$runRecomposeAndApplyChanges$2) this.this$0, (MonotonicFrameClock) obj2, continuation, (byte) 21);
                    anonymousClass211.L$0 = obj;
                    return anonymousClass211;
                case 22:
                    return new AnonymousClass2((BufferedChannel) obj2, continuation, (byte) 22);
                case 23:
                    AnonymousClass2 anonymousClass212 = new AnonymousClass2((DataStoreImpl) this.this$0, (Function2) obj2, continuation, (byte) 23);
                    anonymousClass212.L$0 = obj;
                    return anonymousClass212;
                case 24:
                    AnonymousClass2 anonymousClass213 = new AnonymousClass2((Lifecycle) this.this$0, (SimpleActor$offer$2) obj2, continuation, (byte) 24);
                    anonymousClass213.L$0 = obj;
                    return anonymousClass213;
                case 25:
                    AnonymousClass2 anonymousClass214 = new AnonymousClass2((Lifecycle) this.this$0, (Flow) obj2, continuation, (byte) 25);
                    anonymousClass214.L$0 = obj;
                    return anonymousClass214;
                case 26:
                    return new AnonymousClass2((SeekableTransitionState) this.L$0, (MutableState) this.this$0, (ParcelableSnapshotMutableFloatState) obj2, continuation, (byte) 26, false);
                case 27:
                    return new AnonymousClass2((Ref$ObjectRef) this.this$0, (Pool) obj2, continuation, (byte) 27);
                case 28:
                    AnonymousClass2 anonymousClass215 = new AnonymousClass2((CompletableDeferredImpl) this.this$0, (Function2) obj2, continuation, (byte) 28);
                    anonymousClass215.L$0 = obj;
                    return anonymousClass215;
                default:
                    AnonymousClass2 anonymousClass216 = new AnonymousClass2((String) obj2, continuation, (byte) 29);
                    anonymousClass216.L$0 = obj;
                    return anonymousClass216;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            switch (b) {
                case 0:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 1:
                    return ((AnonymousClass2) create((ProduceStateScopeImpl) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 2:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 3:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 4:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 5:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 6:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 7:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 8:
                    return ((AnonymousClass2) create((DefaultDraggableAnchors) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 9:
                    return ((AnonymousClass2) create((Pair) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 10:
                    return ((AnonymousClass2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 11:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    return ((AnonymousClass2) create((ScrollingLogic$nestedScrollScope$1) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 13:
                    return ((AnonymousClass2) create((ScrollScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 14:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 15:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 16:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 17:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 18:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 19:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 20:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 21:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 22:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 23:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 24:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 25:
                    return ((AnonymousClass2) create((ProduceStateScopeImpl) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 26:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 27:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                case 28:
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(unit);
                default:
                    return ((AnonymousClass2) create((QuickJs) obj, (Continuation) obj2)).invokeSuspend(unit);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:119:0x027b  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x0285 A[Catch: all -> 0x0259, TryCatch #6 {all -> 0x0259, blocks: (B:110:0x0253, B:120:0x027d, B:122:0x0285, B:123:0x0294, B:130:0x02a4, B:117:0x026f, B:132:0x02a7, B:134:0x02ac, B:135:0x02ad, B:116:0x026a, B:124:0x0295, B:126:0x029b), top: B:441:0x0247, inners: #7 }] */
        /* JADX WARN: Removed duplicated region for block: B:136:0x02ae  */
        /* JADX WARN: Removed duplicated region for block: B:231:0x04c0  */
        /* JADX WARN: Removed duplicated region for block: B:235:0x04cc  */
        /* JADX WARN: Removed duplicated region for block: B:237:0x04cf  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
        /* JADX WARN: Type inference failed for: r3v0 */
        /* JADX WARN: Type inference failed for: r3v41, types: [kotlinx.coroutines.channels.ReceiveChannel] */
        /* JADX WARN: Type inference failed for: r3v43, types: [kotlinx.coroutines.channels.BufferedChannel] */
        /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r3v45, types: [kotlinx.coroutines.channels.ReceiveChannel] */
        /* JADX WARN: Type inference failed for: r3v69 */
        /* JADX WARN: Type inference failed for: r3v70 */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x0279 -> B:120:0x027d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            MutexImpl mutexImpl;
            Object result;
            BufferedChannel.BufferedChannelIterator bufferedChannelIterator;
            Object objHasNext;
            Object obj2;
            boolean z;
            Object objCoroutineScope;
            Object objAcquire;
            Ref$ObjectRef ref$ObjectRef;
            Deferred deferred;
            Deferred deferred2;
            Object objInvoke;
            Throwable thM1866exceptionOrNullimpl;
            Object objEvaluateInternal;
            byte b = 3;
            byte b2 = 0;
            ?? r3 = 2;
            char c = 2;
            char c2 = 2;
            char c3 = 2;
            char c4 = 2;
            byte b3 = 1;
            Continuation continuation = null;
            switch (this.$r8$classId) {
                case 0:
                    ImageRequest imageRequest = (ImageRequest) this.$request;
                    RealImageLoader realImageLoader = (RealImageLoader) this.this$0;
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z2 = this.label;
                    if (z2) {
                        if (z2) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    Deferred job = UriKt.getDisposable(imageRequest, AwaitKt.async$default(coroutineScope, (CoroutineContext) realImageLoader.options.mainCoroutineContextLazy.getValue(), new RealImageLoader$enqueue$job$1(realImageLoader, imageRequest, continuation, b3), 2)).getJob();
                    this.L$0 = null;
                    this.label = true;
                    Object objAwait = job.await(this);
                    return objAwait == coroutineSingletons ? coroutineSingletons : objAwait;
                case 1:
                    TransitionInstance transitionInstance = (TransitionInstance) this.this$0;
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z3 = this.label;
                    if (!z3) {
                        ResultKt.throwOnFailure(obj);
                        ProduceStateScopeImpl produceStateScopeImpl = (ProduceStateScopeImpl) this.L$0;
                        SafeFlow safeFlowSnapshotFlow = Stack.snapshotFlow(new SliderState$$ExternalSyntheticLambda0(c, transitionInstance));
                        FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$1 = new FlowKt__LimitKt$take$2$1(produceStateScopeImpl, transitionInstance, (MutableState) this.$request, b3);
                        this.label = true;
                        if (safeFlowSnapshotFlow.collect(flowKt__LimitKt$take$2$1, this) == coroutineSingletons2) {
                            return coroutineSingletons2;
                        }
                    } else {
                        if (!z3) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 2:
                    AnimateAsState animateAsState = (AnimateAsState) this.this$0;
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z4 = this.label;
                    if (!z4) {
                        ResultKt.throwOnFailure(obj);
                        Animatable animatable = animateAsState.animatable;
                        Object obj3 = this.L$0;
                        AnimationSpec animationSpec = (AnimationSpec) this.$request;
                        this.label = true;
                        if (Animatable.animateTo$default(animatable, obj3, animationSpec, null, null, this, 12) == coroutineSingletons3) {
                            return coroutineSingletons3;
                        }
                    } else {
                        if (!z4) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    animateAsState.getClass();
                    return Unit.INSTANCE;
                case 3:
                    TagPayloadReader tagPayloadReader = (TagPayloadReader) this.$request;
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.label;
                    if (!z5) {
                        ResultKt.throwOnFailure(obj);
                        SeekableTransitionState seekableTransitionState = (SeekableTransitionState) tagPayloadReader;
                        SnapshotStateObserver snapshotStateObserver = seekableTransitionState.snapshotStateObserver;
                        if (snapshotStateObserver != null) {
                            snapshotStateObserver.observeReads(seekableTransitionState, ArcSplineKt.SeekableTransitionStateTotalDurationChanged, seekableTransitionState.recalculateTotalDurationNanos);
                        }
                        MutexImpl mutexImpl2 = seekableTransitionState.compositionContinuationMutex;
                        this.L$0 = mutexImpl2;
                        this.this$0 = tagPayloadReader;
                        this.label = true;
                        if (mutexImpl2.lock(this) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        mutexImpl = mutexImpl2;
                    } else {
                        if (!z5) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        tagPayloadReader = (TagPayloadReader) this.this$0;
                        mutexImpl = (MutexImpl) this.L$0;
                        ResultKt.throwOnFailure(obj);
                    }
                    try {
                        ((SeekableTransitionState) tagPayloadReader).composedTargetState = ((SeekableTransitionState) tagPayloadReader).targetState$delegate.getValue();
                        CancellableContinuationImpl cancellableContinuationImpl = ((SeekableTransitionState) tagPayloadReader).compositionContinuation;
                        if (cancellableContinuationImpl != null) {
                            cancellableContinuationImpl.resumeWith(((SeekableTransitionState) tagPayloadReader).targetState$delegate.getValue());
                        }
                        ((SeekableTransitionState) tagPayloadReader).compositionContinuation = null;
                        mutexImpl.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        mutexImpl.unlock(null);
                        throw th;
                    }
                case 4:
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z6 = this.label;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        MutableInteractionSourceImpl mutableInteractionSourceImpl = (MutableInteractionSourceImpl) this.L$0;
                        PressInteraction.Cancel cancel = (PressInteraction.Cancel) this.this$0;
                        this.label = true;
                        if (mutableInteractionSourceImpl.emit(cancel, this) == coroutineSingletons5) {
                            return coroutineSingletons5;
                        }
                    } else {
                        if (!z6) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    DisposableHandle disposableHandle = (DisposableHandle) this.$request;
                    if (disposableHandle != null) {
                        disposableHandle.dispose();
                    }
                    return Unit.INSTANCE;
                case 5:
                    CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z7 = this.label;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        MutableInteractionSourceImpl mutableInteractionSourceImpl2 = (MutableInteractionSourceImpl) this.L$0;
                        FocusInteraction focusInteraction = (FocusInteraction) this.this$0;
                        this.label = true;
                        if (mutableInteractionSourceImpl2.emit(focusInteraction, this) == coroutineSingletons6) {
                            return coroutineSingletons6;
                        }
                    } else {
                        if (!z7) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    DisposableHandle disposableHandle2 = (DisposableHandle) this.$request;
                    if (disposableHandle2 != null) {
                        disposableHandle2.dispose();
                    }
                    return Unit.INSTANCE;
                case 6:
                    CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z8 = this.label;
                    if (!z8) {
                        ResultKt.throwOnFailure(obj);
                        Function2 function2 = (Function2) this.this$0;
                        Object obj4 = this.L$0;
                        this.label = true;
                        if (function2.invoke(obj4, this) == coroutineSingletons7) {
                            return coroutineSingletons7;
                        }
                    } else {
                        if (!z8) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    AwaitKt.cancel((CoroutineScope) this.$request, new AnchoredDragFinishedSignal());
                    return Unit.INSTANCE;
                case 7:
                    CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z9 = this.label;
                    if (!z9) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
                        SafeFlow safeFlowSnapshotFlow2 = Stack.snapshotFlow((Function0) this.this$0);
                        FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$12 = new FlowKt__LimitKt$take$2$1((Object) ref$ObjectRef2, (Object) coroutineScope2, this.$request, (byte) c2);
                        this.label = true;
                        if (safeFlowSnapshotFlow2.collect(flowKt__LimitKt$take$2$12, this) == coroutineSingletons8) {
                            return coroutineSingletons8;
                        }
                    } else {
                        if (!z9) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 8:
                    CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z10 = this.label;
                    if (!z10) {
                        ResultKt.throwOnFailure(obj);
                        DefaultDraggableAnchors defaultDraggableAnchors = (DefaultDraggableAnchors) this.L$0;
                        Function3 function3 = (Function3) this.this$0;
                        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$1 = (AnchoredDraggableState$anchoredDragScope$1) ((NodeChain) this.$request).cachedDiffer;
                        this.label = true;
                        if (function3.invoke(anchoredDraggableState$anchoredDragScope$1, defaultDraggableAnchors, this) == coroutineSingletons9) {
                            return coroutineSingletons9;
                        }
                    } else {
                        if (!z10) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 9:
                    CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z11 = this.label;
                    if (!z11) {
                        ResultKt.throwOnFailure(obj);
                        Pair pair = (Pair) this.L$0;
                        DefaultDraggableAnchors defaultDraggableAnchors2 = (DefaultDraggableAnchors) pair.first;
                        Object obj5 = pair.second;
                        Function4 function4 = (Function4) this.this$0;
                        AnchoredDraggableState$anchoredDragScope$1 anchoredDraggableState$anchoredDragScope$12 = (AnchoredDraggableState$anchoredDragScope$1) ((NodeChain) this.$request).cachedDiffer;
                        this.label = true;
                        if (function4.invoke(anchoredDraggableState$anchoredDragScope$12, defaultDraggableAnchors2, obj5, this) == coroutineSingletons10) {
                            return coroutineSingletons10;
                        }
                    } else {
                        if (!z11) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 10:
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState = ((DefaultScrollableState) this.this$0).isScrollingState;
                    CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z12 = this.label;
                    try {
                        if (!z12) {
                            ResultKt.throwOnFailure(obj);
                            ScrollScope scrollScope = (ScrollScope) this.L$0;
                            parcelableSnapshotMutableState.setValue(Boolean.TRUE);
                            Function2 function22 = (Function2) this.$request;
                            this.label = true;
                            if (function22.invoke(scrollScope, this) == coroutineSingletons11) {
                                return coroutineSingletons11;
                            }
                        } else {
                            if (!z12) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        parcelableSnapshotMutableState.setValue(Boolean.FALSE);
                        throw th2;
                    }
                case 11:
                    CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z13 = this.label;
                    if (!z13) {
                        ResultKt.throwOnFailure(obj);
                        DefaultScrollableState defaultScrollableState = (DefaultScrollableState) this.L$0;
                        MutatorMutex mutatorMutex = defaultScrollableState.scrollMutex;
                        DefaultScrollableState$scrollScope$1 defaultScrollableState$scrollScope$1 = defaultScrollableState.scrollScope;
                        MutatePriority mutatePriority = (MutatePriority) this.this$0;
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(defaultScrollableState, (Function2) this.$request, continuation, (byte) 10);
                        this.label = true;
                        mutatorMutex.getClass();
                        if (AwaitKt.coroutineScope(new QuickJs.AnonymousClass3(mutatePriority, mutatorMutex, anonymousClass2, defaultScrollableState$scrollScope$1, null, (byte) 1), this) == coroutineSingletons12) {
                            return coroutineSingletons12;
                        }
                    } else {
                        if (!z13) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case DictionaryEntry.PRONUNCIATION /* 12 */:
                    CoroutineSingletons coroutineSingletons13 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z14 = this.label;
                    if (!z14) {
                        ResultKt.throwOnFailure(obj);
                        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$1 = (ScrollingLogic$nestedScrollScope$1) this.L$0;
                        InnerTube$feedback$2 innerTube$feedback$2 = (InnerTube$feedback$2) this.this$0;
                        BackHandlerKt$$ExternalSyntheticLambda2 backHandlerKt$$ExternalSyntheticLambda2 = new BackHandlerKt$$ExternalSyntheticLambda2(scrollingLogic$nestedScrollScope$1, (ScrollingLogic) this.$request, (byte) 16);
                        this.label = true;
                        if (innerTube$feedback$2.invoke(backHandlerKt$$ExternalSyntheticLambda2, this) == coroutineSingletons13) {
                            return coroutineSingletons13;
                        }
                    } else {
                        if (!z14) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 13:
                    CoroutineSingletons coroutineSingletons14 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z15 = this.label;
                    if (!z15) {
                        ResultKt.throwOnFailure(obj);
                        ScrollScope scrollScope2 = (ScrollScope) this.L$0;
                        ScrollingLogic scrollingLogic = (ScrollingLogic) this.this$0;
                        scrollingLogic.outerStateScope = scrollScope2;
                        Function2 function23 = (Function2) this.$request;
                        ScrollingLogic$nestedScrollScope$1 scrollingLogic$nestedScrollScope$12 = scrollingLogic.nestedScrollScope;
                        this.label = true;
                        if (function23.invoke(scrollingLogic$nestedScrollScope$12, this) == coroutineSingletons14) {
                            return coroutineSingletons14;
                        }
                    } else {
                        if (!z15) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 14:
                    Unit unit = Unit.INSTANCE;
                    CoroutineSingletons coroutineSingletons15 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z16 = this.label;
                    if (!z16) {
                        ResultKt.throwOnFailure(obj);
                        TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1 anonymousClass1 = (TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1) this.L$0;
                        PressGestureScopeImpl pressGestureScopeImpl = (PressGestureScopeImpl) this.this$0;
                        long j = ((PointerInputChange) this.$request).position;
                        this.label = true;
                        TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1 anonymousClass12 = new TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1.AnonymousClass1(anonymousClass1.$scope, anonymousClass1.$pressedInteraction, anonymousClass1.$interactionSource, this);
                        anonymousClass12.L$0 = pressGestureScopeImpl;
                        anonymousClass12.J$0 = j;
                        if (anonymousClass12.invokeSuspend(unit) == coroutineSingletons15) {
                            return coroutineSingletons15;
                        }
                    } else {
                        if (!z16) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return unit;
                case 15:
                    LazyLayoutItemAnimation lazyLayoutItemAnimation = (LazyLayoutItemAnimation) this.L$0;
                    ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = lazyLayoutItemAnimation.isDisappearanceAnimationInProgress$delegate;
                    CoroutineSingletons coroutineSingletons16 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z17 = this.label;
                    try {
                        if (!z17) {
                            ResultKt.throwOnFailure(obj);
                            Animatable animatable2 = lazyLayoutItemAnimation.visibilityAnimation;
                            Float f = new Float(CropImageView.DEFAULT_ASPECT_RATIO);
                            FiniteAnimationSpec finiteAnimationSpec = (FiniteAnimationSpec) this.this$0;
                            LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 = new LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0((GraphicsLayer) this.$request, lazyLayoutItemAnimation, b3);
                            this.label = true;
                            if (Animatable.animateTo$default(animatable2, f, finiteAnimationSpec, null, lazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0, this, 4) == coroutineSingletons16) {
                                return coroutineSingletons16;
                            }
                        } else {
                            if (!z17) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        lazyLayoutItemAnimation.isDisappearanceAnimationFinished$delegate.setValue(Boolean.TRUE);
                        parcelableSnapshotMutableState2.setValue(Boolean.FALSE);
                        return Unit.INSTANCE;
                    } catch (Throwable th3) {
                        parcelableSnapshotMutableState2.setValue(Boolean.FALSE);
                        throw th3;
                    }
                case 16:
                    Unit unit2 = Unit.INSTANCE;
                    BringIntoViewResponderNode bringIntoViewResponderNode = (BringIntoViewResponderNode) this.L$0;
                    CoroutineSingletons coroutineSingletons17 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z18 = this.label;
                    if (!z18) {
                        ResultKt.throwOnFailure(obj);
                        ContentInViewNode contentInViewNode = bringIntoViewResponderNode.responder;
                        BringIntoViewResponderNode$bringIntoView$2$1$1 bringIntoViewResponderNode$bringIntoView$2$1$1 = new BringIntoViewResponderNode$bringIntoView$2$1$1(bringIntoViewResponderNode, (NodeCoordinator) this.this$0, (ComponentRegistry$Builder$$ExternalSyntheticLambda2) this.$request);
                        this.label = true;
                        contentInViewNode.getClass();
                        Rect rect = (Rect) bringIntoViewResponderNode$bringIntoView$2$1$1.invoke();
                        if (rect == null || ContentInViewNode.m57isMaxVisibleEQwtKw$default(contentInViewNode, rect, 0L, 0L, 3)) {
                            result = unit2;
                            if (result == coroutineSingletons17) {
                                return coroutineSingletons17;
                            }
                        } else {
                            CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(1, Okio__OkioKt.intercepted(this));
                            cancellableContinuationImpl2.initCancellability();
                            ContentInViewNode.Request request = new ContentInViewNode.Request(bringIntoViewResponderNode$bringIntoView$2$1$1, cancellableContinuationImpl2);
                            LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo = contentInViewNode.bringIntoViewRequests;
                            MutableVector mutableVector = lazyLayoutBeyondBoundsInfo.beyondBoundsItems;
                            Rect rect2 = (Rect) bringIntoViewResponderNode$bringIntoView$2$1$1.invoke();
                            if (rect2 == null) {
                                cancellableContinuationImpl2.resumeWith(unit2);
                            } else {
                                cancellableContinuationImpl2.invokeOnCancellation(new BackHandlerKt$$ExternalSyntheticLambda2(lazyLayoutBeyondBoundsInfo, request, (byte) 15));
                                IntRange intRangeUntil = UuidKt.until(0, mutableVector.size);
                                int i = intRangeUntil.first;
                                int i2 = intRangeUntil.last;
                                if (i <= i2) {
                                    while (true) {
                                        Rect rect3 = (Rect) ((ContentInViewNode.Request) mutableVector.content[i2]).currentBounds.invoke();
                                        if (rect3 != null) {
                                            Rect rectIntersect = rect2.intersect(rect3);
                                            if (rectIntersect.equals(rect2)) {
                                                mutableVector.add(i2 + 1, request);
                                            } else if (!rectIntersect.equals(rect3)) {
                                                CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                                                int i3 = mutableVector.size - 1;
                                                if (i3 <= i2) {
                                                    while (true) {
                                                        ((ContentInViewNode.Request) mutableVector.content[i2]).continuation.cancel(cancellationException);
                                                        if (i3 != i2) {
                                                            i3++;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        if (i2 != i) {
                                            i2--;
                                        }
                                    }
                                    if (!contentInViewNode.isAnimationRunning) {
                                        contentInViewNode.m60launchAnimationgyyYBs(0L);
                                    }
                                } else {
                                    mutableVector.add(0, request);
                                    if (!contentInViewNode.isAnimationRunning) {
                                    }
                                }
                            }
                            result = cancellableContinuationImpl2.getResult();
                            if (result != coroutineSingletons17) {
                            }
                            if (result == coroutineSingletons17) {
                            }
                        }
                    } else {
                        if (!z18) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return unit2;
                case 17:
                    CoroutineSingletons coroutineSingletons18 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z19 = this.label;
                    if (!z19) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                        SafeFlow safeFlowSnapshotFlow3 = Stack.snapshotFlow(new MainActivity$$ExternalSyntheticLambda22((State) this.this$0, c4));
                        HomeViewModel$2$1 homeViewModel$2$1 = new HomeViewModel$2$1((Animatable) this.$request, coroutineScope3, c3);
                        this.label = true;
                        if (safeFlowSnapshotFlow3.collect(homeViewModel$2$1, this) == coroutineSingletons18) {
                            return coroutineSingletons18;
                        }
                    } else {
                        if (!z19) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 18:
                    CoroutineSingletons coroutineSingletons19 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z20 = this.label;
                    if (!z20) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope4 = (CoroutineScope) this.L$0;
                        ArrayList arrayList = new ArrayList();
                        Flow interactions = ((InteractionSource) this.this$0).getInteractions();
                        FlowKt__LimitKt$take$2$1 flowKt__LimitKt$take$2$13 = new FlowKt__LimitKt$take$2$1(arrayList, coroutineScope4, (FloatingActionButtonElevationAnimatable) this.$request, b);
                        this.label = true;
                        if (interactions.collect(flowKt__LimitKt$take$2$13, this) == coroutineSingletons19) {
                            return coroutineSingletons19;
                        }
                    } else {
                        if (!z20) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 19:
                    SliderState sliderState = (SliderState) this.$request;
                    CoroutineSingletons coroutineSingletons20 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z21 = this.label;
                    if (!z21) {
                        ResultKt.throwOnFailure(obj);
                        PointerInputScope pointerInputScope = (PointerInputScope) this.L$0;
                        SliderKt$sliderTapModifier$1$1$1 sliderKt$sliderTapModifier$1$1$1 = new SliderKt$sliderTapModifier$1$1$1((MutableInteractionSourceImpl) this.this$0, sliderState, null);
                        SliderKt$$ExternalSyntheticLambda5 sliderKt$$ExternalSyntheticLambda5 = new SliderKt$$ExternalSyntheticLambda5(sliderState, b);
                        this.label = true;
                        if (TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, sliderKt$sliderTapModifier$1$1$1, sliderKt$$ExternalSyntheticLambda5, this, 3) == coroutineSingletons20) {
                            return coroutineSingletons20;
                        }
                    } else {
                        if (!z21) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 20:
                    FocusStateImpl focusStateImpl = (FocusStateImpl) this.L$0;
                    TooltipStateImpl tooltipStateImpl = (TooltipStateImpl) this.$request;
                    MutableState mutableState = (MutableState) this.this$0;
                    CoroutineSingletons coroutineSingletons21 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z22 = this.label;
                    if (!z22) {
                        ResultKt.throwOnFailure(obj);
                        if (focusStateImpl.isFocused()) {
                            mutableState.setValue(Boolean.TRUE);
                            MutatePriority mutatePriority2 = MutatePriority.PreventUserInput;
                            this.label = true;
                            if (tooltipStateImpl.show(mutatePriority2, this) == coroutineSingletons21) {
                                return coroutineSingletons21;
                            }
                        }
                    } else {
                        if (!z22) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    if (((Boolean) mutableState.getValue()).booleanValue() && tooltipStateImpl.isVisible() && !focusStateImpl.isFocused()) {
                        mutableState.setValue(Boolean.FALSE);
                        tooltipStateImpl.dismiss();
                    }
                    return Unit.INSTANCE;
                case 21:
                    CoroutineSingletons coroutineSingletons22 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z23 = this.label;
                    if (z23) {
                        if (z23) {
                            ResultKt.throwOnFailure(obj);
                            return Unit.INSTANCE;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope5 = (CoroutineScope) this.L$0;
                    Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = (Recomposer$runRecomposeAndApplyChanges$2) this.this$0;
                    MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) this.$request;
                    this.label = true;
                    recomposer$runRecomposeAndApplyChanges$2.invoke(coroutineScope5, monotonicFrameClock, this);
                    return coroutineSingletons22;
                case 22:
                    CoroutineSingletons coroutineSingletons23 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z24 = this.label;
                    try {
                        if (!z24) {
                            ResultKt.throwOnFailure(obj);
                            r3 = (BufferedChannel) this.$request;
                            bufferedChannelIterator = new BufferedChannel.BufferedChannelIterator();
                            this.L$0 = r3;
                            this.this$0 = bufferedChannelIterator;
                            this.label = true;
                            objHasNext = bufferedChannelIterator.hasNext(this);
                            obj2 = bufferedChannelIterator;
                            r3 = r3;
                            if (objHasNext == coroutineSingletons23) {
                            }
                            if (((Boolean) objHasNext).booleanValue()) {
                            }
                        } else {
                            if (!z24) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            Object obj6 = (ChannelIterator) this.this$0;
                            ReceiveChannel receiveChannel = (ReceiveChannel) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            objHasNext = obj;
                            obj2 = obj6;
                            r3 = receiveChannel;
                            if (((Boolean) objHasNext).booleanValue()) {
                                bufferedChannelIterator = (BufferedChannel.BufferedChannelIterator) obj2;
                                GlobalSnapshotManager.sent.set(false);
                                synchronized (SnapshotKt.lock) {
                                    MutableScatterSet mutableScatterSet = SnapshotKt.globalSnapshot.modified;
                                    z = mutableScatterSet != null && mutableScatterSet.isNotEmpty();
                                }
                                if (z) {
                                    SnapshotKt.advanceGlobalSnapshot();
                                }
                                this.L$0 = r3;
                                this.this$0 = bufferedChannelIterator;
                                this.label = true;
                                objHasNext = bufferedChannelIterator.hasNext(this);
                                obj2 = bufferedChannelIterator;
                                r3 = r3;
                                if (objHasNext == coroutineSingletons23) {
                                    return coroutineSingletons23;
                                }
                                if (((Boolean) objHasNext).booleanValue()) {
                                    r3.cancel(null);
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CharsKt.cancelConsumed(r3, th4);
                            throw th5;
                        }
                    }
                    break;
                case 23:
                    DataStoreImpl dataStoreImpl = (DataStoreImpl) this.this$0;
                    CoroutineSingletons coroutineSingletons24 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z25 = this.label;
                    if (z25) {
                        if (z25) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope6 = (CoroutineScope) this.L$0;
                    CompletableDeferredImpl completableDeferredImplCompletableDeferred$default = AwaitKt.CompletableDeferred$default();
                    androidx.datastore.core.State currentState = dataStoreImpl.inMemoryCache.getCurrentState();
                    if (currentState instanceof Data) {
                        currentState = new NoValueDataState(((Data) currentState).version);
                    }
                    Message$Update message$Update = new Message$Update((Function2) this.$request, completableDeferredImplCompletableDeferred$default, currentState, coroutineScope6.getCoroutineContext());
                    Dispatcher dispatcher = dataStoreImpl.writeActor;
                    Object objMo1712trySendJP2dKIU = ((BufferedChannel) dispatcher.runningAsyncCalls).mo1712trySendJP2dKIU(message$Update);
                    if (objMo1712trySendJP2dKIU instanceof ChannelResult.Closed) {
                        Throwable thM1902exceptionOrNullimpl = ChannelResult.m1902exceptionOrNullimpl(objMo1712trySendJP2dKIU);
                        if (thM1902exceptionOrNullimpl == null) {
                            throw new ClosedSendChannelException("Channel was closed normally");
                        }
                        throw thM1902exceptionOrNullimpl;
                    }
                    if (objMo1712trySendJP2dKIU instanceof ChannelResult.Failed) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("Check failed.");
                        return null;
                    }
                    if (((AtomicInteger) ((AtomicInt) dispatcher.runningSyncCalls).delegate).getAndIncrement() == 0) {
                        AwaitKt.launch$default((CoroutineScope) dispatcher.executorServiceOrNull, null, null, new SimpleActor$offer$2(dispatcher, continuation, b2), 3);
                    }
                    this.label = true;
                    Object objAwaitInternal = completableDeferredImplCompletableDeferred$default.awaitInternal(this);
                    return objAwaitInternal == coroutineSingletons24 ? coroutineSingletons24 : objAwaitInternal;
                case 24:
                    CoroutineSingletons coroutineSingletons25 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z26 = this.label;
                    if (!z26) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope7 = (CoroutineScope) this.L$0;
                        DefaultScheduler defaultScheduler = Dispatchers.Default;
                        HandlerContext handlerContext = MainDispatcherLoader.dispatcher.immediate;
                        QueueMenuKt$QueueMenu$7$1$1$1 queueMenuKt$QueueMenu$7$1$1$1 = new QueueMenuKt$QueueMenu$7$1$1$1((Lifecycle) this.this$0, coroutineScope7, (SimpleActor$offer$2) this.$request, (Continuation) null);
                        this.label = true;
                        if (AwaitKt.withContext(handlerContext, queueMenuKt$QueueMenu$7$1$1$1, this) == coroutineSingletons25) {
                            return coroutineSingletons25;
                        }
                    } else {
                        if (!z26) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 25:
                    Unit unit3 = Unit.INSTANCE;
                    CoroutineSingletons coroutineSingletons26 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z27 = this.label;
                    if (!z27) {
                        ResultKt.throwOnFailure(obj);
                        ProduceStateScopeImpl produceStateScopeImpl2 = (ProduceStateScopeImpl) this.L$0;
                        Lifecycle lifecycle = (Lifecycle) this.this$0;
                        SimpleActor$offer$2 simpleActor$offer$2 = new SimpleActor$offer$2((Flow) this.$request, produceStateScopeImpl2, continuation, (byte) 8);
                        this.label = true;
                        if (((LifecycleRegistry) lifecycle).state == Lifecycle.State.DESTROYED || (objCoroutineScope = AwaitKt.coroutineScope(new AnonymousClass2(lifecycle, simpleActor$offer$2, continuation, (byte) 24), this)) != coroutineSingletons26) {
                            objCoroutineScope = unit3;
                        }
                        if (objCoroutineScope == coroutineSingletons26) {
                            return coroutineSingletons26;
                        }
                    } else {
                        if (!z27) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return unit3;
                case 26:
                    MutableState mutableState2 = (MutableState) this.this$0;
                    CoroutineSingletons coroutineSingletons27 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z28 = this.label;
                    if (!z28) {
                        ResultKt.throwOnFailure(obj);
                        NavBackStackEntry navBackStackEntry = (NavBackStackEntry) ((List) mutableState2.getValue()).get(((List) mutableState2.getValue()).size() - 2);
                        SeekableTransitionState seekableTransitionState2 = (SeekableTransitionState) this.L$0;
                        float floatValue = ((ParcelableSnapshotMutableFloatState) this.$request).getFloatValue();
                        this.label = true;
                        if (seekableTransitionState2.seekTo(floatValue, navBackStackEntry, this) == coroutineSingletons27) {
                            return coroutineSingletons27;
                        }
                    } else {
                        if (!z28) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                case 27:
                    CoroutineSingletons coroutineSingletons28 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z29 = this.label;
                    if (!z29) {
                        ResultKt.throwOnFailure(obj);
                        Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) this.this$0;
                        Pool pool = (Pool) this.$request;
                        this.L$0 = ref$ObjectRef3;
                        this.label = true;
                        objAcquire = pool.acquire(this);
                        if (objAcquire == coroutineSingletons28) {
                            return coroutineSingletons28;
                        }
                        ref$ObjectRef = ref$ObjectRef3;
                    } else {
                        if (!z29) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ref$ObjectRef = (Ref$ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAcquire = obj;
                    }
                    ref$ObjectRef.element = objAcquire;
                    return Unit.INSTANCE;
                case 28:
                    CoroutineSingletons coroutineSingletons29 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z30 = this.label;
                    if (!z30) {
                        ResultKt.throwOnFailure(obj);
                        CoroutineScope coroutineScope8 = (CoroutineScope) this.L$0;
                        deferred = (CompletableDeferredImpl) this.this$0;
                        Function2 function24 = (Function2) this.$request;
                        try {
                            this.L$0 = deferred;
                            this.label = true;
                            objInvoke = function24.invoke(coroutineScope8, this);
                            if (objInvoke == coroutineSingletons29) {
                                return coroutineSingletons29;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            deferred2 = deferred;
                            deferred = deferred2;
                            objInvoke = new Result.Failure(th);
                            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objInvoke);
                            CompletableDeferredImpl completableDeferredImpl = (CompletableDeferredImpl) deferred;
                            if (thM1866exceptionOrNullimpl == null) {
                            }
                            return Unit.INSTANCE;
                        }
                    } else {
                        if (!z30) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        deferred2 = (CompletableDeferred) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            deferred = deferred2;
                            objInvoke = obj;
                        } catch (Throwable th7) {
                            th = th7;
                            deferred = deferred2;
                            objInvoke = new Result.Failure(th);
                            thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objInvoke);
                            CompletableDeferredImpl completableDeferredImpl2 = (CompletableDeferredImpl) deferred;
                            if (thM1866exceptionOrNullimpl == null) {
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    thM1866exceptionOrNullimpl = Result.m1866exceptionOrNullimpl(objInvoke);
                    CompletableDeferredImpl completableDeferredImpl22 = (CompletableDeferredImpl) deferred;
                    if (thM1866exceptionOrNullimpl == null) {
                        completableDeferredImpl22.makeCompleting$kotlinx_coroutines_core(objInvoke);
                    } else {
                        completableDeferredImpl22.completeExceptionally(thM1866exceptionOrNullimpl);
                    }
                    return Unit.INSTANCE;
                default:
                    QuickJs quickJs = (QuickJs) this.L$0;
                    CoroutineSingletons coroutineSingletons30 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z31 = this.label;
                    if (!z31) {
                        ResultKt.throwOnFailure(obj);
                        String str = ((String) this.$request) + "\n;undefined;";
                        this.L$0 = null;
                        this.this$0 = quickJs;
                        this.label = true;
                        objEvaluateInternal = quickJs.evaluateInternal(str, "main.js", false, this);
                        if (objEvaluateInternal == coroutineSingletons30) {
                            return coroutineSingletons30;
                        }
                    } else {
                        if (!z31) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        quickJs = (QuickJs) this.this$0;
                        ResultKt.throwOnFailure(obj);
                        objEvaluateInternal = obj;
                    }
                    return SizeKt.castValueOr(objEvaluateInternal, Reflection.nullableTypeOf(Object.class), new QuickJsEngine$execute$2$invokeSuspend$$inlined$evaluate$default$1(quickJs, b2));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Object obj3, Continuation continuation, byte b, boolean z) {
            super(2, continuation);
            this.$r8$classId = b;
            this.L$0 = obj;
            this.this$0 = obj2;
            this.$request = obj3;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.$request = obj2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.$request = obj;
        }
    }

    public final Object execute(ImageRequest imageRequest, Continuation continuation) {
        if (!(imageRequest.target instanceof GenericViewTarget) && !(imageRequest.sizeResolver instanceof RealViewSizeResolver) && ((Lifecycle) UriKt.getExtra(imageRequest, ImageRequests_androidKt.lifecycleKey)) == null) {
            return execute(imageRequest, 1, continuation);
        }
        return AwaitKt.coroutineScope(new AnonymousClass2(this, imageRequest, null, (byte) 0), continuation);
    }
}
