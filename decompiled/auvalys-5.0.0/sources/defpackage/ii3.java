package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-991fac5d3ecb6e2347fc7e8e23260e613fa82f49bbaf130099b4d4dee654f346 */
/* loaded from: classes.dex */
public final class ii3 extends n72 {
    public static final Pattern i = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder g = StandardCharsets.UTF_8.newDecoder();
    public final CharsetDecoder h = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // defpackage.n72
    public final li5 w(oi5 oi5Var, ByteBuffer byteBuffer) {
        String string;
        CharsetDecoder charsetDecoder = this.h;
        CharsetDecoder charsetDecoder2 = this.g;
        String str = null;
        try {
            string = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            try {
                String string2 = charsetDecoder.decode(byteBuffer).toString();
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = string2;
            } catch (CharacterCodingException unused2) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } finally {
            charsetDecoder2.reset();
            byteBuffer.rewind();
        }
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        if (string == null) {
            return new li5(new ki3(null, null, bArr));
        }
        Matcher matcher = i.matcher(string);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strD1 = s38.d1(strGroup);
                strD1.getClass();
                if (strD1.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strD1.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new li5(new ki3(str, str2, bArr));
    }
}
