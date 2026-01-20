WildKingdom
1/20/26
Corrie Muhlbauer

This program entry point will be the Main class.

This program takes trhee arguments:
# wolves, # rabbits, # months

The program uses rules to project population of wolves and rabbits after a number of months
The rules are as follows:
1. A rabbit must live the whole month to produce offspring.
2. Each pair of rabbits produce a little of 5 every month.
3. A wolf eats 2 rabbits during each month
4. A wolf who eats no rabbits dies
5. Each pair of wolves has 1 new pup every month

Psuedocode
let wolfCount = # of wolves
let rabbitCount = # of rabbits
let monthCount = # of months

for each month in monthCount:
    let rabbitsEaten = wolfCount * 2
    if rabbitsEaten > rabbitCount
        wolfCount = rabbitCount / 2, rounding down
        rabbitCount = 0
    else
        rabbitCount = rabbitCount - rabbitsEaten

    wolfCount = wolfCount + wolfCount / 2, round down
    rabbitCount = rabbitCount / 2 * 5, rounding down


TESTS
if all values are 0, program should return 0 wolves, 0 rabbits
if wolves are 1 and rabbits are 4 and months are 2, program should return 1 wolf, 7(?) rabbits