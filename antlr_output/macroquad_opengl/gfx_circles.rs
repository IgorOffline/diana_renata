fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_circles".to_owned(),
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

        macroquad::shapes::draw_circle(
            50.0f32,
            50.0f32,
            20.0f32,
            macroquad::color::Color::from_hex(0xF38BA8),
        );
        macroquad::shapes::draw_circle(
            1102.0f32,
            50.0f32,
            20.0f32,
            macroquad::color::Color::from_hex(0xA6E3A1),
        );
        macroquad::shapes::draw_circle(
            50.0f32,
            598.0f32,
            20.0f32,
            macroquad::color::Color::from_hex(0x89B4FA),
        );
        macroquad::shapes::draw_circle(
            1102.0f32,
            598.0f32,
            20.0f32,
            macroquad::color::Color::from_hex(0xCBA6F7),
        );

        if macroquad::time::get_time() - gfx_start_time >= 6.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
