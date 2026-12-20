.class public final Lcom/ninja/engine/gz;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final OooO00o:Lcom/ninja/engine/oO0OoO;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation build Lcom/ninja/engine/oooOoo0;
    .end annotation
.end field

.field public final OooO0O0:[Ljava/lang/Object;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0OO:[Lcom/ninja/engine/Vy;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lcom/ninja/engine/Vy<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public OooO0Oo:I


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oO0OoO;I)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/gz;->OooO00o:Lcom/ninja/engine/oO0OoO;

    .line 5
    .line 6
    new-array p1, p2, [Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p1, p0, Lcom/ninja/engine/gz;->OooO0O0:[Ljava/lang/Object;

    .line 9
    .line 10
    new-array p1, p2, [Lcom/ninja/engine/Vy;

    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/gz;->OooO0OO:[Lcom/ninja/engine/Vy;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final OooO00o(Lcom/ninja/engine/Vy;Ljava/lang/Object;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/Vy;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ninja/engine/Vy<",
            "*>;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gz;->OooO0O0:[Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/gz;->OooO0Oo:I

    .line 4
    .line 5
    aput-object p2, v0, v1

    .line 6
    .line 7
    iget-object p2, p0, Lcom/ninja/engine/gz;->OooO0OO:[Lcom/ninja/engine/Vy;

    .line 8
    .line 9
    add-int/lit8 v0, v1, 0x1

    .line 10
    .line 11
    iput v0, p0, Lcom/ninja/engine/gz;->OooO0Oo:I

    .line 12
    .line 13
    aput-object p1, p2, v1

    .line 14
    .line 15
    return-void
.end method

.method public final OooO0O0(Lcom/ninja/engine/oO0OoO;)V
    .locals 4
    .param p1    # Lcom/ninja/engine/oO0OoO;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/gz;->OooO0OO:[Lcom/ninja/engine/Vy;

    .line 2
    .line 3
    array-length v0, v0

    .line 4
    add-int/lit8 v0, v0, -0x1

    .line 5
    .line 6
    if-ltz v0, :cond_1

    .line 7
    .line 8
    :goto_0
    add-int/lit8 v1, v0, -0x1

    .line 9
    .line 10
    iget-object v2, p0, Lcom/ninja/engine/gz;->OooO0OO:[Lcom/ninja/engine/Vy;

    .line 11
    .line 12
    aget-object v2, v2, v0

    .line 13
    .line 14
    invoke-static {v2}, Lcom/ninja/engine/ooooo0;->OooOOO0(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    iget-object v3, p0, Lcom/ninja/engine/gz;->OooO0O0:[Ljava/lang/Object;

    .line 18
    .line 19
    aget-object v0, v3, v0

    .line 20
    .line 21
    invoke-interface {v2, p1, v0}, Lcom/ninja/engine/Vy;->o00000oo(Lcom/ninja/engine/oO0OoO;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    if-gez v1, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move v0, v1

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    :goto_1
    return-void
.end method
