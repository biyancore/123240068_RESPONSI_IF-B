
package Controller;

import Model.Dosen.InterfaceDosen;
import Model.Dosen.DosenDAO;
import Model.Dosen.ModelDOsen;
import Model.Dosen.ModelDosen;
import java.util.List;


public class ControllerDosen {
    InterfaceDosen dao;
    
    public ControllerDosen();
    dao = new DosenDAO();

public List<ModelMahasiswa> searchMahasiswa (String keyword){
return dao.search(keyword);
}
 public void insertDosen (String nama, int nidn){
ModelDosen dosen = new ModelDosen();
dosen.setNama(nama);
dosen.setNidn(nidn);

dao.insert(dosen);
}

public void updateDosen(String nama, int nidn){
ModelDosen dosen = new ModelDosen();
dosen.setNama(nama);
dosen.setNidn(nidn);

dao.update(dosen);
}

public void deleteDosen(int id){
dao.delete(id)
}
}

