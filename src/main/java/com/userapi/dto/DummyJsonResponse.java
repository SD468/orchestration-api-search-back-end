package com.userapi.dto;
import java.util.List;

public class DummyJsonResponse {
    private List<DummyJsonUser> users;
    private int total;
    private int skip;
    private int limit;
    public List<DummyJsonUser> getUsers() { return users; }
    public void setUsers(List<DummyJsonUser> users) { this.users = users; }
    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }
    public int getSkip() { return skip; }
    public void setSkip(int skip) { this.skip = skip; }
    public int getLimit() { return limit; }
    public void setLimit(int limit) { this.limit = limit; }
}
