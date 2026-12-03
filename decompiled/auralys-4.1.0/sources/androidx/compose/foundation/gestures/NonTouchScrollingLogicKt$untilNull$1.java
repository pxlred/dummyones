package androidx.compose.foundation.gestures;

import com.metrolist.innertubex.extraction.YtConfigParserImpl;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ReversedListReadOnly;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;
import kotlin.text.MatcherMatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.internal._UtilJvmKt$$ExternalSyntheticLambda0;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final class NonTouchScrollingLogicKt$untilNull$1 extends RestrictedSuspendLambda implements Function2 {
    public final /* synthetic */ Object $builderAction;
    public final /* synthetic */ byte $r8$classId = 1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public boolean label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonTouchScrollingLogicKt$untilNull$1(YtConfigParserImpl ytConfigParserImpl, String str, Continuation continuation) {
        super(2, continuation);
        this.L$0 = ytConfigParserImpl;
        this.$builderAction = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.$r8$classId;
        Object obj2 = this.$builderAction;
        switch (b) {
            case 0:
                NonTouchScrollingLogicKt$untilNull$1 nonTouchScrollingLogicKt$untilNull$1 = new NonTouchScrollingLogicKt$untilNull$1((Function0) obj2, continuation);
                nonTouchScrollingLogicKt$untilNull$1.L$0 = obj;
                return nonTouchScrollingLogicKt$untilNull$1;
            default:
                NonTouchScrollingLogicKt$untilNull$1 nonTouchScrollingLogicKt$untilNull$12 = new NonTouchScrollingLogicKt$untilNull$1((YtConfigParserImpl) this.L$0, (String) obj2, continuation);
                nonTouchScrollingLogicKt$untilNull$12.L$1 = obj;
                return nonTouchScrollingLogicKt$untilNull$12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        SequenceScope sequenceScope = (SequenceScope) obj;
        Continuation continuation = (Continuation) obj2;
        switch (b) {
        }
        return ((NonTouchScrollingLogicKt$untilNull$1) create(sequenceScope, continuation)).invokeSuspend(unit);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0088 -> B:25:0x0089). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        SequenceScope sequenceScope;
        Object objInvoke;
        String str;
        byte b = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.$builderAction;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (b) {
            case 0:
                boolean z = this.label;
                if (!z) {
                    ResultKt.throwOnFailure(obj);
                    sequenceScope = (SequenceScope) this.L$0;
                    objInvoke = ((Function0) obj2).invoke();
                    if (objInvoke != null) {
                    }
                } else {
                    if (!z) {
                        _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj3 = this.L$1;
                    sequenceScope = (SequenceScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    if (obj3 == null) {
                        return unit;
                    }
                    objInvoke = ((Function0) obj2).invoke();
                    if (objInvoke != null) {
                        this.L$0 = sequenceScope;
                        this.L$1 = objInvoke;
                        this.label = true;
                        sequenceScope.yield(objInvoke, this);
                        return coroutineSingletons;
                    }
                    obj3 = null;
                    if (obj3 == null) {
                    }
                    objInvoke = ((Function0) obj2).invoke();
                    if (objInvoke != null) {
                    }
                }
            default:
                SequenceScope sequenceScope2 = (SequenceScope) this.L$1;
                boolean z2 = this.label;
                if (z2) {
                    if (z2) {
                        ResultKt.throwOnFailure(obj);
                        return unit;
                    }
                    _UtilJvmKt$$ExternalSyntheticLambda0.m$2("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                MatcherMatchResult matcherMatchResultFind$default = Regex.find$default(YtConfigParserImpl.LOOSE_PLAYER_URL_PATTERN, StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace((String) obj2, "\\/", "/", false), "\\u0026", "&", false));
                if (matcherMatchResultFind$default == null || (str = (String) ((ReversedListReadOnly) matcherMatchResultFind$default.getGroupValues()).get(1)) == null) {
                    return unit;
                }
                this.L$1 = null;
                this.label = true;
                sequenceScope2.yield(str, this);
                return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NonTouchScrollingLogicKt$untilNull$1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.$builderAction = function0;
    }
}
