.class public interface abstract annotation Lcom/ninja/engine/em;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lcom/ninja/engine/Mx;
    allowedTargets = {
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo00:Lcom/ninja/engine/o00OO0O0;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/gn;
    value = .enum Lcom/ninja/engine/o00OO0;->OooOo00:Lcom/ninja/engine/o00OO0;
.end annotation

.annotation build Lcom/ninja/engine/qt;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/em;
        level = .enum Lcom/ninja/engine/em$OooO00o;->OooOo00:Lcom/ninja/engine/em$OooO00o;
        message = ""
    .end subannotation
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ninja/engine/em$OooO00o;
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract level()Lcom/ninja/engine/em$OooO00o;
.end method

.method public abstract message()Ljava/lang/String;
.end method
