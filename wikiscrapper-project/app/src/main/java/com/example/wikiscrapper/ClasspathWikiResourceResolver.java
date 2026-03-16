package com.example.wikiscrapper;

import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

@Component
public class ClasspathWikiResourceResolver {

    public Resource resolve(String baseFolder, String url) {
        String pageName = extractPageName(url);
        return new ClassPathResource(baseFolder + "/" + pageName);
    }

    private String extractPageName(String url) {
        int lastSlashIndex = url.lastIndexOf('/');
        if (lastSlashIndex < 0 || lastSlashIndex == url.length() - 1) {
            return url;
        }
        return url.substring(lastSlashIndex + 1);
    }
}
