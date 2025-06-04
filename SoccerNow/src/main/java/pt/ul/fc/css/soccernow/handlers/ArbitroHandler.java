package pt.ul.fc.css.soccernow.handlers;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.mappers.ArbitroMapper;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;

@Service
public class ArbitroHandler extends BaseHandler<Arbitro, ArbitroDto> {

  @Autowired private ArbitroRepository arbitroRepository;

  @Override
  protected ArbitroRepository getRepository() {
    return arbitroRepository;
  }

  @Override
  protected ArbitroDto toDto(Arbitro arbitro) {
    return ArbitroMapper.toDto(arbitro);
  }

  @Override
  protected Arbitro toEntity(ArbitroDto dto) {
    return ArbitroMapper.toEntity(dto);
  }

  @Override
  protected void updateEntityFields(Arbitro arbitro, ArbitroDto dto) {
    arbitro.setNome(dto.getNome());
    arbitro.setCertificado(dto.isCertificado());
  }

  @Override
  @Transactional
  public boolean delete(Long id) {
    Optional<Arbitro> optionalArbitro = getRepository().findById(id);
    if (optionalArbitro.isPresent()) {
      Arbitro jogador = optionalArbitro.get();
      jogador.setDeleted(true);
      getRepository().save(jogador);
      return true;
    }
    return false;
  }

  // Filter
  public List<ArbitroDto> filtrarPorNome(String nome) {
    List<Arbitro> arbitros = arbitroRepository.findByNomeContainingIgnoreCase(nome);

    return arbitros == null
        ? Collections.emptyList()
        : arbitros.stream().map(ArbitroMapper::toDto).toList();
  }

  public List<ArbitroDto> filtrarPorJogos(long numJogos) {
    List<Arbitro> arbitros = arbitroRepository.findByNumeroJogosOficiados(numJogos);

    return arbitros == null
        ? Collections.emptyList()
        : arbitros.stream().map(ArbitroMapper::toDto).toList();
  }

  public List<ArbitroDto> filtrarPorCartoes(long numCartoes) {
    List<Arbitro> arbitros = arbitroRepository.findByNumeroCartoesMostrados(numCartoes);

    return arbitros == null
        ? Collections.emptyList()
        : arbitros.stream().map(ArbitroMapper::toDto).toList();
  }
}
