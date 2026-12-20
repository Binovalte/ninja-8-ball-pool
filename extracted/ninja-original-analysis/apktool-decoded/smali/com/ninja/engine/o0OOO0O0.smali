.class public final Lcom/ninja/engine/o0OOO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/o0OOO0O0$OooO00o;,
        Lcom/ninja/engine/o0OOO0O0$OooO0O0;
    }
.end annotation


# static fields
.field public static final OooO:C = '\u200f'

.field public static final OooO0Oo:Lcom/ninja/engine/ty;

.field public static final OooO0o:C = '\u202b'

.field public static final OooO0o0:C = '\u202a'

.field public static final OooO0oO:C = '\u202c'

.field public static final OooO0oo:C = '\u200e'

.field public static final OooOO0:Ljava/lang/String;

.field public static final OooOO0O:Ljava/lang/String;

.field public static final OooOO0o:Ljava/lang/String; = ""

.field public static final OooOOO:I = 0x2

.field public static final OooOOO0:I = 0x2

.field public static final OooOOOO:Lcom/ninja/engine/o0OOO0O0;

.field public static final OooOOOo:Lcom/ninja/engine/o0OOO0O0;

.field public static final OooOOo:I = 0x0

.field public static final OooOOo0:I = -0x1

.field public static final OooOOoo:I = 0x1


# instance fields
.field public final OooO00o:Z

.field public final OooO0O0:I

.field public final OooO0OO:Lcom/ninja/engine/ty;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lcom/ninja/engine/uy;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    sput-object v0, Lcom/ninja/engine/o0OOO0O0;->OooO0Oo:Lcom/ninja/engine/ty;

    .line 4
    .line 5
    const/16 v1, 0x200e

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Character;->toString(C)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sput-object v1, Lcom/ninja/engine/o0OOO0O0;->OooOO0:Ljava/lang/String;

    .line 12
    .line 13
    const/16 v1, 0x200f

    .line 14
    .line 15
    invoke-static {v1}, Ljava/lang/Character;->toString(C)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    sput-object v1, Lcom/ninja/engine/o0OOO0O0;->OooOO0O:Ljava/lang/String;

    .line 20
    .line 21
    new-instance v1, Lcom/ninja/engine/o0OOO0O0;

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-direct {v1, v2, v3, v0}, Lcom/ninja/engine/o0OOO0O0;-><init>(ZILcom/ninja/engine/ty;)V

    .line 26
    .line 27
    .line 28
    sput-object v1, Lcom/ninja/engine/o0OOO0O0;->OooOOOO:Lcom/ninja/engine/o0OOO0O0;

    .line 29
    .line 30
    new-instance v1, Lcom/ninja/engine/o0OOO0O0;

    .line 31
    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-direct {v1, v2, v3, v0}, Lcom/ninja/engine/o0OOO0O0;-><init>(ZILcom/ninja/engine/ty;)V

    .line 34
    .line 35
    .line 36
    sput-object v1, Lcom/ninja/engine/o0OOO0O0;->OooOOOo:Lcom/ninja/engine/o0OOO0O0;

    .line 37
    .line 38
    return-void
.end method

.method public constructor <init>(ZILcom/ninja/engine/ty;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0O0:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0OO:Lcom/ninja/engine/ty;

    .line 9
    .line 10
    return-void
.end method

.method public static OooO00o(Ljava/lang/CharSequence;)I
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOO0O0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/o0OOO0O0$OooO0O0;-><init>(Ljava/lang/CharSequence;Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOO0O0$OooO0O0;->OooO0Oo()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static OooO0O0(Ljava/lang/CharSequence;)I
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOO0O0$OooO0O0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/ninja/engine/o0OOO0O0$OooO0O0;-><init>(Ljava/lang/CharSequence;Z)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOO0O0$OooO0O0;->OooO0o0()I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static OooO0OO()Lcom/ninja/engine/o0OOO0O0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOO0O0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO00o()Lcom/ninja/engine/o0OOO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public static OooO0Oo(Ljava/util/Locale;)Lcom/ninja/engine/o0OOO0O0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOO0O0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;-><init>(Ljava/util/Locale;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO00o()Lcom/ninja/engine/o0OOO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooO0o0(Z)Lcom/ninja/engine/o0OOO0O0;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/o0OOO0O0$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/ninja/engine/o0OOO0O0$OooO00o;->OooO00o()Lcom/ninja/engine/o0OOO0O0;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static OooOO0(Ljava/util/Locale;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/Ly;->OooO00o(Ljava/util/Locale;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    const/4 v0, 0x1

    .line 6
    if-ne p0, v0, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method


# virtual methods
.method public OooO()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o()Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0O0:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0x2

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    return v0
.end method

.method public OooO0oO(Ljava/lang/CharSequence;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-interface {v0, p1, v2, v1}, Lcom/ninja/engine/ty;->OooO0O0(Ljava/lang/CharSequence;II)Z

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public OooO0oo(Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/o0OOO0O0;->OooO0oO(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final OooOO0O(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p2, p1, v1, v0}, Lcom/ninja/engine/ty;->OooO0O0(Ljava/lang/CharSequence;II)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/o0OOO0O0;->OooO0O0(Ljava/lang/CharSequence;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    sget-object p1, Lcom/ninja/engine/o0OOO0O0;->OooOO0:Ljava/lang/String;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_1
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    invoke-static {p1}, Lcom/ninja/engine/o0OOO0O0;->OooO0O0(Ljava/lang/CharSequence;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 p2, -0x1

    .line 37
    if-ne p1, p2, :cond_3

    .line 38
    .line 39
    :cond_2
    sget-object p1, Lcom/ninja/engine/o0OOO0O0;->OooOO0O:Ljava/lang/String;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_3
    const-string p1, ""

    .line 43
    .line 44
    return-object p1
.end method

.method public final OooOO0o(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p2, p1, v1, v0}, Lcom/ninja/engine/ty;->OooO0O0(Ljava/lang/CharSequence;II)Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 11
    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    if-nez p2, :cond_0

    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/o0OOO0O0;->OooO00o(Ljava/lang/CharSequence;)I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/4 v1, 0x1

    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    sget-object p1, Lcom/ninja/engine/o0OOO0O0;->OooOO0:Ljava/lang/String;

    .line 24
    .line 25
    return-object p1

    .line 26
    :cond_1
    iget-boolean v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    if-eqz p2, :cond_2

    .line 31
    .line 32
    invoke-static {p1}, Lcom/ninja/engine/o0OOO0O0;->OooO00o(Ljava/lang/CharSequence;)I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    const/4 p2, -0x1

    .line 37
    if-ne p1, p2, :cond_3

    .line 38
    .line 39
    :cond_2
    sget-object p1, Lcom/ninja/engine/o0OOO0O0;->OooOO0O:Ljava/lang/String;

    .line 40
    .line 41
    return-object p1

    .line 42
    :cond_3
    const-string p1, ""

    .line 43
    .line 44
    return-object p1
.end method

.method public OooOOO(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/o0OOO0O0;->OooOOOO(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;Z)Ljava/lang/CharSequence;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public OooOOO0(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0OOO0O0;->OooOOOO(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;Z)Ljava/lang/CharSequence;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public OooOOOO(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;Z)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    invoke-interface {p2, p1, v0, v1}, Lcom/ninja/engine/ty;->OooO0O0(Ljava/lang/CharSequence;II)Z

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    new-instance v0, Landroid/text/SpannableStringBuilder;

    .line 15
    .line 16
    invoke-direct {v0}, Landroid/text/SpannableStringBuilder;-><init>()V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/ninja/engine/o0OOO0O0;->OooO0o()Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_2

    .line 24
    .line 25
    if-eqz p3, :cond_2

    .line 26
    .line 27
    if-eqz p2, :cond_1

    .line 28
    .line 29
    sget-object v1, Lcom/ninja/engine/uy;->OooO0O0:Lcom/ninja/engine/ty;

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v1, Lcom/ninja/engine/uy;->OooO00o:Lcom/ninja/engine/ty;

    .line 33
    .line 34
    :goto_0
    invoke-virtual {p0, p1, v1}, Lcom/ninja/engine/o0OOO0O0;->OooOO0o(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-boolean v1, p0, Lcom/ninja/engine/o0OOO0O0;->OooO00o:Z

    .line 42
    .line 43
    if-eq p2, v1, :cond_4

    .line 44
    .line 45
    if-eqz p2, :cond_3

    .line 46
    .line 47
    const/16 v1, 0x202b

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_3
    const/16 v1, 0x202a

    .line 51
    .line 52
    :goto_1
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 56
    .line 57
    .line 58
    const/16 v1, 0x202c

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Landroid/text/SpannableStringBuilder;->append(C)Landroid/text/SpannableStringBuilder;

    .line 61
    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_4
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 65
    .line 66
    .line 67
    :goto_2
    if-eqz p3, :cond_6

    .line 68
    .line 69
    if-eqz p2, :cond_5

    .line 70
    .line 71
    sget-object p2, Lcom/ninja/engine/uy;->OooO0O0:Lcom/ninja/engine/ty;

    .line 72
    .line 73
    goto :goto_3

    .line 74
    :cond_5
    sget-object p2, Lcom/ninja/engine/uy;->OooO00o:Lcom/ninja/engine/ty;

    .line 75
    .line 76
    :goto_3
    invoke-virtual {p0, p1, p2}, Lcom/ninja/engine/o0OOO0O0;->OooOO0O(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {v0, p1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    .line 81
    .line 82
    .line 83
    :cond_6
    return-object v0
.end method

.method public OooOOOo(Ljava/lang/CharSequence;Z)Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/o0OOO0O0;->OooOOOO(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;Z)Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public OooOOo(Ljava/lang/String;Lcom/ninja/engine/ty;)Ljava/lang/String;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, p1, p2, v0}, Lcom/ninja/engine/o0OOO0O0;->OooOOoo(Ljava/lang/String;Lcom/ninja/engine/ty;Z)Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public OooOOo0(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {p0, p1, v0, v1}, Lcom/ninja/engine/o0OOO0O0;->OooOOoo(Ljava/lang/String;Lcom/ninja/engine/ty;Z)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public OooOOoo(Ljava/lang/String;Lcom/ninja/engine/ty;Z)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/ninja/engine/o0OOO0O0;->OooOOOO(Ljava/lang/CharSequence;Lcom/ninja/engine/ty;Z)Ljava/lang/CharSequence;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public OooOo00(Ljava/lang/String;Z)Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/o0OOO0O0;->OooO0OO:Lcom/ninja/engine/ty;

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0, p2}, Lcom/ninja/engine/o0OOO0O0;->OooOOoo(Ljava/lang/String;Lcom/ninja/engine/ty;Z)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
