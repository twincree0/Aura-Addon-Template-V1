# 5. Genes

In survival, players get powers from DNA: they take samples from creatures, make a gene out of them, and splice genes into an injector. Aura has all the machines. You only say
**which creatures** have your gene, and **which power** comes out.

This guide uses the power from [guide 2](02-first-power.md).

## The gene

**New file:** `src/main/resources/data/youraddon/aura/gene/frost.json`

```json
{
  "name": { "translate": "gene.youraddon.frost" },
  "description": { "translate": "gene.youraddon.frost.desc" },
  "color": "#9FE8FF",
  "sources": ["minecraft:stray", "minecraft:polar_bear", "minecraft:snow_golem"]
}
```

## From gene to power

The Gene Splicer needs an empty injector, an aura core and one or more genes. Aura's own powers take two different genes. You can use Aura's as well: `aura:flame`, `aura:flight`,
`aura:gale` and `aura:strength`.

**New file:** `src/main/resources/data/youraddon/recipe/gene_splicer/frost.json`

```json
{
  "type": "aura:machine",
  "machine": "gene_splicer",
  "ingredients": [
    {
      "ingredient": "aura:injector",
      "use": { "translate": "use.youraddon.injector" },
      "find": { "translate": "find.youraddon.aurium_forge" }
    },
    {
      "ingredient": "aura:aura_core",
      "use": { "translate": "use.youraddon.aura_core" },
      "find": { "translate": "find.youraddon.aurium_forge" }
    },
    {
      "ingredient": {
        "neoforge:ingredient_type": "neoforge:components",
        "items": "aura:gene_vial",
        "components": { "aura:gene": "youraddon:frost" }
      },
      "use": { "translate": "use.youraddon.gene" },
      "find": { "translate": "find.youraddon.gene" }
    }
  ],
  "result": {
    "id": "aura:power_injector",
    "components": { "aura:power": "youraddon:frost", "aura:risk": 0.35 }
  },
  "time": 600,
  "power": 40
}
```

`aura:risk` is the chance of a side effect when the player injects it by hand, here 35%. In a Genetic Infuser it is a tenth of that.

**At the start of:** `src/main/resources/assets/youraddon/lang/en_us.json`

```json
  "gene.youraddon.frost": "Frost",
  "gene.youraddon.frost.desc": "Found in creatures that live in the snow.",
  "use.youraddon.injector": "Holds the finished power",
  "use.youraddon.aura_core": "Lets your body take it in",
  "use.youraddon.gene": "The power itself",
  "find.youraddon.gene": "Strays, polar bears and snow golems",
```

If you skipped guide 4, also add `"find.youraddon.aurium_forge": "Made in an Aurium Forge",`.

## Try it

Open the world again. The **Aura** tab in the creative inventory now has a vial with your gene and an injector with your power. Use the injector.

The whole way in survival:

1. Use a **DNA Sampler** on a stray, twice.
2. Spin both samples in a **Centrifuge** to get the raw gene.
3. Study it in a **Research Station** to get a gene vial.
4. Splice it in a **Gene Splicer**, with the recipe from above.
5. Use the injector, or put it in a **Genetic Infuser**.

You can also add side effects of your own. See [the reference](reference.md#genes-and-injected-powers).

Next: [6. Guidebook and achievements](06-guidebook-and-achievements.md)
