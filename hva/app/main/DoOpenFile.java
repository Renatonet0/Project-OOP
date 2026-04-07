package hva.app.main;

import hva.core.HotelManager;
import hva.app.exception.FileOpenFailedException;
import hva.core.exception.UnavailableFileException;
import java.io.IOException;
import java.lang.ClassNotFoundException;
import pt.tecnico.uilib.forms.Form;
import pt.tecnico.uilib.menus.Command;
import pt.tecnico.uilib.menus.CommandException;

/**
 * Command to open a file.
 */
class DoOpenFile extends Command<HotelManager> {
  DoOpenFile(HotelManager receiver) {
    super(Label.OPEN_FILE, receiver);
  }

  @Override
  protected final void execute() throws CommandException {

    if (_receiver.getAlterado()) {
      if (Form.confirm(Prompt.saveBeforeExit())) {
        new DoSaveFile(_receiver).execute();
      }
      _receiver.foiAlterado(false);
    }

    try {
      String fileName = Form.requestString(Prompt.openFile());
      _receiver.load(fileName);
    } catch (UnavailableFileException | ClassNotFoundException | IOException efe) {
      throw new FileOpenFailedException(efe);
    }
  }
}
