package com.metrolist.music.utils.potoken;

import android.content.Context;
import android.webkit.CookieManager;
import coil3.ImageLoader$Builder$$ExternalSyntheticLambda1;
import com.metrolist.music.utils.potoken.PoTokenWebView;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.SynchronizedLazyImpl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;
import okhttp3.ConnectionPool;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J \u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\u001bJ\u000e\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u001dH\u0082@¢\u0006\u0002\u0010\u001eJ&\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010!R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \t*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000Ê\u0001\f\b$\u0012\b\b%\u0012\u0004\b\u0003\u0010\u0000¨\u0006#"}, d2 = {"Lcom/metrolist/music/utils/potoken/PoTokenGenerator;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "TAG", "", "applicationContext", "kotlin.jvm.PlatformType", "webViewSupported", "", "getWebViewSupported", "()Z", "webViewSupported$delegate", "Lkotlin/Lazy;", "webViewBadImpl", "webPoTokenGenLock", "Lkotlinx/coroutines/sync/Mutex;", "webPoTokenSessionId", "webPoTokenStreamingPot", "webPoTokenGenerator", "Lcom/metrolist/music/utils/potoken/PoTokenWebView;", "getWebClientPoToken", "Lcom/metrolist/music/utils/potoken/PoTokenResult;", "videoId", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearGenerator", "forceRecreate", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PoTokenGenerator {

    @Deprecated
    public static final long POTOKEN_TIMEOUT_MS = 8000;
    private final String TAG;
    private final Context applicationContext;
    private final Mutex webPoTokenGenLock;
    private PoTokenWebView webPoTokenGenerator;
    private String webPoTokenSessionId;
    private String webPoTokenStreamingPot;
    private boolean webViewBadImpl;

    /* renamed from: webViewSupported$delegate, reason: from kotlin metadata */
    private final Lazy webViewSupported;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.metrolist.music.utils.potoken.PoTokenGenerator", f = "PoTokenGenerator.kt", l = {163, 64}, m = "clearGenerator", v = 2)
    /* renamed from: com.metrolist.music.utils.potoken.PoTokenGenerator$clearGenerator$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoTokenGenerator.this.clearGenerator(this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.metrolist.music.utils.potoken.PoTokenGenerator", f = "PoTokenGenerator.kt", l = {34, 43}, m = "getWebClientPoToken", v = 2)
    /* renamed from: com.metrolist.music.utils.potoken.PoTokenGenerator$getWebClientPoToken$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C01951(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoTokenGenerator.this.getWebClientPoToken(null, null, this);
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/metrolist/music/utils/potoken/PoTokenResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.metrolist.music.utils.potoken.PoTokenGenerator$getWebClientPoToken$2", f = "PoTokenGenerator.kt", l = {35}, m = "invokeSuspend", v = 2)
    /* renamed from: com.metrolist.music.utils.potoken.PoTokenGenerator$getWebClientPoToken$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $sessionId;
        final /* synthetic */ String $videoId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation continuation) {
            super(2, continuation);
            this.$videoId = str;
            this.$sessionId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PoTokenGenerator.this.new AnonymousClass2(this.$videoId, this.$sessionId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            PoTokenGenerator poTokenGenerator = PoTokenGenerator.this;
            String str = this.$videoId;
            String str2 = this.$sessionId;
            this.label = 1;
            Object webClientPoToken = poTokenGenerator.getWebClientPoToken(str, str2, false, this);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return webClientPoToken == coroutineSingletons ? coroutineSingletons : webClientPoToken;
        }
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.metrolist.music.utils.potoken.PoTokenGenerator", f = "PoTokenGenerator.kt", l = {163, 101, 113, 118, 135, 146}, m = "getWebClientPoToken", v = 2)
    /* renamed from: com.metrolist.music.utils.potoken.PoTokenGenerator$getWebClientPoToken$3, reason: invalid class name */
    public static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PoTokenGenerator.this.getWebClientPoToken(null, null, false, this);
        }
    }

    public PoTokenGenerator(Context context) {
        context.getClass();
        this.TAG = "PoTokenGenerator";
        this.applicationContext = context.getApplicationContext();
        this.webViewSupported = new SynchronizedLazyImpl(new ImageLoader$Builder$$ExternalSyntheticLambda1((byte) 18, this));
        this.webPoTokenGenLock = new MutexImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|44|(1:(1:(7:12|46|13|29|39|40|41)(2:19|20))(1:21))(3:22|(0)|27)|48|25|(5:28|29|39|40|41)|27|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006f, code lost:
    
        r8 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0070, code lost:
    
        r1 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0072, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
    
        r1 = r9;
        r9 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a3, code lost:
    
        r1.unlock(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
    
        throw r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r1v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.metrolist.music.utils.potoken.PoTokenGenerator$clearGenerator$1, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Object, kotlinx.coroutines.sync.Mutex] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearGenerator(Continuation continuation) throws Throwable {
        ?? anonymousClass1;
        Mutex mutex;
        Mutex mutex2;
        if (continuation instanceof AnonymousClass1) {
            AnonymousClass1 anonymousClass12 = (AnonymousClass1) continuation;
            int i = anonymousClass12.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass12.label = i - Integer.MIN_VALUE;
                anonymousClass1 = anonymousClass12;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                ?? r9 = this.webPoTokenGenLock;
                anonymousClass1.L$0 = r9;
                anonymousClass1.label = 1;
                Object objLock = r9.lock(anonymousClass1);
                mutex = r9;
                if (objLock != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = (Mutex) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    mutex2 = mutex2;
                    anonymousClass1 = mutex2;
                } catch (Exception e) {
                    Exception e2 = e;
                    Timber.Forest.tag(this.TAG);
                    String simpleName = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
                    if (simpleName == null) {
                        simpleName = "unknown";
                    }
                    "PO token WebView cleanup failed type=".concat(simpleName);
                    ConnectionPool.e(new Object[0]);
                    anonymousClass1 = mutex2;
                    this.webPoTokenGenerator = null;
                    this.webPoTokenStreamingPot = null;
                    this.webPoTokenSessionId = null;
                    anonymousClass1.unlock(null);
                    return Unit.INSTANCE;
                }
                this.webPoTokenGenerator = null;
                this.webPoTokenStreamingPot = null;
                this.webPoTokenSessionId = null;
                anonymousClass1.unlock(null);
                return Unit.INSTANCE;
            }
            Mutex mutex3 = (Mutex) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutex = mutex3;
            DefaultScheduler defaultScheduler = Dispatchers.Default;
            HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
            PoTokenGenerator$clearGenerator$2$1 poTokenGenerator$clearGenerator$2$1 = new PoTokenGenerator$clearGenerator$2$1(this, null);
            anonymousClass1.L$0 = mutex;
            anonymousClass1.label = 2;
            Object objWithContext = AwaitKt.withContext(handlerContext, poTokenGenerator$clearGenerator$2$1, anonymousClass1);
            if (objWithContext != coroutineSingletons) {
                mutex2 = mutex;
                obj = objWithContext;
                anonymousClass1 = mutex2;
                this.webPoTokenGenerator = null;
                this.webPoTokenStreamingPot = null;
                this.webPoTokenSessionId = null;
                anonymousClass1.unlock(null);
                return Unit.INSTANCE;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            th = th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008d A[PHI: r1 r6 r11 r12 r13 r14
      0x008d: PHI (r1v18 java.lang.String) = (r1v15 java.lang.String), (r1v21 java.lang.String) binds: [B:56:0x014b, B:25:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r6v10 java.lang.String) = (r6v7 java.lang.String), (r6v13 java.lang.String) binds: [B:56:0x014b, B:25:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r11v8 int) = (r11v6 int), (r11v9 int) binds: [B:56:0x014b, B:25:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r12v8 boolean) = (r12v6 boolean), (r12v9 boolean) binds: [B:56:0x014b, B:25:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r13v13 kotlinx.coroutines.sync.Mutex) = (r13v10 kotlinx.coroutines.sync.Mutex), (r13v17 kotlinx.coroutines.sync.Mutex) binds: [B:56:0x014b, B:25:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x008d: PHI (r14v7 java.lang.Object) = (r14v6 java.lang.Object), (r14v1 java.lang.Object) binds: [B:56:0x014b, B:25:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe A[Catch: all -> 0x00f7, TRY_LEAVE, TryCatch #2 {all -> 0x00f7, blocks: (B:37:0x00d7, B:39:0x00db, B:41:0x00e1, B:43:0x00ec, B:51:0x00fe), top: B:95:0x00d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.metrolist.music.utils.potoken.PoTokenGenerator] */
    /* JADX WARN: Type inference failed for: r13v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.metrolist.music.utils.potoken.PoTokenWebView] */
    /* JADX WARN: Type inference failed for: r13v18, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v23, types: [com.metrolist.music.utils.potoken.PoTokenWebView] */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v4, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getWebClientPoToken(String str, String str2, boolean z, Continuation continuation) throws Throwable {
        AnonymousClass3 anonymousClass3;
        Mutex mutex;
        boolean z2;
        int i;
        String str3;
        boolean z3;
        String str4;
        int i2;
        String str5;
        Mutex mutex2;
        String str6;
        String str7;
        boolean z4;
        String str8;
        boolean z5;
        String str9;
        String str10;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i3 = anonymousClass3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        }
        Object newPoTokenGenerator = anonymousClass3.result;
        ?? r1 = anonymousClass3.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                    switch (r1) {
                        case 0:
                            ResultKt.throwOnFailure(newPoTokenGenerator);
                            mutex = this.webPoTokenGenLock;
                            anonymousClass3.L$0 = str;
                            anonymousClass3.L$1 = str2;
                            anonymousClass3.L$2 = mutex;
                            anonymousClass3.Z$0 = z;
                            anonymousClass3.label = 1;
                            z2 = z;
                            if (mutex.lock(anonymousClass3) != coroutineSingletons) {
                                if (z2) {
                                    try {
                                        PoTokenWebView poTokenWebView = this.webPoTokenGenerator;
                                        if (poTokenWebView == null || poTokenWebView.isExpired()) {
                                            i = 1;
                                            if (i == 0) {
                                                Timber.Forest.tag(this.TAG);
                                                ConnectionPool.d(new Object[0]);
                                                DefaultScheduler defaultScheduler = Dispatchers.Default;
                                                HandlerContext handlerContext = MainDispatcherLoader.dispatcher;
                                                PoTokenGenerator$getWebClientPoToken$4$1 poTokenGenerator$getWebClientPoToken$4$1 = new PoTokenGenerator$getWebClientPoToken$4$1(this, null);
                                                anonymousClass3.L$0 = str;
                                                anonymousClass3.L$1 = str2;
                                                anonymousClass3.L$2 = mutex;
                                                anonymousClass3.Z$0 = z2;
                                                anonymousClass3.I$0 = i;
                                                anonymousClass3.label = 2;
                                                if (AwaitKt.withContext(handlerContext, poTokenGenerator$getWebClientPoToken$4$1, anonymousClass3) != coroutineSingletons) {
                                                    str4 = str;
                                                    i2 = i;
                                                    str5 = str2;
                                                    z3 = z2;
                                                    mutex2 = mutex;
                                                    this.webPoTokenGenerator = null;
                                                    this.webPoTokenStreamingPot = null;
                                                    this.webPoTokenSessionId = null;
                                                    PoTokenWebView.Companion companion = PoTokenWebView.INSTANCE;
                                                    Context context = this.applicationContext;
                                                    context.getClass();
                                                    anonymousClass3.L$0 = str4;
                                                    anonymousClass3.L$1 = str5;
                                                    anonymousClass3.L$2 = mutex2;
                                                    anonymousClass3.Z$0 = z3;
                                                    anonymousClass3.I$0 = i2;
                                                    anonymousClass3.label = 3;
                                                    newPoTokenGenerator = companion.getNewPoTokenGenerator(context, anonymousClass3);
                                                    if (newPoTokenGenerator != coroutineSingletons) {
                                                        str6 = str4;
                                                        str3 = str5;
                                                        Mutex mutex3 = mutex2;
                                                        PoTokenWebView poTokenWebView2 = (PoTokenWebView) newPoTokenGenerator;
                                                        anonymousClass3.L$0 = str6;
                                                        anonymousClass3.L$1 = str3;
                                                        anonymousClass3.L$2 = mutex3;
                                                        anonymousClass3.L$3 = poTokenWebView2;
                                                        anonymousClass3.Z$0 = z3;
                                                        anonymousClass3.I$0 = i2;
                                                        anonymousClass3.label = 4;
                                                        newPoTokenGenerator = poTokenWebView2.generatePoToken(str3, anonymousClass3);
                                                        r1 = mutex3;
                                                        z = poTokenWebView2;
                                                        if (newPoTokenGenerator == coroutineSingletons) {
                                                        }
                                                        String str11 = (String) newPoTokenGenerator;
                                                        this.webPoTokenGenerator = z;
                                                        this.webPoTokenStreamingPot = str11;
                                                        this.webPoTokenSessionId = str3;
                                                        Timber.Forest.tag(this.TAG);
                                                        ConnectionPool.d(new Object[0]);
                                                        z = r1;
                                                        i = i2;
                                                        str = str6;
                                                        PoTokenWebView poTokenWebView3 = this.webPoTokenGenerator;
                                                        poTokenWebView3.getClass();
                                                        str7 = this.webPoTokenStreamingPot;
                                                        str7.getClass();
                                                        z4 = i == 0;
                                                        z.unlock(null);
                                                        try {
                                                            anonymousClass3.L$0 = str;
                                                            anonymousClass3.L$1 = str3;
                                                            anonymousClass3.L$2 = null;
                                                            anonymousClass3.L$3 = str7;
                                                            anonymousClass3.Z$0 = z3;
                                                            anonymousClass3.Z$1 = z4;
                                                            anonymousClass3.label = 5;
                                                            newPoTokenGenerator = poTokenWebView3.generatePoToken(str, anonymousClass3);
                                                            if (newPoTokenGenerator != coroutineSingletons) {
                                                                String str12 = str3;
                                                                str8 = str;
                                                                z5 = z4;
                                                                str9 = str12;
                                                                str10 = str7;
                                                                String str13 = (String) newPoTokenGenerator;
                                                                Timber.Forest.tag(this.TAG);
                                                                ConnectionPool.d(new Object[0]);
                                                                return new PoTokenResult(str10, str13);
                                                            }
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            String str14 = str3;
                                                            str8 = str;
                                                            z5 = z4;
                                                            str9 = str14;
                                                            if (!z5) {
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                str3 = str2;
                                                z3 = z2;
                                                z = mutex;
                                                PoTokenWebView poTokenWebView32 = this.webPoTokenGenerator;
                                                poTokenWebView32.getClass();
                                                str7 = this.webPoTokenStreamingPot;
                                                str7.getClass();
                                                if (i == 0) {
                                                }
                                                z.unlock(null);
                                                anonymousClass3.L$0 = str;
                                                anonymousClass3.L$1 = str3;
                                                anonymousClass3.L$2 = null;
                                                anonymousClass3.L$3 = str7;
                                                anonymousClass3.Z$0 = z3;
                                                anonymousClass3.Z$1 = z4;
                                                anonymousClass3.label = 5;
                                                newPoTokenGenerator = poTokenWebView32.generatePoToken(str, anonymousClass3);
                                                if (newPoTokenGenerator != coroutineSingletons) {
                                                }
                                            }
                                        } else {
                                            PoTokenWebView poTokenWebView4 = this.webPoTokenGenerator;
                                            poTokenWebView4.getClass();
                                            if (!poTokenWebView4.getIsDead() && Intrinsics.areEqual(this.webPoTokenSessionId, str2)) {
                                                i = 0;
                                            }
                                            if (i == 0) {
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        z = mutex;
                                        z.unlock(null);
                                        throw th;
                                    }
                                }
                            }
                        case 1:
                            boolean z6 = anonymousClass3.Z$0;
                            Mutex mutex4 = (Mutex) anonymousClass3.L$2;
                            str2 = (String) anonymousClass3.L$1;
                            String str15 = (String) anonymousClass3.L$0;
                            ResultKt.throwOnFailure(newPoTokenGenerator);
                            mutex = mutex4;
                            str = str15;
                            z2 = z6;
                            if (z2) {
                            }
                        case 2:
                            i2 = anonymousClass3.I$0;
                            z3 = anonymousClass3.Z$0;
                            mutex2 = (Mutex) anonymousClass3.L$2;
                            str5 = (String) anonymousClass3.L$1;
                            str4 = (String) anonymousClass3.L$0;
                            ResultKt.throwOnFailure(newPoTokenGenerator);
                            this.webPoTokenGenerator = null;
                            this.webPoTokenStreamingPot = null;
                            this.webPoTokenSessionId = null;
                            PoTokenWebView.Companion companion2 = PoTokenWebView.INSTANCE;
                            Context context2 = this.applicationContext;
                            context2.getClass();
                            anonymousClass3.L$0 = str4;
                            anonymousClass3.L$1 = str5;
                            anonymousClass3.L$2 = mutex2;
                            anonymousClass3.Z$0 = z3;
                            anonymousClass3.I$0 = i2;
                            anonymousClass3.label = 3;
                            newPoTokenGenerator = companion2.getNewPoTokenGenerator(context2, anonymousClass3);
                            if (newPoTokenGenerator != coroutineSingletons) {
                            }
                        case 3:
                            i2 = anonymousClass3.I$0;
                            z3 = anonymousClass3.Z$0;
                            mutex2 = (Mutex) anonymousClass3.L$2;
                            str5 = (String) anonymousClass3.L$1;
                            str4 = (String) anonymousClass3.L$0;
                            ResultKt.throwOnFailure(newPoTokenGenerator);
                            str6 = str4;
                            str3 = str5;
                            Mutex mutex32 = mutex2;
                            PoTokenWebView poTokenWebView22 = (PoTokenWebView) newPoTokenGenerator;
                            anonymousClass3.L$0 = str6;
                            anonymousClass3.L$1 = str3;
                            anonymousClass3.L$2 = mutex32;
                            anonymousClass3.L$3 = poTokenWebView22;
                            anonymousClass3.Z$0 = z3;
                            anonymousClass3.I$0 = i2;
                            anonymousClass3.label = 4;
                            newPoTokenGenerator = poTokenWebView22.generatePoToken(str3, anonymousClass3);
                            r1 = mutex32;
                            z = poTokenWebView22;
                            if (newPoTokenGenerator == coroutineSingletons) {
                            }
                            String str112 = (String) newPoTokenGenerator;
                            this.webPoTokenGenerator = z;
                            this.webPoTokenStreamingPot = str112;
                            this.webPoTokenSessionId = str3;
                            Timber.Forest.tag(this.TAG);
                            ConnectionPool.d(new Object[0]);
                            z = r1;
                            i = i2;
                            str = str6;
                            PoTokenWebView poTokenWebView322 = this.webPoTokenGenerator;
                            poTokenWebView322.getClass();
                            str7 = this.webPoTokenStreamingPot;
                            str7.getClass();
                            if (i == 0) {
                            }
                            z.unlock(null);
                            anonymousClass3.L$0 = str;
                            anonymousClass3.L$1 = str3;
                            anonymousClass3.L$2 = null;
                            anonymousClass3.L$3 = str7;
                            anonymousClass3.Z$0 = z3;
                            anonymousClass3.Z$1 = z4;
                            anonymousClass3.label = 5;
                            newPoTokenGenerator = poTokenWebView322.generatePoToken(str, anonymousClass3);
                            if (newPoTokenGenerator != coroutineSingletons) {
                            }
                        case 4:
                            i2 = anonymousClass3.I$0;
                            z3 = anonymousClass3.Z$0;
                            PoTokenWebView poTokenWebView5 = (PoTokenWebView) anonymousClass3.L$3;
                            Mutex mutex5 = (Mutex) anonymousClass3.L$2;
                            str3 = (String) anonymousClass3.L$1;
                            str6 = (String) anonymousClass3.L$0;
                            ResultKt.throwOnFailure(newPoTokenGenerator);
                            r1 = mutex5;
                            z = poTokenWebView5;
                            String str1122 = (String) newPoTokenGenerator;
                            this.webPoTokenGenerator = z;
                            this.webPoTokenStreamingPot = str1122;
                            this.webPoTokenSessionId = str3;
                            Timber.Forest.tag(this.TAG);
                            ConnectionPool.d(new Object[0]);
                            z = r1;
                            i = i2;
                            str = str6;
                            PoTokenWebView poTokenWebView3222 = this.webPoTokenGenerator;
                            poTokenWebView3222.getClass();
                            str7 = this.webPoTokenStreamingPot;
                            str7.getClass();
                            if (i == 0) {
                            }
                            z.unlock(null);
                            anonymousClass3.L$0 = str;
                            anonymousClass3.L$1 = str3;
                            anonymousClass3.L$2 = null;
                            anonymousClass3.L$3 = str7;
                            anonymousClass3.Z$0 = z3;
                            anonymousClass3.Z$1 = z4;
                            anonymousClass3.label = 5;
                            newPoTokenGenerator = poTokenWebView3222.generatePoToken(str, anonymousClass3);
                            if (newPoTokenGenerator != coroutineSingletons) {
                            }
                        case 5:
                            z5 = anonymousClass3.Z$1;
                            z3 = anonymousClass3.Z$0;
                            str10 = (String) anonymousClass3.L$3;
                            str9 = (String) anonymousClass3.L$1;
                            str8 = (String) anonymousClass3.L$0;
                            try {
                                ResultKt.throwOnFailure(newPoTokenGenerator);
                                String str132 = (String) newPoTokenGenerator;
                                Timber.Forest.tag(this.TAG);
                                ConnectionPool.d(new Object[0]);
                                return new PoTokenResult(str10, str132);
                            } catch (Throwable th3) {
                                th = th3;
                                if (!z5) {
                                    throw th;
                                }
                                Timber.Forest.tag(this.TAG);
                                ConnectionPool.e(new Object[0]);
                                anonymousClass3.L$0 = null;
                                anonymousClass3.L$1 = null;
                                anonymousClass3.L$2 = null;
                                anonymousClass3.L$3 = null;
                                anonymousClass3.L$4 = null;
                                anonymousClass3.Z$0 = z3;
                                anonymousClass3.Z$1 = z5;
                                anonymousClass3.label = 6;
                                Object webClientPoToken = getWebClientPoToken(str8, str9, true, anonymousClass3);
                                return webClientPoToken == coroutineSingletons ? coroutineSingletons : webClientPoToken;
                            }
                        case 6:
                            ResultKt.throwOnFailure(newPoTokenGenerator);
                            return newPoTokenGenerator;
                        default:
                            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z = r1;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Throwable th6) {
            try {
                z.close();
            } catch (Throwable unused) {
            }
            throw th6;
        }
    }

    private final boolean getWebViewSupported() {
        return ((Boolean) this.webViewSupported.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean webViewSupported_delegate$lambda$0(PoTokenGenerator poTokenGenerator) {
        Object failure;
        try {
            failure = CookieManager.getInstance();
        } catch (Throwable th) {
            failure = new Result.Failure(th);
        }
        return !(failure instanceof Result.Failure);
    }

    public final Object close(Continuation continuation) throws Throwable {
        Object objClearGenerator = clearGenerator(continuation);
        return objClearGenerator == CoroutineSingletons.COROUTINE_SUSPENDED ? objClearGenerator : Unit.INSTANCE;
    }

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/metrolist/music/utils/potoken/PoTokenGenerator$Companion;", "", "<init>", "()V", "POTOKEN_TIMEOUT_MS", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getWebClientPoToken(String str, String str2, Continuation continuation) {
        C01951 c01951;
        if (continuation instanceof C01951) {
            c01951 = (C01951) continuation;
            int i = c01951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01951.label = i - Integer.MIN_VALUE;
            } else {
                c01951 = new C01951(continuation);
            }
        }
        Object objWithTimeout = c01951.result;
        int i2 = c01951.label;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
        } catch (BadWebViewException unused) {
            Timber.Forest.tag(this.TAG);
            ConnectionPool.e(new Object[0]);
            this.webViewBadImpl = true;
        } catch (TimeoutCancellationException unused2) {
            Timber.Forest.tag(this.TAG);
            ConnectionPool.w(new Object[0]);
            c01951.L$0 = null;
            c01951.L$1 = null;
            c01951.L$2 = null;
            c01951.label = 2;
            if (clearGenerator(c01951) == obj) {
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            Timber.Forest.tag(this.TAG);
            String simpleName = Reflection.getOrCreateKotlinClass(e2.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "unknown";
            }
            "PO token generation failed type=".concat(simpleName);
            ConnectionPool.e(new Object[0]);
            throw e2;
        }
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithTimeout);
            ConnectionPool connectionPool = Timber.Forest;
            connectionPool.tag(this.TAG);
            getWebViewSupported();
            ConnectionPool.d(new Object[0]);
            if (getWebViewSupported() && !this.webViewBadImpl) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(str, str2, null);
                c01951.L$0 = null;
                c01951.L$1 = null;
                c01951.label = 1;
                objWithTimeout = AwaitKt.withTimeout(POTOKEN_TIMEOUT_MS, anonymousClass2, c01951);
                if (objWithTimeout == obj) {
                    return obj;
                }
            } else {
                connectionPool.tag(this.TAG);
                getWebViewSupported();
                ConnectionPool.d(new Object[0]);
                return null;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(objWithTimeout);
                return null;
            }
            ResultKt.throwOnFailure(objWithTimeout);
        }
        return (PoTokenResult) objWithTimeout;
    }
}
