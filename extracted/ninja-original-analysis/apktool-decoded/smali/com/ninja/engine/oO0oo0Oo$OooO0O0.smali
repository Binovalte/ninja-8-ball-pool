.class public Lcom/ninja/engine/oO0oo0Oo$OooO0O0;
.super Lcom/ninja/engine/oO0oo0Oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0oo0Oo;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0O0"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/ninja/engine/oO0oo0Oo;-><init>(Lcom/ninja/engine/oO0oo0Oo$OooO00o;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/oO0oo0Oo$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/ninja/engine/oO0oo0Oo$OooO0O0;-><init>()V

    return-void
.end method


# virtual methods
.method public OooO()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "yyyy-MM-dd\'T\'HH:mm:ssZ"

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO00o(Ljava/lang/Object;Lcom/ninja/engine/lK;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Lcom/ninja/engine/lK;->OooO0OO()Lcom/ninja/engine/oO0oOooO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, v0}, Lcom/ninja/engine/oO0oo0Oo;->OooO0o(Lcom/ninja/engine/oO0oo0Oo;Lcom/ninja/engine/oO0oOooO;)Ljava/text/DateFormat;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p2}, Lcom/ninja/engine/lK;->OooO0OO()Lcom/ninja/engine/oO0oOooO;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Lcom/ninja/engine/oO0oOooO;->OooO00o()Ljava/util/TimeZone;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const-string v1, "UTC"

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    :goto_0
    invoke-virtual {p2, p1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    add-int/lit8 v0, v0, -0x2

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-virtual {p2, v1}, Lcom/ninja/engine/lK;->OooOO0O(Ljava/lang/String;)Lcom/ninja/engine/lK;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    const/16 v1, 0x3a

    .line 53
    .line 54
    invoke-virtual {p2, v1}, Lcom/ninja/engine/lK;->OooOO0(C)Lcom/ninja/engine/lK;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    goto :goto_0

    .line 63
    :goto_1
    return-void
.end method

.method public OooO0oo()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "yyyy-MM-dd\'T\'HH:mm:ss.SSSZ"

    .line 2
    .line 3
    return-object v0
.end method
