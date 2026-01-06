package com.cgi;

import com.cgi.data.Country;
import com.cgi.data.DataLoader;
import com.cgi.openhtmltopdf.HtmlToPdfTransformer;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
public class Main {

    public static void main(String[] args) throws Exception {

        List<Country> countryList = DataLoader.loadCountries();
        Map<String, Object> params = new HashMap<>();
        params.put("countryList", countryList);

        // OpenHTMLtoPDF
        log.info("Starting with OpenHTMLtoPDF");
        HtmlToPdfTransformer htmlToPdfTransformer = new HtmlToPdfTransformer();
        InputStream result = htmlToPdfTransformer.transform("template", params);
        FileUtils.copyInputStreamToFile(result, new File("pdf/openhtmltopdf/document.pdf"));

        log.info("OpenHTMLtoPDF finished!");
    }
}