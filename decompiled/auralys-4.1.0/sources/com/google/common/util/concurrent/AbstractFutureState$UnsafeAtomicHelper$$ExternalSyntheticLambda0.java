package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFutureState;
import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public final /* synthetic */ class AbstractFutureState$UnsafeAtomicHelper$$ExternalSyntheticLambda0 implements PrivilegedExceptionAction {
    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        Unsafe unsafe = AbstractFutureState.UnsafeAtomicHelper.UNSAFE;
        for (Field field : Unsafe.class.getDeclaredFields()) {
            field.setAccessible(true);
            Object obj = field.get(null);
            if (Unsafe.class.isInstance(obj)) {
                return (Unsafe) Unsafe.class.cast(obj);
            }
        }
        throw new NoSuchFieldError("the Unsafe");
    }
}
