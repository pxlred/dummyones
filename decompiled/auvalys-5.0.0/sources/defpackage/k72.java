package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final /* synthetic */ class k72 implements h13 {
    public final /* synthetic */ byte X;
    public final /* synthetic */ vc7 Y;

    public /* synthetic */ k72(or1 or1Var, m72 m72Var, vc7 vc7Var) {
        this.X = (byte) 0;
        this.Y = vc7Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00a3 A[SYNTHETIC] */
    @Override // defpackage.h13
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) {
        char c;
        int iB0;
        byte b = this.X;
        nf9 nf9Var = nf9.X;
        vc7 vc7Var = this.Y;
        switch (b) {
            case 0:
                m72 m72Var = (m72) obj;
                if (!m72Var.r0) {
                    return nf9.Y;
                }
                if (m72Var.t0 != null) {
                    gq3.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                }
                m72Var.t0 = null;
                vc7Var.X = vc7Var.X;
                return nf9Var;
            case 1:
                if (!((ef3) obj).u0) {
                    return nf9Var;
                }
                vc7Var.X = false;
                return nf9.Z;
            case 2:
                String str = (String) obj;
                str.getClass();
                if (!vc7Var.X) {
                    return rp8.D0(str).toString();
                }
                StringBuilder sb = new StringBuilder();
                int i = 0;
                while (i < str.length()) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '<') {
                        c = '>';
                    } else if (cCharAt != '[') {
                        iB0 = -1;
                        if (iB0 <= i) {
                            String strSubstring = str.substring(i + 1, iB0);
                            if (strSubstring.length() > 0) {
                                int i2 = 0;
                                while (true) {
                                    if (i2 < strSubstring.length()) {
                                        char cCharAt2 = strSubstring.charAt(i2);
                                        if (Character.isDigit(cCharAt2) || cCharAt2 == ':' || cCharAt2 == '.' || cCharAt2 == ',') {
                                            i2++;
                                        } else if (rp8.b0(strSubstring, ':', 0, 6) > 0) {
                                            String strSubstring2 = strSubstring.substring(0, rp8.b0(strSubstring, ':', 0, 6));
                                            for (int i3 = 0; i3 < strSubstring2.length(); i3++) {
                                                if (Character.isLetter(strSubstring2.charAt(i3))) {
                                                }
                                            }
                                        }
                                    }
                                }
                                i = iB0 + 1;
                            }
                        }
                        sb.append(cCharAt);
                        i++;
                    } else {
                        c = ']';
                    }
                    iB0 = rp8.b0(str, c, i, 4);
                    if (iB0 <= i) {
                    }
                    sb.append(cCharAt);
                    i++;
                }
                return rp8.D0(sb.toString()).toString();
            default:
                if (((zt7) obj).f.a.a.Y.length() > 0) {
                    vc7Var.X = false;
                }
                return dj9.a;
        }
    }

    public /* synthetic */ k72(vc7 vc7Var, byte b) {
        this.X = b;
        this.Y = vc7Var;
    }
}
