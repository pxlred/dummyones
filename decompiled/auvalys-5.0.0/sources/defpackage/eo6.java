package defpackage;

import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class eo6 {
    public final int a;
    public final f13 b;
    public final ReentrantLock c = new ReentrantLock();
    public int d;
    public boolean e;
    public final vh1[] f;
    public final bx7 g;
    public final et h;

    public eo6(int i, f13 f13Var) {
        this.a = i;
        this.b = f13Var;
        this.f = new vh1[i];
        int i2 = cx7.a;
        this.g = new bx7(i);
        this.h = new et(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fk1 fk1Var) {
        co6 co6Var;
        et etVar = this.h;
        if (fk1Var instanceof co6) {
            co6Var = (co6) fk1Var;
            int i = co6Var.j0;
            if ((i & Integer.MIN_VALUE) != 0) {
                co6Var.j0 = i - Integer.MIN_VALUE;
            } else {
                co6Var = new co6(this, fk1Var);
            }
        }
        Object obj = co6Var.h0;
        int i2 = co6Var.j0;
        bx7 bx7Var = this.g;
        if (i2 == 0) {
            x32.R(obj);
            co6Var.j0 = 1;
            Object objA = bx7Var.a(co6Var);
            jm1 jm1Var = jm1.X;
            if (objA == jm1Var) {
                return jm1Var;
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x32.R(obj);
        }
        try {
            ReentrantLock reentrantLock = this.c;
            reentrantLock.lock();
            try {
                if (this.e) {
                    w02.B0(21, "Connection pool is closed");
                    throw null;
                }
                if (etVar.isEmpty() && this.d < this.a) {
                    vh1 vh1Var = new vh1((pm7) this.b.a());
                    vh1[] vh1VarArr = this.f;
                    int i3 = this.d;
                    this.d = i3 + 1;
                    vh1VarArr[i3] = vh1Var;
                    etVar.addLast(vh1Var);
                }
                return (vh1) etVar.removeLast();
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            bx7Var.c();
            throw th;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:11|(2:49|12)|25|45|30|(1:(1:40)(2:36|(1:38)))(1:32)|39|19|47|20|21|(1:23)(11:24|25|45|30|(0)(0)|39|19|47|20|21|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        r11 = r11;
        r10 = r10;
        r1 = r0;
        r0 = r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006f A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:30:0x006b, B:32:0x006f, B:36:0x0077, B:40:0x007e), top: B:45:0x006b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v10, types: [f13] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0058 -> B:25:0x005a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, tq tqVar, fk1 fk1Var) {
        do6 do6Var;
        ad7 ad7Var;
        do6 do6Var2;
        Throwable th;
        Object objW;
        jm1 jm1Var;
        tq tqVar2;
        if (fk1Var instanceof do6) {
            do6Var = (do6) fk1Var;
            int i = do6Var.m0;
            if ((i & Integer.MIN_VALUE) != 0) {
                do6Var.m0 = i - Integer.MIN_VALUE;
            } else {
                do6Var = new do6(this, fk1Var);
            }
        }
        Object obj = do6Var.k0;
        int i2 = do6Var.m0;
        ek1 ek1Var = null;
        if (i2 == 0) {
            x32.R(obj);
            ad7 ad7Var2 = new ad7();
            ys5 ys5Var = new ys5((Object) ad7Var2, (Object) this, ek1Var, (byte) 11);
            do6Var.i0 = tqVar;
            do6Var.j0 = ad7Var2;
            do6Var.h0 = j;
            do6Var.m0 = 1;
            objW = c0a.w(s38.c1(j), ys5Var, do6Var);
            jm1Var = jm1.X;
            if (objW == jm1Var) {
            }
        } else {
            if (i2 != 1) {
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = do6Var.h0;
            ad7 ad7Var3 = do6Var.j0;
            ?? r1 = do6Var.i0;
            try {
                x32.R(obj);
                tqVar2 = r1;
            } catch (Throwable th2) {
                ad7Var = ad7Var3;
                tqVar = r1;
                do6Var2 = do6Var;
                th = th2;
            }
            ad7Var = ad7Var3;
            tqVar = tqVar2;
            do6Var2 = do6Var;
            th = null;
            try {
                if (th instanceof pa9) {
                    tqVar.a();
                } else {
                    if (th != null) {
                        throw th;
                    }
                    Object obj2 = ad7Var.X;
                    if (obj2 != null) {
                        return obj2;
                    }
                }
                do6Var = do6Var2;
                ad7 ad7Var22 = new ad7();
                ys5 ys5Var2 = new ys5((Object) ad7Var22, (Object) this, ek1Var, (byte) 11);
                do6Var.i0 = tqVar;
                do6Var.j0 = ad7Var22;
                do6Var.h0 = j;
                do6Var.m0 = 1;
                objW = c0a.w(s38.c1(j), ys5Var2, do6Var);
                jm1Var = jm1.X;
                if (objW == jm1Var) {
                    return jm1Var;
                }
                tqVar2 = tqVar;
                ad7Var3 = ad7Var22;
                ad7Var = ad7Var3;
                tqVar = tqVar2;
                do6Var2 = do6Var;
                th = null;
                if (th instanceof pa9) {
                }
                do6Var = do6Var2;
                ad7 ad7Var222 = new ad7();
                ys5 ys5Var22 = new ys5((Object) ad7Var222, (Object) this, ek1Var, (byte) 11);
                do6Var.i0 = tqVar;
                do6Var.j0 = ad7Var222;
                do6Var.h0 = j;
                do6Var.m0 = 1;
                objW = c0a.w(s38.c1(j), ys5Var22, do6Var);
                jm1Var = jm1.X;
                if (objW == jm1Var) {
                }
            } catch (Throwable th3) {
                vh1 vh1Var = (vh1) ad7Var.X;
                if (vh1Var != null) {
                    e(vh1Var);
                }
                throw th3;
            }
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.e = true;
            for (vh1 vh1Var : this.f) {
                if (vh1Var != null) {
                    vh1Var.close();
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d(StringBuilder sb) {
        et etVar = this.h;
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            jk4 jk4VarI = r55.I();
            int i = etVar.Z;
            for (int i2 = 0; i2 < i; i2++) {
                jk4VarI.add(etVar.get(i2));
            }
            jk4 jk4VarA = r55.A(jk4VarI);
            sb.append('\t' + toString() + " (");
            sb.append("capacity=" + this.a + ", ");
            sb.append("permits=" + Math.max(vt.a.getIntVolatile(this.g, ax7.j0), 0) + ", ");
            sb.append("queue=(size=" + jk4VarA.a() + ")[" + i81.Q0(jk4VarA, null, null, null, null, 63) + ']');
            sb.append(")");
            sb.append('\n');
            vh1[] vh1VarArr = this.f;
            int length = vh1VarArr.length;
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                vh1 vh1Var = vh1VarArr[i4];
                i3++;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("\t\t[");
                sb2.append(i3);
                sb2.append("] - ");
                sb2.append(vh1Var != null ? vh1Var.X.toString() : null);
                sb.append(sb2.toString());
                sb.append('\n');
                if (vh1Var != null) {
                    vh1Var.l(sb);
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void e(vh1 vh1Var) {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.h.addLast(vh1Var);
            reentrantLock.unlock();
            this.g.c();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
