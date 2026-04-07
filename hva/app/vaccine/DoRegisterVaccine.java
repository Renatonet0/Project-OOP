package hva.app.vaccine;

import hva.core.Hotel;
import hva.core.exception.DuplicateVaccineKeyExceptionCore;
import hva.core.exception.UnknownSpeciesKeyExceptionCore;
import hva.app.exception.UnknownSpeciesKeyException;
import hva.app.exception.DuplicateVaccineKeyException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Apply a vaccine to a given animal.
 **/
class DoRegisterVaccine extends Command<Hotel> {

  String _idVacina;
  String _nomeVacina;
  String[] _especies;

  DoRegisterVaccine(Hotel receiver) {
    super(Label.REGISTER_VACCINE, receiver);
    //FIXME add command fields
  }

  @Override
  protected final void execute() throws CommandException {
    try {
      _idVacina = Form.requestString(Prompt.vaccineKey());
      _nomeVacina = Form.requestString(Prompt.vaccineName());
      String idEspecie = Form.requestString(Prompt.listOfSpeciesKeys());
      _especies = idEspecie.split(",");
      _receiver.registarVacina(_idVacina, _nomeVacina, _especies);
      _receiver.foiAlterado(true);
    } catch (DuplicateVaccineKeyExceptionCore e) {
      throw new DuplicateVaccineKeyException(_idVacina);
    } catch (UnknownSpeciesKeyExceptionCore e) {
      throw new UnknownSpeciesKeyException(e.getEspecieId());
    }
  } 
}

