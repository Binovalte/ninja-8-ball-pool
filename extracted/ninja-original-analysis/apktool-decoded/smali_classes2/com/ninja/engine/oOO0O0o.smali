.class public interface abstract annotation Lcom/ninja/engine/oOO0O0o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Lcom/ninja/engine/Mx;
    allowedTargets = {
        .enum Lcom/ninja/engine/o00OO0O0;->OooOOoo:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoOO:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo0O:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOo00:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoO:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoo:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->OooOoo0:Lcom/ninja/engine/o00OO0O0;,
        .enum Lcom/ninja/engine/o00OO0O0;->Oooo00O:Lcom/ninja/engine/o00OO0O0;
    }
.end annotation

.annotation runtime Lcom/ninja/engine/N7;
.end annotation

.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lcom/ninja/engine/oOO0O0o;
        level = .enum Lcom/ninja/engine/oOO0OO0;->OooOOoo:Lcom/ninja/engine/oOO0OO0;
        replaceWith = .subannotation Lcom/ninja/engine/Il;
            expression = ""
            imports = {}
        .end subannotation
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->CONSTRUCTOR:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation


# virtual methods
.method public abstract level()Lcom/ninja/engine/oOO0OO0;
.end method

.method public abstract message()Ljava/lang/String;
.end method

.method public abstract replaceWith()Lcom/ninja/engine/Il;
.end method
