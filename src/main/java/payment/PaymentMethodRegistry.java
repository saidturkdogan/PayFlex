package payment;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

public final class PaymentMethodRegistry {

    private final Map<String, PaymentMethod> methods = new LinkedHashMap<>();

    public void register(PaymentMethod method) {
        String id = method.getId();
        if (methods.containsKey(id)) {
            throw new IllegalStateException("Payment method already registered: " + id);
        }
        methods.put(id, method);
    }

    public Optional<PaymentMethod> find(String id) {
        return Optional.ofNullable(methods.get(id));
    }

    public Collection<PaymentMethod> all() {
        return methods.values();
    }
}
