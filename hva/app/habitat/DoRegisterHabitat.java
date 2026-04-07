package hva.app.habitat;

import hva.core.Hotel;
import hva.core.exception.DuplicateHabitatKeyExceptionCore;
import hva.app.exception.DuplicateHabitatKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
//FIXME add more imports if needed

/**
 * Add a new habitat to this zoo hotel.
 **/
class DoRegisterHabitat extends Command<Hotel> {

  String _idHabitat;
  String _nomeHabitat;
  int _area;

  DoRegisterHabitat(Hotel receiver) {
    super(Label.REGISTER_HABITAT, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws DuplicateHabitatKeyException {
    try {
      _idHabitat = Form.requestString(Prompt.habitatKey());
      _nomeHabitat = Form.requestString(Prompt.habitatName());
      _area = Form.requestInteger(Prompt.habitatArea());
      _receiver.registarHabitat(_idHabitat, _nomeHabitat, _area);
      _receiver.foiAlterado(true);
    } catch (DuplicateHabitatKeyExceptionCore e) {
      throw new DuplicateHabitatKeyException(_idHabitat);
    }
 }
}

