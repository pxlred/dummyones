package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class iw4 {
    public static final xz6 a;

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        r1 = r1.invoke(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0034, code lost:
    
        if ((r1 instanceof defpackage.xz6) == false) goto L7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0036, code lost:
    
        r1 = (defpackage.xz6) r1;
     */
    static {
        Object tg7Var;
        try {
            ClassLoader classLoader = qo7.class.getClassLoader();
            classLoader.getClass();
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalSavedStateRegistryOwner", null);
            Annotation[] annotations = method.getAnnotations();
            annotations.getClass();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                } else if (annotations[i] instanceof y02) {
                    break;
                } else {
                    i++;
                }
            }
            tg7Var = null;
        } catch (Throwable th) {
            tg7Var = new tg7(th);
        }
        xz6 rb2Var = (xz6) (tg7Var instanceof tg7 ? null : tg7Var);
        if (rb2Var == null) {
            rb2Var = new rb2(new bv4((byte) 6), (byte) 1);
        }
        a = rb2Var;
    }
}
