.class public abstract Lcom/ninja/engine/OooOooO;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Dz$OooO0OO;


# annotations
.annotation build Lcom/ninja/engine/fI;
    markerClass = {
        Lcom/ninja/engine/oOoOoO0;
    }
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.9"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/OooOooO$OooO00o;
    }
.end annotation


# instance fields
.field public final OooO0O0:Lcom/ninja/engine/oOOo0O0O;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public final OooO0OO:Lcom/ninja/engine/O00O0O0;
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
    iput-object p1, p0, Lcom/ninja/engine/OooOooO;->OooO0O0:Lcom/ninja/engine/oOOo0O0O;

    .line 10
    .line 11
    new-instance p1, Lcom/ninja/engine/OooOooO$OooO0O0;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lcom/ninja/engine/OooOooO$OooO0O0;-><init>(Lcom/ninja/engine/OooOooO;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Lcom/ninja/engine/O00OO00;->OooO00o(Lcom/ninja/engine/oo0OO00o;)Lcom/ninja/engine/O00O0O0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/ninja/engine/OooOooO;->OooO0OO:Lcom/ninja/engine/O00O0O0;

    .line 21
    .line 22
    return-void
.end method

.method public static final synthetic OooO0O0(Lcom/ninja/engine/OooOooO;)J
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OooOooO;->OooO0OO()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method


# virtual methods
.method public OooO00o()Lcom/ninja/engine/oO0Ooo0o;
    .locals 8
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    new-instance v7, Lcom/ninja/engine/OooOooO$OooO00o;

    invoke-virtual {p0}, Lcom/ninja/engine/OooOooO;->OooO0OO()J

    move-result-wide v1

    sget-object v0, Lcom/ninja/engine/oOOo00o0;->OooOo00:Lcom/ninja/engine/oOOo00o0$OooO00o;

    invoke-virtual {v0}, Lcom/ninja/engine/oOOo00o0$OooO00o;->OoooOOO()J

    move-result-wide v4

    const/4 v6, 0x0

    move-object v0, v7

    move-object v3, p0

    invoke-direct/range {v0 .. v6}, Lcom/ninja/engine/OooOooO$OooO00o;-><init>(JLcom/ninja/engine/OooOooO;JLcom/ninja/engine/oOO000oo;)V

    return-object v7
.end method

.method public bridge synthetic OooO00o()Lcom/ninja/engine/yz;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/OooOooO;->OooO00o()Lcom/ninja/engine/oO0Ooo0o;

    move-result-object v0

    return-object v0
.end method

.method public final OooO0OO()J
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/OooOooO;->OooO0o()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0}, Lcom/ninja/engine/OooOooO;->OooO0o0()J

    .line 6
    .line 7
    .line 8
    move-result-wide v2

    .line 9
    sub-long/2addr v0, v2

    .line 10
    return-wide v0
.end method

.method public final OooO0Oo()Lcom/ninja/engine/oOOo0O0O;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooO;->OooO0O0:Lcom/ninja/engine/oOOo0O0O;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract OooO0o()J
.end method

.method public final OooO0o0()J
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/OooOooO;->OooO0OO:Lcom/ninja/engine/O00O0O0;

    .line 2
    .line 3
    invoke-interface {v0}, Lcom/ninja/engine/O00O0O0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 10
    .line 11
    .line 12
    move-result-wide v0

    .line 13
    return-wide v0
.end method
