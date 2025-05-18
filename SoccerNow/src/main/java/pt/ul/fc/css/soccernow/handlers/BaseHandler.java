package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

public abstract class BaseHandler<T, DTO> {

  protected abstract JpaRepository<T, Long> getRepository();

  protected abstract DTO toDto(T entity);

  protected abstract T toEntity(DTO dto);

  protected abstract void updateEntityFields(T entity, DTO dto);

  public List<DTO> getAll() {
    return getRepository().findAll().stream().map(this::toDto).toList();
  }

  public DTO getById(Long id) {
    Optional<T> entity = getRepository().findById(id);
    return entity.map(this::toDto).orElse(null);
  }

  public DTO add(DTO dto) {
    T entity = toEntity(dto);
    entity = getRepository().save(entity);
    return toDto(entity);
  }

  @Transactional
  public DTO update(Long id, DTO dto) {
    Optional<T> optionalEntity = getRepository().findById(id);
    if (optionalEntity.isPresent()) {
      T entity = optionalEntity.get();
      updateEntityFields(entity, dto); // in-place update
      T updated = getRepository().save(entity);
      return toDto(updated);
    }
    return null;
  }

  @Transactional
  public boolean delete(Long id) {
    if (getRepository().existsById(id)) {
      getRepository().deleteById(id);
      return true;
    }
    return false;
  }
}
