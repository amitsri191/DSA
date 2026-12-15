SELECT X,Y,Z, 
IF (X+Y>Z AND Y+Z>X AND X+Z>Y,'Yes','No') AS triangle
FROM triangle;