package com.article.webserver;

import com.article.pages.AbstractPage;
import com.article.pages.Page;

import java.lang.reflect.InvocationTargetException;

public class Router {
    private String pagesPackage;

    public Router(String pagesPackage) {
        this.pagesPackage = pagesPackage;
    }

    public Page getPage(String path)
            throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        String pageName = path.split("/")[1];
        Class<? extends AbstractPage> clazz = Class.forName(pagesPackage + pageName).asSubclass(AbstractPage.class);
        return clazz.getDeclaredConstructor().newInstance();
    }
}