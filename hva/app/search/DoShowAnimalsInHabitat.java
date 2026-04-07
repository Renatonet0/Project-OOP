package hva.app.search;

import java.util.*;
import hva.core.Hotel;
import hva.app.exception.UnknownHabitatKeyException;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
import pt.tecnico.uilib.forms.Form;

/**
 * Show all animals of a given habitat.
 **/
class DoShowAnimalsInHabitat extends Command<Hotel> {
  private String _idHabitat;

  DoShowAnimalsInHabitat(Hotel receiver) {
    super(Label.ANIMALS_IN_HABITAT, receiver);
    //FIXME add command fields
  }

  @Override
  protected void execute() throws CommandException {
    try {
      _idHabitat = Form.requestString(hva.app.habitat.Prompt.habitatKey());
      List<String> info = _receiver.vizualizarTodosAnimaisHabitat(_idHabitat);
      for (String line: info) {
        _display.addLine(line);
      }
      _display.display();
    
    } catch (UnknownHabitatKeyExceptionCore e){
      throw new UnknownHabitatKeyException(_idHabitat);
    }
  }
}
