package com.leyoung.algorithm.hot100;

class L54_208_Trie {

    public L54_208_Trie[] children;

    public boolean isEnd;

    public L54_208_Trie() {
        this.children = new L54_208_Trie[26];
        this.isEnd = false;
    }

    public void insert(String word) {
        L54_208_Trie node = this;

        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            int idx = c - 'a';

            if (node.children[idx] == null) {
                node.children[idx] = new L54_208_Trie();
            }

            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        L54_208_Trie trie = this.searchPrefix(word);
        // 最后一个char的下一个不为空，且走到了标记结束的才算搜索存在
        return trie != null && trie.isEnd;
    }


    public boolean startsWith(String prefix) {
        return this.searchPrefix(prefix) != null;
    }

    private L54_208_Trie searchPrefix(String prefix) {
        L54_208_Trie node = this;
        for (int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            int idx = c - 'a';

            L54_208_Trie child = node.children[idx];

            if (child == null) {
                return null;
            }

            node = child;
        }
        return node;
    }

    public static void main(String[] args) {

        L54_208_Trie trie = new L54_208_Trie();
        trie.insert("apple");
        System.out.println(trie.search("apple"));   // 返回 True
        System.out.println(trie.search("app"));     // 返回 False
        System.out.println(trie.startsWith("app")); // 返回 True
        trie.insert("app");
        System.out.println(trie.search("app"));     // 返回 True

    }
}