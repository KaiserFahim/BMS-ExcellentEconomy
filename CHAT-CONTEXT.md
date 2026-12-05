# Related saved chats

## Fix missing Vault Economy class

Chat ID: 01a04881-d1bd-7790-bedf-c196930d5861

The deeper class-verification issue is now fixed and rebuilt as version `2.8.1`.

Download: [ExcellentEconomy-2.8.1.jar](</G:/Github Repos/ExcellentEconomy/build/libs/ExcellentEconomy-2.8.1.jar>)

SHA-256: `96FEE5C9AAAD45D3FD3901E3186D180B7D30EC29A70C633BC6C87EFCA6F14B31`

Before starting:

1. Fully stop the server.
2. Remove every old ExcellentEconomy JAR, including `ExcellentEconomy-2.8.0 (1).jar`.
3. Add only `ExcellentEconomy-2.8.1.jar`.
4. Start the server normally.

The console must say `Enabling ExcellentEconomy v2.8.1`. Vault-dependent classes are now isolated and won’t load unless the Vault API is actually available.

