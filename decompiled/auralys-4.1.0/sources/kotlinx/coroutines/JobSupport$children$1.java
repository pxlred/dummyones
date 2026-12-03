package kotlinx.coroutines;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes2.dex */
public final class JobSupport$children$1 extends RestrictedSuspendLambda implements Function2 {
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public NodeList L$3;
    public ChildHandleNode L$4;
    public byte label;
    public final /* synthetic */ JobSupport this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JobSupport$children$1(Continuation continuation, JobSupport jobSupport) {
        super(2, continuation);
        this.this$0 = jobSupport;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        JobSupport$children$1 jobSupport$children$1 = new JobSupport$children$1(continuation, this.this$0);
        jobSupport$children$1.L$0 = obj;
        return jobSupport$children$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((JobSupport$children$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0061 -> B:25:0x0077). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        NodeList list;
        int i;
        NodeList nodeList;
        LockFreeLinkedListNode nextNode;
        int i2;
        SequenceScope sequenceScope = (SequenceScope) this.L$0;
        byte b = this.label;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (b == 0) {
            ResultKt.throwOnFailure(obj);
            Object state$kotlinx_coroutines_core = this.this$0.getState$kotlinx_coroutines_core();
            if (state$kotlinx_coroutines_core instanceof ChildHandleNode) {
                JobSupport jobSupport = ((ChildHandleNode) state$kotlinx_coroutines_core).childJob;
                this.L$0 = null;
                this.label = (byte) 1;
                sequenceScope.yield(jobSupport, this);
                return coroutineSingletons;
            }
            if ((state$kotlinx_coroutines_core instanceof Incomplete) && (list = ((Incomplete) state$kotlinx_coroutines_core).getList()) != null) {
                Object next = list.getNext();
                next.getClass();
                i = 0;
                nodeList = list;
                nextNode = (LockFreeLinkedListNode) next;
                i2 = 0;
                if (!nextNode.equals(nodeList)) {
                }
            }
        } else if (b == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (b != 2) {
                _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$1;
            i = this.I$0;
            nextNode = this.L$4;
            nodeList = this.L$3;
            ResultKt.throwOnFailure(obj);
            nextNode = nextNode.getNextNode();
            if (!nextNode.equals(nodeList)) {
                if (nextNode instanceof ChildHandleNode) {
                    ChildHandleNode childHandleNode = (ChildHandleNode) nextNode;
                    JobSupport jobSupport2 = childHandleNode.childJob;
                    this.L$0 = sequenceScope;
                    this.L$3 = nodeList;
                    this.L$4 = childHandleNode;
                    this.I$0 = i;
                    this.I$1 = i2;
                    this.label = (byte) 2;
                    sequenceScope.yield(jobSupport2, this);
                    return coroutineSingletons;
                }
                nextNode = nextNode.getNextNode();
                if (!nextNode.equals(nodeList)) {
                }
            }
        }
        return Unit.INSTANCE;
    }
}
