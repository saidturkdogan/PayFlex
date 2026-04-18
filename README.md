# Payment methods (Java, SOLID)

Small payment flow with **credit card** (existing) and **PayPal** (added). The design aims to extend with new methods without changing existing classes where possible.

## Run

Requires JDK 17+ and Maven.

```bash
mvn -q compile exec:java
```

Without Maven (JDK 17+):

```bash
mkdir -p target/classes
javac -d target/classes -encoding UTF-8 src/main/java/payment/*.java
java -cp target/classes payment.PaymentApplication
```

On Windows PowerShell, create `target\classes` if needed before `javac`.

## Design (SOLID)

| Principle | How it shows up |
|-----------|-----------------|
| **SRP** | `CreditCardPayment` / `PayPalPayment` only simulate their provider. `PaymentMethodRegistry` only registers and looks up methods. `CheckoutService` only runs checkout with a chosen method. |
| **OCP** | Add e.g. `ApplePayPayment` implementing `PaymentMethod` and `registry.register(...)` in `PaymentApplication`; `CheckoutService` and other method classes stay unchanged. |
| **LSP** | All payment types honor the same `PaymentMethod` contract. |
| **ISP** | `PaymentMethod` is a small interface focused on `pay`. |
| **DIP** | `CheckoutService` depends on `PaymentMethod` and `PaymentMethodRegistry`, not concrete providers. |

## Layout

Standard Maven layout at repo root: `pom.xml`, `src/main/java/payment/`.
