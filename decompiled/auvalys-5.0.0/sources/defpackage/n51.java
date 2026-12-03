package defpackage;

import java.util.zip.GZIPInputStream;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class n51 {
    public static final p34 a = o32.e(new h11((byte) 11));

    public static ee9 a(GZIPInputStream gZIPInputStream) {
        w44 w44VarSerializer = h34.Companion.serializer();
        p34 p34Var = a;
        p34Var.getClass();
        w44VarSerializer.getClass();
        u67 u67Var = new u67(new or1(gZIPInputStream), new char[16384], p34Var.a);
        if (u67Var.w() == 8) {
            u67Var.h((byte) 8);
            return new ee9(nx7.b0(new f44(new q34(p34Var, u67Var, w44VarSerializer), (byte) 0)), new h11((byte) 12));
        }
        String strI0 = eh9.I0((byte) 8);
        int i = u67Var.Y;
        int i2 = i > 0 ? i - 1 : i;
        dt dtVar = u67Var.m0;
        s1.r(u67Var, u06.o("Expected ", strI0, ", but had '", (i == dtVar.Y || i2 < 0) ? "EOF" : String.valueOf(dtVar.X[i2]), "' instead"), i2, null, 4);
        throw null;
    }
}
