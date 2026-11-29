package name.crimsonmoon.world.gen;

public class ModWorldGeneration {
    public static void generateModWorldGeneration() {
        ModOreGeneration.generateOres();

        ModTreeGeneration.generateTrees();

        ModGeodeGeneration.generateGeodes();

    }
}
