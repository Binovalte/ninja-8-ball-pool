.class public final Lcom/ninja/engine/Oooo0o0$OooO0OO;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0OO"
.end annotation


# static fields
.field public static final OooO0OO:Lcom/ninja/engine/Oooo0o0$OooO0OO;

.field public static final OooO0Oo:Lcom/ninja/engine/Oooo0o0$OooO0OO;


# instance fields
.field public final OooO00o:Z

.field public final OooO0O0:Ljava/lang/Throwable;
    .annotation build Lcom/ninja/engine/Ka;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/ninja/engine/Oooo0o0;->OooOo0O:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sput-object v1, Lcom/ninja/engine/Oooo0o0$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Oooo0o0$OooO0OO;

    .line 7
    .line 8
    sput-object v1, Lcom/ninja/engine/Oooo0o0$OooO0OO;->OooO0OO:Lcom/ninja/engine/Oooo0o0$OooO0OO;

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    new-instance v0, Lcom/ninja/engine/Oooo0o0$OooO0OO;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-direct {v0, v2, v1}, Lcom/ninja/engine/Oooo0o0$OooO0OO;-><init>(ZLjava/lang/Throwable;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lcom/ninja/engine/Oooo0o0$OooO0OO;->OooO0Oo:Lcom/ninja/engine/Oooo0o0$OooO0OO;

    .line 18
    .line 19
    new-instance v0, Lcom/ninja/engine/Oooo0o0$OooO0OO;

    .line 20
    .line 21
    const/4 v2, 0x1

    .line 22
    invoke-direct {v0, v2, v1}, Lcom/ninja/engine/Oooo0o0$OooO0OO;-><init>(ZLjava/lang/Throwable;)V

    .line 23
    .line 24
    .line 25
    sput-object v0, Lcom/ninja/engine/Oooo0o0$OooO0OO;->OooO0OO:Lcom/ninja/engine/Oooo0o0$OooO0OO;

    .line 26
    .line 27
    :goto_0
    return-void
.end method

.method public constructor <init>(ZLjava/lang/Throwable;)V
    .locals 0
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lcom/ninja/engine/Ka;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/ninja/engine/Oooo0o0$OooO0OO;->OooO00o:Z

    .line 5
    .line 6
    iput-object p2, p0, Lcom/ninja/engine/Oooo0o0$OooO0OO;->OooO0O0:Ljava/lang/Throwable;

    .line 7
    .line 8
    return-void
.end method
