package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class on extends nt3 {
    public final nn A0;
    public final nn B0;
    public long C0;
    public he9 t0;
    public zq5 u0;
    public pn v0;
    public ud6 w0;
    public ud6 x0;
    public long y0;
    public long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [nn] */
    /* JADX WARN: Type inference failed for: r2v3, types: [nn] */
    public on(he9 he9Var, zq5 zq5Var, pn pnVar) {
        super((byte) 1);
        final byte b = 1;
        this.t0 = he9Var;
        this.u0 = zq5Var;
        this.v0 = pnVar;
        this.y0 = 0L;
        this.z0 = 0L;
        final byte b2 = 0;
        this.A0 = new h13(this) { // from class: nn
            public final /* synthetic */ on Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                byte b3 = b2;
                dj9 dj9Var = dj9.a;
                on onVar = this.Y;
                switch (b3) {
                    case 0:
                        ud6 ud6Var = onVar.w0;
                        ud6Var.getClass();
                        long j = onVar.y0;
                        long j2 = (ud6Var.X << 32) | (ud6Var.Y & 4294967295L);
                        td6.z((td6) obj, ud6Var, (Math.round((1.0f - 1.0f) * ((((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f)) << 32) | (4294967295L & Math.round((1.0f - 1.0f) * ((((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f))));
                        break;
                    default:
                        ud6 ud6Var2 = onVar.x0;
                        ud6Var2.getClass();
                        long j3 = onVar.z0;
                        long j4 = (ud6Var2.Y & 4294967295L) | (ud6Var2.X << 32);
                        float f = (1.0f - 1.0f) * ((((int) (j3 >> 32)) - ((int) (j4 >> 32))) / 2.0f);
                        float f2 = (1.0f - 1.0f) * ((((int) (j3 & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f);
                        td6.z((td6) obj, ud6Var2, (Math.round(f) << 32) | (Math.round(f2) & 4294967295L));
                        break;
                }
                return dj9Var;
            }
        };
        this.B0 = new h13(this) { // from class: nn
            public final /* synthetic */ on Y;

            {
                this.Y = this;
            }

            @Override // defpackage.h13
            public final Object b(Object obj) {
                byte b3 = b;
                dj9 dj9Var = dj9.a;
                on onVar = this.Y;
                switch (b3) {
                    case 0:
                        ud6 ud6Var = onVar.w0;
                        ud6Var.getClass();
                        long j = onVar.y0;
                        long j2 = (ud6Var.X << 32) | (ud6Var.Y & 4294967295L);
                        td6.z((td6) obj, ud6Var, (Math.round((1.0f - 1.0f) * ((((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f)) << 32) | (4294967295L & Math.round((1.0f - 1.0f) * ((((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f))));
                        break;
                    default:
                        ud6 ud6Var2 = onVar.x0;
                        ud6Var2.getClass();
                        long j3 = onVar.z0;
                        long j4 = (ud6Var2.Y & 4294967295L) | (ud6Var2.X << 32);
                        float f = (1.0f - 1.0f) * ((((int) (j3 >> 32)) - ((int) (j4 >> 32))) / 2.0f);
                        float f2 = (1.0f - 1.0f) * ((((int) (j3 & 4294967295L)) - ((int) (j4 & 4294967295L))) / 2.0f);
                        td6.z((td6) obj, ud6Var2, (Math.round(f) << 32) | (Math.round(f2) & 4294967295L));
                        break;
                }
                return dj9Var;
            }
        };
        this.C0 = -9223372034707292160L;
    }

    @Override // defpackage.nt3, defpackage.h74
    public final c85 j(e85 e85Var, x75 x75Var, long j) {
        long j2;
        ud6 ud6VarS = x75Var.S(j);
        if (e85Var.y0()) {
            j2 = (ud6VarS.X << 32) | (ud6VarS.Y & 4294967295L);
        } else {
            he9 he9Var = this.t0;
            int i = ud6VarS.X;
            if (he9Var == null) {
                j2 = (i << 32) | (ud6VarS.Y & 4294967295L);
                this.C0 = j2;
            } else {
                final long j3 = (ud6VarS.Y & 4294967295L) | (i << 32);
                final byte b = 0;
                final byte b2 = 1;
                ge9 ge9VarA = he9Var.a(new h13(this) { // from class: mn
                    public final /* synthetic */ on Y;

                    {
                        this.Y = this;
                    }

                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        hq2 hq2Var;
                        byte b3 = b;
                        long j4 = j3;
                        on onVar = this.Y;
                        switch (b3) {
                            case 0:
                                je9 je9Var = (je9) obj;
                                if (!tt3.o0(je9Var.b(), onVar.v0.b())) {
                                    pj8 pj8Var = (pj8) onVar.v0.c.g(je9Var.b());
                                    j4 = pj8Var != null ? ((us3) pj8Var.getValue()).a : 0L;
                                } else if (!us3.a(onVar.C0, -9223372034707292160L)) {
                                    j4 = onVar.C0;
                                }
                                pj8 pj8Var2 = (pj8) onVar.v0.c.g(je9Var.d());
                                j = pj8Var2 != null ? ((us3) pj8Var2.getValue()).a : 0L;
                                o68 o68Var = (o68) onVar.u0.getValue();
                                return (o68Var == null || (hq2Var = (hq2) o68Var.b.l(new us3(j4), new us3(j))) == null) ? rw.f0(0.0f, 400.0f, null, 5) : hq2Var;
                            default:
                                if (tt3.o0(obj, onVar.v0.b())) {
                                    j = us3.a(onVar.C0, -9223372034707292160L) ? j4 : onVar.C0;
                                } else {
                                    pj8 pj8Var3 = (pj8) onVar.v0.c.g(obj);
                                    if (pj8Var3 != null) {
                                        j = ((us3) pj8Var3.getValue()).a;
                                    }
                                }
                                return new us3(j);
                        }
                    }
                }, null, null, new h13(this) { // from class: mn
                    public final /* synthetic */ on Y;

                    {
                        this.Y = this;
                    }

                    @Override // defpackage.h13
                    public final Object b(Object obj) {
                        hq2 hq2Var;
                        byte b3 = b2;
                        long j4 = j3;
                        on onVar = this.Y;
                        switch (b3) {
                            case 0:
                                je9 je9Var = (je9) obj;
                                if (!tt3.o0(je9Var.b(), onVar.v0.b())) {
                                    pj8 pj8Var = (pj8) onVar.v0.c.g(je9Var.b());
                                    j4 = pj8Var != null ? ((us3) pj8Var.getValue()).a : 0L;
                                } else if (!us3.a(onVar.C0, -9223372034707292160L)) {
                                    j4 = onVar.C0;
                                }
                                pj8 pj8Var2 = (pj8) onVar.v0.c.g(je9Var.d());
                                j = pj8Var2 != null ? ((us3) pj8Var2.getValue()).a : 0L;
                                o68 o68Var = (o68) onVar.u0.getValue();
                                return (o68Var == null || (hq2Var = (hq2) o68Var.b.l(new us3(j4), new us3(j))) == null) ? rw.f0(0.0f, 400.0f, null, 5) : hq2Var;
                            default:
                                if (tt3.o0(obj, onVar.v0.b())) {
                                    j = us3.a(onVar.C0, -9223372034707292160L) ? j4 : onVar.C0;
                                } else {
                                    pj8 pj8Var3 = (pj8) onVar.v0.c.g(obj);
                                    if (pj8Var3 != null) {
                                        j = ((us3) pj8Var3.getValue()).a;
                                    }
                                }
                                return new us3(j);
                        }
                    }
                });
                j2 = ((us3) ge9VarA.getValue()).a;
                this.C0 = ((us3) ge9VarA.getValue()).a;
            }
        }
        boolean zY0 = e85Var.y0();
        he2 he2Var = he2.X;
        if (zY0) {
            this.w0 = ud6VarS;
            this.y0 = j2;
            return e85Var.c0((int) (j2 >> 32), (int) (j2 & 4294967295L), he2Var, this.A0);
        }
        this.x0 = ud6VarS;
        this.z0 = j2;
        return e85Var.c0((int) (j2 >> 32), (int) (j2 & 4294967295L), he2Var, this.B0);
    }

    @Override // defpackage.kl5
    public final void l1() {
        this.C0 = -9223372034707292160L;
    }
}
