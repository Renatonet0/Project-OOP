package hva.app.habitat;

import hva.core.Hotel;

import java.util.List;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import hva.app.exception.UnknownHabitatKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Show all trees in a given habitat.
 **/
class DoShowAllTreesInHabitat extends Command<Hotel> {

  private String _idHabitat;

  DoShowAllTreesInHabitat(Hotel receiver) {
    super(Label.SHOW_TREES_IN_HABITAT, receiver);
    //FIXME add command fields
  }  
  
  @Override
  protected void execute() throws CommandException {
    
    try {
      _idHabitat = Form.requestString(Prompt.habitatKey());

      List<String> info = _receiver.visualizarArvoresHabitat(_idHabitat);
      for (String line: info) {
        _display.addLine(line);
      }
      _display.display();
      
    } catch (UnknownHabitatKeyExceptionCore e) {
      throw new UnknownHabitatKeyException(_idHabitat);
    }
  }
}
