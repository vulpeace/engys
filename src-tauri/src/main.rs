// Prevents additional console window on Windows in release, DO NOT REMOVE!!
#![cfg_attr(not(debug_assertions), windows_subsystem = "windows")]

fn main() {
  // SAFETY: Set WebKit's environment before Tauri starts any threads.
  #[cfg(target_os = "linux")]
  unsafe {
    std::env::set_var("WEBKIT_DISABLE_COMPOSITING_MODE", "1");
  }
  app_lib::run();
}
