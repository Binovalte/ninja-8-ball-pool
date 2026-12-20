.class public abstract Lcom/ninja/engine/OooOoO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Dz$OooO0OO;


# annotations
.annotation runtime Lcom/ninja/engine/oOO0O0o;
    message = "Using AbstractDoubleTimeSource is no longer recommended, use AbstractLongTimeSource instead."
.end annotation

.annotation build Lcom/ninja/engine/oOoOoO0;
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/OooOoO$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/oOOo0O0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ninja/engine/oOOo0O0O;)V
    .locals 1
    .param p1    # Lcom/ninja/engine/oOOo0O0O;
        .annotation build Lcom/ninja/engine/ka;
        .end annotation
    .end param

    .line 1
    const-string v0, "unit"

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
    iput-object p1, p0, Lcom/ninja/engine/OooOoO;->OooO0O0:Lcom/ninja/engine/oOOo0O0O;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oO0Ooo0o;
    .locals 8
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v7, Lcom/ninja/engine/OooOoO$OooO00o;

    invoke-virtual {p0}, Lcom/ninja/engine/OooOoO;->OooO0OO()D

    move-result-wide v1

    sget-object v0, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    invoke-virtual {v0}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OoooOOO()J

    move-result-wide v4

    const/4 v6, 0x0

    move-object v0, v7

    move-object v3, p0

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/OooOoO$OooO00o;-><init>(DLcom/ninja/engine/OooOoO;JLcom/ninja/engine/oOO000oo;)V

    return-object v7
.end method

.method public bridge synthetic OooO00o()Lcom/ninja/engine/yz;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/OooOoO;->OooO00o()Lcom/ninja/engine/oO0Ooo0o;

    move-result-object v0

    return-object v0
.end method

.method public final OooO0O0()Lcom/ninja/engine/oOOo0O0O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOoO;->OooO0O0:Lcom/ninja/engine/oOOo0O0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract OooO0OO()D
.end method
