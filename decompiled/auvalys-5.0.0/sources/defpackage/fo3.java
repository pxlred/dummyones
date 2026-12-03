package defpackage;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fo3 implements sr5 {
    @Override // defpackage.sr5
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final go3 u(String str) throws ur5 {
        try {
            return new go3(new ao5(new so2(new FileOutputStream(str))));
        } catch (FileNotFoundException e) {
            throw new ur5("Error creating file output stream", e);
        }
    }

    @Override // defpackage.sr5
    public final fm3 c(int i) {
        if (i == 2) {
            return ao5.k0;
        }
        if (i == 1) {
            return ao5.l0;
        }
        xt2 xt2Var = fm3.Y;
        return jd7.i0;
    }
}
