package com.ninja.engine;

import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ninja.engine.oOooOoOo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC1105Um({InterfaceC1105Um.OooO00o.LIBRARY_GROUP_PREFIX})
public class C3971oOooOoOo {
    public static final String OooO = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final int OooO00o = 4;
    public static final int OooO0O0 = 14;
    public static final int OooO0OO = 5;
    public static final int OooO0Oo = 25;
    public static final int OooO0o0 = 5;
    public static final String OooO0oO = "\n\u000b\f\r\u0085\u2028\u2029";
    public static final String OooO0oo = "\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000";
    public static final String OooOO0 = ",*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final String OooOO0O = "(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    public static final String OooOOO = "(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)";
    public static final String OooOOO0 = ",\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final String OooOOOO = ":,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029";
    public static final String OooOOOo = "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";
    public static final OooO00o[] OooO0o = {new OooO00o(99, 99, -1, -1), new OooO00o(35, 36, -1, -1), new OooO00o(71, 72, -1, -1), new OooO00o(96, 96, -1, -1), new OooO00o(85, 86, -1, -1), new OooO00o(90, 96, -1, -1), new OooO00o(80, 81, -1, -1), new OooO00o(6, 6, -1, -1), new OooO00o(20, 20, -1, -1), new OooO00o(19, 19, -1, -1), new OooO00o(32, 34, -1, -1), new OooO00o(96, 96, -1, -1), new OooO00o(30, 31, -1, -1), new OooO00o(96, 96, -1, -1), new OooO00o(96, 96, -1, -1), new OooO00o(50, 52, -1, -1), new OooO00o(83, 83, -1, -1), new OooO00o(60, 62, -1, -1), new OooO00o(46, 47, -1, -1), new OooO00o(66, 67, 73, -1), new OooO00o(40, 42, -1, -1), new OooO00o(70, 71, -1, -1), new OooO00o(1, 2, -1, -1), new OooO00o(20, 21, -1, -1), new OooO00o(3, 4, -1, -1), new OooO00o(96, 96, -1, -1), new OooO00o(48, 49, -1, -1), new OooO00o(55, 56, -1, -1), new OooO00o(63, 65, -1, -1), new OooO00o(96, 96, -1, -1), new OooO00o(38, 39, -1, -1), new OooO00o(55, 56, -1, -1), new OooO00o(27, 28, -1, -1), new OooO00o(58, 58, -1, -1), new OooO00o(68, 69, -1, -1), new OooO00o(3, 4, -1, -1), new OooO00o(7, 8, -1, -1), new OooO00o(87, 88, 86, -1), new OooO00o(88, 89, 96, -1), new OooO00o(10, 14, 0, 6), new OooO00o(43, 45, -1, -1), new OooO00o(73, 74, -1, -1), new OooO00o(97, 97, -1, -1), new OooO00o(15, 19, -1, -1), new OooO00o(6, 6, 0, 9), new OooO00o(96, 96, -1, -1), new OooO00o(2, 2, -1, -1), new OooO00o(29, 29, -1, -1), new OooO00o(57, 57, -1, -1), new OooO00o(37, 38, -1, -1), new OooO00o(75, 79, 87, 88), new OooO00o(84, 84, -1, -1), new OooO00o(22, 24, 20, -1), new OooO00o(6, 9, -1, -1), new OooO00o(5, 5, -1, -1), new OooO00o(98, 99, -1, -1), new OooO00o(53, 54, -1, -1), new OooO00o(24, 26, -1, -1), new OooO00o(82, 83, -1, -1)};
    public static final Pattern OooOO0o = Pattern.compile("[^,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]+(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    public static final Pattern OooOOo0 = Pattern.compile("(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"'\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    public static final Pattern OooOOo = Pattern.compile("(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+of[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+states[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+of[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+mariana[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+carolina)|(nd|north[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+dakota)|(ne|nebraska)|(nh|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+hampshire)|(nj|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+jersey)|(nm|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+mexico)|(nv|nevada)|(ny|new[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+york)|(oh|ohio)|(ok|oklahoma)|(or|oregon)|(pa|pennsylvania)|(pr|puerto[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+rico)|(pw|palau)|(ri|rhode[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+island)|(sc|south[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+carolina)|(sd|south[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+dakota)|(tn|tennessee)|(tx|texas)|(ut|utah)|(va|virginia)|(vi|virgin[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+islands)|(vt|vermont)|(wa|washington)|(wi|wisconsin)|(wv|west[\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000]+virginia)|(wy|wyoming))(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    public static final Pattern OooOOoo = Pattern.compile("(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);
    public static final Pattern OooOo00 = Pattern.compile("([0-9]+)(st|nd|rd|th)", 2);
    public static final Pattern OooOo0 = Pattern.compile("(?:[0-9]{5}(?:-[0-9]{4})?)(?=[,*•\t  \u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006 \u2008\u2009\u200a \u205f\u3000\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    /* JADX INFO: renamed from: com.ninja.engine.oOooOoOo$OooO00o */
    public static class OooO00o {
        public int OooO00o;
        public int OooO0O0;
        public int OooO0OO;
        public int OooO0Oo;

        public OooO00o(int i, int i2, int i3, int i4) {
            this.OooO00o = i;
            this.OooO0O0 = i2;
            this.OooO0OO = i3;
            this.OooO0Oo = i4;
        }

        public boolean OooO00o(String str) {
            int i = Integer.parseInt(str.substring(0, 2));
            return (this.OooO00o <= i && i <= this.OooO0O0) || i == this.OooO0OO || i == this.OooO0Oo;
        }
    }

    @PH
    public static MatchResult OooO(String str, int i) {
        if (i > 0 && OooOO0.indexOf(str.charAt(i - 1)) == -1) {
            return null;
        }
        Matcher matcherRegion = OooOOo.matcher(str).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return matcherRegion.toMatchResult();
        }
        return null;
    }

    public static int OooO00o(String str, MatchResult matchResult) {
        int length;
        MatchResult matchResultOooO;
        int iEnd = matchResult.end();
        Matcher matcher = OooOO0o.matcher(str);
        String strGroup = "";
        int i = 1;
        int i2 = 1;
        boolean z = true;
        boolean z2 = false;
        int i3 = -1;
        int iEnd2 = -1;
        while (iEnd < str.length()) {
            if (!matcher.find(iEnd)) {
                length = str.length();
            } else if (matcher.end() - matcher.start() <= 25) {
                while (iEnd < matcher.start()) {
                    int i4 = iEnd + 1;
                    if (OooO0oO.indexOf(str.charAt(iEnd)) != -1) {
                        i++;
                    }
                    iEnd = i4;
                }
                if (i > 5 || (i2 = i2 + 1) > 14) {
                    break;
                }
                if (OooO0oo(str, iEnd) == null) {
                    if (!OooO0Oo(matcher.group(0))) {
                        if (i2 == 5 && !z2) {
                            iEnd = matcher.end();
                            break;
                        }
                        if (z2 && i2 > 4 && (matchResultOooO = OooO(str, iEnd)) != null) {
                            if (strGroup.equals("et") && matchResultOooO.group(0).equals("al")) {
                                iEnd = matchResultOooO.end();
                                break;
                            }
                            Matcher matcher2 = OooOO0o.matcher(str);
                            if (!matcher2.find(matchResultOooO.end())) {
                                iEnd2 = matchResultOooO.end();
                            } else if (OooO0oO(matcher2.group(0), matchResultOooO)) {
                                return matcher2.end();
                            }
                        }
                        z = false;
                    } else {
                        z = false;
                        z2 = true;
                    }
                } else {
                    if (z && i > 1) {
                        return -iEnd;
                    }
                    if (i3 == -1) {
                        i3 = iEnd;
                    }
                }
                strGroup = matcher.group(0);
                iEnd = matcher.end();
            } else {
                length = matcher.end();
            }
            return -length;
        }
        if (iEnd2 > 0) {
            return iEnd2;
        }
        if (i3 <= 0) {
            i3 = iEnd;
        }
        return -i3;
    }

    public static boolean OooO0O0(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isDigit(str.charAt(i2))) {
                i++;
            }
        }
        if (i > 5) {
            return false;
        }
        Matcher matcher = OooOo00.matcher(str);
        if (!matcher.find()) {
            return true;
        }
        int i3 = Integer.parseInt(matcher.group(1));
        if (i3 == 0) {
            return false;
        }
        String lowerCase = matcher.group(2).toLowerCase(Locale.getDefault());
        int i4 = i3 % 10;
        if (i4 == 1) {
            return lowerCase.equals(i3 % 100 != 11 ? "st" : "th");
        }
        if (i4 == 2) {
            return lowerCase.equals(i3 % 100 != 12 ? "nd" : "th");
        }
        if (i4 != 3) {
            return lowerCase.equals("th");
        }
        return lowerCase.equals(i3 % 100 != 13 ? "rd" : "th");
    }

    public static String OooO0OO(String str) {
        Matcher matcher = OooOOo0.matcher(str);
        int iEnd = 0;
        while (matcher.find(iEnd)) {
            if (OooO0O0(matcher.group(0))) {
                int iStart = matcher.start();
                int iOooO00o = OooO00o(str, matcher);
                if (iOooO00o > 0) {
                    return str.substring(iStart, iOooO00o);
                }
                iEnd = -iOooO00o;
            } else {
                iEnd = matcher.end();
            }
        }
        return null;
    }

    @PH
    public static boolean OooO0Oo(String str) {
        return OooOOoo.matcher(str).matches();
    }

    @PH
    public static boolean OooO0o(String str, String str2) {
        return OooO0oO(str, OooO(str2, 0));
    }

    @PH
    public static boolean OooO0o0(String str) {
        return OooOo0.matcher(str).matches();
    }

    public static boolean OooO0oO(String str, MatchResult matchResult) {
        if (matchResult == null) {
            return false;
        }
        int iGroupCount = matchResult.groupCount();
        while (iGroupCount > 0) {
            int i = iGroupCount - 1;
            if (matchResult.group(iGroupCount) != null) {
                iGroupCount = i;
                break;
            }
            iGroupCount = i;
        }
        return OooOo0.matcher(str).matches() && OooO0o[iGroupCount].OooO00o(str);
    }

    @PH
    public static MatchResult OooO0oo(String str, int i) {
        if (i > 0 && OooOOOO.indexOf(str.charAt(i - 1)) == -1) {
            return null;
        }
        Matcher matcherRegion = OooOOo0.matcher(str).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            MatchResult matchResult = matcherRegion.toMatchResult();
            if (OooO0O0(matchResult.group(0))) {
                return matchResult;
            }
        }
        return null;
    }
}
