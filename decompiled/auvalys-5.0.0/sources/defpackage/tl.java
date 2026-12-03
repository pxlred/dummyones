package defpackage;

import android.os.Looper;
import android.os.Process;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class tl implements Runnable {
    public final /* synthetic */ byte X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ tl(int i, Runnable runnable) {
        this.X = (byte) 0;
        this.Y = i;
        this.Z = runnable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        byte b = this.X;
        byte b2 = 1;
        int i = this.Y;
        Object obj = this.Z;
        switch (b) {
            case 0:
                Process.setThreadPriority(i);
                ((Runnable) obj).run();
                break;
            case 1:
                ((IntConsumer) obj).accept(i);
                break;
            case 2:
                yk2 yk2Var = (yk2) ((yq3) obj).Z;
                String str = ao9.a;
                o80 o80Var = yk2Var.a.C;
                wk2 wk2Var = new wk2(i, 0 == true ? 1 : 0);
                o80Var.getClass();
                w02.L(Looper.myLooper() == ((dx8) o80Var.c).a.getLooper());
                o80Var.a++;
                o80Var.e(new fb((Object) o80Var, (Object) wk2Var, (byte) 11));
                o80Var.g(Integer.valueOf(i));
                break;
            case 3:
                ((ym0) obj).a(i);
                break;
            case 4:
                rd1 rd1Var = (rd1) obj;
                Boolean bool = Boolean.TRUE;
                String str2 = (String) rd1Var.a.get(Integer.valueOf(i));
                if (str2 != null) {
                    x9 x9Var = (x9) rd1Var.e.get(str2);
                    if ((x9Var != null ? x9Var.a : null) != null) {
                        o9 o9Var = x9Var.a;
                        if (rd1Var.d.remove(str2)) {
                            o9Var.c(bool);
                            break;
                        }
                    } else {
                        rd1Var.g.remove(str2);
                        rd1Var.f.put(str2, bool);
                        break;
                    }
                }
                break;
            case 5:
                db5 db5Var = (db5) obj;
                qt qtVar = db5Var.k;
                qtVar.remove(Integer.valueOf(i));
                db5Var.l.delete(i);
                zy7 zy7Var = db5Var.n;
                if (zy7Var != null && zy7Var.a.f() < 5 && qtVar.isEmpty()) {
                    db5Var.m.postDelayed(new sa5(db5Var, b2), 500L);
                    break;
                }
                break;
            default:
                ak7 ak7Var = (ak7) obj;
                if (ak7Var.c.get()) {
                    ((jl9) ak7Var.a.Y).u(i);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tl(rd1 rd1Var, int i, n69 n69Var) {
        this.X = (byte) 4;
        this.Z = rd1Var;
        this.Y = i;
    }

    public /* synthetic */ tl(Object obj, int i, byte b) {
        this.X = b;
        this.Z = obj;
        this.Y = i;
    }
}
