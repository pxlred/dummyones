package com.metrolist.music.discord;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.ConnectionPool;
import okhttp3.WebSocket;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;
import okhttp3.internal.ws.RealWebSocket;
import timber.log.Timber;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class DiscordGateway$startHeartbeat$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ long $jittered;
    public long J$0;
    public /* synthetic */ Object L$0;
    public boolean label;
    public final /* synthetic */ DiscordGateway this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscordGateway$startHeartbeat$1(DiscordGateway discordGateway, long j, Continuation continuation) {
        super(2, continuation);
        this.this$0 = discordGateway;
        this.$jittered = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DiscordGateway$startHeartbeat$1 discordGateway$startHeartbeat$1 = new DiscordGateway$startHeartbeat$1(this.this$0, this.$jittered, continuation);
        discordGateway$startHeartbeat$1.L$0 = obj;
        return discordGateway$startHeartbeat$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscordGateway$startHeartbeat$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003b -> B:16:0x003e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        long j;
        Object failure;
        Unit unit = Unit.INSTANCE;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z = this.label;
        if (!z) {
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (AwaitKt.isActive(coroutineScope)) {
                j = this.$jittered;
                this.L$0 = coroutineScope;
                this.J$0 = jCurrentTimeMillis;
                this.label = true;
                if (AwaitKt.delay(j, this) == coroutineSingletons) {
                }
                if (AwaitKt.isActive(coroutineScope)) {
                }
            }
            return unit;
        }
        if (!z) {
            _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jCurrentTimeMillis = this.J$0;
        ResultKt.throwOnFailure(obj);
        if (AwaitKt.isActive(coroutineScope) && this.this$0.isOpen) {
            if (this.this$0.lastAckAtMs.get() >= jCurrentTimeMillis) {
                Timber.Forest.tag("DiscordSvc");
                ConnectionPool.w(new Long(this.$jittered));
                WebSocket webSocket = this.this$0.webSocket;
                if (webSocket != null) {
                    ((RealWebSocket) webSocket).close(4000, "heartbeat timeout");
                }
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
                DiscordGateway discordGateway = this.this$0;
                try {
                } catch (Throwable th) {
                    failure = new Result.Failure(th);
                }
                discordGateway.heartbeat(discordGateway._currentSeq);
                failure = unit;
                if (Result.m1866exceptionOrNullimpl(failure) != null) {
                    Timber.Forest.tag("DiscordSvc");
                    ConnectionPool.w$1(new Object[0]);
                }
                if (AwaitKt.isActive(coroutineScope) && this.this$0.isOpen) {
                    j = this.$jittered;
                    this.L$0 = coroutineScope;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = true;
                    if (AwaitKt.delay(j, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    if (AwaitKt.isActive(coroutineScope)) {
                        if (this.this$0.lastAckAtMs.get() >= jCurrentTimeMillis) {
                        }
                    }
                }
            }
        }
        return unit;
    }
}
