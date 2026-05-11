package com.example.network_nodes_demo;

public class BscNode extends Node {
    private Integer lac;

    public BscNode(Long id, String name, String vendor, String location, Integer lac) {
        super(id, name, vendor, location);
        this.lac = lac;
    }
}
