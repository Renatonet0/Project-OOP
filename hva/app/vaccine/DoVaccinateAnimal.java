package hva.app.vaccine;

import hva.app.exception.UnknownAnimalKeyException;
import hva.app.exception.UnknownVaccineKeyException;
import hva.app.exception.UnknownVeterinarianKeyException;
import hva.app.exception.VeterinarianNotAuthorizedException;
import hva.core.Hotel;
import hva.core.exception.UnknownAnimalKeyExceptionCore;
import hva.core.exception.UnknownVaccineKeyExceptionCore;
import hva.core.exception.UnknownVeterinarianKeyExceptionCore;
import hva.core.exception.VeterinarianNotAuthorizedExceptionCore;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;
//FIXME add more imports if needed

/**
 * Vaccinate by a given veterinarian a given animal with a given vaccine.
 **/
class DoVaccinateAnimal extends Command<Hotel> {

  String _idVacina;
  String _idVeterinario;
  String _idAnimal;

  DoVaccinateAnimal(Hotel receiver) {
    super(Label.VACCINATE_ANIMAL, receiver);
    //FIXME add command fields
  }

  @Override
  protected final void execute() throws CommandException {
    try {
      _idVacina = Form.requestString(Prompt.vaccineKey());
      _idVeterinario = Form.requestString(Prompt.veterinarianKey());
      _idAnimal = Form.requestString(hva.app.animal.Prompt.animalKey());

      if(_receiver.vacinarAnimal(_idVacina, _idVeterinario, _idAnimal)) {
        _display.addLine(Message.wrongVaccine(_idVacina, _idAnimal));
        _display.display();
        }
        
      _receiver.foiAlterado(true);
    } catch (UnknownVeterinarianKeyExceptionCore e) {
      throw new UnknownVeterinarianKeyException(_idVeterinario);
    } catch (UnknownVaccineKeyExceptionCore e) {
      throw new UnknownVaccineKeyException(_idVacina);
    } catch (VeterinarianNotAuthorizedExceptionCore e) {
      throw new VeterinarianNotAuthorizedException(_idVeterinario,e.getIdEspecie());
    } catch (UnknownAnimalKeyExceptionCore e) {
      throw new UnknownAnimalKeyException(_idAnimal);
    }
  
  }
}
