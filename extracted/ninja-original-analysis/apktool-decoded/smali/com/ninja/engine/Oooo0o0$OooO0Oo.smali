.class public final Lcom/ninja/engine/Oooo0o0$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/Oooo0o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "OooO0Oo"
.end annotation


# static fields
.field public static final OooO0O0:Lcom/ninja/engine/Oooo0o0$OooO0Oo;


# instance fields
.field public final OooO00o:Ljava/lang/Throwable;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/ninja/engine/Oooo0o0$OooO0Oo;

    .line 2
    .line 3
    new-instance v1, Lcom/ninja/engine/Oooo0o0$OooO0Oo$OooO00o;

    .line 4
    .line 5
    const-string v2, "Failure occurred while trying to finish a future."

    .line 6
    .line 7
    invoke-direct {v1, v2}, Lcom/ninja/engine/Oooo0o0$OooO0Oo$OooO00o;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-direct {v0, v1}, Lcom/ninja/engine/Oooo0o0$OooO0Oo;-><init>(Ljava/lang/Throwable;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/ninja/engine/Oooo0o0$OooO0Oo;->OooO0O0:Lcom/ninja/engine/Oooo0o0$OooO0Oo;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Lcom/ninja/engine/Oooo0o0;->OooO0o0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Ljava/lang/Throwable;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/ninja/engine/Oooo0o0$OooO0Oo;->OooO00o:Ljava/lang/Throwable;

    .line 11
    .line 12
    return-void
.end method
