fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_whole_note".to_owned(),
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
            576.0f32,
            324.0f32,
            8.6f32,
            4.6f32,
            0.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_ellipse(
            576.0f32,
            324.0f32,
            3.6f32,
            2.5f32,
            50.0f32,
            macroquad::color::Color::from_hex(0x0052AB),
        );

        if macroquad::time::get_time() - gfx_start_time >= 6.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
