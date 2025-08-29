package webanime.service;

import java.util.List;
import webanime.models.Category;

public interface CategoryService {
    void insert(Category c);
    void edit(Category c);
    void delete(int id);

    Category get(int id);
    List<Category> getAll();
    List<Category> search(String keyword);
}
