.class public final synthetic Lcom/ninja/engine/ooOooO0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/th;


# instance fields
.field public final synthetic OooO00o:Ljava/lang/Class;

.field public final synthetic OooO0O0:Lcom/ninja/engine/th;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Class;Lcom/ninja/engine/th;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooOooO0;->OooO00o:Ljava/lang/Class;

    iput-object p2, p0, Lcom/ninja/engine/ooOooO0;->OooO0O0:Lcom/ninja/engine/th;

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
    iget-object v0, p0, Lcom/ninja/engine/ooOooO0;->OooO00o:Ljava/lang/Class;

    iget-object v1, p0, Lcom/ninja/engine/ooOooO0;->OooO0O0:Lcom/ninja/engine/th;

    invoke-static {v0, v1, p1}, Lcom/ninja/engine/ooOoo0o$OooO0Oo;->OooO0o0(Ljava/lang/Class;Lcom/ninja/engine/th;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
