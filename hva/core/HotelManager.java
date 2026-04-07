package hva.core;

import hva.core.exception.*;
import java.io.*;

// FIXME import classes

/**
 * Class representing the manager of this application. It manages the current
 * zoo hotel.
 **/
public class HotelManager {
  /** The current zoo hotel */ // Should we initialize this field?
  private Estacao _estacaoAtual = new Primavera();
  private Hotel _hotel = new Hotel(_estacaoAtual);
  private String _currentFile;
  

  public void criar() {
    _hotel = new Hotel(_estacaoAtual);
    _currentFile = null;
  }
  
  /**
   * Saves the serialized application's state into the file associated to the current network.
   *
   * @throws FileNotFoundException if for some reason the file cannot be created or opened. 
   * @throws MissingFileAssociationException if the current network does not have a file.
   * @throws IOException if there is some error while serializing the state of the network to disk.
   **/
  public void save(String file, Object obj) throws FileNotFoundException, MissingFileAssociationException, IOException {
      try (ObjectOutputStream obOut =
        new ObjectOutputStream(new FileOutputStream(file))) {
        obOut.writeObject(obj);
      }
      _hotel.foiAlterado(false);
    }


  
  /**
   * Saves the serialized application's state into the specified file. The current network is
   * associated to this file.
   *
   * @param filename the name of the file.
   * @throws FileNotFoundException if for some reason the file cannot be created or opened.
   * @throws MissingFileAssociationException if the current network does not have a file.
   * @throws IOException if there is some error while serializing the state of the network to disk.
   **/
  public void saveAs(String filename) throws FileNotFoundException, MissingFileAssociationException, IOException {
    try (ObjectOutputStream obOut =
      new ObjectOutputStream(new FileOutputStream(filename))) {
      obOut.writeObject(_hotel);
      _currentFile=filename;
    }
    _hotel.foiAlterado(false);
  }
  
  /**
   * @param filename name of the file containing the serialized application's state
   *        to load.
   * @throws UnavailableFileException if the specified file does not exist or there is
   *         an error while processing this file.
   **/
  public void load(String filename) throws UnavailableFileException, ClassNotFoundException, IOException {
    
    File file = new File(filename);
    if (!file.exists()) {
        throw new UnavailableFileException(filename);
    }
    
    ObjectInputStream objIn = null;
      try {
        objIn = new ObjectInputStream(new FileInputStream(filename));
        Object anObject = objIn.readObject();
        _hotel = (Hotel) anObject;
      } finally {
        if (objIn != null) {
          objIn.close();
        }
      }
    }
  
  /**
   * Read text input file and initializes the current zoo hotel (which should be empty)
   * with the domain entitiesi representeed in the import file.
   *
   * @param filename name of the text input file
   * @throws ImportFileException if some error happens during the processing of the
   * import file.
   **/
  public void importFile(String filename) throws ImportFileException {
    try {
      _hotel.importFile(filename);
    } catch (IOException | UnrecognizedEntryException /* FIXME maybe other exceptions */ e) {
      throw new ImportFileException(filename, e);
    } 
  } 
  
  /**
   * Returns the zoo hotel managed by this instance.
   *
   * @return the current zoo hotel
   **/
  public final Hotel getHotel() {
    return _hotel;
  }

  public final String getFile() {
    return _currentFile;
  }

  public boolean getAlterado() {
    return _hotel.getAlterado();
  }

  public void foiAlterado(boolean b) {
    _hotel.foiAlterado(b);
  }

  public String avancaEstacao() {
    _estacaoAtual = _estacaoAtual.getNext();
    return _hotel.avancaEstacao();
  }

  public double getSatisfacaoGlobal() {
    return _hotel.getSatisfacaoGlobal();
  }

}

