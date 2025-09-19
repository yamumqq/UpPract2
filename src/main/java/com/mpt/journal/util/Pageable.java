package com.mpt.journal.util;

public class Pageable {
    private int page;
    private int size;
    private String sortBy;
    private String sortDirection;

    public Pageable(int page, int size) {
        this.page = page;
        this.size = size;
        this.sortBy = "id";
        this.sortDirection = "asc";
    }

    public Pageable(int page, int size, String sortBy, String sortDirection) {
        this.page = page;
        this.size = size;
        this.sortBy = sortBy;
        this.sortDirection = sortDirection;
    }

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDirection() {
        return sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }

    public int getOffset() {
        return page * size;
    }

    public boolean isAscending() {
        return "asc".equalsIgnoreCase(sortDirection);
    }
}

