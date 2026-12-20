.class public final Lcom/ninja/engine/pD;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation build Lcom/ninja/engine/fI;
    markerClass = {
        Lcom/ninja/engine/oOooooOO;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/oooOoo0O;
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.5"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/pD$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/pD;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x20

.field public static final OooOo0:I = 0x0

.field public static final OooOo00:Lcom/ninja/engine/pD$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo0O:I = -0x1

.field public static final OooOo0o:I = 0x4


# instance fields
.field public final OooOOoo:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/pD$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/pD$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/pD;->OooOo00:Lcom/ninja/engine/pD$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0
    .annotation build Lcom/ninja/engine/oooO000o;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/pD;->OooOOoo:I

    .line 5
    .line 6
    return-void
.end method

.method public static final OooO0OO(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final synthetic OooO0Oo(I)Lcom/ninja/engine/pD;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/pD;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/ninja/engine/pD;-><init>(I)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0o(IJ)I
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static final OooO0o0(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static OooOO0(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/vE;->OooO0OO(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final OooOO0O(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/eD;->OooO00o(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static OooOO0o(I)I
    .locals 0
    .annotation build Lcom/ninja/engine/oooO000o;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return p0
.end method

.method public static final OooOOO(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final OooOOO0(I)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    add-int/lit8 p0, p0, -0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final OooOOOO(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final OooOOOo(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/vE;->OooO0Oo(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static OooOOo(ILjava/lang/Object;)Z
    .locals 2

    .line 1
    instance-of v0, p1, Lcom/ninja/engine/pD;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/ninja/engine/pD;

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/ninja/engine/pD;->ooOO()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eq p0, p1, :cond_1

    .line 14
    .line 15
    return v1

    .line 16
    :cond_1
    const/4 p0, 0x1

    .line 17
    return p0
.end method

.method public static final OooOOo0(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final OooOOoo(II)Z
    .locals 0

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 p0, 0x0

    .line 6
    :goto_0
    return p0
.end method

.method public static synthetic OooOo()V
    .locals 0
    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-void
.end method

.method public static final OooOo0(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final OooOo00(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final OooOo0O(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final OooOo0o(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/aD;->OooO00o(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final OooOoO(I)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    add-int/lit8 p0, p0, 0x1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static OooOoO0(I)I
    .locals 0

    .line 1
    return p0
.end method

.method public static final OooOoOO(I)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    not-int p0, p0

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final OooOoo(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    sub-long/2addr v0, p1

    .line 13
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public static final OooOoo0(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sub-int/2addr p0, p1

    .line 8
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static final OooOooO(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    sub-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final OooOooo(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    sub-int/2addr p0, p1

    .line 10
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public static final Oooo(II)Lcom/ninja/engine/vD;
    .locals 0
    .annotation build Lcom/ninja/engine/fI;
        markerClass = {
            Lcom/ninja/engine/ooOOOooo;
        }
    .end annotation

    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .annotation build Lcom/ninja/engine/qt;
        version = "1.9"
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/ID;->o000oOoO(II)Lcom/ninja/engine/vD;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final Oooo0(IS)S
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    int-to-short p0, p0

    .line 14
    invoke-static {p0}, Lcom/ninja/engine/MD;->OooOO0o(S)S

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
.end method

.method public static final Oooo000(IB)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    int-to-byte p0, p0

    .line 12
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static final Oooo00O(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final Oooo00o(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final Oooo0O0(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    or-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final Oooo0OO(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    add-int/2addr p0, p1

    .line 8
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static final Oooo0o(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    add-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final Oooo0o0(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    add-long/2addr v0, p1

    .line 13
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public static final Oooo0oO(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    add-int/2addr p0, p1

    .line 10
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public static final Oooo0oo(II)Lcom/ninja/engine/vD;
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    new-instance v0, Lcom/ninja/engine/vD;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lcom/ninja/engine/vD;-><init>(IILcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    return-object v0
.end method

.method public static final OoooO(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final OoooO0(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final OoooO00(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-static {p0, p1}, Lcom/ninja/engine/bD;->OooO00o(II)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static final OoooO0O(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/vE;->OooO0o0(II)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final OoooOO0(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    shl-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final OoooOOO(IB)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-int/lit16 p1, p1, 0xff

    .line 2
    .line 3
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    mul-int p0, p0, p1

    .line 8
    .line 9
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static final OoooOOo(IJ)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    mul-long v0, v0, p1

    .line 13
    .line 14
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    return-wide p0
.end method

.method public static final OoooOo0(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    mul-int p0, p0, p1

    .line 2
    .line 3
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static final OoooOoO(IS)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const v0, 0xffff

    .line 2
    .line 3
    .line 4
    and-int/2addr p1, v0

    .line 5
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    mul-int p0, p0, p1

    .line 10
    .line 11
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    return p0
.end method

.method public static final OoooOoo(I)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-byte p0, p0

    .line 2
    return p0
.end method

.method public static final Ooooo00(I)D
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/vE;->OooO0o(I)D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public static final Ooooo0o(I)F
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/vE;->OooO0o(I)D

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    double-to-float p0, v0

    .line 6
    return p0
.end method

.method public static final OooooO0(I)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    return p0
.end method

.method public static final OooooOO(I)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    return-wide v0
.end method

.method public static final OooooOo(I)S
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-short p0, p0

    .line 2
    return p0
.end method

.method public static final Oooooo(I)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-byte p0, p0

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static Oooooo0(I)Ljava/lang/String;
    .locals 4
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static final OoooooO(I)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    return p0
.end method

.method public static final Ooooooo(I)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p0

    .line 2
    const-wide v2, 0xffffffffL

    .line 3
    .line 4
    .line 5
    .line 6
    .line 7
    and-long/2addr v0, v2

    .line 8
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    return-wide v0
.end method

.method public static final o000oOoO(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    ushr-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final o00O0O(II)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    xor-int/2addr p0, p1

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final o0OoOo0(I)S
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-short p0, p0

    .line 2
    invoke-static {p0}, Lcom/ninja/engine/MD;->OooOO0o(S)S

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method


# virtual methods
.method public final OooO0oo(I)I
    .locals 1
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/pD;->ooOO()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0, p1}, Lcom/ninja/engine/vE;->OooO0OO(II)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    .line 1
    check-cast p1, Lcom/ninja/engine/pD;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/pD;->ooOO()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/pD;->ooOO()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {v0, p1}, Lcom/ninja/engine/vE;->OooO0OO(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/pD;->OooOOoo:I

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/ninja/engine/pD;->OooOOo(ILjava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/pD;->OooOOoo:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/pD;->OooOoO0(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic ooOO()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/ninja/engine/pD;->OooOOoo:I

    .line 2
    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget v0, p0, Lcom/ninja/engine/pD;->OooOOoo:I

    .line 2
    .line 3
    invoke-static {v0}, Lcom/ninja/engine/pD;->Oooooo0(I)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
