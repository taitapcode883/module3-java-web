package service;

import model.MatBang;

import java.util.ArrayList;
import java.util.List;

public class MatBangService {

    private static List<MatBang> list = new ArrayList<>();

    static {
        list.add(new MatBang(1, "MB A", 50, 1000));
        list.add(new MatBang(2, "MB B", 70, 1500));
    }

    public List<MatBang> findAll() {
        return list;
    }

    public void save(MatBang mb) {
        list.add(mb);
    }

    public void delete(int id) {
        list.removeIf(mb -> mb.getId() == id);
    }
}
