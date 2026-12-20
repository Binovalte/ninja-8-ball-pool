.class public Lcom/ninja/engine/oo0oooo0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oOoo000;
.implements Lcom/ninja/engine/il;


# instance fields
.field public final OooO00o:Lcom/ninja/engine/dv;

.field public OooO0O0:I

.field public OooO0OO:Lcom/ninja/engine/oo0oooOO;

.field public OooO0Oo:I

.field public OooO0o:F

.field public OooO0o0:I

.field public OooO0oO:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/dv;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0Oo:I

    .line 6
    .line 7
    iput v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o0:I

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o:F

    .line 11
    .line 12
    iput-object p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO00o:Lcom/ninja/engine/dv;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public OooO(Ljava/lang/Object;)Lcom/ninja/engine/oo0oooo0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO00o:Lcom/ninja/engine/dv;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/dv;->OooO0oO(Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0Oo:I

    .line 8
    .line 9
    const/4 p1, -0x1

    .line 10
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o0:I

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o:F

    .line 14
    .line 15
    return-object p0
.end method

.method public OooO00o()Lcom/ninja/engine/oO00oOO0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/oo0oooOO;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/oo0oooOO;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 11
    .line 12
    :cond_0
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 13
    .line 14
    return-object v0
.end method

.method public OooO0O0(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0oO:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public OooO0OO()Lcom/ninja/engine/oOoo000;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public OooO0Oo(Lcom/ninja/engine/oO00oOO0;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/oo0oooOO;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lcom/ninja/engine/oo0oooOO;

    .line 6
    .line 7
    :goto_0
    iput-object p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 8
    .line 9
    goto :goto_1

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    goto :goto_0

    .line 12
    :goto_1
    return-void
.end method

.method public OooO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0O0:I

    .line 2
    .line 3
    return v0
.end method

.method public OooO0o0(Ljava/lang/Object;)Lcom/ninja/engine/oo0oooo0;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0Oo:I

    .line 3
    .line 4
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO00o:Lcom/ninja/engine/dv;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/ninja/engine/dv;->OooO0oO(Ljava/lang/Object;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o0:I

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o:F

    .line 14
    .line 15
    return-object p0
.end method

.method public OooO0oO(F)Lcom/ninja/engine/oo0oooo0;
    .locals 1

    .line 1
    const/4 v0, -0x1

    .line 2
    iput v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0Oo:I

    .line 3
    .line 4
    iput v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o0:I

    .line 5
    .line 6
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o:F

    .line 7
    .line 8
    return-object p0
.end method

.method public OooO0oo(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0O0:I

    .line 2
    .line 3
    return-void
.end method

.method public apply()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0O0:I

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oo0oooOO;->o00O00Oo(I)V

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0Oo:I

    .line 9
    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0oooOO;->o00O000o(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o0:I

    .line 20
    .line 21
    if-eq v0, v1, :cond_1

    .line 22
    .line 23
    iget-object v1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 24
    .line 25
    invoke-virtual {v1, v0}, Lcom/ninja/engine/oo0oooOO;->o00O00(I)V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0OO:Lcom/ninja/engine/oo0oooOO;

    .line 30
    .line 31
    iget v1, p0, Lcom/ninja/engine/oo0oooo0;->OooO0o:F

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Lcom/ninja/engine/oo0oooOO;->o00O00O(F)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method

.method public getKey()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oooo0;->OooO0oO:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method
