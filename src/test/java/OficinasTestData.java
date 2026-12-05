import br.edu.infnet.sgcoc.models.Oficina;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class OficinasTestData {

  private static final ObjectMapper mapper = new ObjectMapper();

  public static Oficina createValidOficina() {
    return new Oficina(
        "Oficina de Teatro e Expressão Corporal",
        "Mariana Almeida",
        "2026-12-20",
        "Artes Cênicas",
        "Sala Multiúso - Centro Cultural",
        "Técnicas de improvisação, presença de palco e jogos teatrais.",
        14,
        30.00,
        "INSCRICOES_ABERTAS"
    );
  }

  public static Oficina createOficinaEmptyName() {
    return new Oficina(
        "",
        "Mariana Almeida",
        "2026-12-20",
        "Artes Cênicas",
        "Sala Multiúso - Centro Cultural",
        "Técnicas de improvisação, presença de palco e jogos teatrais.",
        14,
        30.00,
        "INSCRICOES_ABERTAS"
    );
  }

  public static Oficina createOficinaNegativePrice() {
    return new Oficina(
        "Oficina de Teatro e Expressão Corporal",
        "Mariana Almeida",
        "2026-12-20",
        "Artes Cênicas",
        "Sala Multiúso - Centro Cultural",
        "Técnicas de improvisação, presença de palco e jogos teatrais.",
        14,
        -30.00,
        "INSCRICOES_ABERTAS"
    );
  }

  public static String toJSON(Oficina oficina) throws JsonProcessingException {
    return mapper.writeValueAsString(oficina);
  }
}
