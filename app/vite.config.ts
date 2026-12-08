import { defineConfig } from 'vite';

// base './' so the same build runs from a web server, inside Capacitor (iOS/Android) and as a desktop wrapper.
export default defineConfig({ base: './', build: { target: 'es2020', outDir: 'dist' } });
