package hva.app.main;

import hva.core.HotelManager;
import hva.core.exception.MissingFileAssociationException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

import java.io.IOException;
// FIXME add more imports if needed

/**
 * Save to file under current name (if unnamed, query for name).
 */
class DoSaveFile extends Command<HotelManager> {
  DoSaveFile(HotelManager receiver) {
    super(Label.SAVE_FILE, receiver, r -> r.getHotel() != null);
  }

  @Override
  protected final void execute() throws CommandException {

    if (_receiver.getFile() == null) {
      String fileName = Form.requestString(Prompt.newSaveAs());
      try {
        _receiver.saveAs(fileName);
        _receiver.foiAlterado(false);
      } catch (MissingFileAssociationException | IOException e) {
        e.printStackTrace();
      }
    } else {
      try {
        _receiver.save(_receiver.getFile(),_receiver.getHotel());
        _receiver.foiAlterado(false);
      } catch (MissingFileAssociationException | IOException e) {
        e.printStackTrace();
      }
    }
  }
}
