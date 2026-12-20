.class public final Lcom/ninja/engine/oooOOO0o;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO:Lcom/ninja/engine/oOOooOOo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO00o:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0O0:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public static final OooO0OO:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0Oo:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o:I = 0x0

.field public static final OooO0o0:I = -0x1

.field public static final OooO0oO:I = 0x1

.field public static final OooO0oo:Lcom/ninja/engine/dx;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOO0:Lcom/ninja/engine/oOOooOOo;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/dx;

    .line 2
    .line 3
    const-string v1, "COMPLETING_ALREADY"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooO00o:Lcom/ninja/engine/dx;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/dx;

    .line 11
    .line 12
    const-string v1, "COMPLETING_WAITING_CHILDREN"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0O0:Lcom/ninja/engine/dx;

    .line 18
    .line 19
    new-instance v0, Lcom/ninja/engine/dx;

    .line 20
    .line 21
    const-string v1, "COMPLETING_RETRY"

    .line 22
    .line 23
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0OO:Lcom/ninja/engine/dx;

    .line 27
    .line 28
    new-instance v0, Lcom/ninja/engine/dx;

    .line 29
    .line 30
    const-string v1, "TOO_LATE_TO_CANCEL"

    .line 31
    .line 32
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 36
    .line 37
    new-instance v0, Lcom/ninja/engine/dx;

    .line 38
    .line 39
    const-string v1, "SEALED"

    .line 40
    .line 41
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0oo:Lcom/ninja/engine/dx;

    .line 45
    .line 46
    new-instance v0, Lcom/ninja/engine/oOOooOOo;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOOooOOo;-><init>(Z)V

    .line 50
    .line 51
    .line 52
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooO:Lcom/ninja/engine/oOOooOOo;

    .line 53
    .line 54
    new-instance v0, Lcom/ninja/engine/oOOooOOo;

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    invoke-direct {v0, v1}, Lcom/ninja/engine/oOOooOOo;-><init>(Z)V

    .line 58
    .line 59
    .line 60
    sput-object v0, Lcom/ninja/engine/oooOOO0o;->OooOO0:Lcom/ninja/engine/oOOooOOo;

    .line 61
    .line 62
    return-void
.end method

.method public static synthetic OooO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final synthetic OooO00o()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooO00o:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0O0()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0OO:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0OO()Lcom/ninja/engine/oOOooOOo;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooOO0:Lcom/ninja/engine/oOOooOOo;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0Oo()Lcom/ninja/engine/oOOooOOo;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooO:Lcom/ninja/engine/oOOooOOo;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0o()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0Oo:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic OooO0o0()Lcom/ninja/engine/dx;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oooOOO0o;->OooO0oo:Lcom/ninja/engine/dx;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final OooO0oO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/ooOo000;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/ooOo00;

    .line 6
    .line 7
    check-cast p0, Lcom/ninja/engine/ooOo000;

    .line 8
    .line 9
    invoke-direct {v0, p0}, Lcom/ninja/engine/ooOo00;-><init>(Lcom/ninja/engine/ooOo000;)V

    .line 10
    .line 11
    .line 12
    move-object p0, v0

    .line 13
    :cond_0
    return-object p0
.end method

.method public static synthetic OooO0oo()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0O()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOO0o()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOOO()V
    .locals 0

    .line 1
    return-void
.end method

.method public static synthetic OooOOO0()V
    .locals 0

    .line 1
    return-void
.end method

.method public static final OooOOOO(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/Ja;
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/ooOo00;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/ninja/engine/ooOo00;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_2

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/ooOo00;->OooO00o:Lcom/ninja/engine/ooOo000;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object p0, v0

    .line 18
    :cond_2
    :goto_1
    return-object p0
.end method
