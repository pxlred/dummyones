package coil3;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class SingletonImageLoader {
    public static final /* synthetic */ AtomicReference reference = new AtomicReference(null);

    /* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
    public interface Factory {
        RealImageLoader newImageLoader(Context context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final RealImageLoader get(Context context) {
        RealImageLoader realImageLoader;
        RealImageLoader realImageLoader2;
        AtomicReference atomicReference = reference;
        Object obj = atomicReference.get();
        RealImageLoader realImageLoader3 = obj instanceof RealImageLoader ? (RealImageLoader) obj : null;
        if (realImageLoader3 != null) {
            return realImageLoader3;
        }
        RealImageLoader realImageLoaderNewImageLoader = null;
        while (true) {
            Object obj2 = atomicReference.get();
            if (obj2 instanceof RealImageLoader) {
                realImageLoader = (RealImageLoader) obj2;
                realImageLoader2 = realImageLoaderNewImageLoader;
            } else {
                if (realImageLoaderNewImageLoader == null) {
                    Context applicationContext = context.getApplicationContext();
                    Factory factory = obj2 instanceof Factory ? (Factory) obj2 : null;
                    if (factory != null) {
                        realImageLoaderNewImageLoader = factory.newImageLoader(applicationContext);
                    } else {
                        Factory factory2 = applicationContext instanceof Factory ? (Factory) applicationContext : null;
                        realImageLoaderNewImageLoader = factory2 != null ? factory2.newImageLoader(applicationContext) : SingletonImageLoaderKt.DefaultSingletonImageLoaderFactory.newImageLoader(applicationContext);
                    }
                }
                realImageLoader = realImageLoaderNewImageLoader;
                realImageLoader2 = realImageLoader;
            }
            while (!atomicReference.compareAndSet(obj2, realImageLoader)) {
                if (atomicReference.get() != obj2) {
                    break;
                }
            }
            return realImageLoader;
            realImageLoaderNewImageLoader = realImageLoader2;
        }
    }
}
