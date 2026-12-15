fn window_conf() -> macroquad::window::Conf {
    macroquad::window::Conf {
        window_title: "gfx_triangles_lines".to_owned(),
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

        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(30.0f32, 30.0f32),
            macroquad::math::Vec2::new(90.0f32, 30.0f32),
            macroquad::math::Vec2::new(30.0f32, 70.0f32),
            macroquad::color::Color::from_hex(0xF38BA8),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(1122.0f32, 30.0f32),
            macroquad::math::Vec2::new(1062.0f32, 30.0f32),
            macroquad::math::Vec2::new(1122.0f32, 70.0f32),
            macroquad::color::Color::from_hex(0xA6E3A1),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(30.0f32, 618.0f32),
            macroquad::math::Vec2::new(90.0f32, 618.0f32),
            macroquad::math::Vec2::new(30.0f32, 578.0f32),
            macroquad::color::Color::from_hex(0x89B4FA),
        );
        macroquad::shapes::draw_triangle(
            macroquad::math::Vec2::new(1122.0f32, 618.0f32),
            macroquad::math::Vec2::new(1062.0f32, 618.0f32),
            macroquad::math::Vec2::new(1122.0f32, 578.0f32),
            macroquad::color::Color::from_hex(0xCBA6F7),
        );
        macroquad::shapes::draw_line(
            90.0f32,
            70.0f32,
            1062.0f32,
            578.0f32,
            2.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );
        macroquad::shapes::draw_line(
            1062.0f32,
            70.0f32,
            90.0f32,
            578.0f32,
            2.0f32,
            macroquad::color::Color::from_hex(0xCDD6F4),
        );

        if macroquad::time::get_time() - gfx_start_time >= 6.250 {
            break;
        }

        macroquad::window::next_frame().await;
    }
}
