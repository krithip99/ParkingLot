package Repository;

import Entity.Operator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import Exception.OperatorNotFoundException;

public class OperatorRepository implements Repository<Operator> {
    private final HashMap<Integer, Operator> operators;
    private static int id = 1;
    public OperatorRepository(){
        operators = new HashMap<>();
    }

    @Override
    public Operator save(Operator operator) {
        if(!operators.containsKey(operator.getId())){
            operator.setId(id++);
        }
        operators.put(operator.getId(), operator);
        return operator;
    }

    @Override
    public Operator getById(int id) {
        if(operators.containsKey(id)){
            return operators.get(id);
        }
        throw new OperatorNotFoundException("Operator with id " + id + " not found");
    }

    @Override
    public List<Operator> getAll() {
        return new ArrayList<>(operators.values());
    }
}
