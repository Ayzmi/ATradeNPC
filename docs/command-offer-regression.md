# COMMAND offer verification

On a test server with Vault/economy, create an admin shop as a user with
`atradenpc.admin`. Right-click the Buy/Command add button, choose an icon, price,
and `give %player% diamond 1`, then save.

- Verify the villager trade screen charges once and executes once per purchase
  for both Java and Bedrock players. Shift-click must still grant only one purchase.
- Verify the display icon is never delivered; items granted by the command are
  not overwritten by the trade inventory simulation.
- With insufficient balance or no economy provider, no command may run.
- Try editing/replacing/removing the offer or closing the merchant before its
  queued click executes. No stale purchase should run.
- A player-shop owner and an admin-shop editor without `atradenpc.admin` cannot
  configure/duplicate command offers. COMMAND offers manually placed in player
  shop data must be rejected by the transaction service.
- Restart and duplicate an offer as admin. Command, price, and placeholders must
  persist. Verify `%uuid%` resolves to the purchasing player's UUID.
- Test a command that opens a GUI or teleports the player. It must run after the
  inventory click finishes; the trade screen must not overwrite its new UI.
- Test an unknown/throwing command. The failure must be logged and reported;
  review delivery/payment manually (no automatic refund for possible partial effects).

Unit tests cover command normalization, serialization/copy isolation, placeholder
expansion, and input validation. Actual reward delivery depends on the configured
command/plugin and requires an in-game check.
