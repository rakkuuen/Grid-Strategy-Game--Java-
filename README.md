# Grid Strategy Game

**Individual assignment at Macquarie University · Java · Multithreading and object-oriented programming**

The computer doesn't wait for you to make up your mind. While you're choosing where to send one vehicle, the computer's vehicles keep moving.

Getting those two things to happen at the same time was the hardest part of this assignment. It also made multithreading a lot more fun to learn.

## Moving around the grid

Select one of your vehicles, choose to move and click a highlighted destination. Where you can go depends on what you're driving.

| Vehicle | Terrain |
| --- | --- |
| [Car](src/Car.java) | Roads |
| [Boat](src/Boat.java) | Water |
| [Train](src/Train.java) | Tracks |

## How the computer moves

The game separates two questions. **Where can this vehicle go?** And **which of those places should it pick?**

Each vehicle extends [Actor](src/Actor.java) and supplies a terrain filter. Once the game has a list of possible destinations, a [MoveStrategy](src/MoveStrategy.java) chooses the next cell. For example, [RandomMove](src/RandomMove.java) picks a destination at random. If the list is empty, the vehicle stays put.

The threading code in [Actor](src/Actor.java) lets computer-controlled vehicles make those decisions while the player interacts with the board. On the player side, [SelectingNewLocation](src/SelectingNewLocation.java) handles clicks on the highlighted cells and updates the selected vehicle's position.

## An essential feature

There's a **Call 911** button. The original version played Skrillex. The public version plays an ambulance siren.

The class is still called [DanceParty](src/DanceParty.java).

[More things I've made 🦨💅](https://christymadestuff.com/)
