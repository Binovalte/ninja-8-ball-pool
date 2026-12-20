.class public Lcom/ninja/engine/oo0OOooo;
.super Lcom/ninja/engine/oo0OOoo0;
.source "SourceFile"


# direct methods
.method public constructor <init>(ILcom/ninja/engine/oooo0o00;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    .line 1
    sget-object v2, Lcom/ninja/engine/o0o000O;->OooOoO0:Ljava/lang/Object;

    move-object v0, p2

    check-cast v0, Lcom/ninja/engine/o0oo0oo;

    invoke-interface {v0}, Lcom/ninja/engine/o0oo0oo;->OooOOOO()Ljava/lang/Class;

    move-result-object v3

    instance-of p2, p2, Lcom/ninja/engine/oooo0Oo0;

    xor-int/lit8 v6, p2, 0x1

    move-object v0, p0

    move v1, p1

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oo0OOoo0;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 7
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 2
    sget-object v2, Lcom/ninja/engine/o0o000O;->OooOoO0:Ljava/lang/Object;

    move-object v0, p0

    move v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move v6, p5

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/oo0OOoo0;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 0
    .annotation build Lcom/ninja/engine/qt;
        version = "1.4"
    .end annotation

    .line 3
    invoke-direct/range {p0 .. p6}, Lcom/ninja/engine/oo0OOoo0;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method
