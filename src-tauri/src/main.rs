// Prevents additional console window on Windows in release, DO NOT REMOVE!!
#![cfg_attr(not(debug_assertions), windows_subsystem = "windows")]

fn main() {
  // SAFETY: Set rendering options before Tauri starts any threads.
  #[cfg(target_os = "linux")]
  unsafe {
    // Keep compositing available while using Mesa software rendering.
    std::env::set_var("LIBGL_ALWAYS_SOFTWARE", "1");
    std::env::set_var("WEBKIT_DISABLE_DMABUF_RENDERER", "1");
  }
  app_lib::run();
}
