package hva.app.employee;

import hva.core.Hotel;
import pt.tecnico.uilib.menus.Command;
import java.util.*;

/**
 * Show all employees of this zoo hotel.
 **/
class DoShowAllEmployees extends Command<Hotel> {

  DoShowAllEmployees(Hotel receiver) {
    super(Label.SHOW_ALL_EMPLOYEES, receiver);
  }
  
  @Override
  protected void execute() {
    List<String> info = _receiver.vizualizarTodosFuncionarios();
    for (String line: info) {
      _display.addLine(line);
    }
    _display.display();
  }
}
