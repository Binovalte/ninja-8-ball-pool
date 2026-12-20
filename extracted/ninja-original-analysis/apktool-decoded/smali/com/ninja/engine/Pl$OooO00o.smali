.class public Lcom/ninja/engine/Pl$OooO00o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/ThreadFactory;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Pl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "OooO00o"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/Pl$OooO00o$OooO00o;
    }
.end annotation


# instance fields
.field public OooO00o:Ljava/lang/String;

.field public OooO0O0:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lcom/ninja/engine/da;
        .end annotation
    .end param

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/ninja/engine/Pl$OooO00o;->OooO00o:Ljava/lang/String;

    .line 5
    .line 6
    iput p2, p0, Lcom/ninja/engine/Pl$OooO00o;->OooO0O0:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public newThread(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/Pl$OooO00o$OooO00o;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/ninja/engine/Pl$OooO00o;->OooO00o:Ljava/lang/String;

    .line 4
    .line 5
    iget v2, p0, Lcom/ninja/engine/Pl$OooO00o;->OooO0O0:I

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/ninja/engine/Pl$OooO00o$OooO00o;-><init>(Ljava/lang/Runnable;Ljava/lang/String;I)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
