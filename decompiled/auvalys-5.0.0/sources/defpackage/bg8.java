package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class bg8 extends vt8 implements v13 {
    public final /* synthetic */ byte i0;
    public final /* synthetic */ ig8 j0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bg8(ig8 ig8Var, ek1 ek1Var, byte b) {
        super(2, ek1Var);
        this.i0 = b;
        this.j0 = ig8Var;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        byte b = this.i0;
        dj9 dj9Var = dj9.a;
        im1 im1Var = (im1) obj;
        ek1 ek1Var = (ek1) obj2;
        switch (b) {
        }
        return ((bg8) o(ek1Var, im1Var)).q(dj9Var);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        byte b = this.i0;
        ig8 ig8Var = this.j0;
        switch (b) {
            case 0:
                return new bg8(ig8Var, ek1Var, (byte) 0);
            default:
                return new bg8(ig8Var, ek1Var, (byte) 1);
        }
    }

    @Override // defpackage.t90
    public final Object q(Object obj) throws IOException {
        switch (this.i0) {
            case 0:
                x32.R(obj);
                return Boolean.valueOf(this.j0.o.delete());
            default:
                x32.R(obj);
                File parentFile = this.j0.o.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File file = new File(this.j0.o.getParentFile(), "queries.tmp");
                Map map = this.j0.p;
                LinkedHashMap linkedHashMap = new LinkedHashMap(r65.g0(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    linkedHashMap.put(entry.getKey(), i34.b((String) entry.getValue()));
                }
                kp2.B0(file, new x34(linkedHashMap).toString(), cx0.a);
                return Boolean.valueOf(file.renameTo(this.j0.o));
        }
    }
}
