Feature: Projectile Movement

#1
Scenario: StandardWeapon projectile moves at constant speed
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a StandardWeapon at position (1, 0)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ * _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#2
Scenario: RocketWeapon projectile moves at exponential speed
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a RocketWeapon at position (1, 0)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ * _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#3
Scenario: RocketWeapon projectile accelerates on subsequent movements
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a RocketWeapon at position (1, 0)
When the friendly projectiles move 2 times
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ * _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#4
Scenario: SpreadWeapon fires three projectiles that spread diagonally
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a SpreadWeapon at position (2, 0)
And a projectile at position (2, 1) fired from a SpreadWeapon at position (2, 0)
And a projectile at position (3, 1) fired from a SpreadWeapon at position (2, 0)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ * _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ * _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ * _ _ _ _ _ _ _
"""

#5
Scenario: SnipeWeapon projectile travels at high speed for long range
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a SnipeWeapon at position (1, 0)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ *
_ _ _ _ _ _ _ _ _ _
"""

#6
Scenario: SplitterWeapon projectile remains stationary like a mine
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a SplitterWeapon at position (1, 0)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#7
Scenario: Projectile disappears when moving out of board bounds
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ * _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 7) fired from a StandardWeapon at position (1, 6)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#8
Scenario: Friendly projectile collides with enemy and deals damage
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a StandardWeapon at position (1, 0)
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (1, 3) should have 21 health

#9
Scenario: Friendly projectile destroys enemy when health reaches zero
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * _ G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a StandardWeapon at position (1, 0)
And the enemy at position (1, 3) has 1 health
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#10
Scenario: ...
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ < _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And an enemy projectile at position (1, 4) with 40 damage moving 1 left per turn
When the enemy projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ < _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#11
Scenario: Game over when Starfighter is destroyed by friendly fire during projectile movement
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ * S _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 1) fired from a StandardWeapon at position (1, 0)
And the Starfighter has 1 health
When the friendly projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ X _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game state should be GAME_OVER

#12
Scenario: Game over when Starfighter is destroyed by enemy fire during projectile movement
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ S < _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And an enemy projectile at position (1, 3) with 40 damage moving 1 left per turn
And the Starfighter has 1 health
When the enemy projectiles move 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ X _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game state should be GAME_OVER

