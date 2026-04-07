package hva.app.animal;

import hva.core.Hotel;
import hva.core.exception.DuplicateAnimalKeyExceptionCore;
import hva.core.exception.DuplicateSpeciesNameExceptionCore;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import hva.core.exception.UnknownSpeciesKeyExceptionCore;
import hva.app.exception.DuplicateAnimalKeyException;
import hva.app.exception.UnknownHabitatKeyException;
import hva.app.exception.UnknownSpeciesKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Register a new animal in this zoo hotel.
 */
class DoRegisterAnimal extends Command<Hotel> {

  String _idAnimal;
  String _nomeAnimal;
  String _idEspecie;
  String _idHabitat;

  DoRegisterAnimal(Hotel receiver) {
    super(Label.REGISTER_ANIMAL, receiver);
    addStringField("idAnimal", Prompt.animalKey());
    addStringField("nomeAnimal", Prompt.animalName());
    addStringField("idEspecie", Prompt.speciesKey());
    addStringField("idHabitat", hva.app.habitat.Prompt.habitatKey());
  }
  
  @Override
  protected final void execute() throws CommandException {
    _idAnimal = stringField("idAnimal");
    _nomeAnimal = stringField("nomeAnimal");
    _idEspecie = stringField("idEspecie");
    try {
      if (!_receiver.verificaExistenciaEspecie(_idEspecie)) {
        String nomeEspecie = Form.requestString(Prompt.speciesName());
        _receiver.registarEspecie(_idEspecie, nomeEspecie);
      }
      _idHabitat = stringField("idHabitat");
      _receiver.registarAnimal(_idAnimal,_nomeAnimal,_idEspecie,_idHabitat);
      _receiver.foiAlterado(true);
    } catch (DuplicateAnimalKeyExceptionCore e) { 
      throw new DuplicateAnimalKeyException(_idAnimal); }
    catch (UnknownSpeciesKeyExceptionCore e) {
      throw new UnknownSpeciesKeyException(_idEspecie); }
    catch (UnknownHabitatKeyExceptionCore e) {
      throw new UnknownHabitatKeyException(_idHabitat); }
    catch (DuplicateSpeciesNameExceptionCore e) {
      throw new IllegalArgumentException();
    }
  }
}
