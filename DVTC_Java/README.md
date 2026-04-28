# DVTC Java Prototype

This artifact provides a Java prototype implementation of the proposed
Decentralized Verifiable Timed Commitment (DVTC) workflow.

The implementation is intended to demonstrate the protocol-level logic of DVTC,
including the five main algorithms:

- `Setup`
- `Com`
- `PrVf`
- `OpVf`
- `FOp`

This is a lightweight reference prototype for artifact review. It is not intended
to be a production-grade cryptographic library.

## Overview

DVTC allows multiple decentralized users to collaboratively generate a verifiable
timed commitment to a jointly determined secret, while no individual user learns
the master secret during the commitment phase.

The prototype follows the main structure of the construction:

1. `Setup` generates public parameters and user secret shares.
2. `Com` creates the distributed commitment and the corresponding proof object.
3. `PrVf` checks whether the commitment/proof is well-formed.
4. `OpVf` verifies an opened value against the commitment.
5. `FOp` force-opens the commitment by recovering the hidden secret from the
   simulated timed objects.

## Important Note on Cryptographic Primitives

For clarity, reproducibility, and ease of review, this implementation uses
simulation-based versions of some cryptographic primitives.

In particular, the time-lock puzzle component is simulated. The goal is to
demonstrate the DVTC protocol workflow rather than provide a deployable
time-lock puzzle implementation.

This artifact should therefore be viewed as a protocol-level prototype, not as a
secure production implementation.

## Default Parameters

The default parameters are:

```text
n    = 64
beta = 14
rho  = 1/2