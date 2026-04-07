package hva.app.employee;

import hva.core.Hotel;
import hva.core.exception.UnknownEmployeeKeyExceptionCore;
import hva.core.exception.NoResponsibilityExceptionCore;
import hva.app.exception.UnknownEmployeeKeyException;
import hva.app.exception.NoResponsibilityException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Add a new responsability to an employee: species to veterinarians and 
 * habitats to zookeepers.
 **/
class DoAddResponsibility extends Command<Hotel> {
  private String _idFuncionario;
  private String _idResponsabilidade;


  DoAddResponsibility(Hotel receiver) {
    super(Label.ADD_RESPONSABILITY, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws CommandException {
    //FIXME implement command
    try {
      _idFuncionario = Form.requestString(Prompt.employeeKey());
      _idResponsabilidade = Form.requestString(Prompt.responsibilityKey());
      _receiver.adicionarResponsabilidade(_idFuncionario,_idResponsabilidade);
      _receiver.foiAlterado(true);
    } catch (UnknownEmployeeKeyExceptionCore e) {
      throw new UnknownEmployeeKeyException(_idFuncionario);
    }
    catch (NoResponsibilityExceptionCore e) {
      throw new NoResponsibilityException(_idFuncionario, _idResponsabilidade);
    }
  }
}
