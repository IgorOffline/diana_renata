fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_key_down".to_owned(),
        window_width: 1152,
        window_height: 648,
        window_resizable: false,
        fullscreen: false,
        ..Default::default()
    }
}

#[macroquad::main(window_conf)]
async fn main() {
    let gfx_start_time = macroquad::time::get_time();

    loop {
        macroquad::window::clear_background(macroquad::color::DARKBLUE);

        if macroquad::input::is_key_down(macroquad::input::KeyCode::W) {
            println!("gfx_key_down");
        }

        if macroquad::time::get_time() - gfx_start_time >= 8.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
