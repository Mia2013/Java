## API áttekintés

| Tag | Viselkedés |
|-----|------------|
| `GameBoard()` | Üres táblát hoz létre. |
| `GameBoard(char[,] initialBoard)` | Másolatot készít a kapott tömbről. `null` esetén `ArgumentNullException`, rossz méretnél `ArgumentException` (ParamName: `initialBoard`). |
| `void SetBoard(char[,] newBoard)` | Átmásolja a tömböt a táblába; a hibakezelés ugyanaz, mint a konstruktornál (ParamName: `newBoard`). |
| `char[,] GetBoard()` | Másolatot ad vissza a tábláról. |
| `char GetCell(int row, int column)` | Egy mező értéke. |
| `void BoardReset()` | Minden mezőt `'.'`-ra állít. |
| `bool IsValidMove(int column)` | Igaz, ha az oszlop 0–6 közötti, és a teteje (0. sor) üres. |
| `int DropDisc(int column, char signature)` | Visszaadja a sort, ahová a korong esett. Érvénytelen vagy teli oszlop esetén `-1`. Hibás jelnél `ArgumentException` (ParamName: `signature`). |
| `bool CheckHorizontalWin()`, `CheckVerticalWin()`, `CheckDiagonalWin()`, `CheckWin()` | Igaz, ha van 4 egyforma, nem üres jel egymás mellett az adott irányban (a `CheckWin` bármelyik irányban). |
| `bool CheckDraw()` | Igaz, ha egyik oszlopba sem lehet már dobni. |
| `void DrawBoard()` | Kirajzolja a táblát a konzolra. |
| `private bool CheckDirection(int rowStep, int columnStep)` | Privát segédmetódus a nyerés vizsgálatához. |
| `Player(int id, char signature)` | Hibás jelnél `ArgumentException` („Signature must be X or O.”, ParamName: `signature`). Tulajdonságok: `Id`, `PlayerSignature`. |
| `int Player.Move(GameBoard board)` | A konzolról olvas be egy 1–7 közötti számot, és 0-tól számozott oszlopot ad vissza. `q`-ra vagy a bemenet végén `-1`. Hibás bemenetnél újra kérdez. |
| `int Player.SetSignature(GameBoard board, int column)` | Ugyanaz, mint a `board.DropDisc(column, PlayerSignature)`. |
| `Program.Run()` | A teljes konzolos játék. |

> **MSTest 4 emlékeztető:** `Assert.ThrowsException` és `[ExpectedException]` már nincs, helyettük `Assert.ThrowsExactly<T>(...)` vagy `Assert.Throws<T>(...)` használható. A template-ben lévő `MSTestSettings.cs` bekapcsolja a párhuzamos futtatást (`[assembly: Parallelize(...)]`).
