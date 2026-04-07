package hva.app.search;

import java.util.*;
import hva.core.Hotel;
import hva.core.exception.UnknownAnimalKeyExceptionCore;
import hva.app.exception.UnknownAnimalKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Show all medical acts applied to a given animal.
 **/
class DoShowMedicalActsOnAnimal extends Command<Hotel> {

  private String _idAnimal;

  DoShowMedicalActsOnAnimal(Hotel receiver) {
    super(Label.MEDICAL_ACTS_ON_ANIMAL, receiver);
    //FIXME add command fields
  }

  @Override
  protected void execute() throws CommandException {
    try {
      _idAnimal = Form.requestString(hva.app.animal.Prompt.animalKey());
      List<String> info = _receiver.visualizarVacinacaoAnimal(_idAnimal);
      for (String line: info) {
        _display.addLine(line);
      }
      _display.display();
    } catch (UnknownAnimalKeyExceptionCore e) {
      throw new UnknownAnimalKeyException(_idAnimal);
    }
  }
}
