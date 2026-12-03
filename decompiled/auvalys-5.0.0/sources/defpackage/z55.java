package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class z55 {
    public int X;
    public int Y;
    public int Z;
    public Object h0;

    public z55() {
        if (jm8.Y == null) {
            jm8.Y = new jm8((byte) 19);
        }
    }

    public int a(int i) {
        if (i < this.Z) {
            return ((ByteBuffer) this.h0).getShort(this.Y + i);
        }
        return 0;
    }

    public void b() {
        if (((a65) this.h0).l0 == this.Z) {
            return;
        }
        qi0.i();
    }

    public void c() {
        while (true) {
            int i = this.X;
            a65 a65Var = (a65) this.h0;
            if (i >= a65Var.j0 || a65Var.Z[i] >= 0) {
                return;
            } else {
                this.X = i + 1;
            }
        }
    }

    public boolean hasNext() {
        return this.X < ((a65) this.h0).j0;
    }

    public void remove() {
        a65 a65Var = (a65) this.h0;
        b();
        if (this.Y == -1) {
            qi0.p("Call next() before removing element from the iterator.");
            return;
        }
        a65Var.c();
        a65Var.k(this.Y);
        this.Y = -1;
        this.Z = a65Var.l0;
    }
}
