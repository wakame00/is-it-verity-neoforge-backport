# Is It VERITY???

Mod based on videos by [NathanLive](https://www.youtube.com/channel/UCxhU6cKU08wh5rX7ekqQDKQ) and [CubixTube](https://www.youtube.com/channel/UCZ9Jaw5DoU5FnsHmmByk1Ig)


Cubix and Nathan Video Example: https://youtu.be/32nPJGbpOqA



## DISCLAIMER:
This mod adds nothing other than blocks, no new functionality is added, for example:
- Veritys do NOTHING
- Wordle is NOT automatic, you have to do it yourself.

## What this mod includes:

<details>
  <summary>Player Head Blocks</summary>
  <img src="https://cdn.modrinth.com/data/3ZiPEwXg/images/ea16a768d8a81507a0a935e71a22714748b58825.png"></img>
  
  I will most likely add more player heads of other YouTubers in a future update, but for now it includes these:
  - NathanLive
  - CubixTube
  - mrTickles_ (me)

Suggest new player heads at [the issue tracker](https://github.com/genizy/is-it-verity/issues)
  
</details>

<details>
  <summary>Wordle Blocks</summary>
  <img src="https://cdn.modrinth.com/data/3ZiPEwXg/images/ba94bff877a7af874ad519901d2f7299860898de.png"></img>
  
  There is also Incorrect blocks, Elsewhere Blocks, and Guess blocks.

  
</details>


<details>
  <summary>Veritys</summary>
  <img src="https://cdn.modrinth.com/data/3ZiPEwXg/images/1b0f3d07534ac8282ec8c3ffe58e21916b929d05.png"></img>
  <img src="https://cdn.modrinth.com/data/3ZiPEwXg/images/54763f63fe0725d6d57c41455758285c1917cc5b.png"></img>
  
  These include, Verity, Lovity, Falsity, Cruelty, Black Verity, Green Verity, Quackity, Moggity, Freakity, Poopity, Gayity, Obsurity, Pointy, Squarity, Pregnacy, Feet Verity and Obesity (5 sizes)

  Suggest new Veritys at [the issue tracker](https://github.com/genizy/is-it-verity/issues)

  
</details>

<details>
  <summary>All IOS Emojis</summary>
  <img src="https://cdn.modrinth.com/data/3ZiPEwXg/images/9fc4d86588828d01b3f4570e6ff874f6b0a4f1d6.png"></img>
  
  This screenshot does NOT include every single emoji, there are around 4000 emojis so fitting them all in 1 screenshot is kinda impossible

  I had to compress the emojis into worse quality or the mod would be at LEAST 200mb

  
</details>

<details>
  <summary>GD Faces</summary>
  <img src="https://cdn.modrinth.com/data/3ZiPEwXg/images/c47aab533d9f3c503f095c3ffa9e17d09af6bd10.png"></img>

  happy little faces

  
</details>


Suggest new features at [the issue tracker](https://github.com/genizy/is-it-verity/issues)

## NeoForge 1.21.1 backport

This source targets Minecraft 1.21.1, NeoForge 21.1.268 or later in the 21.1 series, and Java 21. Put the built JAR in the NeoForge instance's `mods` directory. Build it from source with `gradlew.bat build` on Windows or `./gradlew build` on Linux/macOS.

This is an unofficial NeoForge backport of [genizy/is-it-verity](https://github.com/genizy/is-it-verity). The original project and its contributors are credited in [LICENSE.txt](LICENSE.txt). The backport code is available under the MIT License. The repository also retains the upstream artwork and audio, including assets based on third-party material. The MIT notice does not grant rights held by third parties.

### Custom Verity PNGs (experimental)

Place PNG files in `config/is_it_verity/variants/` and start the world or restart the server. Use lowercase letters, digits, underscores or hyphens in names such as `my_verity.png`. The name becomes the variant ID. Keep the same name when you replace the image for blocks already placed in a world.

The server sends available PNGs when players connect. Every player needs the same mod build. Find synced variants in the Verity creative tab. Placed blocks, drops and pick-block preserve the variant ID. If a PNG is removed, blocks with that ID display the standard Verity image. The normal Verity texture layout works for custom images.

Each PNG can be up to 512 × 512 pixels and 256 KiB. The catalog accepts up to 64 PNGs and 768 KiB in total. Only the server's config folder is read in multiplayer. In single-player the integrated server reads the local config folder.
