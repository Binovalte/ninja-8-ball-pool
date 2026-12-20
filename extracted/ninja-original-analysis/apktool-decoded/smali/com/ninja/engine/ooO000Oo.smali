.class public Lcom/ninja/engine/ooO000Oo;
.super Lcom/ninja/engine/oo0oooO0;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo0oooO0;-><init>(Ljava/lang/String;)V

    new-instance p1, Lcom/ninja/engine/ooO0O0oO$OooO00o;

    sget-object v0, Lcom/ninja/engine/ooO0O0oO;->OooO0o:Ljava/util/Map;

    sget-object v1, Lcom/ninja/engine/ooO0O0oO$OooO0O0;->OooOo00:Lcom/ninja/engine/ooO0O0oO$OooO0O0;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {p1, v0}, Lcom/ninja/engine/ooO0O0oO$OooO00o;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0O0:Lcom/ninja/engine/ooO0O0oO$OooO00o;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Lcom/ninja/engine/oo0oooO0;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0OO:Ljava/lang/String;

    new-instance p1, Lcom/ninja/engine/ooO0O0oO$OooO00o;

    sget-object p2, Lcom/ninja/engine/ooO0O0oO;->OooO0o:Ljava/util/Map;

    sget-object v0, Lcom/ninja/engine/ooO0O0oO$OooO0O0;->OooOo00:Lcom/ninja/engine/ooO0O0oO$OooO0O0;

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-direct {p1, p2}, Lcom/ninja/engine/ooO0O0oO$OooO00o;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0O0:Lcom/ninja/engine/ooO0O0oO$OooO00o;

    invoke-virtual {p0}, Lcom/ninja/engine/ooO0O0oO;->OooO0O0()Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/ninja/engine/ooO0O0oO;->OooO0Oo:Ljava/util/Map;

    return-void
.end method
