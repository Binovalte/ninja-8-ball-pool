.class public final Lcom/ninja/engine/wD;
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
        Lcom/ninja/engine/wD$OooO00o;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lcom/ninja/engine/wD;",
        ">;"
    }
.end annotation


# static fields
.field public static final OooOo:I = 0x40

.field public static final OooOo0:J = 0x0L

.field public static final OooOo00:Lcom/ninja/engine/wD$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo0O:J = -0x1L

.field public static final OooOo0o:I = 0x8


# instance fields
.field public final OooOOoo:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/wD$OooO00o;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/ninja/engine/wD$OooO00o;-><init>(Lcom/ninja/engine/oOO000oo;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/ninja/engine/wD;->OooOo00:Lcom/ninja/engine/wD$OooO00o;

    .line 8
    .line 9
    return-void
.end method

.method public synthetic constructor <init>(J)V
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
    iput-wide p1, p0, Lcom/ninja/engine/wD;->OooOOoo:J

    .line 5
    .line 6
    return-void
.end method

.method public static final OooO0OO(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    and-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final synthetic OooO0Oo(J)Lcom/ninja/engine/wD;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/wD;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/wD;-><init>(J)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final OooO0o0(JB)I
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public static OooO0oo(JJ)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/vE;->OooO0oO(JJ)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final OooOO0(JI)I
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    return p0
.end method

.method public static final OooOO0O(JS)I
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/P7;->OooO00o(JJ)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    return p0
.end method

.method public static OooOO0o(J)J
    .locals 0
    .annotation build Lcom/ninja/engine/oooO000o;
    .end annotation

    .annotation build Lcom/ninja/engine/ui;
    .end annotation

    .line 1
    return-wide p0
.end method

.method public static final OooOOO(JB)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final OooOOO0(J)J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const-wide/16 v0, -0x1

    .line 2
    .line 3
    add-long/2addr p0, v0

    .line 4
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 5
    .line 6
    .line 7
    move-result-wide p0

    .line 8
    return-wide p0
.end method

.method public static final OooOOOO(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/vE;->OooO0oo(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final OooOOOo(JI)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static OooOOo(JLjava/lang/Object;)Z
    .locals 4

    .line 1
    instance-of v0, p2, Lcom/ninja/engine/wD;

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
    check-cast p2, Lcom/ninja/engine/wD;

    .line 8
    .line 9
    invoke-virtual {p2}, Lcom/ninja/engine/wD;->ooOO()J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    cmp-long p2, p0, v2

    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    return v1

    .line 18
    :cond_1
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public static final OooOOo0(JS)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final OooOOoo(JJ)Z
    .locals 1

    .line 1
    cmp-long v0, p0, p2

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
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

.method public static final OooOo0(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final OooOo00(JB)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final OooOo0O(JI)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final OooOo0o(JS)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/dD;->OooO00o(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final OooOoO(J)J
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    const-wide/16 v0, 0x1

    .line 2
    .line 3
    add-long/2addr p0, v0

    .line 4
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 5
    .line 6
    .line 7
    move-result-wide p0

    .line 8
    return-wide p0
.end method

.method public static OooOoO0(J)I
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/oo00000;->OooO00o(J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final OooOoOO(J)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    not-long p0, p0

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final OooOoo(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    sub-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final OooOoo0(JB)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    sub-long/2addr p0, v0

    .line 10
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final OooOooO(JI)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    sub-long/2addr p0, v0

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public static final OooOooo(JS)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    sub-long/2addr p0, v0

    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static final Oooo(JJ)Lcom/ninja/engine/CD;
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
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/ID;->OoooOOo(JJ)Lcom/ninja/engine/CD;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final Oooo0(JS)S
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    long-to-int p1, p0

    .line 15
    int-to-short p0, p1

    .line 16
    invoke-static {p0}, Lcom/ninja/engine/MD;->OooOO0o(S)S

    .line 17
    .line 18
    .line 19
    move-result p0

    .line 20
    return p0
.end method

.method public static final Oooo000(JB)B
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    long-to-int p1, p0

    .line 14
    int-to-byte p0, p1

    .line 15
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0
.end method

.method public static final Oooo00O(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final Oooo00o(JI)I
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    long-to-int p1, p0

    .line 17
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0
.end method

.method public static final Oooo0O0(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    or-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final Oooo0OO(JB)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    add-long/2addr p0, v0

    .line 10
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final Oooo0o(JI)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    add-long/2addr p0, v0

    .line 13
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 14
    .line 15
    .line 16
    move-result-wide p0

    .line 17
    return-wide p0
.end method

.method public static final Oooo0o0(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    add-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final Oooo0oO(JS)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    add-long/2addr p0, v0

    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static final Oooo0oo(JJ)Lcom/ninja/engine/CD;
    .locals 7
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    new-instance v6, Lcom/ninja/engine/CD;

    .line 2
    .line 3
    const/4 v5, 0x0

    .line 4
    move-object v0, v6

    .line 5
    move-wide v1, p0

    .line 6
    move-wide v3, p2

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/ninja/engine/CD;-><init>(JJLcom/ninja/engine/oOO000oo;)V

    .line 8
    .line 9
    .line 10
    return-object v6
.end method

.method public static final OoooO(JS)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    return-wide p0
.end method

.method public static final OoooO0(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/ninja/engine/vE;->OooO(JJ)J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final OoooO00(JB)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 10
    .line 11
    .line 12
    move-result-wide p0

    .line 13
    return-wide p0
.end method

.method public static final OoooO0O(JI)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    invoke-static {p0, p1, v0, v1}, Lcom/ninja/engine/cD;->OooO00o(JJ)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final OoooOO0(JI)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    shl-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final OoooOOO(JB)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/16 v2, 0xff

    .line 3
    .line 4
    and-long/2addr v0, v2

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    mul-long p0, p0, v0

    .line 10
    .line 11
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 12
    .line 13
    .line 14
    move-result-wide p0

    .line 15
    return-wide p0
.end method

.method public static final OoooOOo(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    mul-long p0, p0, p2

    .line 2
    .line 3
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
.end method

.method public static final OoooOo0(JI)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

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
    mul-long p0, p0, v0

    .line 13
    .line 14
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 15
    .line 16
    .line 17
    move-result-wide p0

    .line 18
    return-wide p0
.end method

.method public static final OoooOoO(JS)J
    .locals 4
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    int-to-long v0, p2

    .line 2
    const-wide/32 v2, 0xffff

    .line 3
    .line 4
    .line 5
    and-long/2addr v0, v2

    .line 6
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    mul-long p0, p0, v0

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 13
    .line 14
    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final OoooOoo(J)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    long-to-int p1, p0

    .line 2
    int-to-byte p0, p1

    .line 3
    return p0
.end method

.method public static final Ooooo00(J)D
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/vE;->OooOO0(J)D

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final Ooooo0o(J)F
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/vE;->OooOO0(J)D

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    double-to-float p0, p0

    .line 6
    return p0
.end method

.method public static final OooooO0(J)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    long-to-int p1, p0

    .line 2
    return p1
.end method

.method public static final OooooOO(J)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    return-wide p0
.end method

.method public static final OooooOo(J)S
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    long-to-int p1, p0

    .line 2
    int-to-short p0, p1

    .line 3
    return p0
.end method

.method public static final Oooooo(J)B
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    long-to-int p1, p0

    .line 2
    int-to-byte p0, p1

    .line 3
    invoke-static {p0}, Lcom/ninja/engine/fD;->OooOO0o(B)B

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public static Oooooo0(J)Ljava/lang/String;
    .locals 0
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/ninja/engine/vE;->OooOO0O(J)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final OoooooO(J)I
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    long-to-int p1, p0

    .line 2
    invoke-static {p1}, Lcom/ninja/engine/pD;->OooOO0o(I)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static final Ooooooo(J)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    return-wide p0
.end method

.method public static final o000oOoO(JI)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    ushr-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final o00O0O(JJ)J
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    xor-long/2addr p0, p2

    .line 2
    invoke-static {p0, p1}, Lcom/ninja/engine/wD;->OooOO0o(J)J

    .line 3
    .line 4
    .line 5
    move-result-wide p0

    .line 6
    return-wide p0
.end method

.method public static final o0OoOo0(J)S
    .locals 0
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    long-to-int p1, p0

    .line 2
    int-to-short p0, p1

    .line 3
    invoke-static {p0}, Lcom/ninja/engine/MD;->OooOO0o(S)S

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method


# virtual methods
.method public final OooO0o(J)I
    .locals 2
    .annotation build Lcom/ninja/engine/ooOoO0;
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/wD;->ooOO()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1, p1, p2}, Lcom/ninja/engine/vE;->OooO0oO(JJ)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 4

    .line 1
    check-cast p1, Lcom/ninja/engine/wD;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/ninja/engine/wD;->ooOO()J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    invoke-virtual {p0}, Lcom/ninja/engine/wD;->ooOO()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    invoke-static {v2, v3, v0, v1}, Lcom/ninja/engine/vE;->OooO0oO(JJ)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/wD;->OooOOoo:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1}, Lcom/ninja/engine/wD;->OooOOo(JLjava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/wD;->OooOOoo:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->OooOoO0(J)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic ooOO()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/wD;->OooOOoo:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    iget-wide v0, p0, Lcom/ninja/engine/wD;->OooOOoo:J

    .line 2
    .line 3
    invoke-static {v0, v1}, Lcom/ninja/engine/wD;->Oooooo0(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
