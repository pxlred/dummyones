package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public class h70 implements ht7 {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public h70(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        jt7 jt7Var = j2 == 0 ? jt7.c : new jt7(0L, j2);
        this.c = new gt7(jt7Var, jt7Var);
    }

    @Override // defpackage.ht7
    public final boolean b() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.ht7
    public final gt7 e(long j) {
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                i70 i70Var = (i70) obj;
                gt7 gt7VarB = i70Var.i[0].b(j);
                while (true) {
                    f21[] f21VarArr = i70Var.i;
                    if (i >= f21VarArr.length) {
                        return gt7VarB;
                    }
                    gt7 gt7VarB2 = f21VarArr[i].b(j);
                    if (gt7VarB2.a.b < gt7VarB.a.b) {
                        gt7VarB = gt7VarB2;
                    }
                    i++;
                }
            case 1:
                vq2 vq2Var = (vq2) obj;
                vq2Var.k.getClass();
                xd5 xd5Var = vq2Var.k;
                long[] jArr = (long[]) xd5Var.Y;
                long[] jArr2 = (long[]) xd5Var.Z;
                int iD = ao9.d(jArr, ao9.i((vq2Var.e * j) / 1000000, 0L, vq2Var.j - 1), false);
                long j2 = iD == -1 ? 0L : jArr[iD];
                long j3 = iD != -1 ? jArr2[iD] : 0L;
                int i2 = vq2Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                jt7 jt7Var = new jt7(j4, j3 + j5);
                if (j4 == j || iD == jArr.length - 1) {
                    return new gt7(jt7Var, jt7Var);
                }
                int i3 = iD + 1;
                return new gt7(jt7Var, new jt7((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (gt7) obj;
        }
    }

    @Override // defpackage.ht7
    public final long g() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((vq2) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h70(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ h70(byte b, long j, Object obj) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
