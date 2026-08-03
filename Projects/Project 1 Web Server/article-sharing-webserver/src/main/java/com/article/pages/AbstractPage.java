package com.article.pages;

public abstract class AbstractPage implements Page {

    protected String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    protected String getHtmlHeader(String title) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>""" + title + """
                </title>
                <style>
                    body { font-family: Tahoma, Arial, sans-serif; background: #f5f5f5; margin: 0; padding: 20px; }
                    .container { max-width: 900px; margin: 0 auto; background: white; padding: 20px; border-radius: 8px; }
                    h1 { color: #2c3e50; border-bottom: 2px solid #3498db; padding-bottom: 10px; }
                    table { width: 100%; border-collapse: collapse; margin: 20px 0; }
                    th, td { border: 1px solid #ddd; padding: 12px; text-align: left; }
                    th { background: #3498db; color: white; }
                    a { color: #3498db; }
                    button { background: #3498db; color: white; border: none; padding: 10px 20px; border-radius: 4px; cursor: pointer; }
                    hr { margin: 30px 0; border: none; border-top: 1px solid #ddd; }
                </style>
            </head>
            <body><div class="container">
            """;
    }

    protected String getHtmlFooter() {
        return """
            </div></body></html>
            """;
    }
}
