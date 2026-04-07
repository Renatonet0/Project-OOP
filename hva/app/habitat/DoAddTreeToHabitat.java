package hva.app.habitat;

import hva.app.exception.DuplicateTreeKeyException;
import hva.app.exception.UnknownHabitatKeyException;
import hva.core.Arvores;
import hva.core.Hotel;
import hva.core.exception.DuplicateTreeKeyExceptionCore;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Add a new tree to a given habitat of the current zoo hotel.
 **/
class DoAddTreeToHabitat extends Command<Hotel> {

  private String _idHabitat;
  private String _idArvore;
  private String _nomeArvore;
  private int _idadeArvore;
  private int _dbLimpeza;
  private String _tipo;

  DoAddTreeToHabitat(Hotel receiver) {
    super(Label.ADD_TREE_TO_HABITAT, receiver);
    //FIXME add command fields

  }
  @Override
  protected void execute() throws CommandException {
    try {
    //FIXME implement command
      _idHabitat = Form.requestString(Prompt.habitatKey());
      _idArvore = Form.requestString(Prompt.treeKey());
      _nomeArvore = Form.requestString(Prompt.treeName());
      _idadeArvore = Form.requestInteger(Prompt.treeAge());
      _dbLimpeza = Form.requestInteger(Prompt.treeDifficulty());
      _tipo = Form.requestString(Prompt.treeType());
      Arvores arvore = _receiver.registarArvore(_idArvore,_nomeArvore,_tipo,_idadeArvore,_dbLimpeza);
      _receiver.plantarArvore(arvore, _idHabitat);
      _display.addLine(arvore.toString());
      _display.display();
      _receiver.foiAlterado(true);
    
    }
    catch(UnknownHabitatKeyExceptionCore e) {
      throw new UnknownHabitatKeyException(_idHabitat);
    }
    catch (DuplicateTreeKeyExceptionCore e) {
      throw new DuplicateTreeKeyException(_idArvore);
    }
  }
}
