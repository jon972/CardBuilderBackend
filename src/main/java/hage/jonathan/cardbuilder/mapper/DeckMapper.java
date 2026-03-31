package hage.jonathan.cardbuilder.mapper;

import hage.jonathan.cardbuilder.dto.CardDto;
import hage.jonathan.cardbuilder.dto.DeckDto;
import hage.jonathan.cardbuilder.dto.DecksTitlesDto;
import hage.jonathan.cardbuilder.model.Card;
import hage.jonathan.cardbuilder.model.Deck;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DeckMapper {

    public DeckDto toDeckDto(Deck deck) {
        List<CardDto> cardsDto = new ArrayList<>();
        deck.getCards().forEach((card) -> cardsDto.add(toCardDto(card)));

        DeckDto deckDto = new DeckDto(deck.getTitle(), cardsDto);

        return deckDto;
    }

    public CardDto toCardDto(Card card) {
        return new CardDto(card.getFront(), card.getBack());
    }

    public DecksTitlesDto  toDecksTitlesDto(List<String> titles) {
        DecksTitlesDto decksTitlesDto = new DecksTitlesDto(titles);

        return decksTitlesDto;
    }
}
