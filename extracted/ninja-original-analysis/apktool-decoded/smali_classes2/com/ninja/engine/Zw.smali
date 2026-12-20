.class public abstract Lcom/ninja/engine/Zw;
.super Lcom/ninja/engine/oO0O0ooO;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOo;
.implements Lcom/ninja/engine/Xw;


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/ninja/engine/oO0O0ooO;",
        "Lcom/ninja/engine/oo0OOo<",
        "Ljava/lang/Object;",
        ">;",
        "Lcom/ninja/engine/Xw;"
    }
.end annotation


# instance fields
.field public final OooOo0O:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/ninja/engine/Zw;-><init>(ILcom/ninja/engine/oOo00OOO;)V

    return-void
.end method

.method public constructor <init>(ILcom/ninja/engine/oOo00OOO;)V
    .locals 0
    .param p2    # Lcom/ninja/engine/oOo00OOO;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lcom/ninja/engine/oOo00OOO<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p2}, Lcom/ninja/engine/oO0O0ooO;-><init>(Lcom/ninja/engine/oOo00OOO;)V

    iput p1, p0, Lcom/ninja/engine/Zw;->OooOo0O:I

    return-void
.end method


# virtual methods
.method public OooO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/Zw;->OooOo0O:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/o0O0oooo;->Oooo000()Lcom/ninja/engine/oOo00OOO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooOo0o(Lcom/ninja/engine/oo0OOo;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    const-string v1, "renderLambdaToString(...)"

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-super {p0}, Lcom/ninja/engine/o0O0oooo;->toString()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_0
    return-object v0
.end method
