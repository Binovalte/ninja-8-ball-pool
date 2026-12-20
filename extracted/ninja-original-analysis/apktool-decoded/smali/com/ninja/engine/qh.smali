.class public final synthetic Lcom/ninja/engine/qh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/th;


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/th;

.field public final synthetic OooO0O0:Lcom/ninja/engine/th;


# direct methods
.method public synthetic constructor <init>(Lcom/ninja/engine/th;Lcom/ninja/engine/th;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/qh;->OooO00o:Lcom/ninja/engine/th;

    iput-object p2, p0, Lcom/ninja/engine/qh;->OooO0O0:Lcom/ninja/engine/th;

    return-void
.end method


# virtual methods
.method public synthetic OooO00o(Lcom/ninja/engine/th;)Lcom/ninja/engine/th;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/sh;->OooO0OO(Lcom/ninja/engine/th;Lcom/ninja/engine/th;)Lcom/ninja/engine/th;

    move-result-object p1

    return-object p1
.end method

.method public synthetic OooO0O0(Lcom/ninja/engine/th;)Lcom/ninja/engine/th;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/sh;->OooO00o(Lcom/ninja/engine/th;Lcom/ninja/engine/th;)Lcom/ninja/engine/th;

    move-result-object p1

    return-object p1
.end method

.method public synthetic negate()Lcom/ninja/engine/th;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/sh;->OooO0O0(Lcom/ninja/engine/th;)Lcom/ninja/engine/th;

    move-result-object v0

    return-object v0
.end method

.method public final test(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/qh;->OooO00o:Lcom/ninja/engine/th;

    iget-object v1, p0, Lcom/ninja/engine/qh;->OooO0O0:Lcom/ninja/engine/th;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/sh;->OooO0Oo(Lcom/ninja/engine/th;Lcom/ninja/engine/th;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
