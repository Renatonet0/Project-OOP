package hva.app.habitat;

import java.util.*;
import hva.core.Hotel;
import pt.tecnico.uilib.menus.Command;
//FIXME add more imports if needed

/**
 * Show all habitats of this zoo hotel.
 **/
class DoShowAllHabitats extends Command<Hotel> {

  DoShowAllHabitats(Hotel receiver) {
    super(Label.SHOW_ALL_HABITATS, receiver);
  }
  
  @Override
  protected void execute() {
    List<String> info = _receiver.vizualizarTodosHabitats();
    for (String line: info) {
      _display.addLine(line);
    }
    _display.display();
  }
}


