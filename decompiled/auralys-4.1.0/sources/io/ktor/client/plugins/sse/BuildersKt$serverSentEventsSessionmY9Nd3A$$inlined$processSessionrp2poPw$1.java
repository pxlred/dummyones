package io.ktor.client.plugins.sse;

import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.statement.DispatcherSwitching_jvmKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.utils.ExceptionUtilsJvmKt;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import io.ktor.util.reflect.TypeInfo;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeReference;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.JobSupport;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "io/ktor/client/plugins/sse/BuildersKt$processSession$2"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt$processSession$2", f = "builders.kt", l = {1270, 1274, 1280, 1300, 1300}, m = "invokeSuspend", v = 1)
/* renamed from: io.ktor.client.plugins.sse.BuildersKt$serverSentEventsSession-mY9Nd3A$$inlined$processSession-rp2poPw$1, reason: invalid class name */
/* loaded from: classes.dex */
public final class BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ CompletableDeferred $sessionDeferred;
    final /* synthetic */ HttpStatement $statement;
    final /* synthetic */ HttpClient $this_processSession;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n¨\u0006\u0004"}, d2 = {"<anonymous>", "R", "Lkotlinx/coroutines/CoroutineScope;", "io/ktor/client/statement/HttpStatement$body$4$1", "io/ktor/client/plugins/sse/BuildersKt$processSession$2$invokeSuspend$$inlined$body$1"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.sse.BuildersKt$serverSentEventsSession-mY9Nd3A$$inlined$processSession-rp2poPw$1$1", f = "builders.kt", l = {250}, m = "invokeSuspend", v = 1)
    /* renamed from: io.ktor.client.plugins.sse.BuildersKt$serverSentEventsSession-mY9Nd3A$$inlined$processSession-rp2poPw$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ HttpResponse $response;
        final /* synthetic */ CompletableDeferred $sessionDeferred$inlined;
        int I$0;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpResponse httpResponse, Continuation continuation, CompletableDeferred completableDeferred) {
            super(2, continuation);
            this.$response = httpResponse;
            this.$sessionDeferred$inlined = completableDeferred;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$response, continuation, this.$sessionDeferred$inlined);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            TypeReference typeReferenceTypeOf;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HttpClientCall call = this.$response.getCall();
                ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ClientSSESessionWithDeserialization.class);
                try {
                    typeReferenceTypeOf = Reflection.typeOf(ClientSSESessionWithDeserialization.class);
                } catch (Throwable unused) {
                    typeReferenceTypeOf = null;
                }
                TypeInfo typeInfo = new TypeInfo((KClass<?>) orCreateKotlinClass, false, (KType) typeReferenceTypeOf);
                this.L$0 = null;
                this.I$0 = 0;
                this.label = 1;
                obj = call.bodyNullable(typeInfo, this);
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            if (obj == null) {
                PathKt$$ExternalSyntheticBUOutline0.m("null cannot be cast to non-null type io.ktor.client.plugins.sse.ClientSSESessionWithDeserialization");
                return null;
            }
            ((CompletableDeferredImpl) this.$sessionDeferred$inlined).makeCompleting$kotlinx_coroutines_core((ClientSSESessionWithDeserialization) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1(HttpStatement httpStatement, CompletableDeferred completableDeferred, HttpClient httpClient, Continuation continuation) {
        super(2, continuation);
        this.$statement = httpStatement;
        this.$sessionDeferred = completableDeferred;
        this.$this_processSession = httpClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1(this.$statement, this.$sessionDeferred, this.$this_processSession, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BuildersKt$serverSentEventsSessionmY9Nd3A$$inlined$processSessionrp2poPw$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0151, code lost:
    
        if (r0 == r10) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0175, code lost:
    
        if (r11.cleanup(r8, r3, r16) != r10) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0132 A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x006b, blocks: (B:22:0x0064, B:56:0x0132, B:61:0x0154, B:62:0x015b, B:27:0x007f), top: B:79:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0154 A[Catch: all -> 0x006b, TRY_ENTER, TryCatch #5 {all -> 0x006b, blocks: (B:22:0x0064, B:56:0x0132, B:61:0x0154, B:62:0x015b, B:27:0x007f), top: B:79:0x000f }] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v9, types: [io.ktor.client.statement.HttpStatement] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v4, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        Object objFetchStreamingResponse;
        HttpStatement httpStatement;
        int i;
        int i2;
        CompletableDeferred completableDeferred;
        int i3;
        ?? r7;
        TypeReference typeReferenceTypeOf;
        Object objBodyNullable;
        HttpResponse httpResponse;
        int i4;
        int i5;
        int i6;
        HttpStatement httpStatement2;
        Object objWithContext;
        int i7;
        ?? r11;
        int i8 = this.label;
        Unit unit = Unit.INSTANCE;
        int i9 = 3;
        int i10 = 2;
        int i11 = 1;
        HttpResponse httpResponse2 = null;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        try {
            try {
                try {
                    try {
                    } catch (Throwable th2) {
                        ((CompletableDeferredImpl) this.$sessionDeferred).completeExceptionally(BuildersKt.mapToSSEException(this.$this_processSession, null, null, th2));
                    }
                } catch (CancellationException e) {
                    ((JobSupport) this.$sessionDeferred).cancelInternal(e);
                }
                try {
                    if (i8 == 0) {
                        ResultKt.throwOnFailure(obj);
                        HttpStatement httpStatement3 = this.$statement;
                        CompletableDeferred completableDeferred2 = this.$sessionDeferred;
                        this.L$0 = httpStatement3;
                        this.L$1 = completableDeferred2;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.I$2 = 0;
                        this.label = 1;
                        objFetchStreamingResponse = httpStatement3.fetchStreamingResponse(this);
                        if (objFetchStreamingResponse == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        httpStatement = httpStatement3;
                        i = 0;
                        i2 = 0;
                        completableDeferred = completableDeferred2;
                        i3 = 0;
                    } else if (i8 == 1) {
                        int i12 = this.I$2;
                        int i13 = this.I$1;
                        int i14 = this.I$0;
                        CompletableDeferred completableDeferred3 = (CompletableDeferred) this.L$1;
                        HttpStatement httpStatement4 = (HttpStatement) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        httpStatement = httpStatement4;
                        i2 = i14;
                        i3 = i12;
                        completableDeferred = completableDeferred3;
                        i = i13;
                        objFetchStreamingResponse = obj;
                    } else if (i8 == 2) {
                        i4 = this.I$2;
                        i5 = this.I$1;
                        int i15 = this.I$0;
                        httpResponse = (HttpResponse) this.L$1;
                        HttpStatement httpStatement5 = (HttpStatement) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objWithContext = obj;
                        i7 = i15;
                        r11 = httpStatement5;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = objWithContext;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = i7;
                        this.I$1 = i5;
                        this.I$2 = i4;
                        this.label = 4;
                        Object objCleanup = r11.cleanup(httpResponse, null, this);
                        r7 = i7;
                        i3 = r11;
                    } else {
                        if (i8 != 3) {
                            if (i8 == 4) {
                                ResultKt.throwOnFailure(obj);
                                return unit;
                            }
                            if (i8 != 5) {
                                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            th = (Throwable) this.L$3;
                            ResultKt.throwOnFailure(obj);
                            throw th;
                        }
                        i4 = this.I$2;
                        i5 = this.I$1;
                        int i16 = this.I$0;
                        httpResponse = (HttpResponse) this.L$2;
                        completableDeferred = (CompletableDeferred) this.L$1;
                        HttpStatement httpStatement6 = (HttpStatement) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objBodyNullable = obj;
                        i6 = i16;
                        httpStatement2 = httpStatement6;
                        if (objBodyNullable != null) {
                            throw new NullPointerException("null cannot be cast to non-null type io.ktor.client.plugins.sse.ClientSSESessionWithDeserialization");
                        }
                        ((CompletableDeferredImpl) completableDeferred).makeCompleting$kotlinx_coroutines_core((ClientSSESessionWithDeserialization) objBodyNullable);
                        objWithContext = unit;
                        i7 = i6;
                        r11 = httpStatement2;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = objWithContext;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = i7;
                        this.I$1 = i5;
                        this.I$2 = i4;
                        this.label = 4;
                        Object objCleanup2 = r11.cleanup(httpResponse, null, this);
                        r7 = i7;
                        i3 = r11;
                    }
                    if (DispatcherSwitching_jvmKt.getUseEngineDispatcher()) {
                        CoroutineContext.Element element = r7.getCoroutineContext().get(ContinuationInterceptor$Key.$$INSTANCE);
                        element.getClass();
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(r7, null, completableDeferred);
                        this.L$0 = httpStatement;
                        this.L$1 = r7;
                        this.I$0 = i2;
                        this.I$1 = i;
                        this.I$2 = i3;
                        this.label = 2;
                        objWithContext = AwaitKt.withContext(element, anonymousClass1, this);
                        if (objWithContext == coroutineSingletons) {
                            r7 = r7;
                            i3 = i3;
                        } else {
                            httpResponse = r7;
                            i4 = i3;
                            i5 = i;
                            i7 = i2;
                            r11 = httpStatement;
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = objWithContext;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.I$0 = i7;
                            this.I$1 = i5;
                            this.I$2 = i4;
                            this.label = 4;
                            Object objCleanup22 = r11.cleanup(httpResponse, null, this);
                            r7 = i7;
                            i3 = r11;
                        }
                    } else {
                        HttpClientCall call = r7.getCall();
                        ClassReference orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ClientSSESessionWithDeserialization.class);
                        try {
                            typeReferenceTypeOf = Reflection.typeOf(ClientSSESessionWithDeserialization.class);
                        } catch (Throwable unused) {
                            typeReferenceTypeOf = null;
                        }
                        TypeInfo typeInfo = new TypeInfo((KClass<?>) orCreateKotlinClass, false, (KType) typeReferenceTypeOf);
                        this.L$0 = httpStatement;
                        this.L$1 = completableDeferred;
                        this.L$2 = r7;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.I$0 = i2;
                        this.I$1 = i;
                        this.I$2 = i3;
                        this.I$3 = 0;
                        this.label = 3;
                        objBodyNullable = call.bodyNullable(typeInfo, this);
                        r7 = r7;
                        i3 = i3;
                        if (objBodyNullable != coroutineSingletons) {
                            httpResponse = r7;
                            i4 = i3;
                            i5 = i;
                            i6 = i2;
                            httpStatement2 = httpStatement;
                            if (objBodyNullable != null) {
                            }
                        }
                    }
                    return coroutineSingletons;
                } catch (Throwable th3) {
                    th = th3;
                    httpResponse2 = r7;
                    i9 = i3;
                    i10 = i;
                    i11 = i2;
                    HttpStatement httpStatement7 = httpStatement;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        th = th4;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = th;
                        this.L$4 = null;
                        this.I$0 = i11;
                        this.I$1 = i10;
                        this.I$2 = i9;
                        this.label = 5;
                    }
                }
                r7 = (HttpResponse) objFetchStreamingResponse;
            } catch (CancellationException e2) {
                throw ExceptionUtilsJvmKt.unwrapCancellationException(e2);
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
