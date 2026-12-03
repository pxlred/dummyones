package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class fp3 extends pl5 {
    public final boolean b;
    public final boolean c;
    public final aq5 d;
    public final r49 e;
    public final p08 f;

    public fp3(boolean z, boolean z2, aq5 aq5Var, r49 r49Var, p08 p08Var) {
        this.b = z;
        this.c = z2;
        this.d = aq5Var;
        this.e = r49Var;
        this.f = p08Var;
    }

    @Override // defpackage.pl5
    public final kl5 e() {
        return new hp3(this.b, this.c, this.d, this.e, this.f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp3)) {
            return false;
        }
        fp3 fp3Var = (fp3) obj;
        return this.b == fp3Var.b && this.c == fp3Var.c && tt3.o0(this.d, fp3Var.d) && this.e.equals(fp3Var.e) && tt3.o0(this.f, fp3Var.f) && d72.b(2.0f, 2.0f) && d72.b(1.0f, 1.0f);
    }

    @Override // defpackage.pl5
    public final void g(kl5 kl5Var) {
        boolean z;
        hp3 hp3Var = (hp3) kl5Var;
        boolean z2 = hp3Var.u0;
        boolean z3 = this.b;
        boolean z4 = true;
        if (z2 != z3) {
            hp3Var.u0 = z3;
            z = true;
        } else {
            z = false;
        }
        boolean z5 = hp3Var.v0;
        boolean z6 = this.c;
        if (z5 != z6) {
            hp3Var.v0 = z6;
            z = true;
        }
        aq5 aq5Var = hp3Var.w0;
        aq5 aq5Var2 = this.d;
        if (aq5Var != aq5Var2) {
            hp3Var.w0 = aq5Var2;
            yi8 yi8Var = hp3Var.A0;
            ek1 ek1Var = null;
            if (yi8Var != null) {
                yi8Var.j(null);
            }
            hp3Var.A0 = rr5.Y(hp3Var.f1(), null, null, new gp3(hp3Var, ek1Var, (byte) 3), 3);
        }
        r49 r49Var = hp3Var.B0;
        r49 r49Var2 = this.e;
        if (!tt3.o0(r49Var, r49Var2)) {
            hp3Var.B0 = r49Var2;
            z = true;
        }
        p08 p08Var = hp3Var.D0;
        p08 p08Var2 = this.f;
        if (!tt3.o0(p08Var, p08Var2)) {
            if (!tt3.o0(hp3Var.D0, p08Var2)) {
                hp3Var.D0 = p08Var2;
                hp3Var.F0.r1();
            }
            z = true;
        }
        if (!d72.b(hp3Var.x0, 2.0f)) {
            hp3Var.x0 = 2.0f;
            z = true;
        }
        if (d72.b(hp3Var.y0, 1.0f)) {
            z4 = z;
        } else {
            hp3Var.y0 = 1.0f;
        }
        if (z4) {
            hp3Var.u1();
        }
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + ((this.d.hashCode() + u06.d(Boolean.hashCode(this.b) * 31, 31, this.c)) * 31)) * 31;
        p08 p08Var = this.f;
        return Float.hashCode(1.0f) + yf9.b(2.0f, (iHashCode + (p08Var == null ? 0 : p08Var.hashCode())) * 31, 31);
    }

    public final String toString() {
        String strC = d72.c(2.0f);
        String strC2 = d72.c(1.0f);
        StringBuilder sb = new StringBuilder("IndicatorLineElement(enabled=");
        sb.append(this.b);
        sb.append(", isError=");
        sb.append(this.c);
        sb.append(", interactionSource=");
        sb.append(this.d);
        sb.append(", colors=");
        sb.append(this.e);
        sb.append(", textFieldShape=");
        sb.append(this.f);
        sb.append(", focusedIndicatorLineThickness=");
        sb.append(strC);
        sb.append(", unfocusedIndicatorLineThickness=");
        return u06.s(sb, strC2, ")");
    }
}
