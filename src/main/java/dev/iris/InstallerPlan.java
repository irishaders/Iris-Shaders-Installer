package dev.iris;

public record InstallerPlan(String loader, String mcVersion, String sodiumVersion, String shaderPack) {
    public static InstallerPlan create(String loader, String mcVersion) {
        String normalized = loader.equalsIgnoreCase("neoforge") ? "NeoForge" : "Fabric";
        return new InstallerPlan(normalized, mcVersion, "0.9.2", "Complementary");
    }

    public static void main(String[] args) {
        String loader = args.length > 0 ? args[0] : "fabric";
        String ver = args.length > 1 ? args[1] : "26.3";
        InstallerPlan plan = create(loader, ver);
        System.out.println("Iris-Shaders-Installer 1.11.7 Plan:");
        System.out.println("  Loader : " + plan.loader());
        System.out.println("  Target : Minecraft " + plan.mcVersion());
        System.out.println("  Sodium : " + plan.sodiumVersion());
        System.out.println("  Pack   : " + plan.shaderPack());
    }
}
