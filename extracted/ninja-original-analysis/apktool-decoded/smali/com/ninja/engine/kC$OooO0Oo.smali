.class public interface abstract Lcom/ninja/engine/kC$OooO0Oo;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/kC;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OooO0Oo"
.end annotation


# static fields
.field public static final OooO00o:Ljava/lang/String; = "MotionScene"

.field public static final OooO0O0:Ljava/lang/String; = "defaultDuration"

.field public static final OooO0OO:Ljava/lang/String; = "layoutDuringTransition"

.field public static final OooO0Oo:I = 0x258

.field public static final OooO0o:[Ljava/lang/String;

.field public static final OooO0o0:I = 0x259


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "defaultDuration"

    .line 2
    .line 3
    const-string v1, "layoutDuringTransition"

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/ninja/engine/kC$OooO0Oo;->OooO0o:[Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method
