.class public Lcom/ninja/engine/Ih;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;


# instance fields
.field public final OooO00o:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/ninja/engine/Ih;->OooO00o:I

    .line 5
    .line 6
    return-void
.end method

.method public static synthetic OooO00o(Lcom/ninja/engine/Ih;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/ninja/engine/Ih;->OooO00o:I

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 1

    .line 1
    new-instance v0, Lcom/ninja/engine/Ih$OooO00o;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/ninja/engine/Ih$OooO00o;-><init>(Lcom/ninja/engine/Ih;Ljava/lang/Runnable;)V

    .line 4
    .line 5
    .line 6
    new-instance p1, Ljava/lang/Thread;

    .line 7
    .line 8
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    return-object p1
.end method
