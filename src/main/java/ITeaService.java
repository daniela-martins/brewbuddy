import java.util.List;
import java.util.UUID;

public interface ITeaService {

    Tea addTea(Tea tea);

    Tea getTeaById(UUID id);

    List<Tea> getAllTeas();

    Tea updateTea(Tea tea);

    void deleteTea(UUID id);

}
