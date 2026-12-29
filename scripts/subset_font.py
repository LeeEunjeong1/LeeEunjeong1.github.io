"""Noto Sans KR 원본에서 포트폴리오에 필요한 글자만 남긴다.

사용법: python scripts/subset_font.py <원본.ttf> <결과.ttf>   (fonttools 필요)
KS X 1001 상용 한글 2,350자, 영문, 기호와 소스에서 쓰는 글자를 포함하며 굵기 축은 유지한다.
"""
import sys
from pathlib import Path

from fontTools import subset

ROOT = Path(__file__).resolve().parent.parent


def ks_hangul():
    for lead in range(0xB0, 0xC9):
        for trail in range(0xA1, 0xFF):
            yield ord(bytes([lead, trail]).decode("euc-kr"))


def source_characters():
    for path in ROOT.glob("**/src/**/*.kt"):
        if "build" not in path.relative_to(ROOT).parts:
            yield from (ord(char) for char in path.read_text(encoding="utf-8") if char.isprintable())


def main(source, target):
    ranges = [(0x20, 0x7E), (0xA0, 0xFF), (0x2010, 0x205E), (0x2190, 0x2199), (0x3000, 0x3017), (0x3131, 0x318E), (0xFF01, 0xFF5E)]
    wanted = {code for start, end in ranges for code in range(start, end + 1)}
    required = set(source_characters())
    wanted |= set(ks_hangul()) | required | {0x20A9, 0x2122, 0x2713}

    options = subset.Options()
    options.layout_features = [f for f in options.layout_features if f not in ("vert", "vrt2", "vkrn")]
    options.drop_tables += ["vhea", "vmtx"]
    font = subset.load_font(source, options)
    missing = sorted(required - set(font.getBestCmap()))
    if missing:
        sys.exit("원본 폰트에 없는 글자: " + "".join(map(chr, missing)))
    subsetter = subset.Subsetter(options)
    subsetter.populate(unicodes=wanted)
    subsetter.subset(font)
    subset.save_font(font, target, options)


if __name__ == "__main__":
    main(*sys.argv[1:])
