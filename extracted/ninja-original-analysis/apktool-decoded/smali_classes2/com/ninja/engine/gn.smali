.class public interface abstract annotation Lcom/ninja/engine/gn;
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

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/gn;
        value = .enum Lcom/ninja/engine/o00OO0;->OooOo0:Lcom/ninja/engine/o00OO0;
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract value()Lcom/ninja/engine/o00OO0;
.end method
