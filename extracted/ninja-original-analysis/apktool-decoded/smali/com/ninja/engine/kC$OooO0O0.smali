.class public interface abstract Lcom/ninja/engine/kC$OooO0O0;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ninja/engine/kC;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "OooO0O0"
.end annotation


# static fields
.field public static final OooO:[Ljava/lang/String;

.field public static final OooO00o:Ljava/lang/String; = "Custom"

.field public static final OooO0O0:Ljava/lang/String; = "integer"

.field public static final OooO0OO:Ljava/lang/String; = "float"

.field public static final OooO0Oo:Ljava/lang/String; = "color"

.field public static final OooO0o:Ljava/lang/String; = "boolean"

.field public static final OooO0o0:Ljava/lang/String; = "string"

.field public static final OooO0oO:Ljava/lang/String; = "dimension"

.field public static final OooO0oo:Ljava/lang/String; = "reference"

.field public static final OooOO0:I = 0x384

.field public static final OooOO0O:I = 0x385

.field public static final OooOO0o:I = 0x386

.field public static final OooOOO:I = 0x388

.field public static final OooOOO0:I = 0x387

.field public static final OooOOOO:I = 0x389

.field public static final OooOOOo:I = 0x38a


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    const-string v4, "dimension"

    .line 2
    .line 3
    const-string v5, "reference"

    .line 4
    .line 5
    const-string v0, "float"

    .line 6
    .line 7
    const-string v1, "color"

    .line 8
    .line 9
    const-string v2, "string"

    .line 10
    .line 11
    const-string v3, "boolean"

    .line 12
    .line 13
    filled-new-array/range {v0 .. v5}, [Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/ninja/engine/kC$OooO0O0;->OooO:[Ljava/lang/String;

    .line 18
    .line 19
    return-void
.end method
