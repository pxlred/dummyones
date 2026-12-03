package defpackage;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public abstract class xw0 implements tt6 {
    public static xw0 a(String str) {
        int length = str.length();
        if (length != 0) {
            return length != 1 ? length != 2 ? new sw0(str) : new vw0(str.charAt(0), str.charAt(1)) : new uw0(str.charAt(0), (byte) 0);
        }
        return rw0.j0;
    }

    public static String d(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public abstract boolean b(char c);

    public xw0 c() {
        return new sw0(this);
    }
}
