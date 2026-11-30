package com.pawsconnect;

import com.pawsconnect.dao.DatabaseSetup;
import org.apache.catalina.Context;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;

/**
 * Run this file to start the project.
 * It sets up the database, starts the web server (Tomcat) and opens the website at
 * http://localhost:8080/
 */
public class Main {

    public static void main(String[] args) throws Exception {
        // 1. create the database tables
        DatabaseSetup.init();

        // 2. start the web server
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);
        tomcat.setBaseDir("target/tomcat");
        tomcat.getConnector();

        // 3. tell the server where the JSP pages and compiled servlets are
        File webapp = new File("src/main/webapp");
        Context context = tomcat.addWebapp("", webapp.getAbsolutePath());

        File classes = new File("target/classes");
        WebResourceRoot resources = new StandardRoot(context);
        resources.addPreResources(new DirResourceSet(
                resources, "/WEB-INF/classes", classes.getAbsolutePath(), "/"));
        context.setResources(resources);

        tomcat.start();
        System.out.println("=====================================");
        System.out.println(" PawsConnect is running!");
        System.out.println(" Open http://localhost:8080/ in your browser");
        System.out.println("=====================================");
        tomcat.getServer().await();
    }
}
