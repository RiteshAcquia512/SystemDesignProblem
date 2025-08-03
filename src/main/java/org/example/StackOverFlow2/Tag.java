package org.example.StackOverFlow2;

import java.util.UUID;

public class Tag {
    private String tagId;
    private String name;

    public Tag(String name) {
        this.tagId = UUID.randomUUID().toString();;
        this.name = name;
    }

    public String getTagId() {
        return tagId;
    }

    public void setTagId(String tagId) {
        this.tagId = tagId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Tag{" +
                "tagId=" + tagId +
                ", name='" + name + '\'' +
                '}';
    }
}
