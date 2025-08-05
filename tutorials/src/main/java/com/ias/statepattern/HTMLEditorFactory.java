package com.ias.statepattern;

public class HTMLEditorFactory {
    public static HTMLEditorState createHTMLEditorState(EditorType type) {
        switch (type) {
            case DESIGN_VIEW:
                return new DesignView();
            case HTML_VIEW:
                return new HTMLView();
            case PREVIEW:
                return new Preview();
            default:
                System.err.print("Type not defined.");
                return null;
        }
    }
}
