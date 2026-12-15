fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_basic".to_owned(),
        window_width: 1152,
        window_height: 648,
        window_resizable: false,
        fullscreen: false,
        ..Default::default()
    }
}

#[macroquad::main(window_conf)]
async fn main() {
    let number = 10i32;
    let gfx_start_time = macroquad::time::get_time();

    loop {
        macroquad::window::clear_background(macroquad::color::DARKBLUE);

        if macroquad::time::get_time() - gfx_start_time >= 1.250 {
            println!("{}", number);
            break;
        }

        macroquad::window::next_frame().await;
    }
}
