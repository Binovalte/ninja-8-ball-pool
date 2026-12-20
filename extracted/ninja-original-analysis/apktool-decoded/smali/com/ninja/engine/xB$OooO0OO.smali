.class public Lcom/ninja/engine/xB$OooO0OO;
.super Lcom/ninja/engine/qB;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/xB;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO0OO"
.end annotation


# instance fields
.field public OooO00o:Lcom/ninja/engine/xB;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/xB;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/qB;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/xB$OooO0OO;->OooO00o:Lcom/ninja/engine/xB;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0o0(Lcom/ninja/engine/VA;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/ninja/engine/xB$OooO0OO;->OooO00o:Lcom/ninja/engine/xB;

    .line 2
    .line 3
    iget-boolean v0, p1, Lcom/ninja/engine/xB;->o0OOO0o:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Lcom/ninja/engine/VA;->o0000oo()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/ninja/engine/xB$OooO0OO;->OooO00o:Lcom/ninja/engine/xB;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p1, Lcom/ninja/engine/xB;->o0OOO0o:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method

.method public OooOOo0(Lcom/ninja/engine/VA;)V
    .locals 2
    .param p1    # Lcom/ninja/engine/VA;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/xB$OooO0OO;->OooO00o:Lcom/ninja/engine/xB;

    .line 2
    .line 3
    iget v1, v0, Lcom/ninja/engine/xB;->o0ooOoO:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    iput v1, v0, Lcom/ninja/engine/xB;->o0ooOoO:I

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lcom/ninja/engine/xB;->o0OOO0o:Z

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/ninja/engine/VA;->OooOooo()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1, p0}, Lcom/ninja/engine/VA;->oo0o0Oo(Lcom/ninja/engine/VA$OooOO0;)Lcom/ninja/engine/VA;

    .line 18
    .line 19
    .line 20
    return-void
.end method
