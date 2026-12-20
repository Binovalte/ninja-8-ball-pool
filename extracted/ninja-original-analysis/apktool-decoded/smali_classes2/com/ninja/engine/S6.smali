.class public final Lcom/ninja/engine/S6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ninja/engine/Dz$OooO0OO;


# annotations
.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/S6;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooO0OO:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/ninja/engine/S6;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/ninja/engine/S6;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/ninja/engine/S6;->OooO0O0:Lcom/ninja/engine/S6;

    .line 7
    .line 8
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    sput-wide v0, Lcom/ninja/engine/S6;->OooO0OO:J

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final OooO0o()J
    .locals 4

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-wide v2, Lcom/ninja/engine/S6;->OooO0OO:J

    .line 6
    .line 7
    sub-long/2addr v0, v2

    .line 8
    return-wide v0
.end method


# virtual methods
.method public bridge synthetic OooO00o()Lcom/ninja/engine/oO0Ooo0o;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/ninja/engine/S6;->OooO0o0()J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/ninja/engine/Dz$OooO0O0$OooO00o;->OooO0o(J)Lcom/ninja/engine/Dz$OooO0O0$OooO00o;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic OooO00o()Lcom/ninja/engine/yz;
    .locals 2

    .line 2
    invoke-virtual {p0}, Lcom/ninja/engine/S6;->OooO0o0()J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/ninja/engine/Dz$OooO0O0$OooO00o;->OooO0o(J)Lcom/ninja/engine/Dz$OooO0O0$OooO00o;

    move-result-object v0

    return-object v0
.end method

.method public final OooO0O0(JJ)J
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOo0O0O;->OooOo00:Lcom/ninja/engine/oOOo0O0O;

    .line 2
    .line 3
    invoke-static {p1, p2, v0, p3, p4}, Lcom/ninja/engine/oOOoO0o0;->OooO0Oo(JLcom/ninja/engine/oOOo0O0O;J)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    invoke-static {p1, p2}, Lcom/ninja/engine/Dz$OooO0O0$OooO00o;->OooOO0O(J)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method

.method public final OooO0OO(JJ)J
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/oOOo0O0O;->OooOo00:Lcom/ninja/engine/oOOo0O0O;

    .line 2
    .line 3
    invoke-static {p1, p2, p3, p4, v0}, Lcom/ninja/engine/oOOoO0o0;->OooO0oo(JJLcom/ninja/engine/oOOo0O0O;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p1

    .line 7
    return-wide p1
.end method

.method public final OooO0Oo(J)J
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/S6;->OooO0o()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    sget-object v2, Lcom/ninja/engine/oOOo0O0O;->OooOo00:Lcom/ninja/engine/oOOo0O0O;

    .line 6
    .line 7
    invoke-static {v0, v1, p1, p2, v2}, Lcom/ninja/engine/oOOoO0o0;->OooO0o(JJLcom/ninja/engine/oOOo0O0O;)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    return-wide p1
.end method

.method public OooO0o0()J
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/ninja/engine/S6;->OooO0o()J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/ninja/engine/Dz$OooO0O0$OooO00o;->OooOO0O(J)J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lcom/ninja/engine/ka;
    .end annotation

    .line 1
    const-string v0, "TimeSource(System.nanoTime())"

    .line 2
    .line 3
    return-object v0
.end method
