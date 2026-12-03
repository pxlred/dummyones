package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ik0 implements cf7 {
    public final Object X = new Object();
    public final Object Y = new Object();
    public gm0 Z = new gm0((byte) 0);
    public long h0;
    public o48 i0;
    public o48 j0;

    public final ed1 a(ul9 ul9Var, boolean z) {
        hm0 hm0VarA;
        ed1 ed1Var = new ed1();
        synchronized (this.X) {
            hm0VarA = this.Z.a();
        }
        synchronized (this.Y) {
            try {
                long j = this.h0;
                this.h0 = 1 + j;
                if (ul9Var != null) {
                    o48 o48Var = this.i0;
                    if (z) {
                        if (o48Var != null) {
                            o48Var.b.q0(new m00("Camera2CameraControl was updated with new options."));
                        }
                    } else if (o48Var != null) {
                        sg0.h0(ed1Var, o48Var.b);
                    }
                    this.i0 = new o48(j, ed1Var);
                    Map mapSingletonMap = Collections.singletonMap("Camera2CameraControl.tag", Long.valueOf(j));
                    mapSingletonMap.getClass();
                    ul9Var.c(hm0VarA, mapSingletonMap);
                } else {
                    o48 o48Var2 = this.j0;
                    if (o48Var2 != null) {
                        o48Var2.b.q0(new m00("Camera2CameraControl was updated with new options."));
                    }
                    this.j0 = new o48(j, ed1Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ed1Var;
    }

    @Override // defpackage.cf7
    public final void l(km0 km0Var, long j, ki kiVar) {
        synchronized (this.Y) {
            o48 o48Var = this.i0;
            if (o48Var != null) {
                long j2 = o48Var.a;
                ed1 ed1Var = o48Var.b;
                Long lValueOf = Long.valueOf(j2);
                ki5 ki5Var = vx8.a;
                rx8 rx8Var = rx8.b;
                rx8Var.getClass();
                if (tt3.o0(((rx8) km0Var.d(ki5Var, rx8Var)).a.get("Camera2CameraControl.tag"), lValueOf)) {
                    ed1Var.X(null);
                    this.i0 = null;
                    o48 o48Var2 = this.j0;
                    if (o48Var2 != null) {
                        o48Var2.b.X(null);
                        this.j0 = null;
                    }
                }
            }
        }
    }
}
