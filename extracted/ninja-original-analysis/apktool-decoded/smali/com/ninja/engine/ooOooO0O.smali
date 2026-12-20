.class public final synthetic Lcom/ninja/engine/ooOooO0O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/th;


# instance fields
.field public final synthetic OooO00o:Landroid/content/ComponentName;


# direct methods
.method public synthetic constructor <init>(Landroid/content/ComponentName;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ninja/engine/ooOooO0O;->OooO00o:Landroid/content/ComponentName;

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
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/ooOooO0O;->OooO00o:Landroid/content/ComponentName;

    check-cast p1, Landroid/content/ComponentName;

    invoke-virtual {v0, p1}, Landroid/content/ComponentName;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method
