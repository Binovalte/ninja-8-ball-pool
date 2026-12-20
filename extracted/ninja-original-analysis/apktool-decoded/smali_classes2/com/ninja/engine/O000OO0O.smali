.class public abstract Lcom/ninja/engine/O000OO0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/oo0OOo;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/ninja/engine/oo0OOo<",
        "TR;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# instance fields
.field public final OooOOoo:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/O000OO0O;->OooOOoo:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public OooO0o()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/O000OO0O;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/jl;->OooOo(Lcom/ninja/engine/O000OO0O;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "renderLambdaToString(...)"

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/ninja/engine/ooooo0;->OooOOOO(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
