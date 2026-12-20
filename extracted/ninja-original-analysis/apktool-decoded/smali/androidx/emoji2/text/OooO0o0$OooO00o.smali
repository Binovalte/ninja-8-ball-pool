.class public Landroidx/emoji2/text/OooO0o0$OooO00o;
.super Landroidx/emoji2/text/OooO0o0$OooO0Oo;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/OooO0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation


# instance fields
.field public final OooO00o:J

.field public OooO0O0:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    invoke-direct {p0}, Landroidx/emoji2/text/OooO0o0$OooO0Oo;-><init>()V

    iput-wide p1, p0, Landroidx/emoji2/text/OooO0o0$OooO00o;->OooO00o:J

    return-void
.end method


# virtual methods
.method public OooO00o()J
    .locals 6

    .line 1
    iget-wide v0, p0, Landroidx/emoji2/text/OooO0o0$OooO00o;->OooO0O0:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    if-nez v4, :cond_0

    iput-wide v0, p0, Landroidx/emoji2/text/OooO0o0$OooO00o;->OooO0O0:J

    return-wide v2

    :cond_0
    iget-wide v2, p0, Landroidx/emoji2/text/OooO0o0$OooO00o;->OooO0O0:J

    sub-long/2addr v0, v2

    iget-wide v2, p0, Landroidx/emoji2/text/OooO0o0$OooO00o;->OooO00o:J

    cmp-long v4, v0, v2

    if-lez v4, :cond_1

    const-wide/16 v0, -0x1

    return-wide v0

    :cond_1
    const-wide/16 v2, 0x3e8

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    iget-wide v4, p0, Landroidx/emoji2/text/OooO0o0$OooO00o;->OooO00o:J

    sub-long/2addr v4, v0

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    return-wide v0
.end method
