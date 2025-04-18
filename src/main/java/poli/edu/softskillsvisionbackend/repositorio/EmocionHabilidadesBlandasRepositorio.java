package poli.edu.softskillsvisionbackend.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import poli.edu.softskillsvisionbackend.modelo.Emocion;
import poli.edu.softskillsvisionbackend.modelo.EmocionHabilidadesBlandas;
import poli.edu.softskillsvisionbackend.modelo.HabilidadesBlandas;

import java.util.List;

public interface EmocionHabilidadesBlandasRepositorio extends JpaRepository<EmocionHabilidadesBlandas, Integer> {
	List<Emocion> findByEmocion(Emocion emocion);
	List<HabilidadesBlandas> findByHabilidadesBlandas(HabilidadesBlandas habilidad);
	EmocionHabilidadesBlandas findByEmocion_Id(Integer idEmocion);
	EmocionHabilidadesBlandas findByHabilidadesBlandas_Id(Integer idHabilidad);
}
