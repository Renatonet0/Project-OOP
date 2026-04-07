package hva.app.vaccine;

import java.util.List;

import hva.core.Hotel;
import pt.tecnico.uilib.menus.Command;
//FIXME add more imports if needed

/**
 * Show all applied vacines by all veterinarians of this zoo hotel.
 **/
class DoShowVaccinations extends Command<Hotel> {

  DoShowVaccinations(Hotel receiver) {
    super(Label.SHOW_VACCINATIONS, receiver);
  }
  
  @Override
  protected final void execute() {
    List<String> info = _receiver.vizualizarRegistroVacinas();
    for (String line: info) {
      _display.addLine(line);
    }
    _display.display();
  }
}
