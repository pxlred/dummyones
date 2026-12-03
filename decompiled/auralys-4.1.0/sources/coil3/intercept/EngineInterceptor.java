package coil3.intercept;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.collection.IntIntPair$$ExternalSyntheticOutline0;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import androidx.media3.common.Format$$ExternalSyntheticOutline0;
import coil3.BitmapImage;
import coil3.ComponentRegistry;
import coil3.EventListener$Companion$NONE$1;
import coil3.Image;
import coil3.RealImageLoader;
import coil3.Uri;
import coil3.decode.DataSource;
import coil3.decode.DecodeResult;
import coil3.decode.Decoder;
import coil3.decode.FileImageSource;
import coil3.decode.ImageSource;
import coil3.fetch.FetchResult;
import coil3.fetch.Fetcher;
import coil3.fetch.ImageFetchResult;
import coil3.fetch.SourceFetchResult;
import coil3.map.FileMapper;
import coil3.memory.MemoryCache$Key;
import coil3.memory.MemoryCache$Value;
import coil3.memory.RealMemoryCache;
import coil3.network.HttpException;
import coil3.request.ImageRequest;
import coil3.request.Options;
import coil3.request.SuccessResult;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.util.AndroidSystemCallbacks$ComponentCallbacks;
import coil3.util.FileSystemsKt;
import coil3.util.UtilsKt;
import coil3.util.Utils_androidKt;
import com.dokar.quickjs.QuickJs;
import com.google.common.base.Splitter;
import com.google.common.math.IntMath;
import com.metrolist.innertubex.InnerTube;
import com.metrolist.innertubex.extraction.PlayerClientDirector;
import com.metrolist.innertubex.models.YouTubeClient;
import com.metrolist.music.db.MusicDatabase;
import com.metrolist.music.db.entities.Playlist;
import com.metrolist.music.playback.PlayerConnection;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import okhttp3.Cache;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class EngineInterceptor {
    public final RealImageLoader imageLoader;
    public final ConnectionPool memoryCacheService;
    public final Splitter requestService;
    public final Cache.RealCacheRequest systemCallbacks;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public final class ExecuteResult {
        public final DataSource dataSource;
        public final String diskCacheKey;
        public final Image image;
        public final boolean isSampled;

        public ExecuteResult(Image image, boolean z, DataSource dataSource, String str) {
            this.image = image;
            this.isSampled = z;
            this.dataSource = dataSource;
            this.diskCacheKey = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExecuteResult)) {
                return false;
            }
            ExecuteResult executeResult = (ExecuteResult) obj;
            return Intrinsics.areEqual(this.image, executeResult.image) && this.isSampled == executeResult.isSampled && this.dataSource == executeResult.dataSource && Intrinsics.areEqual(this.diskCacheKey, executeResult.diskCacheKey);
        }

        public final int hashCode() {
            int iHashCode = (this.dataSource.hashCode() + IntIntPair$$ExternalSyntheticOutline0.m(this.image.hashCode() * 31, this.isSampled, 31)) * 31;
            String str = this.diskCacheKey;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return "ExecuteResult(image=" + this.image + ", isSampled=" + this.isSampled + ", dataSource=" + this.dataSource + ", diskCacheKey=" + this.diskCacheKey + ")";
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.intercept.EngineInterceptor$decode$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public SourceFetchResult L$0;
        public ComponentRegistry L$1;
        public ImageRequest L$2;
        public Object L$3;
        public Options L$4;
        public EventListener$Companion$NONE$1 L$5;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.decode(null, null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.intercept.EngineInterceptor$execute$1, reason: invalid class name and case insensitive filesystem */
    public final class C00521 extends ContinuationImpl {
        public ImageRequest L$0;
        public Object L$1;
        public EventListener$Companion$NONE$1 L$3;
        public Ref$ObjectRef L$4;
        public Ref$ObjectRef L$5;
        public Ref$ObjectRef L$6;
        public Ref$ObjectRef L$7;
        public int label;
        public /* synthetic */ Object result;

        public C00521(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.execute(null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.intercept.EngineInterceptor$fetch$1, reason: invalid class name and case insensitive filesystem */
    public final class C00531 extends ContinuationImpl {
        public int I$0;
        public ComponentRegistry L$0;
        public ImageRequest L$1;
        public Object L$2;
        public Options L$3;
        public EventListener$Companion$NONE$1 L$4;
        public int label;
        public /* synthetic */ Object result;

        public C00531(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.fetch(null, null, null, null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.intercept.EngineInterceptor$intercept$1, reason: invalid class name and case insensitive filesystem */
    public final class C00541 extends ContinuationImpl {
        public RealInterceptorChain L$0;
        public int label;
        public /* synthetic */ Object result;

        public C00541(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return EngineInterceptor.this.intercept(null, this);
        }
    }

    public EngineInterceptor(RealImageLoader realImageLoader, Cache.RealCacheRequest realCacheRequest, Splitter splitter) {
        this.imageLoader = realImageLoader;
        this.systemCallbacks = realCacheRequest;
        this.requestService = splitter;
        ConnectionPool connectionPool = new ConnectionPool();
        connectionPool.delegate = realImageLoader;
        this.memoryCacheService = connectionPool;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009f -> B:27:0x00a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object decode(SourceFetchResult sourceFetchResult, ComponentRegistry componentRegistry, ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, ContinuationImpl continuationImpl) {
        AnonymousClass1 anonymousClass1;
        int i;
        int size;
        Pair pair;
        if (continuationImpl instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuationImpl;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuationImpl);
            }
        }
        Object objDecode = anonymousClass1.result;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objDecode);
            i = 0;
            size = ((List) componentRegistry.decoderFactories$delegate.getValue()).size();
            while (true) {
                if (i >= size) {
                }
                i++;
            }
            if (pair != null) {
            }
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = anonymousClass1.I$0;
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$12 = anonymousClass1.L$5;
            Options options2 = anonymousClass1.L$4;
            obj = anonymousClass1.L$3;
            ImageRequest imageRequest2 = anonymousClass1.L$2;
            ComponentRegistry componentRegistry2 = anonymousClass1.L$1;
            SourceFetchResult sourceFetchResult2 = anonymousClass1.L$0;
            ResultKt.throwOnFailure(objDecode);
            eventListener$Companion$NONE$1 = eventListener$Companion$NONE$12;
            componentRegistry = componentRegistry2;
            options = options2;
            imageRequest = imageRequest2;
            DecodeResult decodeResult = (DecodeResult) objDecode;
            eventListener$Companion$NONE$1.getClass();
            if (decodeResult == null) {
                Image image = decodeResult.image;
                boolean z = decodeResult.isSampled;
                DataSource dataSource = sourceFetchResult2.dataSource;
                ImageSource imageSource = sourceFetchResult2.source;
                FileImageSource fileImageSource = imageSource instanceof FileImageSource ? (FileImageSource) imageSource : null;
                return new ExecuteResult(image, z, dataSource, fileImageSource != null ? fileImageSource.diskCacheKey : null);
            }
            i = i4;
            sourceFetchResult = sourceFetchResult2;
            size = ((List) componentRegistry.decoderFactories$delegate.getValue()).size();
            while (true) {
                if (i >= size) {
                    pair = null;
                    break;
                }
                Decoder decoderCreate = ((Decoder.Factory) ((List) componentRegistry.decoderFactories$delegate.getValue()).get(i)).create(sourceFetchResult, options);
                if (decoderCreate != null) {
                    pair = new Pair(decoderCreate, Integer.valueOf(i));
                    break;
                }
                i++;
            }
            if (pair != null) {
                PathKt$$ExternalSyntheticBUOutline0.m$2(obj, "Unable to create a decoder that supports: ");
                return null;
            }
            Decoder decoder = (Decoder) pair.first;
            int iIntValue = ((Number) pair.second).intValue() + 1;
            eventListener$Companion$NONE$1.getClass();
            anonymousClass1.L$0 = sourceFetchResult;
            anonymousClass1.L$1 = componentRegistry;
            anonymousClass1.L$2 = imageRequest;
            anonymousClass1.L$3 = obj;
            anonymousClass1.L$4 = options;
            anonymousClass1.L$5 = eventListener$Companion$NONE$1;
            anonymousClass1.I$0 = iIntValue;
            anonymousClass1.label = 1;
            objDecode = decoder.decode(anonymousClass1);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (objDecode == coroutineSingletons) {
                return coroutineSingletons;
            }
            sourceFetchResult2 = sourceFetchResult;
            i4 = iIntValue;
            DecodeResult decodeResult2 = (DecodeResult) objDecode;
            eventListener$Companion$NONE$1.getClass();
            if (decodeResult2 == null) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
    
        if (r1 == r12) goto L60;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object execute(ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, ContinuationImpl continuationImpl) throws Throwable {
        C00521 c00521;
        SourceFetchResult sourceFetchResult;
        ImageSource imageSource;
        Ref$ObjectRef ref$ObjectRef;
        C00521 c005212;
        ImageRequest imageRequest2;
        Object obj2;
        Ref$ObjectRef ref$ObjectRef2;
        Ref$ObjectRef ref$ObjectRef3;
        Ref$ObjectRef ref$ObjectRef4;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$12;
        Ref$ObjectRef ref$ObjectRef5;
        ExecuteResult executeResult;
        Ref$ObjectRef ref$ObjectRef6;
        EventListener$Companion$NONE$1 eventListener$Companion$NONE$13;
        SourceFetchResult sourceFetchResult2;
        ImageSource imageSource2;
        if (continuationImpl instanceof C00521) {
            c00521 = (C00521) continuationImpl;
            int i = c00521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00521.label = i - Integer.MIN_VALUE;
            } else {
                c00521 = new C00521(continuationImpl);
            }
        }
        C00521 c005213 = c00521;
        Object objFetch = c005213.result;
        Ref$ObjectRef ref$ObjectRef7 = c005213.label;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (ref$ObjectRef7 == 0) {
                Ref$ObjectRef ref$ObjectRefM5m = IntIntPair$$ExternalSyntheticOutline0.m5m(objFetch);
                ref$ObjectRefM5m.element = options;
                ref$ObjectRef = new Ref$ObjectRef();
                ref$ObjectRef.element = this.imageLoader.components;
                Ref$ObjectRef ref$ObjectRef8 = new Ref$ObjectRef();
                try {
                    ref$ObjectRefM5m.element = this.requestService.updateOptions((Options) ref$ObjectRefM5m.element);
                    imageRequest.getClass();
                    ComponentRegistry componentRegistry = (ComponentRegistry) ref$ObjectRef.element;
                    Options options2 = (Options) ref$ObjectRefM5m.element;
                    c005213.L$0 = imageRequest;
                    c005213.L$1 = obj;
                    c005213.L$3 = eventListener$Companion$NONE$1;
                    c005213.L$4 = ref$ObjectRefM5m;
                    c005213.L$5 = ref$ObjectRef;
                    c005213.L$6 = ref$ObjectRef8;
                    c005213.L$7 = ref$ObjectRef8;
                    c005213.label = 1;
                    objFetch = fetch(componentRegistry, imageRequest, obj, options2, eventListener$Companion$NONE$1, c005213);
                    c005212 = c005213;
                    if (objFetch != obj3) {
                        imageRequest2 = imageRequest;
                        obj2 = obj;
                        ref$ObjectRef2 = ref$ObjectRefM5m;
                        ref$ObjectRef3 = ref$ObjectRef8;
                        ref$ObjectRef4 = ref$ObjectRef3;
                        eventListener$Companion$NONE$12 = eventListener$Companion$NONE$1;
                    }
                    return obj3;
                } catch (Throwable th) {
                    th = th;
                    ref$ObjectRef7 = ref$ObjectRef8;
                    Object obj4 = ref$ObjectRef7.element;
                    if (obj4 instanceof SourceFetchResult) {
                    }
                    if (sourceFetchResult != null) {
                        Format$$ExternalSyntheticOutline0.m(imageSource);
                    }
                    throw th;
                }
            }
            if (ref$ObjectRef7 == 1) {
                ref$ObjectRef3 = c005213.L$7;
                ref$ObjectRef4 = c005213.L$6;
                Ref$ObjectRef ref$ObjectRef9 = c005213.L$5;
                Ref$ObjectRef ref$ObjectRef10 = c005213.L$4;
                eventListener$Companion$NONE$12 = c005213.L$3;
                Object obj5 = c005213.L$1;
                ImageRequest imageRequest3 = c005213.L$0;
                try {
                    ResultKt.throwOnFailure(objFetch);
                    c005212 = c005213;
                    ref$ObjectRef2 = ref$ObjectRef10;
                    obj2 = obj5;
                    ref$ObjectRef = ref$ObjectRef9;
                    imageRequest2 = imageRequest3;
                } catch (Throwable th2) {
                    th = th2;
                    ref$ObjectRef7 = ref$ObjectRef4;
                    Object obj42 = ref$ObjectRef7.element;
                    sourceFetchResult = obj42 instanceof SourceFetchResult ? (SourceFetchResult) obj42 : null;
                    if (sourceFetchResult != null && (imageSource = sourceFetchResult.source) != null) {
                        try {
                            Format$$ExternalSyntheticOutline0.m(imageSource);
                        } catch (RuntimeException e) {
                            throw e;
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } else {
                if (ref$ObjectRef7 != 2) {
                    if (ref$ObjectRef7 != 3) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(objFetch);
                    ExecuteResult executeResult2 = (ExecuteResult) objFetch;
                    Image image = executeResult2.image;
                    Bitmap.Config[] configArr = Utils_androidKt.VALID_TRANSFORMATION_CONFIGS;
                    if (image instanceof BitmapImage) {
                        ((BitmapImage) image).bitmap.prepareToDraw();
                    }
                    return executeResult2;
                }
                ref$ObjectRef5 = c005213.L$6;
                ref$ObjectRef6 = c005213.L$4;
                eventListener$Companion$NONE$13 = c005213.L$3;
                imageRequest2 = c005213.L$0;
                ResultKt.throwOnFailure(objFetch);
                c005212 = c005213;
                executeResult = (ExecuteResult) objFetch;
                ref$ObjectRef2 = ref$ObjectRef6;
                eventListener$Companion$NONE$12 = eventListener$Companion$NONE$13;
                Object obj6 = ref$ObjectRef5.element;
                sourceFetchResult2 = obj6 instanceof SourceFetchResult ? (SourceFetchResult) obj6 : null;
                if (sourceFetchResult2 != null && (imageSource2 = sourceFetchResult2.source) != null) {
                    try {
                        Format$$ExternalSyntheticOutline0.m(imageSource2);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
                Options options3 = (Options) ref$ObjectRef2.element;
                c005212.L$0 = null;
                c005212.L$1 = null;
                c005212.L$3 = null;
                c005212.L$4 = null;
                c005212.L$5 = null;
                c005212.L$6 = null;
                c005212.L$7 = null;
                c005212.label = 3;
                objFetch = FileSystemsKt.transform(executeResult, imageRequest2, options3, eventListener$Companion$NONE$12, c005212);
            }
            ref$ObjectRef3.element = objFetch;
            Object obj7 = ref$ObjectRef4.element;
            FetchResult fetchResult = (FetchResult) obj7;
            if (fetchResult instanceof SourceFetchResult) {
                CoroutineContext coroutineContext = imageRequest2.decoderCoroutineContext;
                ref$ObjectRef5 = ref$ObjectRef4;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, ref$ObjectRef5, ref$ObjectRef, imageRequest2, obj2, ref$ObjectRef2, eventListener$Companion$NONE$12, null);
                c005212.L$0 = imageRequest2;
                c005212.L$1 = null;
                c005212.L$3 = eventListener$Companion$NONE$12;
                c005212.L$4 = ref$ObjectRef2;
                c005212.L$5 = null;
                c005212.L$6 = ref$ObjectRef5;
                c005212.L$7 = null;
                c005212.label = 2;
                objFetch = AwaitKt.withContext(coroutineContext, anonymousClass2, c005212);
                if (objFetch == obj3) {
                    return obj3;
                }
                ref$ObjectRef6 = ref$ObjectRef2;
                eventListener$Companion$NONE$13 = eventListener$Companion$NONE$12;
                executeResult = (ExecuteResult) objFetch;
                ref$ObjectRef2 = ref$ObjectRef6;
                eventListener$Companion$NONE$12 = eventListener$Companion$NONE$13;
                Object obj62 = ref$ObjectRef5.element;
                if (obj62 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult2 != null) {
                    Format$$ExternalSyntheticOutline0.m(imageSource2);
                }
                Options options32 = (Options) ref$ObjectRef2.element;
                c005212.L$0 = null;
                c005212.L$1 = null;
                c005212.L$3 = null;
                c005212.L$4 = null;
                c005212.L$5 = null;
                c005212.L$6 = null;
                c005212.L$7 = null;
                c005212.label = 3;
                objFetch = FileSystemsKt.transform(executeResult, imageRequest2, options32, eventListener$Companion$NONE$12, c005212);
            } else {
                ref$ObjectRef5 = ref$ObjectRef4;
                if (!(fetchResult instanceof ImageFetchResult)) {
                    throw new HttpException();
                }
                executeResult = new ExecuteResult(((ImageFetchResult) obj7).image, ((ImageFetchResult) obj7).isSampled, ((ImageFetchResult) obj7).dataSource, null);
                Object obj622 = ref$ObjectRef5.element;
                if (obj622 instanceof SourceFetchResult) {
                }
                if (sourceFetchResult2 != null) {
                }
                Options options322 = (Options) ref$ObjectRef2.element;
                c005212.L$0 = null;
                c005212.L$1 = null;
                c005212.L$3 = null;
                c005212.L$4 = null;
                c005212.L$5 = null;
                c005212.L$6 = null;
                c005212.L$7 = null;
                c005212.label = 3;
                objFetch = FileSystemsKt.transform(executeResult, imageRequest2, options322, eventListener$Companion$NONE$12, c005212);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00af -> B:28:0x00b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fetch(ComponentRegistry componentRegistry, ImageRequest imageRequest, Object obj, Options options, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, ContinuationImpl continuationImpl) {
        C00531 c00531;
        int i;
        int size;
        Pair pair;
        ImageSource imageSource;
        if (continuationImpl instanceof C00531) {
            c00531 = (C00531) continuationImpl;
            int i2 = c00531.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00531.label = i2 - Integer.MIN_VALUE;
            } else {
                c00531 = new C00531(continuationImpl);
            }
        }
        Object objFetch = c00531.result;
        int i3 = c00531.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objFetch);
            i = 0;
            size = ((List) componentRegistry.fetcherFactories$delegate.getValue()).size();
            while (true) {
                if (i < size) {
                }
                i++;
            }
            if (pair != null) {
            }
        } else {
            if (i3 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = c00531.I$0;
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$12 = c00531.L$4;
            Options options2 = c00531.L$3;
            Object obj2 = c00531.L$2;
            ImageRequest imageRequest2 = c00531.L$1;
            ComponentRegistry componentRegistry2 = c00531.L$0;
            ResultKt.throwOnFailure(objFetch);
            int iIntValue = i4;
            componentRegistry = componentRegistry2;
            eventListener$Companion$NONE$1 = eventListener$Companion$NONE$12;
            imageRequest = imageRequest2;
            options = options2;
            obj = obj2;
            FetchResult fetchResult = (FetchResult) objFetch;
            try {
                eventListener$Companion$NONE$1.getClass();
                if (fetchResult == null) {
                    return fetchResult;
                }
                i = iIntValue;
                size = ((List) componentRegistry.fetcherFactories$delegate.getValue()).size();
                while (true) {
                    if (i < size) {
                        pair = null;
                        break;
                    }
                    Pair pair2 = (Pair) ((List) componentRegistry.fetcherFactories$delegate.getValue()).get(i);
                    Fetcher.Factory factory = (Fetcher.Factory) pair2.first;
                    if (((KClass) pair2.second).isInstance(obj)) {
                        factory.getClass();
                        Fetcher fetcherCreate = factory.create(obj, options, this.imageLoader);
                        if (fetcherCreate != null) {
                            pair = new Pair(fetcherCreate, Integer.valueOf(i));
                            break;
                        }
                    }
                    i++;
                }
                if (pair != null) {
                    PathKt$$ExternalSyntheticBUOutline0.m$2(obj, "Unable to create a fetcher that supports: ");
                    return null;
                }
                Fetcher fetcher = (Fetcher) pair.first;
                iIntValue = ((Number) pair.second).intValue() + 1;
                eventListener$Companion$NONE$1.getClass();
                c00531.L$0 = componentRegistry;
                c00531.L$1 = imageRequest;
                c00531.L$2 = obj;
                c00531.L$3 = options;
                c00531.L$4 = eventListener$Companion$NONE$1;
                c00531.I$0 = iIntValue;
                c00531.label = 1;
                objFetch = fetcher.fetch(c00531);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (objFetch == coroutineSingletons) {
                    return coroutineSingletons;
                }
                FetchResult fetchResult2 = (FetchResult) objFetch;
                eventListener$Companion$NONE$1.getClass();
                if (fetchResult2 == null) {
                }
            } catch (Throwable th) {
                SourceFetchResult sourceFetchResult = fetchResult2 instanceof SourceFetchResult ? (SourceFetchResult) fetchResult2 : null;
                if (sourceFetchResult != null && (imageSource = sourceFetchResult.source) != null) {
                    try {
                        Format$$ExternalSyntheticOutline0.m(imageSource);
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object intercept(RealInterceptorChain realInterceptorChain, ContinuationImpl continuationImpl) {
        C00541 c00541;
        RealInterceptorChain realInterceptorChain2 = realInterceptorChain;
        ConnectionPool connectionPool = this.memoryCacheService;
        if (continuationImpl instanceof C00541) {
            c00541 = (C00541) continuationImpl;
            int i = c00541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00541.label = i - Integer.MIN_VALUE;
            } else {
                c00541 = new C00541(continuationImpl);
            }
        }
        C00541 c005412 = c00541;
        Object obj = c005412.result;
        int i2 = c005412.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ImageRequest imageRequest = (ImageRequest) realInterceptorChain2.request;
                Object obj2 = imageRequest.data;
                Size size = (Size) realInterceptorChain2.size;
                EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = (EventListener$Companion$NONE$1) realInterceptorChain2.eventListener;
                Options options = this.requestService.options(imageRequest, size);
                Scale scale = options.scale;
                List list = this.imageLoader.components.mappers;
                int size2 = list.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    Pair pair = (Pair) list.get(i3);
                    FileMapper fileMapper = (FileMapper) pair.first;
                    if (((KClass) pair.second).isInstance(obj2)) {
                        fileMapper.getClass();
                        Uri map = fileMapper.map(obj2, options);
                        if (map != null) {
                            obj2 = map;
                        }
                    }
                }
                MemoryCache$Key memoryCache$KeyNewCacheKey = connectionPool.newCacheKey(imageRequest, obj2, options, eventListener$Companion$NONE$1);
                MemoryCache$Value cacheValue = memoryCache$KeyNewCacheKey != null ? connectionPool.getCacheValue(imageRequest, memoryCache$KeyNewCacheKey, size, scale) : null;
                if (cacheValue == null) {
                    CoroutineContext coroutineContext = imageRequest.fetcherCoroutineContext;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this, imageRequest, obj2, options, eventListener$Companion$NONE$1, memoryCache$KeyNewCacheKey, realInterceptorChain2, null, (byte) 0);
                    c005412.L$0 = realInterceptorChain2;
                    c005412.label = 1;
                    Object objWithContext = AwaitKt.withContext(coroutineContext, anonymousClass2, c005412);
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return objWithContext == coroutineSingletons ? coroutineSingletons : objWithContext;
                }
                Map map2 = cacheValue.extras;
                Image image = cacheValue.image;
                DataSource dataSource = DataSource.MEMORY_CACHE;
                Object obj3 = map2.get("coil#disk_cache_key");
                String str = obj3 instanceof String ? (String) obj3 : null;
                Object obj4 = map2.get("coil#is_sampled");
                Boolean bool = obj4 instanceof Boolean ? (Boolean) obj4 : null;
                return new SuccessResult(image, imageRequest, dataSource, memoryCache$KeyNewCacheKey, str, bool != null ? bool.booleanValue() : false, realInterceptorChain2.isPlaceholderCached);
            } catch (Throwable th) {
                th = th;
            }
        } else {
            if (i2 != 1) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            RealInterceptorChain realInterceptorChain3 = c005412.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                realInterceptorChain2 = realInterceptorChain3;
            }
        }
        if (th instanceof CancellationException) {
            throw th;
        }
        return UtilsKt.ErrorResult((ImageRequest) realInterceptorChain2.request, th);
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    /* renamed from: coil3.intercept.EngineInterceptor$intercept$2, reason: invalid class name */
    public final class AnonymousClass2 extends SuspendLambda implements Function2 {
        public final /* synthetic */ Object $cacheKey;
        public final /* synthetic */ Object $chain;
        public final /* synthetic */ Object $eventListener;
        public /* synthetic */ Object $mappedData;
        public final /* synthetic */ Object $options;
        public final /* synthetic */ byte $r8$classId;
        public final /* synthetic */ Object $request;
        public boolean label;
        public final /* synthetic */ Object this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EngineInterceptor engineInterceptor, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, ImageRequest imageRequest, Object obj, Ref$ObjectRef ref$ObjectRef3, EventListener$Companion$NONE$1 eventListener$Companion$NONE$1, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 1;
            this.this$0 = engineInterceptor;
            this.$options = ref$ObjectRef;
            this.$cacheKey = ref$ObjectRef2;
            this.$request = imageRequest;
            this.$mappedData = obj;
            this.$chain = ref$ObjectRef3;
            this.$eventListener = eventListener$Companion$NONE$1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            byte b = this.$r8$classId;
            Object obj2 = this.$chain;
            Object obj3 = this.$cacheKey;
            Object obj4 = this.$eventListener;
            Object obj5 = this.$options;
            Object obj6 = this.$request;
            Object obj7 = this.this$0;
            switch (b) {
                case 0:
                    return new AnonymousClass2((EngineInterceptor) obj7, (ImageRequest) obj6, this.$mappedData, (Options) obj5, (EventListener$Companion$NONE$1) obj4, (MemoryCache$Key) obj3, (RealInterceptorChain) obj2, continuation, (byte) 0);
                case 1:
                    return new AnonymousClass2((EngineInterceptor) obj7, (Ref$ObjectRef) obj5, (Ref$ObjectRef) obj3, (ImageRequest) obj6, this.$mappedData, (Ref$ObjectRef) obj2, (EventListener$Companion$NONE$1) obj4, continuation);
                case 2:
                    return new AnonymousClass2((PlayerClientDirector) obj7, (YouTubeClient) obj6, (String) this.$mappedData, (Integer) obj5, (String) obj4, (InnerTube.SessionSnapshot) obj3, (String) obj2, continuation, (byte) 2);
                case 3:
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2((PlayerConnection) obj7, (MutableState) obj6, (MutableState) obj5, (MutableState) obj4, (ParcelableSnapshotMutableLongState) obj3, (ParcelableSnapshotMutableLongState) obj2, continuation);
                    anonymousClass2.$mappedData = obj;
                    return anonymousClass2;
                default:
                    return new AnonymousClass2((MutableState) obj7, (Playlist) obj6, (MutableState) this.$mappedData, (Ref$BooleanRef) obj5, (MusicDatabase) obj4, (Context) obj3, (SnackbarHostState) obj2, continuation, (byte) 4);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            byte b = this.$r8$classId;
            Unit unit = Unit.INSTANCE;
            CoroutineScope coroutineScope = (CoroutineScope) obj;
            Continuation continuation = (Continuation) obj2;
            switch (b) {
            }
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(unit);
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00bf  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00af -> B:31:0x00b3). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            boolean z;
            RealMemoryCache memoryCache;
            switch (this.$r8$classId) {
                case 0:
                    AnonymousClass2 anonymousClass2 = this;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z2 = anonymousClass2.label;
                    if (!z2) {
                        ResultKt.throwOnFailure(obj);
                        EngineInterceptor engineInterceptor = (EngineInterceptor) anonymousClass2.this$0;
                        ImageRequest imageRequest = (ImageRequest) anonymousClass2.$request;
                        Object obj2 = anonymousClass2.$mappedData;
                        Options options = (Options) anonymousClass2.$options;
                        EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = (EventListener$Companion$NONE$1) anonymousClass2.$eventListener;
                        anonymousClass2.label = true;
                        obj = engineInterceptor.execute(imageRequest, obj2, options, eventListener$Companion$NONE$1, anonymousClass2);
                        anonymousClass2 = anonymousClass2;
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (!z2) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    ExecuteResult executeResult = (ExecuteResult) obj;
                    Cache.RealCacheRequest realCacheRequest = ((EngineInterceptor) anonymousClass2.this$0).systemCallbacks;
                    synchronized (realCacheRequest) {
                        try {
                            RealImageLoader realImageLoader = (RealImageLoader) ((WeakReference) realCacheRequest.editor).get();
                            if (realImageLoader == null) {
                                realCacheRequest.shutdown();
                            } else if (((Context) realCacheRequest.this$0) == null) {
                                Context context = realImageLoader.options.application;
                                realCacheRequest.this$0 = context;
                                context.registerComponentCallbacks((AndroidSystemCallbacks$ComponentCallbacks) realCacheRequest.body);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    ConnectionPool connectionPool = ((EngineInterceptor) anonymousClass2.this$0).memoryCacheService;
                    MemoryCache$Key memoryCache$Key = (MemoryCache$Key) anonymousClass2.$cacheKey;
                    ImageRequest imageRequest2 = (ImageRequest) anonymousClass2.$request;
                    if (memoryCache$Key == null || !imageRequest2.memoryCachePolicy.writeEnabled || !executeResult.image.getShareable() || (memoryCache = ((RealImageLoader) connectionPool.delegate).getMemoryCache()) == null) {
                        z = false;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("coil#is_sampled", Boolean.valueOf(executeResult.isSampled));
                        String str = executeResult.diskCacheKey;
                        if (str != null) {
                            linkedHashMap.put("coil#disk_cache_key", str);
                        }
                        Image image = executeResult.image;
                        Map immutableMap = IntMath.toImmutableMap(linkedHashMap);
                        synchronized (memoryCache.lock) {
                            long size = image.getSize();
                            if (size < 0) {
                                throw new IllegalStateException(("Image size must be non-negative: " + size).toString());
                            }
                            memoryCache.strongMemoryCache.set(memoryCache$Key, image, immutableMap, size);
                        }
                        z = true;
                    }
                    AnonymousClass2 anonymousClass22 = anonymousClass2;
                    Image image2 = executeResult.image;
                    ImageRequest imageRequest3 = (ImageRequest) anonymousClass22.$request;
                    DataSource dataSource = executeResult.dataSource;
                    MemoryCache$Key memoryCache$Key2 = z ? (MemoryCache$Key) anonymousClass22.$cacheKey : null;
                    String str2 = executeResult.diskCacheKey;
                    boolean z3 = executeResult.isSampled;
                    RealInterceptorChain realInterceptorChain = (RealInterceptorChain) anonymousClass22.$chain;
                    return new SuccessResult(image2, imageRequest3, dataSource, memoryCache$Key2, str2, z3, realInterceptorChain != null && realInterceptorChain.isPlaceholderCached);
                case 1:
                    CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z4 = this.label;
                    if (z4) {
                        if (z4) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    EngineInterceptor engineInterceptor2 = (EngineInterceptor) this.this$0;
                    SourceFetchResult sourceFetchResult = (SourceFetchResult) ((Ref$ObjectRef) this.$options).element;
                    ComponentRegistry componentRegistry = (ComponentRegistry) ((Ref$ObjectRef) this.$cacheKey).element;
                    ImageRequest imageRequest4 = (ImageRequest) this.$request;
                    Object obj3 = this.$mappedData;
                    Options options2 = (Options) ((Ref$ObjectRef) this.$chain).element;
                    EventListener$Companion$NONE$1 eventListener$Companion$NONE$12 = (EventListener$Companion$NONE$1) this.$eventListener;
                    this.label = true;
                    Object objDecode = engineInterceptor2.decode(sourceFetchResult, componentRegistry, imageRequest4, obj3, options2, eventListener$Companion$NONE$12, this);
                    return objDecode == coroutineSingletons2 ? coroutineSingletons2 : objDecode;
                case 2:
                    CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z5 = this.label;
                    if (z5) {
                        if (z5) {
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    PlayerClientDirector playerClientDirector = (PlayerClientDirector) this.this$0;
                    YouTubeClient youTubeClient = (YouTubeClient) this.$request;
                    String str3 = (String) this.$mappedData;
                    Integer num = (Integer) this.$options;
                    String str4 = (String) this.$eventListener;
                    InnerTube.SessionSnapshot sessionSnapshot = (InnerTube.SessionSnapshot) this.$cacheKey;
                    String str5 = (String) this.$chain;
                    this.label = true;
                    int i = PlayerClientDirector.DEFAULT_MAX_PLAYER_REQUESTS;
                    Object objRequestPlayerWithoutTimeout = playerClientDirector.requestPlayerWithoutTimeout(youTubeClient, str3, num, str4, sessionSnapshot, str5, this);
                    return objRequestPlayerWithoutTimeout == coroutineSingletons3 ? coroutineSingletons3 : objRequestPlayerWithoutTimeout;
                case 3:
                    PlayerConnection playerConnection = (PlayerConnection) this.this$0;
                    CoroutineScope coroutineScope = (CoroutineScope) this.$mappedData;
                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z6 = this.label;
                    if (!z6) {
                        ResultKt.throwOnFailure(obj);
                        if (!((Boolean) ((MutableState) this.$request).getValue()).booleanValue() && ((Boolean) ((MutableState) this.$options).getValue()).booleanValue()) {
                            if (AwaitKt.isActive(coroutineScope)) {
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    if (!z6) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    if (((Long) ((MutableState) this.$eventListener).getValue()) == null) {
                        ((ParcelableSnapshotMutableLongState) this.$cacheKey).setLongValue(playerConnection.getPlayerSafe().getCurrentPosition());
                        Long l = new Long(playerConnection.getPlayerSafe().getDuration());
                        if (l.longValue() <= 0) {
                            l = null;
                        }
                        if (l != null) {
                            ((ParcelableSnapshotMutableLongState) this.$chain).setLongValue(l.longValue());
                        }
                    }
                    if (AwaitKt.isActive(coroutineScope)) {
                        this.$mappedData = coroutineScope;
                        this.label = true;
                        if (AwaitKt.delay(100L, this) == coroutineSingletons4) {
                            return coroutineSingletons4;
                        }
                        if (((Long) ((MutableState) this.$eventListener).getValue()) == null) {
                        }
                        if (AwaitKt.isActive(coroutineScope)) {
                        }
                    }
                    return Unit.INSTANCE;
                default:
                    Unit unit = Unit.INSTANCE;
                    CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                    boolean z7 = this.label;
                    if (!z7) {
                        ResultKt.throwOnFailure(obj);
                        android.net.Uri uri = (android.net.Uri) ((MutableState) this.this$0).getValue();
                        if (uri != null) {
                            DefaultScheduler defaultScheduler = Dispatchers.Default;
                            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.INSTANCE;
                            QuickJs.AnonymousClass3 anonymousClass3 = new QuickJs.AnonymousClass3((Playlist) this.$request, (MutableState) this.$mappedData, uri, (Ref$BooleanRef) this.$options, (MusicDatabase) this.$eventListener, (Context) this.$cacheKey, (SnackbarHostState) this.$chain, null);
                            this.label = true;
                            if (AwaitKt.withContext(defaultIoScheduler, anonymousClass3, this) == coroutineSingletons5) {
                                return coroutineSingletons5;
                            }
                        }
                    } else {
                        if (!z7) {
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(PlayerConnection playerConnection, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState, ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState2, Continuation continuation) {
            super(2, continuation);
            this.$r8$classId = (byte) 3;
            this.this$0 = playerConnection;
            this.$request = mutableState;
            this.$options = mutableState2;
            this.$eventListener = mutableState3;
            this.$cacheKey = parcelableSnapshotMutableLongState;
            this.$chain = parcelableSnapshotMutableLongState2;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ AnonymousClass2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Continuation continuation, byte b) {
            super(2, continuation);
            this.$r8$classId = b;
            this.this$0 = obj;
            this.$request = obj2;
            this.$mappedData = obj3;
            this.$options = obj4;
            this.$eventListener = obj5;
            this.$cacheKey = obj6;
            this.$chain = obj7;
        }
    }
}
