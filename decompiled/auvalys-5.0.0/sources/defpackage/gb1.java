package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gb1 implements cf7 {
    public final Object X = new Object();
    public volatile za1[] Y = new za1[0];

    @Override // defpackage.cf7
    public final void B(km0 km0Var, long j, li liVar) {
        km0 km0Var2;
        long j2;
        li liVar2;
        km0Var.getClass();
        za1[] za1VarArr = this.Y;
        int length = za1VarArr.length;
        if (length != 0) {
            int i = 0;
            while (i < length) {
                za1 za1Var = za1VarArr[i];
                if (za1Var.c) {
                    za1Var.a.B(km0Var, j, liVar);
                    km0Var2 = km0Var;
                    j2 = j;
                    liVar2 = liVar;
                } else {
                    km0Var2 = km0Var;
                    j2 = j;
                    liVar2 = liVar;
                    za1Var.b.execute(new cb1(za1Var, km0Var2, j2, liVar2, (byte) 1));
                }
                i++;
                km0Var = km0Var2;
                j = j2;
                liVar = liVar2;
            }
        }
    }

    @Override // defpackage.cf7
    public final void E(km0 km0Var, long j, ki kiVar) {
        km0 km0Var2;
        long j2;
        ki kiVar2;
        za1[] za1VarArr = this.Y;
        int length = za1VarArr.length;
        if (length != 0) {
            int i = 0;
            while (i < length) {
                za1 za1Var = za1VarArr[i];
                if (za1Var.c) {
                    za1Var.a.E(km0Var, j, kiVar);
                    km0Var2 = km0Var;
                    j2 = j;
                    kiVar2 = kiVar;
                } else {
                    km0Var2 = km0Var;
                    j2 = j;
                    kiVar2 = kiVar;
                    za1Var.b.execute(new bb1(za1Var, km0Var2, j2, kiVar2, (byte) 1));
                }
                i++;
                km0Var = km0Var2;
                j = j2;
                kiVar = kiVar2;
            }
        }
    }

    @Override // defpackage.cf7
    public final void K(km0 km0Var) {
        km0Var.getClass();
        za1[] za1VarArr = this.Y;
        if (za1VarArr.length != 0) {
            for (za1 za1Var : za1VarArr) {
                if (za1Var.c) {
                    za1Var.a.K(km0Var);
                } else {
                    za1Var.b.execute(new db1(za1Var, km0Var, (byte) 1));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void N(km0 km0Var, long j, int i, int i2) {
        km0 km0Var2;
        long j2;
        int i3;
        int i4;
        za1[] za1VarArr = this.Y;
        int length = za1VarArr.length;
        if (length != 0) {
            int i5 = 0;
            while (i5 < length) {
                za1 za1Var = za1VarArr[i5];
                if (za1Var.c) {
                    km0 km0Var3 = km0Var;
                    long j3 = j;
                    int i6 = i;
                    int i7 = i2;
                    za1Var.a.N(km0Var3, j3, i6, i7);
                    km0Var2 = km0Var3;
                    j2 = j3;
                    i3 = i6;
                    i4 = i7;
                } else {
                    km0Var2 = km0Var;
                    j2 = j;
                    i3 = i;
                    i4 = i2;
                    za1Var.b.execute(new ab1(za1Var, km0Var2, j2, i3, i4));
                }
                i5++;
                km0Var = km0Var2;
                j = j2;
                i = i3;
                i2 = i4;
            }
        }
    }

    public final void a(cf7 cf7Var, Executor executor) {
        executor.getClass();
        synchronized (this.X) {
            for (za1 za1Var : this.Y) {
                if (za1Var.a == cf7Var) {
                    return;
                }
            }
            za1 za1Var2 = new za1(cf7Var, executor, executor.equals(a32.a()));
            za1[] za1VarArr = this.Y;
            za1VarArr.getClass();
            int length = za1VarArr.length;
            Object[] objArrCopyOf = Arrays.copyOf(za1VarArr, length + 1);
            objArrCopyOf[length] = za1Var2;
            this.Y = (za1[]) objArrCopyOf;
        }
    }

    public final void b(cf7 cf7Var) {
        cf7Var.getClass();
        synchronized (this.X) {
            try {
                za1[] za1VarArr = this.Y;
                ArrayList arrayList = new ArrayList();
                for (za1 za1Var : za1VarArr) {
                    if (za1Var.a != cf7Var) {
                        arrayList.add(za1Var);
                    }
                }
                this.Y = (za1[]) arrayList.toArray(new za1[0]);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.cf7
    public final void b0(ef7 ef7Var) {
        ef7Var.getClass();
        za1[] za1VarArr = this.Y;
        if (za1VarArr.length != 0) {
            for (za1 za1Var : za1VarArr) {
                if (za1Var.c) {
                    za1Var.a.b0(ef7Var);
                } else {
                    za1Var.b.execute(new m23(za1Var, ef7Var, (byte) 2));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void d(km0 km0Var) {
        km0Var.getClass();
        za1[] za1VarArr = this.Y;
        if (za1VarArr.length != 0) {
            byte b = 0;
            for (za1 za1Var : za1VarArr) {
                if (za1Var.c) {
                    za1Var.a.d(km0Var);
                } else {
                    za1Var.b.execute(new db1(za1Var, km0Var, b));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void j(km0 km0Var, long j) {
        km0Var.getClass();
        za1[] za1VarArr = this.Y;
        if (za1VarArr.length != 0) {
            for (za1 za1Var : za1VarArr) {
                if (za1Var.c) {
                    za1Var.a.j(km0Var, j);
                } else {
                    za1Var.b.execute(new eb1(za1Var, km0Var, j));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void l(km0 km0Var, long j, ki kiVar) {
        km0 km0Var2;
        long j2;
        ki kiVar2;
        za1[] za1VarArr = this.Y;
        int length = za1VarArr.length;
        if (length != 0) {
            int i = 0;
            while (i < length) {
                za1 za1Var = za1VarArr[i];
                if (za1Var.c) {
                    za1Var.a.l(km0Var, j, kiVar);
                    km0Var2 = km0Var;
                    j2 = j;
                    kiVar2 = kiVar;
                } else {
                    km0Var2 = km0Var;
                    j2 = j;
                    kiVar2 = kiVar;
                    za1Var.b.execute(new bb1(za1Var, km0Var2, j2, kiVar2, (byte) 0));
                }
                i++;
                km0Var = km0Var2;
                j = j2;
                kiVar = kiVar2;
            }
        }
    }

    @Override // defpackage.cf7
    public final void p(km0 km0Var, long j, nf7 nf7Var) {
        km0 km0Var2;
        long j2;
        nf7 nf7Var2;
        za1[] za1VarArr = this.Y;
        int length = za1VarArr.length;
        if (length != 0) {
            int i = 0;
            while (i < length) {
                za1 za1Var = za1VarArr[i];
                if (za1Var.c) {
                    za1Var.a.p(km0Var, j, nf7Var);
                    km0Var2 = km0Var;
                    j2 = j;
                    nf7Var2 = nf7Var;
                } else {
                    km0Var2 = km0Var;
                    j2 = j;
                    nf7Var2 = nf7Var;
                    za1Var.b.execute(new cb1(za1Var, km0Var2, j2, nf7Var2, (byte) 0));
                }
                i++;
                km0Var = km0Var2;
                j = j2;
                nf7Var = nf7Var2;
            }
        }
    }

    @Override // defpackage.cf7
    public final void s(km0 km0Var) {
        km0Var.getClass();
        za1[] za1VarArr = this.Y;
        if (za1VarArr.length != 0) {
            for (za1 za1Var : za1VarArr) {
                if (za1Var.c) {
                    za1Var.a.s(km0Var);
                } else {
                    za1Var.b.execute(new m23(za1Var, km0Var, (byte) 3));
                }
            }
        }
    }

    @Override // defpackage.cf7
    public final void y(km0 km0Var, long j, long j2) {
        km0 km0Var2;
        long j3;
        long j4;
        km0Var.getClass();
        za1[] za1VarArr = this.Y;
        int length = za1VarArr.length;
        if (length != 0) {
            int i = 0;
            while (i < length) {
                za1 za1Var = za1VarArr[i];
                if (za1Var.c) {
                    km0 km0Var3 = km0Var;
                    long j5 = j;
                    long j6 = j2;
                    za1Var.a.y(km0Var3, j5, j6);
                    km0Var2 = km0Var3;
                    j3 = j5;
                    j4 = j6;
                } else {
                    km0Var2 = km0Var;
                    j3 = j;
                    j4 = j2;
                    za1Var.b.execute(new fb1(za1Var, km0Var2, j3, j4));
                }
                i++;
                km0Var = km0Var2;
                j = j3;
                j2 = j4;
            }
        }
    }
}
