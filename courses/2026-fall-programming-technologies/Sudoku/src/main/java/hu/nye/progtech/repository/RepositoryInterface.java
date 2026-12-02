package hu.nye.progtech.repository;

import hu.nye.progtech.model.ModelInterface;

import java.sql.SQLException;
import java.util.List;

public interface RepositoryInterface {
    public ModelInterface findById(Long id) throws SQLException;
    public List<ModelInterface> findAll() throws SQLException;
    public ModelInterface save(ModelInterface model) throws SQLException;
    public boolean update(ModelInterface model) throws SQLException;
}
