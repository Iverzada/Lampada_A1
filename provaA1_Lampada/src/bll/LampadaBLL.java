package bll;

import dal.LampadaDAL;
import dto.LampadaDTO;
import java.sql.SQLException;
import java.util.List;

public class LampadaBLL {
    
    private LampadaDAL dal;

    public LampadaBLL() {
        this.dal = new LampadaDAL();
    }

    public void cadastrarLampada(LampadaDTO lampada) throws Exception {
        if (lampada.getLamFabricante() == null || lampada.getLamFabricante().trim().isEmpty()) {
            throw new Exception("O campo fabricante é obrigatório e não pode estar vazio.");
        }
        if (lampada.getLamModelo() == null || lampada.getLamModelo().trim().isEmpty()) {
            throw new Exception("O campo modelo é obrigatório e não pode estar vazio.");
        }
        
        dal.inserir(lampada);
    }

    public List<LampadaDTO> listarLampadas() throws SQLException {
        return dal.listar();
    }

    public void atualizarLampada(LampadaDTO lampada) throws Exception {
        if (lampada.getLamID() <= 0) {
            throw new Exception("ID inválido para atualização.");
        }
        dal.atualizar(lampada);
    }

    public void excluirLampada(int id) throws Exception {
        if (id <= 0) {
            throw new Exception("ID inválido para exclusão.");
        }
        dal.excluir(id);
    }
}