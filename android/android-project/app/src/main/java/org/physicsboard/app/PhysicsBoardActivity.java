package org.physicsboard.app;

import org.libsdl.app.SDLActivity;

public class PhysicsBoardActivity extends SDLActivity {
	@Override
	protected String[] getLibraries() {
		return new String[] { "SDL2", "PhysicsBoard" };
	}
}
