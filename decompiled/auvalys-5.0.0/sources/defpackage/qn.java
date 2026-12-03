package defpackage;

import java.io.File;
import java.io.FileFilter;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class qn implements FileFilter {
    public final /* synthetic */ byte a;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.a) {
            case 0:
                String name = file.getName();
                name.getClass();
                return zp8.F(name, ".mp4", false);
            case 1:
                String name2 = file.getName();
                name2.getClass();
                return zp8.N(name2, "migrate-", false);
            default:
                String name3 = file.getName();
                name3.getClass();
                return zp8.F(name3, ".a.json", false);
        }
    }
}
