Feature: Starfighter Actions
# Starfighter max stats: Health=280, Energy=155, HealthRegen=4, EnergyRegen=5

##################################################
## MOVE COMMAND TESTS
##################################################

#1
Scenario: Starfighter moves using relative delta coordinates and consumes energy
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 100 energy
When the Starfighter moves with delta (1, 3)
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should be at position (1, 3)
And the Starfighter should have 89 energy

#2
Scenario: Starfighter moves and collides with an enemy
Given the following board state
"""
S _ _ G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 150 health
And the enemy at position (0, 3) has 50 health
And the Starfighter has 100 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter moves with delta (0, 3)
Then the board should be
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should be at position (0, 3)
And the Starfighter should have 104 health
And the Starfighter should have 93 energy

#3
Scenario: Starfighter moves and collides with an enemy projectile
Given the following board state
"""
S _ < _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And an enemy projectile at position (0, 2) with 30 damage moving 4 left per turn
And the Starfighter has 150 health
And the Starfighter has 100 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter moves with delta (0, 3)
Then the board should be
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should be at position (0, 3)
And the Starfighter should have 131 health
And the Starfighter should have 93 energy

##################################################
## PASS COMMAND TESTS
##################################################

#4
Scenario: Starfighter uses pass and regenerates twice
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 50 health
And the Starfighter has 30 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses pass command
Then the Starfighter should have 58 health
And the Starfighter should have 40 energy

#5
Scenario: Starfighter uses pass at max health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 280 health
And the Starfighter has 30 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses pass command
Then the Starfighter should have 280 health
And the Starfighter should have 40 energy

#6
Scenario: Starfighter uses pass at max energy
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 50 health
And the Starfighter has 155 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses pass command
Then the Starfighter should have 58 health
And the Starfighter should have 155 energy

#7
Scenario: Starfighter uses pass near max health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
And the Starfighter has 275 health
And the Starfighter has 30 energy
When the Starfighter uses pass command
Then the Starfighter should have 280 health
And the Starfighter should have 40 energy

##################################################
## POWER COMMAND TESTS
##################################################

# REPAIR POWER
#8
Scenario: Starfighter uses Repair power and does not exceed max health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the RepairPower
And the Starfighter has 100 health
And the Starfighter has 50 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the Starfighter should have 154 health
And the Starfighter should have 35 energy

#9
Scenario: Starfighter uses Repair power and exceeds max health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the RepairPower
And the Starfighter has 250 health
And the Starfighter has 50 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the Starfighter should have 304 health
And the Starfighter should have 35 energy

#10
Scenario: Starfighter cannot use Repair power without enough energy
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the RepairPower
And the Starfighter has 100 health
And the Starfighter has 10 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter tries to use power
Then the power command should fail
And the Starfighter should have 104 health
And the Starfighter should have 15 energy

# OVERCHARGE POWER
#11
Scenario: Starfighter uses Overcharge power with sufficient health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the OverchargePower
And the Starfighter has 100 health
And the Starfighter has 50 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the Starfighter should have 54 health
And the Starfighter should have 155 energy

#12
Scenario: Starfighter uses Overcharge power with low health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the OverchargePower
And the Starfighter has 11 health
And the Starfighter has 0 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the Starfighter should have 1 health
And the Starfighter should have 33 energy

#13
Scenario: Starfighter uses Overcharge power and exceeds max energy
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the OverchargePower
And the Starfighter has 100 health
And the Starfighter has 100 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the Starfighter should have 54 health
And the Starfighter should have 205 energy

#14
Scenario: Starfighter uses Overcharge power with exactly 1 health
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the OverchargePower
And the Starfighter has 1 health
And the Starfighter has 0 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the Starfighter should have 1 health
And the Starfighter should have 13 energy

# RECALL POWER - BCC (Base Choice Coverage)
# C1 = "Energy Amount"
#   B1 = Insufficient
#   B2 = Sufficient
#
# C2 = "Starfighter Location"
#   B1 = At spawn
#   B2 = Different from spawn
#
# C3 = Destination Occupation
#   B1 = Empty
#   B2 = Projectile
#   B3 = Enemy
#
# C4 = Post-teleport State
#   B1 = Survives
#   B2 = Does not survive



# Base Test: C1.B2 (Sufficient energy), C2.B2 (Different from spawn), C3.B1 (Empty), C4.B1 (Survives)
Scenario: T1 - Recall with sufficient energy, from different position than spawn, empty destination, survives
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter spawn position is at [1,0]
And the Starfighter has the RecallPower
And the Starfighter has 50 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 35 energy
And the Starfighter should have 104 health

# T2: Varies C1 to B1 (Insufficient energy)
Scenario: T2 - Recall with insufficient energy, from different position than spawn, empty destination
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter spawn position is at [1,0]
And the Starfighter has the RecallPower
And the Starfighter has 10 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter tries to use power
Then the power command should fail
And the board should be
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 15 energy
And the Starfighter should have 104 health

# T3: Varies C2 to B1 (At spawn)
Scenario: T3 - Recall with sufficient energy, already at spawn, empty destination, survives
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter spawn position is at [1,0]
And the Starfighter has the RecallPower
And the Starfighter has 50 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 35 energy
And the Starfighter should have 104 health

# T4: Varies C3 to B2 (Projectile at destination)
Scenario: T4 - Recall with sufficient energy, from different position than spawn, collision with projectile, survives
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
* _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (1, 0) fired from a StandardWeapon at position (1, -1)
And the Starfighter spawn position is at [1,0]
And the Starfighter has the RecallPower
And the Starfighter has 50 energy
And the Starfighter has 150 health
And the Starfighter has 10 armour
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 35 energy
And the Starfighter should have 84 health

# T5: Varies C3 to B3 (Enemy at destination)
Scenario: T5 - Recall with sufficient energy, from different position than spawn, collision with enemy, survives
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
G _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (1, 0) has 50 health
And the Starfighter spawn position is at [1,0]
And the Starfighter has the RecallPower
And the Starfighter has 50 energy
And the Starfighter has 150 health
And the Starfighter has 10 armour
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 35 energy
And the Starfighter should have 104 health

# T6: Varies C4 to B2 (Does not survive)
Scenario: T6 - Recall with sufficient energy, from different position than spawn, collision with enemy, does not survive
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
G _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (1, 0) has 50 health
And the Starfighter spawn position is at [1,0]
And the Starfighter has the RecallPower
And the Starfighter has 50 energy
And the Starfighter has 40 health
And the Starfighter has 0 armour
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
X _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 35 energy
And the Starfighter should have 0 health

# ORBITAL STRIKE POWER
#15
Scenario: Starfighter uses Orbital Strike power and kills at least one enemy
Given the following board state
"""
S _ _ G _ F _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (0, 3) has 50 health
And the Starfighter has the OrbitalStrikePower
And the Starfighter has 100 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
S _ _ _ _ F _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (0, 5) should have 60 health
And the Starfighter should have 55 energy

#16
Scenario: Starfighter uses Orbital Strike power but kills no enemies
Given the following board state
"""
S _ _ F _ C _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the OrbitalStrikePower
And the Starfighter has 100 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
S _ _ F _ C _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (0, 3) should have 60 health
And the enemy at position (0, 5) should have 115 health
And the Starfighter should have 55 energy

# DEPLOY DRONES POWER - PWC (Pairwise Coverage)
##TEST DEPLOY DRONES PWC##
# C1 = "Starfighter Energy"
#   B1 = Insufficient
#   B2 = Sufficient
#
# C2 = "Projectiles on board"
#   B1 = None
#   B2 = Present
#
# Pairwise Combinations:
# 1) C1.B1 (Insufficient) + C2.B1 (None)
# 2) C1.B1 (Insufficient) + C2.B2 (Present)
# 3) C1.B2 (Sufficient) + C2.B1 (None)
# 4) C1.B2 (Sufficient) + C2.B2 (Present)

# Test 1: C1.B1 (Insufficient) + C2.B1 (None)
Scenario: T1 - Deploy Drones with insufficient energy and no projectiles
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the DeployDronesPower
And the Starfighter has 20 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter tries to use power
Then the power command should fail
And the board should be
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 25 energy
And the Starfighter should have 104 health

# Test 2: C1.B1 (Insufficient) + C2.B2 (Present)
Scenario: T2 - Deploy Drones with insufficient energy and projectiles on board
Given the following board state
"""
S * _ < _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ * _ < _ _ _ _ _ _
"""
And a projectile at position (0, 1) fired from a StandardWeapon at position (0, 0)
And an enemy projectile at position (0, 3) with 30 damage moving 4 left per turn
And a projectile at position (2, 1) fired from a StandardWeapon at position (2, 0)
And an enemy projectile at position (2, 3) with 30 damage moving 4 left per turn
And the Starfighter has the DeployDronesPower
And the Starfighter has 20 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter tries to use power
Then the power command should fail
And the board should be
"""
S * _ < _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ * _ < _ _ _ _ _ _
"""
And the Starfighter should have 25 energy
And the Starfighter should have 104 health

# Test 3: C1.B2 (Sufficient) + C2.B1 (None)
Scenario: T3 - Deploy Drones with sufficient energy and no projectiles
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the DeployDronesPower
And the Starfighter has 100 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 75 energy
And the Starfighter should have 104 health

# Test 4: C1.B2 (Sufficient) + C2.B2 (Present)
Scenario: T4 - Deploy Drones with sufficient energy and projectiles on board
Given the following board state
"""
S * _ < _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ * _ < _ _ _ _ _ _
"""
And a projectile at position (0, 1) fired from a StandardWeapon at position (0, 0)
And an enemy projectile at position (0, 3) with 30 damage moving 4 left per turn
And a projectile at position (2, 1) fired from a StandardWeapon at position (2, 0)
And an enemy projectile at position (2, 3) with 30 damage moving 4 left per turn
And the Starfighter has the DeployDronesPower
And the Starfighter has 100 energy
And the Starfighter has 100 health
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter uses power
Then the board should be
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 75 energy
And the Starfighter should have 104 health

##################################################
## FIRE COMMAND TESTS
##################################################

#20
Scenario: Starfighter with StandardWeapon fires and creates a projectile
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 50 energy
And the Starfighter has 4 health regeneration
And the Starfighter has 5 energy regeneration
When the Starfighter fires
Then the board should be
"""
S * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 45 energy

#21
Scenario: Starfighter with RocketWeapon fires and creates two projectiles
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ S _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the RocketWeapon
And the Starfighter has 50 energy
When the Starfighter fires
Then the board should be
"""
* _ _ _ _ _ _ _ _ _
_ S _ _ _ _ _ _ _ _
* _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 39 energy

#22
Scenario: Starfighter with SpreadWeapon fires and creates three projectiles
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the SpreadWeapon
And the Starfighter has 50 energy
When the Starfighter fires
Then the board should be
"""
_ * _ _ _ _ _ _ _ _
S * _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ _ _
"""
And the Starfighter should have 41 energy

#23
Scenario: Starfighter with SnipeWeapon fires and creates a projectile
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the SnipeWeapon
And the Starfighter has 50 energy
When the Starfighter fires
Then the board should be
"""
S * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 40 energy

#24
Scenario: Starfighter with SplitterWeapon fires and creates a projectile
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has the SplitterWeapon
And the Starfighter has 50 energy
When the Starfighter fires
Then the board should be
"""
S * _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 43 energy
