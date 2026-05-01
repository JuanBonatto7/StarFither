Feature: Enemy Spawn System

# IMPORTANT: Enemy Spawning Mechanics
# Phase 7: Enemy spawning occurs at the end of each turn
# - Enemies spawn in the rightmost column (last column of the board)
# - Spawn count is limited by available free positions in the rightmost column
# - Enemies are only spawned in free positions (not occupied by other entities)

Scenario: Spawn generates enemies up to board capacity when rightmost column is empty
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 1
When the enemy spawn command executes
Then all enemies should be in the rightmost column
And there should be at most 2 enemies on the board

Scenario: Spawn respects partially occupied rightmost column
Given the following board state
"""
_ _ _ _ _ _ _ _ _ G
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ F
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 5
When the enemy spawn command executes
Then enemies should only spawn in free positions
And all enemies should be in the rightmost column

Scenario: No spawn when rightmost column is completely occupied
Given the following board state
"""
_ _ _ _ _ _ _ _ _ G
S _ _ _ _ _ _ _ _ F
_ _ _ _ _ _ _ _ _ I
_ _ _ _ _ _ _ _ _ G
_ _ _ _ _ _ _ _ _ C
"""
And the game level is 8
When the enemy spawn command executes
Then enemies should only spawn in free positions
And there should be 5 enemies on the board

Scenario: Spawn works correctly with small board
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _ _ _
"""
And the game level is 10
When the enemy spawn command executes
Then all enemies should be in the rightmost column
And there should be at most 10 enemies on the board

Scenario: Spawn works correctly with large board
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 15
When the enemy spawn command executes
Then all enemies should be in the rightmost column
And there should be at most 10 enemies on the board

Scenario: Spawn at level 1 generates some enemies
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 1
When the enemy spawn command executes
Then all enemies should be in the rightmost column

Scenario: Spawn at level 20 generates some enemies
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 20
When the enemy spawn command executes
Then all enemies should be in the rightmost column

Scenario: Enemies only spawn in free positions
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 5
When the enemy spawn command executes
Then enemies should only spawn in free positions

Scenario: System advances correctly between rounds and levels
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 1
And the game round is 0
When the game advances 1 round
Then the game round should be 1
And the game level should be 1

Scenario: Completing 5 rounds increments level and resets round
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 2
And the game round is 4
When the game advances 1 round
Then the game round should be 0
And the game level should be 3

Scenario: Multiple round advances function correctly
Given the following board state
"""
_ _ _ _ _ _ _ _ _ _
S _ _ _ _ _ _ _ _ _
_ _ _ _ _ _ _ _ _ _
"""
And the game level is 5
And the game round is 2
When the game advances 3 rounds
Then the game round should be 0
And the game level should be 6
