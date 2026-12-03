package androidx.room;

import androidx.room.ObservedTableStates;
import androidx.room.coroutines.PooledConnectionImpl;
import io.ktor.util.PathKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1 extends SuspendLambda implements Function2 {
    public final /* synthetic */ Transactor $connection;
    public final /* synthetic */ ObservedTableStates.ObserveOp[] $tablesToSync;
    public int I$0;
    public int I$1;
    public int I$2;
    public ObservedTableStates.ObserveOp[] L$0;
    public TriggerBasedInvalidationTracker L$1;
    public Transactor L$2;
    public byte label;
    public final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(ObservedTableStates.ObserveOp[] observeOpArr, TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, Transactor transactor, Continuation continuation) {
        super(2, continuation);
        this.$tablesToSync = observeOpArr;
        this.this$0 = triggerBasedInvalidationTracker;
        this.$connection = transactor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1(this.$tablesToSync, this.this$0, this.$connection, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$syncTriggers$2$1$1$1) create((PooledConnectionImpl.TransactionImpl) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006f, code lost:
    
        if (r7.startTrackingTable(r6, r12, r11) == r10) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int length;
        int i;
        Transactor transactor;
        ObservedTableStates.ObserveOp[] observeOpArr;
        int i2;
        TriggerBasedInvalidationTracker triggerBasedInvalidationTracker;
        byte b = this.label;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            ObservedTableStates.ObserveOp[] observeOpArr2 = this.$tablesToSync;
            length = observeOpArr2.length;
            i = 0;
            TriggerBasedInvalidationTracker triggerBasedInvalidationTracker2 = this.this$0;
            transactor = this.$connection;
            observeOpArr = observeOpArr2;
            i2 = 0;
            triggerBasedInvalidationTracker = triggerBasedInvalidationTracker2;
            if (i >= length) {
            }
        } else {
            if (b != 1 && b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            length = this.I$2;
            i = this.I$1;
            int i3 = this.I$0;
            transactor = this.L$2;
            triggerBasedInvalidationTracker = this.L$1;
            observeOpArr = this.L$0;
            ResultKt.throwOnFailure(obj);
            i2 = i3;
            i++;
            if (i >= length) {
                int i4 = i2 + 1;
                int iOrdinal = observeOpArr[i].ordinal();
                if (iOrdinal != 0) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            PathKt$$ExternalSyntheticBUOutline0.m$1();
                            return null;
                        }
                        this.L$0 = observeOpArr;
                        this.L$1 = triggerBasedInvalidationTracker;
                        this.L$2 = transactor;
                        this.I$0 = i4;
                        this.I$1 = i;
                        this.I$2 = length;
                        this.label = (byte) 2;
                        if (triggerBasedInvalidationTracker.stopTrackingTable(transactor, i2, this) != coroutineSingletons) {
                            i3 = i4;
                            i2 = i3;
                        }
                        return coroutineSingletons;
                    }
                    this.L$0 = observeOpArr;
                    this.L$1 = triggerBasedInvalidationTracker;
                    this.L$2 = transactor;
                    this.I$0 = i4;
                    this.I$1 = i;
                    this.I$2 = length;
                    this.label = (byte) 1;
                    i++;
                    if (i >= length) {
                        return Unit.INSTANCE;
                    }
                } else {
                    i2 = i4;
                    i++;
                    if (i >= length) {
                    }
                }
            }
        }
    }
}
