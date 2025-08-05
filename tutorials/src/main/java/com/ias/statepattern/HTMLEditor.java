package com.ias.statepattern;

public class HTMLEditor {
    private HTMLEditorState htmlEditorState;
    
    public HTMLEditor() {
        htmlEditorState = new Preview();
    }

    public HTMLEditorState getHtmlEditorState() {
        return htmlEditorState;
    }

    public void setHtmlEditorState(EditorType type) {
        this.htmlEditorState = HTMLEditorFactory.createHTMLEditorState(type);
    }
    
    public void handle() {
         htmlEditorState.view();
    }
}
