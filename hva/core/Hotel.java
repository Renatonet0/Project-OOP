package hva.core;

import hva.core.exception.*;
import java.io.*;
import java.util.*;
// FIXME import classes

public class Hotel implements Serializable {

  @Serial
  private static final long serialVersionUID = 202407081733L;
  private boolean _alterado;
  private HashMap<String,Especies> _especies;
  private HashMap<String,Habitats> _habitats;
  private HashMap<String,Arvores> _arvores;
  private HashMap<String,Funcionarios> _funcionarios;
  private HashMap<String,Vacinas> _vacinas;
  private List<Registo> _registos;
  private Estacao _estacaoAtual;
  
  public Hotel(Estacao estacao) {
    _especies = new HashMap<>();
    _habitats = new HashMap<>();
    _arvores = new HashMap<>();
    _funcionarios = new HashMap<>();
    _vacinas = new HashMap<>();
    _registos = new ArrayList<Registo>();
    _alterado = false;
    _estacaoAtual = estacao;
    
  }

  public String avancaEstacao() {
    _estacaoAtual = _estacaoAtual.getNext();
    for (Arvores arvore: _arvores.values()) {
      arvore.avancaEstacao();
    }
    return _estacaoAtual.estacaoAtual();
  }

  public double getSatisfacaoGlobal() {
    double satisfacaoGlobal = 0;
    for (Especies esp: _especies.values()) {
      satisfacaoGlobal += esp.calculaSatisfacaoAnimais();
    }
    for (Funcionarios func: _funcionarios.values()) {
      satisfacaoGlobal += func.calculaSatisfacao();
    }
    return satisfacaoGlobal;
  }
//   ------------------------------------ Animais ---------------------------------------------   \\

 //metodo utilizado para registar um animal
  public void registarAnimal(String idAnimal, String nomeAnimal, String idEspecie, String idHabitat) throws DuplicateAnimalKeyExceptionCore, UnknownHabitatKeyExceptionCore, UnknownSpeciesKeyExceptionCore {
    //se o animal for repetido dar throw a DuplicateAnimalKeyExceptionCore
    if (verificaExistenciaAnimal(idAnimal)!=null) {
      throw new DuplicateAnimalKeyExceptionCore(idAnimal);
    }
    //se o habitat nao existir dar  throw UnknownHabitatKeyExceptionCore
    if (!_habitats.containsKey(idHabitat.toLowerCase())) {
      throw new UnknownHabitatKeyExceptionCore(idHabitat);
    }
    //se a especie nao existir dar throw UnknownHabitatKeyExceptionCore
    if (!verificaExistenciaEspecie(idEspecie)) {
      throw new UnknownSpeciesKeyExceptionCore(idEspecie);
    }
    //criacao do animal
    Habitats habitat = _habitats.get(idHabitat.toLowerCase());
    Especies especie = _especies.get(idEspecie.toLowerCase());
    Animais animal = new Animais(idAnimal, nomeAnimal, especie, habitat);
    especie.adicionarAnimal(animal);
    habitat.adicionarAnimal(animal);
  }

//devolve uma lista com todas as informacoes dosanimais
  public List<String> vizualizarTodosAnimais() {
    List<String> info = new ArrayList<>();

    //adiciona ao array info a informacao de cada animal
    for (Especies especie: _especies.values()) {
      info.addAll(especie.getInfoAnimais());
    }
    //ordenar os mesmos por id
    info.sort(new OrdenaID() {});
    return info;
  }

  //transferir animal para outro habitat
  public void transferirAnimalHabitat(String idAnimal, String idHabitat) throws UnknownAnimalKeyExceptionCore, UnknownHabitatKeyExceptionCore{
    //caso de o habitat nao existir
    if (!_habitats.containsKey(idHabitat.toLowerCase()))  {
      throw new UnknownHabitatKeyExceptionCore(idHabitat);
    }
    // verifica que o animal existe
    if (verificaExistenciaAnimal(idAnimal)==null) {
      throw new UnknownAnimalKeyExceptionCore(idAnimal);
    }

    //habitat onde se vai colocar o animal
    Habitats newHabitat = _habitats.get(idHabitat.toLowerCase());
    
    // percorre os habitats a procura do animal
    //quando encontrado remover do habitat e adiconar ao novo habitat mudado no Animal o habitat
    for (String id: _habitats.keySet()) {
      Habitats habitat = _habitats.get(id);
      Animais animal = habitat.contemAnimal(idAnimal);
      if (animal != null) {
        habitat.removerAnimal(idAnimal);
        newHabitat.adicionarAnimal(animal);
        animal.setHabitat(newHabitat);
        break;
      }
    }
  }

  //verificar a existencia do animal, returns true or false
  public Animais verificaExistenciaAnimal(String idAnimal) {
    //caso  o animal esteja presente em algum dos hashmaps na classe Especies dar return true
    for (String id : _especies.keySet()) {
      if (_especies.get(id).contemAnimal(idAnimal)) {
        return (_especies.get(id)).getAnimal(idAnimal);
      } 
    }
    //se nao se verificar a sua existencia
    return null;
  }


  public double calculaSatisfacaoAnimal(String idAnimal) throws UnknownAnimalKeyExceptionCore {
    Animais animal = verificaExistenciaAnimal(idAnimal);
    if(animal==null) {
      throw new UnknownAnimalKeyExceptionCore(idAnimal);
    }
    return animal.calculaSatisfacao();
  }



//   ------------------------------------ Funcionarios ---------------------------------------------   \\

    //metodo utilizado para registar um novo funcionario
  public void registarFuncionario(String idFuncionario, String nome, String tipo) throws DuplicateEmployeeKeyExceptionCore {
    //caso o id ja exista dar throw a DuplicateEmployeeKeyExceptionCore
    if (_funcionarios.containsKey(idFuncionario.toLowerCase())) {
      throw new DuplicateEmployeeKeyExceptionCore(idFuncionario);
    }
    //se o tipo funcionario seja do tipo VET criar um veterinario e adicionar ao hashmap
    if (tipo.equals("VET")) {
      Veterinarios veterinario = new Veterinarios(idFuncionario, nome, this);
      veterinario.setSatisfacao(new SatisfacaoVet(veterinario));
      _funcionarios.put(idFuncionario.toLowerCase(), veterinario);
    }
    //se o tipo funcionario seja do tipo TRT criar um tratador e adicionar ao hashmap
    if (tipo.equals("TRT")) {
      Tratadores tratador = new Tratadores(idFuncionario, nome, this);
      tratador.setSatisfacao(new SatisfacaoTrat(tratador));
      _funcionarios.put(idFuncionario.toLowerCase(), tratador);
    }
  }


  //devolve uma lista com todas as informacoes dos funcionarios
  public List<String> vizualizarTodosFuncionarios() {
    List<String> info = new ArrayList<>();

    //adiciona ao array info a informacao de cada funcionario
    for (Funcionarios funcionario : _funcionarios.values()) {
      info.add(funcionario.toString());
    }
    //dar sort a lista info
    info.sort(new OrdenaID() {});
    return info;
  }

  //atribuir responsabilidade aos funcionarios
  public void adicionarResponsabilidade(String idFuncionario, String idResp) throws UnknownEmployeeKeyExceptionCore, NoResponsibilityExceptionCore {
    //se o funcionario nao existir dar throw a UnknownEmployeeKeyExceptionCore
    if (!_funcionarios.containsKey(idFuncionario.toLowerCase())) {
      throw new UnknownEmployeeKeyExceptionCore(idFuncionario);
    }
    //apartir do id obter o funcionario 
    Funcionarios funcionario = _funcionarios.get(idFuncionario.toLowerCase());
    
      //adicionar o habitat ao hashmap dos habitats que o tratador cuida
      funcionario.atribuirResponsabilidade(idResp);
  }

  //removerResponsabilidade de funcionario
  public void removerResponsabilidade(String idFuncionario, String idResp) throws UnknownEmployeeKeyExceptionCore, NoResponsibilityExceptionCore {
   
    //se o funcionario nao existir 
    if (!_funcionarios.containsKey(idFuncionario.toLowerCase())) {
      throw new UnknownEmployeeKeyExceptionCore(idFuncionario);
    }

    //funcionario 
    Funcionarios funcionario = _funcionarios.get(idFuncionario.toLowerCase());
    
    //remover responsabilidade do funcionario
    funcionario.removerResponsabilidade(idResp);
  }
  

  public double calculaSatisfacaoFuncionario(String idFuncionario) throws UnknownEmployeeKeyExceptionCore {
    if (!_funcionarios.containsKey(idFuncionario.toLowerCase())) {
      throw new UnknownEmployeeKeyExceptionCore(idFuncionario);
    }
    //apartir do id obter o funcionario 
    Funcionarios funcionario = _funcionarios.get(idFuncionario.toLowerCase());
    return funcionario.calculaSatisfacao();
  }

//   ------------------------------------ Habitats ---------------------------------------------   \\

  //metodo utilizado para registar um habitat, da return ao habitat registado
  public Habitats registarHabitat(String idHabitat, String nomeHabitat, int area) throws DuplicateHabitatKeyExceptionCore {
    //ira ser necessario verificar que o idhabitat nao existe//
    if (_habitats.containsKey(idHabitat.toLowerCase())) { 
      throw new DuplicateHabitatKeyExceptionCore(idHabitat);
    }
    //cria habitat e adiciona ao hashMap
    Habitats habitat = new Habitats(idHabitat, nomeHabitat, area);
    _habitats.put(idHabitat.toLowerCase(),habitat);
    return habitat;
  }

  //devolve uma lista com todas as informacoes dos habitats
  public List<String> vizualizarTodosHabitats() {
    List<String> info = new ArrayList<>();
    List<String> habitats = new ArrayList<>();

    //adiciona ao array info a informacao de cada habitat
    //se o habitat tiver arvores adiciona a lista as informacoes das arvores
    for (Habitats habitat : _habitats.values()) {
      habitats.add(habitat.getIdHabitat());
      habitats.sort(new Ordena() {});
    }

    for (String idHab: habitats) {
      Habitats hab = _habitats.get(idHab.toLowerCase());
      info.add(hab.toString());
      if (hab.getNumeroArvores() != 0) {
        info.addAll(hab.getInfoArvores());
      }
    }
    //dar sort a lista de habitats
    return info;
  }

  //metodo utilizado para registar uma arvore, devolve a arvore registada
  public Arvores registarArvore(String idArvore, String nome, String tipo, int idade, int dbLimpeza) throws DuplicateTreeKeyExceptionCore {
    //se o id da arvore for repetido damos throw a DuplicateTreeKeyExceptionCore
    if (_arvores.containsKey(idArvore.toLowerCase())) {
      throw new DuplicateTreeKeyExceptionCore(idArvore);
    }

    // criacao de uma nova arvore
    if (tipo.equals("CADUCA")) {
      Arvores arvore = new ArvoreCaduca(idArvore, nome, idade, dbLimpeza, _estacaoAtual.getEstacaoCaduca());
      _arvores.put(idArvore.toLowerCase(), arvore);
      return arvore;
    } 
    Arvores arvore = new ArvorePerene(idArvore, nome, idade, dbLimpeza, _estacaoAtual.getEstacaoPerene());
    _arvores.put(idArvore.toLowerCase(), arvore);
    return arvore;
  }

  //metodo utilizado para plantar arvores
  public void plantarArvore(Arvores arvore, String idHabitat) throws DuplicateTreeKeyExceptionCore, UnknownHabitatKeyExceptionCore {
    //caso o habitat nao exista
    if (!_habitats.containsKey(idHabitat.toLowerCase())) {
      throw new UnknownHabitatKeyExceptionCore(idHabitat);
    }
    //plantar arvore no habitat
    Habitats habitat = _habitats.get(idHabitat.toLowerCase());
    habitat.plantarArvore(arvore);
  }

  //metodo utilizado para mudar are de um habitat
  public void mudarArea(String idHabitat, int novaArea) throws UnknownHabitatKeyExceptionCore {
    
    // caso o habitat nao exista
    if (!_habitats.containsKey(idHabitat.toLowerCase()))  {
      throw new UnknownHabitatKeyExceptionCore(idHabitat);
    }
    //alterar a area do habitat
    Habitats habitat = _habitats.get(idHabitat.toLowerCase());
    habitat.setArea(novaArea);
  }

  //metodo utilizado para alterar a influencia de um habitat sobre uma especie
  public void alterarInfluenciaHabitat(String idHabitat, String idEspecie, int influencia) throws UnknownHabitatKeyExceptionCore, UnknownSpeciesKeyExceptionCore {
      
    //caso o habitat nao exista 
      if (!_habitats.containsKey(idHabitat.toLowerCase())) {
        throw new UnknownHabitatKeyExceptionCore(idHabitat);
      }

      // caso a especie nao exista
      if (!_especies.containsKey(idEspecie.toLowerCase())) {
        throw new UnknownSpeciesKeyExceptionCore(idEspecie);
      }

      //alterar a influencia do habitat na especie
      Habitats habitat = _habitats.get(idHabitat.toLowerCase());
      habitat.alterarInfluenciaHabitat(idEspecie, influencia);
    }


  public List<String> visualizarArvoresHabitat(String idHabitat) throws UnknownHabitatKeyExceptionCore {
    if (!_habitats.containsKey(idHabitat.toLowerCase())) {
      throw new UnknownHabitatKeyExceptionCore(idHabitat);
    }
    Habitats habitat = _habitats.get(idHabitat.toLowerCase());
    return habitat.getInfoArvores();
  }
  


//   ------------------------------------ Especies ---------------------------------------------   \\

  //metodo utilizado para registar uma especie
  public void registarEspecie(String idEspecie, String nome) throws DuplicateSpeciesNameExceptionCore {
    
    
    for (String id : _especies.keySet()) {
      //caso o id ja exista dar throw a DuplicateSpeciesKeyExceptionCore
      if (_especies.get(id).getNomeEspecie().equals(nome)) {
        throw new DuplicateSpeciesNameExceptionCore(idEspecie);
      }
    }
    //criacao da nova especie
    Especies especie = new Especies(idEspecie, nome);
    
    _especies.put(idEspecie.toLowerCase(), especie);
  }

  //metodo para verificar a existencia da especie caso exista da return true vice versa
  public boolean verificaExistenciaEspecie(String idEspecie) {
    return _especies.containsKey(idEspecie.toLowerCase());
  }



//   ------------------------------------ Vacinas ---------------------------------------------   \\

  //metodo utilizado para registar uma vacina
  public void registarVacina(String idVacina, String nomeVacina, String[] especies) throws DuplicateVaccineKeyExceptionCore, UnknownSpeciesKeyExceptionCore {
    //se a vacina ja existir dar throw a DuplicateVaccineKeyExceptionCore
    if(_vacinas.containsKey(idVacina.toLowerCase())) {
      throw new DuplicateVaccineKeyExceptionCore(idVacina);
    }
    List<String> idEspecies = new ArrayList<>();
    //especie a que pode ser atribuida a vacina nao existe, dar throw a UnknownSpeciesKeyExceptionCore
    for (String id: especies) {
      if(!verificaExistenciaEspecie(id)) {
        throw new UnknownSpeciesKeyExceptionCore(id);
      }
      
      String idEsp = (_especies.get(id.toLowerCase())).getIdEspecie();
      idEspecies.add(idEsp);
    }
    //criar vacina e adicionar a mesma ao hashmap das vacinas
    Vacinas vacina = new Vacinas(idVacina, nomeVacina, idEspecies);
    _vacinas.put(idVacina.toLowerCase(), vacina);
  }

  //devolve uma lista com todas as informacoes das vacinas
  public List<String> vizualizarTodasVacinas() {
    List<String> info = new ArrayList<>();

    //adiciona ao array info a informacao de cada vacina
    for (Vacinas vacina : _vacinas.values()) {
      info.add(vacina.toString());
    }
    //dar sort a lista de vacinas
    info.sort(new OrdenaID() {});
    return info;
  }

  //metodo utilizado para vacinar o animal
  public boolean vacinarAnimal(String idVacina, String idVeterinario, String idAnimal) throws UnknownVeterinarianKeyExceptionCore, UnknownVaccineKeyExceptionCore, VeterinarianNotAuthorizedExceptionCore, UnknownAnimalKeyExceptionCore {
    
    boolean wrongVac = false;

    // caso o veterinario nao exista
    if(!_funcionarios.containsKey(idVeterinario.toLowerCase())) {
      throw new UnknownVeterinarianKeyExceptionCore(idVeterinario);
    }

    //caso o funcionario nao seja do tipo veterinario
    if (!(_funcionarios.get(idVeterinario.toLowerCase()) instanceof Veterinarios)) {
      throw new UnknownVeterinarianKeyExceptionCore(idVeterinario);
    }

    Veterinarios vet = (Veterinarios) _funcionarios.get(idVeterinario.toLowerCase());

    //caso a vacina nao exista
    if (!_vacinas.containsKey(idVacina.toLowerCase())) {
      throw new UnknownVaccineKeyExceptionCore(idVacina);
    }

    Vacinas vacina = _vacinas.get(idVacina.toLowerCase());

    //verificar a existencia do animal
    Animais animal = verificaExistenciaAnimal(idAnimal);
    //caso nao exista
    if (animal == null) {
      throw new UnknownAnimalKeyExceptionCore(idAnimal);
    }
    // caso o veterinario nao tenha auturizasao para vacinar o animal
    if (!(vet.contemId(animal.getIdEspecie()))) {
      throw new VeterinarianNotAuthorizedExceptionCore(idVeterinario, verificaExistenciaAnimal(idAnimal).getIdEspecie());
    }
    //mudar o valor de wrongVac para true caso o animal nao pertenca aos animais que podem ser vacinados pela vacina
    if (!vacina.getEspeciesVacina().contains(animal.getIdEspecie())) {
      wrongVac = true;
    }
    
    // calcula dano
    int dano = calculaDano(animal.getIdEspecie(), idVacina);

    //adcionar ao historico de vacinacao do animal
    animal.addHistorico(dano,wrongVac);
    
    if (dano == 0) {
      Registo registo = new RegistoNormal(idVacina, idVeterinario, animal.getIdEspecie(), idAnimal);
      _registos.add(registo);
      animal.addRegisto(registo);
      vet.addRegisto(registo);
      vacina.adicionaAplicaCao();

      return wrongVac;
    } 
      
    Registo registo = new RegistoErro(idVacina, idVeterinario, animal.getIdEspecie(), idAnimal); 
    _registos.add(registo);
    animal.addRegisto(registo);
    vet.addRegisto(registo);
    vacina.adicionaAplicaCao();

    return wrongVac;
  }


  public int calculaDano(String idEspecie, String idVacina) {
    
    int erro = 0;
    List<String> especies = (_vacinas.get(idVacina.toLowerCase()).getEspeciesVacina());

    String nomeEsp1 = (_especies.get(idEspecie.toLowerCase())).getNomeEspecie();

    for (String esp: especies) {

      int erroTemp = 0;

      String nomeEsp2 = (_especies.get(esp.toLowerCase())).getNomeEspecie();
      erroTemp+=Math.max(nomeEsp1.length(),nomeEsp2.length());
      
      HashMap<Character, Integer> mapaCaracteres = new HashMap<>();
      
      for (char c : nomeEsp1.toCharArray()) {
          mapaCaracteres.put(c, mapaCaracteres.getOrDefault(c, 0) + 1);
      }

      for (char c : nomeEsp2.toCharArray()) {
        if (mapaCaracteres.containsKey(c) && mapaCaracteres.get(c) > 0) {
          erroTemp--;
          mapaCaracteres.put(c, mapaCaracteres.get(c) - 1);
        }
      }
      if (erroTemp > erro) {
        erro = erroTemp;
      }
    }
    return erro;
  }


  public List<String> vizualizarRegistroVacinas() {
    List<String> info = new ArrayList<>();

    for (Registo registo: _registos) {
      info.add(registo.toString());
    }
    return info;
  }
  


//   ------------------------------------ Consultas ----------------------------------------------   \\

  public List<String> vizualizarTodosAnimaisHabitat(String  idHabitat) throws UnknownHabitatKeyExceptionCore{
    if(!_habitats.containsKey(idHabitat.toLowerCase())) {
      throw new UnknownHabitatKeyExceptionCore(idHabitat);
    }
    return _habitats.get(idHabitat.toLowerCase()).getInfoAnimaisHabitat();
  }


  public List<String> visualizarVacinacaoVeterinario(String idVeterinario) throws UnknownVeterinarianKeyExceptionCore{
    if(!_funcionarios.containsKey(idVeterinario.toLowerCase())) {
      throw new UnknownVeterinarianKeyExceptionCore(idVeterinario);
    }
    //caso o funcionario nao seja do tipo veterinario
    if (!(_funcionarios.get(idVeterinario.toLowerCase()) instanceof Veterinarios)) {
      throw new UnknownVeterinarianKeyExceptionCore(idVeterinario);
    }

    Veterinarios vet = (Veterinarios) _funcionarios.get(idVeterinario.toLowerCase());

    return vet.getRegisto();
  }


  public List<String> visualizarVacinacaoAnimal(String idAnimal) throws UnknownAnimalKeyExceptionCore {
    Animais animal = verificaExistenciaAnimal(idAnimal);
    if(animal==null) {
      throw new UnknownAnimalKeyExceptionCore(idAnimal);
    }

    return animal.getRegisto();
  }


  public List<String> visualizarVacinacaoErronea() {
    List<String> info = new ArrayList<>();

    for(Registo registo: _registos) {
      if (registo.isErro()) {
        info.add(registo.toString());
      }
    }
    return info;
  }



//   ------------------------------------------------------------------------------------------------------------------   \\

  //obter arvore apartir do seu id
  public Arvores getArvore(String idArvore) throws UnknownTreeKeyExceptionCore{
    //caso a arvore nao existir dar throw a UnknownTreeKeyExceptionCore
    if (!_arvores.containsKey(idArvore.toLowerCase())) {
      throw new UnknownTreeKeyExceptionCore(idArvore);
    }
    //devolve a arvore do respetivo id dado
    return _arvores.get(idArvore.toLowerCase());
  }

  //indica se o hotel foi alterado(true se foi alterado)
  public void foiAlterado(boolean b) {
    _alterado = b;
  }

  //verifica se o hotel foi alterado
  public boolean getAlterado() {
    return _alterado;
  }

  public Especies getEspecie(String idEspecie) {
    if (_especies.containsKey(idEspecie.toLowerCase())) {
      return _especies.get(idEspecie.toLowerCase());
    }
    return null;
  }

  public Habitats getHabitat(String idHabitat) {
    if (_habitats.containsKey(idHabitat.toLowerCase())) {
      return _habitats.get(idHabitat.toLowerCase());
    }
    return null;
  }

//   ------------------------------------------------------------------------------------------------------------------   \\

  /**
   * Read text input file and create corresponding domain entities.
   * 
   * @param filename name of the text input file
   * @throws UnrecognizedEntryException if some entry is not correct
   * @throws IOException if there is an IO erro while processing the text file
   **/
  public void importFile(String fileName) throws UnrecognizedEntryException, IOException {
    Parser parser = new Parser(this);
    parser.parseFile(fileName);
    }

}