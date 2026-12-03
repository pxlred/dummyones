package kotlinx.io.files;

import java.io.File;
import okio.Path;

/* compiled from: r8-map-id-784ebb21e2544a232bb05d6c6532484f7cac232a67ed266b53301d1128674b41 */
/* loaded from: classes.dex */
public abstract class FileSystemJvmKt {
    public static final Path.Companion SystemFileSystem = new Path.Companion(13);

    static {
        String property = System.getProperty("java.io.tmpdir");
        property.getClass();
        new File(property);
    }
}
