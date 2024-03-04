# Price a search

Run `./check.sh examples/spit.txt 11 - 1,2,1`. The optional fourth argument sets observation price, closing price and seats in that order. Use a dash for reliable observations. Prices are integers from 0 through 100. Seats range from 1 through 1024. Defaults are 0,0,1024.

The budget covers every MOVE (one), every LOOK or MISS (observation price) and the terminal event (closing price once). A budget below closing price is invalid. An unaffordable first look or retry returns LIMIT. Two paid consecutive misses return FAULT. A full party goes straight home and unloads at DROP for free. Previously surveyed tiles stay known. Passing through camp does not trigger unloading.

With one seat the two round trips cost six moves plus three looks and two closing points. Two seats reduce movement to four. Compare budgets 9, 10 and 11. Try 12 with misses 3,4. The first traveler stays safe even when the second pickup fails.
