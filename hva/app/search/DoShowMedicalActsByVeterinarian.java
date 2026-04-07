package hva.app.search;

import java.util.*;
import hva.core.Hotel;
import hva.core.exception.UnknownVeterinarianKeyExceptionCore;
import hva.app.exception.UnknownVeterinarianKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

/**
 * Show all medical acts of a given veterinarian.
 **/
class DoShowMedicalActsByVeterinarian extends Command<Hotel> {

  private String _idVeterinario;

  DoShowMedicalActsByVeterinarian(Hotel receiver) {
    super(Label.MEDICAL_ACTS_BY_VET, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws CommandException {
    try{
      _idVeterinario = Form.requestString(hva.app.employee.Prompt.employeeKey());
      List<String> info = _receiver.visualizarVacinacaoVeterinario(_idVeterinario);
      for (String line: info) {
        _display.addLine(line);
      }
      _display.display();
    } catch (UnknownVeterinarianKeyExceptionCore e) {
      throw new UnknownVeterinarianKeyException(_idVeterinario);
    }
  }
}
