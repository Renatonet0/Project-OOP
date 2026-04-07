package hva.app.animal;

import hva.core.Hotel;
import hva.core.exception.UnknownAnimalKeyExceptionCore;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import hva.app.exception.UnknownAnimalKeyException;
import hva.app.exception.UnknownHabitatKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

//FIXME add more imports if needed

/**
 * Transfers a given animal to a new habitat of this zoo hotel.
 */
class DoTransferToHabitat extends Command<Hotel> {
  
  private String _idAnimal;
  private String _idHabitat; 

  DoTransferToHabitat(Hotel hotel) {
    super(Label.TRANSFER_ANIMAL_TO_HABITAT, hotel);
    addStringField("idAnimal", Prompt.animalKey());
    addStringField("idHabitat", hva.app.habitat.Prompt.habitatKey());
  }
  
  @Override
  protected final void execute() throws CommandException {
    _idAnimal = stringField("idAnimal");
    _idHabitat = stringField("idHabitat");
    try {
      _receiver.transferirAnimalHabitat(_idAnimal, _idHabitat);
      _receiver.foiAlterado(true);
    } catch (UnknownAnimalKeyExceptionCore e) {
      throw new UnknownAnimalKeyException(_idAnimal);
    }
    catch (UnknownHabitatKeyExceptionCore e) {
      throw new UnknownHabitatKeyException(_idHabitat);
    }
  }
}
