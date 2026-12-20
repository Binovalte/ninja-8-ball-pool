.class public Lcom/ninja/engine/fb;
.super Landroid/app/Activity;
.source "SourceFile"


# static fields
.field public static OooOOoo:Z = false


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/ic;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ninja/engine/fb;->OooO0O0(Lcom/ninja/engine/ic;)V

    return-void
.end method

.method public static synthetic OooO0O0(Lcom/ninja/engine/ic;)V
    .locals 1

    .line 1
    iget p0, p0, Lcom/ninja/engine/ic;->OooO00o:I

    .line 2
    .line 3
    const/16 v0, 0x3e7

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    sput-boolean p0, Lcom/ninja/engine/fb;->OooOOoo:Z

    .line 11
    .line 12
    return-void
.end method

.method public static OooO0OO([Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public static OooO0Oo()Z
    .locals 4

    .line 1
    new-instance v0, Lcom/ninja/engine/rQ;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lcom/ninja/engine/rQ$OooO00o;->OooOOoo:Lcom/ninja/engine/rQ$OooO00o;

    .line 5
    .line 6
    const-string v3, "https://xylabs.me/xapi/xapims"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/ninja/engine/rQ;-><init>(Ljava/lang/String;Lcom/ninja/engine/XP;Lcom/ninja/engine/rQ$OooO00o;)V

    .line 9
    .line 10
    .line 11
    new-instance v1, Lcom/ninja/engine/Ta;

    .line 12
    .line 13
    new-instance v2, Lcom/ninja/engine/eb;

    .line 14
    .line 15
    invoke-direct {v2}, Lcom/ninja/engine/eb;-><init>()V

    .line 16
    .line 17
    .line 18
    invoke-direct {v1, v0, v2}, Lcom/ninja/engine/Ta;-><init>(Lcom/ninja/engine/rQ;Lcom/ninja/engine/iQ;)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    new-array v0, v0, [Lcom/ninja/engine/rQ;

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    .line 25
    .line 26
    .line 27
    sget-boolean v0, Lcom/ninja/engine/fb;->OooOOoo:Z

    .line 28
    .line 29
    return v0
.end method
