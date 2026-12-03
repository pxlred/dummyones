package defpackage;

import android.graphics.Color;
import java.util.Arrays;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class j76 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public boolean f;
    public int g;
    public int h;
    public float[] i;

    public j76(int i, int i2) {
        this.a = Color.red(i);
        this.b = Color.green(i);
        this.c = Color.blue(i);
        this.d = i;
        this.e = i2;
    }

    public final void a() {
        if (this.f) {
            return;
        }
        int i = this.d;
        int iF = ea1.f(4.5f, -1, i);
        int iF2 = ea1.f(3.0f, -1, i);
        if (iF != -1 && iF2 != -1) {
            this.h = ea1.j(-1, iF);
            this.g = ea1.j(-1, iF2);
            this.f = true;
            return;
        }
        int iF3 = ea1.f(4.5f, -16777216, i);
        int iF4 = ea1.f(3.0f, -16777216, i);
        if (iF3 == -1 || iF4 == -1) {
            this.h = iF != -1 ? ea1.j(-1, iF) : ea1.j(-16777216, iF3);
            this.g = iF2 != -1 ? ea1.j(-1, iF2) : ea1.j(-16777216, iF4);
            this.f = true;
        } else {
            this.h = ea1.j(-16777216, iF3);
            this.g = ea1.j(-16777216, iF4);
            this.f = true;
        }
    }

    public final float[] b() {
        float[] fArr = this.i;
        if (fArr == null) {
            fArr = new float[3];
            this.i = fArr;
        }
        ea1.b(this.a, this.b, this.c, fArr);
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j76.class == obj.getClass()) {
            j76 j76Var = (j76) obj;
            if (this.e == j76Var.e && this.d == j76Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.d * 31) + this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(j76.class.getSimpleName());
        sb.append(" [RGB: #");
        sb.append(Integer.toHexString(this.d));
        sb.append("] [HSL: ");
        sb.append(Arrays.toString(b()));
        sb.append("] [Population: ");
        sb.append(this.e);
        sb.append("] [Title Text: #");
        a();
        sb.append(Integer.toHexString(this.g));
        sb.append("] [Body Text: #");
        a();
        sb.append(Integer.toHexString(this.h));
        sb.append(']');
        return sb.toString();
    }
}
