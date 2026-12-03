package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class ProvidableCompositionLocal {
    public final LazyValueHolder defaultValueHolder;

    public ProvidableCompositionLocal(Function0 function0) {
        this.defaultValueHolder = new LazyValueHolder(function0);
    }

    public abstract ProvidedValue defaultProvidedValue$runtime(Object obj);

    public ValueHolder getDefaultValueHolder$runtime() {
        return this.defaultValueHolder;
    }

    public final ProvidedValue providesComputed(Function1 function1) {
        return new ProvidedValue(this, null, false, null, function1, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034 A[PHI: r4
      0x0034: PHI (r4v2 androidx.compose.runtime.DynamicValueHolder) = (r4v6 androidx.compose.runtime.DynamicValueHolder), (r4v7 androidx.compose.runtime.DynamicValueHolder) binds: [B:21:0x0040, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ValueHolder updatedStateOf$runtime(ProvidedValue providedValue, ValueHolder valueHolder) {
        DynamicValueHolder dynamicValueHolder;
        DynamicValueHolder dynamicValueHolder2 = null;
        if (valueHolder instanceof DynamicValueHolder) {
            if (providedValue.isDynamic) {
                dynamicValueHolder2 = (DynamicValueHolder) valueHolder;
                dynamicValueHolder2.state.setValue(providedValue.getEffectiveValue$runtime());
            }
        } else if (valueHolder instanceof StaticValueHolder) {
            if ((providedValue.explicitNull || providedValue.providedValue != null) && !providedValue.isDynamic) {
                StaticValueHolder staticValueHolder = (StaticValueHolder) valueHolder;
                boolean zAreEqual = Intrinsics.areEqual(providedValue.getEffectiveValue$runtime(), staticValueHolder.value);
                dynamicValueHolder = staticValueHolder;
                if (zAreEqual) {
                    dynamicValueHolder2 = dynamicValueHolder;
                }
            }
        } else if (valueHolder instanceof ComputedValueHolder) {
            Function1 function1 = providedValue.compute;
            ComputedValueHolder computedValueHolder = (ComputedValueHolder) valueHolder;
            Function1 function12 = computedValueHolder.compute;
            dynamicValueHolder = computedValueHolder;
            if (function1 == function12) {
            }
        }
        if (dynamicValueHolder2 != null) {
            return dynamicValueHolder2;
        }
        if (!providedValue.isDynamic) {
            Function1 function13 = providedValue.compute;
            return function13 != null ? new ComputedValueHolder(function13) : new StaticValueHolder(providedValue.getEffectiveValue$runtime());
        }
        Object obj = providedValue.providedValue;
        NeverEqualPolicy neverEqualPolicy = providedValue.mutationPolicy;
        if (neverEqualPolicy == null) {
            neverEqualPolicy = NeverEqualPolicy.INSTANCE$3;
        }
        return new DynamicValueHolder(new ParcelableSnapshotMutableState(obj, neverEqualPolicy));
    }
}
