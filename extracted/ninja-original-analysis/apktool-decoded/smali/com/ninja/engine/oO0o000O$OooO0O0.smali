.class public final synthetic Lcom/ninja/engine/oO0o000O$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/xb;
.implements Lcom/ninja/engine/oo0OOo0o;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/oO0o000O;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic OooO00o:Lcom/ninja/engine/oo0OO00;


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oo0OO00;)V
    .locals 1

    .line 1
    const-string v0, "function"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lcom/ninja/engine/ooooo0;->OooOOOo(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lcom/ninja/engine/oO0o000O$OooO0O0;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final OooO00o()Lcom/ninja/engine/oo0OO;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/ninja/engine/oo0OO<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000O$OooO0O0;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic OooO0O0(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oO0o000O$OooO0O0;->OooO00o:Lcom/ninja/engine/oo0OO00;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lcom/ninja/engine/oo0OO00;->OooOoO(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/ninja/engine/Ja;
        .end annotation
    .end param

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/xb;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    instance-of v0, p1, Lcom/ninja/engine/oo0OOo0o;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000O$OooO0O0;->OooO00o()Lcom/ninja/engine/oo0OO;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    check-cast p1, Lcom/ninja/engine/oo0OOo0o;

    .line 15
    .line 16
    invoke-interface {p1}, Lcom/ninja/engine/oo0OOo0o;->OooO00o()Lcom/ninja/engine/oo0OO;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-static {v0, p1}, Lcom/ninja/engine/ooooo0;->OooO0oO(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/oO0o000O$OooO0O0;->OooO00o()Lcom/ninja/engine/oo0OO;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
.end method
