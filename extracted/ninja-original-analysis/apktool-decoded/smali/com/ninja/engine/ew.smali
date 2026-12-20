.class public Lcom/ninja/engine/ew;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/BF;
.implements Lcom/ninja/engine/DF;


# static fields
.field public static final OooO00o:Lcom/ninja/engine/ew;

.field public static final OooO0O0:Ljava/util/regex/Pattern;

.field public static final OooO0OO:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/ew;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ew;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/ew;->OooO00o:Lcom/ninja/engine/ew;

    .line 7
    .line 8
    const-string v0, "\\\\[uU](.{4})"

    .line 9
    .line 10
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lcom/ninja/engine/ew;->OooO0O0:Ljava/util/regex/Pattern;

    .line 15
    .line 16
    const/16 v0, 0x5d

    .line 17
    .line 18
    new-array v0, v0, [Ljava/lang/String;

    .line 19
    .line 20
    sput-object v0, Lcom/ninja/engine/ew;->OooO0OO:[Ljava/lang/String;

    .line 21
    .line 22
    const/16 v1, 0x8

    .line 23
    .line 24
    const-string v2, "\\b"

    .line 25
    .line 26
    aput-object v2, v0, v1

    .line 27
    .line 28
    const/16 v1, 0x9

    .line 29
    .line 30
    const-string v2, "\\t"

    .line 31
    .line 32
    aput-object v2, v0, v1

    .line 33
    .line 34
    const/16 v1, 0xa

    .line 35
    .line 36
    const-string v2, "\\n"

    .line 37
    .line 38
    aput-object v2, v0, v1

    .line 39
    .line 40
    const/16 v1, 0xc

    .line 41
    .line 42
    const-string v2, "\\f"

    .line 43
    .line 44
    aput-object v2, v0, v1

    .line 45
    .line 46
    const/16 v1, 0xd

    .line 47
    .line 48
    const-string v2, "\\r"

    .line 49
    .line 50
    aput-object v2, v0, v1

    .line 51
    .line 52
    const/16 v1, 0x22

    .line 53
    .line 54
    const-string v2, "\\\""

    .line 55
    .line 56
    aput-object v2, v0, v1

    .line 57
    .line 58
    const/16 v1, 0x5c

    .line 59
    .line 60
    const-string v2, "\\\\"

    .line 61
    .line 62
    aput-object v2, v0, v1

    .line 63
    .line 64
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V
    .locals 1

    .line 1
    const/16 v0, 0x22

    .line 2
    .line 3
    invoke-virtual {p2, v0}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/ew;->OooO0o(Ljava/lang/String;Lcom/ninja/engine/lK;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, v0}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public OooO0O0(Ljava/lang/String;Ljava/util/concurrent/atomic/AtomicInteger;Lcom/ninja/engine/oO0O0Oo0;)Ljava/lang/Object;
    .locals 5

    .line 1
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, -0x1

    .line 14
    if-ge v1, v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    const/16 v4, 0x22

    .line 21
    .line 22
    if-ne v2, v4, :cond_0

    .line 23
    .line 24
    add-int/lit8 v2, v1, -0x1

    .line 25
    .line 26
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    const/16 v4, 0x5c

    .line 31
    .line 32
    if-eq v2, v4, :cond_0

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_0
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v1, -0x1

    .line 41
    :goto_1
    if-ne v1, v3, :cond_2

    .line 42
    .line 43
    new-instance p2, Lcom/ninja/engine/bn$OooO00o;

    .line 44
    .line 45
    invoke-direct {p2}, Lcom/ninja/engine/bn$OooO00o;-><init>()V

    .line 46
    .line 47
    .line 48
    iget-object v1, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO00o:Lcom/ninja/engine/ooOOOoo;

    .line 49
    .line 50
    invoke-virtual {v1}, Lcom/ninja/engine/ooOOOoo;->OooO0Oo()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    add-int/lit8 v0, v0, -0x1

    .line 55
    .line 56
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    iget-object p3, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 61
    .line 62
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 63
    .line 64
    .line 65
    move-result p3

    .line 66
    invoke-virtual {p2, v1, p1, p3}, Lcom/ninja/engine/bn$OooO00o;->OooOOO(Ljava/lang/String;Ljava/lang/String;I)V

    .line 67
    .line 68
    .line 69
    return-object p2

    .line 70
    :cond_2
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p0, p1}, Lcom/ninja/engine/ew;->OooO0oo(Ljava/lang/String;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    invoke-virtual {p0, p2}, Lcom/ninja/engine/ew;->OooO0oO(Ljava/lang/String;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object p2

    .line 82
    if-nez p2, :cond_3

    .line 83
    .line 84
    new-instance p2, Lcom/ninja/engine/bn$OooO00o;

    .line 85
    .line 86
    invoke-direct {p2}, Lcom/ninja/engine/bn$OooO00o;-><init>()V

    .line 87
    .line 88
    .line 89
    iget-object v0, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO00o:Lcom/ninja/engine/ooOOOoo;

    .line 90
    .line 91
    invoke-virtual {v0}, Lcom/ninja/engine/ooOOOoo;->OooO0Oo()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    iget-object p3, p3, Lcom/ninja/engine/oO0O0Oo0;->OooO0O0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 96
    .line 97
    invoke-virtual {p3}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 98
    .line 99
    .line 100
    move-result p3

    .line 101
    invoke-virtual {p2, v0, p1, p3}, Lcom/ninja/engine/bn$OooO00o;->OooOO0O(Ljava/lang/String;Ljava/lang/String;I)V

    .line 102
    .line 103
    .line 104
    :cond_3
    return-object p2
.end method

.method public OooO0OO()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public OooO0Oo(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "\""

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final OooO0o(Ljava/lang/String;Lcom/ninja/engine/lK;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-ge v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->codePointAt(I)I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    sget-object v2, Lcom/ninja/engine/ew;->OooO0OO:[Ljava/lang/String;

    .line 13
    .line 14
    array-length v3, v2

    .line 15
    if-ge v1, v3, :cond_0

    .line 16
    .line 17
    aget-object v1, v2, v1

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {p2, v1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {p2, v1}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 30
    .line 31
    .line 32
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method public OooO0o0(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    instance-of v0, p1, Ljava/lang/Character;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    instance-of v0, p1, Ljava/net/URL;

    .line 10
    .line 11
    if-nez v0, :cond_1

    .line 12
    .line 13
    instance-of v0, p1, Ljava/net/URI;

    .line 14
    .line 15
    if-nez v0, :cond_1

    .line 16
    .line 17
    instance-of p1, p1, Ljava/lang/Enum;

    .line 18
    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    goto :goto_1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    :goto_1
    return p1
.end method

.method public OooO0oO(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 7
    .line 8
    if-ge v0, v1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    add-int/lit8 v2, v0, 0x1

    .line 15
    .line 16
    invoke-virtual {p1, v2}, Ljava/lang/String;->charAt(I)C

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/16 v4, 0x5c

    .line 21
    .line 22
    if-ne v1, v4, :cond_0

    .line 23
    .line 24
    if-ne v3, v4, :cond_0

    .line 25
    .line 26
    move v0, v2

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    if-ne v1, v4, :cond_1

    .line 29
    .line 30
    const/16 v1, 0x62

    .line 31
    .line 32
    if-eq v3, v1, :cond_1

    .line 33
    .line 34
    const/16 v1, 0x66

    .line 35
    .line 36
    if-eq v3, v1, :cond_1

    .line 37
    .line 38
    const/16 v1, 0x6e

    .line 39
    .line 40
    if-eq v3, v1, :cond_1

    .line 41
    .line 42
    const/16 v1, 0x74

    .line 43
    .line 44
    if-eq v3, v1, :cond_1

    .line 45
    .line 46
    const/16 v1, 0x72

    .line 47
    .line 48
    if-eq v3, v1, :cond_1

    .line 49
    .line 50
    const/16 v1, 0x22

    .line 51
    .line 52
    if-eq v3, v1, :cond_1

    .line 53
    .line 54
    if-eq v3, v4, :cond_1

    .line 55
    .line 56
    const/4 p1, 0x0

    .line 57
    return-object p1

    .line 58
    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const-string v0, "\\n"

    .line 62
    .line 63
    const-string v1, "\n"

    .line 64
    .line 65
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const-string v0, "\\\""

    .line 70
    .line 71
    const-string v1, "\""

    .line 72
    .line 73
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    const-string v0, "\\t"

    .line 78
    .line 79
    const-string v1, "\t"

    .line 80
    .line 81
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p1

    .line 85
    const-string v0, "\\r"

    .line 86
    .line 87
    const-string v1, "\r"

    .line 88
    .line 89
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    const-string v0, "\\\\"

    .line 94
    .line 95
    const-string v1, "\\"

    .line 96
    .line 97
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object p1

    .line 101
    const-string v0, "\\/"

    .line 102
    .line 103
    const-string v1, "/"

    .line 104
    .line 105
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string v0, "\\b"

    .line 110
    .line 111
    const-string v1, "\u0008"

    .line 112
    .line 113
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    const-string v0, "\\f"

    .line 118
    .line 119
    const-string v1, "\u000c"

    .line 120
    .line 121
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object p1

    .line 125
    return-object p1
.end method

.method public OooO0oo(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    sget-object v0, Lcom/ninja/engine/ew;->OooO0O0:Ljava/util/regex/Pattern;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->group()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    new-instance v2, Ljava/lang/String;

    .line 18
    .line 19
    const/4 v3, 0x1

    .line 20
    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const/16 v4, 0x10

    .line 25
    .line 26
    invoke-static {v3, v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    invoke-static {v3}, Ljava/lang/Character;->toChars(I)[C

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-direct {v2, v3}, Ljava/lang/String;-><init>([C)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "string"

    .line 2
    .line 3
    return-object v0
.end method
