package hva.app.vaccine;

import java.util.List;

import hva.core.Hotel;
import pt.tecnico.uilib.menus.Command;
//FIXME add more imports if needed

/**
 * Show all vaccines.
 **/
class DoShowAllVaccines extends Command<Hotel> {

  DoShowAllVaccines(Hotel receiver) {
    super(Label.SHOW_ALL_VACCINES, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected final void execute() {
    List<String> info = _receiver.vizualizarTodasVacinas();
    for (String line: info) {
      _display.addLine(line);
    }
    _display.display();
  }
}

