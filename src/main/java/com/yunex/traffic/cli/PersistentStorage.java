package com.yunex.traffic.cli;

import java.util.List;

public interface PersistentStorage {
    List<Intersection> fetchAllIntersections();
    void saveIntersection(Intersection intersection);
    void deleteIntersection(int id);
}
