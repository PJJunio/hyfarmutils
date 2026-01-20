package com.pjjunio.plugin.hopper;

/**
 * Enum que representa as direções possíveis para a saída do Hopper.
 * Determina para qual lado a "perna" do hopper aponta e para onde os itens
 * serão transferidos.
 */
public enum Direction {
    DOWN(0, -1, 0),
    NORTH(0, 0, -1),
    SOUTH(0, 0, 1),
    EAST(1, 0, 0),
    WEST(-1, 0, 0);

    private final int offsetX;
    private final int offsetY;
    private final int offsetZ;

    Direction(int offsetX, int offsetY, int offsetZ) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.offsetZ = offsetZ;
    }

    public int getOffsetX() {
        return offsetX;
    }

    public int getOffsetY() {
        return offsetY;
    }

    public int getOffsetZ() {
        return offsetZ;
    }

    /**
     * Retorna a direção oposta.
     */
    public Direction getOpposite() {
        return switch (this) {
            case DOWN -> DOWN; // DOWN não tem oposto útil neste contexto
            case NORTH -> SOUTH;
            case SOUTH -> NORTH;
            case EAST -> WEST;
            case WEST -> EAST;
        };
    }

    /**
     * Obtém a direção baseada no nome do estado do bloco.
     */
    public static Direction fromStateName(String stateName) {
        return switch (stateName.toLowerCase()) {
            case "down" -> DOWN;
            case "north" -> NORTH;
            case "south" -> SOUTH;
            case "east" -> EAST;
            case "west" -> WEST;
            default -> DOWN;
        };
    }

    /**
     * Retorna o nome do estado correspondente a esta direção.
     */
    public String getStateName() {
        return switch (this) {
            case DOWN -> "Down";
            case NORTH -> "North";
            case SOUTH -> "South";
            case EAST -> "East";
            case WEST -> "West";
        };
    }
}
