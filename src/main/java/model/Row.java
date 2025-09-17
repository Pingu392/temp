package model;

import java.util.List;

public record Row(String key, List<Object> values) {
    // don't write any code here
    //.key() method, returns key of row
    //.values() method, returns values of row
    //.equals(), hashCode(), .toString()
}