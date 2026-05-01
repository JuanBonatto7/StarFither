Feature: Enemies

# IMPORTANT: Enemy Processing Order
# Enemies are processed in SPAWN ORDER (the order they appear in the board state)
# Board is parsed top-to-bottom, left-to-right
# Example: In a board with enemies at (1,3), (1,5), (2,1), the processing order is: (1,3) → (1,5) → (2,1)
#
# Enemy Action Phases:
# Phase 5.1: Preemptive Actions - All enemies execute preemptive actions in spawn order
#            If preemptive action has endTurn=true, enemy skips regular action phase
# Phase 5.2: Regular Actions - All enemies execute regular actions in spawn order
#            Enemies that ended turn in preemptive phase are skipped
#
# This order matters for scenarios where enemies block each other or when one enemy's action
# affects another enemy's behavior (e.g., Interceptor blocked by Grunt that then moves away)

#1
Scenario: Grunt moves and fires when Starfighter passes and Grunt cannot see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ G _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ < G _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 110 health
And the enemy projectile at position (2, 5) should have 15 damage

#2
Scenario: Grunt moves and fires when Starfighter uses power and Grunt cannot see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ G _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was power
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ < G _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 120 health
And the enemy projectile at position (2, 5) should have 15 damage

#3
Scenario: Grunt moves and fires when Starfighter passes and Grunt can see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ G _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ < G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 3) should have 110 health
And the enemy projectile at position (2, 2) should have 15 damage

#4
Scenario: Grunt moves and fires when Starfighter moves and Grunt can see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ G _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ < G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 3) should have 100 health
And the enemy projectile at position (2, 2) should have 15 damage

#5
Scenario: Grunt moves and fires when Starfighter fires and Grunt cannot see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ G _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ < G _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 100 health
And the enemy projectile at position (2, 5) should have 15 damage


#6
# Fighter preemptive action increases armor (does NOT end turn)
# Then Fighter executes regular action in Phase 5.2
Scenario: Fighter preemptive action when Starfighter fires - increases armor then does regular action
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ F _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ < F _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 150 health
And the enemy at position (2, 6) should have 11 armor
And the enemy projectile at position (2, 5) should have 50 damage

#7
# Fighter preemptive action when Starfighter passes ENDS turn
# Fighter does NOT execute regular action in Phase 5.2
Scenario: Fighter preemptive action when Starfighter passes - moves 6 spaces and fires
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ F _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ < F _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 2) should have 150 health
And the enemy projectile at position (2, 1) should have 100 damage

#8
Scenario: Fighter regular action when Starfighter is not seen - moves 3 spaces and fires slow projectile
Given the following board state
"""
_ _ _ _ _ _ _ _ _ F
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ < F _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
"""
And the enemy at position (0, 6) should have 150 health
And the enemy projectile at position (0, 5) should have 20 damage

#9
Scenario: Fighter regular action when Starfighter is seen - moves 1 space and fires fast projectile
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ F _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ < F _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 150 health
And the enemy projectile at position (2, 5) should have 50 damage

#10
Scenario: Fighter preemptive action when Starfighter passes and Fighter cannot see Starfighter - moves 6 and fires
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ F _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ < F _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 2) should have 150 health
And the enemy projectile at position (2, 1) should have 100 damage

#11
# Carrier preemptive action increases regen (does NOT end turn)
# Then Carrier executes regular action in Phase 5.2
Scenario: Carrier preemptive action when Starfighter uses power - increases regen then does regular action
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ C _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was power
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ I C _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 200 health
And the enemy at position (2, 5) should have 50 health

#12
# Carrier preemptive action ends turn after moving and spawning
# Newly spawned Interceptors do NOT act in this turn (they are added after Carrier's action)
# Interceptors will act starting from the next turn
Scenario: Carrier preemptive action when Starfighter passes - moves 2 spaces and spawns two Interceptors
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ C _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ I _ _ _ _
_ _ _ _ _ C _ _ _ _
_ _ _ _ _ I _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 5) should have 200 health
And the enemy at position (1, 5) should have 50 health
And the enemy at position (3, 5) should have 50 health

#13
# Carrier has no preemptive action, only regular action
# Spawned Interceptor does NOT act in this turn
Scenario: Carrier regular action when Starfighter is seen - moves 1 space and spawns Interceptor
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ C
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ I C _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 8) should have 200 health
And the enemy at position (2, 7) should have 50 health

#14
Scenario: Carrier regular action when Starfighter is seen - moves 1 space and spawns one Interceptor
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ C _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ I C _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 200 health
And the enemy at position (2, 5) should have 50 health

#15
Scenario: Carrier preemptive action at board edge - one Interceptor spawns out of bounds
Given the following board state
"""
S _ _ _ _ _ _ C _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
S _ _ _ _ C _ _ _ _
_ _ _ _ _ I _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (0, 5) should have 200 health
And the enemy at position (1, 5) should have 50 health

#16
Scenario: Carrier with high initial regen regenerates health each turn
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ C _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 7) has 150 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ I C _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 160 health
And the enemy at position (2, 5) should have 50 health

#17
Scenario: Carrier regular action on large board when Starfighter is truly not seen - moves 2 spaces without spawning
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ C
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ C _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (4, 17) should have 200 health

#18
Scenario: Interceptor preemptive action when Starfighter fires - moves vertically to Starfighter's row
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ I _ _
"""
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ I _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 7) should have 50 health

#18
Scenario: Interceptor preemptive action when already in starfihgter row and Starfighter fires
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ I _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ I _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 7) should have 50 health

#19
# Enemy processing order: Enemies act in spawn order (top to bottom, left to right)
# In this scenario: Grunt (3,7) is processed before Interceptor (4,7)
# Phase 5.1 Preemptive: Only Interceptor acts (tries to move to row 2 but is blocked by Grunt)
# Phase 5.2 Regular: Grunt acts first (moves 2 left to (3,5), fires projectile to (3,4))
#                    Interceptor's turn already ended in preemptive phase
Scenario: Interceptor preemptive action when Starfighter fires and is blocked by enemy - moves close to blocking enemy
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ G _ _
_ _ _ _ _ _ _ I _ _
"""
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ < G _ _ _ _
_ _ _ _ _ _ _ I _ _
"""
And the enemy at position (3, 5) should have 100 health
And the enemy at position (4, 7) should have 50 health

#20
Scenario: Interceptor regular action when Starfighter is not seen - moves 3 spaces left
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ I _ _
"""
And the Starfighter last action was power
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ I _ _ _ _ _
"""
And the enemy at position (4, 4) should have 50 health

#21
Scenario: Interceptor regular action when Starfighter is seen - moves 3 spaces left
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ I _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ I _ _ _ _ _
"""
And the enemy at position (4, 4) should have 50 health

#22
Scenario: Interceptor preemptive action collides with Starfighter in same column
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ S _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ I _ _ _ _ _ _ _
"""
And the Starfighter last action was fire
And the Starfighter has 150 health
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ S _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter should have 100 health

#23
# Pylon has no preemptive action, only regular action
# When not seen: moves 2 left and heals all enemies within vision range 5 by 10 HP
# Grunt also acts: moves 2 left and fires (Grunt always fires in regular action)
Scenario: Pylon regular action when Starfighter is not seen - moves 2 spaces and heals nearby enemies
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ G _ P _ _
"""
And the enemy at position (4, 5) has 90 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ < G _ P _ _ _ _
"""
And the enemy at position (4, 3) should have 100 health
And the enemy at position (4, 5) should have 300 health
And the enemy projectile at position (4, 2) should have 15 damage

#24
# When seen: moves 1 left and fires projectile (damage: 70, speed: -2)
Scenario: Pylon regular action when Starfighter is seen - moves 1 space and fires
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ P _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ < P _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (2, 6) should have 300 health
And the enemy projectile at position (2, 5) should have 70 damage

#25
# Pylon heals multiple enemies within vision range 5 (including itself)
# Processing order: Grunt (4,3) → Pylon (4,8)
# Grunt: moves 2 left to (4,1), fires to (4,0) - health: 80 + 1 regen = 81
# Pylon: moves 2 left to (4,6), heals all enemies within range 5 (Grunt and itself)
# Grunt after heal: 81 + 10 = 91
# Pylon after heal: 300 + 10 = 300 (capped at max)
Scenario: Pylon heals multiple enemies within vision range
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ G _ _ _ _ P _
"""
And the enemy at position (4, 3) has 80 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
< G _ _ _ _ P _ _ _
"""
And the enemy at position (4, 1) should have 91 health
And the enemy at position (4, 6) should have 300 health
And the enemy projectile at position (4, 0) should have 15 damage

#26
# Pylon does not heal enemies outside vision range 5
# Grunt moves 2 left from (2,2) to (2,0), fires projectile off-board
# Pylon moves 2 left from (2,17) to (2,15)
# Distance between Grunt at (2,0) and Pylon at (2,15) is 15 > vision range 5
Scenario: Pylon does not heal enemies outside vision range
Given the following board state
"""
S _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ G _ _ _ _ _ _ _ _ _ _ _ _ _ _ P _ _
"""
And the enemy at position (4, 2) has 90 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
S _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
G _ _ _ _ _ _ _ _ _ _ _ _ _ _ P _ _ _ _
"""
And the enemy at position (4, 0) should have 91 health
And the enemy at position (4, 15) should have 300 health

#27
# Pylon heals enemy after it acts in same turn
# Processing order: Grunt (4,5) → Pylon (4,7)
# Grunt: moves 2 left to (4,3), fires to (4,2) - health 95+1 regen = 96
# Pylon: moves 2 left to (4,5), heals Grunt +10 HP → 106, capped at max 100
Scenario: Pylon heals enemy after it acts in same turn
Given the following board state
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ G _ P _ _
"""
And the enemy at position (4, 5) has 95 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ < G _ P _ _ _ _
"""
And the enemy at position (4, 3) should have 100 health
And the enemy at position (4, 5) should have 300 health
And the enemy projectile at position (4, 2) should have 15 damage






################################################################################
# STRATEGIC SCENARIOS - Edge Cases for Uncovered Code Paths
################################################################################

#28
# COVERS: isStarfighterDestroyed() return early in processEnemyActions
# Interceptor collides with Starfighter during preemptive action and destroys it
# Second Grunt should NOT act because Starfighter is destroyed
# Processing order: Interceptor (4,2) → Grunt (4,5)
# Starfighter with 40 HP gets destroyed by Interceptor collision (deals ~43 damage)
Scenario: Enemy stops acting when Starfighter is destroyed mid-turn
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ S _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ I _ _ G _ _ _ _
"""
And the Starfighter has 40 health
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ X _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ G _ _ _ _
"""
And the enemy at position (4, 5) should have 100 health

#29
# COVERS: Enemy escaped during instruction processing
# Grunt moves off board - when checking next instruction, enemy is no longer there
# Grunt at (2,3), seen by Starfighter, moves 4 left → position (-1) off board
# Break from instruction loop because enemy escaped
Scenario: Grunt escapes board during movement and stops processing instructions
Given the following board state
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ G _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

# #30
# # COVERS: processMove - enemy moves to invalid position (off board)
# # Fighter at edge, not seen, moves 3 left → off board ("escapes")
# # According to consigna: "Si el enemigo todavía está en el tablero, puede disparar"
# # Enemy that escaped is NO LONGER on board, should NOT fire
Scenario: Fighter moves off board and should not fire
 Given the following board state
 """
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ S
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 _ _ F _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 """
 And the Starfighter last action was move
 When the enemies act 1 time
 Then the board should be
 """
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ S
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _ _
 """

#31
# COVERS: processMove - target entity is destroyed during collision
# Interceptor in preemptive mode collides with Starfighter, destroying it
# Then continuing enemies should stop acting (already covered by #28)
# This specifically tests the destroyed entity removal in processMove
Scenario: Interceptor collides with and destroys Starfighter during preemptive move
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ S _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ I _ _ _ _ _ _ _
"""
And the Starfighter has 40 health
And the Starfighter last action was fire
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ X _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#32
Scenario: Enemy vision update handles missing Starfighter gracefully
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ G _ _
_ _ _ F _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
When the enemy vision update command executes
Then the enemy at position (2, 7) should not see the Starfighter
And the enemy at position (3, 3) should not see the Starfighter
And the enemy at position (2, 7) should not be seen by Starfighter
And the enemy at position (3, 3) should not be seen by Starfighter

#33
# COVERS: isStarfighterDestroyed() return early in processRegularActions
# First Grunt destroys Starfighter during regular action phase
# Second Grunt should NOT act because Starfighter is destroyed
# Processing order: Grunt (1,3) moves and fires → Grunt (1,7) should not act
# Starfighter with 10 HP gets destroyed by Grunt projectile
Scenario: Enemy stops acting during regular actions when Starfighter is destroyed
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ G _ _ _ G _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 10 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
X _ _ _ _ _ _ G _ _
_ _ _ _ _ _ _ _ _ _
"""
And the enemy at position (1, 7) should have 100 health

#34
# COVERS: Spawn collision when enemy position is occupied by another enemy
# Carrier tries to spawn Interceptor on position occupied by Grunt
# The spawn should NOT occur because an enemy already occupies the position
# Carrier executes preemptive action (move 2 spaces and spawn)
# Spawn position (2, 5) is occupied by Grunt - spawn should be blocked
Scenario: Carrier cannot spawn Interceptor on position occupied by enemy
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ _ _ _ _ _
_ _ _ _ _ _ _ C _ _
_ _ _ _ _ G _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ S _ I _ _ _ _
_ _ _ _ _ C _ _ _ _
< G _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#35
# COVERS: Spawn collision when enemy tries to spawn on Starfighter's position
# Carrier tries to spawn Interceptor on position occupied by Starfighter
# The spawned enemy collides with Starfighter and is destroyed
# Carrier executes preemptive action (move 2 spaces and spawn)
# Spawn position (1, 3) is occupied by Starfighter - spawn collides
Scenario: Carrier spawns Interceptor on Starfighter position causing collision
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ C _ _
_ _ _ _ _ S _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ I _ _ _ _
_ _ _ _ _ C _ _ _ _
_ _ _ _ _ S _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""

#36
Scenario: Grunt moves and dont fires when Starfighter passes and Grunt cannot see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ * _ _ G _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And a projectile at position (2, 5) fired from a SplitterWeapon at position (2, 4)
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ * G _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""


#37
Scenario: Grunt moves and dont fires when Starfighter passes and Grunt cannot see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ S _ F _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 1 health
And the Starfighter last action was move
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ X F _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""



#37
Scenario: Grunt moves and dont fires when Starfighter passes and Grunt cannot see Starfighter
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ * _ _ _ _ _ _ F _
_ _ _ _ _ _ _ S _ _
_ _ _ _ _ _ _ _ _ _
"""
And the Starfighter has 1 health
And a projectile at position (2, 1) fired from a StandardWeapon at position (2, 0)
And the Starfighter last action was pass
When the enemies act 1 time
Then the board should be
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ < F _ _ _ _ _ _ _
_ _ _ _ _ _ _ S _ _
_ _ _ _ _ _ _ _ _ _
"""