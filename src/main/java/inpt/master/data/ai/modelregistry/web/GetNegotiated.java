package inpt.master.data.ai.modelregistry.web;

import org.springframework.core.annotation.AliasFor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/** GET avec négociation de contenu : JSON (défaut), CSV ou XML selon l'en-tête Accept et ses coefficients q. */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@RequestMapping(method = RequestMethod.GET,
        produces = {MediaType.APPLICATION_JSON_VALUE, "text/csv", MediaType.APPLICATION_XML_VALUE})
public @interface GetNegotiated {
    @AliasFor(annotation = RequestMapping.class, attribute = "path")
    String[] value() default {};
}
