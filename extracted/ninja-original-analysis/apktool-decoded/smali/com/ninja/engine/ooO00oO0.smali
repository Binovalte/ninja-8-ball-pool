.class public Lcom/ninja/engine/ooO00oO0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/ooO00oO0$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO00o:[I
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOOoo;
    .end annotation
.end field

.field public final OooO0O0:Lcom/ninja/engine/ooO00o0o;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field

.field public final OooO0OO:I
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/ooO00oO0$OooO0O0;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/ninja/engine/ooO00oO0$OooO0O0;->OooO00o(Lcom/ninja/engine/ooO00oO0$OooO0O0;)[I

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ooO00oO0;->OooO00o:[I

    invoke-static {p1}, Lcom/ninja/engine/ooO00oO0$OooO0O0;->OooO0O0(Lcom/ninja/engine/ooO00oO0$OooO0O0;)Lcom/ninja/engine/ooO00o0o;

    move-result-object v0

    iput-object v0, p0, Lcom/ninja/engine/ooO00oO0;->OooO0O0:Lcom/ninja/engine/ooO00o0o;

    invoke-static {p1}, Lcom/ninja/engine/ooO00oO0$OooO0O0;->OooO0OO(Lcom/ninja/engine/ooO00oO0$OooO0O0;)I

    move-result p1

    iput p1, p0, Lcom/ninja/engine/ooO00oO0;->OooO0OO:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ninja/engine/ooO00oO0$OooO0O0;Lcom/ninja/engine/ooO00oO0$OooO00o;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/ooO00oO0;-><init>(Lcom/ninja/engine/ooO00oO0$OooO0O0;)V

    return-void
.end method

.method public static OooO00o()Lcom/ninja/engine/ooO00oO0;
    .locals 2
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/ooO00oO0$OooO0O0;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/ooO00oO0$OooO0O0;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/ninja/engine/ooO00o0o;->OooO0OO()Lcom/ninja/engine/ooO00o0o;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Lcom/ninja/engine/ooO00oO0$OooO0O0;->OooO0o(Lcom/ninja/engine/ooO00o0o;)Lcom/ninja/engine/ooO00oO0$OooO0O0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/ooO00oO0$OooO0O0;->OooO0Oo()Lcom/ninja/engine/ooO00oO0;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method


# virtual methods
.method public OooO0O0()I
    .locals 1
    .annotation build Lcom/ninja/engine/o0O00Ooo;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/ooO00oO0;->OooO0OO:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0OO()Lcom/ninja/engine/ooO00o0o;
    .locals 1
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00oO0;->OooO0O0:Lcom/ninja/engine/ooO00o0o;

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0Oo()[I
    .locals 1
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .annotation build Lcom/ninja/engine/ooOOOOoo;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00oO0;->OooO00o:[I

    .line 2
    .line 3
    return-object v0
.end method

.method public OooO0o0(I)I
    .locals 1
    .param p1    # I
        .annotation build Lcom/ninja/engine/ww;
        .end annotation
    .end param
    .annotation build Lcom/ninja/engine/ww;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooO00oO0;->OooO0O0:Lcom/ninja/engine/ooO00o0o;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/ninja/engine/ooO00o0o;->OooO0o0()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/ninja/engine/ooO00oO0;->OooO0O0:Lcom/ninja/engine/ooO00o0o;

    .line 12
    .line 13
    invoke-virtual {p1}, Lcom/ninja/engine/ooO00o0o;->OooO0o0()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    :cond_0
    return p1
.end method
