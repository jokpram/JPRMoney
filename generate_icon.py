from PIL import Image, ImageDraw, ImageFont
import os

# Create 512x512 image for adaptive icon foreground
W, H = 512, 512
img = Image.new('RGBA', (W, H), (0, 0, 0, 0))
draw = ImageDraw.Draw(img)

try:
    font = ImageFont.truetype("C:\\Windows\\Fonts\\arialbd.ttf", 64)
except IOError:
    font = ImageFont.load_default()

text = "JPRMoney"

try:
    left, top, right, bottom = draw.textbbox((0, 0), text, font=font)
    w = right - left
    h = bottom - top
    x = (W - w) / 2
    y = (H - h) / 2
except AttributeError:
    w, h = draw.textsize(text, font=font)
    x = (W - w) / 2
    y = (H - h) / 2

draw.text((x, y), text, fill="white", font=font)

out_dir = r"c:\KALIADMIN\financeapp\app\src\main\res\drawable"
os.makedirs(out_dir, exist_ok=True)
img.save(os.path.join(out_dir, "ic_launcher_foreground_text.png"))

print("Generated PNG")
