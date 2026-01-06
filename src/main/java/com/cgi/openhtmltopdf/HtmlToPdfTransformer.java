package com.cgi.openhtmltopdf;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.Helper;
import com.github.jknack.handlebars.Options;
import com.github.jknack.handlebars.Template;
import com.github.jknack.handlebars.io.ClassPathTemplateLoader;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.Map;

public class HtmlToPdfTransformer {
    public InputStream transform(String templateName, Map<String, Object> data) throws IOException {
        try {
            TemplateLoader loader = new ClassPathTemplateLoader("/templates", ".html");
            Template template = getTemplate(templateName, loader);
            String templateString = template.apply(data);
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.useFastMode();
            builder.withHtmlContent(templateString, "classpath:/templates/");
            builder.toStream(outputStream);
            builder.run();
            return new ByteArrayInputStream(outputStream.toByteArray());
        }
        catch (Exception e) {
            throw new RuntimeException("Failed to render PDF", e);
        }
    }

    private Template getTemplate(String templateName, TemplateLoader loader) throws IOException {
        Handlebars handlebars = new Handlebars(loader);
        handlebars.registerHelper("formatNumber", new Helper<BigDecimal>() {
            @Override
            public Object apply(BigDecimal bigDecimal, Options options) throws IOException {
                return bigDecimal;
            }
        });
        return handlebars.compile(templateName);
    }
}
