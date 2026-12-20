.class public Lcom/ninja/engine/o0O0O0O;
.super Lcom/ninja/engine/xB;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/xB;-><init>()V

    invoke-virtual {p0}, Lcom/ninja/engine/o0O0O0O;->o000OoO()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0
    .param p1    # Landroid/content/Context;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param
    .param p2    # Landroid/util/AttributeSet;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 2
    invoke-direct {p0, p1, p2}, Lcom/ninja/engine/xB;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    invoke-virtual {p0}, Lcom/ninja/engine/o0O0O0O;->o000OoO()V

    return-void
.end method


# virtual methods
.method public final o000OoO()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/ninja/engine/xB;->o0000ooO(I)Lcom/ninja/engine/xB;

    .line 3
    .line 4
    .line 5
    new-instance v1, Lcom/ninja/engine/oOoo00O0;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    invoke-direct {v1, v2}, Lcom/ninja/engine/oOoo00O0;-><init>(I)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v1}, Lcom/ninja/engine/xB;->o0000OO(Lcom/ninja/engine/VA;)Lcom/ninja/engine/xB;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/ninja/engine/o0o0OOoO;

    .line 16
    .line 17
    invoke-direct {v2}, Lcom/ninja/engine/o0o0OOoO;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, v2}, Lcom/ninja/engine/xB;->o0000OO(Lcom/ninja/engine/VA;)Lcom/ninja/engine/xB;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    new-instance v2, Lcom/ninja/engine/oOoo00O0;

    .line 25
    .line 26
    invoke-direct {v2, v0}, Lcom/ninja/engine/oOoo00O0;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v2}, Lcom/ninja/engine/xB;->o0000OO(Lcom/ninja/engine/VA;)Lcom/ninja/engine/xB;

    .line 30
    .line 31
    .line 32
    return-void
.end method
