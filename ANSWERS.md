# Day 8 test: Shinit

## Q1
Prediction: 1 True, 2 False, 3 True
Reason : 1st one is true because this strings are created in string pool and for saving space java dont create duplicate strings in pool. 2nd one is false because s3 is an object. new keyword creates a new object. == checks for same body so they are different. 3rd one is true because .equals checks the identity and here s1 and s3 have same string so equal.
Actual Output:
'''
   true
   false
   true
'''
all predictions are right because == checks body and .equals checks identity.

## Q2

Answer: total and count is declared as Int so the integer divison happens before assigning it to the average variable. it can be fix by typecasting. double average= (double) total/count;

## Q3

prediction: first print prints 500 and second print prints 500.
during the first print we are copying x to y. since objects are reference datatypes they both point to the same object so chnaging y also applies to x.
But second print we are creating a new object with new keyword. so x and y are now pointing to differnt objects. so chnaging y wont affect x.

Actual output: 500,500 (Both prediction is right)
because first x,y points to same object but during second print they points to differnt objects

## Q4
Prediction :A,C,1
Fisrt the code will try if something happens it will go to catch. in any case it will do to finally thats why even if we write return its still prints c.

Actual output: A,C,1 all right

## Q5
prediction: 
'''
L2 start
L3 start
Caught in main
Done
lines skipped: l3 end, l2 end  because if exeption happens the compiler skips the remaining code

'''

Actual output:

'''
  $ java Q5
  L2 start
  L3 start
  Caught in main
  Done
'''
If level 2 and level 3 had different exeption handling then the reamaining codes in level 2 will run as expected. so level 3 wont block the rest of codes execution

## Q6
a: checked because code wont get blocked and user can try later
b: checked because may user also will enter null as name or dont give name so it handling is better
c: checked it can happen so we need to handle this case
d: unchecked its a mistake during coding so while running we can figure it out and write code according to that


## Q7
No it will not compile because a.fetch() fails. a is an animal class so a dont have fetch method. if we remove a.fetch then it will print woof because we overided sound method. if we need to use fetch method we can declare a as a dog instance


Part 2
