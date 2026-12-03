package defpackage;

import android.os.Looper;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class o80 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public o80() {
        this.b = new ze3[32];
        this.c = new float[32];
        this.d = new byte[32];
        uq5 uq5Var = lp7.a;
        this.e = new uq5();
        this.f = new uq5();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (r10 < r3.Y) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(long j, i86 i86Var) {
        int i;
        ArrayDeque arrayDeque = (ArrayDeque) this.d;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        if (j != -9223372036854775807L && (i = this.a) != 0) {
            if (i != -1 && priorityQueue.size() >= this.a) {
                te7 te7Var = (te7) priorityQueue.peek();
                String str = ao9.a;
            }
            ArrayDeque arrayDeque2 = (ArrayDeque) this.c;
            i86 i86Var2 = arrayDeque2.isEmpty() ? new i86() : (i86) arrayDeque2.pop();
            i86Var2.K(i86Var.a());
            System.arraycopy(i86Var.a, i86Var.b, i86Var2.a, 0, i86Var2.a());
            te7 te7Var2 = (te7) this.f;
            if (te7Var2 != null && j == te7Var2.Y) {
                te7Var2.X.add(i86Var2);
                return;
            }
            te7 te7Var3 = arrayDeque.isEmpty() ? new te7() : (te7) arrayDeque.pop();
            ArrayList arrayList = te7Var3.X;
            w02.A(j != -9223372036854775807L);
            w02.L(arrayList.isEmpty());
            te7Var3.Y = j;
            arrayList.add(i86Var2);
            priorityQueue.add(te7Var3);
            this.f = te7Var3;
            int i2 = this.a;
            if (i2 != -1) {
                b(i2);
                return;
            }
            return;
        }
        ((ue7) this.b).h(j, i86Var);
    }

    public void b(int i) {
        ArrayList arrayList;
        PriorityQueue priorityQueue = (PriorityQueue) this.e;
        while (priorityQueue.size() > i) {
            te7 te7Var = (te7) priorityQueue.poll();
            String str = ao9.a;
            int i2 = 0;
            while (true) {
                arrayList = te7Var.X;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((ue7) this.b).h(te7Var.Y, (i86) arrayList.get(i2));
                ((ArrayDeque) this.c).push((i86) arrayList.get(i2));
                i2++;
            }
            arrayList.clear();
            te7 te7Var2 = (te7) this.f;
            if (te7Var2 != null && te7Var2.Y == te7Var.Y) {
                this.f = null;
            }
            ((ArrayDeque) this.d).push(te7Var);
        }
    }

    public Object c() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == ((dx8) this.c).a.getLooper()) {
            return this.e;
        }
        w02.L(looperMyLooper == ((dx8) this.b).a.getLooper());
        return this.f;
    }

    public boolean d() {
        return this.a < ((List) this.d).size() || !((ArrayList) this.f).isEmpty();
    }

    public void e(Runnable runnable) {
        dx8 dx8Var = (dx8) this.b;
        if (dx8Var.a.getLooper().getThread().isAlive()) {
            dx8Var.f(runnable);
        }
    }

    public void f(int i) {
        w02.L(i >= 0);
        this.a = i;
        b(i);
    }

    public void g(Object obj) {
        Object obj2 = this.e;
        this.e = obj;
        if (obj2.equals(obj)) {
            return;
        }
        el2 el2Var = ((rk2) this.d).Y;
        ((Integer) obj2).getClass();
        Integer num = (Integer) obj;
        int iIntValue = num.intValue();
        el2Var.B1();
        el2Var.o1(1, 10, num);
        el2Var.o1(2, 10, num);
        el2Var.m.g(21, new fu1(iIntValue, (byte) 2));
    }

    public o80(ue7 ue7Var) {
        this.b = ue7Var;
        this.c = new ArrayDeque();
        this.d = new ArrayDeque();
        this.e = new PriorityQueue();
        this.a = -1;
    }
}
