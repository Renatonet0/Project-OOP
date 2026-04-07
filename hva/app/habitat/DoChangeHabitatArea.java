package hva.app.habitat;

import hva.core.Hotel;
import hva.app.exception.UnknownHabitatKeyException;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
import pt.tecnico.uilib.forms.Form;
//FIXME add more imports if needed

/**
 * Change the area of a given habitat.
 **/
class DoChangeHabitatArea extends Command<Hotel> {
  
  private String _idHabitat;
  private int _area;

  DoChangeHabitatArea(Hotel receiver) {
    super(Label.CHANGE_HABITAT_AREA, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws CommandException {

    try {
      _idHabitat = Form.requestString(Prompt.habitatKey());
      _area = Form.requestInteger(Prompt.habitatArea());
      _receiver.mudarArea(_idHabitat, _area);
      _receiver.foiAlterado(true);
    } catch(UnknownHabitatKeyExceptionCore e) {
      throw new UnknownHabitatKeyException(_idHabitat);
    }
  }
}
