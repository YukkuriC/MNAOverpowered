# MnAOverpowered

[![Curseforge](https://badges.moddingx.org/curseforge/versions/1374012) ![CurseForge](https://badges.moddingx.org/curseforge/downloads/1374012)](https://www.curseforge.com/minecraft/mc-mods/mnaoverpowered)  
[![Modrinth](https://badges.moddingx.org/modrinth/versions/qJT4GBnW) ![Modrinth](https://badges.moddingx.org/modrinth/downloads/qJT4GBnW)](https://modrinth.com/mod/mnaoverpowered)

Another QoL addon containing small tweaks about easy gaming experiences for Mana and Artifice

## Feature(s)

_note: all features that currently can't be turned off are marked with `☆`_  
_note 2: features which are controlled by `mnaoverpowered-mixin.ini` rather than `mnaoverpowered-common.toml` are marked with `△`, editing which requires a full restart for changes to apply_

- Speed-up casting resource regeneration, regardless of player's food saturation
- Block changes:
    - Eldrin Matrices:
        - no more diminish when placed more than 1
        - will receive multiplier from Eldrin Wellsprings
    - Rune Forges can grant both upgrades using hybrid crystal pairs
        - _note: still need a pair of pedestals and crystals to work_
- Configurable construct's milking cooldown
    - set to values < 0 to disable this feature
    - the real cooldown will be a random value between 1-2 times of this set value
- Config for min/max strength of natural generated wellsprings
- Custom commands
    - `(mnaop) locate wellspring [type]`: locate nearest wellspring from all, or of certain affinity
        - _currently only supporting those already generated :(_
- `△` Lodestar editing screen enhanced
    - `Ctrl + D` when selecting a group or node to make a full copy
        - including group-included nodes and their inner connections
    - Pressing `Delete` or `BackSpace` to remove current selected group or node
    - Removing a group holding `Shift` to wipe its node contents too
    - (experimental) `Ctrl + Z` to undo; `Ctrl + Y` or `Ctrl + Shift + Z` to redo
        - ONLY DURING SCREEN OPEN, will lose all undos after closing menu and saving changes
- Shift-right-clicking blocks in world when holding Codex Arcana to query related pages
- Undead non-boss monsters won't target and attack players of Undead faction
- `△` Custom overpowered rituals
    - Ritual of Creating Wellspring: creates a fresh new random wellspring at center of the ritual
    - Ritual of Destroying Wellspring: destroys the wellspring at center of the ritual

---

- `MagiChem` stuff (only available when installed):
    - Unlocks the limit that a player can only have 1 orrery
    - Constructs with advanced transport ability moves materia shlorps as fast as max-powered Labyrinth Navigators
    - Multiple-stacked Circle of Power gains more multiplicative output rate on top
        - `Actual scale` = `Configured scale` \* `Actual output rate below` / `Original max output rate`
        - `△` displays output rate value with units (`K`, `M`, `G`) inside screen
    - Faster Prime Aggregator crafting by inserting extra animation ticks between stages
    - Max-powered Labyrinth Navigators create extra shlorps outputting materia from distillery & centrifuge devices
    - Tooltip enhanced:
        - displays each admixture's translated formula and overall essentia value
        - displays distillation contents for all items supported
    - `△` Custom construct task nodes
        - Batch provide materia to all locations inside a Book of Marks
            - including actuators connected to the root machine (starting from `v0.5.2-pre16`)
            - supporting recursive marking: accepting marks inside a Book of Mark on a Pedestal
    - `△` Custom overpowered rituals
        - Ritual of Relic Reset: let the caster and the world forget they've crafted a relic, using AoLegend and Philosopher's Concoction
    - `△` CC:Tweaked interop (peripheral support):
        - materia container blocks (e.g. Mirror Labyrinth)
        - multi-recipe holder machines (e.g. Alchemical Nexus)
        - Alchemical Nexus specific control (by-stage requirements & auto item supply)
        - a more detailed Peripheral document can be found [HERE](https://github.com/YukkuriC/MNAOverpowered/blob/main/doc/MagiChemCC.md)
    - `☆` AE2 interop:
        - Pattern provider & crafting machine support
            - Prime Aggregator (Exaltation)
            - (Grand) Circle of Fabrication
            - (Grand) Fusery
            - (Grand) Centrifuge
        - Certain materia storage blocks can get recognized by Storage Bus, providing unbottled materia blobs
            - Mirror Labyrinth (with bound Magic Mirror)
            - Materia Jar/Vessel
        - AE2 blocks with internal inventory (Interface & Pattern Provider) is valid Navigator targets now (output only)
        - A crafting recipe to manually combine materia glob with glass bottle for bottled materia
        - _Knocking a processing pattern with bottled materia on Mirror Labyrinth or AE blocks to wrap off all bottles inside_
        - a more detailed document can be found [HERE](https://github.com/YukkuriC/MNAOverpowered/blob/main/doc/MagiChemAE.md)
    - Waste Pollution:
        - _OFF by default_, since it could cause unwanted mess
        - Alchemical Waste also generate residual magic to nearby chunks at the same time
        - Configurable spread range, amounts per waste item from different ways

---

- `△` Unofficial fixes for some known issues
    - `Pylon: Mana` burns all constructs' mana with distance more than 16
    - lodestar filter with hollow inside loses its contents ([#1176](https://github.com/Mithion/Mana-And-Artifice/issues/1176))
    - ~~potential crash & wrong tier for items ([#1182](https://github.com/Mithion/Mana-And-Artifice/issues/1182))~~ confirmed being fixed in v4.0
    - occasional startup crash caused by concurrent registry ([#1213](https://github.com/Mithion/Mana-And-Artifice/issues/1213))
    - v4.0.0: conflicts with Apothic Attributes casued by early accessing entity attributes during construction ([#1271](https://github.com/Mithion/Mana-And-Artifice/issues/1271))

---

- _MORE TO BE ADDED_
