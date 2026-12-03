package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ks7 implements h13 {
    public final /* synthetic */ wp7 X;
    public final /* synthetic */ fk6 Y;
    public final /* synthetic */ ny3 Z;
    public final /* synthetic */ nj6 h0;

    public ks7(wp7 wp7Var, fk6 fk6Var, ny3 ny3Var, nj6 nj6Var) {
        this.X = wp7Var;
        this.Y = fk6Var;
        this.Z = ny3Var;
        this.h0 = nj6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        ((sp5) obj).getClass();
        wp7 wp7Var = this.X;
        if (wp7Var != null) {
            Map mapSingletonMap = Collections.singletonMap("id", this.Y.a);
            mapSingletonMap.getClass();
            if (!hl8.o(wp7Var, "playlist", mapSingletonMap)) {
                this.Z.b.b(this.h0);
            }
        }
        return dj9.a;
    }
}
