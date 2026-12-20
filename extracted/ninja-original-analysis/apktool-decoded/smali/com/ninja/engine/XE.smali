.class public abstract Lcom/ninja/engine/XE;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/XE$OooO0O0;,
        Lcom/ninja/engine/XE$OooO00o;
    }
.end annotation


# static fields
.field public static OooO00o:Lcom/ninja/engine/XE;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static OooO0Oo()Lcom/ninja/engine/XE;
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/XE;->OooO00o:Lcom/ninja/engine/XE;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lcom/ninja/engine/cF;

    .line 6
    .line 7
    invoke-direct {v0}, Lcom/ninja/engine/cF;-><init>()V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lcom/ninja/engine/XE;->OooO00o:Lcom/ninja/engine/XE;

    .line 11
    .line 12
    :cond_0
    sget-object v0, Lcom/ninja/engine/XE;->OooO00o:Lcom/ninja/engine/XE;

    .line 13
    .line 14
    return-object v0
.end method

.method public static OooO0o0(Lcom/ninja/engine/XE;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/ninja/engine/XE;->OooO00o:Lcom/ninja/engine/XE;

    .line 2
    .line 3
    return-void
.end method


# virtual methods
.method public abstract OooO00o(Ljava/nio/ByteBuffer;II)Ljava/lang/String;
.end method

.method public abstract OooO0O0(Ljava/lang/CharSequence;Ljava/nio/ByteBuffer;)V
.end method

.method public abstract OooO0OO(Ljava/lang/CharSequence;)I
.end method
