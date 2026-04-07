package hva.app.employee;

import hva.core.Hotel;
import hva.core.exception.DuplicateEmployeeKeyExceptionCore;
import hva.app.exception.DuplicateEmployeeKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Adds a new employee to this zoo hotel.
 **/
class DoRegisterEmployee extends Command<Hotel> {
  String _idFuncionario;
  String _nomeFuncionario;
  String _tipo;

  DoRegisterEmployee(Hotel receiver) {
    super(Label.REGISTER_EMPLOYEE, receiver);
    //FIXME add command fields
  }

  @Override
  protected void execute() throws CommandException {
    try {
      _idFuncionario = Form.requestString(Prompt.employeeKey());
      _nomeFuncionario = Form.requestString(Prompt.employeeName());
      _tipo = Form.requestString(Prompt.employeeType());
      _receiver.registarFuncionario(_idFuncionario, _nomeFuncionario, _tipo);
      _receiver.foiAlterado(true);
    } catch (DuplicateEmployeeKeyExceptionCore e) {
      throw new DuplicateEmployeeKeyException(_idFuncionario);
    }
  } 
}
