
package Controller;

import Model.Mahasiswa.InterfaceMahasiswa;
import Model.Mahasiswa.MahasiswaDAO;
import Model.Mahasiswa.ModelMahasiswa;
import java.util.List;


public class ControllerMahasiswa {
    InterfaceMahasiswa dao;
    
    public ControllerMahasiswa();
    dao = new MahasiswaDAO();

public List<ModelMahasiswa> searchMahasiswa (String keyword){
return dao.search(keyword);
}
 public void insertMahasiswa (String nama, int nim, int angkatan){
ModelMahasiswa mahasiswa = new ModelMahasiswa();
mahasiswa.setNama(nama);
mahasiswa.setNim(nim);
mahasiswa.setAngkatan(angkatan);

dao.insert(mahasiswa);
}

public void updateMahasiswa(String nama, int nim, int angkatan){
ModelMahasiswa mahasiswa = new ModelMahasiswa();
mahasiswa.setNama(nama);
mahasiswa.setNim(nim);
mahasiswa.setAngkatan(angkatan);

dao.update(mahasiswa);
}

public void deleteMahasiswa(int id){
dao.delete(id)
}
}

