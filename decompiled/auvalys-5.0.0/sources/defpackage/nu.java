package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class nu implements f13 {
    public final /* synthetic */ byte X = 0;
    public final /* synthetic */ String Y;
    public final /* synthetic */ h13 Z;
    public final /* synthetic */ kj4 h0;
    public final /* synthetic */ m38 i0;

    public /* synthetic */ nu(h13 h13Var, String str, kj4 kj4Var, m38 m38Var) {
        this.Z = h13Var;
        this.Y = str;
        this.h0 = kj4Var;
        this.i0 = m38Var;
    }

    @Override // defpackage.f13
    public final Object a() {
        byte b = this.X;
        dj9 dj9Var = dj9.a;
        m38 m38Var = this.i0;
        kj4 kj4Var = this.h0;
        h13 h13Var = this.Z;
        String str = this.Y;
        switch (b) {
            case 0:
                a65 a65Var = new a65();
                a65Var.put("id", str);
                String str2 = kj4Var.b;
                if (str2 != null) {
                }
                String str3 = m38Var.a;
                if (str3 != null) {
                    a65Var.put("title", str3);
                }
                h13Var.b(new kk7("artist.items", a65Var.b()));
                break;
            default:
                if (!tt3.o0(str, "FEmusic_moods_and_genres")) {
                    String str4 = kj4Var.b;
                    if (str4 == null) {
                        if (!zp8.N(str, "VL", false) && !zp8.N(str, "MPREb_", false) && !zp8.N(str, "UC", false)) {
                            String str5 = m38Var.a;
                            a65 a65Var2 = new a65();
                            a65Var2.put("id", str);
                            if (str5 != null) {
                                a65Var2.put("title", str5);
                            }
                            h13Var.b(new kk7("explore.plain", a65Var2.b()));
                            break;
                        } else {
                            h13Var.b(v62.X(m38Var, str));
                            break;
                        }
                    } else {
                        String str6 = m38Var.a;
                        str.getClass();
                        a65 a65Var3 = new a65();
                        a65Var3.put("id", str);
                        if (str6 != null) {
                            a65Var3.put("title", str6);
                        }
                        h13Var.b(new kk7("explore.browse", a65Var3.b()));
                        break;
                    }
                } else {
                    h13Var.b(new kk7("explore.moods"));
                    break;
                }
                break;
        }
        return dj9Var;
    }

    public /* synthetic */ nu(String str, h13 h13Var, kj4 kj4Var, m38 m38Var) {
        this.Y = str;
        this.Z = h13Var;
        this.h0 = kj4Var;
        this.i0 = m38Var;
    }
}
