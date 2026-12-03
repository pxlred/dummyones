package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class h32 extends vt8 implements v13 {
    public id3 i0;
    public List j0;
    public List k0;
    public List l0;
    public List m0;
    public List n0;
    public HashMap o0;
    public ArrayList p0;
    public boolean q0;
    public long r0;
    public byte s0;
    public /* synthetic */ Object t0;
    public final /* synthetic */ bq u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h32(bq bqVar, ek1 ek1Var) {
        super(2, ek1Var);
        this.u0 = bqVar;
    }

    @Override // defpackage.v13
    public final Object l(Object obj, Object obj2) {
        return ((h32) o((ek1) obj2, (im1) obj)).q(dj9.a);
    }

    @Override // defpackage.t90
    public final ek1 o(ek1 ek1Var, Object obj) {
        h32 h32Var = new h32(this.u0, ek1Var);
        h32Var.t0 = obj;
        return h32Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b1 A[Catch: all -> 0x044a, LOOP:2: B:106:0x02ab->B:108:0x02b1, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d2 A[Catch: all -> 0x044a, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0398 A[Catch: all -> 0x044a, LOOP:5: B:136:0x0392->B:138:0x0398, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03f0 A[Catch: all -> 0x044a, LOOP:0: B:148:0x03ea->B:150:0x03f0, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x040f A[Catch: all -> 0x044a, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052 A[PHI: r1 r3 r9 r11 r12 r13
      0x0052: PHI (r1v19 boolean) = (r1v17 boolean), (r1v20 boolean) binds: [B:92:0x024f, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r3v18 java.lang.Object) = (r3v16 java.lang.Object), (r3v20 java.lang.Object) binds: [B:92:0x024f, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r9v11 long) = (r9v9 long), (r9v12 long) binds: [B:92:0x024f, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r11v23 java.util.List) = (r11v16 java.util.List), (r11v27 java.util.List) binds: [B:92:0x024f, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r12v18 java.util.List) = (r12v16 java.util.List), (r12v19 java.util.List) binds: [B:92:0x024f, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0052: PHI (r13v18 id3) = (r13v16 id3), (r13v23 id3) binds: [B:92:0x024f, B:14:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r1 r3 r9 r11 r12
      0x0077: PHI (r1v15 boolean) = (r1v13 boolean), (r1v16 boolean) binds: [B:59:0x017a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r3v6 java.lang.Object) = (r3v2 java.lang.Object), (r3v8 java.lang.Object) binds: [B:59:0x017a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r9v7 long) = (r9v5 long), (r9v8 long) binds: [B:59:0x017a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r11v8 java.util.ArrayList) = (r11v40 java.util.ArrayList), (r11v41 java.util.ArrayList) binds: [B:59:0x017a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r12v10 id3) = (r12v8 id3), (r12v15 id3) binds: [B:59:0x017a, B:21:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e A[Catch: all -> 0x044a, LOOP:11: B:42:0x0108->B:44:0x010e, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012b A[Catch: all -> 0x044a, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0149 A[Catch: all -> 0x044a, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0193 A[Catch: all -> 0x044a, LOOP:10: B:62:0x018d->B:64:0x0193, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d6 A[Catch: all -> 0x044a, LOOP:7: B:73:0x01d0->B:75:0x01d6, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f2 A[Catch: all -> 0x044a, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0212 A[Catch: all -> 0x044a, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0268 A[Catch: all -> 0x044a, LOOP:6: B:95:0x0262->B:97:0x0268, LOOP_END, TryCatch #0 {all -> 0x044a, blocks: (B:7:0x0022, B:143:0x03ce, B:147:0x03e1, B:148:0x03ea, B:150:0x03f0, B:151:0x03fd, B:153:0x040f, B:155:0x0420, B:158:0x042f, B:159:0x0440, B:160:0x0444, B:10:0x0036, B:102:0x0292, B:105:0x02a2, B:106:0x02ab, B:108:0x02b1, B:109:0x02be, B:110:0x02cc, B:112:0x02d2, B:115:0x02e7, B:116:0x0306, B:118:0x030c, B:120:0x0314, B:122:0x0325, B:124:0x032d, B:127:0x0336, B:129:0x034c, B:132:0x035c, B:133:0x035f, B:135:0x0368, B:136:0x0392, B:138:0x0398, B:139:0x03a8, B:13:0x004d, B:94:0x0253, B:95:0x0262, B:97:0x0268, B:98:0x0274, B:17:0x005f, B:69:0x01ba, B:72:0x01c7, B:73:0x01d0, B:75:0x01d6, B:76:0x01e3, B:77:0x01ec, B:79:0x01f2, B:81:0x0202, B:82:0x0206, B:84:0x0212, B:86:0x021d, B:90:0x0225, B:91:0x0229, B:20:0x0072, B:61:0x017e, B:62:0x018d, B:64:0x0193, B:65:0x019f, B:24:0x0082, B:38:0x00f2, B:41:0x00ff, B:42:0x0108, B:44:0x010e, B:45:0x011c, B:46:0x0125, B:48:0x012b, B:50:0x0139, B:51:0x013d, B:53:0x0149, B:55:0x0154, B:57:0x0158, B:58:0x015c, B:27:0x008e, B:34:0x00cc, B:30:0x0099), top: B:168:0x0011 }] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r19v0, types: [id3, java.lang.Object, java.util.List] */
    @Override // defpackage.t90
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Object obj) {
        Object tg7Var;
        boolean zBooleanValue;
        Object objB;
        id3 id3Var;
        long j;
        Object objD;
        id3 id3Var2;
        List list;
        int iG0;
        Iterator it;
        int size;
        int i;
        Object objC;
        ArrayList arrayList;
        id3 id3Var3;
        Iterator it2;
        Object objD2;
        List list2;
        List list3;
        int iG02;
        Iterator it3;
        int size2;
        int i2;
        List listM1;
        Object objC2;
        id3 id3Var4;
        Iterator it4;
        Object objD3;
        List list4;
        List list5;
        int iG03;
        Iterator it5;
        Iterator it6;
        Object objA;
        HashMap map;
        ArrayList arrayList2;
        id3 id3Var5;
        int size3;
        int i3;
        byte b = this.s0;
        int i4 = 6;
        Throwable th = null;
        jm1 jm1Var = jm1.X;
        try {
        } catch (Throwable th2) {
            tg7Var = new tg7(th2);
        }
        switch (b) {
            case 0:
                x32.R(obj);
                bq bqVar = this.u0;
                id3 id3VarD = bqVar.a().D();
                zBooleanValue = ((Boolean) bqVar.e.T0(ij1.d)).booleanValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.t0 = null;
                this.i0 = id3VarD;
                this.q0 = zBooleanValue;
                this.r0 = jCurrentTimeMillis;
                this.s0 = (byte) 1;
                objB = id3VarD.b(60, this);
                if (objB == jm1Var) {
                    return jm1Var;
                }
                id3Var = id3VarD;
                j = jCurrentTimeMillis;
                List listM12 = i81.m1(i81.E0((Iterable) objB), 14);
                this.t0 = null;
                this.i0 = id3Var;
                this.j0 = listM12;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 2;
                objD = id3Var.d(listM12, this);
                if (objD != jm1Var) {
                    return jm1Var;
                }
                id3Var2 = id3Var;
                list = listM12;
                Iterable iterable = (Iterable) objD;
                iG0 = r65.g0(j81.r0(iterable, 10));
                if (iG0 < 16) {
                    iG0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iG0);
                for (Object obj2 : iterable) {
                    linkedHashMap.put(((xb8) obj2).a, obj2);
                }
                ArrayList arrayList3 = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                    xb8 xb8Var = (xb8) linkedHashMap.get((String) it.next());
                    if (xb8Var != null) {
                        arrayList3.add(xb8Var);
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                size = arrayList3.size();
                i = 0;
                while (i < size) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    xb8 xb8Var2 = (xb8) obj3;
                    if (!zBooleanValue || !xb8Var2.j) {
                        arrayList4.add(obj3);
                    }
                }
                this.t0 = null;
                this.i0 = id3Var2;
                this.j0 = null;
                this.k0 = arrayList4;
                this.l0 = null;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 3;
                objC = id3Var2.c(j - 3888000000L, 12, this);
                arrayList = arrayList4;
                if (objC == jm1Var) {
                    id3Var3 = id3Var2;
                    List list6 = (List) objC;
                    ArrayList arrayList5 = new ArrayList(j81.r0(list6, 10));
                    it2 = list6.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(((ld8) it2.next()).a);
                    }
                    this.t0 = null;
                    this.i0 = id3Var3;
                    this.j0 = null;
                    this.k0 = arrayList;
                    this.l0 = list6;
                    this.q0 = zBooleanValue;
                    this.r0 = j;
                    this.s0 = (byte) 4;
                    objD2 = id3Var3.d(arrayList5, this);
                    if (objD2 == jm1Var) {
                        list2 = arrayList;
                        list3 = list6;
                        Iterable iterable2 = (Iterable) objD2;
                        iG02 = r65.g0(j81.r0(iterable2, 10));
                        if (iG02 < 16) {
                            iG02 = 16;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iG02);
                        for (Object obj4 : iterable2) {
                            linkedHashMap2.put(((xb8) obj4).a, obj4);
                        }
                        ArrayList arrayList6 = new ArrayList();
                        it3 = list3.iterator();
                        while (it3.hasNext()) {
                            xb8 xb8Var3 = (xb8) linkedHashMap2.get(((ld8) it3.next()).a);
                            if (xb8Var3 != null) {
                                arrayList6.add(xb8Var3);
                            }
                        }
                        ArrayList arrayList7 = new ArrayList();
                        size2 = arrayList6.size();
                        i2 = 0;
                        while (i2 < size2) {
                            Object obj5 = arrayList6.get(i2);
                            i2++;
                            xb8 xb8Var4 = (xb8) obj5;
                            if (!zBooleanValue || !xb8Var4.j) {
                                arrayList7.add(obj5);
                            }
                        }
                        listM1 = i81.m1(arrayList7, 6);
                        this.t0 = null;
                        this.i0 = id3Var3;
                        this.j0 = null;
                        this.k0 = list2;
                        this.l0 = null;
                        this.m0 = listM1;
                        this.n0 = null;
                        this.q0 = zBooleanValue;
                        this.r0 = j;
                        this.s0 = (byte) 5;
                        objC2 = id3Var3.c(j - 7776000000L, 300, this);
                        if (objC2 == jm1Var) {
                            id3Var4 = id3Var3;
                            List list7 = (List) objC2;
                            ArrayList arrayList8 = new ArrayList(j81.r0(list7, 10));
                            it4 = list7.iterator();
                            while (it4.hasNext()) {
                                arrayList8.add(((ld8) it4.next()).a);
                            }
                            this.t0 = null;
                            this.i0 = id3Var4;
                            this.j0 = null;
                            this.k0 = list2;
                            this.l0 = null;
                            this.m0 = listM1;
                            this.n0 = list7;
                            this.q0 = zBooleanValue;
                            this.r0 = j;
                            this.s0 = (byte) 6;
                            objD3 = id3Var4.d(arrayList8, this);
                            if (objD3 == jm1Var) {
                                list4 = listM1;
                                list5 = list7;
                                Iterable iterable3 = (Iterable) objD3;
                                iG03 = r65.g0(j81.r0(iterable3, 10));
                                if (iG03 < 16) {
                                    iG03 = 16;
                                }
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iG03);
                                for (Object obj6 : iterable3) {
                                    linkedHashMap3.put(((xb8) obj6).a, obj6);
                                }
                                HashMap map2 = new HashMap();
                                HashMap map3 = new HashMap();
                                it5 = list5.iterator();
                                while (it5.hasNext()) {
                                    ld8 ld8Var = (ld8) it5.next();
                                    Throwable th3 = th;
                                    xb8 xb8Var5 = (xb8) linkedHashMap3.get(ld8Var.a);
                                    if (xb8Var5 == null) {
                                        th = th3;
                                    } else {
                                        Iterator it7 = it5;
                                        List listS0 = rp8.s0(xb8Var5.d, new String[]{","}, i4);
                                        List listS02 = rp8.s0(xb8Var5.c, new String[]{", "}, i4);
                                        Iterator it8 = listS0.iterator();
                                        int i5 = 0;
                                        while (it8.hasNext()) {
                                            Object next = it8.next();
                                            int i6 = i5 + 1;
                                            if (i5 < 0) {
                                                r55.l0();
                                                throw th3;
                                            }
                                            String str = (String) next;
                                            Iterator it9 = it8;
                                            LinkedHashMap linkedHashMap4 = linkedHashMap3;
                                            if (zp8.N(str, "UC", false)) {
                                                Long l = (Long) map2.get(str);
                                                long jLongValue = l != null ? l.longValue() : 0L;
                                                id3 id3Var6 = id3Var4;
                                                long j2 = jLongValue + ld8Var.b;
                                                id3Var5 = id3Var6;
                                                map2.put(str, new Long(j2));
                                                String str2 = (String) i81.M0(i5, listS02);
                                                if (str2 != null) {
                                                    map3.putIfAbsent(str, str2);
                                                }
                                            } else {
                                                id3Var5 = id3Var4;
                                            }
                                            it8 = it9;
                                            i5 = i6;
                                            linkedHashMap3 = linkedHashMap4;
                                            id3Var4 = id3Var5;
                                            i4 = 6;
                                        }
                                        it5 = it7;
                                        th = th3;
                                    }
                                }
                                ?? r19 = th;
                                id3 id3Var7 = id3Var4;
                                Set setEntrySet = map2.entrySet();
                                setEntrySet.getClass();
                                List listM13 = i81.m1(i81.k1(setEntrySet, new d12((byte) 1)), 10);
                                ArrayList arrayList9 = new ArrayList(j81.r0(listM13, 10));
                                it6 = listM13.iterator();
                                while (it6.hasNext()) {
                                    arrayList9.add((String) ((Map.Entry) it6.next()).getKey());
                                }
                                this.t0 = r19;
                                this.i0 = r19;
                                this.j0 = r19;
                                this.k0 = list2;
                                this.l0 = r19;
                                this.m0 = list4;
                                this.n0 = r19;
                                this.o0 = map3;
                                this.p0 = arrayList9;
                                this.q0 = zBooleanValue;
                                this.r0 = j;
                                this.s0 = (byte) 7;
                                objA = id3Var7.a(arrayList9, this);
                                if (objA != jm1Var) {
                                    map = map3;
                                    arrayList2 = arrayList9;
                                    Iterable iterable4 = (Iterable) objA;
                                    int iG04 = r65.g0(j81.r0(iterable4, 10));
                                    LinkedHashMap linkedHashMap5 = new LinkedHashMap(iG04 >= 16 ? 16 : iG04);
                                    for (Object obj7 : iterable4) {
                                        linkedHashMap5.put(((bu) obj7).a, obj7);
                                    }
                                    ArrayList arrayList10 = new ArrayList(j81.r0(arrayList2, 10));
                                    size3 = arrayList2.size();
                                    i3 = 0;
                                    while (i3 < size3) {
                                        Object obj8 = arrayList2.get(i3);
                                        i3++;
                                        String str3 = (String) obj8;
                                        bu buVar = (bu) linkedHashMap5.get(str3);
                                        if (buVar == null) {
                                            str3.getClass();
                                            String str4 = (String) map.get(str3);
                                            if (str4 == null) {
                                                str4 = "";
                                            }
                                            buVar = new bu(str3, str4, null, false, null, 0L, false, 124);
                                        }
                                        arrayList10.add(buVar);
                                    }
                                    tg7Var = new j32(list2, list4, arrayList10);
                                    ge2 ge2Var = ge2.X;
                                    return !(tg7Var instanceof tg7) ? new j32(ge2Var, ge2Var, ge2Var) : tg7Var;
                                }
                            }
                        }
                    }
                }
                return jm1Var;
            case 1:
                j = this.r0;
                zBooleanValue = this.q0;
                id3Var = this.i0;
                x32.R(obj);
                objB = obj;
                List listM122 = i81.m1(i81.E0((Iterable) objB), 14);
                this.t0 = null;
                this.i0 = id3Var;
                this.j0 = listM122;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 2;
                objD = id3Var.d(listM122, this);
                if (objD != jm1Var) {
                }
                break;
            case 2:
                j = this.r0;
                zBooleanValue = this.q0;
                list = this.j0;
                id3Var2 = this.i0;
                x32.R(obj);
                objD = obj;
                Iterable iterable5 = (Iterable) objD;
                iG0 = r65.g0(j81.r0(iterable5, 10));
                if (iG0 < 16) {
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(iG0);
                while (r13.hasNext()) {
                }
                ArrayList arrayList32 = new ArrayList();
                it = list.iterator();
                while (it.hasNext()) {
                }
                ArrayList arrayList42 = new ArrayList();
                size = arrayList32.size();
                i = 0;
                while (i < size) {
                }
                this.t0 = null;
                this.i0 = id3Var2;
                this.j0 = null;
                this.k0 = arrayList42;
                this.l0 = null;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 3;
                objC = id3Var2.c(j - 3888000000L, 12, this);
                arrayList = arrayList42;
                if (objC == jm1Var) {
                }
                return jm1Var;
            case 3:
                j = this.r0;
                zBooleanValue = this.q0;
                ?? r11 = this.k0;
                id3Var2 = this.i0;
                x32.R(obj);
                objC = obj;
                arrayList = r11;
                id3Var3 = id3Var2;
                List list62 = (List) objC;
                ArrayList arrayList52 = new ArrayList(j81.r0(list62, 10));
                it2 = list62.iterator();
                while (it2.hasNext()) {
                }
                this.t0 = null;
                this.i0 = id3Var3;
                this.j0 = null;
                this.k0 = arrayList;
                this.l0 = list62;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 4;
                objD2 = id3Var3.d(arrayList52, this);
                if (objD2 == jm1Var) {
                }
                break;
            case 4:
                j = this.r0;
                zBooleanValue = this.q0;
                list3 = this.l0;
                list2 = this.k0;
                id3Var3 = this.i0;
                x32.R(obj);
                objD2 = obj;
                Iterable iterable22 = (Iterable) objD2;
                iG02 = r65.g0(j81.r0(iterable22, 10));
                if (iG02 < 16) {
                }
                LinkedHashMap linkedHashMap22 = new LinkedHashMap(iG02);
                while (r3.hasNext()) {
                }
                ArrayList arrayList62 = new ArrayList();
                it3 = list3.iterator();
                while (it3.hasNext()) {
                }
                ArrayList arrayList72 = new ArrayList();
                size2 = arrayList62.size();
                i2 = 0;
                while (i2 < size2) {
                }
                listM1 = i81.m1(arrayList72, 6);
                this.t0 = null;
                this.i0 = id3Var3;
                this.j0 = null;
                this.k0 = list2;
                this.l0 = null;
                this.m0 = listM1;
                this.n0 = null;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 5;
                objC2 = id3Var3.c(j - 7776000000L, 300, this);
                if (objC2 == jm1Var) {
                }
                return jm1Var;
            case 5:
                j = this.r0;
                zBooleanValue = this.q0;
                listM1 = this.m0;
                list2 = this.k0;
                id3Var3 = this.i0;
                x32.R(obj);
                objC2 = obj;
                id3Var4 = id3Var3;
                List list72 = (List) objC2;
                ArrayList arrayList82 = new ArrayList(j81.r0(list72, 10));
                it4 = list72.iterator();
                while (it4.hasNext()) {
                }
                this.t0 = null;
                this.i0 = id3Var4;
                this.j0 = null;
                this.k0 = list2;
                this.l0 = null;
                this.m0 = listM1;
                this.n0 = list72;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 6;
                objD3 = id3Var4.d(arrayList82, this);
                if (objD3 == jm1Var) {
                }
                break;
            case 6:
                j = this.r0;
                zBooleanValue = this.q0;
                list5 = this.n0;
                List list8 = this.m0;
                List list9 = this.k0;
                id3Var4 = this.i0;
                x32.R(obj);
                objD3 = obj;
                list4 = list8;
                list2 = list9;
                Iterable iterable32 = (Iterable) objD3;
                iG03 = r65.g0(j81.r0(iterable32, 10));
                if (iG03 < 16) {
                }
                LinkedHashMap linkedHashMap32 = new LinkedHashMap(iG03);
                while (r3.hasNext()) {
                }
                HashMap map22 = new HashMap();
                HashMap map32 = new HashMap();
                it5 = list5.iterator();
                while (it5.hasNext()) {
                }
                ?? r192 = th;
                id3 id3Var72 = id3Var4;
                Set setEntrySet2 = map22.entrySet();
                setEntrySet2.getClass();
                List listM132 = i81.m1(i81.k1(setEntrySet2, new d12((byte) 1)), 10);
                ArrayList arrayList92 = new ArrayList(j81.r0(listM132, 10));
                it6 = listM132.iterator();
                while (it6.hasNext()) {
                }
                this.t0 = r192;
                this.i0 = r192;
                this.j0 = r192;
                this.k0 = list2;
                this.l0 = r192;
                this.m0 = list4;
                this.n0 = r192;
                this.o0 = map32;
                this.p0 = arrayList92;
                this.q0 = zBooleanValue;
                this.r0 = j;
                this.s0 = (byte) 7;
                objA = id3Var72.a(arrayList92, this);
                if (objA != jm1Var) {
                }
                return jm1Var;
            case 7:
                arrayList2 = this.p0;
                map = this.o0;
                list4 = this.m0;
                List list10 = this.k0;
                x32.R(obj);
                list2 = list10;
                objA = obj;
                Iterable iterable42 = (Iterable) objA;
                int iG042 = r65.g0(j81.r0(iterable42, 10));
                LinkedHashMap linkedHashMap52 = new LinkedHashMap(iG042 >= 16 ? 16 : iG042);
                while (r0.hasNext()) {
                }
                ArrayList arrayList102 = new ArrayList(j81.r0(arrayList2, 10));
                size3 = arrayList2.size();
                i3 = 0;
                while (i3 < size3) {
                }
                tg7Var = new j32(list2, list4, arrayList102);
                ge2 ge2Var2 = ge2.X;
                if (!(tg7Var instanceof tg7)) {
                }
                break;
            default:
                qi0.p("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
