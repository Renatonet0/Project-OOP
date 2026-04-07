package hva.app.employee;

import hva.core.Hotel;
import hva.core.exception.NoResponsibilityExceptionCore;
import hva.core.exception.UnknownEmployeeKeyExceptionCore;
import hva.app.exception.NoResponsibilityException;
import hva.app.exception.UnknownEmployeeKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Remove a given responsability from a given employee of this zoo hotel.
 **/
class DoRemoveResponsibility extends Command<Hotel> {

  private String _idFuncionario;
  private String _idResponsabilidade;

  DoRemoveResponsibility(Hotel receiver) {
    super(Label.REMOVE_RESPONSABILITY, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws CommandException {
    try {
      _idFuncionario = Form.requestString(Prompt.employeeKey());
      _idResponsabilidade = Form.requestString(Prompt.responsibilityKey());
      _receiver.removerResponsabilidade(_idFuncionario,_idResponsabilidade);
      _receiver.foiAlterado(true);
    } catch (NoResponsibilityExceptionCore e) {
        throw new NoResponsibilityException(_idFuncionario, _idResponsabilidade);
    } catch (UnknownEmployeeKeyExceptionCore e) {
        throw new UnknownEmployeeKeyException(_idFuncionario);
      }
  }
}
