package hva.app.animal;

import java.util.*;
import hva.core.Hotel;
import pt.tecnico.uilib.menus.Command;
//FIXME add more imports if needed

/**
 * Show all animals registered in this zoo hotel.
 */
class DoShowAllAnimals extends Command<Hotel> {

  DoShowAllAnimals(Hotel receiver) {
    super(Label.SHOW_ALL_ANIMALS, receiver);
  }
  
  @Override
  protected final void execute() {
  
  List<String> info = _receiver.vizualizarTodosAnimais();
    for (String line: info) {
      _display.addLine(line);
    }
    _display.display();
  }
}
