package hva.app.animal;

import hva.core.Hotel;
import hva.core.exception.UnknownAnimalKeyExceptionCore;
import hva.app.exception.UnknownAnimalKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Shows the satisfaction of a given animal.
 */
class DoShowSatisfactionOfAnimal extends Command<Hotel> {

  String _idAnimal;

  DoShowSatisfactionOfAnimal(Hotel receiver) {
    super(Label.SHOW_SATISFACTION_OF_ANIMAL, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected final void execute() throws CommandException {

    try {
      _idAnimal = Form.requestString(Prompt.animalKey());

      _display.addLine(Math.round(_receiver.calculaSatisfacaoAnimal(_idAnimal)));
      _display.display();
      
    } catch(UnknownAnimalKeyExceptionCore e) {
      throw new UnknownAnimalKeyException(_idAnimal);
    }
  }
}