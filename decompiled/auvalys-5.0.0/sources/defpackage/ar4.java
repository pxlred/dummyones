package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ar4 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object h0;
    public final /* synthetic */ Object i0;
    public final /* synthetic */ Object j0;

    public ar4(rk4 rk4Var, r98 r98Var, zq5 zq5Var, zq5 zq5Var2, a86 a86Var) {
        this.X = (byte) 2;
        this.Y = rk4Var;
        this.Z = r98Var;
        this.i0 = zq5Var;
        this.j0 = zq5Var2;
        this.h0 = a86Var;
    }

    @Override // defpackage.h13
    public final Object b(Object obj) {
        byte b = this.X;
        Object obj2 = null;
        int i = -1;
        int i2 = 0;
        dj9 dj9Var = dj9.a;
        Object obj3 = this.h0;
        Object obj4 = this.j0;
        Object obj5 = this.Z;
        Object obj6 = this.i0;
        Object obj7 = this.Y;
        switch (b) {
            case 0:
                long j = ((dy5) obj).a;
                r98 r98Var = (r98) obj5;
                m27 m27Var = (m27) obj6;
                List list = ((wb4) obj7).j().l;
                String str = ((o27) obj4).a;
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (((rb4) next).l.equals(str)) {
                            obj2 = next;
                        }
                    }
                }
                rb4 rb4Var = (rb4) obj2;
                r98Var.getClass();
                x2 x2Var = l80.W(r98Var).c;
                m27Var.getClass();
                x2Var.getClass();
                m27Var.d = x2Var;
                ListIterator listIterator = r98Var.listIterator();
                int i3 = 0;
                while (true) {
                    uj8 uj8Var = (uj8) listIterator;
                    if (uj8Var.hasNext()) {
                        if (((o27) uj8Var.next()).a.equals(str)) {
                            i = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                m27Var.b = i;
                m27Var.c = i;
                m27Var.e.i(rb4Var != null ? rb4Var.p : 0.0f);
                m27Var.f.i(0.0f);
                m27Var.a.setValue(str);
                ((de6) ((z83) obj3)).a(0);
                break;
            case 1:
                long j2 = ((dy5) obj).a;
                q27 q27Var = (q27) obj6;
                String str2 = (String) obj4;
                Iterator it2 = ((wb4) obj7).j().l.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (((rb4) next2).l.equals(str2)) {
                            obj2 = next2;
                        }
                    }
                }
                rb4 rb4Var2 = (rb4) obj2;
                ListIterator listIterator2 = ((r98) obj5).listIterator();
                while (true) {
                    uj8 uj8Var2 = (uj8) listIterator2;
                    if (uj8Var2.hasNext()) {
                        if (((s27) uj8Var2.next()).a().equals(str2)) {
                            i = i2;
                        } else {
                            i2++;
                        }
                    }
                }
                q27Var.b = i;
                q27Var.c = i;
                q27Var.d.i(rb4Var2 != null ? rb4Var2.p : 0.0f);
                q27Var.e.i(0.0f);
                q27Var.a.setValue(str2);
                ((de6) ((z83) obj3)).a(23);
                break;
            case 2:
                long j3 = ((dy5) obj).a;
                String str3 = ((rk4) obj7).a;
                ((zq5) obj6).setValue(str3);
                zq5 zq5Var = (zq5) obj4;
                ListIterator listIterator3 = ((r98) obj5).listIterator();
                while (true) {
                    uj8 uj8Var3 = (uj8) listIterator3;
                    if (uj8Var3.hasNext()) {
                        if (tt3.o0(((rk4) uj8Var3.next()).a, str3)) {
                            i = i2;
                        } else {
                            i2++;
                        }
                    }
                }
                zq5Var.setValue(Integer.valueOf(i));
                ((a86) obj3).i(0.0f);
                break;
            default:
                iq9.b((AtomicBoolean) obj7, (Handler) obj6, (dt0) obj5, (ad7) obj4, (HandlerThread) obj3, new CancellationException());
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ ar4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.X = b;
        this.Y = obj;
        this.i0 = obj2;
        this.Z = obj3;
        this.j0 = obj4;
        this.h0 = obj5;
    }
}
