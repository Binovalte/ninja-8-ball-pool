.class public final Lcom/ninja/engine/OOO0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final OooO00o:I = 0x0

.field public static final OooO0O0:I = 0x1

.field public static final OooO0OO:I = 0x2

.field public static final OooO0Oo:Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0o0:Ljava/lang/Object;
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
    const-string v1, "CONDITION_FALSE"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lcom/ninja/engine/OOO0;->OooO0Oo:Ljava/lang/Object;

    .line 9
    .line 10
    new-instance v0, Lcom/ninja/engine/dx;

    .line 11
    .line 12
    const-string v1, "LIST_EMPTY"

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lcom/ninja/engine/dx;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/OOO0;->OooO0o0:Ljava/lang/Object;

    .line 18
    .line 19
    return-void
.end method

.method public static final OooO00o()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OOO0;->OooO0Oo:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooO0O0()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic OooO0OO()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooO0Oo()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    sget-object v0, Lcom/ninja/engine/OOO0;->OooO0o0:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic OooO0o()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic OooO0o0()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static synthetic OooO0oO()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooO0oo(Ljava/lang/Object;)Lcom/ninja/engine/OoO00;
    .locals 1
    .param p0    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    instance-of v0, p0, Lcom/ninja/engine/Al;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p0

    .line 6
    check-cast v0, Lcom/ninja/engine/Al;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    iget-object v0, v0, Lcom/ninja/engine/Al;->OooO00o:Lcom/ninja/engine/OoO00;

    .line 13
    .line 14
    if-nez v0, :cond_2

    .line 15
    .line 16
    :cond_1
    move-object v0, p0

    .line 17
    check-cast v0, Lcom/ninja/engine/OoO00;

    .line 18
    .line 19
    :cond_2
    return-object v0
.end method
