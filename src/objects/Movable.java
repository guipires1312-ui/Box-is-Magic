package objects;

import pt.iscte.poo.utils.Direction;

public interface Movable {
    // Move o objeto na direcao indicada
    public void move(Direction d);

    // Indica se o objeto pode ser movido
    public boolean isMovable();

}