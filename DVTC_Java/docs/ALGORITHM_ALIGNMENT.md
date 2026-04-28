# Algorithm alignment

This artifact keeps the five paper-facing algorithm entry points as explicit Java classes:

| DVTC algorithm | Java entry point |
|---|---|
| `DVTC.Setup` | `dvtc.algorithms.Setup.run(...)` |
| `DVTC.Com` | `dvtc.algorithms.Com.run(...)` |
| `DVTC.PrVf` | `dvtc.algorithms.PrVf.run(...)` |
| `DVTC.OpVf` | `dvtc.algorithms.OpVf.run(...)` |
| `DVTC.FOp` | `dvtc.algorithms.FOp.run(...)` |

The implementation is intentionally split into helper layers:

- `config`: adjustable parameters; default is `n=64`, `beta=14`, `rho=1/2`.
- `crypto`: prime-field group, simulated DKG, Shamir sharing, and transparent time-lock-puzzle wrapper.
- `model`: typed protocol objects such as `Commitment`, `Proof`, `GammaEntry`, `CoEntry`, and `PiEntry`.
- `validation`: helper checks used by `PrVf`.
- `io`: console summary helpers.

This is a protocol-reproduction artifact. The time-lock puzzle object is transparent so that the end-to-end pipeline is locally executable. Replace it with a real audited TLP implementation for deployment-grade cryptography.
