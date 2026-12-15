package br.com.alura.screenmatch.model;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


//Serealizar - transformar um objeto java em um JSON
//@JsonProperty - define o nome da propriedade JSON na leitura e na escrita - usado para serealização

//Desserializar - transformar um JSON em objeto java
//@JsonAlias - Anotação, "apelido", o nome dentro do @JsonAlias deve respeitar exatamente a grafia apresentada no JSON,
// inclusive letras maiúsculas e minúsculas - usado na desserialização.

//@JsonIgnoreProperties(true) - ignora tudo que não encontrar, somente o que foi pedido na classe DadosSerie.

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporadas,
                         @JsonAlias("imdbRating") String avaliacao) {
}
