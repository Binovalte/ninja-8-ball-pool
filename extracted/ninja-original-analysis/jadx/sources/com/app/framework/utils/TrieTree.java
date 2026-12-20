package com.app.framework.utils;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TrieTree {
    private final TrieNode root = new TrieNode();

    public static class TrieNode {
        char content;
        String word;
        boolean isEnd = false;
        List<TrieNode> children = new LinkedList();

        public TrieNode() {
        }

        public boolean equals(Object obj) {
            return (obj instanceof TrieNode) && ((TrieNode) obj).content == this.content;
        }

        public TrieNode nextNode(char c) {
            for (TrieNode trieNode : this.children) {
                if (trieNode.content == c) {
                    return trieNode;
                }
            }
            return null;
        }

        public TrieNode(char c, String str) {
            this.content = c;
            this.word = str;
        }
    }

    public void add(String str) {
        TrieNode trieNodeNextNode = this.root;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            sb.append(cCharAt);
            TrieNode trieNode = new TrieNode(cCharAt, sb.toString());
            if (trieNodeNextNode.children.contains(trieNode)) {
                trieNodeNextNode = trieNodeNextNode.nextNode(cCharAt);
            } else {
                trieNodeNextNode.children.add(trieNode);
                trieNodeNextNode = trieNode;
            }
            if (i == str.length() - 1) {
                trieNodeNextNode.isEnd = true;
            }
        }
    }

    public void addAll(List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public String search(String str) {
        TrieNode trieNodeNextNode = this.root;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!trieNodeNextNode.children.contains(new TrieNode(cCharAt, null))) {
                break;
            }
            trieNodeNextNode = trieNodeNextNode.nextNode(cCharAt);
            if (trieNodeNextNode.isEnd) {
                return trieNodeNextNode.word;
            }
        }
        return null;
    }
}
