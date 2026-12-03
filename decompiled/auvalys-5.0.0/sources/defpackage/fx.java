package defpackage;

import java.util.List;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fx implements pj8 {
    public final List X;
    public final nh9 Y;
    public final h13 Z;
    public final e86 h0;
    public boolean i0 = true;

    public fx(List list, Object obj, nh9 nh9Var, eq eqVar, h13 h13Var, ii iiVar) {
        this.X = list;
        this.Y = nh9Var;
        this.Z = h13Var;
        this.h0 = n62.N(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:14:0x0032, B:35:0x0096, B:21:0x0047, B:23:0x004c, B:27:0x0073, B:33:0x008c), top: B:40:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0096 -> B:36:0x009f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        ex exVar;
        int size;
        List list;
        int i;
        ph9 ph9Var;
        if (fk1Var instanceof ex) {
            exVar = (ex) fk1Var;
            int i2 = exVar.n0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                exVar.n0 = i2 - Integer.MIN_VALUE;
            } else {
                exVar = new ex(this, fk1Var);
            }
        }
        Object obj = exVar.l0;
        int i3 = exVar.n0;
        dj9 dj9Var = dj9.a;
        h13 h13Var = this.Z;
        e86 e86Var = this.h0;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    size = exVar.k0;
                    int i4 = exVar.j0;
                    eg7 eg7Var = exVar.i0;
                    List list2 = exVar.h0;
                    x32.R(obj);
                    if (obj != null) {
                        nh9 nh9Var = this.Y;
                        e86Var.setValue(f72.Y(nh9Var.d, obj, eg7Var, nh9Var.b, nh9Var.c));
                        zl1 zl1Var = exVar.Y;
                        zl1Var.getClass();
                        boolean zK0 = y12.k0(zl1Var);
                        this.i0 = false;
                        ph9Var = new ph9(e86Var.getValue(), zK0);
                        h13Var.b(ph9Var);
                        return dj9Var;
                    }
                    exVar.h0 = list2;
                    exVar.i0 = null;
                    exVar.j0 = i4;
                    exVar.k0 = size;
                    exVar.n0 = 2;
                    Object objI = ur8.i(exVar);
                    jm1 jm1Var = jm1.X;
                    if (objI == jm1Var) {
                        return jm1Var;
                    }
                    i = i4;
                    list = list2;
                } else {
                    if (i3 != 2) {
                        qi0.p("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    size = exVar.k0;
                    i = exVar.j0;
                    list = exVar.h0;
                    x32.R(obj);
                }
                i++;
                if (i < size) {
                    ((eg7) list.get(i)).getClass();
                    i++;
                    if (i < size) {
                        zl1 zl1Var2 = exVar.Y;
                        zl1Var2.getClass();
                        boolean zK02 = y12.k0(zl1Var2);
                        this.i0 = false;
                        ph9Var = new ph9(e86Var.getValue(), zK02);
                        h13Var.b(ph9Var);
                        return dj9Var;
                    }
                }
            } else {
                x32.R(obj);
                List list3 = this.X;
                size = list3.size();
                list = list3;
                i = 0;
                if (i < size) {
                }
            }
        } catch (Throwable th) {
            zl1 zl1Var3 = exVar.Y;
            zl1Var3.getClass();
            boolean zK03 = y12.k0(zl1Var3);
            this.i0 = false;
            h13Var.b(new ph9(e86Var.getValue(), zK03));
            throw th;
        }
    }

    @Override // defpackage.pj8
    public final Object getValue() {
        return this.h0.getValue();
    }
}
