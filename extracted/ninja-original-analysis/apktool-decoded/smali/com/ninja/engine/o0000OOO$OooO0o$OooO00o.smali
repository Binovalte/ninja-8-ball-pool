.class public final Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/o0000OOO$OooO0o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO00o"
.end annotation


# instance fields
.field public OooO00o:I

.field public OooO0O0:I

.field public OooO0OO:Z

.field public OooO0Oo:I

.field public OooO0o:I

.field public OooO0o0:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO00o:I

    .line 6
    .line 7
    iput v0, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0O0:I

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0OO:Z

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0o0:I

    .line 13
    .line 14
    iput v0, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0o:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/o0000OOO$OooO0o;
    .locals 8
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x23

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget v2, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO00o:I

    .line 8
    .line 9
    iget v3, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0O0:I

    .line 10
    .line 11
    iget-boolean v4, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0OO:Z

    .line 12
    .line 13
    iget v5, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0Oo:I

    .line 14
    .line 15
    iget v6, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0o0:I

    .line 16
    .line 17
    iget v7, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0o:I

    .line 18
    .line 19
    invoke-static/range {v2 .. v7}, Lcom/ninja/engine/o0000OOO$OooO0o0;->OooO00o(IIZIII)Lcom/ninja/engine/o0000OOO$OooO0o;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    return-object v0

    .line 24
    :cond_0
    iget v0, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO00o:I

    .line 25
    .line 26
    iget v1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0O0:I

    .line 27
    .line 28
    iget-boolean v2, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0OO:Z

    .line 29
    .line 30
    iget v3, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0Oo:I

    .line 31
    .line 32
    invoke-static {v0, v1, v2, v3}, Lcom/ninja/engine/o0000OOO$OooO0o;->OooO0oo(IIZI)Lcom/ninja/engine/o0000OOO$OooO0o;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
.end method

.method public OooO0O0(I)Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0O0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0OO(Z)Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput-boolean p1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0OO:Z

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o(I)Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO00o:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0o0(I)Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0o0:I

    .line 2
    .line 3
    return-object p0
.end method

.method public OooO0oO(I)Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;
    .locals 0
    .annotation build Lcom/ninja/engine/da;
    .end annotation

    .line 1
    iput p1, p0, Lcom/ninja/engine/o0000OOO$OooO0o$OooO00o;->OooO0Oo:I

    .line 2
    .line 3
    return-object p0
.end method
