package hva.app.employee;

import hva.core.Hotel;
import hva.core.exception.UnknownEmployeeKeyExceptionCore;
import hva.app.exception.UnknownEmployeeKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Show the satisfaction of a given employee.
 **/
class DoShowSatisfactionOfEmployee extends Command<Hotel> {

  String _idFuncionario;

  DoShowSatisfactionOfEmployee(Hotel receiver) {
    super(Label.SHOW_SATISFACTION_OF_EMPLOYEE, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws CommandException {
    try {
      _idFuncionario = Form.requestString(Prompt.employeeKey());

      _display.addLine(Math.round(_receiver.calculaSatisfacaoFuncionario(_idFuncionario)));
      _display.display();
      
    } catch(UnknownEmployeeKeyExceptionCore e) {
      throw new UnknownEmployeeKeyException(_idFuncionario);
    }
  }
}
