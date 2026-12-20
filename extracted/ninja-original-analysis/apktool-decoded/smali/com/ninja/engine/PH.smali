.class public interface abstract annotation Lcom/ninja/engine/PH;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lcom/ninja/engine/N7;
.end annotation

.annotation runtime Lcom/ninja/engine/gn;
    value = .enum Lcom/ninja/engine/o00OO0;->OooOo00:Lcom/ninja/engine/o00OO0;
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/PH;
        otherwise = 0x2
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/PH$OooO00o;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation


# static fields
.field public static final OooOo:I = 0x4

.field public static final OooOo0:Lcom/ninja/engine/PH$OooO00o;
    .annotation build Lcom/ninja/engine/ka;
    .end annotation
.end field

.field public static final OooOo0O:I = 0x2

.field public static final OooOo0o:I = 0x3

.field public static final OooOoO0:I = 0x5


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lcom/ninja/engine/PH$OooO00o;->OooO00o:Lcom/ninja/engine/PH$OooO00o;

    .line 2
    .line 3
    sput-object v0, Lcom/ninja/engine/PH;->OooOo0:Lcom/ninja/engine/PH$OooO00o;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract otherwise()I
.end method
