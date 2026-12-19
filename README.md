# Cardinal Compass

Adding a compass that actually points to the North.

Can be crafted like a regular compass,
but with an amethyst shard at the bottom middle,
as a nod to jewel bearings used in real compasses:

![A crafting recipe on a 3 by 3 grid. Top row: Iron Ingot in the middle. Middle row: Iron Ingot, Redstone Dust, Iron Ingot. Bottom row: Amethyst Shard in the middle.](./art/recipe.png)

## Why

I simply could not find a mod that does that!
There are mods that make the regular compass point north,
but I think none add it as a separate item.

Why not just look up at the sky and figure out where the sun moves towards?
Well, during my time I have encountered several circumstances
when that won't work:

- You're underground
- You're in another dimension
- The server's daylight cycle is disabled or very slow

And, of course, you won't need to use the F3 menu.
And I looove diegetic navigation.

But if the regular compass doesn't work in other dimensions,
why should this one work? Doesnt that break Minecraft's internal consistency?
Turns out the compass works only in the Overworld simply because
it specifically points at the Overworld spawn. So in other dimensions
there's nothing to point to! And since this compass points to the North,
it makes sense for it to work everywhere.
You can't disprove that the Nether has a magnetic field!

Also another reason for making this is to teach myself
multi-loader and multi-version mod development.
I wanted to try and do that without any helper frameworks
such as [Architectury](https://github.com/architectury/architectury-api).
And the system I devised is pretty wild. You can take a look
at the source code [here](https://github.com/teatov/cardinalcompass).
