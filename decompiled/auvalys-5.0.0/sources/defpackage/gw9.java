package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class gw9 implements ji5 {
    public final String a;
    public final String b;

    public gw9(String str, String str2) {
        this.a = s38.e1(str);
        this.b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.ji5
    public final void b(vc5 vc5Var) {
        String str = this.a;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    c = 0;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    c = 1;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    c = 2;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c = 3;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c = 4;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c = 5;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c = 6;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    c = 7;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c = '\b';
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c = '\t';
                    break;
                }
                break;
        }
        String str2 = this.b;
        switch (c) {
            case 0:
                Integer numE0 = i52.e0(str2);
                if (numE0 != null) {
                    vc5Var.p = numE0;
                    break;
                }
                break;
            case 1:
                Integer numE02 = i52.e0(str2);
                if (numE02 != null) {
                    vc5Var.D = numE02;
                    break;
                }
                break;
            case 2:
                Integer numE03 = i52.e0(str2);
                if (numE03 != null) {
                    vc5Var.o = numE03;
                    break;
                }
                break;
            case 3:
                vc5Var.c = str2;
                break;
            case 4:
                vc5Var.E = str2;
                break;
            case 5:
                vc5Var.a = str2;
                break;
            case 6:
                vc5Var.g = str2;
                break;
            case 7:
                Integer numE04 = i52.e0(str2);
                if (numE04 != null) {
                    vc5Var.C = numE04;
                    break;
                }
                break;
            case '\b':
                vc5Var.d = str2;
                break;
            case '\t':
                vc5Var.b = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gw9.class == obj.getClass()) {
            gw9 gw9Var = (gw9) obj;
            if (this.a.equals(gw9Var.a) && this.b.equals(gw9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + u06.c(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
