.class public final Lcom/ninja/engine/Db;
.super Lcom/ninja/engine/oOOoOoO0;
.source "SourceFile"


# instance fields
.field public final OooOOoo:Lcom/ninja/engine/oOOoOoO0;

.field public final OooOo00:F


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOoOoO0;F)V
    .locals 0
    .param p1    # Lcom/ninja/engine/oOOoOoO0;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oOOoOoO0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Db;->OooOOoo:Lcom/ninja/engine/oOOoOoO0;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/Db;->OooOo00:F

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public OooO0OO()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Db;->OooOOoo:Lcom/ninja/engine/oOOoOoO0;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/ninja/engine/oOOoOoO0;->OooO0OO()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0Oo(FFFLcom/ninja/engine/Tq;)V
    .locals 2
    .param p4    # Lcom/ninja/engine/Tq;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/Db;->OooOOoo:Lcom/ninja/engine/oOOoOoO0;

    .line 2
    .line 3
    iget v1, p0, Lcom/ninja/engine/Db;->OooOo00:F

    .line 4
    .line 5
    sub-float/2addr p2, v1

    .line 6
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/ninja/engine/oOOoOoO0;->OooO0Oo(FFFLcom/ninja/engine/Tq;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method
