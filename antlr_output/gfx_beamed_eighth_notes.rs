fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_beamed_eighth_notes".to_owned(),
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

        macroquad::shapes::draw_ellipse(
            564.0f32,
            324.0f32,
            6.98f32,
            4.39f32,
            332.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_rectangle(
            569.28f32,
            290.51f32,
            1.22f32,
            31.61f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_ellipse(
            588.0f32,
            324.0f32,
            6.98f32,
            4.39f32,
            332.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_rectangle(
            593.28f32,
            290.51f32,
            1.22f32,
            31.61f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_rectangle(
            569.28f32,
            290.51f32,
            25.22f32,
            4.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );

        if macroquad::time::get_time() - gfx_start_time >= 6.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
