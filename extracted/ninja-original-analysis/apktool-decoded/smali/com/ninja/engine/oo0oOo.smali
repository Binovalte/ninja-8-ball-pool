.class public Lcom/ninja/engine/oo0oOo;
.super Lcom/ninja/engine/oo0oO;
.source "SourceFile"


# annotations
.annotation build Lcom/ninja/engine/Um;
    value = {
        .enum Lcom/ninja/engine/Um$OooO00o;->OooOOoo:Lcom/ninja/engine/Um$OooO00o;
    }
.end annotation

.annotation build Lcom/ninja/engine/am;
    value = 0x18
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/oo0oOo$OooO00o;,
        Lcom/ninja/engine/oo0oOo$OooO0O0;
    }
.end annotation


# instance fields
.field public final OooO:Landroid/location/GnssStatus;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/oo0oO;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/oo0oOO;->OooO00o(Ljava/lang/Object;)Landroid/location/GnssStatus;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    invoke-static {p1}, Lcom/ninja/engine/ih;->OooOO0o(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Lcom/ninja/engine/oo0oOO;->OooO00o(Ljava/lang/Object;)Landroid/location/GnssStatus;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public OooO(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOo0;->OooO00o(Landroid/location/GnssStatus;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO00o(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOOo;->OooO00o(Landroid/location/GnssStatus;I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0O0(I)F
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo$OooO0O0;->OooO00o(Landroid/location/GnssStatus;I)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public OooO0OO(I)F
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo$OooO00o;->OooO00o(Landroid/location/GnssStatus;I)F

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 15
    .line 16
    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 17
    .line 18
    .line 19
    throw p1
.end method

.method public OooO0Oo(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOO0O;->OooO00o(Landroid/location/GnssStatus;I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0o(I)F
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo0;->OooO00o(Landroid/location/GnssStatus;I)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0o0(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo00;->OooO00o(Landroid/location/GnssStatus;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooO0oO()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOOO0;->OooO00o(Landroid/location/GnssStatus;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public OooO0oo(I)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOO0o;->OooO00o(Landroid/location/GnssStatus;I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOO0(I)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo$OooO0O0;->OooO0O0(Landroid/location/GnssStatus;I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public OooOO0O(I)Z
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 8
    .line 9
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo$OooO00o;->OooO0O0(Landroid/location/GnssStatus;I)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
.end method

.method public OooOO0o(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOOO;->OooO00o(Landroid/location/GnssStatus;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public OooOOO0(I)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo0o;->OooO00o(Landroid/location/GnssStatus;I)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Lcom/ninja/engine/oo0oOo;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, Lcom/ninja/engine/oo0oOo;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 14
    .line 15
    iget-object p1, p1, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 16
    .line 17
    invoke-static {v0, p1}, Lcom/ninja/engine/oo0oOo0O;->OooO00o(Landroid/location/GnssStatus;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ninja/engine/oo0oOo;->OooO:Landroid/location/GnssStatus;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/oo0oOO00;->OooO00o(Landroid/location/GnssStatus;)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method
