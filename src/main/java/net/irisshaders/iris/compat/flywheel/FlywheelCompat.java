package net.irisshaders.iris.compat.flywheel;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraftforge.fml.loading.LoadingModList;
import net.minecraftforge.fml.loading.moddiscovery.ModFileInfo;

public final class FlywheelCompat {
	public static final boolean LOADED = isFlywheelOneLoaded();

	private static final Int2ObjectMap<String> VERTEX_SOURCES = new Int2ObjectOpenHashMap<>();
	private static final Int2ObjectMap<String> PROGRAM_VERTEX_SOURCES = new Int2ObjectOpenHashMap<>();

	private FlywheelCompat() {
	}

	private static boolean isFlywheelOneLoaded() {
        if (LoadingModList.get().getModFileById("colorwheel") != null) {
            return false;
        }
		ModFileInfo file = LoadingModList.get().getModFileById("flywheel");
		return file != null && file.getMods().stream()
			.anyMatch(mod -> mod.getModId().equals("flywheel") && mod.getVersion().getMajorVersion() >= 1);
	}

	public static void onVertexShaderCompiled(int shader, String source) {
		VERTEX_SOURCES.put(shader, source);
	}

	public static void onProgramLinked(int program, int[] shaders) {
		for (int shader : shaders) {
			String source = VERTEX_SOURCES.get(shader);
			if (source != null) {
				PROGRAM_VERTEX_SOURCES.put(program, source);
				return;
			}
		}
		PROGRAM_VERTEX_SOURCES.remove(program);
	}

	public static String vertexSourceOf(int program) {
		return PROGRAM_VERTEX_SOURCES.get(program);
	}
}
