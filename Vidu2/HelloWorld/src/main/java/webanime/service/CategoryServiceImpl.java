package webanime.service;

import java.util.List;
import webanime.dao.CategoryDao;
import webanime.dao.CategoryDaoImpl;
import webanime.models.Category;

public class CategoryServiceImpl implements CategoryService {
    private final CategoryDao dao = new CategoryDaoImpl();

    public void insert(Category c) { dao.insert(c); }
    public void edit(Category c)   { dao.edit(c); }
    public void delete(int id)     { dao.delete(id); }

    public Category get(int id)    { return dao.get(id); }
    public List<Category> getAll() { return dao.getAll(); }
    public List<Category> search(String k) { return dao.search(k); }
}
