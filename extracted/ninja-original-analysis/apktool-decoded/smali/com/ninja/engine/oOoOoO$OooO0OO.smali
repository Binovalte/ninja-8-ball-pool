.class public Lcom/ninja/engine/oOoOoO$OooO0OO;
.super Lcom/ninja/engine/o0000o0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oOoOoO;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "OooO0OO"
.end annotation


# instance fields
.field public final synthetic OooO0OO:Lcom/ninja/engine/oOoOoO;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOoOoO;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/ninja/engine/oOoOoO$OooO0OO;->OooO0OO:Lcom/ninja/engine/oOoOoO;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/ninja/engine/o0000o0;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0O0(I)Lcom/ninja/engine/o0000OOO;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOoO$OooO0OO;->OooO0OO:Lcom/ninja/engine/oOoOoO;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/ninja/engine/oOoOoO;->Oooo0o0(I)Lcom/ninja/engine/o0000OOO;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-static {p1}, Lcom/ninja/engine/o0000OOO;->o0000O00(Lcom/ninja/engine/o0000OOO;)Lcom/ninja/engine/o0000OOO;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public OooO0Oo(I)Lcom/ninja/engine/o0000OOO;
    .locals 1

    .line 1
    const/4 v0, 0x2

    .line 2
    if-ne p1, v0, :cond_0

    .line 3
    .line 4
    iget-object p1, p0, Lcom/ninja/engine/oOoOoO$OooO0OO;->OooO0OO:Lcom/ninja/engine/oOoOoO;

    .line 5
    .line 6
    iget p1, p1, Lcom/ninja/engine/oOoOoO;->OooOO0O:I

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/ninja/engine/oOoOoO$OooO0OO;->OooO0OO:Lcom/ninja/engine/oOoOoO;

    .line 10
    .line 11
    iget p1, p1, Lcom/ninja/engine/oOoOoO;->OooOO0o:I

    .line 12
    .line 13
    :goto_0
    const/high16 v0, -0x80000000

    .line 14
    .line 15
    if-ne p1, v0, :cond_1

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    return-object p1

    .line 19
    :cond_1
    invoke-virtual {p0, p1}, Lcom/ninja/engine/oOoOoO$OooO0OO;->OooO0O0(I)Lcom/ninja/engine/o0000OOO;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public OooO0o(IILandroid/os/Bundle;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oOoOoO$OooO0OO;->OooO0OO:Lcom/ninja/engine/oOoOoO;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, Lcom/ninja/engine/oOoOoO;->OoooO(IILandroid/os/Bundle;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
