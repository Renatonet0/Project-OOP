package hva.app.habitat;

import hva.app.exception.UnknownHabitatKeyException;
import hva.app.exception.UnknownSpeciesKeyException;
import hva.core.Hotel;
import hva.core.exception.UnknownHabitatKeyExceptionCore;
import hva.core.exception.UnknownSpeciesKeyExceptionCore;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Associate (positive or negatively) a species to a given habitat.
 **/
class DoChangeHabitatInfluence extends Command<Hotel> {
  String _idHabitat;
  String _idEspecie;
  String _influencia;
  int _inf;

  DoChangeHabitatInfluence(Hotel receiver) {
    super(Label.CHANGE_HABITAT_INFLUENCE, receiver);
    //FIXME add command fields
  }
  
  @Override
  protected void execute() throws CommandException {
    try {
      _idHabitat = Form.requestString(Prompt.habitatKey());
      _idEspecie = Form.requestString(hva.app.animal.Prompt.speciesKey());

      while (true) {
        _influencia = Form.requestString(Prompt.habitatInfluence());
        if (_influencia.equals("NEU")) {
          _inf = 0;
          break;
        }
        if (_influencia.equals("POS")) {
          _inf = 20;
          break;
        }
        if (_influencia.equals("NEG")) {
          _inf = -20;
          break;
        } 
      }
      
      _receiver.alterarInfluenciaHabitat(_idHabitat, _idEspecie, _inf);
      _receiver.foiAlterado(true);
    } catch (UnknownHabitatKeyExceptionCore e) {
      throw new UnknownHabitatKeyException(_idHabitat);
    } catch (UnknownSpeciesKeyExceptionCore e) {
      throw new UnknownSpeciesKeyException(_idEspecie);
    }
  }
}
